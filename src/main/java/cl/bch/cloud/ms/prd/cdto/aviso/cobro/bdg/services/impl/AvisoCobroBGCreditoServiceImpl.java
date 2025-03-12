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
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi.RenovarCreditoRq;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditors.mpi.RenovarCreditoRs;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi.ReversarRenovacionRq;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrs.mpi.ReversarRenovacionRs;
import org.apache.commons.lang3.NotImplementedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;
import org.springframework.ws.client.WebServiceIOException;

import javax.xml.datatype.DatatypeConfigurationException;
import java.net.SocketTimeoutException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class AvisoCobroBGCreditoServiceImpl implements AvisoCobroBGCreditoService {
    private final static String CREATE_GUARANTEE_CLAIM = "CREATEGUARANTEECLAIM";
    private final static String QUERY_TRANSACTIONS_STAT = "QUERYTRANSACTIONSSTAT";
    private final static String REVERSE_BG_TRANSACTION = "REVERSEBGTRANSACTION";
    private final static String QUERY_ONLINE_CALC = "QUERYONLINECALC";
    private final static String CREATE_MANUAL_ROLLOVER = "CREATEMANUALROLLOVER";
    private final static String QUERY_TXN_STATUS = "QUERYTXNSTATUS";
    private final static String REVERSE_ACCOUNT = "REVERSEACCOUNT";
    private final static String OK = "OK";
    private final static String SUCCESS = "SUCCESS";
    private final static String ESTADO_FLUJO_COMPLETO = "flujoCompleto";
    private final static String ESTADO_CREATE_GUARANTEE_CLAIM = "resultadoCreateGuaranteeClaim";
    private final static String ESTADO_REVERSE_BG_BOLETA = "resultadoReverseBGTRansaction";
    private final static String ESTADO_QUERY_TRANSACTIONS_STAT = "resultadoQueryTransactionsStat";
    private final static String ESTADO_QUERY_ONLINE_CALC = "resultadoQueryOnlineCalc";
    private final static String ESTADO_RENOVACION_CRED = "resultadoRenovarCredito";
    private final static String ESTADO_REVERSA_RENOV = "resultadoReversarRenovacion";
    private final static String ESTADO_UPLOAD_CL_ROLLOVER = "resultadoUploadClRollover";
    private final static String ESTADO_CONSULTA_CORE = "resultadoConsultaEstadoCore";
    private final static String RESULTADO_ESTADO_NO_OK = "NOOK";
    private final static String RESULTADO_ESTADO_ERROR = "ERROR";

    private static final Logger LOGGER = LoggerFactory.getLogger(AvisoCobroBGCreditoServiceImpl.class);
    private final Environment env;
    private final IFlujoVentaPostVentaFeignClient msFlujoTrxID;
    private final InternalIntegrationGatewayService gateway;
    private final View error;

    @Autowired
    public AvisoCobroBGCreditoServiceImpl(
            Environment env,
            IFlujoVentaPostVentaFeignClient msFlujoTrxID,
            InternalIntegrationGatewayService gateway,
            View error) {
        this.env = env;
        this.msFlujoTrxID = msFlujoTrxID;
        this.gateway = gateway;
        this.error = error;
    }

    @Override
    public IngresoAvisoCobroBGResponseDTO consultarAvisoCobroBGCredito(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        LOGGER.info("Inicio consultarAvisoCobroBGCredito services");
        List<DescripcionAlertaDTO> alertas = new ArrayList<>();
        List<DescripcionAlertaDTO> errores = new ArrayList<>();
        HashMap<String, String> estados = new HashMap<>();
        estados.put(ESTADO_FLUJO_COMPLETO, RESULTADO_ESTADO_NO_OK);
        estados.put("IngresoAvisoCobroBG", "");

        validarAvisoCobro(request, headers, estados, alertas, errores);
        if (LOGGER.isInfoEnabled() || LOGGER.isDebugEnabled()) {
            LOGGER.info("ESTADO resultadoCreateGuaranteeClaim ===> [{}]", estados.get(ESTADO_CREATE_GUARANTEE_CLAIM));
        }
        if (LOGGER.isInfoEnabled() || LOGGER.isDebugEnabled()) {
            LOGGER.info("ESTADO resultadoQueryTransactionStat ===> [{}]", estados.get(ESTADO_QUERY_TRANSACTIONS_STAT));
        }
        if (OK.equals(estados.get(ESTADO_CREATE_GUARANTEE_CLAIM)) && OK.equals(estados.get(ESTADO_QUERY_TRANSACTIONS_STAT))) {
            final String branchCode = this.getBranchByTransactionID(request.getIngresarAvisoCobroBGRq().getCredito().getNumeroCredito());
            LOGGER.info("Codigo id transaccion ==> {}", branchCode);
            if (branchCode != null) {
                LOGGER.info("Flujo 14.7");
                // 14
                String user14 = env.getProperty("properties.core14." + headers.getIdCanal() + ".user");
                if(user14 == null){
                    user14 = env.getProperty("properties.core14.default.user");
                }
                headers.setUsuario(user14);
                return responseAvisoCobroBG14(request, headers, estados, branchCode, alertas, errores);
            } else {
                LOGGER.info("Flujo 6.6");
                // 66
                return responseAvisoCobroBG66(request, headers, estados, alertas, errores);
            }
        } else {
            callReverseBgTransaction(headers, estados, alertas, errores);
            return OutputResponseMapper.output(
                    RESULTADO_ESTADO_ERROR,
                    null,
                    request,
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
        LOGGER.info("Init validarAvisoCobro");
        estados.put(ESTADO_CREATE_GUARANTEE_CLAIM, RESULTADO_ESTADO_NO_OK);
        estados.put(ESTADO_QUERY_TRANSACTIONS_STAT, RESULTADO_ESTADO_NO_OK);
        //1-. Se llama a servicio createGuaranteeClaim
        CREATEGUARANTEECLAIMFSFSREQ createGuaranteeClaimRequest =
                CreateGuaranteeClaimMapper.output(request, headers);
        LOGGER.info("Llamada OBTFLCService metodo createGuaranteeClaim");
        CREATEGUARANTEECLAIMFSFSRES createGuaranteeClaimResponse =
                this.gateway.createGuaranteeClaimMessage(createGuaranteeClaimRequest);

        Alerts.setAdvertenciasOBTFLC(alertas, createGuaranteeClaimResponse.getFCUBSBODY().getFCUBSWARNINGRESP(), CREATE_GUARANTEE_CLAIM);
        Alerts.setErroresOBTFLC(errores, createGuaranteeClaimResponse.getFCUBSBODY().getFCUBSERRORRESP(), CREATE_GUARANTEE_CLAIM);

        cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType createGuaranteeClaimError
                = hasErrorOBTLFC(createGuaranteeClaimResponse.getFCUBSBODY().getFCUBSERRORRESP());
        if (createGuaranteeClaimError != null)
        {
            LOGGER.info("createGuaranteeClaim ERROR");
            estados.put(ESTADO_CREATE_GUARANTEE_CLAIM, RESULTADO_ESTADO_ERROR);
        } else
        {
            if (LOGGER.isDebugEnabled() || LOGGER.isInfoEnabled()) {
                LOGGER.info("createGuaranteeClaim OK");
            }
            estados.put(ESTADO_CREATE_GUARANTEE_CLAIM, OK);
        }
        QUERYTRANSACTIONSTATIOFSRES queryTransactionStatResponse = null;
        if (LOGGER.isDebugEnabled() || LOGGER.isInfoEnabled()) {
            LOGGER.info("resultadoCreateGuaranteeClaim estado [{}]", estados.get(ESTADO_CREATE_GUARANTEE_CLAIM));
        }
        if (OK.equals(estados.get(ESTADO_CREATE_GUARANTEE_CLAIM))) {
            //2-. Se llama a servicio queryTransactionStat
            LOGGER.info("Llamada OBTFLCService metodo queryTransactionStat");
            QUERYTRANSACTIONSTATIOFSREQ queryTransactionStatRequest =
                    QueryTransactionsStatMapper.output(request, headers);
            queryTransactionStatResponse =
                    this.gateway.queryTransactionStatMessage(queryTransactionStatRequest);

            Alerts.setAdvertenciasOBTFLC(alertas, queryTransactionStatResponse.getFCUBSBODY().getFCUBSWARNINGRESP(), QUERY_TRANSACTIONS_STAT);
            Alerts.setErroresOBTFLC(errores, queryTransactionStatResponse.getFCUBSBODY().getFCUBSERRORRESP(), QUERY_TRANSACTIONS_STAT);

            cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType queryTransactionStatError
                    = hasErrorOBTLFC(queryTransactionStatResponse.getFCUBSBODY().getFCUBSERRORRESP());
            LOGGER.info("queryTransactionStatResponse ==> {}", queryTransactionStatResponse);
            if (queryTransactionStatError != null)
            {
                LOGGER.info("queryTransactionStat ERROR");
                estados.put(ESTADO_QUERY_TRANSACTIONS_STAT, RESULTADO_ESTADO_ERROR);
            } else
            {
                LOGGER.info("queryTransactionStat OK");
                estados.put(ESTADO_QUERY_TRANSACTIONS_STAT, OK);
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
        estados.put(ESTADO_FLUJO_COMPLETO, RESULTADO_ESTADO_NO_OK);
        estados.put("IngresoAvisoCobroBG", "");
        estados.put(ESTADO_QUERY_ONLINE_CALC, RESULTADO_ESTADO_NO_OK);
        estados.put(ESTADO_UPLOAD_CL_ROLLOVER, RESULTADO_ESTADO_NO_OK);
        //1-. Se llama a servicio queryOnlineCalc
        QUERYONLINECALCIOFSREQ requestCore = QueryOnlineCallMapper.output(
                request,
                headers,
                headers.getUsuario()
        );
        LOGGER.info("Llamada FCUBSCLService metodo queryOnlineCalc");
        QUERYONLINECALCIOFSRES queryonlinecalciofsres = this.gateway.queryOnlineCalcMessage(requestCore);

        Alerts.setAdvertenciasFCUBSCL(alertas, queryonlinecalciofsres.getFCUBSBODY().getFCUBSWARNINGRESP(), QUERY_ONLINE_CALC);
        Alerts.setErroresFCUBSCL(errores, queryonlinecalciofsres.getFCUBSBODY().getFCUBSERRORRESP(), QUERY_ONLINE_CALC);

        ERRORDETAILSType queryOnlineCalcError = hasError(queryonlinecalciofsres
                .getFCUBSBODY().getFCUBSERRORRESP());
        if (queryOnlineCalcError != null)
        {
            LOGGER.info("queryOnlineCalc ERROR");
            estados.put(ESTADO_QUERY_ONLINE_CALC, RESULTADO_ESTADO_ERROR);
        } else
        {
            LOGGER.info("queryOnlineCalc OK");
            estados.put(ESTADO_QUERY_ONLINE_CALC, OK);
        }
        CREATEMANUALROLLOVERFSFSRES createManualRolloverFSFSRes = null;
        if (OK.equals(estados.get(ESTADO_QUERY_ONLINE_CALC))) {
            try
            {
                //2-. llamada a uploadClRolloverChannel
                LOGGER.info("Llamada FCUBSCLService metodo createManualRollover");
                CREATEMANUALROLLOVERFSFSREQ  createManualRolloverFSFSReq =
                        UploadCLRolloverMapper.output(queryonlinecalciofsres, request, headers);
                createManualRolloverFSFSRes =
                        this.gateway.uploadClRolloverMessage(createManualRolloverFSFSReq);

                Alerts.setAdvertenciasFCUBSCL(alertas, createManualRolloverFSFSRes.getFCUBSBODY().getFCUBSWARNINGRESP(), CREATE_MANUAL_ROLLOVER);
                Alerts.setErroresFCUBSCL(errores, createManualRolloverFSFSRes.getFCUBSBODY().getFCUBSERRORRESP(), CREATE_MANUAL_ROLLOVER);

                ERRORDETAILSType uploadRolloverError = hasError(createManualRolloverFSFSRes
                        .getFCUBSBODY().getFCUBSERRORRESP());
                estados.put(ESTADO_UPLOAD_CL_ROLLOVER, OK);
                if (uploadRolloverError != null)
                {
                    LOGGER.info("createManualRollover ERROR");
                    estados.put(ESTADO_UPLOAD_CL_ROLLOVER, RESULTADO_ESTADO_ERROR);
                    DescripcionAlertaDTO error = new DescripcionAlertaDTO();
                    error.setCodigo(uploadRolloverError.getECODE());
                    error.setDescripcion(uploadRolloverError.getEDESC());
                }
            }
            catch (WebServiceIOException we)
            {
                LOGGER.error("caida de servicio UploadCLRollover", we);
                estados.put(ESTADO_UPLOAD_CL_ROLLOVER, RESULTADO_ESTADO_ERROR);
                if (we.getCause() instanceof SocketTimeoutException)
                {
                    estados.put(ESTADO_UPLOAD_CL_ROLLOVER, "TIMEOUT");
                    revisarEstadoCore(request, headers, alertas, errores, estados, branchCode);
                }
            }
        }
        if (OK.equals(estados.get(ESTADO_UPLOAD_CL_ROLLOVER)) || OK.equals(
                estados.get(ESTADO_CONSULTA_CORE)))
        {
            estados.put(ESTADO_FLUJO_COMPLETO, OK);
        } else
        {
            estados.put(ESTADO_FLUJO_COMPLETO, RESULTADO_ESTADO_ERROR);
            callReverseBgTransaction(headers, estados, alertas, errores);
        }
        //Prepara respuesta final OK
        return OutputResponseMapper.output(
                estados.get(ESTADO_FLUJO_COMPLETO),
                createManualRolloverFSFSRes,
                request,
                alertas,
                errores
        );
    }

    private IngresoAvisoCobroBGResponseDTO responseAvisoCobroBG66(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            HashMap<String, String> estados,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) throws DatatypeConfigurationException, ParseException
    {
        LOGGER.info("ESTADO resultadoCreateGuaranteeClaim ===> [{}] [{}]", request, headers);
        // Llamar bus
        estados.put(ESTADO_FLUJO_COMPLETO, RESULTADO_ESTADO_NO_OK);
        estados.put("IngresoAvisoCobroBG66", "");
        estados.put(ESTADO_RENOVACION_CRED, RESULTADO_ESTADO_NO_OK);
        //1-. Se llama a servicio renovarCredito
        try {
            RenovarCreditoRq requestCore = RenovacionCreditoMapper.output(request, headers,
                    headers.getUsuario());

            LOGGER.info("Llamada FCUBSCLService metodo queryOnlineCalc");
            RenovarCreditoRs renovacionResponse = this.gateway.renovarCreditoMessage(requestCore);

            //Valida codigo de respuesta
            if (OK.equals(renovacionResponse.getCodigoRespuesta()) || SUCCESS.equals(renovacionResponse.getCodigoRespuesta())) {
                estados.put(ESTADO_FLUJO_COMPLETO, OK);
            } else {
                estados.put(ESTADO_FLUJO_COMPLETO, RESULTADO_ESTADO_ERROR);
                this.callReverseBgTransaction( headers, estados, alertas, errores);
            }

        } catch (WebServiceIOException we) {
            LOGGER.error("caida de servicio renovacionCredito", we);
            estados.put(ESTADO_RENOVACION_CRED, RESULTADO_ESTADO_ERROR);
            if (we.getCause() instanceof SocketTimeoutException)
            {
                estados.put(ESTADO_RENOVACION_CRED, "TIMEOUT");
                this.callReversaRenovarCredito(request, headers, estados, alertas, errores);
            }
        }

        //Prepara respuesta final OK
        return OutputResponseMapper.output(
                estados.get(ESTADO_FLUJO_COMPLETO),
                null,
                request,
                alertas,
                errores
        );
    }

    private void callReversaRenovarCredito(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers,
            HashMap<String, String> estados,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        LOGGER.info("Llamada al metodo reversarRenovacion");
        estados.put(ESTADO_REVERSA_RENOV, RESULTADO_ESTADO_NO_OK);
        ReversarRenovacionRq requestCore = ReversarRenovacionCreditoMapper.output(request, headers,
                headers.getUsuario());

        ReversarRenovacionRs reverseRes = this.gateway.reversarRenovacionMessage(requestCore);

        if (OK.equals(reverseRes.getCodigoRespuesta()) || SUCCESS.equals(reverseRes.getCodigoRespuesta())) {
            LOGGER.info("reversarRenovacion OK");
            estados.put(ESTADO_REVERSA_RENOV, OK);
            this.callReverseBgTransaction(headers, estados, alertas, errores);
        } else {
            LOGGER.info("reversarRenovacion ERROR");
            estados.put(ESTADO_FLUJO_COMPLETO, RESULTADO_ESTADO_ERROR);
        }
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
            LOGGER.info("Llamada FCUBSCLService metodo queryTxnStatus");
            QUERYTXNSTATUSIOFSRES querytxnstatusiofsres =
                    this.gateway.queryTxnStatusMessage(queryTxnStatusIOFSReq);

            Alerts.setAdvertenciasFCUBSCL(alertas, querytxnstatusiofsres.getFCUBSBODY().getFCUBSWARNINGRESP(), QUERY_TXN_STATUS);
            Alerts.setErroresFCUBSCL(errores, querytxnstatusiofsres.getFCUBSBODY().getFCUBSERRORRESP(), QUERY_TXN_STATUS);

            if (SUCCESS.equals(querytxnstatusiofsres.getFCUBSHEADER().getMSGSTAT().value()))
            {
                estados.put(ESTADO_CONSULTA_CORE, OK);
            }
        } catch (WebServiceIOException we)
        {
            LOGGER.error("caida de servicio consulta estado core", we);
            estados.put(ESTADO_CONSULTA_CORE, RESULTADO_ESTADO_ERROR);
            if (we.getCause() instanceof SocketTimeoutException)
            {
                estados.put(ESTADO_CONSULTA_CORE, "TIMEOUT");
                reversarCore(headers, alertas, errores, estados, branchCode);
            }
        }
    }

    private void reversarCore(
            RequestHeaderDTO headers,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores,
            HashMap<String, String> estados,
            String branchCode
    ) throws DatatypeConfigurationException, ParseException {
        LOGGER.info("Llamada FCUBSCLService metodo reverseAccount");
        REVERSEACCOUNTFSFSREQ reverseAccountFSFSReq =
                RequestReverseAccountCoreMapper.output(headers, branchCode);
        REVERSEACCOUNTFSFSRES responseReversarCore = this.gateway.reverseAccountMessage(reverseAccountFSFSReq);

        Alerts.setErroresFCUBSCL(errores, responseReversarCore.getFCUBSBODY().getFCUBSERRORRESP(), REVERSE_ACCOUNT);

        ERRORDETAILSType reversePaymentError = hasError(responseReversarCore.getFCUBSBODY().getFCUBSERRORRESP());
        estados.put("resultadoUploadClReverse", OK);
        if (reversePaymentError != null) {
            estados.put("resultadoUploadClReverse", RESULTADO_ESTADO_ERROR);
            DescripcionAlertaDTO error = new DescripcionAlertaDTO();
            error.setCodigo(reversePaymentError.getECODE());
            error.setDescripcion(reversePaymentError.getEDESC());
            alertas.add(error);
        }
    }

    private void callReverseBgTransaction(
            RequestHeaderDTO headers,
            HashMap<String, String> estados,
            List<DescripcionAlertaDTO> alertas,
            List<DescripcionAlertaDTO> errores
    ) {
        LOGGER.info("Llamada OBTFLCService metodo reverseBGTransaction");
        REVERSEBGTRANSACTIONFSFSREQ reverseBGTransactionReq = ReverseBGTransactionMapper.output(headers);
        REVERSEBGTRANSACTIONFSFSRES reverseBGTransactionRes =
                this.gateway.reverseBGTransactionMessage(reverseBGTransactionReq);

        Alerts.setAdvertenciasOBTFLC(alertas, reverseBGTransactionRes.getFCUBSBODY().getFCUBSWARNINGRESP(), REVERSE_BG_TRANSACTION);
        Alerts.setErroresOBTFLC(errores, reverseBGTransactionRes.getFCUBSBODY().getFCUBSERRORRESP(), REVERSE_BG_TRANSACTION);

        cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService.ERRORDETAILSType reverseBGTransactionError
                = hasErrorOBTLFC(reverseBGTransactionRes.getFCUBSBODY().getFCUBSERRORRESP());
        if (reverseBGTransactionError != null)
        {
            LOGGER.info("reverseBGTRansaction ERROR");
            estados.put(ESTADO_REVERSE_BG_BOLETA, RESULTADO_ESTADO_ERROR);
        } else
        {
            LOGGER.info("reverseBGTRansaction OK");
            estados.put(ESTADO_REVERSE_BG_BOLETA, OK);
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
