package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.core.creditos.utils.UUIDGenerator;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.FCUBSHEADERType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.UBSCOMPType;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class OBTLFCDefaultHeaders {
    public static final String USER_ID = "ONLTHANOS";
    private static final String HEADER_SERVICE = "OBTFLCService";
    private static final UUIDGenerator UUID = new UUIDGenerator();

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
