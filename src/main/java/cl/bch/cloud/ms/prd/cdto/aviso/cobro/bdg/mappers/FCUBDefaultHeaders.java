package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.core.creditos.utils.UUIDGenerator;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class FCUBDefaultHeaders {
    private static final String DEFAULT_BRANCH = "001";
    private static final String HEADER_SERVICE = "FCUBSCLService";
    private static final UUIDGenerator UUID = new UUIDGenerator();

    public static void setDefaultHeaders(
            FCUBSHEADERType headerCore,
            String idCanal,
            String idTransaccion,
            String operacion,
            String user) {
        headerCore.setSOURCE(idCanal);
        headerCore.setUBSCOMP(UBSCOMPType.FCUBS);
        headerCore.setUSERID(user);
        headerCore.setBRANCH(DEFAULT_BRANCH);
        headerCore.setSERVICE(HEADER_SERVICE);
        headerCore.setOPERATION(operacion);
        headerCore.setMSGID(UUID.getMSGID(idTransaccion));
    }
}
