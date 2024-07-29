package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.core.creditos.utils.UUIDGenerator;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.DefaultHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;

public final class QueryTxnStatusMapper {
    private static final String HEADER_OPERATION = "QueryTxnStatus";

    private QueryTxnStatusMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static QUERYTXNSTATUSIOFSREQ output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) {
        QUERYTXNSTATUSIOFSREQ output = new QUERYTXNSTATUSIOFSREQ();
        output.setFCUBSBODY(mapBody(headers));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        DefaultHeaderDTO defaultHeaderDTO = new DefaultHeaderDTO();
        defaultHeaderDTO.setIdCanal(headers.getIdCanal());
        defaultHeaderDTO.setIdTransaccion(headers.getIdTransaccionNegocio());
        defaultHeaderDTO.setUser(headers.getUsuario());
        defaultHeaderDTO.setOperacion(HEADER_OPERATION);
        FCUBDefaultHeaders.setDefaultHeaders(
                typeHeader,
                defaultHeaderDTO
        );
        typeHeader.setMSGID(headers.getIdTransaccionNegocio()+"QTS");
        typeHeader.setCORRELID(new UUIDGenerator().getGenString());
        final FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
        final FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
        param.setNAME("sms_id");
        param.setVALUE(headers.getUsuario());
        addl.getPARAM().add(param);
        typeHeader.setADDL(addl);
        return typeHeader;
    }

    private static QUERYTXNSTATUSIOFSREQ.FCUBSBODY mapBody(
            RequestHeaderDTO headers
    ) {
        final QUERYTXNSTATUSIOFSREQ.FCUBSBODY bodyCore = new QUERYTXNSTATUSIOFSREQ.FCUBSBODY();
        TxnStatusQueryIOType typeBody = new TxnStatusQueryIOType();
        bodyCore.setREPLYTXNIDIO(typeBody);
        typeBody.setQTXNID(headers.getIdTransaccionNegocio());
        return bodyCore;
    }
}
