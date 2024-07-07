package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.impl.AvisoCobroBGCreditoServiceImpl;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils.Converters;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.CREATEMANUALROLLOVERFSFSRES;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ManualRolloverFullType;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@NoArgsConstructor
public class OutputResponseMapper {
    private static final Logger logger = LoggerFactory.getLogger(AvisoCobroBGCreditoServiceImpl.class);

    public static IngresoAvisoCobroBGResponseDTO output(
            String estadoFlujo,
            CREATEMANUALROLLOVERFSFSRES rolloverResponse,
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        IngresoAvisoCobroBGResponseDTO response = new IngresoAvisoCobroBGResponseDTO();
        response.setIngresarAvisoCobroBGRq(mapResponse(estadoFlujo, rolloverResponse, request, headers, alertas, errores));
        return response;
    }

    private static IngresarAvisoCobroBGRqDTO mapResponse(
            String estadoFlujo,
            CREATEMANUALROLLOVERFSFSRES rolloverResponse,
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        IngresarAvisoCobroBGRqDTO avisoCobroBG = new IngresarAvisoCobroBGRqDTO();

        RetornoDTO retornoDTO = new RetornoDTO();
        if ("OK".equals(estadoFlujo)) {
            retornoDTO.setCodigoRespuesta("01");
            retornoDTO.setGlosaRespuesta("Transaccion Exitosa");
        } else {
            retornoDTO.setCodigoRespuesta("00");
            retornoDTO.setGlosaRespuesta("ERROR");
        }
        avisoCobroBG.setRetorno(retornoDTO);

        if ("OK".equals(estadoFlujo) && rolloverResponse != null) {
            ManualRolloverFullType dataRollover = rolloverResponse.getFCUBSBODY().getAccountMasterFull();

            DetalleDTO detalleDTO = new DetalleDTO();
            detalleDTO.setFechaAvisoCobro(request.getBoleta().getFechaAvisoCobro());
            detalleDTO.setMontoSolicitudCobro(request.getBoleta().getMontoSolicitudCobro());
            detalleDTO.setDescripcionSolicitud(request.getBoleta().getDescripcionSolicitud());
            detalleDTO.setFechaContable(obtenerDiaHabil(LocalDate.now()));
            detalleDTO.setFechaVencimientoBG(Converters.XMLGregorianCalendarToString(dataRollover.getEXPECTEDCLOSUREDATE()));
            detalleDTO.setNombreBeneficiario(dataRollover.getCUSTNAME());
            detalleDTO.setEstadoAutorizacion(dataRollover.getPROD());
            detalleDTO.setSucursalEmision(dataRollover.getBRN());
            detalleDTO.setEstadoSolicitudCobro("P");
            detalleDTO.setFechaInicioCobro(Converters.XMLGregorianCalendarToString(dataRollover.getVALDT()));
            detalleDTO.setFechaExpiracionCobro(Converters.XMLGregorianCalendarToString(dataRollover.getMATDT()));
            detalleDTO.setNumeroBG(dataRollover.getALTACCNO());
            detalleDTO.setEstadoContable(dataRollover.getAUTHSTATS());
            detalleDTO.setFechaVencimientoExtendida(Converters.XMLGregorianCalendarToString(dataRollover.getEffecDate().get(1).getEFFDT()));
            avisoCobroBG.setDetalle(detalleDTO);

            avisoCobroBG.setCredito(request.getCredito());
            avisoCobroBG.setComponenteCuotas(request.getCredito().getComponenteCuotas());
        }

        ListaAdvertenciasDTO listaAdvertenciasDTO = new ListaAdvertenciasDTO();
        ErrorDTO erroresDto = new ErrorDTO();
        erroresDto.setError(errores);
        listaAdvertenciasDTO.setAdvertencia(alertas);
        listaAdvertenciasDTO.setListaErrores(erroresDto);
        avisoCobroBG.setListaAdvertencias(listaAdvertenciasDTO);

        return avisoCobroBG;
    }

    private static String obtenerDiaHabil(LocalDate fecha) {
        LocalDate fechaResultado = fecha;
        DayOfWeek diaDeLaSemana = fechaResultado.getDayOfWeek();
        if (diaDeLaSemana == DayOfWeek.SATURDAY) {
            fechaResultado = fechaResultado.plusDays(2);
        }
        else if (diaDeLaSemana == DayOfWeek.SUNDAY) {
            fechaResultado = fechaResultado.plusDays(1);
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return fechaResultado.format(formatter);
    }
}
