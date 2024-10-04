package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.controllers;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.Application;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.TestConfiguration;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.WireMockConfig;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.AvisoCobroBGCreditoService;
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

import javax.xml.datatype.DatatypeConfigurationException;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = Application.class)
@ContextConfiguration(classes = { TestConfiguration.class, WireMockConfig.class})
@TestPropertySources({@TestPropertySource("classpath:ms-prd-cdto-aviso-cobro-bdg.properties")})
@DirtiesContext
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
public class AvisoCobroBGCreditoControllerTest {
    @Mock
    private Environment env;

    @InjectMocks
    private AvisoCobroBGCreditoController controller;

    @Mock
    private AvisoCobroBGCreditoService service;

    @Test
    public void testConsultarAvisoCobroBGCreditoOK() throws DatatypeConfigurationException, ParseException {
        IngresoAvisoCobroBGRequestDTO request = new IngresoAvisoCobroBGRequestDTO();
        // Inicializar header
        RequestHeaderDTO headers = RequestHeaderDTO.builder()
                .usuario("mdw")
                .pathService("mdw")
                .idTransaccionNegocio("mdw_1258_m1113154213")
                .internalCode("MIDDLEWARE")
                .fechaHora("2020-10-02T21:40:00.516-03:00")
                .idCanal("testCanal")
                .numeroSucursal("004")
                .prioridad("0")
                .build();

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
        when(service.consultarAvisoCobroBGCredito(request, headers)).thenReturn(this.consultarAvisoCobroBGCreditoResOK());

        IngresoAvisoCobroBGResponseDTO response = controller.consultaAvisoCobroBGCredito(
                "mdw",
                "mdw",
                "mdw_1258_m1113154213",
                "MIDDLEWARE",
                "2020-10-02T21:40:00.516-03:00",
                "testCanal",
                "004",
                "0",
                request
        );
        assertNotNull(response);
    }

    private IngresoAvisoCobroBGResponseDTO consultarAvisoCobroBGCreditoResOK() {
        IngresoAvisoCobroBGResponseDTO response = new IngresoAvisoCobroBGResponseDTO();
        IngresarAvisoCobroBGRqResponseDTO ingresarAvisoCobroBGRqDTO = new IngresarAvisoCobroBGRqResponseDTO();
        RetornoDTO retorno = new RetornoDTO();
        retorno.setCodigoRespuesta("01");
        retorno.setGlosaRespuesta("EXITO");
        DetalleDTO detalle = new DetalleDTO();
        detalle.setLlaveDocumentoInterno("001450G241020004");
        detalle.setFechaAvisoCobro("2024-05-22");
        detalle.setMontoSolicitudCobro("1000");
        detalle.setDescripcionSolicitud("test");
        detalle.setFechaContable("2024-05-22");
        detalle.setFechaVencimientoBG("2024-05-22");
        detalle.setNombreBeneficiario("MUNICIPALIDAD METROPOLIS");
        detalle.setEstadoAutorizacion("A");
        detalle.setSucursalEmision("001");
        detalle.setEstadoSolicitudCobro("P");
        detalle.setFechaExpiracionCobro("2024-05-22");
        detalle.setFechaInicioCobro("024-05-22");
        detalle.setNumeroBG("00035024037150195");
        detalle.setEstadoContable("S");
        detalle.setFechaVencimientoExtendida("2024-05-22");
        CreditoDTO credito = new CreditoDTO();
        credito.setNumeroCredito("000101930483024309");
        credito.setFechaOperacion("2024-05-22");
        credito.setSucursalOperacion("001");
        credito.setFechaVencimientoOriginal("2024-05-22");
        credito.setFechaVencimientoNueva("2024-05-22");
        credito.setFechaPrimerVencimientoNueva("2024-05-22");
        ComponenteCuotasDTO componenteCuotas = new ComponenteCuotasDTO();
        componenteCuotas.setNumeroCuotas("1");
        componenteCuotas.setFrecuencia("1");
        componenteCuotas.setPeriodicidad("M");
        ingresarAvisoCobroBGRqDTO.setRetorno(retorno);
        ingresarAvisoCobroBGRqDTO.setDetalle(detalle);
        ingresarAvisoCobroBGRqDTO.setCredito(credito);
        ingresarAvisoCobroBGRqDTO.setComponenteCuotas(componenteCuotas);
        response.setIngresarAvisoCobroBGRq(ingresarAvisoCobroBGRqDTO);
        return response;
    }
}
