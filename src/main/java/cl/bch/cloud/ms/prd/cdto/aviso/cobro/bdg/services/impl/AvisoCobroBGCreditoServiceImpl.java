package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.impl;

import cl.bch.cloud.ms.core.creditos.repositories.IFlujoVentaPostVentaFeignClient;
import cl.bch.cloud.ms.core.creditos.repositories.dtos.FlowAccountResponseDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.AvisoCobroBGCreditoService;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.InternalIntegrationGatewayService;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORDETAILSType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.ERRORType;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.*;
import org.apache.commons.lang3.NotImplementedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.WebServiceIOException;

import javax.xml.datatype.DatatypeConfigurationException;
import java.net.SocketTimeoutException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class AvisoCobroBGCreditoServiceImpl implements AvisoCobroBGCreditoService {
    private final String CREATE_GUARANTEE_CLAIM = "CREATEGUARANTEECLAIM";
    private final String QUERY_TRANSACTIONS_STAT = "QUERYTRANSACTIONSSTAT";
    private final String REVERSE_BG_TRANSACTION = "REVERSEBGTRANSACTION";
    private final String QUERY_ONLINE_CALC = "QUERYONLINECALC";
    private final String CREATE_MANUAL_ROLLOVER = "CREATEMANUALROLLOVER";
    private final String QUERY_TXN_STATUS = "QUERYTXNSTATUS";
    private final String REVERSE_ACCOUNT = "REVERSEACCOUNT";

    private static final Logger logger = LoggerFactory.getLogger(AvisoCobroBGCreditoServiceImpl.class);
    private final Environment env;
    private final IFlujoVentaPostVentaFeignClient msFlujoTrxID;
    private final InternalIntegrationGatewayService gateway;

    @Autowired
    public AvisoCobroBGCreditoServiceImpl(
            Environment env,
            IFlujoVentaPostVentaFeignClient msFlujoTrxID,
            InternalIntegrationGatewayService gateway
    ) {
        this.env = env;
        this.msFlujoTrxID = msFlujoTrxID;
        this.gateway = gateway;
    }

    @Override
    public IngresoAvisoCobroBGResponseDTO consultarAvisoCobroBGCredito(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        logger.info("Inicio consultarAvisoCobroBGCredito services");
        List<DescripcionAlertaDTO> alertas = new ArrayList<>();
        List<DescripcionAlertaDTO> errores = new ArrayList<>();
        HashMap<String, String> estados = new HashMap<>();
        estados.put("flujoCompleto", "NOOK");
        estados.put("IngresoAvisoCobroBG", "");
        validarAvisoCobro(request, headers, estados, alertas, errores);
        logger.info("ESTADO resultadoCreateGuaranteeClaim ===> [{}]", estados.get("resultadoCreateGuaranteeClaim"));
        logger.info("ESTADO resultadoQueryTransactionStat ===> [{}]", estados.get("resultadoQueryTransactionStat"));
        if ("OK".equals(estados.get("resultadoCreateGuaranteeClaim")) && "OK".equals(estados.get("resultadoQueryTransactionStat"))) {
            final String branchCode = this.getBranchByTransactionID(headers.getIdTransaccionNegocio());
            logger.info("Codigo id transaccion ==> {}", branchCode);
            if (branchCode != null) {
                logger.info("Flujo 14.7");
                // 14
                String user14 = env.getProperty("properties.core14." + headers.getIdCanal() + ".user");
                if(user14 == null){
                    user14 = env.getProperty("properties.core14.default.user");
                }
                headers.setUsuario(user14);
                return responseAvisoCobroBG14(request, headers, estados, branchCode, alertas, errores);
            } else {
                logger.info("Flujo 6.6");
                // 66
                return responseAvisoCobroBG66(request, headers);
            }
        } else {
            callReverseBgTransaction(request, headers, estados, alertas, errores);
            return OutputResponseMapper.output(
                    "ERROR",
                    null,
                    request,
                    headers,
                    alertas,
                    errores
            );
        }
    }

    private void validarAvisoCobro(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            HashMap<String, String> estados,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) throws DatatypeConfigurationException, ParseException {
        logger.info("Llamada OBTFLCService");
        estados.put("resultadoCreateGuaranteeClaim", "NOOK");
        estados.put("resultadoQueryTransactionStat", "NOOK");
        //1-. Se llama a servicio createGuaranteeClaim
        CREATEGUARANTEECLAIMFSFSREQ createGuaranteeClaimRequest =
                CreateGuaranteeClaimMapper.output(request, headers);
        CREATEGUARANTEECLAIMFSFSRES createGuaranteeClaimResponse =
                this.gateway.createGuaranteeClaimMessage(createGuaranteeClaimRequest);

        alertas = Alerts.setAdvertenciasOBTFLC(alertas, createGuaranteeClaimResponse.getFCUBSBODY().getFCUBSWARNINGRESP(), CREATE_GUARANTEE_CLAIM);
        errores = Alerts.setErroresOBTFLC(errores, createGuaranteeClaimResponse.getFCUBSBODY().getFCUBSERRORRESP(), CREATE_GUARANTEE_CLAIM);

        cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType createGuaranteeClaimError
                = hasErrorOBTLFC(createGuaranteeClaimResponse.getFCUBSBODY().getFCUBSERRORRESP());
        if (createGuaranteeClaimError != null)
        {
            logger.info("createGuaranteeClaim ERROR");
            estados.put("resultadoCreateGuaranteeClaim", "ERROR");
        } else
        {
            logger.info("createGuaranteeClaim OK");
            estados.put("resultadoCreateGuaranteeClaim", "OK");
        }
        QUERYTRANSACTIONSTATIOFSRES queryTransactionStatResponse = null;
        logger.info("resultadoCreateGuaranteeClaim estado [{}]", estados.get("resultadoCreateGuaranteeClaim"));
        if ("OK".equals(estados.get("resultadoCreateGuaranteeClaim"))) {
            //2-. Se llama a servicio queryTransactionStat
            QUERYTRANSACTIONSTATIOFSREQ queryTransactionStatRequest =
                    QueryTransactionsStatMapper.output(request, headers);
            queryTransactionStatResponse =
                    this.gateway.queryTransactionStatMessage(queryTransactionStatRequest);

            alertas = Alerts.setAdvertenciasOBTFLC(alertas, queryTransactionStatResponse.getFCUBSBODY().getFCUBSWARNINGRESP(), QUERY_TRANSACTIONS_STAT);
            errores = Alerts.setErroresOBTFLC(errores, queryTransactionStatResponse.getFCUBSBODY().getFCUBSERRORRESP(), QUERY_TRANSACTIONS_STAT);

            cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType queryTransactionStatError
                    = hasErrorOBTLFC(queryTransactionStatResponse.getFCUBSBODY().getFCUBSERRORRESP());
            logger.info("queryTransactionStatResponse ==> {}", queryTransactionStatResponse);
            if (queryTransactionStatError != null)
            {
                estados.put("resultadoQueryTransactionStat", "ERROR");
            } else
            {
                estados.put("resultadoQueryTransactionStat", "OK");
            }
        }
    }

    private IngresoAvisoCobroBGResponseDTO responseAvisoCobroBG14(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            HashMap<String, String> estados,
            String branchCode,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) throws DatatypeConfigurationException, ParseException {
        estados.put("flujoCompleto", "NOOK");
        estados.put("IngresoAvisoCobroBG", "");
        estados.put("resultadoQueryOnlineCalc", "NOOK");
        estados.put("resultadoUploadClRollover", "NOOK");
        //1-. Se llama a servicio queryOnlineCalc
        QUERYONLINECALCIOFSREQ requestCore = QueryOnlineCallMapper.output(
                request,
                headers,
                headers.getUsuario()
        );
        QUERYONLINECALCIOFSRES queryonlinecalciofsres = this.gateway.queryOnlineCalcMessage(requestCore);

        alertas = Alerts.setAdvertenciasFCUBSCL(alertas, queryonlinecalciofsres.getFCUBSBODY().getFCUBSWARNINGRESP(), QUERY_ONLINE_CALC);
        errores = Alerts.setErroresFCUBSCL(errores, queryonlinecalciofsres.getFCUBSBODY().getFCUBSERRORRESP(), QUERY_ONLINE_CALC);

        ERRORDETAILSType queryOnlineCalcError = hasError(queryonlinecalciofsres
                .getFCUBSBODY().getFCUBSERRORRESP());
        if (queryOnlineCalcError != null)
        {
            estados.put("resultadoQueryOnlineCalc", "ERROR");
        } else
        {
            estados.put("resultadoQueryOnlineCalc", "OK");
        }
        CREATEMANUALROLLOVERFSFSRES createManualRolloverFSFSRes = null;
        if ("OK".equals(estados.get("resultadoQueryOnlineCalc"))) {
            try
            {
                //2-. llamada a uploadClRolloverChannel
                CREATEMANUALROLLOVERFSFSREQ  createManualRolloverFSFSReq =
                        UploadCLRolloverMapper.output(queryonlinecalciofsres, request, headers);
                createManualRolloverFSFSRes =
                        this.gateway.uploadClRolloverMessage(createManualRolloverFSFSReq);

                alertas = Alerts.setAdvertenciasFCUBSCL(alertas, createManualRolloverFSFSRes.getFCUBSBODY().getFCUBSWARNINGRESP(), CREATE_MANUAL_ROLLOVER);
                errores = Alerts.setErroresFCUBSCL(errores, createManualRolloverFSFSRes.getFCUBSBODY().getFCUBSERRORRESP(), CREATE_MANUAL_ROLLOVER);

                estados.put("resultadoUploadClRollover", "OK");
                ERRORDETAILSType uploadRolloverError = hasError(createManualRolloverFSFSRes
                        .getFCUBSBODY().getFCUBSERRORRESP());
                if (uploadRolloverError != null)
                {
                    estados.put("resultadoUploadClRollover", "ERROR");
                    DescripcionAlertaDTO error = new DescripcionAlertaDTO();
                    error.setCodigo(uploadRolloverError.getECODE());
                    error.setDescripcion(uploadRolloverError.getEDESC());
                }
            }
            catch (WebServiceIOException we)
            {
                logger.error("caida de servicio UploadCLRollover", we);
                estados.put("resultadoUploadClRollover", "ERROR");
                if (we.getCause() instanceof SocketTimeoutException)
                {
                    estados.put("resultadoUploadClRollover", "TIMEOUT");
                    revisarEstadoCore(request, headers, alertas, errores, estados, branchCode);
                }
            }
        }
        if ("OK".equals(estados.get("resultadoUploadClRollover")) || "OK".equals(
                estados.get("resultadoConsultaEstadoCore")))
        {
            estados.put("flujoCompleto", "OK");
        } else
        {
            estados.put("flujoCompleto", "ERROR");
            callReverseBgTransaction(request, headers, estados, alertas, errores);
        }
        //Prepara respuesta final OK
        return OutputResponseMapper.output(
                estados.get("flujoCompleto"),
                createManualRolloverFSFSRes,
                request,
                headers,
                alertas,
                errores
        );
    }

    private IngresoAvisoCobroBGResponseDTO responseAvisoCobroBG66(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    )
    {
        // Llamar bus
        throw new NotImplementedException("Error Flujo 6.6, NOT IMPLEMENTED EXCEPTION");
    }

    private String getBranchByTransactionID(String idTransaccion) {
        final FlowAccountResponseDTO flujoResponse =
                this.msFlujoTrxID.getIsFlujoPostventa(idTransaccion);
        if (flujoResponse.isExists()) {
            return flujoResponse.getBranchCode();
        }
        return null;
    }

    private void revisarEstadoCore(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores,
            HashMap<String, String> estados,
            String branchCode
    ) throws DatatypeConfigurationException, ParseException {
        try
        {
            //3-. llamado QueryTxnStatusIOS
            QUERYTXNSTATUSIOFSREQ queryTxnStatusIOFSReq = QueryTxnStatusMapper.output(request, headers);
            QUERYTXNSTATUSIOFSRES querytxnstatusiofsres =
                    this.gateway.queryTxnStatusMessage(queryTxnStatusIOFSReq);

            alertas = Alerts.setAdvertenciasFCUBSCL(alertas, querytxnstatusiofsres.getFCUBSBODY().getFCUBSWARNINGRESP(), QUERY_TXN_STATUS);
            errores = Alerts.setErroresFCUBSCL(errores, querytxnstatusiofsres.getFCUBSBODY().getFCUBSERRORRESP(), QUERY_TXN_STATUS);

            if ("SUCCESS".equals(querytxnstatusiofsres.getFCUBSHEADER().getMSGSTAT().value()))
            {
                estados.put("resultadoConsultaEstadoCore", "OK");
            }
        } catch (WebServiceIOException we)
        {
            logger.error("caida de servicio consulta estado core", we);
            estados.put("resultadoConsultaEstadoCore", "ERROR");
            if (we.getCause() instanceof SocketTimeoutException)
            {
                estados.put("resultadoConsultaEstadoCore", "TIMEOUT");
                reversarCore(request, headers, alertas, errores, estados, branchCode);
            }
        }
    }

    private void reversarCore(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores,
            HashMap<String, String> estados,
            String branchCode
    ) throws DatatypeConfigurationException, ParseException {
        REVERSEACCOUNTFSFSREQ reverseAccountFSFSReq =
                RequestReverseAccountCoreMapper.output(request, headers, branchCode);
        REVERSEACCOUNTFSFSRES responseReversarCore = this.gateway.reverseAccountMessage(reverseAccountFSFSReq);

        alertas = Alerts.setAdvertenciasFCUBSCL(alertas, responseReversarCore.getFCUBSBODY().getFCUBSWARNINGRESP(), REVERSE_ACCOUNT);
        errores = Alerts.setErroresFCUBSCL(errores, responseReversarCore.getFCUBSBODY().getFCUBSERRORRESP(), REVERSE_ACCOUNT);

        ERRORDETAILSType reversePaymentError = hasError(responseReversarCore.getFCUBSBODY().getFCUBSERRORRESP());
        estados.put("resultadoUploadClReverse", "OK");
        if (reversePaymentError != null) {
            estados.put("resultadoUploadClReverse", "ERROR");
            DescripcionAlertaDTO error = new DescripcionAlertaDTO();
            error.setCodigo(reversePaymentError.getECODE());
            error.setDescripcion(reversePaymentError.getEDESC());
            alertas.add(error);
        }
    }

    private void callReverseBgTransaction(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            HashMap<String, String> estados,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        REVERSEBGTRANSACTIONFSFSREQ reverseBGTransactionReq = ReverseBGTransactionMapper.output(request, headers);
        REVERSEBGTRANSACTIONFSFSRES reverseBGTransactionRes =
                this.gateway.reverseBGTransactionMessage(reverseBGTransactionReq);

        alertas = Alerts.setAdvertenciasOBTFLC(alertas, reverseBGTransactionRes.getFCUBSBODY().getFCUBSWARNINGRESP(), REVERSE_BG_TRANSACTION);
        errores = Alerts.setErroresOBTFLC(errores, reverseBGTransactionRes.getFCUBSBODY().getFCUBSERRORRESP(), REVERSE_BG_TRANSACTION);

        cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType reverseBGTransactionError
                = hasErrorOBTLFC(reverseBGTransactionRes.getFCUBSBODY().getFCUBSERRORRESP());
        if (reverseBGTransactionError != null)
        {
            logger.info("createGuaranteeClaim ERROR");
            estados.put("resultadoCreateGuaranteeClaim", "ERROR");
        } else
        {
            logger.info("createGuaranteeClaim OK");
            estados.put("resultadoCreateGuaranteeClaim", "OK");
        }
    }

    private cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType hasErrorOBTLFC(
            List<cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORType> fcubserrorresp)
    {
        cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType errorDetails = null;
        if (fcubserrorresp != null
                && !fcubserrorresp.isEmpty())
        {
            cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORType errors = fcubserrorresp.get(0);
            if (errors.getERROR() != null && !errors.getERROR().isEmpty())
            {
                errorDetails = errors.getERROR().get(0);
                return errorDetails;
            }
        }
        return errorDetails;
    }

    private ERRORDETAILSType hasError(List<ERRORType> fcubserrorresp)
    {
        ERRORDETAILSType errorDetails = null;
        if (fcubserrorresp != null
                && !fcubserrorresp.isEmpty())
        {
            ERRORType errors = fcubserrorresp.get(0);
            if (errors.getERROR() != null && !errors.getERROR().isEmpty())
            {
                errorDetails = errors.getERROR().get(0);
                return errorDetails;
            }
        }
        return errorDetails;
    }
}
