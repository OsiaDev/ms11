package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.core.creditos.utils.DateUtils;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils.Converters;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.*;
import lombok.NoArgsConstructor;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.text.ParseException;

@NoArgsConstructor
public class CreateGuaranteeClaimMapper {
    private static final String EMPTY = "";
    private final static String HEADER_OPERATION = "CreateGuaranteeClaim";

    public static CREATEGUARANTEECLAIMFSFSREQ output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        final CREATEGUARANTEECLAIMFSFSREQ output = new CREATEGUARANTEECLAIMFSFSREQ();
        output.setFCUBSBODY(mapBody(request, headers));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static CREATEGUARANTEECLAIMFSFSREQ.FCUBSBODY mapBody(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) {
        final CREATEGUARANTEECLAIMFSFSREQ.FCUBSBODY body =
                new CREATEGUARANTEECLAIMFSFSREQ.FCUBSBODY();
        final GuaranteeClaimFullType typeBody = new GuaranteeClaimFullType();
        final XMLGregorianCalendar calendar = DateUtils.parseToXMLDate(request.getBoleta().getFechaAvisoCobro(),
                DateUtils.FORMAT_YEAR_MONTH_DAY_DASH);
        typeBody.setCLAIMDT(calendar);
        typeBody.setCLAIMAMT(new BigDecimal(request.getBoleta().getMontoSolicitudCobro()));
        typeBody.setREMRKS(request.getBoleta().getDescripcionSolicitud());
        typeBody.setUSEREFNO(request.getBoleta().getNumeroBG());
        body.setGuaranteeClaimFull(typeBody);
        return body;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        OBTLFCDefaultHeaders.setDefaultHeaders(
                typeHeader,
                headers.getIdCanal(),
                headers.getIdTransaccionNegocio()
        );
        typeHeader.setBRANCH("290");
        typeHeader.setMODULEID("LC");
        typeHeader.setOPERATION(HEADER_OPERATION);
        typeHeader.setDESTINATION(headers.getIdCanal());
        typeHeader.setFUNCTIONID("LCDGCLM");
        typeHeader.setACTION("NEW");
        typeHeader.setMSGSTAT(MsgStatType.SUCCESS);
        final FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
        final FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
        param.setNAME("SMS_ID");
        param.setVALUE(headers.getUsuario());
        addl.getPARAM().add(param);
        typeHeader.setADDL(addl);
        return typeHeader;
    }
}
