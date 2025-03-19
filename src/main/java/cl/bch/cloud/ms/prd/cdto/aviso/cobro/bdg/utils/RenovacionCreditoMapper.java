package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi.Credito;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi.ObjectFactory;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi.RenovarCreditoRq;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;
import java.text.ParseException;

public final class RenovacionCreditoMapper {
    private static final String HEADER_OPERATION = "RenovacionCredito";

    private RenovacionCreditoMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static RenovarCreditoRq output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO header,
            String user66
    ) throws DatatypeConfigurationException, ParseException {
        var factory = new ObjectFactory();
        final RenovarCreditoRq coreRequest =
                factory.createRenovarCreditoRq();
        coreRequest.setCredito(mapBody(request, factory));
        return coreRequest;
    }

    private static Credito mapBody(
            IngresoAvisoCobroBGRequestDTO request,
            final ObjectFactory factory
    ) throws DatatypeConfigurationException, ParseException {
        final Credito bodyCore =
                factory.createCredito();

        bodyCore.setCuentaCorriente(request.getIngresarAvisoCobroBGRq().getCredito().getCuentaCorriente());
        XMLGregorianCalendar calendarFechaOperacion =
                Converters.stringToXMLGregorianCalendar(request.getIngresarAvisoCobroBGRq().getCredito().getFechaOperacion());
        XMLGregorianCalendar calendarFechaVencimientoOriginal =
                Converters.stringToXMLGregorianCalendar(request.getIngresarAvisoCobroBGRq().getCredito().getFechaVencimientoOriginal());
        XMLGregorianCalendar calendarFechaPrimerVencimientoNueva =
                Converters.stringToXMLGregorianCalendar(request.getIngresarAvisoCobroBGRq().getCredito().getFechaPrimerVencimientoNueva());
        bodyCore.setFechaOperacion(calendarFechaOperacion);
        bodyCore.setNumeroCredito(request.getIngresarAvisoCobroBGRq().getCredito().getNumeroCredito());
        bodyCore.setFechaPrimerVencimientoNueva(calendarFechaPrimerVencimientoNueva);
        bodyCore.setFechaVencimientoOriginal(calendarFechaVencimientoOriginal);
        return bodyCore;
    }

    /*private static FCUBSHEADERType mapHeader(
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
    }*/
}
