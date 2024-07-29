package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.DefaultHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class UploadCLRolloverMapper {
    private static final String HEADER_OPERATION = "CreateManualRollover";
    private static final String PAYMTMODE = "ACC";
    private static final String STTLCCY = "CLP";
    private static final String INTEREST_RATE = "INTEREST_RATE";
    public static final String MAINT_INT = "MAIN_INT";
    public static final String INT_PENAL = "INT_PENAL";
    public static final String EMPTY = "";

    private UploadCLRolloverMapper() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static CREATEMANUALROLLOVERFSFSREQ output(
            QUERYONLINECALCIOFSRES queryOnlineCalcResponse,
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        CREATEMANUALROLLOVERFSFSREQ output = new CREATEMANUALROLLOVERFSFSREQ();
        output.setFCUBSBODY(mapBody(queryOnlineCalcResponse, request));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static CREATEMANUALROLLOVERFSFSREQ.FCUBSBODY mapBody(
            QUERYONLINECALCIOFSRES queryOnlineCalcResponse,
            IngresoAvisoCobroBGRequestDTO request
    ) throws DatatypeConfigurationException, ParseException {
        CREATEMANUALROLLOVERFSFSREQ.FCUBSBODY body = new CREATEMANUALROLLOVERFSFSREQ.FCUBSBODY();
        ManualRolloverFullType typeBody = new ManualRolloverFullType();

        // Converter Dates to XMLGregorianCalendar
        XMLGregorianCalendar calendarFechaOperacion =
                Converters.stringToXMLGregorianCalendar(request.getCredito().getFechaOperacion());
        XMLGregorianCalendar calendarFechaVencimientoNueva =
                Converters.stringToXMLGregorianCalendar(request.getCredito().getFechaVencimientoNueva());
        XMLGregorianCalendar calendarFechaPrimerVencimientoNueva =
                Converters.stringToXMLGregorianCalendar(request.getCredito().getFechaPrimerVencimientoNueva());

        // Get response data OnlineCalcQueryIOType
        OnlineCalcFullType.ONLINECALCDET getQUERYONLINECALCIO =
                queryOnlineCalcResponse.getFCUBSBODY().getQUERYONLINECALCFull().getONLINECALCDET();

        typeBody.setBRN(getQUERYONLINECALCIO.getBRN());
        typeBody.setPROD(getQUERYONLINECALCIO.getPRD());
        typeBody.setALTACCNO(request.getCredito().getNumeroCredito());
        typeBody.setCUSTID(getQUERYONLINECALCIO.getCUSTID());
        typeBody.setBOOKDT(calendarFechaOperacion);
        typeBody.setVALDT(getQUERYONLINECALCIO.getVALDT());
        typeBody.setMATDT(calendarFechaVencimientoNueva);
        typeBody.setMATDT(calendarFechaPrimerVencimientoNueva);
        typeBody.setCCY(STTLCCY);
        typeBody.setACCNO(getQUERYONLINECALCIO.getACCNO());
        typeBody.setAUTHSTATS("A");
        typeBody.setDRPAYMODE(PAYMTMODE);
        typeBody.setCRPAYMODE(PAYMTMODE);
        typeBody.setEXECUTIONDT(calendarFechaOperacion);
        typeBody.setCRPRODAC(request.getCredito().getCuentaCorriente());
        typeBody.setDRPRODAC(request.getCredito().getCuentaCorriente());
        typeBody.setDRACCBRN(request.getCredito().getOficinaCuentaCorriente());
        typeBody.setCRACCBRN(request.getCredito().getOficinaCuentaCorriente());

        //Effect-Date
        ManualRolloverFullType.EffecDate effecDate = new ManualRolloverFullType.EffecDate();
        effecDate.setEFFDT(calendarFechaOperacion);
        ManualRolloverFullType.EffecDate.UdeVals udeVal1 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal1.setUDEID(INTEREST_RATE);
        udeVal1.setUDEVAL(new BigDecimal(request.getCredito().getValorTasa()));
        udeVal1.setRATECODE(EMPTY);
        udeVal1.setCODEUSAGE(EMPTY);
        udeVal1.setRESOLVEDVAL(BigDecimal.ZERO);
        ManualRolloverFullType.EffecDate.UdeVals udeVal2 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal2.setUDEID("MTO_NOTARIO");
        udeVal2.setUDEVAL(BigDecimal.ZERO);
        udeVal2.setRATECODE("0");
        udeVal2.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal3 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal3.setUDEID("MTO_REC_COB");
        udeVal3.setUDEVAL(BigDecimal.ZERO);
        udeVal3.setRATECODE("0");
        udeVal3.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal4 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal4.setUDEID("MTO_SEGURO");
        udeVal4.setUDEVAL(BigDecimal.ZERO);
        udeVal4.setRATECODE("0");
        udeVal4.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal5 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal5.setUDEID("PENAL_MCR_RATE");
        udeVal5.setUDEVAL(BigDecimal.ZERO);
        udeVal5.setRATECODE("0");
        udeVal5.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal6 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal6.setUDEID("TAX_PURPOSE");
        udeVal6.setUDEVAL(BigDecimal.ZERO);
        udeVal6.setRESOLVEDVAL(BigDecimal.ZERO);
        ManualRolloverFullType.EffecDate.UdeVals udeVal7 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal7.setUDEID("TAX_RATE");
        udeVal7.setUDEVAL(BigDecimal.ZERO);
        udeVal7.setRESOLVEDVAL(BigDecimal.ZERO);
        List<ManualRolloverFullType.EffecDate.UdeVals> udeValsList =
                Arrays.asList(udeVal1, udeVal2, udeVal3, udeVal4, udeVal5, udeVal6, udeVal7);
        effecDate.getUdeVals().addAll(udeValsList);
        typeBody.getEffecDate().add(effecDate);

        //Components1 - MAINT_INT
        ManualRolloverFullType.Components components1 = new ManualRolloverFullType.Components();
        components1.setCOMPNAME(MAINT_INT);
        components1.setSPLINT(EMPTY);
        components1.setSETTLCCY(STTLCCY);

        //compSch1
        ManualRolloverFullType.Components.CompSch compSch1 = new ManualRolloverFullType.Components.CompSch();
        compSch1.setUNIT(request.getCredito().getComponenteCuotas().getPeriodicidad());
        compSch1.setAMT(BigDecimal.ZERO);
        compSch1.setFIRSTDUEDT(calendarFechaPrimerVencimientoNueva);
        compSch1.setFREQ(new BigDecimal(request.getCredito().getComponenteCuotas().getFrecuencia()));
        compSch1.setFORMULANAME("FRM_1");
        compSch1.setSCHTYP("P");
        compSch1.setSCHFLG("N");
        compSch1.setCOMPOUNDDAYS(BigDecimal.ZERO);
        compSch1.setCOMPOUNDMONTHS(BigDecimal.ZERO);
        compSch1.setCOMPOUNDYEARS(BigDecimal.ZERO);
        List<ManualRolloverFullType.Components.CompSch> compSches = Arrays.asList(compSch1);
        components1.getCompSch().addAll(compSches);
        typeBody.getComponents().add(components1);

        //Components2 - PRINCIPAL
        ManualRolloverFullType.Components components2 = new ManualRolloverFullType.Components();
        components2.setCOMPNAME("PRINCIPAL");
        components2.setSPLINT(EMPTY);
        components2.setSETTLCCY(STTLCCY);
        //compSch2
        ManualRolloverFullType.Components.CompSch compSch2 = new ManualRolloverFullType.Components.CompSch();
        compSch2.setUNIT("D");
        compSch2.setFIRSTDUEDT(calendarFechaOperacion);
        compSch2.setFREQ(BigDecimal.ONE);
        compSch2.setNOOFSCH(BigDecimal.ONE);
        compSch2.setSCHTYP("D");
        compSch2.setSCHFLG("N");
        //compSch3
        ManualRolloverFullType.Components.CompSch compSch3 = new ManualRolloverFullType.Components.CompSch();
        compSch3.setUNIT("B");
        compSch3.setFIRSTDUEDT(calendarFechaVencimientoNueva);
        compSch3.setFREQ(BigDecimal.ONE);
        compSch3.setNOOFSCH(BigDecimal.ONE);
        compSch3.setSCHTYP("P");
        compSch3.setSCHFLG("N");

        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> onlinecalcdet =
                getClcomponlinecalc(queryOnlineCalcResponse.getFCUBSBODY().getQUERYONLINECALCFull());
        if (onlinecalcdet.isPresent()) {
            compSch3.setAMT(onlinecalcdet.get().getAMTDUE());
        }
        compSch3.setEMIAMT(BigDecimal.ZERO);
        compSch3.setCOMPOUNDDAYS(BigDecimal.ZERO);
        compSch3.setCOMPOUNDMONTHS(BigDecimal.ZERO);
        compSch3.setCOMPOUNDYEARS(BigDecimal.ZERO);

        List<ManualRolloverFullType.Components.CompSch> compSches2 = Arrays.asList(compSch2, compSch3);
        components2.getCompSch().addAll(compSches2);
        typeBody.getComponents().add(components2);

        //ChgComp
        ManualRolloverFullType.ChgComp chgComp = new ManualRolloverFullType.ChgComp();
        chgComp.setDRPAYMODE(PAYMTMODE);
        chgComp.setCRPAYMODE(PAYMTMODE);
        chgComp.setDRACCBRN(request.getCredito().getOficinaCuentaCorriente());
        chgComp.setCRACCBRN(request.getCredito().getOficinaCuentaCorriente());
        chgComp.setDRPRODAC(request.getCredito().getCuentaCorriente());
        chgComp.setCRPRODAC(request.getCredito().getCuentaCorriente());
        chgComp.setCOMPCHGCCY(EMPTY);
        ManualRolloverFullType.ChgComp.ChgSch chgSch = new ManualRolloverFullType.ChgComp.ChgSch();
        chgSch.setGRACEDAYS(BigDecimal.ZERO);
        chgSch.setCAPITALIZED(EMPTY);
        ManualRolloverFullType.ChgComp.ChgDtls chgDtls = new ManualRolloverFullType.ChgComp.ChgDtls();
        chgDtls.setCOMPNAME("NOTARIO");
        chgComp.getChgSch().add(chgSch);
        typeBody.getChgComp().add(chgComp);

        //AccountRoll
        ManualRolloverFullType.AccountRoll accountRoll = new ManualRolloverFullType.AccountRoll();
        accountRoll.setEXECUTIONDATE(calendarFechaOperacion);
        accountRoll.setVALUEDATE(calendarFechaOperacion);
        accountRoll.setCURRENCY(STTLCCY);

        //RollComponents
        ManualRolloverFullType.AccountRoll.RollComponents rollComponents1 =
                new ManualRolloverFullType.AccountRoll.RollComponents();
        rollComponents1.setCOMPONENTNAME(INT_PENAL);
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> onlinecalcdet2 =
                getClcomponlinecalc(queryOnlineCalcResponse.getFCUBSBODY().getQUERYONLINECALCFull());
        if (onlinecalcdet2.isPresent()) {
            rollComponents1.setLIQDTNAMT(onlinecalcdet.get().getAMTDUE());
        }
        rollComponents1.setAMOUNTROLL(BigDecimal.ZERO);
        rollComponents1.setAMOUNTTOWAIVE(BigDecimal.ZERO);
        ManualRolloverFullType.AccountRoll.RollComponents rollComponents2 =
                new ManualRolloverFullType.AccountRoll.RollComponents();
        rollComponents2.setCOMPONENTNAME(MAINT_INT);
        rollComponents2.setLIQDTNAMT(getLIQDTNAMT(getQUERYONLINECALCIO.getCLCOMPONLINECALC()));
        rollComponents2.setAMOUNTROLL(BigDecimal.ZERO);
        rollComponents2.setAMOUNTTOWAIVE(BigDecimal.ZERO);
        List<ManualRolloverFullType.AccountRoll.RollComponents> rollComponentsList =
                Arrays.asList(rollComponents1, rollComponents2);
        accountRoll.getRollComponents().addAll(rollComponentsList);
        typeBody.setAccountRoll(accountRoll);

        //DrollSettlements
        ManualRolloverFullType.AccountRoll.DrollSettlements drollSettlements =
                new ManualRolloverFullType.AccountRoll.DrollSettlements();
        drollSettlements.setPAYMENTMODE(PAYMTMODE);
        drollSettlements.setSTTLCCY(STTLCCY);
        if (STTLCCY.equalsIgnoreCase(getQUERYONLINECALCIO.getCCY())) {
            drollSettlements.setAMTSETTL(getAMTSETTLCLF(getQUERYONLINECALCIO.getCLCOMPONLINECALC()));
        } else {
            drollSettlements.setAMTSETTL(getAMTSETTLCLP(getQUERYONLINECALCIO.getCLCOMPONLINECALC()));
        }
        drollSettlements.setEXCHANGERATE(BigDecimal.ONE);
        drollSettlements.setSTTLBRN(request.getCredito().getOficinaCuentaCorriente());
        drollSettlements.setSTTLACC(request.getCredito().getCuentaCorriente());
        typeBody.getAccountRoll().getDrollSettlements().add(drollSettlements);

        body.setAccountMasterFull(typeBody);
        return body;
    }

    private static Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> getClcomponlinecalc(
            OnlineCalcFullType response) {
        return response.getONLINECALCDET()
                .getCLCOMPONLINECALC()
                .stream()
                .filter(p -> "PRINCIPAL".equalsIgnoreCase(p.getCOMPNAME())).findFirst();
    }

    private static BigDecimal getLIQDTNAMT(List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> list) {
        BigDecimal result;
        BigDecimal matAmtdue = BigDecimal.ZERO;
        BigDecimal matAmtvodue = BigDecimal.ZERO;
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc.isPresent()) {
            matAmtdue = clcomponlinecalc.get().getAMTDUE();
        }

        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc2 = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc2.isPresent()) {
            matAmtvodue = clcomponlinecalc2.get().getAMTOVDUE();
        }

        List<BigDecimal> values = Arrays.asList(matAmtdue, matAmtvodue);
        result = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return result;
    }

    private static BigDecimal getAMTSETTLCLP(List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> list) {
        BigDecimal result;
        BigDecimal intAmtdue = BigDecimal.ZERO;
        BigDecimal matAmtdue = BigDecimal.ZERO;
        BigDecimal matAmtvodue = BigDecimal.ZERO;
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc = list.stream()
                .filter(p -> INT_PENAL.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc.isPresent()) {
            intAmtdue = clcomponlinecalc.get().getAMTDUE();
        }
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc2 = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc2.isPresent()) {
            matAmtdue = clcomponlinecalc2.get().getAMTDUE();
            matAmtvodue = clcomponlinecalc2.get().getAMTOVDUE();
        }
        List<BigDecimal> values = Arrays.asList(intAmtdue, matAmtdue, matAmtvodue);
        result = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return result;
    }

    private static BigDecimal getAMTSETTLCLF(List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> list) {
        BigDecimal result;
        BigDecimal intAmtdue = BigDecimal.ZERO;
        BigDecimal matAmtdue = BigDecimal.ZERO;
        BigDecimal matAmtvodue = BigDecimal.ZERO;
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc = list.stream()
                .filter(p -> INT_PENAL.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc.isPresent()) {
            intAmtdue = clcomponlinecalc.get().getAMTLCY();
        }
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc2 = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc2.isPresent()) {
            matAmtdue = clcomponlinecalc2.get().getAMTDUE();
            matAmtvodue = clcomponlinecalc2.get().getAMTOVDUE();
        }
        List<BigDecimal> values = Arrays.asList(intAmtdue, matAmtdue, matAmtvodue);
        result = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return result;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        DefaultHeaderDTO defaultHeaderDTO = new DefaultHeaderDTO();
        defaultHeaderDTO.setIdTransaccion(headers.getIdTransaccionNegocio());
        defaultHeaderDTO.setIdCanal(headers.getIdCanal());
        defaultHeaderDTO.setOperacion(HEADER_OPERATION);
        defaultHeaderDTO.setUser(headers.getUsuario());
        FCUBDefaultHeaders.setDefaultHeaders(
                typeHeader,
                defaultHeaderDTO
        );
        typeHeader.setENTITY("ENTITY_ID1");
        typeHeader.setMODULEID("CL");
        return typeHeader;
    }
}
