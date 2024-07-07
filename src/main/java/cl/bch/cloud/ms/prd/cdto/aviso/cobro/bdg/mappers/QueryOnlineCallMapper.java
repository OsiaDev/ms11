package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.core.creditos.utils.DateUtils;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import lombok.NoArgsConstructor;

import javax.xml.datatype.DatatypeConfigurationException;
import java.text.ParseException;

@NoArgsConstructor
public class QueryOnlineCallMapper {
    private static final String HEADER_OPERATION = "QueryOnlineCalc";
    private static final String PREPMNTFLG = "Y";

    public static QUERYONLINECALCIOFSREQ output(
        IngresoAvisoCobroBGRequestDTO request,
        RequestHeaderDTO header,
        String user14
    ) throws DatatypeConfigurationException, ParseException {
        var factory = new ObjectFactory();
        final QUERYONLINECALCIOFSREQ coreRequest =
                factory.createQUERYONLINECALCIOFSREQ();
        coreRequest.setFCUBSBODY(mapBody(request, factory));
        coreRequest.setFCUBSHEADER(mapHeader(header, factory,user14));
        return coreRequest;
    }

    private static QUERYONLINECALCIOFSREQ.FCUBSBODY mapBody(
            IngresoAvisoCobroBGRequestDTO request,
            final ObjectFactory factory
    ) {
        final QUERYONLINECALCIOFSREQ.FCUBSBODY bodyCore =
                factory.createQUERYONLINECALCIOFSREQFCUBSBODY();
        final OnlineCalcQueryIOType queryType = factory.createOnlineCalcQueryIOType();
        bodyCore.setQUERYONLINECALCIO(queryType);
        queryType.setALTACCNO(request.getCredito().getNumeroCredito());
        queryType.setVALDT(DateUtils.parseToXMLDate(request.getCredito().getFechaOperacion(),
                DateUtils.FORMAT_YEAR_MONTH_DAY_DASH));
        queryType.setLIMITDT(DateUtils.parseToXMLDate(request.getCredito().getFechaVencimientoOriginal(),
                DateUtils.FORMAT_YEAR_MONTH_DAY_DASH));
        queryType.setPREPMNTFLG(PREPMNTFLG);
        return bodyCore;
    }

    private static FCUBSHEADERType mapHeader(
            RequestHeaderDTO header,
            ObjectFactory objectFactory,
            String user) {
        FCUBSHEADERType headerCore = objectFactory.createFCUBSHEADERType();
        FCUBDefaultHeaders.setDefaultHeaders(
                headerCore,
                header.getIdCanal(),
                header.getIdTransaccionNegocio(),
                HEADER_OPERATION,
                user);
        headerCore.setMSGID(header.getIdTransaccionNegocio()+"QuOnCl");
        return headerCore;
    }
}
