package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.CREATEMANUALROLLOVERFSFSRES;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ManualRolloverFullType;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public final class OutputResponseMapper {
    private static final String OK = "OK";

    private OutputResponseMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static IngresoAvisoCobroBGResponseDTO output(
            String estadoFlujo,
            CREATEMANUALROLLOVERFSFSRES rolloverResponse,
            IngresoAvisoCobroBGRequestDTO request,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        IngresoAvisoCobroBGResponseDTO response = new IngresoAvisoCobroBGResponseDTO();
        response.setIngresarAvisoCobroBGRq(mapResponse(estadoFlujo, rolloverResponse, request, alertas, errores));
        return response;
    }

    private static IngresarAvisoCobroBGRqResponseDTO mapResponse(
            String estadoFlujo,
            CREATEMANUALROLLOVERFSFSRES rolloverResponse,
            IngresoAvisoCobroBGRequestDTO request,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        IngresarAvisoCobroBGRqResponseDTO avisoCobroBG = new IngresarAvisoCobroBGRqResponseDTO();
        RetornoDTO retornoDTO = new RetornoDTO();
        if (OK.equals(estadoFlujo)) {
            retornoDTO.setCodigoRespuesta("00");
            retornoDTO.setGlosaRespuesta("Transaccion Exitosa");
        } else {
            retornoDTO.setCodigoRespuesta("01");
            retornoDTO.setGlosaRespuesta("ERROR");
        }
        avisoCobroBG.setRetorno(retornoDTO);

        if (OK.equals(estadoFlujo) && rolloverResponse != null) {
            ManualRolloverFullType dataRollover = rolloverResponse.getFCUBSBODY().getAccountMasterFull();

            DetalleDTO detalleDTO = new DetalleDTO();
            detalleDTO.setFechaAvisoCobro(request.getIngresarAvisoCobroBGRq().getBoleta().getFechaAvisoCobro());
            detalleDTO.setMontoSolicitudCobro(request.getIngresarAvisoCobroBGRq().getBoleta().getMontoSolicitudCobro());
            detalleDTO.setDescripcionSolicitud(request.getIngresarAvisoCobroBGRq().getBoleta().getDescripcionSolicitud());
            detalleDTO.setFechaContable(obtenerDiaHabil(LocalDate.now()));
            detalleDTO.setFechaVencimientoBG(Converters.xMLGregorianCalendarToString(dataRollover.getEXPECTEDCLOSUREDATE()));
            detalleDTO.setNombreBeneficiario(dataRollover.getCUSTNAME());
            detalleDTO.setEstadoAutorizacion(dataRollover.getPROD());
            detalleDTO.setSucursalEmision(dataRollover.getBRN());
            detalleDTO.setEstadoSolicitudCobro("P");
            detalleDTO.setFechaInicioCobro(Converters.xMLGregorianCalendarToString(dataRollover.getVALDT()));
            detalleDTO.setFechaExpiracionCobro(Converters.xMLGregorianCalendarToString(dataRollover.getMATDT()));
            detalleDTO.setNumeroBG(dataRollover.getALTACCNO());
            detalleDTO.setEstadoContable(dataRollover.getAUTHSTATS());
            detalleDTO.setFechaVencimientoExtendida(Converters.xMLGregorianCalendarToString(dataRollover.getMATDT()));
            avisoCobroBG.setDetalle(detalleDTO);

            avisoCobroBG.setCredito(request.getIngresarAvisoCobroBGRq().getCredito());
            avisoCobroBG.setComponenteCuotas(request.getIngresarAvisoCobroBGRq().getCredito().getComponenteCuotas());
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
