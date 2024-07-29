package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.core.creditos.utils.UUIDGenerator;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.DefaultHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;

public final class FCUBDefaultHeaders {
    private static final String DEFAULT_BRANCH = "001";
    private static final String HEADER_SERVICE = "FCUBSCLService";
    private static final UUIDGenerator UUID = new UUIDGenerator();

    private FCUBDefaultHeaders() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void setDefaultHeaders(
            FCUBSHEADERType headerCore,
            DefaultHeaderDTO defaultHeaderDTO
    ) {
        headerCore.setSOURCE(defaultHeaderDTO.getIdCanal());
        headerCore.setUBSCOMP(UBSCOMPType.FCUBS);
        headerCore.setUSERID(defaultHeaderDTO.getUser());
        headerCore.setBRANCH(DEFAULT_BRANCH);
        headerCore.setSERVICE(HEADER_SERVICE);
        headerCore.setOPERATION(defaultHeaderDTO.getOperacion());
        headerCore.setMSGID(UUID.getMSGID(defaultHeaderDTO.getIdTransaccion()));
    }
}
