package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi.ObjectFactory;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi.ReversarRenovacionRq;

public final class ReversarRenovacionCreditoMapper {

    private ReversarRenovacionCreditoMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static ReversarRenovacionRq output(IngresoAvisoCobroBGRequestDTO request) {
        final ReversarRenovacionRq coreRequest = new ObjectFactory().createReversarRenovacionRq();
        coreRequest.setTransaccionIdReversar(mapBody(request));
        return coreRequest;
    }

    private static String mapBody(IngresoAvisoCobroBGRequestDTO request) {
        return request.getIngresarAvisoCobroBGRq().getCredito().getNumeroCredito();
    }
}
