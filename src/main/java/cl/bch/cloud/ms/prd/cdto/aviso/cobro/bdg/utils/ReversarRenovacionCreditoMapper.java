package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi.ObjectFactory;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi.ReversarRenovacionRq;

public final class ReversarRenovacionCreditoMapper {
    private static final String HEADER_OPERATION = "ReversarRenovacion";

    private ReversarRenovacionCreditoMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static ReversarRenovacionRq output(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO header,
            String user66
    ) {
        var factory = new ObjectFactory();
        final ReversarRenovacionRq coreRequest =
                factory.createReversarRenovacionRq();
        coreRequest.setTransaccionIdReversar(mapBody(request, factory));
        return coreRequest;
    }

    private static String mapBody(
            IngresoAvisoCobroBGRequestDTO request,
            final ObjectFactory factory
    ) {
        return request.getIngresarAvisoCobroBGRq().getCredito().getNumeroCredito();
    }

}
