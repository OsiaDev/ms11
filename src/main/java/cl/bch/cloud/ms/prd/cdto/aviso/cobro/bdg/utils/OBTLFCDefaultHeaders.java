package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.core.creditos.utils.UUIDGenerator;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.FCUBSHEADERType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.UBSCOMPType;

public final class OBTLFCDefaultHeaders {
    public static final String USER_ID = "ONLTHANOS";
    private static final String HEADER_SERVICE = "OBTFLCService";
    private static final UUIDGenerator UUID = new UUIDGenerator();

    private OBTLFCDefaultHeaders() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void setDefaultHeaders(
            FCUBSHEADERType headerCore,
            String idCanal,
            String idTransaccion
    ) {
        headerCore.setSOURCE(idCanal);
        headerCore.setUBSCOMP(UBSCOMPType.FCUBS);
        headerCore.setUSERID(USER_ID);
        headerCore.setSERVICE(HEADER_SERVICE);
        headerCore.setMSGID(UUID.getMSGID(idTransaccion));
    }
}
