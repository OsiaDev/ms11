package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services;

import cl.bch.cloud.ms.core.creditos.repositories.IFlujoVentaPostVentaFeignClient;
import cl.bch.cloud.ms.core.creditos.repositories.dtos.FlowAccountResponseDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.Application;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.TestConfiguration;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.WireMockConfig;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.impl.AvisoCobroBGCreditoServiceImpl;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.FCUBSHEADERType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.MsgStatType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.UBSCOMPType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.WARNINGDETAILSType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.WARNINGType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditors.mpi.RenovarCreditoRs;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrs.mpi.ReversarRenovacionRs;
import org.junit.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.TestPropertySources;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.ws.client.WebServiceIOException;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.net.SocketTimeoutException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = Application.class)
@ContextConfiguration(classes = { TestConfiguration.class, WireMockConfig.class})
@TestPropertySources({@TestPropertySource("classpath:ms-prd-cdto-aviso-cobro-bdg.properties")})
@DirtiesContext
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
public class AvisoCobroBGCreditoServiceTest {
	@Mock
	private Environment env;

	@Mock
	private IFlujoVentaPostVentaFeignClient msFlujoTrxID;

	@Mock
	private InternalIntegrationGatewayService gateway;

	@InjectMocks
	private AvisoCobroBGCreditoServiceImpl avisoCobroBGCreditoService;

	private final static String SUCCESS = "SUCCESS";
	private final static String RESULTADO_ESTADO_ERROR = "ERROR";

