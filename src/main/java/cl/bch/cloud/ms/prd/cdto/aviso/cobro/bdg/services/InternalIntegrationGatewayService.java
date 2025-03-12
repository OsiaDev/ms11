package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi.RenovarCreditoRq;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditors.mpi.RenovarCreditoRs;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi.ReversarRenovacionRq;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrs.mpi.ReversarRenovacionRs;
import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;

@MessagingGateway
public interface InternalIntegrationGatewayService {
    @Gateway(requestChannel = "queryOnlineCalcChannel")
    QUERYONLINECALCIOFSRES
    queryOnlineCalcMessage(QUERYONLINECALCIOFSREQ request);

    @Gateway(requestChannel = "queryTxnStatusChannel")
    QUERYTXNSTATUSIOFSRES
    queryTxnStatusMessage(QUERYTXNSTATUSIOFSREQ request);

    @Gateway(requestChannel = "uploadClRolloverChannel")
    CREATEMANUALROLLOVERFSFSRES
    uploadClRolloverMessage(CREATEMANUALROLLOVERFSFSREQ request);

    @Gateway(requestChannel = "CoreReverseChannel")
    REVERSEACCOUNTFSFSRES
    reverseAccountMessage(REVERSEACCOUNTFSFSREQ request);

    @Gateway(requestChannel = "createGuaranteeClaimChannel")
    CREATEGUARANTEECLAIMFSFSRES
    createGuaranteeClaimMessage(CREATEGUARANTEECLAIMFSFSREQ request);

    @Gateway(requestChannel = "queryTransactionStatChannel")
    QUERYTRANSACTIONSTATIOFSRES
    queryTransactionStatMessage(QUERYTRANSACTIONSTATIOFSREQ request);

    @Gateway(requestChannel = "reverseBgTransactionChannel")
    REVERSEBGTRANSACTIONFSFSRES
    reverseBGTransactionMessage(REVERSEBGTRANSACTIONFSFSREQ request);

    @Gateway(requestChannel = "renovarCreditoChannel")
    RenovarCreditoRs renovarCreditoMessage(RenovarCreditoRq request);

    @Gateway(requestChannel = "reversarRenovacionChannel")
    ReversarRenovacionRs reversarRenovacionMessage(ReversarRenovacionRq request);


}
