package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.DefaultHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;
import java.text.ParseException;

public final class QueryOnlineCallMapper {
    private static final String HEADER_OPERATION = "QueryOnlineCalc";
    private static final String PREPMNTFLG = "Y";

    private QueryOnlineCallMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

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
    ) throws DatatypeConfigurationException, ParseException {
        final QUERYONLINECALCIOFSREQ.FCUBSBODY bodyCore =
                factory.createQUERYONLINECALCIOFSREQFCUBSBODY();
        final OnlineCalcQueryIOType queryType = factory.createOnlineCalcQueryIOType();
        bodyCore.setQUERYONLINECALCIO(queryType);
        queryType.setALTACCNO(request.getIngresarAvisoCobroBGRq().getCredito().getNumeroCredito());

        XMLGregorianCalendar calendarFechaOperacion =
                Converters.stringToXMLGregorianCalendar(request.getIngresarAvisoCobroBGRq().getCredito().getFechaOperacion());
        XMLGregorianCalendar calendarFechaVencimientoOriginal =
                Converters.stringToXMLGregorianCalendar(request.getIngresarAvisoCobroBGRq().getCredito().getFechaVencimientoOriginal());

        queryType.setVALDT(calendarFechaOperacion);
        queryType.setLIMITDT(calendarFechaVencimientoOriginal);
        queryType.setPREPMNTFLG(PREPMNTFLG);
        return bodyCore;
    }

    private static FCUBSHEADERType mapHeader(
            RequestHeaderDTO header,
            ObjectFactory objectFactory,
            String user) {
        FCUBSHEADERType headerCore = objectFactory.createFCUBSHEADERType();
        DefaultHeaderDTO defaultHeaderDTO = new DefaultHeaderDTO();
        defaultHeaderDTO.setIdCanal(header.getIdCanal());
        defaultHeaderDTO.setIdTransaccion(header.getIdTransaccionNegocio());
        defaultHeaderDTO.setUser(user);
        defaultHeaderDTO.setOperacion(HEADER_OPERATION);
        FCUBDefaultHeaders.setDefaultHeaders(
                headerCore,
                defaultHeaderDTO
        );
        headerCore.setMSGID(header.getIdTransaccionNegocio()+"QuOnCl");
        return headerCore;
    }
}
