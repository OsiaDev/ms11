package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.FCUBSHEADERType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.QUERYTRANSACTIONSTATIOFSREQ;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.TransactionStatQueryIOType;

import javax.xml.datatype.DatatypeConfigurationException;
import java.text.ParseException;

public final class QueryTransactionsStatMapper {
    private static final String EMPTY = "";
    private final static String HEADER_OPERATION = "QueryTransactionStat";

    private QueryTransactionsStatMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static QUERYTRANSACTIONSTATIOFSREQ output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        final QUERYTRANSACTIONSTATIOFSREQ output = new QUERYTRANSACTIONSTATIOFSREQ();
        output.setFCUBSBODY(mapBody(headers));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static QUERYTRANSACTIONSTATIOFSREQ.FCUBSBODY mapBody(
            RequestHeaderDTO headers
    ) {
        final QUERYTRANSACTIONSTATIOFSREQ.FCUBSBODY typeBody = new QUERYTRANSACTIONSTATIOFSREQ.FCUBSBODY();
        final TransactionStatQueryIOType queryType = new TransactionStatQueryIOType();
        queryType.setTXNID(headers.getIdTransaccionNegocio());
        queryType.setTXNSTATUS(EMPTY);
        typeBody.setTransactionStatusIO(queryType);
        return typeBody;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        OBTLFCDefaultHeaders.setDefaultHeaders(
                typeHeader,
                headers.getIdCanal()
        );
        typeHeader.setBRANCH("038");
        typeHeader.setOPERATION(HEADER_OPERATION);
        typeHeader.setMSGID(headers.getIdTransaccionNegocio().concat("QTSTAT"));
        final FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
        final FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
        param.setNAME("SMS_ID");
        param.setVALUE(headers.getUsuario());
        addl.getPARAM().add(param);
        typeHeader.setADDL(addl);
        return typeHeader;
    }
}
