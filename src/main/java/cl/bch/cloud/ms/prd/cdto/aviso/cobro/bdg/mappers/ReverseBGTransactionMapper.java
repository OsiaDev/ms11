package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.BGTransactionFullType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.FCUBSHEADERType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.MsgStatType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.REVERSEBGTRANSACTIONFSFSREQ;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ReverseBGTransactionMapper {
    private static final String EMPTY = "";
    private final static String HEADER_OPERATION = "ReverseBGTransaction";

    public static REVERSEBGTRANSACTIONFSFSREQ output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) {
        final REVERSEBGTRANSACTIONFSFSREQ output = new REVERSEBGTRANSACTIONFSFSREQ();
        output.setFCUBSBODY(mapBody(request, headers));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static REVERSEBGTRANSACTIONFSFSREQ.FCUBSBODY mapBody(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) {
        final REVERSEBGTRANSACTIONFSFSREQ.FCUBSBODY typeBody = new REVERSEBGTRANSACTIONFSFSREQ.FCUBSBODY();
        final BGTransactionFullType fullType = new BGTransactionFullType();
        fullType.setTXNID(headers.getIdTransaccionNegocio());
        typeBody.setContractFull(fullType);
        return typeBody;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        OBTLFCDefaultHeaders.setDefaultHeaders(
                typeHeader,
                headers.getIdCanal(),
                headers.getIdTransaccionNegocio()
        );
        typeHeader.setBRANCH("000");
        typeHeader.setMODULEID("LC");
        typeHeader.setOPERATION(HEADER_OPERATION);
        typeHeader.setDESTINATION(headers.getIdCanal());
        typeHeader.setMSGSTAT(MsgStatType.SUCCESS);
        final FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
        final FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
        addl.getPARAM().add(param);
        param.setNAME("SMS_ID");
        param.setVALUE(headers.getUsuario());
        typeHeader.setADDL(addl);
        return typeHeader;
    }
}
