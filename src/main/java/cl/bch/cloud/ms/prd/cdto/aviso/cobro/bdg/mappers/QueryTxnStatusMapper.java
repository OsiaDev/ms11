package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.core.creditos.utils.UUIDGenerator;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class QueryTxnStatusMapper {
    private static final String HEADER_OPERATION = "QueryTxnStatus";

    public static QUERYTXNSTATUSIOFSREQ output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) {
        QUERYTXNSTATUSIOFSREQ output = new QUERYTXNSTATUSIOFSREQ();
        output.setFCUBSBODY(mapBody(headers, request));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        FCUBDefaultHeaders.setDefaultHeaders(
                typeHeader,
                headers.getIdCanal(),
                headers.getIdTransaccionNegocio(),
                HEADER_OPERATION,
                headers.getUsuario()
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
            RequestHeaderDTO headers,
            IngresoAvisoCobroBGRequestDTO request
    ) {
        final QUERYTXNSTATUSIOFSREQ.FCUBSBODY bodyCore = new QUERYTXNSTATUSIOFSREQ.FCUBSBODY();
        TxnStatusQueryIOType typeBody = new TxnStatusQueryIOType();
        bodyCore.setREPLYTXNIDIO(typeBody);
        typeBody.setQTXNID(headers.getIdTransaccionNegocio());
        return bodyCore;
    }
}
