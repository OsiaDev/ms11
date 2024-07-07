package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils.Converters;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import lombok.NoArgsConstructor;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@NoArgsConstructor
public class UploadCLRolloverMapper {
    private static final String HEADER_OPERATION = "CreateManualRollover";
    private static final String PAYMTMODE = "ACC";
    private static final String STTLCCY = "CLP";
    private static final String INTEREST_RATE = "INTEREST_RATE";
    public static final String MAINT_INT = "MAIN_INT";
    public static final String INT_PENAL = "INT_PENAL";
    public static final String EMPTY = "";

    public static CREATEMANUALROLLOVERFSFSREQ output(
            QUERYONLINECALCIOFSRES queryOnlineCalcResponse,
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        CREATEMANUALROLLOVERFSFSREQ output = new CREATEMANUALROLLOVERFSFSREQ();
        output.setFCUBSBODY(mapBody(queryOnlineCalcResponse, request, headers));
        output.setFCUBSHEADER(mapHeader(headers));
        return output;
    }

    private static CREATEMANUALROLLOVERFSFSREQ.FCUBSBODY mapBody(
            QUERYONLINECALCIOFSRES queryOnlineCalcResponse,
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException {
        CREATEMANUALROLLOVERFSFSREQ.FCUBSBODY body = new CREATEMANUALROLLOVERFSFSREQ.FCUBSBODY();
        ManualRolloverFullType typeBody = new ManualRolloverFullType();

        // Converter Dates to XMLGregorianCalendar
        XMLGregorianCalendar calendarFechaOperacion =
                Converters.StringToXMLGregorianCalendar(request.getCredito().getFechaOperacion());
        XMLGregorianCalendar calendarFechaVencimientoNueva =
                Converters.StringToXMLGregorianCalendar(request.getCredito().getFechaVencimientoNueva());
        XMLGregorianCalendar calendarFechaPrimerVencimientoNueva =
                Converters.StringToXMLGregorianCalendar(request.getCredito().getFechaPrimerVencimientoNueva());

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
        udeVal1.setRESOLVEDVAL(new BigDecimal(EMPTY));
        ManualRolloverFullType.EffecDate.UdeVals udeVal2 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal2.setUDEID("MTO_NOTARIO");
        udeVal2.setUDEVAL(new BigDecimal("0"));
        udeVal2.setRATECODE("0");
        udeVal2.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal3 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal3.setUDEID("MTO_REC_COB");
        udeVal3.setUDEVAL(new BigDecimal("0"));
        udeVal3.setRATECODE("0");
        udeVal3.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal4 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal4.setUDEID("MTO_SEGURO");
        udeVal4.setUDEVAL(new BigDecimal("0"));
        udeVal4.setRATECODE("0");
        udeVal4.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal5 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal5.setUDEID("PENAL_MCR_RATE");
        udeVal5.setUDEVAL(new BigDecimal("0"));
        udeVal5.setRATECODE("0");
        udeVal5.setCODEUSAGE("N");
        ManualRolloverFullType.EffecDate.UdeVals udeVal6 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal6.setUDEID("TAX_PURPOSE");
        udeVal6.setUDEVAL(new BigDecimal("0"));
        udeVal6.setRESOLVEDVAL(new BigDecimal("0"));
        ManualRolloverFullType.EffecDate.UdeVals udeVal7 = new ManualRolloverFullType.EffecDate.UdeVals();
        udeVal7.setUDEID("TAX_RATE");
        udeVal7.setUDEVAL(new BigDecimal(EMPTY));
        udeVal7.setRESOLVEDVAL(new BigDecimal(EMPTY));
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
        compSch1.setAMT(new BigDecimal("0"));
        compSch1.setFIRSTDUEDT(calendarFechaPrimerVencimientoNueva);
        compSch1.setFREQ(new BigDecimal(request.getCredito().getComponenteCuotas().getFrecuencia()));
        compSch1.setFORMULANAME("FRM_1");
        compSch1.setSCHTYP("P");
        compSch1.setSCHFLG("N");
        compSch1.setCOMPOUNDDAYS(new BigDecimal(EMPTY));
        compSch1.setCOMPOUNDMONTHS(new BigDecimal(EMPTY));
        compSch1.setCOMPOUNDYEARS(new BigDecimal(EMPTY));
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
        compSch3.setFREQ(new BigDecimal("1"));
        compSch3.setNOOFSCH(new BigDecimal("1"));
        compSch3.setSCHTYP("P");
        compSch3.setSCHFLG("N");

        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> onlinecalcdet =
                getClcomponlinecalc(queryOnlineCalcResponse.getFCUBSBODY().getQUERYONLINECALCFull());
        if (onlinecalcdet.isPresent()) {
            compSch3.setAMT(onlinecalcdet.get().getAMTDUE());
        }
        compSch3.setEMIAMT(new BigDecimal(EMPTY));
        compSch3.setCOMPOUNDDAYS(new BigDecimal(EMPTY));
        compSch3.setCOMPOUNDMONTHS(new BigDecimal(EMPTY));
        compSch3.setCOMPOUNDYEARS(new BigDecimal(EMPTY));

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
        chgSch.setGRACEDAYS(new BigDecimal(EMPTY));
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
        rollComponents1.setAMOUNTROLL(new BigDecimal("0"));
        rollComponents1.setAMOUNTTOWAIVE(new BigDecimal(EMPTY));
        ManualRolloverFullType.AccountRoll.RollComponents rollComponents2 =
                new ManualRolloverFullType.AccountRoll.RollComponents();
        rollComponents2.setCOMPONENTNAME(MAINT_INT);
        rollComponents2.setLIQDTNAMT(getLIQDTNAMT(getQUERYONLINECALCIO.getCLCOMPONLINECALC()));
        rollComponents2.setAMOUNTROLL(new BigDecimal("0"));
        rollComponents2.setAMOUNTTOWAIVE(new BigDecimal(EMPTY));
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
        drollSettlements.setEXCHANGERATE(new BigDecimal("1"));
        drollSettlements.setSTTLBRN(request.getCredito().getOficinaCuentaCorriente());
        drollSettlements.setSTTLACC(request.getCredito().getCuentaCorriente());
        typeBody.getAccountRoll().getDrollSettlements().add(drollSettlements);

        body.setAccountMasterFull(typeBody);
        return body;
    }

    private static Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> getClcomponlinecalc(
            OnlineCalcFullType response) {
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> onlinecalcdet = response.getONLINECALCDET()
                .getCLCOMPONLINECALC()
                .stream()
                .filter(p -> "PRINCIPAL".equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        return onlinecalcdet;
    }

    private static BigDecimal getLIQDTNAMT(List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> list) {
        BigDecimal result;
        BigDecimal mat_amtdue = BigDecimal.ZERO;
        BigDecimal mat_amtvodue = BigDecimal.ZERO;
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc.isPresent()) {
            mat_amtdue = clcomponlinecalc.get().getAMTDUE();
        }

        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc2 = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc2.isPresent()) {
            mat_amtvodue = clcomponlinecalc2.get().getAMTOVDUE();
        }

        List<BigDecimal> values = Arrays.asList(mat_amtdue, mat_amtvodue);
        result = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return result;
    }

