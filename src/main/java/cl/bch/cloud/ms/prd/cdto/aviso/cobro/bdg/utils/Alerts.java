package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.DescripcionAlertaDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.WARNINGDETAILSType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.WARNINGType;

import java.util.List;

public final class Alerts {
    private Alerts() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static List<DescripcionAlertaDTO> setAdvertenciasOBTFLC(
            List<DescripcionAlertaDTO>  listaAdvertencias,
            List<WARNINGType> warnings,
            String service
    ) {
        for (WARNINGType warningType : warnings) {
            for (WARNINGDETAILSType warning : warningType.getWARNING()) {
                DescripcionAlertaDTO alertaDTO = new DescripcionAlertaDTO();
                alertaDTO.setCodigo(service.concat("-").concat(warning.getWCODE()));
                alertaDTO.setDescripcion(warning.getWDESC());
                listaAdvertencias.add(alertaDTO);
            }
        }
        return listaAdvertencias;
    }

    public static List<DescripcionAlertaDTO> setAdvertenciasFCUBSCL(
            List<DescripcionAlertaDTO>  listaAdvertencias,
            List<cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType> warnings,
            String service
    ) {
        for (cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGType warningType : warnings) {
            for (cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.WARNINGDETAILSType warning : warningType.getWARNING()) {
                DescripcionAlertaDTO alertaDTO = new DescripcionAlertaDTO();
                alertaDTO.setCodigo(service.concat("-").concat(warning.getWCODE()));
                alertaDTO.setDescripcion(warning.getWDESC());
                listaAdvertencias.add(alertaDTO);
            }
        }
        return listaAdvertencias;
    }

    public static List<DescripcionAlertaDTO>  setErroresOBTFLC(
            List<DescripcionAlertaDTO>  listaAdvertencias,
            List<ERRORType> errors,
            String service
    ) {
        for (ERRORType errorType : errors) {
            for (ERRORDETAILSType error : errorType.getERROR()) {
                DescripcionAlertaDTO alertaDTO = new DescripcionAlertaDTO();
                alertaDTO.setCodigo(service.concat("-").concat(error.getECODE()));
                alertaDTO.setDescripcion(error.getEDESC());
                listaAdvertencias.add(alertaDTO);
            }
        }
        return listaAdvertencias;
    }

    public static List<DescripcionAlertaDTO> setErroresFCUBSCL(
            List<DescripcionAlertaDTO>  listaAdvertencias,
            List<cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType> errors,
            String service
    ) {
        for (cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType errorType : errors) {
            for (cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType error : errorType.getERROR()) {
                DescripcionAlertaDTO alertaDTO = new DescripcionAlertaDTO();
                alertaDTO.setCodigo(service.concat("-").concat(error.getECODE()));
                alertaDTO.setDescripcion(error.getEDESC());
                listaAdvertencias.add(alertaDTO);
            }
        }
        return listaAdvertencias;
    }
}
