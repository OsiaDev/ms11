package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.soapclients;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.*;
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
}