    private static BigDecimal getAMTSETTLCLP(List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> list) {
        BigDecimal result;
        BigDecimal int_amtdue = BigDecimal.ZERO;
        BigDecimal mat_amtdue = BigDecimal.ZERO;
        BigDecimal mat_amtvodue = BigDecimal.ZERO;
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc = list.stream()
                .filter(p -> INT_PENAL.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc.isPresent()) {
            int_amtdue = clcomponlinecalc.get().getAMTDUE();
        }
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc2 = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc2.isPresent()) {
            mat_amtdue = clcomponlinecalc2.get().getAMTDUE();
            mat_amtvodue = clcomponlinecalc2.get().getAMTOVDUE();
        }
        List<BigDecimal> values = Arrays.asList(int_amtdue, mat_amtdue, mat_amtvodue);
        result = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return result;
    }

    private static BigDecimal getAMTSETTLCLF(List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> list) {
        BigDecimal result;
        BigDecimal int_amtdue = BigDecimal.ZERO;
        BigDecimal mat_amtdue = BigDecimal.ZERO;
        BigDecimal mat_amtvodue = BigDecimal.ZERO;
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc = list.stream()
                .filter(p -> INT_PENAL.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc.isPresent()) {
            int_amtdue = clcomponlinecalc.get().getAMTLCY();
        }
        Optional<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc2 = list.stream()
                .filter(p -> MAINT_INT.equalsIgnoreCase(p.getCOMPNAME())).findFirst();
        if (clcomponlinecalc2.isPresent()) {
            mat_amtdue = clcomponlinecalc2.get().getAMTDUE();
            mat_amtvodue = clcomponlinecalc2.get().getAMTOVDUE();
        }
        List<BigDecimal> values = Arrays.asList(int_amtdue, mat_amtdue, mat_amtvodue);
        result = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return result;
    }

    private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers) {
        final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
        FCUBDefaultHeaders.setDefaultHeaders(
                typeHeader,
                headers.getIdCanal(),
                headers.getIdTransaccionNegocio(),
                HEADER_OPERATION,
                headers.getUsuario()
        );
        typeHeader.setENTITY("ENTITY_ID1");
        typeHeader.setMODULEID("CL");
        return typeHeader;
    }
}