	@Test
	public void testConsultarAvisoCobroBGCreditoOK() throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice queryTransactionStat
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresOKV2());
		// llamada webservoce createManualRollover
		when(gateway.uploadClRolloverMessage(any())).thenReturn(this.createManualRolloverFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

    @Test
	public void testConsultarAvisoCobroBGCreditoFlow66Ok() throws DatatypeConfigurationException, ParseException {
        IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
        RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice queryTransactionStat
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount66Response());
		// llamada webservice renovarCredito
		when(gateway.renovarCreditoMessage(any())).thenReturn(this.renovarCreditoRs());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoERRORGuaranteeClaim() throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResERROR());

		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoERRORQueryTransactionStat() throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());

		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResERROR());

		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoERRORRollover() throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresOK());
		// llamada webservoce createManualRollover
		when(gateway.uploadClRolloverMessage(any())).thenReturn(this.createManualRolloverFsFsResERROR());
		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoFlow66Error() throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice queryTransactionStat
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount66Response());
		// llamada webservice renovarCredito
		when(gateway.renovarCreditoMessage(any())).thenReturn(this.renovarCreditoRsError());
		// llamada webservice renovarCredito
		when(gateway.renovarCreditoMessage(any())).thenReturn(this.renovarCreditoRsError());
		// llamada webservice reverseBGTransaction
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
		verify(gateway, times(1)).reverseBGTransactionMessage(any());
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoFlow66TimoutException() throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice queryTransactionStat
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount66Response());
		// llamada webservice renovarCredito TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).renovarCreditoMessage(any());
		// llamada webservice reversarRenovacion
		when(gateway.reversarRenovacionMessage(any())).thenReturn(this.reversarRenovacionRs());
		// llamada webservice reverseBGTransaction
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
		verify(gateway, times(1)).reversarRenovacionMessage(any());
		verify(gateway, times(1)).reverseBGTransactionMessage(any());
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoTIMEOUTRolloverAndQueryTxnStatusOK()
			throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresOK());
		// llamada webservoce createManualRollover TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).uploadClRolloverMessage(any());
		// llamada webservice queryTxnStatus
		when(gateway.queryTxnStatusMessage(any())).thenReturn(this.querytxnstatusiofsresOK());
		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoTIMEOUTRolloverAndQueryTxnStatusTIMEOUT()
			throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresOK());
		// llamada webservoce createManualRollover TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).uploadClRolloverMessage(any());
		// llamada webservice queryTxnStatus TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).queryTxnStatusMessage(any());
		// llamada webservice reverseAcoount
		when(gateway.reverseAccountMessage(any())).thenReturn(this.reverseAccountresOK());
		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoERRORQueryOnlineCalcErrorReverseOK()
			throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresERROR());
		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoTIMEOUTRolloverAndQueryTxnStatusTIMEOUTAndReverseCoreERROR()
			throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresOK());
		// llamada webservoce createManualRollover TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).uploadClRolloverMessage(any());
		// llamada webservice queryTxnStatus TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).queryTxnStatusMessage(any());
		// llamada webservice reverseAcoount
		when(gateway.reverseAccountMessage(any())).thenReturn(this.reverseAccountresOK());
		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResOK());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	@Test
	public void testConsultarAvisoCobroBGCreditoTIMEOUTRolloverAndQueryTxnStatusTIMEOUTAndAllReverseERROR()
			throws DatatypeConfigurationException, ParseException {
		IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
		RequestHeaderDTO headers = new RequestHeaderDTO();

		// Inicializar header
		headers.setUsuario("mdw");
		headers.setPathService("mdw");
		headers.setIdTransaccionNegocio("mdw_1258_m1113154213");
		headers.setIdCanal("testCanal");
		headers.setInternalCode("MIDDLEWARE");
		headers.setFechaHora("2020-10-02T21:40:00.516-03:00");
		headers.setIdCanal("PCOMERCIAL");
		headers.setNumeroSucursal("004");
		headers.setPrioridad("0");

		IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRqRequestDTO = new IngresarAvisoCobroBGRqRequestDTO();
		request.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqRequestDTO);

		// Inicializar request
		BoletaDTO boleta = new BoletaDTO();
		boleta.setDescripcionSolicitud("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		boleta.setNumeroBG("00038201985044156");
		boleta.setFechaAvisoCobro("2023-05-12");
		boleta.setMontoSolicitudCobro("5104.52");
		request.getIngresarAvisoCobroBGRq().setBoleta(boleta);

		CreditoDTO credito = new CreditoDTO();
		credito.setNumeroCredito("000001");
		credito.setFechaOperacion("2023-05-12");
		credito.setSucursalOperacion("001");
		credito.setFechaVencimientoOriginal("2023-05-12");
		credito.setFechaVencimientoNueva("2023-05-12");
		credito.setFechaPrimerVencimientoNueva("2023-05-12");
		credito.setValorTasa("1000");
		ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
		componenteCuotas.setNumeroCuotas("1");
		componenteCuotas.setFrecuencia("1");
		componenteCuotas.setPeriodicidad("M");
		credito.setComponenteCuotas(componenteCuotas);
		request.getIngresarAvisoCobroBGRq().setCredito(credito);

		// llamada webservice createGuaranteeClaim Error
		when(gateway.createGuaranteeClaimMessage(any())).thenReturn(this.createGuaranteeClaimFsFsResOK());
		// llamada webservice createGuaranteeClaim Error
		when(gateway.queryTransactionStatMessage(any())).thenReturn(this.queryTransactionStatioFsResOK());
		// Llamada flujo 14 post venta
		when(msFlujoTrxID.getIsFlujoPostventa(any())).thenReturn(this.flowAccount14Response());
		// llamada webservice queryOnlineCall
		when(gateway.queryOnlineCalcMessage(any())).thenReturn(this.queryonlinecalciofsresOKV3());
		// llamada webservoce createManualRollover TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).uploadClRolloverMessage(any());
		// llamada webservice queryTxnStatus TIMEOUT
		doThrow(new WebServiceIOException("Timeout", new SocketTimeoutException("Timeout"))).when(gateway).queryTxnStatusMessage(any());
		// llamada webservice reverseAcoount
		when(gateway.reverseAccountMessage(any())).thenReturn(this.reverseAccountresERROR());
		// llamada webservice ReverseTransaction OK
		when(gateway.reverseBGTransactionMessage(any())).thenReturn(this.reverseBgTransactionFsFsResERROR());

		IngresoAvisoCobroBGResponseDTO response = avisoCobroBGCreditoService.consultarAvisoCobroBGCredito(request, headers);
		assertNotNull(response);
	}

	private REVERSEACCOUNTFSFSRES reverseAccountresOK() {
		REVERSEACCOUNTFSFSRES reverseaccountfsfsres = new REVERSEACCOUNTFSFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType.setSOURCE("PCOMERCIAL");
		fcubsHeaderType.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType.setUSERID("ONLTHANOS");
		fcubsHeaderType.setENTITY("null");
		fcubsHeaderType.setBRANCH("290");
		fcubsHeaderType.setMODULEID("LC");
		fcubsHeaderType.setSERVICE("OBTFLCService");
		fcubsHeaderType.setOPERATION("CreateGuaranteeClaim");
		fcubsHeaderType.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType.setFUNCTIONID("LCDGCLM");
		fcubsHeaderType.setACTION("ACTION");
		fcubsHeaderType.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		reverseaccountfsfsres.setFCUBSHEADER(fcubsHeaderType);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param.setNAME("SMS_ID");
		param.setVALUE("tguerrerom");
		fcubsHeaderType.setADDL(addl);
		fcubsHeaderType.getADDL().getPARAM().add(param);
		REVERSEACCOUNTFSFSRES.FCUBSBODY fcubsbody = new  REVERSEACCOUNTFSFSRES.FCUBSBODY();
		reverseaccountfsfsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("Successfully Retrieved");
		warningType2.getWARNING().add(warningdetailsType2);
		reverseaccountfsfsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		return reverseaccountfsfsres;
	}

	private REVERSEACCOUNTFSFSRES reverseAccountresERROR() {
		REVERSEACCOUNTFSFSRES reverseaccountfsfsres = new REVERSEACCOUNTFSFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType.setSOURCE("PCOMERCIAL");
		fcubsHeaderType.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType.setUSERID("ONLTHANOS");
		fcubsHeaderType.setENTITY("null");
		fcubsHeaderType.setBRANCH("290");
		fcubsHeaderType.setMODULEID("LC");
		fcubsHeaderType.setSERVICE("OBTFLCService");
		fcubsHeaderType.setOPERATION("CreateGuaranteeClaim");
		fcubsHeaderType.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType.setFUNCTIONID("LCDGCLM");
		fcubsHeaderType.setACTION("ACTION");
		fcubsHeaderType.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		reverseaccountfsfsres.setFCUBSHEADER(fcubsHeaderType);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param.setNAME("SMS_ID");
		param.setVALUE("tguerrerom");
		fcubsHeaderType.setADDL(addl);
		fcubsHeaderType.getADDL().getPARAM().add(param);
		REVERSEACCOUNTFSFSRES.FCUBSBODY fcubsbody = new  REVERSEACCOUNTFSFSRES.FCUBSBODY();
		reverseaccountfsfsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("ERROR Retrieved");
		warningType2.getWARNING().add(warningdetailsType2);
		reverseaccountfsfsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType errordetailsType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType errordetailsType1 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType();
		errordetailsType1.setECODE("ST-ERROR-052");
		errordetailsType1.setEDESC("ERROR Saved and NOT Authorized");
		errordetailsType.getERROR().add(errordetailsType1);
		reverseaccountfsfsres.getFCUBSBODY().getFCUBSERRORRESP().add(errordetailsType);
		return reverseaccountfsfsres;
	}

	private REVERSEBGTRANSACTIONFSFSRES reverseBgTransactionFsFsResOK() throws DatatypeConfigurationException, ParseException {
		REVERSEBGTRANSACTIONFSFSRES reversebgtransactionfsfsres =  new REVERSEBGTRANSACTIONFSFSRES();
		FCUBSHEADERType fcubsHeaderType = new FCUBSHEADERType();
		fcubsHeaderType.setSOURCE("PCOMERCIAL");
		fcubsHeaderType.setUBSCOMP(UBSCOMPType.FCUBS);
		fcubsHeaderType.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType.setUSERID("ONLTHANOS");
		fcubsHeaderType.setENTITY("null");
		fcubsHeaderType.setBRANCH("290");
		fcubsHeaderType.setMODULEID("LC");
		fcubsHeaderType.setSERVICE("OBTFLCService");
		fcubsHeaderType.setOPERATION("CreateGuaranteeClaim");
		fcubsHeaderType.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType.setFUNCTIONID("LCDGCLM");
		fcubsHeaderType.setACTION("ACTION");
		fcubsHeaderType.setMSGSTAT(MsgStatType.SUCCESS);
		reversebgtransactionfsfsres.setFCUBSHEADER(fcubsHeaderType);
		FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
		FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
		param.setNAME("SMS_ID");
		param.setVALUE("tguerrerom");
		fcubsHeaderType.setADDL(addl);
		fcubsHeaderType.getADDL().getPARAM().add(param);
		REVERSEBGTRANSACTIONFSFSRES.FCUBSBODY fcubsbody = new REVERSEBGTRANSACTIONFSFSRES.FCUBSBODY();
		BGTransactionFullType fullType = new BGTransactionFullType();
		fullType.setUSERREFNO("00045123128020098");
		fullType.setISSUEDATE(this.stringToGregorianCalendar("2023-05-08"));
		fullType.setEFFECTIVEDATE(this.stringToGregorianCalendar("2023-05-05"));
		fullType.setCONTRACTAMT(new BigDecimal("135"));
		fullType.setCONTRACTCCY("CLF");
		fullType.setCONTRACTSTATUS("NORM");
		fullType.setTENOR("1277D");
		fullType.setEXPIRYDATE(this.stringToGregorianCalendar("2026-11-02"));
		fullType.setBACKEDBYLOAN("Y");
		fullType.setEVENTCODE("BISS");
		fullType.setSOURCE("PCOMERCIAL");
		fullType.setREISSUE("N");
		fullType.setEVENTSEQNO(BigDecimal.ONE);
		fullType.setCONTRACTREFNO("000451G231280006");
		BGTransactionFullType.Parties parties = new BGTransactionFullType.Parties();
		parties.setCONTRACTREFNO("000451G231280006");
		parties.setLANGCD("ESP");
		parties.setPARTYCIFID("76115873");
		parties.setPARTYTYPE("APP");
		parties.setCUSTNAME("VALOR AMBIENTAL, SERVICIOS DE GESTION AMBIENTAL SP");
		parties.setCUSTADDLIN1("Arturo Prat 205");
		parties.setCOUNTRYCD("997");
		parties.setISSBANK("N");
		parties.setESN(BigDecimal.ONE);
		parties.setALTPARTYID("76115873-2");
		fullType.getParties().add(parties);
		BGTransactionFullType.Parties parties1 = new BGTransactionFullType.Parties();
		parties1.setCONTRACTREFNO("000451G231280006");
		parties1.setLANGCD("ESP");
		parties1.setPARTYCIFID("85272800");
		parties1.setPARTYTYPE("BEN");
		parties1.setCUSTNAME("COMPANIA CONTRACTUAL MINERA CANDELARIA");
		parties1.setCUSTADDLIN1("Avenida El Bosque Norte 500 Of 1102");
		parties1.setCOUNTRYCD("997");
		parties1.setESN(BigDecimal.ONE);
		parties1.setALTPARTYID("76115873-2");
		fullType.getParties().add(parties1);
		fcubsbody.setContractFull(fullType);
		reversebgtransactionfsfsres.setFCUBSBODY(fcubsbody);
		WARNINGType warningType1 = new WARNINGType();
		WARNINGDETAILSType warningdetailsType1 = new WARNINGDETAILSType();
		warningdetailsType1.setWCODE("ST-SAVE-052");
		warningdetailsType1.setWDESC("<![CDATA[Successfully Saved and Authorized]]>");
		warningType1.getWARNING().add(warningdetailsType1);
		reversebgtransactionfsfsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType1);
		return reversebgtransactionfsfsres;
	}

	private REVERSEBGTRANSACTIONFSFSRES reverseBgTransactionFsFsResERROR() throws DatatypeConfigurationException, ParseException {
		REVERSEBGTRANSACTIONFSFSRES reversebgtransactionfsfsres =  new REVERSEBGTRANSACTIONFSFSRES();
		FCUBSHEADERType fcubsHeaderType = new FCUBSHEADERType();
		fcubsHeaderType.setSOURCE("PCOMERCIAL");
		fcubsHeaderType.setUBSCOMP(UBSCOMPType.FCUBS);
		fcubsHeaderType.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType.setUSERID("ONLTHANOS");
		fcubsHeaderType.setENTITY("null");
		fcubsHeaderType.setBRANCH("290");
		fcubsHeaderType.setMODULEID("LC");
		fcubsHeaderType.setSERVICE("OBTFLCService");
		fcubsHeaderType.setOPERATION("CreateGuaranteeClaim");
		fcubsHeaderType.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType.setFUNCTIONID("LCDGCLM");
		fcubsHeaderType.setACTION("ACTION");
		fcubsHeaderType.setMSGSTAT(MsgStatType.SUCCESS);
		reversebgtransactionfsfsres.setFCUBSHEADER(fcubsHeaderType);
		FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
		FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
		param.setNAME("SMS_ID");
		param.setVALUE("tguerrerom");
		fcubsHeaderType.setADDL(addl);
		fcubsHeaderType.getADDL().getPARAM().add(param);
		REVERSEBGTRANSACTIONFSFSRES.FCUBSBODY fcubsbody = new REVERSEBGTRANSACTIONFSFSRES.FCUBSBODY();
		BGTransactionFullType fullType = new BGTransactionFullType();
		fullType.setUSERREFNO("00045123128020098");
		fullType.setISSUEDATE(this.stringToGregorianCalendar("2023-05-08"));
		fullType.setEFFECTIVEDATE(this.stringToGregorianCalendar("2023-05-05"));
		fullType.setCONTRACTAMT(new BigDecimal("135"));
		fullType.setCONTRACTCCY("CLF");
		fullType.setCONTRACTSTATUS("NORM");
		fullType.setTENOR("1277D");
		fullType.setEXPIRYDATE(this.stringToGregorianCalendar("2026-11-02"));
		fullType.setBACKEDBYLOAN("Y");
		fullType.setEVENTCODE("BISS");
		fullType.setSOURCE("PCOMERCIAL");
		fullType.setREISSUE("N");
		fullType.setEVENTSEQNO(BigDecimal.ONE);
		fullType.setCONTRACTREFNO("000451G231280006");
		BGTransactionFullType.Parties parties = new BGTransactionFullType.Parties();
		parties.setCONTRACTREFNO("000451G231280006");
		parties.setLANGCD("ESP");
		parties.setPARTYCIFID("76115873");
		parties.setPARTYTYPE("APP");
		parties.setCUSTNAME("VALOR AMBIENTAL, SERVICIOS DE GESTION AMBIENTAL SP");
		parties.setCUSTADDLIN1("Arturo Prat 205");
		parties.setCOUNTRYCD("997");
		parties.setISSBANK("N");
		parties.setESN(BigDecimal.ONE);
		parties.setALTPARTYID("76115873-2");
		fullType.getParties().add(parties);
		BGTransactionFullType.Parties parties1 = new BGTransactionFullType.Parties();
		parties1.setCONTRACTREFNO("000451G231280006");
		parties1.setLANGCD("ESP");
		parties1.setPARTYCIFID("85272800");
		parties1.setPARTYTYPE("BEN");
		parties1.setCUSTNAME("COMPANIA CONTRACTUAL MINERA CANDELARIA");
		parties1.setCUSTADDLIN1("Avenida El Bosque Norte 500 Of 1102");
		parties1.setCOUNTRYCD("997");
		parties1.setESN(BigDecimal.ONE);
		parties1.setALTPARTYID("76115873-2");
		fullType.getParties().add(parties1);
		fcubsbody.setContractFull(fullType);
		reversebgtransactionfsfsres.setFCUBSBODY(fcubsbody);
		WARNINGType warningType1 = new WARNINGType();
		WARNINGDETAILSType warningdetailsType1 = new WARNINGDETAILSType();
		warningdetailsType1.setWCODE("ST-SAVE-052");
		warningdetailsType1.setWDESC("<![CDATA[ERROR Saved and NOT Authorized]]>");
		warningType1.getWARNING().add(warningdetailsType1);
		reversebgtransactionfsfsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType1);
		ERRORType errordetailsType =
				new ERRORType();
		ERRORDETAILSType errordetailsType1 =
				new ERRORDETAILSType();
		errordetailsType1.setECODE("ST-ERROR-052");
		errordetailsType1.setEDESC("ERROR Saved and NOT Authorized");
		errordetailsType.getERROR().add(errordetailsType1);
		reversebgtransactionfsfsres.getFCUBSBODY().getFCUBSERRORRESP().add(errordetailsType);
		return reversebgtransactionfsfsres;
	}

	private CREATEGUARANTEECLAIMFSFSRES createGuaranteeClaimFsFsResOK() throws DatatypeConfigurationException, ParseException {
		CREATEGUARANTEECLAIMFSFSRES createGuaranteeClaimRes = new CREATEGUARANTEECLAIMFSFSRES();
		CREATEGUARANTEECLAIMFSFSRES.FCUBSBODY fcubsbody = new CREATEGUARANTEECLAIMFSFSRES.FCUBSBODY();
		createGuaranteeClaimRes.setFCUBSBODY(fcubsbody);
		FCUBSHEADERType fcubsHeaderType = new FCUBSHEADERType();
		fcubsHeaderType.setSOURCE("PCOMERCIAL");
		fcubsHeaderType.setUBSCOMP(UBSCOMPType.FCUBS);
		fcubsHeaderType.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType.setUSERID("ONLTHANOS");
		fcubsHeaderType.setENTITY("null");
		fcubsHeaderType.setBRANCH("290");
		fcubsHeaderType.setMODULEID("LC");
		fcubsHeaderType.setSERVICE("OBTFLCService");
		fcubsHeaderType.setOPERATION("CreateGuaranteeClaim");
		fcubsHeaderType.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType.setFUNCTIONID("LCDGCLM");
		fcubsHeaderType.setACTION("ACTION");
		fcubsHeaderType.setMSGSTAT(MsgStatType.SUCCESS);
		createGuaranteeClaimRes.setFCUBSHEADER(fcubsHeaderType);
		FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
		FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
		param.setNAME("SMS_ID");
		param.setVALUE("tguerrerom");
		fcubsHeaderType.setADDL(addl);
		fcubsHeaderType.getADDL().getPARAM().add(param);
		GuaranteeClaimFullType guaranteeClaimFullType = new GuaranteeClaimFullType();
		guaranteeClaimFullType.setCONREFNO("000350G211934912");
		guaranteeClaimFullType.setCLAIMSEQNO(BigDecimal.ONE);
		guaranteeClaimFullType.setCLAIMDT(this.stringToGregorianCalendar("2023-05-12"));
		guaranteeClaimFullType.setCLAIMAMT(new BigDecimal("5104.52"));
		guaranteeClaimFullType.setREMRKS("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		guaranteeClaimFullType.setISSDT("2021-07-12");
		guaranteeClaimFullType.setEXPDATE("2024-05-29");
		guaranteeClaimFullType.setACCCCY("CLF");
		guaranteeClaimFullType.setAMNT(new BigDecimal("5104.52"));
		guaranteeClaimFullType.setOUTSTAMT(new BigDecimal("5104.52"));
		guaranteeClaimFullType.setAPPLICANTNAME("SERMAC SpA");
		guaranteeClaimFullType.setADDR("Lautaro Navarro 739");
		guaranteeClaimFullType.setCPTYTYP("APP");
		guaranteeClaimFullType.setBENEFNAME("EMPRESA NACIONAL DEL PETROLEO, RUT: 92.6");
		guaranteeClaimFullType.setMAKER("tguerrerom");
		guaranteeClaimFullType.setMAKERSTAMP("2023-05-12 20:26:19");
		guaranteeClaimFullType.setCHECKER("tguerrerom");
		guaranteeClaimFullType.setCHECKERSTAMP("2023-05-12 20:26:19");
		guaranteeClaimFullType.setAUTHSTAT("A");
		guaranteeClaimFullType.setLATEVNSEQNO(new BigDecimal("2"));
		guaranteeClaimFullType.setLATVERNO(new BigDecimal("2"));
		guaranteeClaimFullType.setBRANCHCONT("000");
		guaranteeClaimFullType.setCLAIMSTATUS("L");
		guaranteeClaimFullType.setCLAIMEXPIRYDATE("2029-05-29");
		guaranteeClaimFullType.setGUACLMDATE("2023-06-12");
		guaranteeClaimFullType.setEXTCHARGE("N");
		guaranteeClaimFullType.setTXNSTAT("A");
		guaranteeClaimFullType.setEXTENDEDMATURITYDATE(this.stringToGregorianCalendar("2029-05-29"));
		guaranteeClaimFullType.setUSEREFNO("00038201985044156");
		guaranteeClaimFullType.setCONTRACTSTATUS("A");
		TFTxnSetlDtlsFullType tfTxnSetlDtls = new TFTxnSetlDtlsFullType();
		tfTxnSetlDtls.setCONREFNO("000350G211934912");
		tfTxnSetlDtls.setLATEVNSEQNO(new BigDecimal("2"));
		guaranteeClaimFullType.setSettlements(tfTxnSetlDtls);
		TFTxnChgDtlsFullType changes =  new TFTxnChgDtlsFullType();
		guaranteeClaimFullType.setCharges(changes);
		guaranteeClaimFullType.getCharges().setLATEVNSEQNO(new BigDecimal("2"));
		guaranteeClaimFullType.getCharges().setCONREFNO("000350G211934912");
		TxnTaxFullType taxes =  new TxnTaxFullType();
		guaranteeClaimFullType.setTaxes(taxes);
		guaranteeClaimFullType.getTaxes().setCONREFNO("000350G211934912");
		guaranteeClaimFullType.getTaxes().setCONREFNO("2");
		RemarksDtlsFullType remarksDtlsFullType = new RemarksDtlsFullType();
		remarksDtlsFullType.setCONREFNO("000350G211934912");
		RemarksDtlsFullType.RemarksDetail remarksDetail = new RemarksDtlsFullType.RemarksDetail();
		remarksDetail.setINPUTDATE("2023-05-12 20:26:18");
		remarksDetail.setSERNO(BigDecimal.ONE);
		remarksDetail.setEVENTCODE("GCLM");
		remarksDetail.setREMARKS("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		remarksDetail.setUSRID("ONLTHANOS");
		remarksDtlsFullType.getRemarksDetail().add(remarksDetail);
		guaranteeClaimFullType.setRemarksMain(remarksDtlsFullType);
		TFContInsDtlsFullType tfContInsDtls = new TFContInsDtlsFullType();
		tfContInsDtls.setCONTRACTREFNO("000350G211934912");
		tfContInsDtls.setEVENTCODE("GCLM");
		guaranteeClaimFullType.setInstruction(tfContInsDtls);
		createGuaranteeClaimRes.getFCUBSBODY().setGuaranteeClaimFull(guaranteeClaimFullType);
		WARNINGType warningType1 = new WARNINGType();
		WARNINGDETAILSType warningdetailsType1 = new WARNINGDETAILSType();
		warningdetailsType1.setWCODE("ST-SAVE-052");
		warningdetailsType1.setWDESC("<![CDATA[Successfully Saved and Authorized]]>");
		warningType1.getWARNING().add(warningdetailsType1);
		createGuaranteeClaimRes.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType1);
		return createGuaranteeClaimRes;
	}

	private CREATEGUARANTEECLAIMFSFSRES createGuaranteeClaimFsFsResERROR() throws DatatypeConfigurationException, ParseException {
		// respuesta CREATE_GUARANTEE_CLAIM ok
		CREATEGUARANTEECLAIMFSFSRES createGuaranteeClaimRes = new CREATEGUARANTEECLAIMFSFSRES();
		CREATEGUARANTEECLAIMFSFSRES.FCUBSBODY fcubsbody = new CREATEGUARANTEECLAIMFSFSRES.FCUBSBODY();
		createGuaranteeClaimRes.setFCUBSBODY(fcubsbody);
		FCUBSHEADERType fcubsHeaderType = new FCUBSHEADERType();
		fcubsHeaderType.setSOURCE("PCOMERCIAL");
		fcubsHeaderType.setUBSCOMP(UBSCOMPType.FCUBS);
		fcubsHeaderType.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType.setUSERID("ONLTHANOS");
		fcubsHeaderType.setENTITY("null");
		fcubsHeaderType.setBRANCH("290");
		fcubsHeaderType.setMODULEID("LC");
		fcubsHeaderType.setSERVICE("OBTFLCService");
		fcubsHeaderType.setOPERATION("CreateGuaranteeClaim");
		fcubsHeaderType.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType.setFUNCTIONID("LCDGCLM");
		fcubsHeaderType.setACTION("ACTION");
		fcubsHeaderType.setMSGSTAT(MsgStatType.SUCCESS);
		createGuaranteeClaimRes.setFCUBSHEADER(fcubsHeaderType);
		FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
		FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
		param.setNAME("SMS_ID");
		param.setVALUE("tguerrerom");
		fcubsHeaderType.setADDL(addl);
		fcubsHeaderType.getADDL().getPARAM().add(param);
		GuaranteeClaimFullType guaranteeClaimFullType = new GuaranteeClaimFullType();
		guaranteeClaimFullType.setCONREFNO("000350G211934912");
		guaranteeClaimFullType.setCLAIMSEQNO(BigDecimal.ONE);
		guaranteeClaimFullType.setCLAIMDT(this.stringToGregorianCalendar("2023-05-12"));
		guaranteeClaimFullType.setCLAIMAMT(new BigDecimal("5104.52"));
		guaranteeClaimFullType.setREMRKS("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		guaranteeClaimFullType.setISSDT("2021-07-12");
		guaranteeClaimFullType.setEXPDATE("2024-05-29");
		guaranteeClaimFullType.setACCCCY("CLF");
		guaranteeClaimFullType.setAMNT(new BigDecimal("5104.52"));
		guaranteeClaimFullType.setOUTSTAMT(new BigDecimal("5104.52"));
		guaranteeClaimFullType.setAPPLICANTNAME("SERMAC SpA");
		guaranteeClaimFullType.setADDR("Lautaro Navarro 739");
		guaranteeClaimFullType.setCPTYTYP("APP");
		guaranteeClaimFullType.setBENEFNAME("EMPRESA NACIONAL DEL PETROLEO, RUT: 92.6");
		guaranteeClaimFullType.setMAKER("tguerrerom");
		guaranteeClaimFullType.setMAKERSTAMP("2023-05-12 20:26:19");
		guaranteeClaimFullType.setCHECKER("tguerrerom");
		guaranteeClaimFullType.setCHECKERSTAMP("2023-05-12 20:26:19");
		guaranteeClaimFullType.setAUTHSTAT("A");
		guaranteeClaimFullType.setLATEVNSEQNO(new BigDecimal("2"));
		guaranteeClaimFullType.setLATVERNO(new BigDecimal("2"));
		guaranteeClaimFullType.setBRANCHCONT("000");
		guaranteeClaimFullType.setCLAIMSTATUS("L");
		guaranteeClaimFullType.setCLAIMEXPIRYDATE("2029-05-29");
		guaranteeClaimFullType.setGUACLMDATE("2023-06-12");
		guaranteeClaimFullType.setEXTCHARGE("N");
		guaranteeClaimFullType.setTXNSTAT("A");
		guaranteeClaimFullType.setEXTENDEDMATURITYDATE(this.stringToGregorianCalendar("2029-05-29"));
		guaranteeClaimFullType.setUSEREFNO("00038201985044156");
		guaranteeClaimFullType.setCONTRACTSTATUS("A");
		TFTxnSetlDtlsFullType tfTxnSetlDtls = new TFTxnSetlDtlsFullType();
		tfTxnSetlDtls.setCONREFNO("000350G211934912");
		tfTxnSetlDtls.setLATEVNSEQNO(new BigDecimal("2"));
		guaranteeClaimFullType.setSettlements(tfTxnSetlDtls);
		TFTxnChgDtlsFullType changes =  new TFTxnChgDtlsFullType();
		guaranteeClaimFullType.setCharges(changes);
		guaranteeClaimFullType.getCharges().setLATEVNSEQNO(new BigDecimal("2"));
		guaranteeClaimFullType.getCharges().setCONREFNO("000350G211934912");
		TxnTaxFullType taxes =  new TxnTaxFullType();
		guaranteeClaimFullType.setTaxes(taxes);
		guaranteeClaimFullType.getTaxes().setCONREFNO("000350G211934912");
		guaranteeClaimFullType.getTaxes().setCONREFNO("2");
		RemarksDtlsFullType remarksDtlsFullType = new RemarksDtlsFullType();
		remarksDtlsFullType.setCONREFNO("000350G211934912");
		RemarksDtlsFullType.RemarksDetail remarksDetail = new RemarksDtlsFullType.RemarksDetail();
		remarksDetail.setINPUTDATE("2023-05-12 20:26:18");
		remarksDetail.setSERNO(BigDecimal.ONE);
		remarksDetail.setEVENTCODE("GCLM");
		remarksDetail.setREMARKS("Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04");
		remarksDetail.setUSRID("ONLTHANOS");
		remarksDtlsFullType.getRemarksDetail().add(remarksDetail);
		guaranteeClaimFullType.setRemarksMain(remarksDtlsFullType);
		TFContInsDtlsFullType tfContInsDtls = new TFContInsDtlsFullType();
		tfContInsDtls.setCONTRACTREFNO("000350G211934912");
		tfContInsDtls.setEVENTCODE("GCLM");
		guaranteeClaimFullType.setInstruction(tfContInsDtls);
		createGuaranteeClaimRes.getFCUBSBODY().setGuaranteeClaimFull(guaranteeClaimFullType);
		WARNINGType warningType1 = new WARNINGType();
		WARNINGDETAILSType warningdetailsType1 = new WARNINGDETAILSType();
		warningdetailsType1.setWCODE("ST-SAVE-052");
		warningdetailsType1.setWDESC("<![CDATA[Successfully Saved and Authorized]]>");
		warningType1.getWARNING().add(warningdetailsType1);
		createGuaranteeClaimRes.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType1);
		ERRORType errorType1 = new ERRORType();
		ERRORDETAILSType errordetailsType = new ERRORDETAILSType();
		errordetailsType.setECODE("ST-ERROR-052");
		errordetailsType.setEDESC("<![CDATA[ERROR NOT Authorized]]>");
		errorType1.getERROR().add(errordetailsType);
		createGuaranteeClaimRes.getFCUBSBODY().getFCUBSERRORRESP().add(errorType1);
		return createGuaranteeClaimRes;
	}

	private QUERYTRANSACTIONSTATIOFSRES queryTransactionStatioFsResOK() {
		// respuesta queryTransactionStat ok
		QUERYTRANSACTIONSTATIOFSRES querytransactionstatiofsres = new QUERYTRANSACTIONSTATIOFSRES();
		FCUBSHEADERType fcubsHeaderType1 = new FCUBSHEADERType();
		fcubsHeaderType1.setSOURCE("PCOMERCIAL");
		fcubsHeaderType1.setUBSCOMP(UBSCOMPType.FCUBS);
		fcubsHeaderType1.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType1.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType1.setUSERID("ONLTHANOS");
		fcubsHeaderType1.setENTITY("null");
		fcubsHeaderType1.setBRANCH("290");
		fcubsHeaderType1.setMODULEID("LC");
		fcubsHeaderType1.setSERVICE("OBTFLCService");
		fcubsHeaderType1.setOPERATION("QueryTransactionStat");
		fcubsHeaderType1.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType1.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType1.setACTION("EXECUTEQUERY");
		fcubsHeaderType1.setMSGSTAT(MsgStatType.SUCCESS);
		querytransactionstatiofsres.setFCUBSHEADER(fcubsHeaderType1);
		FCUBSHEADERType.ADDL addl1 = new FCUBSHEADERType.ADDL();
		FCUBSHEADERType.ADDL.PARAM param1 = new FCUBSHEADERType.ADDL.PARAM();
		param1.setNAME("SMS_ID");
		param1.setVALUE("tguerrerom");
		fcubsHeaderType1.setADDL(addl1);
		fcubsHeaderType1.getADDL().getPARAM().add(param1);
		QUERYTRANSACTIONSTATIOFSRES.FCUBSBODY fcubsbody1 = new QUERYTRANSACTIONSTATIOFSRES.FCUBSBODY();
		TransactionStatFullType transactionStatFullType = new TransactionStatFullType();
		transactionStatFullType.setTXNID("BTA202305180952148300999353077");
		transactionStatFullType.setTXNSTATUS("R");
		fcubsbody1.setTransactionStatusFull(transactionStatFullType);
		querytransactionstatiofsres.setFCUBSBODY(fcubsbody1);
		WARNINGType warningType2 = new WARNINGType();
		WARNINGDETAILSType warningdetailsType2 = new WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("<![CDATA[Successfully Retrieved]]>");
		warningType2.getWARNING().add(warningdetailsType2);
		querytransactionstatiofsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		return querytransactionstatiofsres;
	}

	private QUERYTRANSACTIONSTATIOFSRES queryTransactionStatioFsResERROR() {
		// respuesta queryTransactionStat ok
		QUERYTRANSACTIONSTATIOFSRES querytransactionstatiofsres = new QUERYTRANSACTIONSTATIOFSRES();
		FCUBSHEADERType fcubsHeaderType1 = new FCUBSHEADERType();
		fcubsHeaderType1.setSOURCE("PCOMERCIAL");
		fcubsHeaderType1.setUBSCOMP(UBSCOMPType.FCUBS);
		fcubsHeaderType1.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType1.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType1.setUSERID("ONLTHANOS");
		fcubsHeaderType1.setENTITY("null");
		fcubsHeaderType1.setBRANCH("290");
		fcubsHeaderType1.setMODULEID("LC");
		fcubsHeaderType1.setSERVICE("OBTFLCService");
		fcubsHeaderType1.setOPERATION("QueryTransactionStat");
		fcubsHeaderType1.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType1.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType1.setACTION("EXECUTEQUERY");
		fcubsHeaderType1.setMSGSTAT(MsgStatType.SUCCESS);
		querytransactionstatiofsres.setFCUBSHEADER(fcubsHeaderType1);
		FCUBSHEADERType.ADDL addl1 = new FCUBSHEADERType.ADDL();
		FCUBSHEADERType.ADDL.PARAM param1 = new FCUBSHEADERType.ADDL.PARAM();
		param1.setNAME("SMS_ID");
		param1.setVALUE("tguerrerom");
		fcubsHeaderType1.setADDL(addl1);
		fcubsHeaderType1.getADDL().getPARAM().add(param1);
		QUERYTRANSACTIONSTATIOFSRES.FCUBSBODY fcubsbody1 = new QUERYTRANSACTIONSTATIOFSRES.FCUBSBODY();
		TransactionStatFullType transactionStatFullType = new TransactionStatFullType();
		transactionStatFullType.setTXNID("BTA202305180952148300999353077");
		transactionStatFullType.setTXNSTATUS("R");
		fcubsbody1.setTransactionStatusFull(transactionStatFullType);
		querytransactionstatiofsres.setFCUBSBODY(fcubsbody1);
		WARNINGType warningType2 = new WARNINGType();
		WARNINGDETAILSType warningdetailsType2 = new WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("<![CDATA[Successfully Retrieved]]>");
		warningType2.getWARNING().add(warningdetailsType2);
		querytransactionstatiofsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		ERRORType errorType1 = new ERRORType();
		ERRORDETAILSType errordetailsType = new ERRORDETAILSType();
		errordetailsType.setECODE("ST-ERROR-052");
		errordetailsType.setEDESC("<![CDATA[ERROR NOT Authorized]]>");
		errorType1.getERROR().add(errordetailsType);
		querytransactionstatiofsres.getFCUBSBODY().getFCUBSERRORRESP().add(errorType1);
		return querytransactionstatiofsres;
	}

	private FlowAccountResponseDTO flowAccount14Response() {
		// respuesta core 14
		FlowAccountResponseDTO flowAccountResponseDTO = new FlowAccountResponseDTO();
		flowAccountResponseDTO.setExists(true);
		flowAccountResponseDTO.setBranchCode("testBranchCode");
		flowAccountResponseDTO.setAccountNumber("00492063262302177985");
		flowAccountResponseDTO.setProductCode(9206);
		return flowAccountResponseDTO;
	}

	private FlowAccountResponseDTO flowAccount66Response() {
		// respuesta core 14
		FlowAccountResponseDTO flowAccountResponseDTO = new FlowAccountResponseDTO();
		flowAccountResponseDTO.setExists(false);
		flowAccountResponseDTO.setBranchCode("");
		flowAccountResponseDTO.setAccountNumber("");
		flowAccountResponseDTO.setProductCode(0);
		return flowAccountResponseDTO;
	}

	private QUERYONLINECALCIOFSRES queryonlinecalciofsresOK () throws DatatypeConfigurationException, ParseException {
		QUERYONLINECALCIOFSRES queryonlinecalciofsres = new QUERYONLINECALCIOFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("QueryOnlineCalc");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		QUERYONLINECALCIOFSRES.FCUBSBODY fcubsbody = new QUERYONLINECALCIOFSRES.FCUBSBODY();
		OnlineCalcFullType queryonlinecalcfulltype = new OnlineCalcFullType();
		queryonlinecalcfulltype.setACCNO("00492502172200217581");
		queryonlinecalcfulltype.setBRN("004");
		queryonlinecalcfulltype.setALTACCNO("00492502172200217581");
		OnlineCalcFullType.ONLINECALCDET onlineCalcFullType = new OnlineCalcFullType.ONLINECALCDET();
		onlineCalcFullType.setCUSTID("10000007");
		onlineCalcFullType.setCUSTNAME("Valenzuela Marin Sofia Alicia");
		onlineCalcFullType.setPRD("9206");
		onlineCalcFullType.setCCY("CLP");
		onlineCalcFullType.setVALDT(this.stringToGregorianCalendar("2022-07-06"));
		onlineCalcFullType.setLIMITDT(this.stringToGregorianCalendar("2022-11-07"));
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc.setCOMPNAME("MAIN_INT");
		clcomponlinecalc.setCOMPTYPE("I");
		clcomponlinecalc.setCCY("CLP");
		clcomponlinecalc.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc1 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc1.setCOMPNAME("PRINCIPAL");
		clcomponlinecalc1.setCOMPTYPE("L");
		clcomponlinecalc1.setCCY("CLP");
		clcomponlinecalc1.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc1);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc2 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc2.setCOMPNAME("INT_PENAL");
		clcomponlinecalc2.setCOMPTYPE("H");
		clcomponlinecalc2.setCCY("CLP");
		clcomponlinecalc2.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc2);
		queryonlinecalcfulltype.setONLINECALCDET(onlineCalcFullType);
		fcubsbody.setQUERYONLINECALCFull(queryonlinecalcfulltype);
		queryonlinecalciofsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("Successfully Retrieved");
		warningType2.getWARNING().add(warningdetailsType2);
		queryonlinecalciofsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		return queryonlinecalciofsres;
	}

	private QUERYONLINECALCIOFSRES queryonlinecalciofsresOKV2 () throws DatatypeConfigurationException, ParseException {
		QUERYONLINECALCIOFSRES queryonlinecalciofsres = new QUERYONLINECALCIOFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("QueryOnlineCalc");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		QUERYONLINECALCIOFSRES.FCUBSBODY fcubsbody = new QUERYONLINECALCIOFSRES.FCUBSBODY();
		OnlineCalcFullType queryonlinecalcfulltype = new OnlineCalcFullType();
		queryonlinecalcfulltype.setACCNO("00492502172200217581");
		queryonlinecalcfulltype.setBRN("004");
		queryonlinecalcfulltype.setALTACCNO("00492502172200217581");
		OnlineCalcFullType.ONLINECALCDET onlineCalcFullType = new OnlineCalcFullType.ONLINECALCDET();
		onlineCalcFullType.setCUSTID("10000007");
		onlineCalcFullType.setCUSTNAME("Valenzuela Marin Sofia Alicia");
		onlineCalcFullType.setPRD("9207");
		onlineCalcFullType.setCCY("CLF");
		onlineCalcFullType.setVALDT(this.stringToGregorianCalendar("2022-07-06"));
		onlineCalcFullType.setLIMITDT(this.stringToGregorianCalendar("2022-11-07"));
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc.setCOMPNAME("MAIN_INT");
		clcomponlinecalc.setCOMPTYPE("I");
		clcomponlinecalc.setCCY("CLP");
		clcomponlinecalc.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc1 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc1.setCOMPNAME("PRINCIPAL");
		clcomponlinecalc1.setCOMPTYPE("L");
		clcomponlinecalc1.setCCY("CLP");
		clcomponlinecalc1.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc1);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc2 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc2.setCOMPNAME("INT_PENAL");
		clcomponlinecalc2.setCOMPTYPE("H");
		clcomponlinecalc2.setCCY("CLP");
		clcomponlinecalc2.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc2);
		queryonlinecalcfulltype.setONLINECALCDET(onlineCalcFullType);
		fcubsbody.setQUERYONLINECALCFull(queryonlinecalcfulltype);
		queryonlinecalciofsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("Successfully Retrieved");
		warningType2.getWARNING().add(warningdetailsType2);
		queryonlinecalciofsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		return queryonlinecalciofsres;
	}

	private QUERYONLINECALCIOFSRES queryonlinecalciofsresOKV3 () throws DatatypeConfigurationException, ParseException {
		QUERYONLINECALCIOFSRES queryonlinecalciofsres = new QUERYONLINECALCIOFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("QueryOnlineCalc");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		QUERYONLINECALCIOFSRES.FCUBSBODY fcubsbody = new QUERYONLINECALCIOFSRES.FCUBSBODY();
		OnlineCalcFullType queryonlinecalcfulltype = new OnlineCalcFullType();
		queryonlinecalcfulltype.setACCNO("00492502172200217581");
		queryonlinecalcfulltype.setBRN("004");
		queryonlinecalcfulltype.setALTACCNO("00492502172200217581");
		OnlineCalcFullType.ONLINECALCDET onlineCalcFullType = new OnlineCalcFullType.ONLINECALCDET();
		onlineCalcFullType.setCUSTID("10000007");
		onlineCalcFullType.setCUSTNAME("Valenzuela Marin Sofia Alicia");
		onlineCalcFullType.setPRD("9207");
		onlineCalcFullType.setCCY("CLF");
		onlineCalcFullType.setVALDT(this.stringToGregorianCalendar("2022-07-06"));
		onlineCalcFullType.setLIMITDT(this.stringToGregorianCalendar("2022-11-07"));
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc.setCOMPNAME("MAIN_FLOAT");
		clcomponlinecalc.setCOMPTYPE("I");
		clcomponlinecalc.setCCY("CLP");
		clcomponlinecalc.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc1 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc1.setCOMPNAME("PRINCIPAL");
		clcomponlinecalc1.setCOMPTYPE("L");
		clcomponlinecalc1.setCCY("CLP");
		clcomponlinecalc1.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc1);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc2 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc2.setCOMPNAME("FLOAT_PENAL");
		clcomponlinecalc2.setCOMPTYPE("H");
		clcomponlinecalc2.setCCY("CLP");
		clcomponlinecalc2.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc2);
		queryonlinecalcfulltype.setONLINECALCDET(onlineCalcFullType);
		fcubsbody.setQUERYONLINECALCFull(queryonlinecalcfulltype);
		queryonlinecalciofsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("Successfully Retrieved");
		warningType2.getWARNING().add(warningdetailsType2);
		queryonlinecalciofsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		return queryonlinecalciofsres;
	}

	private QUERYONLINECALCIOFSRES queryonlinecalciofsresERROR () throws DatatypeConfigurationException, ParseException {
		QUERYONLINECALCIOFSRES queryonlinecalciofsres = new QUERYONLINECALCIOFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("QueryOnlineCalc");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		queryonlinecalciofsres.setFCUBSHEADER(fcubsHeaderType2);
		QUERYONLINECALCIOFSRES.FCUBSBODY fcubsbody = new QUERYONLINECALCIOFSRES.FCUBSBODY();
		OnlineCalcFullType queryonlinecalcfulltype = new OnlineCalcFullType();
		queryonlinecalcfulltype.setACCNO("00492502172200217581");
		queryonlinecalcfulltype.setBRN("004");
		queryonlinecalcfulltype.setALTACCNO("00492502172200217581");
		OnlineCalcFullType.ONLINECALCDET onlineCalcFullType = new OnlineCalcFullType.ONLINECALCDET();
		onlineCalcFullType.setCUSTID("10000007");
		onlineCalcFullType.setCUSTNAME("Valenzuela Marin Sofia Alicia");
		onlineCalcFullType.setPRD("9250");
		onlineCalcFullType.setCCY("CLP");
		onlineCalcFullType.setVALDT(this.stringToGregorianCalendar("2022-07-06"));
		onlineCalcFullType.setLIMITDT(this.stringToGregorianCalendar("2022-11-07"));
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc.setCOMPNAME("MAIN_INT");
		clcomponlinecalc.setCOMPTYPE("I");
		clcomponlinecalc.setCCY("CLP");
		clcomponlinecalc.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc1 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc1.setCOMPNAME("PRINCIPAL");
		clcomponlinecalc1.setCOMPTYPE("L");
		clcomponlinecalc1.setCCY("CLP");
		clcomponlinecalc1.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc1.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc1.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc1);
		OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC clcomponlinecalc2 =
				new OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC();
		clcomponlinecalc2.setCOMPNAME("INT_PENAL");
		clcomponlinecalc2.setCOMPTYPE("H");
		clcomponlinecalc2.setCCY("CLP");
		clcomponlinecalc2.setAMTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTLCY(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTNOTDUE(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTREADJUSTED(BigDecimal.ZERO);
		clcomponlinecalc2.setAMTOVDUELCY(BigDecimal.ZERO);
		clcomponlinecalc2.setADJDUELCY(BigDecimal.ZERO);
		onlineCalcFullType.getCLCOMPONLINECALC().add(clcomponlinecalc2);
		queryonlinecalcfulltype.setONLINECALCDET(onlineCalcFullType);
		fcubsbody.setQUERYONLINECALCFull(queryonlinecalcfulltype);
		queryonlinecalciofsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("ST-SAVE-073");
		warningdetailsType2.setWDESC("ERROR Retrieved");
		warningType2.getWARNING().add(warningdetailsType2);
		queryonlinecalciofsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType errordetailsType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType errordetailsType1 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType();
		errordetailsType1.setECODE("ST-ERROR-052");
		errordetailsType1.setEDESC("ERROR Saved and NOT Authorized");
		errordetailsType.getERROR().add(errordetailsType1);
		queryonlinecalciofsres.getFCUBSBODY().getFCUBSERRORRESP().add(errordetailsType);
		return queryonlinecalciofsres;
	}

	private CREATEMANUALROLLOVERFSFSRES createManualRolloverFsFsResOK() throws DatatypeConfigurationException, ParseException {
		CREATEMANUALROLLOVERFSFSRES createmanualrolloverfsfsres  = new CREATEMANUALROLLOVERFSFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("CreateManualRollover");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		createmanualrolloverfsfsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		createmanualrolloverfsfsres.setFCUBSHEADER(fcubsHeaderType2);
		CREATEMANUALROLLOVERFSFSRES.FCUBSBODY fcubsbody = new CREATEMANUALROLLOVERFSFSRES.FCUBSBODY();
		ManualRolloverFullType manualRolloverFullType = new ManualRolloverFullType();
		manualRolloverFullType.setACCNO("02292792082200007214");
		manualRolloverFullType.setBRN("022");
		manualRolloverFullType.setPROD("9279");
		manualRolloverFullType.setPRODCAT("COMERCIAL");
		manualRolloverFullType.setUSERDEFSTAT("NORM");
		manualRolloverFullType.setALTACCNO("02292792082200007214");
		manualRolloverFullType.setUSERREFNO("022ZSWF2220800D9");
		manualRolloverFullType.setCUSTID("10000007");
		manualRolloverFullType.setBOOKDT(this.stringToGregorianCalendar("2022-07-27"));
		manualRolloverFullType.setVALDT(this.stringToGregorianCalendar("2022-07-27"));
		manualRolloverFullType.setMATDT(this.stringToGregorianCalendar("2022-08-26"));
		manualRolloverFullType.setCCY("CLP");
		manualRolloverFullType.setAMTFINANCED(new BigDecimal("100000"));
		manualRolloverFullType.setNETPRIN(new BigDecimal("100000"));
		manualRolloverFullType.setCOMMITTYP("N");
		manualRolloverFullType.setAUTOMANROLL("M");
		manualRolloverFullType.setSCHBASIS("C");
		manualRolloverFullType.setUDEROLLOVER("C");
		manualRolloverFullType.setROLLOVERTYP("C");
		manualRolloverFullType.setPASSBOOKFAC("N");
		manualRolloverFullType.setATMFAC("N");
		manualRolloverFullType.setTRACKRECEVALIQ("N");
		manualRolloverFullType.setLIQUIDATIONMODE("M");
		manualRolloverFullType.setCHEQUEBOOKFAC("N");
		manualRolloverFullType.setLIQDBACKVALUESCH("N");
		manualRolloverFullType.setLIQCOMPDATESFLG("C");
		manualRolloverFullType.setRETRIESALIQ(new BigDecimal("10"));
		manualRolloverFullType.setPARTIALLIQD("N");
		manualRolloverFullType.setALIQREVPMT("N");
		manualRolloverFullType.setROLLBY("D");
		manualRolloverFullType.setROLLALLOWED("Y");
		manualRolloverFullType.setORIGSTDT(this.stringToGregorianCalendar("2022-06-27"));
		manualRolloverFullType.setPRIMAPPLID("10000007");
		manualRolloverFullType.setPACKCREDIT("N");
		manualRolloverFullType.setTXNSTAT("A");
		manualRolloverFullType.setAUTHSTATS("A");
		manualRolloverFullType.setMAKERID("AUTOUSER3");
		manualRolloverFullType.setMAKERDT("2022-07-28 13:33:06");
		manualRolloverFullType.setCHECHKERID("AUTOUSER3");
		manualRolloverFullType.setCHECKERSTAMP("2022-07-28 13:33:07");
		manualRolloverFullType.setVERNO(new BigDecimal("2"));
		manualRolloverFullType.setPROCESSNO(new BigDecimal("3"));
		manualRolloverFullType.setCALCREQD("N");
		manualRolloverFullType.setRATECODEPREF("M");
		manualRolloverFullType.setALLOWBACKPERIODENTRY("Y");
		manualRolloverFullType.setINTSTMT("Y");
		manualRolloverFullType.setAMTDSBR(new BigDecimal("100000"));
		manualRolloverFullType.setFUNDEDSTAT(new BigDecimal("1000"));
		manualRolloverFullType.setCUTOFFTRANS("Y");
		manualRolloverFullType.setLOANTYPE("L");
		manualRolloverFullType.setSTREQD("N");
		manualRolloverFullType.setLOANAGAINSTSAL("N");
		manualRolloverFullType.setPRODUCTDESC("Credito Tarjetas Vencidas Comerc");
		manualRolloverFullType.setSTATUSCHANGEMODE("A");
		manualRolloverFullType.setAMOUNTBLOCKFLAG("N");
		manualRolloverFullType.setCRPRODAC("2110C0232");
		manualRolloverFullType.setDRPRODAC("2110C0232");
		ManualRolloverFullType.OthrApplicants othrApplicants = new ManualRolloverFullType.OthrApplicants();
		othrApplicants.setCUSTID("10000007");
		othrApplicants.setCUSTNAME("Valenzuela Marin Sofia Alicia");
		othrApplicants.setRESPONSIBILITY("BRW");
		othrApplicants.setLIABILITY(new BigDecimal("100"));
		othrApplicants.setLIABILITYAMT(new BigDecimal("100000"));
		othrApplicants.setEFFECDATE(this.stringToGregorianCalendar("2022-07-27"));
		manualRolloverFullType.getOthrApplicants().add(othrApplicants);
		ManualRolloverFullType.EffecDate effecDate = new ManualRolloverFullType.EffecDate();
		effecDate.setEFFDT(this.stringToGregorianCalendar("2022-07-27"));
		ManualRolloverFullType.EffecDate.UdeVals udeVals = new ManualRolloverFullType.EffecDate.UdeVals();
		udeVals.setUDEID("INTEREST_RATE");
		udeVals.setUDEVAL(BigDecimal.ZERO);
		udeVals.setRESOLVEDVAL(BigDecimal.ZERO);
		udeVals.setRATEBASIS("N");
		effecDate.getUdeVals().add(udeVals);
		ManualRolloverFullType.EffecDate.UdeVals udeVals1 = new ManualRolloverFullType.EffecDate.UdeVals();
		udeVals1.setUDEID("MTO_REC_COB");
		udeVals1.setUDEVAL(BigDecimal.ZERO);
		udeVals1.setRESOLVEDVAL(BigDecimal.ZERO);
		udeVals1.setRATEBASIS("N");
		effecDate.getUdeVals().add(udeVals1);
		ManualRolloverFullType.EffecDate.UdeVals udeVals2 = new ManualRolloverFullType.EffecDate.UdeVals();
		udeVals2.setUDEID("PENAL_MCR_RATE");
		udeVals2.setUDEVAL(BigDecimal.ZERO);
		udeVals2.setRESOLVEDVAL(BigDecimal.ZERO);
		udeVals2.setRATEBASIS("N");
		effecDate.getUdeVals().add(udeVals2);
		manualRolloverFullType.getEffecDate().add(effecDate);
		ManualRolloverFullType.Components components = new ManualRolloverFullType.Components();
		components.setIRRAPPL("N");
		components.setFUNDDURINGINIT("N");
		components.setFUNDDURINGROLL("N");
		components.setCOMPCCY("CLP");
		components.setCOMPNAME("INT_PENAL");
		components.setDRACCBRN("022");
		components.setCRACCBRN("022");
		components.setWAIVE("N");
		components.setVERIFYFUNDS("Y");
		components.setSETTLCCY("CLP");
		components.setCMPTYPE("P");
		components.setMAINCOMP("N");
		components.setSPLINT("N");
		components.setPENALBASISCOMP("TOTAL");
		components.setDRPAYMENTMODE("ACC");
		components.setCRPAYMENTMODE("ACC");
		components.setCRPRODAC("2110C0232");
		components.setDRPRODAC("2110C0232");
		manualRolloverFullType.getComponents().add(components);
		ManualRolloverFullType.Components components1 = new ManualRolloverFullType.Components();
		components1.setIRRAPPL("N");
		components1.setFUNDDURINGINIT("N");
		components1.setFUNDDURINGROLL("N");
		components1.setCOMPCCY("CLP");
		components1.setCOMPNAME("INT_PENAL");
		components1.setDRACCBRN("022");
		components1.setCRACCBRN("022");
		components1.setWAIVE("N");
		components1.setVERIFYFUNDS("Y");
		components1.setSETTLCCY("CLP");
		components1.setCMPTYPE("P");
		components1.setMAINCOMP("Y");
		components1.setSPLINT("N");
		components1.setPENALBASISCOMP("TOTAL");
		components1.setDRPAYMENTMODE("ACC");
		components1.setCRPAYMENTMODE("ACC");
		components1.setCRPRODAC("2110C0232");
		components1.setDRPRODAC("2110C0232");
		ManualRolloverFullType.Components.CompSch compSch = new ManualRolloverFullType.Components.CompSch();
		compSch.setUNIT("B");
		compSch.setSCHENDDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch.setCAPITALIZED("N");
		compSch.setFIRSTDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch.setWAIVERFLG("N");
		compSch.setFREQ(BigDecimal.ONE);
		compSch.setFORMULANAME("F_MAIN_INT_AMORT");
		compSch.setSCHSTARTDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch.setNOOFSCH(BigDecimal.ONE);
		compSch.setSCHTYP("P");
		compSch.setSCHFLG("N");
		components1.getCompSch().add(compSch);
		ManualRolloverFullType.Components.AccSchCmp accSchCmp = new ManualRolloverFullType.Components.AccSchCmp();
		accSchCmp.setSCHSTDT(this.stringToGregorianCalendar("2022-07-27"));
		accSchCmp.setSCHDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp.setGRACEDAYS(BigDecimal.ZERO);
		accSchCmp.setAMTDUE(BigDecimal.ZERO);
		accSchCmp.setAMTSETTL(BigDecimal.ZERO);
		accSchCmp.setSCHFLG("N");
		accSchCmp.setWAIVERFLG("N");
		accSchCmp.setSCHLINK(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp.setCAPITALIZED("N");
		accSchCmp.setPROCESSNO(new BigDecimal("3"));
		accSchCmp.setSCHSTATUS("NORM");
		accSchCmp.setSCHNO(BigDecimal.ONE);
		accSchCmp.setIRRAPPL("N");
		components1.getAccSchCmp().add(accSchCmp);
		ManualRolloverFullType.Components components2 = new ManualRolloverFullType.Components();
		components2.setIRRAPPL("N");
		components2.setFUNDDURINGINIT("N");
		components2.setFUNDDURINGROLL("N");
		components2.setCOMPCCY("CLP");
		components2.setCOMPNAME("PRINCIPAL");
		components2.setDRACCBRN("022");
		components2.setCRACCBRN("022");
		components2.setWAIVE("N");
		components2.setVERIFYFUNDS("Y");
		components2.setSETTLCCY("CLP");
		components2.setCMPTYPE("P");
		components2.setMAINCOMP("Y");
		components2.setSPLINT("N");
		components2.setPENALBASISCOMP("TOTAL");
		components2.setDRPAYMENTMODE("ACC");
		components2.setCRPAYMENTMODE("ACC");
		components2.setCRPRODAC("2110C0232");
		components2.setDRPRODAC("2110C0232");
		ManualRolloverFullType.Components.CompSch compSch1 = new ManualRolloverFullType.Components.CompSch();
		compSch1.setUNIT("D");
		compSch1.setSCHENDDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch1.setAMT(new BigDecimal("100000"));
		compSch1.setCAPITALIZED("N");
		compSch1.setFIRSTDUEDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch1.setWAIVERFLG("N");
		compSch1.setFREQ(BigDecimal.ONE);
		compSch1.setNOOFSCH(BigDecimal.ONE);
		compSch1.setSCHTYP("D");
		compSch1.setSCHFLG("N");
		components2.getCompSch().add(compSch1);
		ManualRolloverFullType.Components.CompSch compSch2 = new ManualRolloverFullType.Components.CompSch();
		compSch2.setUNIT("B");
		compSch2.setSCHENDDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch2.setAMT(new BigDecimal("100000"));
		compSch2.setCAPITALIZED("N");
		compSch2.setFIRSTDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch2.setWAIVERFLG("N");
		compSch2.setFREQ(BigDecimal.ONE);
		compSch2.setSCHSTARTDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch2.setNOOFSCH(BigDecimal.ONE);
		compSch2.setSCHTYP("D");
		compSch2.setSCHFLG("N");
		components2.getCompSch().add(compSch2);
		ManualRolloverFullType.Components.AccSchCmp accSchCmp1 = new ManualRolloverFullType.Components.AccSchCmp();
		accSchCmp1.setSCHSTDT(this.stringToGregorianCalendar("2022-07-27"));
		accSchCmp1.setSCHDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp1.setGRACEDAYS(BigDecimal.ZERO);
		accSchCmp1.setAMTDUE(new BigDecimal("100000"));
		accSchCmp1.setAMTSETTL(BigDecimal.ZERO);
		accSchCmp1.setSCHFLG("N");
		accSchCmp1.setWAIVERFLG("N");
		accSchCmp1.setSCHLINK(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp1.setCAPITALIZED("N");
		accSchCmp1.setPROCESSNO(new BigDecimal("3"));
		accSchCmp1.setSCHSTATUS("NORM");
		accSchCmp1.setSCHNO(BigDecimal.ONE);
		accSchCmp1.setIRRAPPL("N");
		components2.getAccSchCmp().add(accSchCmp1);
		ManualRolloverFullType.Components.Disbursals disbursals = new ManualRolloverFullType.Components.Disbursals();
		disbursals.setACCNO("02292792082200007214");
		disbursals.setBRN("022");
		disbursals.setCOMPNAME("PRINCIPAL");
		disbursals.setSCHSTDT(this.stringToGregorianCalendar("2022-07-27"));
		disbursals.setSCHDUEDT(this.stringToGregorianCalendar("2022-07-27"));
		disbursals.setTOTDISBR(new BigDecimal("100000"));
		disbursals.setSCHLINK(this.stringToGregorianCalendar("2022-07-27"));
		disbursals.setCURDISAMT(BigDecimal.ZERO);
		disbursals.setAMTDISBURSED(new BigDecimal("100000"));
		components2.getDisbursals().add(disbursals);
		manualRolloverFullType.getComponents().add(components2);
		ManualRolloverFullType.Udf udf = new ManualRolloverFullType.Udf();
		udf.setFLDCHAR1("IN");
		udf.setFLDCHAR2("A");
		manualRolloverFullType.setUdf(udf);
		ManualRolloverFullType.Swift swift = new ManualRolloverFullType.Swift();
		swift.setACCNO("02292792082200007214");
		swift.setBRNCODE("022");
		swift.setACCCY("CLP");
		manualRolloverFullType.setSwift(swift);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar.setFIELDCHAR1("IN");
		clvwsAccountUdfChar.setFIELDNAME("Clasificacion SBIF del credito");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar1 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar1.setFIELDCHAR1("A");
		clvwsAccountUdfChar1.setFIELDNAME("Expresion de la tasa");
		clvwsAccountUdfChar1.setDESCRIPTION("Anual");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar1);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar2 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar2.setFIELDNAME("Sistema de proveniencia");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar2);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar3 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar3.setFIELDNAME("Codigo de sucursal Origen");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar3);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar4 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar4.setFIELDNAME("Identificador de sub-clase de la operaciÃ³n");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar4);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar5 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar5.setFIELDNAME("Llave del credito Origen");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar5);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum.setFIELDVALUE(BigDecimal.ONE);
		clvwsAccountUdfNum.setLBLFIELDNUM("Destino del credito otorgado");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum1 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum1.setFIELDVALUE(BigDecimal.ZERO);
		clvwsAccountUdfNum1.setLBLFIELDNUM("Titulo ejecutivo respaldatorio del credito");
		clvwsAccountUdfNum1.setDESCRIPTION("Sin Informacion");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum1);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum2 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum2.setFIELDVALUE(BigDecimal.ZERO);
		clvwsAccountUdfNum2.setLBLFIELDNUM("Tipo de garantia asociado al credito");
		clvwsAccountUdfNum2.setDESCRIPTION("SIN GARANTIA");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum2);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum3 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum3.setLBLFIELDNUM("Valor tasa Costo fondo");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum3);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum4 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum2.setFIELDVALUE(new BigDecimal("30"));
		clvwsAccountUdfNum4.setLBLFIELDNUM("Plazo promedio ponderado del credito");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum4);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum5 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum5.setLBLFIELDNUM("Monto original del credito");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum5);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum6 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum6.setLBLFIELDNUM("Codigo de producto Original");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum6);
		ManualRolloverFullType.ClvwsAccountUdfDate clvwsAccountUdfDate =  new ManualRolloverFullType.ClvwsAccountUdfDate();
		clvwsAccountUdfDate.setLBLFIELDDATE("Fecha que indica que no permite cancelar por caja");
		manualRolloverFullType.getClvwsAccountUdfDate().add(clvwsAccountUdfDate);
		ManualRolloverFullType.ClvwsAccountUdfDate clvwsAccountUdfDate1 =  new ManualRolloverFullType.ClvwsAccountUdfDate();
		clvwsAccountUdfDate1.setLBLFIELDDATE("Fecha de Castigo - Stock");
		manualRolloverFullType.getClvwsAccountUdfDate().add(clvwsAccountUdfDate1);
		ManualRolloverFullType.AccountRoll accountRoll = new ManualRolloverFullType.AccountRoll();
		accountRoll.setEXECUTIONDATE(this.stringToGregorianCalendar("2022-08-27"));
		accountRoll.setVALUEDATE(this.stringToGregorianCalendar("2022-07-27"));
		accountRoll.setPRODUCTCODE("9279");
		accountRoll.setCURRENCY("CLP");
		accountRoll.setCUSTOMERID("10000007");
		accountRoll.setNETNEGAMT(BigDecimal.ZERO);
		ManualRolloverFullType.AccountRoll.RollComponents rollComponents =
				new ManualRolloverFullType.AccountRoll.RollComponents();
		rollComponents.setCOMPONENTNAME("MAIN_INT");
		rollComponents.setAMOUNTOUTSTANDING(BigDecimal.ZERO);
		accountRoll.getRollComponents().add(rollComponents);
		ManualRolloverFullType.AccountRoll.RollComponents rollComponents1 =
				new ManualRolloverFullType.AccountRoll.RollComponents();
		rollComponents1.setCOMPONENTNAME("PRINCIPAL");
		rollComponents1.setAMOUNTOUTSTANDING(new BigDecimal("100000"));
		rollComponents1.setLIQDTNAMT(BigDecimal.ZERO);
		accountRoll.getRollComponents().add(rollComponents1);
		ManualRolloverFullType.AccountRoll.DrollSettlements drollSettlements =
				new ManualRolloverFullType.AccountRoll.DrollSettlements();
		drollSettlements.setPAYMENTMODE("ACC");
		drollSettlements.setSTTLCCY("CLP");
		drollSettlements.setAMTSETTL(BigDecimal.ZERO);
		drollSettlements.setEXCHANGERATE(BigDecimal.ONE);
		drollSettlements.setLOANCCYEQV(BigDecimal.ZERO);
		drollSettlements.setSTTLBRN("022");
		drollSettlements.setSTTLACC("2110C0232");
		accountRoll.getDrollSettlements().add(drollSettlements);
		ManualRolloverFullType.AccountRoll.DrollSettlements drollSettlements1 =
				new ManualRolloverFullType.AccountRoll.DrollSettlements();
		drollSettlements1.setPAYMENTMODE("ACC");
		drollSettlements1.setSTTLCCY("USD");
		drollSettlements1.setAMTSETTL(BigDecimal.ZERO);
		drollSettlements1.setEXCHANGERATE(BigDecimal.ONE);
		drollSettlements1.setLOANCCYEQV(BigDecimal.ZERO);
		drollSettlements1.setSTTLBRN("022");
		drollSettlements1.setSTTLACC("2110C0232");
		accountRoll.getDrollSettlements().add(drollSettlements1);
		manualRolloverFullType.setAccountRoll(accountRoll);
		ManualRolloverFullType.HolPref holPref = new ManualRolloverFullType.HolPref();
		holPref.setBRANCHCODE("022");
		holPref.setIGNOREHOLIDAYS("N");
		holPref.setMOVEACROSSMONTH("Y");
		holPref.setSCHEDULEMOVEMENT("N");
		holPref.setCASCADESCHEDULES("N");
		holPref.setCONSIDERBRANCHHOLIDAYSCH("N");
		holPref.setCONSIDERBRANCHHOLIDAYMAT("N");
		holPref.setIGNOREHOLIDAYSMATVALDT("N");
		holPref.setMMDAMMATVLDT("N");
		holPref.setAPPLYCONTRACTHOLCCY("N");
		holPref.setAPPLYCONTRACTHOLCCYMAT("N");
		holPref.setAPPLYLOCALHOLCCY("N");
		holPref.setAPPLYFACILITYHOLCCYMAT("N");
		holPref.setAPPLYCONTRACTHOLCCYMAT("N");
		holPref.setAPPLYLOCALHOLCCYMAT("N");
		holPref.setPAYMENTSCH("Y");
		holPref.setIGNOREHOLIDAYSREV("N");
		holPref.setMOVEACROSSMONTHREV("N");
		holPref.setCASCADESCEDULESREV("N");
		holPref.setACCOUNTNUMBER("02292792082200007214");
		manualRolloverFullType.setHolPref(holPref);
		fcubsbody.setAccountMasterFull(manualRolloverFullType);
		createmanualrolloverfsfsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType.setWCODE("CL-ACC-916");
		warningdetailsType.setWDESC("Settlement instruction maintenance is not available");
		warningType.getWARNING().add(warningdetailsType);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType1 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType1.setWCODE("CL-CALC04");
		warningdetailsType1.setWDESC("Overriding the User defined schedule amount provided at Contract");
		warningType.getWARNING().add(warningdetailsType1);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("CL-OBJ-155");
		warningdetailsType2.setWDESC("Value for UDE INTEREST_RATE for the effective date: 27-JUL-22 is zero. Continue?");
		warningType.getWARNING().add(warningdetailsType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType3 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType3.setWCODE("CL-OBJ-155");
		warningdetailsType3.setWDESC("Value for UDE MTO_REC_COB for the effective date: 27-JUL-22 is zero. Continue?");
		warningType.getWARNING().add(warningdetailsType3);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType4 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType4.setWCODE("CL-OBJ-155");
		warningdetailsType4.setWDESC("Value for UDE PENAL_MCR_RATE for the effective date: 27-JUL-22 is zero. Continue?");
		warningType.getWARNING().add(warningdetailsType4);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType5 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType5.setWCODE("ST-SAVE-052");
		warningdetailsType5.setWDESC("Successfully Saved and Authorized");
		warningType.getWARNING().add(warningdetailsType5);
		createmanualrolloverfsfsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType);
		return createmanualrolloverfsfsres;
	}

	private CREATEMANUALROLLOVERFSFSRES createManualRolloverFsFsResERROR() throws DatatypeConfigurationException, ParseException {
		CREATEMANUALROLLOVERFSFSRES createmanualrolloverfsfsres  = new CREATEMANUALROLLOVERFSFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("CreateManualRollover");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		createmanualrolloverfsfsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		createmanualrolloverfsfsres.setFCUBSHEADER(fcubsHeaderType2);
		CREATEMANUALROLLOVERFSFSRES.FCUBSBODY fcubsbody = new CREATEMANUALROLLOVERFSFSRES.FCUBSBODY();
		ManualRolloverFullType manualRolloverFullType = new ManualRolloverFullType();
		manualRolloverFullType.setACCNO("02292792082200007214");
		manualRolloverFullType.setBRN("022");
		manualRolloverFullType.setPROD("9279");
		manualRolloverFullType.setPRODCAT("COMERCIAL");
		manualRolloverFullType.setUSERDEFSTAT("NORM");
		manualRolloverFullType.setALTACCNO("02292792082200007214");
		manualRolloverFullType.setUSERREFNO("022ZSWF2220800D9");
		manualRolloverFullType.setCUSTID("10000007");
		manualRolloverFullType.setBOOKDT(this.stringToGregorianCalendar("2022-07-27"));
		manualRolloverFullType.setVALDT(this.stringToGregorianCalendar("2022-07-27"));
		manualRolloverFullType.setMATDT(this.stringToGregorianCalendar("2022-08-26"));
		manualRolloverFullType.setCCY("CLP");
		manualRolloverFullType.setAMTFINANCED(new BigDecimal("100000"));
		manualRolloverFullType.setNETPRIN(new BigDecimal("100000"));
		manualRolloverFullType.setCOMMITTYP("N");
		manualRolloverFullType.setAUTOMANROLL("M");
		manualRolloverFullType.setSCHBASIS("C");
		manualRolloverFullType.setUDEROLLOVER("C");
		manualRolloverFullType.setROLLOVERTYP("C");
		manualRolloverFullType.setPASSBOOKFAC("N");
		manualRolloverFullType.setATMFAC("N");
		manualRolloverFullType.setTRACKRECEVALIQ("N");
		manualRolloverFullType.setLIQUIDATIONMODE("M");
		manualRolloverFullType.setCHEQUEBOOKFAC("N");
		manualRolloverFullType.setLIQDBACKVALUESCH("N");
		manualRolloverFullType.setLIQCOMPDATESFLG("C");
		manualRolloverFullType.setRETRIESALIQ(new BigDecimal("10"));
		manualRolloverFullType.setPARTIALLIQD("N");
		manualRolloverFullType.setALIQREVPMT("N");
		manualRolloverFullType.setROLLBY("D");
		manualRolloverFullType.setROLLALLOWED("Y");
		manualRolloverFullType.setORIGSTDT(this.stringToGregorianCalendar("2022-06-27"));
		manualRolloverFullType.setPRIMAPPLID("10000007");
		manualRolloverFullType.setPACKCREDIT("N");
		manualRolloverFullType.setTXNSTAT("A");
		manualRolloverFullType.setAUTHSTATS("A");
		manualRolloverFullType.setMAKERID("AUTOUSER3");
		manualRolloverFullType.setMAKERDT("2022-07-28 13:33:06");
		manualRolloverFullType.setCHECHKERID("AUTOUSER3");
		manualRolloverFullType.setCHECKERSTAMP("2022-07-28 13:33:07");
		manualRolloverFullType.setVERNO(new BigDecimal("2"));
		manualRolloverFullType.setPROCESSNO(new BigDecimal("3"));
		manualRolloverFullType.setCALCREQD("N");
		manualRolloverFullType.setRATECODEPREF("M");
		manualRolloverFullType.setALLOWBACKPERIODENTRY("Y");
		manualRolloverFullType.setINTSTMT("Y");
		manualRolloverFullType.setAMTDSBR(new BigDecimal("100000"));
		manualRolloverFullType.setFUNDEDSTAT(new BigDecimal("1000"));
		manualRolloverFullType.setCUTOFFTRANS("Y");
		manualRolloverFullType.setLOANTYPE("L");
		manualRolloverFullType.setSTREQD("N");
		manualRolloverFullType.setLOANAGAINSTSAL("N");
		manualRolloverFullType.setPRODUCTDESC("Credito Tarjetas Vencidas Comerc");
		manualRolloverFullType.setSTATUSCHANGEMODE("A");
		manualRolloverFullType.setAMOUNTBLOCKFLAG("N");
		manualRolloverFullType.setCRPRODAC("2110C0232");
		manualRolloverFullType.setDRPRODAC("2110C0232");
		ManualRolloverFullType.OthrApplicants othrApplicants = new ManualRolloverFullType.OthrApplicants();
		othrApplicants.setCUSTID("10000007");
		othrApplicants.setCUSTNAME("Valenzuela Marin Sofia Alicia");
		othrApplicants.setRESPONSIBILITY("BRW");
		othrApplicants.setLIABILITY(new BigDecimal("100"));
		othrApplicants.setLIABILITYAMT(new BigDecimal("100000"));
		othrApplicants.setEFFECDATE(this.stringToGregorianCalendar("2022-07-27"));
		manualRolloverFullType.getOthrApplicants().add(othrApplicants);
		ManualRolloverFullType.EffecDate effecDate = new ManualRolloverFullType.EffecDate();
		effecDate.setEFFDT(this.stringToGregorianCalendar("2022-07-27"));
		ManualRolloverFullType.EffecDate.UdeVals udeVals = new ManualRolloverFullType.EffecDate.UdeVals();
		udeVals.setUDEID("INTEREST_RATE");
		udeVals.setUDEVAL(BigDecimal.ZERO);
		udeVals.setRESOLVEDVAL(BigDecimal.ZERO);
		udeVals.setRATEBASIS("N");
		effecDate.getUdeVals().add(udeVals);
		ManualRolloverFullType.EffecDate.UdeVals udeVals1 = new ManualRolloverFullType.EffecDate.UdeVals();
		udeVals1.setUDEID("MTO_REC_COB");
		udeVals1.setUDEVAL(BigDecimal.ZERO);
		udeVals1.setRESOLVEDVAL(BigDecimal.ZERO);
		udeVals1.setRATEBASIS("N");
		effecDate.getUdeVals().add(udeVals1);
		ManualRolloverFullType.EffecDate.UdeVals udeVals2 = new ManualRolloverFullType.EffecDate.UdeVals();
		udeVals2.setUDEID("PENAL_MCR_RATE");
		udeVals2.setUDEVAL(BigDecimal.ZERO);
		udeVals2.setRESOLVEDVAL(BigDecimal.ZERO);
		udeVals2.setRATEBASIS("N");
		effecDate.getUdeVals().add(udeVals2);
		manualRolloverFullType.getEffecDate().add(effecDate);
		ManualRolloverFullType.Components components = new ManualRolloverFullType.Components();
		components.setIRRAPPL("N");
		components.setFUNDDURINGINIT("N");
		components.setFUNDDURINGROLL("N");
		components.setCOMPCCY("CLP");
		components.setCOMPNAME("INT_PENAL");
		components.setDRACCBRN("022");
		components.setCRACCBRN("022");
		components.setWAIVE("N");
		components.setVERIFYFUNDS("Y");
		components.setSETTLCCY("CLP");
		components.setCMPTYPE("P");
		components.setMAINCOMP("N");
		components.setSPLINT("N");
		components.setPENALBASISCOMP("TOTAL");
		components.setDRPAYMENTMODE("ACC");
		components.setCRPAYMENTMODE("ACC");
		components.setCRPRODAC("2110C0232");
		components.setDRPRODAC("2110C0232");
		manualRolloverFullType.getComponents().add(components);
		ManualRolloverFullType.Components components1 = new ManualRolloverFullType.Components();
		components1.setIRRAPPL("N");
		components1.setFUNDDURINGINIT("N");
		components1.setFUNDDURINGROLL("N");
		components1.setCOMPCCY("CLP");
		components1.setCOMPNAME("INT_PENAL");
		components1.setDRACCBRN("022");
		components1.setCRACCBRN("022");
		components1.setWAIVE("N");
		components1.setVERIFYFUNDS("Y");
		components1.setSETTLCCY("CLP");
		components1.setCMPTYPE("P");
		components1.setMAINCOMP("Y");
		components1.setSPLINT("N");
		components1.setPENALBASISCOMP("TOTAL");
		components1.setDRPAYMENTMODE("ACC");
		components1.setCRPAYMENTMODE("ACC");
		components1.setCRPRODAC("2110C0232");
		components1.setDRPRODAC("2110C0232");
		ManualRolloverFullType.Components.CompSch compSch = new ManualRolloverFullType.Components.CompSch();
		compSch.setUNIT("B");
		compSch.setSCHENDDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch.setCAPITALIZED("N");
		compSch.setFIRSTDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch.setWAIVERFLG("N");
		compSch.setFREQ(BigDecimal.ONE);
		compSch.setFORMULANAME("F_MAIN_INT_AMORT");
		compSch.setSCHSTARTDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch.setNOOFSCH(BigDecimal.ONE);
		compSch.setSCHTYP("P");
		compSch.setSCHFLG("N");
		components1.getCompSch().add(compSch);
		ManualRolloverFullType.Components.AccSchCmp accSchCmp = new ManualRolloverFullType.Components.AccSchCmp();
		accSchCmp.setSCHSTDT(this.stringToGregorianCalendar("2022-07-27"));
		accSchCmp.setSCHDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp.setGRACEDAYS(BigDecimal.ZERO);
		accSchCmp.setAMTDUE(BigDecimal.ZERO);
		accSchCmp.setAMTSETTL(BigDecimal.ZERO);
		accSchCmp.setSCHFLG("N");
		accSchCmp.setWAIVERFLG("N");
		accSchCmp.setSCHLINK(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp.setCAPITALIZED("N");
		accSchCmp.setPROCESSNO(new BigDecimal("3"));
		accSchCmp.setSCHSTATUS("NORM");
		accSchCmp.setSCHNO(BigDecimal.ONE);
		accSchCmp.setIRRAPPL("N");
		components1.getAccSchCmp().add(accSchCmp);
		ManualRolloverFullType.Components components2 = new ManualRolloverFullType.Components();
		components2.setIRRAPPL("N");
		components2.setFUNDDURINGINIT("N");
		components2.setFUNDDURINGROLL("N");
		components2.setCOMPCCY("CLP");
		components2.setCOMPNAME("PRINCIPAL");
		components2.setDRACCBRN("022");
		components2.setCRACCBRN("022");
		components2.setWAIVE("N");
		components2.setVERIFYFUNDS("Y");
		components2.setSETTLCCY("CLP");
		components2.setCMPTYPE("P");
		components2.setMAINCOMP("Y");
		components2.setSPLINT("N");
		components2.setPENALBASISCOMP("TOTAL");
		components2.setDRPAYMENTMODE("ACC");
		components2.setCRPAYMENTMODE("ACC");
		components2.setCRPRODAC("2110C0232");
		components2.setDRPRODAC("2110C0232");
		ManualRolloverFullType.Components.CompSch compSch1 = new ManualRolloverFullType.Components.CompSch();
		compSch1.setUNIT("D");
		compSch1.setSCHENDDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch1.setAMT(new BigDecimal("100000"));
		compSch1.setCAPITALIZED("N");
		compSch1.setFIRSTDUEDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch1.setWAIVERFLG("N");
		compSch1.setFREQ(BigDecimal.ONE);
		compSch1.setNOOFSCH(BigDecimal.ONE);
		compSch1.setSCHTYP("D");
		compSch1.setSCHFLG("N");
		components2.getCompSch().add(compSch1);
		ManualRolloverFullType.Components.CompSch compSch2 = new ManualRolloverFullType.Components.CompSch();
		compSch2.setUNIT("B");
		compSch2.setSCHENDDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch2.setAMT(new BigDecimal("100000"));
		compSch2.setCAPITALIZED("N");
		compSch2.setFIRSTDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		compSch2.setWAIVERFLG("N");
		compSch2.setFREQ(BigDecimal.ONE);
		compSch2.setSCHSTARTDT(this.stringToGregorianCalendar("2022-07-27"));
		compSch2.setNOOFSCH(BigDecimal.ONE);
		compSch2.setSCHTYP("D");
		compSch2.setSCHFLG("N");
		components2.getCompSch().add(compSch2);
		ManualRolloverFullType.Components.AccSchCmp accSchCmp1 = new ManualRolloverFullType.Components.AccSchCmp();
		accSchCmp1.setSCHSTDT(this.stringToGregorianCalendar("2022-07-27"));
		accSchCmp1.setSCHDUEDT(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp1.setGRACEDAYS(BigDecimal.ZERO);
		accSchCmp1.setAMTDUE(new BigDecimal("100000"));
		accSchCmp1.setAMTSETTL(BigDecimal.ZERO);
		accSchCmp1.setSCHFLG("N");
		accSchCmp1.setWAIVERFLG("N");
		accSchCmp1.setSCHLINK(this.stringToGregorianCalendar("2022-08-26"));
		accSchCmp1.setCAPITALIZED("N");
		accSchCmp1.setPROCESSNO(new BigDecimal("3"));
		accSchCmp1.setSCHSTATUS("NORM");
		accSchCmp1.setSCHNO(BigDecimal.ONE);
		accSchCmp1.setIRRAPPL("N");
		components2.getAccSchCmp().add(accSchCmp1);
		ManualRolloverFullType.Components.Disbursals disbursals = new ManualRolloverFullType.Components.Disbursals();
		disbursals.setACCNO("02292792082200007214");
		disbursals.setBRN("022");
		disbursals.setCOMPNAME("PRINCIPAL");
		disbursals.setSCHSTDT(this.stringToGregorianCalendar("2022-07-27"));
		disbursals.setSCHDUEDT(this.stringToGregorianCalendar("2022-07-27"));
		disbursals.setTOTDISBR(new BigDecimal("100000"));
		disbursals.setSCHLINK(this.stringToGregorianCalendar("2022-07-27"));
		disbursals.setCURDISAMT(BigDecimal.ZERO);
		disbursals.setAMTDISBURSED(new BigDecimal("100000"));
		components2.getDisbursals().add(disbursals);
		manualRolloverFullType.getComponents().add(components2);
		ManualRolloverFullType.Udf udf = new ManualRolloverFullType.Udf();
		udf.setFLDCHAR1("IN");
		udf.setFLDCHAR2("A");
		manualRolloverFullType.setUdf(udf);
		ManualRolloverFullType.Swift swift = new ManualRolloverFullType.Swift();
		swift.setACCNO("02292792082200007214");
		swift.setBRNCODE("022");
		swift.setACCCY("CLP");
		manualRolloverFullType.setSwift(swift);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar.setFIELDCHAR1("IN");
		clvwsAccountUdfChar.setFIELDNAME("Clasificacion SBIF del credito");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar1 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar1.setFIELDCHAR1("A");
		clvwsAccountUdfChar1.setFIELDNAME("Expresion de la tasa");
		clvwsAccountUdfChar1.setDESCRIPTION("Anual");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar1);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar2 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar2.setFIELDNAME("Sistema de proveniencia");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar2);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar3 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar3.setFIELDNAME("Codigo de sucursal Origen");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar3);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar4 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar4.setFIELDNAME("Identificador de sub-clase de la operaciÃ³n");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar4);
		ManualRolloverFullType.ClvwsAccountUdfChar clvwsAccountUdfChar5 = new ManualRolloverFullType.ClvwsAccountUdfChar();
		clvwsAccountUdfChar5.setFIELDNAME("Llave del credito Origen");
		manualRolloverFullType.getClvwsAccountUdfChar().add(clvwsAccountUdfChar5);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum.setFIELDVALUE(BigDecimal.ONE);
		clvwsAccountUdfNum.setLBLFIELDNUM("Destino del credito otorgado");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum1 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum1.setFIELDVALUE(BigDecimal.ZERO);
		clvwsAccountUdfNum1.setLBLFIELDNUM("Titulo ejecutivo respaldatorio del credito");
		clvwsAccountUdfNum1.setDESCRIPTION("Sin Informacion");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum1);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum2 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum2.setFIELDVALUE(BigDecimal.ZERO);
		clvwsAccountUdfNum2.setLBLFIELDNUM("Tipo de garantia asociado al credito");
		clvwsAccountUdfNum2.setDESCRIPTION("SIN GARANTIA");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum2);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum3 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum3.setLBLFIELDNUM("Valor tasa Costo fondo");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum3);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum4 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum2.setFIELDVALUE(new BigDecimal("30"));
		clvwsAccountUdfNum4.setLBLFIELDNUM("Plazo promedio ponderado del credito");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum4);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum5 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum5.setLBLFIELDNUM("Monto original del credito");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum5);
		ManualRolloverFullType.ClvwsAccountUdfNum clvwsAccountUdfNum6 = new ManualRolloverFullType.ClvwsAccountUdfNum();
		clvwsAccountUdfNum6.setLBLFIELDNUM("Codigo de producto Original");
		manualRolloverFullType.getClvwsAccountUdfNum().add(clvwsAccountUdfNum6);
		ManualRolloverFullType.ClvwsAccountUdfDate clvwsAccountUdfDate =  new ManualRolloverFullType.ClvwsAccountUdfDate();
		clvwsAccountUdfDate.setLBLFIELDDATE("Fecha que indica que no permite cancelar por caja");
		manualRolloverFullType.getClvwsAccountUdfDate().add(clvwsAccountUdfDate);
		ManualRolloverFullType.ClvwsAccountUdfDate clvwsAccountUdfDate1 =  new ManualRolloverFullType.ClvwsAccountUdfDate();
		clvwsAccountUdfDate1.setLBLFIELDDATE("Fecha de Castigo - Stock");
		manualRolloverFullType.getClvwsAccountUdfDate().add(clvwsAccountUdfDate1);
		ManualRolloverFullType.AccountRoll accountRoll = new ManualRolloverFullType.AccountRoll();
		accountRoll.setEXECUTIONDATE(this.stringToGregorianCalendar("2022-08-27"));
		accountRoll.setVALUEDATE(this.stringToGregorianCalendar("2022-07-27"));
		accountRoll.setPRODUCTCODE("9279");
		accountRoll.setCURRENCY("CLP");
		accountRoll.setCUSTOMERID("10000007");
		accountRoll.setNETNEGAMT(BigDecimal.ZERO);
		ManualRolloverFullType.AccountRoll.RollComponents rollComponents =
				new ManualRolloverFullType.AccountRoll.RollComponents();
		rollComponents.setCOMPONENTNAME("MAIN_INT");
		rollComponents.setAMOUNTOUTSTANDING(BigDecimal.ZERO);
		accountRoll.getRollComponents().add(rollComponents);
		ManualRolloverFullType.AccountRoll.RollComponents rollComponents1 =
				new ManualRolloverFullType.AccountRoll.RollComponents();
		rollComponents1.setCOMPONENTNAME("PRINCIPAL");
		rollComponents1.setAMOUNTOUTSTANDING(new BigDecimal("100000"));
		rollComponents1.setLIQDTNAMT(BigDecimal.ZERO);
		accountRoll.getRollComponents().add(rollComponents1);
		ManualRolloverFullType.AccountRoll.DrollSettlements drollSettlements =
				new ManualRolloverFullType.AccountRoll.DrollSettlements();
		drollSettlements.setPAYMENTMODE("ACC");
		drollSettlements.setSTTLCCY("CLP");
		drollSettlements.setAMTSETTL(BigDecimal.ZERO);
		drollSettlements.setEXCHANGERATE(BigDecimal.ONE);
		drollSettlements.setLOANCCYEQV(BigDecimal.ZERO);
		drollSettlements.setSTTLBRN("022");
		drollSettlements.setSTTLACC("2110C0232");
		accountRoll.getDrollSettlements().add(drollSettlements);
		manualRolloverFullType.setAccountRoll(accountRoll);
		ManualRolloverFullType.HolPref holPref = new ManualRolloverFullType.HolPref();
		holPref.setBRANCHCODE("022");
		holPref.setIGNOREHOLIDAYS("N");
		holPref.setMOVEACROSSMONTH("Y");
		holPref.setSCHEDULEMOVEMENT("N");
		holPref.setCASCADESCHEDULES("N");
		holPref.setCONSIDERBRANCHHOLIDAYSCH("N");
		holPref.setCONSIDERBRANCHHOLIDAYMAT("N");
		holPref.setIGNOREHOLIDAYSMATVALDT("N");
		holPref.setMMDAMMATVLDT("N");
		holPref.setAPPLYCONTRACTHOLCCY("N");
		holPref.setAPPLYCONTRACTHOLCCYMAT("N");
		holPref.setAPPLYLOCALHOLCCY("N");
		holPref.setAPPLYFACILITYHOLCCYMAT("N");
		holPref.setAPPLYCONTRACTHOLCCYMAT("N");
		holPref.setAPPLYLOCALHOLCCYMAT("N");
		holPref.setPAYMENTSCH("Y");
		holPref.setIGNOREHOLIDAYSREV("N");
		holPref.setMOVEACROSSMONTHREV("N");
		holPref.setCASCADESCEDULESREV("N");
		holPref.setACCOUNTNUMBER("02292792082200007214");
		manualRolloverFullType.setHolPref(holPref);
		fcubsbody.setAccountMasterFull(manualRolloverFullType);
		createmanualrolloverfsfsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType.setWCODE("CL-ACC-916");
		warningdetailsType.setWDESC("Settlement instruction maintenance is not available");
		warningType.getWARNING().add(warningdetailsType);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType1 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType1.setWCODE("CL-CALC04");
		warningdetailsType1.setWDESC("Overriding the User defined schedule amount provided at Contract");
		warningType.getWARNING().add(warningdetailsType1);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType2.setWCODE("CL-OBJ-155");
		warningdetailsType2.setWDESC("Value for UDE INTEREST_RATE for the effective date: 27-JUL-22 is zero. Continue?");
		warningType.getWARNING().add(warningdetailsType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType3 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType3.setWCODE("CL-OBJ-155");
		warningdetailsType3.setWDESC("Value for UDE MTO_REC_COB for the effective date: 27-JUL-22 is zero. Continue?");
		warningType.getWARNING().add(warningdetailsType3);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType4 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType4.setWCODE("CL-OBJ-155");
		warningdetailsType4.setWDESC("Value for UDE PENAL_MCR_RATE for the effective date: 27-JUL-22 is zero. Continue?");
		warningType.getWARNING().add(warningdetailsType4);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType5 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType5.setWCODE("ST-SAVE-052");
		warningdetailsType5.setWDESC("Successfully Saved and Authorized");
		warningType.getWARNING().add(warningdetailsType5);
		createmanualrolloverfsfsres.getFCUBSBODY().getFCUBSWARNINGRESP().add(warningType);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType errordetailsType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType errordetailsType1 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType();
		errordetailsType1.setECODE("ST-ERROR-052");
		errordetailsType1.setEDESC("ERROR Saved and NOT Authorized");
		errordetailsType.getERROR().add(errordetailsType1);
		createmanualrolloverfsfsres.getFCUBSBODY().getFCUBSERRORRESP().add(errordetailsType);
		return createmanualrolloverfsfsres;
	}

	private QUERYTXNSTATUSIOFSRES querytxnstatusiofsresOK() {
		QUERYTXNSTATUSIOFSRES querytxnstatusiofsres = new QUERYTXNSTATUSIOFSRES();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType fcubsHeaderType2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType();
		fcubsHeaderType2.setSOURCE("PCOMERCIAL");
		fcubsHeaderType2.setUBSCOMP(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.UBSCOMPType.FCUBS);
		fcubsHeaderType2.setMSGID("BTA202305120756166150668109729");
		fcubsHeaderType2.setCORRELID("BTA202305120756166150668109729");
		fcubsHeaderType2.setUSERID("ONLTHANOS");
		fcubsHeaderType2.setENTITY("null");
		fcubsHeaderType2.setBRANCH("290");
		fcubsHeaderType2.setMODULEID("LC");
		fcubsHeaderType2.setSERVICE("FCUBSCLService");
		fcubsHeaderType2.setOPERATION("CreateManualRollover");
		fcubsHeaderType2.setDESTINATION("PCOMERCIAL");
		fcubsHeaderType2.setFUNCTIONID("CSDTRNST");
		fcubsHeaderType2.setACTION("EXECUTEQUERY");
		fcubsHeaderType2.setMSGSTAT(cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.MsgStatType.SUCCESS);
		querytxnstatusiofsres.setFCUBSHEADER(fcubsHeaderType2);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL addl2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM param2 =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.FCUBSHEADERType.ADDL.PARAM();
		param2.setNAME("SMS_ID");
		param2.setVALUE("tguerrerom");
		fcubsHeaderType2.setADDL(addl2);
		fcubsHeaderType2.getADDL().getPARAM().add(param2);
		querytxnstatusiofsres.setFCUBSHEADER(fcubsHeaderType2);
		QUERYTXNSTATUSIOFSRES.FCUBSBODY fcubsbody = new QUERYTXNSTATUSIOFSRES.FCUBSBODY();
		TxnStatusFullType txnStatusFullType = new TxnStatusFullType();
		txnStatusFullType.setQTXNID("TXNID_2303211900006");
		txnStatusFullType.setSTATUS("A");
		txnStatusFullType.setAUTHSTAT("U");
		txnStatusFullType.setTXNF("S");
		fcubsbody.setREPLYTXNIDFull(txnStatusFullType);
		querytxnstatusiofsres.setFCUBSBODY(fcubsbody);
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType();
		cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warningdetailsType =
				new cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType();
		warningdetailsType.setWCODE("CL-ACC-916");
		warningdetailsType.setWDESC("Settlement instruction maintenance is not available");
		warningType.getWARNING().add(warningdetailsType);
		return querytxnstatusiofsres;
	}

	private RenovarCreditoRs renovarCreditoRs() {
		RenovarCreditoRs renovacionResponse = new RenovarCreditoRs();
		renovacionResponse.setCodigoRespuesta(SUCCESS);
		return renovacionResponse;
	}

	private ReversarRenovacionRs reversarRenovacionRs() {
		ReversarRenovacionRs renovacionResponse = new ReversarRenovacionRs();
		renovacionResponse.setCodigoRespuesta(SUCCESS);
		return renovacionResponse;
	}

	private RenovarCreditoRs renovarCreditoRsError() {
		RenovarCreditoRs renovacionResponse = new RenovarCreditoRs();
		renovacionResponse.setCodigoRespuesta(RESULTADO_ESTADO_ERROR);
		return renovacionResponse;
	}

	private XMLGregorianCalendar stringToGregorianCalendar(String fecha) throws DatatypeConfigurationException, ParseException {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		Date date = dateFormat.parse(fecha);
		GregorianCalendar gregorianCalendar = new GregorianCalendar();
		gregorianCalendar.setTime(date);
		return DatatypeFactory.newInstance().newXMLGregorianCalendar(gregorianCalendar);
	}
}
