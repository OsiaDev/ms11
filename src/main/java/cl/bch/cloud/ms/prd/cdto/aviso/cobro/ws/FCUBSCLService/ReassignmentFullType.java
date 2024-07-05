
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Reassignment-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Reassignment-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRODCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SUBSIDYCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="MATTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NETPRIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INDEXXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BILLREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMITTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BILL_DUE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMTAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AUTOMANROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDEROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOVERTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PASSBOOKFAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ATMFAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRACKRECEVALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRACKRECEVMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMENDPASTPAIDSCHS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHEQUEBOOKFAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQDBACKVALUESCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQCOMPDATESFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RETRIESALIQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PARTIALLIQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALIQREVPMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTARYAUTOCONF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRIMAPPLID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PACKCREDIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALLOWBLKPMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOOFINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UPSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GIROSVCCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERACCCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTACCDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GIROSVCDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERACCDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECHKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERSION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="DERIVED_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RESIDUALVALBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RESIDUALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RESIDUALAUTOLIQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LEASETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LEASEPAYMENTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTERESTSUBSIDYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RESIDUALSUBSIDYALLOW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RESIDUALSUBSIDYVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SUPPLIERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FAASSETREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSURANCECOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LEASEEXTEND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CALCREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BACKVALEFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="RATECODEPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALLOWBACKPERIODENTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTSTMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RESIDUALAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEXTACCRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="HASPROB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="STOPACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDEDSTAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMORTIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RECALCACCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ARVNAPPLIED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LINKEDREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LINKAGETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUTOFFTRANS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DELINQUENCYST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXECUTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MIGRATIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="USGTST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LASTINTRAACCRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOANTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LINEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MORTGAGEGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRIMAPPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USEGUARANTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MINAMTDUERULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FIRSTPAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOAN_AGAINST_SAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROJECT_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOTAL_PRIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RETRIES_ADVICE_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOAN_STLMNT_NOTICEFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTICE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPECTED_CLOSURE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRODUCT_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTO_CLOSE_COLLATERAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAX_RNOG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RNOG_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SECR_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUS_CHANGE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COLL_TAKOVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RATE_CHANGE_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMOUNTBLOCKFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LCREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PURCHASERFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_DETAILS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_DETAILS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_DETAILS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_DETAILS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTCALCREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Promotions" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BENCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PROMOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROMOID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Account-Stats" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPECTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OUTSTANDING" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ADVANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Othr-Applicants" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RESPONSIBILITY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LIABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABILITYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EFFECDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Hol-Periods" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="HOLPERDS" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Effec-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="Ude-Vals" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DATE_FIELD1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Roll-Comp" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ude-Rate-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PERIODSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PERIODENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Checklist" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Remarks" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Components" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRDCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXCHANGERATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATEDRATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATIONREFNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORGEXCHRATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHANGERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATEDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATIONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXP_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Comp-Sch" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Acc-Sch-Cmp" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Disbursals" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="TOT_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CUR_DISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="Cltbs-Split-Sttl-Detail" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="UI_SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Revisions" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="APPLIEDFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Comp-Gua-Cust" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CUSTNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Comp-Gua-Custacc" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="GUACIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="GUAACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="GUACCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="GUAACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Chg-Comp" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DEF_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXCHANGERATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHANGERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Chg-Sch" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Chg-Dtls" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Linkages" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTBLKNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONVERTLINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONVERTPAIDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKED_PERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Advices" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Adv-Suppress" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Credit-Score" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CREDIRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AUTOCRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AGENCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTCRSCORE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RULENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Asset-Vehicle" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Asset-Home" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OCCUPANCYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETWIDTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETLENGTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PURCHASEORDERNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GEOCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Asset-Valuations" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="VALSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALSUPPLEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALEDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WHOLESALEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RETAILVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="USGLVL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IMPACTUSGLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Asset-Others" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Asset-Prop" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="OFFSETMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LENDMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPOWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Financials" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FINANCETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FINSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Liabilities" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Other-Income" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INCOMETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udf" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDDATE6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDATE7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Coll-Linkages-A" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="Takeovrdet" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COLLATERAL_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMOUNT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="TAK_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DT_OF_TKOVR" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACCNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT_SEQUENCE_NUMBER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Irr" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="IRR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ACQTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CURNPVACCR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CALCNPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NPVCALCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Swift" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRNSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OURCORRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST1CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST2CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST3CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST4CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST5CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udf-Others" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESCCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR37" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cltbs-Account-Statement" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Account-Emi-Chg" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Intermediary" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INTERMEDIARY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY_RATIO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Coll-Linkages" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKED_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OVERALL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="HAIRCUT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKED_PER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UTILIZATION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UTIL_AMT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COLLCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMMITMENTPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STATUS_NEW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TAKENOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABILITY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Char" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Num" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Acc-Liq-Order" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Liq-Order1" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Aprc" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EXTERNAL_COST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="APRC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnMIS-Full-Type" minOccurs="0"/>
 *         <element name="Extsys-Ws-Master" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnExtsysDtls-Full-Type" minOccurs="0"/>
 *         <element name="Account-Main" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnSecurityDtls-Full-Type" minOccurs="0"/>
 *         <element name="Acc-Master" type="{http://fcubs.ofss.com/service/FCUBSCLService}Cicmtast-Full-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/FCUBSCLService}Cscdoctr-Full-Type" minOccurs="0"/>
 *         <element name="TXNUDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCLService}TXNUDFDETAILSType" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Reassignment-Full-Type", propOrder = {
    "accno",
    "brn",
    "applno",
    "prod",
    "prodcat",
    "userdefstat",
    "altaccno",
    "userrefno",
    "subsidycustid",
    "custid",
    "bookdt",
    "valdt",
    "matdt",
    "ccy",
    "amtfinanced",
    "mattyp",
    "netprin",
    "indexxrate",
    "billrefno",
    "committyp",
    "loantovalue",
    "billdueamt",
    "amtavl",
    "automanroll",
    "schbasis",
    "uderollover",
    "rollovertyp",
    "splamt",
    "passbookfac",
    "atmfac",
    "trackrecevaliq",
    "trackrecevmliq",
    "liquidationmode",
    "amendpastpaidschs",
    "chequebookfac",
    "liqdbackvaluesch",
    "liqcompdatesflg",
    "retriesaliq",
    "partialliqd",
    "aliqrevpmt",
    "rollby",
    "rollallowed",
    "notaryautoconf",
    "custname",
    "downpayamt",
    "origstdt",
    "primapplid",
    "interinit",
    "intercode",
    "packcredit",
    "stopdsbr",
    "recalcannuity",
    "allowblkpmt",
    "noofins",
    "emiamt",
    "duedateson",
    "freq",
    "frequnit",
    "insstdt",
    "drpaymode",
    "crpaymode",
    "craccbrn",
    "clgbkcr",
    "clgbrncr",
    "instnocr",
    "routingnocr",
    "endptcr",
    "clgprodcr",
    "sectorcr",
    "upsourcecr",
    "giromodecr",
    "girosvccr",
    "gironumcr",
    "payeracccr",
    "payerbkcr",
    "payerbrncr",
    "payeradd1CR",
    "payeradd2CR",
    "payeradd3CR",
    "payeradd4CR",
    "extaccnocr",
    "extaccnamecr",
    "pccatcr",
    "draccbrn",
    "extaccdr",
    "extaccnamedr",
    "clgbkdr",
    "clgbrndr",
    "pccatdr",
    "instnodr",
    "routingdr",
    "endptdr",
    "clgproddr",
    "sectordr",
    "upsourcedr",
    "giromodedr",
    "girosvcdr",
    "gironumdr",
    "payeraccdr",
    "payerbkdr",
    "payerbrndr",
    "payeradd1DR",
    "payeradd2DR",
    "payeradd3DR",
    "payeradd4DR",
    "cardno",
    "calcgp",
    "txnstat",
    "authstats",
    "makerid",
    "makerdt",
    "chechkerid",
    "checkerstamp",
    "version",
    "verno",
    "derivedstat",
    "processno",
    "residualvalbasis",
    "residualval",
    "residualautoliqd",
    "leasetype",
    "leasepaymenttype",
    "interestsubsidyloan",
    "residualsubsidyallow",
    "residualsubsidyvalue",
    "supplierid",
    "faassetref",
    "insurancecompcd",
    "leaseextend",
    "calcreqd",
    "backvaleffdt",
    "ratecodepref",
    "allowbackperiodentry",
    "intstmt",
    "residualamt",
    "nextaccrdt",
    "hasprob",
    "amtdsbr",
    "stopaccr",
    "fundedstat",
    "amortized",
    "recalcaccd",
    "arvnapplied",
    "linkedref",
    "linkagetype",
    "cutofftrans",
    "delinquencyst",
    "executiondt",
    "migrationdt",
    "usgtst",
    "lastintraaccrdt",
    "loantype",
    "lineid",
    "mortgagegrp",
    "primappname",
    "useguarantor",
    "streqd",
    "emifreq",
    "minemi",
    "maxemi",
    "emifrequnit",
    "enddate",
    "minamtduerule",
    "firstpaybydate",
    "loanagainstsal",
    "projectaccount",
    "totalprin",
    "retriesadvicedays",
    "loanstlmntnoticeflg",
    "noticedate",
    "expectedclosuredate",
    "productdesc",
    "autoclosecollateral",
    "maxrnog",
    "rnogno",
    "secrstat",
    "statuschangemode",
    "colltakovr",
    "ratechangeaction",
    "amountblockflag",
    "lcrefno",
    "purchaserfno",
    "settlementseqnum",
    "provisioningmode",
    "paymentdetails2",
    "paymentdetails3",
    "paymentdetails4",
    "paymentdetails1",
    "crprodac",
    "drprodac",
    "intcalcreq",
    "promotions",
    "accountStats",
    "othrApplicants",
    "holPeriods",
    "effecDate",
    "rollComp",
    "udeRateDate",
    "checklist",
    "remarks",
    "components",
    "chgComp",
    "linkages",
    "advices",
    "advSuppress",
    "creditScore",
    "assetVehicle",
    "assetHome",
    "assetValuations",
    "assetOthers",
    "assetProp",
    "financials",
    "liabilities",
    "otherIncome",
    "udf",
    "collLinkagesA",
    "irr",
    "swift",
    "udfOthers",
    "cltbsAccountStatement",
    "accountEmiChg",
    "intermediary",
    "collLinkages",
    "clvwsAccountUdfChar",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfDate",
    "accLiqOrder",
    "aprc",
    "misdetails",
    "extsysWsMaster",
    "accountMain",
    "accMaster",
    "master",
    "txnudfdetails"
})
public class ReassignmentFullType {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "APPLNO")
    protected String applno;
    @XmlElement(name = "PROD", required = true)
    protected String prod;
    @XmlElement(name = "PRODCAT")
    protected String prodcat;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "USERREFNO")
    protected String userrefno;
    @XmlElement(name = "SUBSIDYCUSTID")
    protected String subsidycustid;
    @XmlElement(name = "CUSTID", required = true)
    protected String custid;
    @XmlElement(name = "BOOKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "AMTFINANCED", required = true)
    protected BigDecimal amtfinanced;
    @XmlElement(name = "MATTYP")
    protected String mattyp;
    @XmlElement(name = "NETPRIN")
    protected BigDecimal netprin;
    @XmlElement(name = "INDEXXRATE")
    protected BigDecimal indexxrate;
    @XmlElement(name = "BILLREFNO")
    protected String billrefno;
    @XmlElement(name = "COMMITTYP")
    protected String committyp;
    @XmlElement(name = "LOANTOVALUE")
    protected BigDecimal loantovalue;
    @XmlElement(name = "BILL_DUE_AMT")
    protected BigDecimal billdueamt;
    @XmlElement(name = "AMTAVL")
    protected BigDecimal amtavl;
    @XmlElement(name = "AUTOMANROLL")
    protected String automanroll;
    @XmlElement(name = "SCHBASIS")
    protected String schbasis;
    @XmlElement(name = "UDEROLLOVER")
    protected String uderollover;
    @XmlElement(name = "ROLLOVERTYP")
    protected String rollovertyp;
    @XmlElement(name = "SPLAMT")
    protected BigDecimal splamt;
    @XmlElement(name = "PASSBOOKFAC")
    protected String passbookfac;
    @XmlElement(name = "ATMFAC")
    protected String atmfac;
    @XmlElement(name = "TRACKRECEVALIQ")
    protected String trackrecevaliq;
    @XmlElement(name = "TRACKRECEVMLIQ")
    protected String trackrecevmliq;
    @XmlElement(name = "LIQUIDATION_MODE")
    protected String liquidationmode;
    @XmlElement(name = "AMENDPASTPAIDSCHS")
    protected String amendpastpaidschs;
    @XmlElement(name = "CHEQUEBOOKFAC")
    protected String chequebookfac;
    @XmlElement(name = "LIQDBACKVALUESCH")
    protected String liqdbackvaluesch;
    @XmlElement(name = "LIQCOMPDATESFLG")
    protected String liqcompdatesflg;
    @XmlElement(name = "RETRIESALIQ")
    protected BigDecimal retriesaliq;
    @XmlElement(name = "PARTIALLIQD")
    protected String partialliqd;
    @XmlElement(name = "ALIQREVPMT")
    protected String aliqrevpmt;
    @XmlElement(name = "ROLLBY")
    protected String rollby;
    @XmlElement(name = "ROLLALLOWED")
    protected String rollallowed;
    @XmlElement(name = "NOTARYAUTOCONF")
    protected String notaryautoconf;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "DOWNPAYAMT")
    protected BigDecimal downpayamt;
    @XmlElement(name = "ORIGSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar origstdt;
    @XmlElement(name = "PRIMAPPLID")
    protected String primapplid;
    @XmlElement(name = "INTERINIT")
    protected String interinit;
    @XmlElement(name = "INTERCODE")
    protected String intercode;
    @XmlElement(name = "PACKCREDIT")
    protected String packcredit;
    @XmlElement(name = "STOPDSBR")
    protected String stopdsbr;
    @XmlElement(name = "RECALCANNUITY")
    protected String recalcannuity;
    @XmlElement(name = "ALLOWBLKPMT")
    protected String allowblkpmt;
    @XmlElement(name = "NOOFINS")
    protected BigDecimal noofins;
    @XmlElement(name = "EMIAMT")
    protected BigDecimal emiamt;
    @XmlElement(name = "DUEDATESON")
    protected BigDecimal duedateson;
    @XmlElement(name = "FREQ")
    protected BigDecimal freq;
    @XmlElement(name = "FREQUNIT")
    protected String frequnit;
    @XmlElement(name = "INSSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar insstdt;
    @XmlElement(name = "DRPAYMODE")
    protected String drpaymode;
    @XmlElement(name = "CRPAYMODE")
    protected String crpaymode;
    @XmlElement(name = "CRACCBRN")
    protected String craccbrn;
    @XmlElement(name = "CLGBKCR")
    protected String clgbkcr;
    @XmlElement(name = "CLGBRNCR")
    protected String clgbrncr;
    @XmlElement(name = "INSTNOCR")
    protected String instnocr;
    @XmlElement(name = "ROUTINGNOCR")
    protected String routingnocr;
    @XmlElement(name = "ENDPTCR")
    protected String endptcr;
    @XmlElement(name = "CLGPRODCR")
    protected String clgprodcr;
    @XmlElement(name = "SECTORCR")
    protected String sectorcr;
    @XmlElement(name = "UPSOURCECR")
    protected String upsourcecr;
    @XmlElement(name = "GIROMODECR")
    protected String giromodecr;
    @XmlElement(name = "GIROSVCCR")
    protected String girosvccr;
    @XmlElement(name = "GIRONUMCR")
    protected String gironumcr;
    @XmlElement(name = "PAYERACCCR")
    protected String payeracccr;
    @XmlElement(name = "PAYERBKCR")
    protected String payerbkcr;
    @XmlElement(name = "PAYERBRNCR")
    protected String payerbrncr;
    @XmlElement(name = "PAYERADD1CR")
    protected String payeradd1CR;
    @XmlElement(name = "PAYERADD2CR")
    protected String payeradd2CR;
    @XmlElement(name = "PAYERADD3CR")
    protected String payeradd3CR;
    @XmlElement(name = "PAYERADD4CR")
    protected String payeradd4CR;
    @XmlElement(name = "EXTACCNOCR")
    protected String extaccnocr;
    @XmlElement(name = "EXTACCNAMECR")
    protected String extaccnamecr;
    @XmlElement(name = "PCCATCR")
    protected String pccatcr;
    @XmlElement(name = "DRACCBRN")
    protected String draccbrn;
    @XmlElement(name = "EXTACCDR")
    protected String extaccdr;
    @XmlElement(name = "EXTACCNAMEDR")
    protected String extaccnamedr;
    @XmlElement(name = "CLGBKDR")
    protected String clgbkdr;
    @XmlElement(name = "CLGBRNDR")
    protected String clgbrndr;
    @XmlElement(name = "PCCATDR")
    protected String pccatdr;
    @XmlElement(name = "INSTNODR")
    protected String instnodr;
    @XmlElement(name = "ROUTINGDR")
    protected String routingdr;
    @XmlElement(name = "ENDPTDR")
    protected String endptdr;
    @XmlElement(name = "CLGPRODDR")
    protected String clgproddr;
    @XmlElement(name = "SECTORDR")
    protected String sectordr;
    @XmlElement(name = "UPSOURCEDR")
    protected String upsourcedr;
    @XmlElement(name = "GIROMODEDR")
    protected String giromodedr;
    @XmlElement(name = "GIROSVCDR")
    protected String girosvcdr;
    @XmlElement(name = "GIRONUMDR")
    protected String gironumdr;
    @XmlElement(name = "PAYERACCDR")
    protected String payeraccdr;
    @XmlElement(name = "PAYERBKDR")
    protected String payerbkdr;
    @XmlElement(name = "PAYERBRNDR")
    protected String payerbrndr;
    @XmlElement(name = "PAYERADD1DR")
    protected String payeradd1DR;
    @XmlElement(name = "PAYERADD2DR")
    protected String payeradd2DR;
    @XmlElement(name = "PAYERADD3DR")
    protected String payeradd3DR;
    @XmlElement(name = "PAYERADD4DR")
    protected String payeradd4DR;
    @XmlElement(name = "CARDNO")
    protected String cardno;
    @XmlElement(name = "CALCGP")
    protected String calcgp;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "MAKERID")
    protected String makerid;
    @XmlElement(name = "MAKERDT")
    protected String makerdt;
    @XmlElement(name = "CHECHKERID")
    protected String chechkerid;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "VERSION")
    protected BigDecimal version;
    @XmlElement(name = "VERNO")
    protected BigDecimal verno;
    @XmlElement(name = "DERIVED_STAT")
    protected String derivedstat;
    @XmlElement(name = "PROCESSNO")
    protected BigDecimal processno;
    @XmlElement(name = "RESIDUALVALBASIS")
    protected String residualvalbasis;
    @XmlElement(name = "RESIDUALVAL")
    protected BigDecimal residualval;
    @XmlElement(name = "RESIDUALAUTOLIQD")
    protected String residualautoliqd;
    @XmlElement(name = "LEASETYPE")
    protected String leasetype;
    @XmlElement(name = "LEASEPAYMENTTYPE")
    protected String leasepaymenttype;
    @XmlElement(name = "INTERESTSUBSIDYLOAN")
    protected String interestsubsidyloan;
    @XmlElement(name = "RESIDUALSUBSIDYALLOW")
    protected String residualsubsidyallow;
    @XmlElement(name = "RESIDUALSUBSIDYVALUE")
    protected BigDecimal residualsubsidyvalue;
    @XmlElement(name = "SUPPLIERID")
    protected String supplierid;
    @XmlElement(name = "FAASSETREF")
    protected String faassetref;
    @XmlElement(name = "INSURANCECOMPCD")
    protected String insurancecompcd;
    @XmlElement(name = "LEASEEXTEND")
    protected BigDecimal leaseextend;
    @XmlElement(name = "CALCREQD")
    protected String calcreqd;
    @XmlElement(name = "BACKVALEFFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar backvaleffdt;
    @XmlElement(name = "RATECODEPREF")
    protected String ratecodepref;
    @XmlElement(name = "ALLOWBACKPERIODENTRY")
    protected String allowbackperiodentry;
    @XmlElement(name = "INTSTMT")
    protected String intstmt;
    @XmlElement(name = "RESIDUALAMT")
    protected BigDecimal residualamt;
    @XmlElement(name = "NEXTACCRDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextaccrdt;
    @XmlElement(name = "HASPROB")
    protected String hasprob;
    @XmlElement(name = "AMTDSBR")
    protected BigDecimal amtdsbr;
    @XmlElement(name = "STOPACCR")
    protected String stopaccr;
    @XmlElement(name = "FUNDEDSTAT")
    protected BigDecimal fundedstat;
    @XmlElement(name = "AMORTIZED")
    protected String amortized;
    @XmlElement(name = "RECALCACCD")
    protected String recalcaccd;
    @XmlElement(name = "ARVNAPPLIED")
    protected String arvnapplied;
    @XmlElement(name = "LINKEDREF")
    protected String linkedref;
    @XmlElement(name = "LINKAGETYPE")
    protected String linkagetype;
    @XmlElement(name = "CUTOFFTRANS")
    protected String cutofftrans;
    @XmlElement(name = "DELINQUENCYST")
    protected String delinquencyst;
    @XmlElement(name = "EXECUTIONDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar executiondt;
    @XmlElement(name = "MIGRATIONDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar migrationdt;
    @XmlElement(name = "USGTST")
    protected String usgtst;
    @XmlElement(name = "LASTINTRAACCRDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastintraaccrdt;
    @XmlElement(name = "LOANTYPE")
    protected String loantype;
    @XmlElement(name = "LINEID")
    protected String lineid;
    @XmlElement(name = "MORTGAGEGRP")
    protected String mortgagegrp;
    @XmlElement(name = "PRIMAPPNAME")
    protected String primappname;
    @XmlElement(name = "USEGUARANTOR")
    protected String useguarantor;
    @XmlElement(name = "STREQD")
    protected String streqd;
    @XmlElement(name = "EMIFREQ")
    protected BigDecimal emifreq;
    @XmlElement(name = "MINEMI")
    protected BigDecimal minemi;
    @XmlElement(name = "MAXEMI")
    protected BigDecimal maxemi;
    @XmlElement(name = "EMIFREQUNIT")
    protected String emifrequnit;
    @XmlElement(name = "ENDDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddate;
    @XmlElement(name = "MINAMTDUERULE")
    protected String minamtduerule;
    @XmlElement(name = "FIRSTPAYBYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar firstpaybydate;
    @XmlElement(name = "LOAN_AGAINST_SAL")
    protected String loanagainstsal;
    @XmlElement(name = "PROJECT_ACCOUNT")
    protected String projectaccount;
    @XmlElement(name = "TOTAL_PRIN")
    protected BigDecimal totalprin;
    @XmlElement(name = "RETRIES_ADVICE_DAYS")
    protected BigDecimal retriesadvicedays;
    @XmlElement(name = "LOAN_STLMNT_NOTICEFLG")
    protected String loanstlmntnoticeflg;
    @XmlElement(name = "NOTICE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar noticedate;
    @XmlElement(name = "EXPECTED_CLOSURE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expectedclosuredate;
    @XmlElement(name = "PRODUCT_DESC")
    protected String productdesc;
    @XmlElement(name = "AUTO_CLOSE_COLLATERAL")
    protected String autoclosecollateral;
    @XmlElement(name = "MAX_RNOG")
    protected BigDecimal maxrnog;
    @XmlElement(name = "RNOG_NO")
    protected BigDecimal rnogno;
    @XmlElement(name = "SECR_STAT")
    protected String secrstat;
    @XmlElement(name = "STATUS_CHANGE_MODE")
    protected String statuschangemode;
    @XmlElement(name = "COLL_TAKOVR")
    protected String colltakovr;
    @XmlElement(name = "RATE_CHANGE_ACTION")
    protected String ratechangeaction;
    @XmlElement(name = "AMOUNTBLOCKFLAG")
    protected String amountblockflag;
    @XmlElement(name = "LCREFNO")
    protected String lcrefno;
    @XmlElement(name = "PURCHASERFNO")
    protected String purchaserfno;
    @XmlElement(name = "SETTLEMENT_SEQ_NUM")
    protected BigDecimal settlementseqnum;
    @XmlElement(name = "PROVISIONING_MODE")
    protected String provisioningmode;
    @XmlElement(name = "PAYMENT_DETAILS_2")
    protected String paymentdetails2;
    @XmlElement(name = "PAYMENT_DETAILS_3")
    protected String paymentdetails3;
    @XmlElement(name = "PAYMENT_DETAILS_4")
    protected String paymentdetails4;
    @XmlElement(name = "PAYMENT_DETAILS_1")
    protected String paymentdetails1;
    @XmlElement(name = "CRPRODAC")
    protected String crprodac;
    @XmlElement(name = "DRPRODAC")
    protected String drprodac;
    @XmlElement(name = "INTCALCREQ")
    protected String intcalcreq;
    @XmlElement(name = "Promotions")
    protected List<ReassignmentFullType.Promotions> promotions;
    @XmlElement(name = "Account-Stats")
    protected List<ReassignmentFullType.AccountStats> accountStats;
    @XmlElement(name = "Othr-Applicants")
    protected List<ReassignmentFullType.OthrApplicants> othrApplicants;
    @XmlElement(name = "Hol-Periods")
    protected List<ReassignmentFullType.HolPeriods> holPeriods;
    @XmlElement(name = "Effec-Date")
    protected List<ReassignmentFullType.EffecDate> effecDate;
    @XmlElement(name = "Roll-Comp")
    protected List<ReassignmentFullType.RollComp> rollComp;
    @XmlElement(name = "Ude-Rate-Date")
    protected List<ReassignmentFullType.UdeRateDate> udeRateDate;
    @XmlElement(name = "Checklist")
    protected List<ReassignmentFullType.Checklist> checklist;
    @XmlElement(name = "Remarks")
    protected ReassignmentFullType.Remarks remarks;
    @XmlElement(name = "Components")
    protected List<ReassignmentFullType.Components> components;
    @XmlElement(name = "Chg-Comp")
    protected List<ReassignmentFullType.ChgComp> chgComp;
    @XmlElement(name = "Linkages")
    protected List<ReassignmentFullType.Linkages> linkages;
    @XmlElement(name = "Advices")
    protected List<ReassignmentFullType.Advices> advices;
    @XmlElement(name = "Adv-Suppress")
    protected List<ReassignmentFullType.AdvSuppress> advSuppress;
    @XmlElement(name = "Credit-Score")
    protected ReassignmentFullType.CreditScore creditScore;
    @XmlElement(name = "Asset-Vehicle")
    protected ReassignmentFullType.AssetVehicle assetVehicle;
    @XmlElement(name = "Asset-Home")
    protected ReassignmentFullType.AssetHome assetHome;
    @XmlElement(name = "Asset-Valuations")
    protected List<ReassignmentFullType.AssetValuations> assetValuations;
    @XmlElement(name = "Asset-Others")
    protected ReassignmentFullType.AssetOthers assetOthers;
    @XmlElement(name = "Asset-Prop")
    protected ReassignmentFullType.AssetProp assetProp;
    @XmlElement(name = "Financials")
    protected List<ReassignmentFullType.Financials> financials;
    @XmlElement(name = "Liabilities")
    protected List<ReassignmentFullType.Liabilities> liabilities;
    @XmlElement(name = "Other-Income")
    protected List<ReassignmentFullType.OtherIncome> otherIncome;
    @XmlElement(name = "Udf")
    protected ReassignmentFullType.Udf udf;
    @XmlElement(name = "Coll-Linkages-A")
    protected ReassignmentFullType.CollLinkagesA collLinkagesA;
    @XmlElement(name = "Irr")
    protected List<ReassignmentFullType.Irr> irr;
    @XmlElement(name = "Swift")
    protected ReassignmentFullType.Swift swift;
    @XmlElement(name = "Udf-Others")
    protected ReassignmentFullType.UdfOthers udfOthers;
    @XmlElement(name = "Cltbs-Account-Statement")
    protected ReassignmentFullType.CltbsAccountStatement cltbsAccountStatement;
    @XmlElement(name = "Account-Emi-Chg")
    protected List<ReassignmentFullType.AccountEmiChg> accountEmiChg;
    @XmlElement(name = "Intermediary")
    protected List<ReassignmentFullType.Intermediary> intermediary;
    @XmlElement(name = "Coll-Linkages")
    protected List<ReassignmentFullType.CollLinkages> collLinkages;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<ReassignmentFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<ReassignmentFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Date")
    protected List<ReassignmentFullType.ClvwsAccountUdfDate> clvwsAccountUdfDate;
    @XmlElement(name = "Acc-Liq-Order")
    protected List<ReassignmentFullType.AccLiqOrder> accLiqOrder;
    @XmlElement(name = "Aprc")
    protected ReassignmentFullType.Aprc aprc;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "Extsys-Ws-Master")
    protected TxnExtsysDtlsFullType extsysWsMaster;
    @XmlElement(name = "Account-Main")
    protected TxnSecurityDtlsFullType accountMain;
    @XmlElement(name = "Acc-Master")
    protected CicmtastFullType accMaster;
    @XmlElement(name = "Master")
    protected CscdoctrFullType master;
    @XmlElement(name = "TXNUDFDETAILS")
    protected List<TXNUDFDETAILSType> txnudfdetails;

    /**
     * Obtiene el valor de la propiedad accno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNO() {
        return accno;
    }

    /**
     * Define el valor de la propiedad accno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNO(String value) {
        this.accno = value;
    }

    /**
     * Obtiene el valor de la propiedad brn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRN() {
        return brn;
    }

    /**
     * Define el valor de la propiedad brn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRN(String value) {
        this.brn = value;
    }

    /**
     * Obtiene el valor de la propiedad applno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLNO() {
        return applno;
    }

    /**
     * Define el valor de la propiedad applno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLNO(String value) {
        this.applno = value;
    }

    /**
     * Obtiene el valor de la propiedad prod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROD() {
        return prod;
    }

    /**
     * Define el valor de la propiedad prod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROD(String value) {
        this.prod = value;
    }

    /**
     * Obtiene el valor de la propiedad prodcat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODCAT() {
        return prodcat;
    }

    /**
     * Define el valor de la propiedad prodcat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODCAT(String value) {
        this.prodcat = value;
    }

    /**
     * Obtiene el valor de la propiedad userdefstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFSTAT() {
        return userdefstat;
    }

    /**
     * Define el valor de la propiedad userdefstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFSTAT(String value) {
        this.userdefstat = value;
    }

    /**
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad userrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNO() {
        return userrefno;
    }

    /**
     * Define el valor de la propiedad userrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNO(String value) {
        this.userrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad subsidycustid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSIDYCUSTID() {
        return subsidycustid;
    }

    /**
     * Define el valor de la propiedad subsidycustid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSIDYCUSTID(String value) {
        this.subsidycustid = value;
    }

    /**
     * Obtiene el valor de la propiedad custid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTID() {
        return custid;
    }

    /**
     * Define el valor de la propiedad custid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTID(String value) {
        this.custid = value;
    }

    /**
     * Obtiene el valor de la propiedad bookdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBOOKDT() {
        return bookdt;
    }

    /**
     * Define el valor de la propiedad bookdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBOOKDT(XMLGregorianCalendar value) {
        this.bookdt = value;
    }

    /**
     * Obtiene el valor de la propiedad valdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALDT() {
        return valdt;
    }

    /**
     * Define el valor de la propiedad valdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALDT(XMLGregorianCalendar value) {
        this.valdt = value;
    }

    /**
     * Obtiene el valor de la propiedad matdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATDT() {
        return matdt;
    }

    /**
     * Define el valor de la propiedad matdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATDT(XMLGregorianCalendar value) {
        this.matdt = value;
    }

    /**
     * Obtiene el valor de la propiedad ccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCY() {
        return ccy;
    }

    /**
     * Define el valor de la propiedad ccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCY(String value) {
        this.ccy = value;
    }

    /**
     * Obtiene el valor de la propiedad amtfinanced.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTFINANCED() {
        return amtfinanced;
    }

    /**
     * Define el valor de la propiedad amtfinanced.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTFINANCED(BigDecimal value) {
        this.amtfinanced = value;
    }

    /**
     * Obtiene el valor de la propiedad mattyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMATTYP() {
        return mattyp;
    }

    /**
     * Define el valor de la propiedad mattyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMATTYP(String value) {
        this.mattyp = value;
    }

    /**
     * Obtiene el valor de la propiedad netprin.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNETPRIN() {
        return netprin;
    }

    /**
     * Define el valor de la propiedad netprin.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNETPRIN(BigDecimal value) {
        this.netprin = value;
    }

    /**
     * Obtiene el valor de la propiedad indexxrate.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINDEXXRATE() {
        return indexxrate;
    }

    /**
     * Define el valor de la propiedad indexxrate.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINDEXXRATE(BigDecimal value) {
        this.indexxrate = value;
    }

    /**
     * Obtiene el valor de la propiedad billrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBILLREFNO() {
        return billrefno;
    }

    /**
     * Define el valor de la propiedad billrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBILLREFNO(String value) {
        this.billrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad committyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMITTYP() {
        return committyp;
    }

    /**
     * Define el valor de la propiedad committyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMITTYP(String value) {
        this.committyp = value;
    }

    /**
     * Obtiene el valor de la propiedad loantovalue.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOANTOVALUE() {
        return loantovalue;
    }

    /**
     * Define el valor de la propiedad loantovalue.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOANTOVALUE(BigDecimal value) {
        this.loantovalue = value;
    }

    /**
     * Obtiene el valor de la propiedad billdueamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBILLDUEAMT() {
        return billdueamt;
    }

    /**
     * Define el valor de la propiedad billdueamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBILLDUEAMT(BigDecimal value) {
        this.billdueamt = value;
    }

    /**
     * Obtiene el valor de la propiedad amtavl.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTAVL() {
        return amtavl;
    }

    /**
     * Define el valor de la propiedad amtavl.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTAVL(BigDecimal value) {
        this.amtavl = value;
    }

    /**
     * Obtiene el valor de la propiedad automanroll.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOMANROLL() {
        return automanroll;
    }

    /**
     * Define el valor de la propiedad automanroll.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOMANROLL(String value) {
        this.automanroll = value;
    }

    /**
     * Obtiene el valor de la propiedad schbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHBASIS() {
        return schbasis;
    }

    /**
     * Define el valor de la propiedad schbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHBASIS(String value) {
        this.schbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad uderollover.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEROLLOVER() {
        return uderollover;
    }

    /**
     * Define el valor de la propiedad uderollover.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEROLLOVER(String value) {
        this.uderollover = value;
    }

    /**
     * Obtiene el valor de la propiedad rollovertyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVERTYP() {
        return rollovertyp;
    }

    /**
     * Define el valor de la propiedad rollovertyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVERTYP(String value) {
        this.rollovertyp = value;
    }

    /**
     * Obtiene el valor de la propiedad splamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSPLAMT() {
        return splamt;
    }

    /**
     * Define el valor de la propiedad splamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSPLAMT(BigDecimal value) {
        this.splamt = value;
    }

    /**
     * Obtiene el valor de la propiedad passbookfac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSBOOKFAC() {
        return passbookfac;
    }

    /**
     * Define el valor de la propiedad passbookfac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSBOOKFAC(String value) {
        this.passbookfac = value;
    }

    /**
     * Obtiene el valor de la propiedad atmfac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getATMFAC() {
        return atmfac;
    }

    /**
     * Define el valor de la propiedad atmfac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setATMFAC(String value) {
        this.atmfac = value;
    }

    /**
     * Obtiene el valor de la propiedad trackrecevaliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRACKRECEVALIQ() {
        return trackrecevaliq;
    }

    /**
     * Define el valor de la propiedad trackrecevaliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRACKRECEVALIQ(String value) {
        this.trackrecevaliq = value;
    }

    /**
     * Obtiene el valor de la propiedad trackrecevmliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRACKRECEVMLIQ() {
        return trackrecevmliq;
    }

    /**
     * Define el valor de la propiedad trackrecevmliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRACKRECEVMLIQ(String value) {
        this.trackrecevmliq = value;
    }

    /**
     * Obtiene el valor de la propiedad liquidationmode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQUIDATIONMODE() {
        return liquidationmode;
    }

    /**
     * Define el valor de la propiedad liquidationmode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQUIDATIONMODE(String value) {
        this.liquidationmode = value;
    }

    /**
     * Obtiene el valor de la propiedad amendpastpaidschs.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDPASTPAIDSCHS() {
        return amendpastpaidschs;
    }

    /**
     * Define el valor de la propiedad amendpastpaidschs.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDPASTPAIDSCHS(String value) {
        this.amendpastpaidschs = value;
    }

    /**
     * Obtiene el valor de la propiedad chequebookfac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHEQUEBOOKFAC() {
        return chequebookfac;
    }

    /**
     * Define el valor de la propiedad chequebookfac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHEQUEBOOKFAC(String value) {
        this.chequebookfac = value;
    }

    /**
     * Obtiene el valor de la propiedad liqdbackvaluesch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDBACKVALUESCH() {
        return liqdbackvaluesch;
    }

    /**
     * Define el valor de la propiedad liqdbackvaluesch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDBACKVALUESCH(String value) {
        this.liqdbackvaluesch = value;
    }

    /**
     * Obtiene el valor de la propiedad liqcompdatesflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQCOMPDATESFLG() {
        return liqcompdatesflg;
    }

    /**
     * Define el valor de la propiedad liqcompdatesflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQCOMPDATESFLG(String value) {
        this.liqcompdatesflg = value;
    }

    /**
     * Obtiene el valor de la propiedad retriesaliq.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETRIESALIQ() {
        return retriesaliq;
    }

    /**
     * Define el valor de la propiedad retriesaliq.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETRIESALIQ(BigDecimal value) {
        this.retriesaliq = value;
    }

    /**
     * Obtiene el valor de la propiedad partialliqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTIALLIQD() {
        return partialliqd;
    }

    /**
     * Define el valor de la propiedad partialliqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTIALLIQD(String value) {
        this.partialliqd = value;
    }

    /**
     * Obtiene el valor de la propiedad aliqrevpmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALIQREVPMT() {
        return aliqrevpmt;
    }

    /**
     * Define el valor de la propiedad aliqrevpmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALIQREVPMT(String value) {
        this.aliqrevpmt = value;
    }

    /**
     * Obtiene el valor de la propiedad rollby.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLBY() {
        return rollby;
    }

    /**
     * Define el valor de la propiedad rollby.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLBY(String value) {
        this.rollby = value;
    }

    /**
     * Obtiene el valor de la propiedad rollallowed.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLALLOWED() {
        return rollallowed;
    }

    /**
     * Define el valor de la propiedad rollallowed.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLALLOWED(String value) {
        this.rollallowed = value;
    }

    /**
     * Obtiene el valor de la propiedad notaryautoconf.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTARYAUTOCONF() {
        return notaryautoconf;
    }

    /**
     * Define el valor de la propiedad notaryautoconf.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTARYAUTOCONF(String value) {
        this.notaryautoconf = value;
    }

    /**
     * Obtiene el valor de la propiedad custname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTNAME() {
        return custname;
    }

    /**
     * Define el valor de la propiedad custname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTNAME(String value) {
        this.custname = value;
    }

    /**
     * Obtiene el valor de la propiedad downpayamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDOWNPAYAMT() {
        return downpayamt;
    }

    /**
     * Define el valor de la propiedad downpayamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDOWNPAYAMT(BigDecimal value) {
        this.downpayamt = value;
    }

    /**
     * Obtiene el valor de la propiedad origstdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getORIGSTDT() {
        return origstdt;
    }

    /**
     * Define el valor de la propiedad origstdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setORIGSTDT(XMLGregorianCalendar value) {
        this.origstdt = value;
    }

    /**
     * Obtiene el valor de la propiedad primapplid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMAPPLID() {
        return primapplid;
    }

    /**
     * Define el valor de la propiedad primapplid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMAPPLID(String value) {
        this.primapplid = value;
    }

    /**
     * Obtiene el valor de la propiedad interinit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERINIT() {
        return interinit;
    }

    /**
     * Define el valor de la propiedad interinit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERINIT(String value) {
        this.interinit = value;
    }

    /**
     * Obtiene el valor de la propiedad intercode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERCODE() {
        return intercode;
    }

    /**
     * Define el valor de la propiedad intercode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERCODE(String value) {
        this.intercode = value;
    }

    /**
     * Obtiene el valor de la propiedad packcredit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPACKCREDIT() {
        return packcredit;
    }

    /**
     * Define el valor de la propiedad packcredit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPACKCREDIT(String value) {
        this.packcredit = value;
    }

    /**
     * Obtiene el valor de la propiedad stopdsbr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPDSBR() {
        return stopdsbr;
    }

    /**
     * Define el valor de la propiedad stopdsbr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPDSBR(String value) {
        this.stopdsbr = value;
    }

    /**
     * Obtiene el valor de la propiedad recalcannuity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECALCANNUITY() {
        return recalcannuity;
    }

    /**
     * Define el valor de la propiedad recalcannuity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECALCANNUITY(String value) {
        this.recalcannuity = value;
    }

    /**
     * Obtiene el valor de la propiedad allowblkpmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWBLKPMT() {
        return allowblkpmt;
    }

    /**
     * Define el valor de la propiedad allowblkpmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWBLKPMT(String value) {
        this.allowblkpmt = value;
    }

    /**
     * Obtiene el valor de la propiedad noofins.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFINS() {
        return noofins;
    }

    /**
     * Define el valor de la propiedad noofins.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFINS(BigDecimal value) {
        this.noofins = value;
    }

    /**
     * Obtiene el valor de la propiedad emiamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEMIAMT() {
        return emiamt;
    }

    /**
     * Define el valor de la propiedad emiamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEMIAMT(BigDecimal value) {
        this.emiamt = value;
    }

    /**
     * Obtiene el valor de la propiedad duedateson.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDUEDATESON() {
        return duedateson;
    }

    /**
     * Define el valor de la propiedad duedateson.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDUEDATESON(BigDecimal value) {
        this.duedateson = value;
    }

    /**
     * Obtiene el valor de la propiedad freq.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFREQ() {
        return freq;
    }

    /**
     * Define el valor de la propiedad freq.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFREQ(BigDecimal value) {
        this.freq = value;
    }

    /**
     * Obtiene el valor de la propiedad frequnit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFREQUNIT() {
        return frequnit;
    }

    /**
     * Define el valor de la propiedad frequnit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFREQUNIT(String value) {
        this.frequnit = value;
    }

    /**
     * Obtiene el valor de la propiedad insstdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getINSSTDT() {
        return insstdt;
    }

    /**
     * Define el valor de la propiedad insstdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setINSSTDT(XMLGregorianCalendar value) {
        this.insstdt = value;
    }

    /**
     * Obtiene el valor de la propiedad drpaymode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRPAYMODE() {
        return drpaymode;
    }

    /**
     * Define el valor de la propiedad drpaymode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRPAYMODE(String value) {
        this.drpaymode = value;
    }

    /**
     * Obtiene el valor de la propiedad crpaymode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRPAYMODE() {
        return crpaymode;
    }

    /**
     * Define el valor de la propiedad crpaymode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRPAYMODE(String value) {
        this.crpaymode = value;
    }

    /**
     * Obtiene el valor de la propiedad craccbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRACCBRN() {
        return craccbrn;
    }

    /**
     * Define el valor de la propiedad craccbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRACCBRN(String value) {
        this.craccbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad clgbkcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLGBKCR() {
        return clgbkcr;
    }

    /**
     * Define el valor de la propiedad clgbkcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLGBKCR(String value) {
        this.clgbkcr = value;
    }

    /**
     * Obtiene el valor de la propiedad clgbrncr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLGBRNCR() {
        return clgbrncr;
    }

    /**
     * Define el valor de la propiedad clgbrncr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLGBRNCR(String value) {
        this.clgbrncr = value;
    }

    /**
     * Obtiene el valor de la propiedad instnocr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSTNOCR() {
        return instnocr;
    }

    /**
     * Define el valor de la propiedad instnocr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSTNOCR(String value) {
        this.instnocr = value;
    }

    /**
     * Obtiene el valor de la propiedad routingnocr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROUTINGNOCR() {
        return routingnocr;
    }

    /**
     * Define el valor de la propiedad routingnocr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROUTINGNOCR(String value) {
        this.routingnocr = value;
    }

    /**
     * Obtiene el valor de la propiedad endptcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getENDPTCR() {
        return endptcr;
    }

    /**
     * Define el valor de la propiedad endptcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setENDPTCR(String value) {
        this.endptcr = value;
    }

    /**
     * Obtiene el valor de la propiedad clgprodcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLGPRODCR() {
        return clgprodcr;
    }

    /**
     * Define el valor de la propiedad clgprodcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLGPRODCR(String value) {
        this.clgprodcr = value;
    }

    /**
     * Obtiene el valor de la propiedad sectorcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSECTORCR() {
        return sectorcr;
    }

    /**
     * Define el valor de la propiedad sectorcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSECTORCR(String value) {
        this.sectorcr = value;
    }

    /**
     * Obtiene el valor de la propiedad upsourcecr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUPSOURCECR() {
        return upsourcecr;
    }

    /**
     * Define el valor de la propiedad upsourcecr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUPSOURCECR(String value) {
        this.upsourcecr = value;
    }

    /**
     * Obtiene el valor de la propiedad giromodecr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIROMODECR() {
        return giromodecr;
    }

    /**
     * Define el valor de la propiedad giromodecr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIROMODECR(String value) {
        this.giromodecr = value;
    }

    /**
     * Obtiene el valor de la propiedad girosvccr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIROSVCCR() {
        return girosvccr;
    }

    /**
     * Define el valor de la propiedad girosvccr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIROSVCCR(String value) {
        this.girosvccr = value;
    }

    /**
     * Obtiene el valor de la propiedad gironumcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIRONUMCR() {
        return gironumcr;
    }

    /**
     * Define el valor de la propiedad gironumcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIRONUMCR(String value) {
        this.gironumcr = value;
    }

    /**
     * Obtiene el valor de la propiedad payeracccr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERACCCR() {
        return payeracccr;
    }

    /**
     * Define el valor de la propiedad payeracccr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERACCCR(String value) {
        this.payeracccr = value;
    }

    /**
     * Obtiene el valor de la propiedad payerbkcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERBKCR() {
        return payerbkcr;
    }

    /**
     * Define el valor de la propiedad payerbkcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERBKCR(String value) {
        this.payerbkcr = value;
    }

    /**
     * Obtiene el valor de la propiedad payerbrncr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERBRNCR() {
        return payerbrncr;
    }

    /**
     * Define el valor de la propiedad payerbrncr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERBRNCR(String value) {
        this.payerbrncr = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd1CR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD1CR() {
        return payeradd1CR;
    }

    /**
     * Define el valor de la propiedad payeradd1CR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD1CR(String value) {
        this.payeradd1CR = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd2CR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD2CR() {
        return payeradd2CR;
    }

    /**
     * Define el valor de la propiedad payeradd2CR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD2CR(String value) {
        this.payeradd2CR = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd3CR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD3CR() {
        return payeradd3CR;
    }

    /**
     * Define el valor de la propiedad payeradd3CR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD3CR(String value) {
        this.payeradd3CR = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd4CR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD4CR() {
        return payeradd4CR;
    }

    /**
     * Define el valor de la propiedad payeradd4CR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD4CR(String value) {
        this.payeradd4CR = value;
    }

    /**
     * Obtiene el valor de la propiedad extaccnocr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCNOCR() {
        return extaccnocr;
    }

    /**
     * Define el valor de la propiedad extaccnocr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCNOCR(String value) {
        this.extaccnocr = value;
    }

    /**
     * Obtiene el valor de la propiedad extaccnamecr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCNAMECR() {
        return extaccnamecr;
    }

    /**
     * Define el valor de la propiedad extaccnamecr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCNAMECR(String value) {
        this.extaccnamecr = value;
    }

    /**
     * Obtiene el valor de la propiedad pccatcr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPCCATCR() {
        return pccatcr;
    }

    /**
     * Define el valor de la propiedad pccatcr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPCCATCR(String value) {
        this.pccatcr = value;
    }

    /**
     * Obtiene el valor de la propiedad draccbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACCBRN() {
        return draccbrn;
    }

    /**
     * Define el valor de la propiedad draccbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACCBRN(String value) {
        this.draccbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad extaccdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCDR() {
        return extaccdr;
    }

    /**
     * Define el valor de la propiedad extaccdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCDR(String value) {
        this.extaccdr = value;
    }

    /**
     * Obtiene el valor de la propiedad extaccnamedr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTACCNAMEDR() {
        return extaccnamedr;
    }

    /**
     * Define el valor de la propiedad extaccnamedr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTACCNAMEDR(String value) {
        this.extaccnamedr = value;
    }

    /**
     * Obtiene el valor de la propiedad clgbkdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLGBKDR() {
        return clgbkdr;
    }

    /**
     * Define el valor de la propiedad clgbkdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLGBKDR(String value) {
        this.clgbkdr = value;
    }

    /**
     * Obtiene el valor de la propiedad clgbrndr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLGBRNDR() {
        return clgbrndr;
    }

    /**
     * Define el valor de la propiedad clgbrndr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLGBRNDR(String value) {
        this.clgbrndr = value;
    }

    /**
     * Obtiene el valor de la propiedad pccatdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPCCATDR() {
        return pccatdr;
    }

    /**
     * Define el valor de la propiedad pccatdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPCCATDR(String value) {
        this.pccatdr = value;
    }

    /**
     * Obtiene el valor de la propiedad instnodr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSTNODR() {
        return instnodr;
    }

    /**
     * Define el valor de la propiedad instnodr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSTNODR(String value) {
        this.instnodr = value;
    }

    /**
     * Obtiene el valor de la propiedad routingdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROUTINGDR() {
        return routingdr;
    }

    /**
     * Define el valor de la propiedad routingdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROUTINGDR(String value) {
        this.routingdr = value;
    }

    /**
     * Obtiene el valor de la propiedad endptdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getENDPTDR() {
        return endptdr;
    }

    /**
     * Define el valor de la propiedad endptdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setENDPTDR(String value) {
        this.endptdr = value;
    }

    /**
     * Obtiene el valor de la propiedad clgproddr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLGPRODDR() {
        return clgproddr;
    }

    /**
     * Define el valor de la propiedad clgproddr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLGPRODDR(String value) {
        this.clgproddr = value;
    }

    /**
     * Obtiene el valor de la propiedad sectordr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSECTORDR() {
        return sectordr;
    }

    /**
     * Define el valor de la propiedad sectordr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSECTORDR(String value) {
        this.sectordr = value;
    }

    /**
     * Obtiene el valor de la propiedad upsourcedr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUPSOURCEDR() {
        return upsourcedr;
    }

    /**
     * Define el valor de la propiedad upsourcedr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUPSOURCEDR(String value) {
        this.upsourcedr = value;
    }

    /**
     * Obtiene el valor de la propiedad giromodedr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIROMODEDR() {
        return giromodedr;
    }

    /**
     * Define el valor de la propiedad giromodedr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIROMODEDR(String value) {
        this.giromodedr = value;
    }

    /**
     * Obtiene el valor de la propiedad girosvcdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIROSVCDR() {
        return girosvcdr;
    }

    /**
     * Define el valor de la propiedad girosvcdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIROSVCDR(String value) {
        this.girosvcdr = value;
    }

    /**
     * Obtiene el valor de la propiedad gironumdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIRONUMDR() {
        return gironumdr;
    }

    /**
     * Define el valor de la propiedad gironumdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIRONUMDR(String value) {
        this.gironumdr = value;
    }

    /**
     * Obtiene el valor de la propiedad payeraccdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERACCDR() {
        return payeraccdr;
    }

    /**
     * Define el valor de la propiedad payeraccdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERACCDR(String value) {
        this.payeraccdr = value;
    }

    /**
     * Obtiene el valor de la propiedad payerbkdr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERBKDR() {
        return payerbkdr;
    }

    /**
     * Define el valor de la propiedad payerbkdr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERBKDR(String value) {
        this.payerbkdr = value;
    }

    /**
     * Obtiene el valor de la propiedad payerbrndr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERBRNDR() {
        return payerbrndr;
    }

    /**
     * Define el valor de la propiedad payerbrndr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERBRNDR(String value) {
        this.payerbrndr = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd1DR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD1DR() {
        return payeradd1DR;
    }

    /**
     * Define el valor de la propiedad payeradd1DR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD1DR(String value) {
        this.payeradd1DR = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd2DR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD2DR() {
        return payeradd2DR;
    }

    /**
     * Define el valor de la propiedad payeradd2DR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD2DR(String value) {
        this.payeradd2DR = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd3DR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD3DR() {
        return payeradd3DR;
    }

    /**
     * Define el valor de la propiedad payeradd3DR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD3DR(String value) {
        this.payeradd3DR = value;
    }

    /**
     * Obtiene el valor de la propiedad payeradd4DR.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYERADD4DR() {
        return payeradd4DR;
    }

    /**
     * Define el valor de la propiedad payeradd4DR.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYERADD4DR(String value) {
        this.payeradd4DR = value;
    }

    /**
     * Obtiene el valor de la propiedad cardno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCARDNO() {
        return cardno;
    }

    /**
     * Define el valor de la propiedad cardno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCARDNO(String value) {
        this.cardno = value;
    }

    /**
     * Obtiene el valor de la propiedad calcgp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALCGP() {
        return calcgp;
    }

    /**
     * Define el valor de la propiedad calcgp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALCGP(String value) {
        this.calcgp = value;
    }

    /**
     * Obtiene el valor de la propiedad txnstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Define el valor de la propiedad txnstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Obtiene el valor de la propiedad authstats.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTATS() {
        return authstats;
    }

    /**
     * Define el valor de la propiedad authstats.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTATS(String value) {
        this.authstats = value;
    }

    /**
     * Obtiene el valor de la propiedad makerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID() {
        return makerid;
    }

    /**
     * Define el valor de la propiedad makerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID(String value) {
        this.makerid = value;
    }

    /**
     * Obtiene el valor de la propiedad makerdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDT() {
        return makerdt;
    }

    /**
     * Define el valor de la propiedad makerdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDT(String value) {
        this.makerdt = value;
    }

    /**
     * Obtiene el valor de la propiedad chechkerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECHKERID() {
        return chechkerid;
    }

    /**
     * Define el valor de la propiedad chechkerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECHKERID(String value) {
        this.chechkerid = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERSTAMP() {
        return checkerstamp;
    }

    /**
     * Define el valor de la propiedad checkerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERSTAMP(String value) {
        this.checkerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad version.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERSION() {
        return version;
    }

    /**
     * Define el valor de la propiedad version.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERSION(BigDecimal value) {
        this.version = value;
    }

    /**
     * Obtiene el valor de la propiedad verno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERNO() {
        return verno;
    }

    /**
     * Define el valor de la propiedad verno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERNO(BigDecimal value) {
        this.verno = value;
    }

    /**
     * Obtiene el valor de la propiedad derivedstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDERIVEDSTAT() {
        return derivedstat;
    }

    /**
     * Define el valor de la propiedad derivedstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDERIVEDSTAT(String value) {
        this.derivedstat = value;
    }

    /**
     * Obtiene el valor de la propiedad processno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPROCESSNO() {
        return processno;
    }

    /**
     * Define el valor de la propiedad processno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPROCESSNO(BigDecimal value) {
        this.processno = value;
    }

    /**
     * Obtiene el valor de la propiedad residualvalbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRESIDUALVALBASIS() {
        return residualvalbasis;
    }

    /**
     * Define el valor de la propiedad residualvalbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRESIDUALVALBASIS(String value) {
        this.residualvalbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad residualval.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRESIDUALVAL() {
        return residualval;
    }

    /**
     * Define el valor de la propiedad residualval.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRESIDUALVAL(BigDecimal value) {
        this.residualval = value;
    }

    /**
     * Obtiene el valor de la propiedad residualautoliqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRESIDUALAUTOLIQD() {
        return residualautoliqd;
    }

    /**
     * Define el valor de la propiedad residualautoliqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRESIDUALAUTOLIQD(String value) {
        this.residualautoliqd = value;
    }

    /**
     * Obtiene el valor de la propiedad leasetype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEASETYPE() {
        return leasetype;
    }

    /**
     * Define el valor de la propiedad leasetype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEASETYPE(String value) {
        this.leasetype = value;
    }

    /**
     * Obtiene el valor de la propiedad leasepaymenttype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEASEPAYMENTTYPE() {
        return leasepaymenttype;
    }

    /**
     * Define el valor de la propiedad leasepaymenttype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEASEPAYMENTTYPE(String value) {
        this.leasepaymenttype = value;
    }

    /**
     * Obtiene el valor de la propiedad interestsubsidyloan.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERESTSUBSIDYLOAN() {
        return interestsubsidyloan;
    }

    /**
     * Define el valor de la propiedad interestsubsidyloan.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERESTSUBSIDYLOAN(String value) {
        this.interestsubsidyloan = value;
    }

    /**
     * Obtiene el valor de la propiedad residualsubsidyallow.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRESIDUALSUBSIDYALLOW() {
        return residualsubsidyallow;
    }

    /**
     * Define el valor de la propiedad residualsubsidyallow.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRESIDUALSUBSIDYALLOW(String value) {
        this.residualsubsidyallow = value;
    }

    /**
     * Obtiene el valor de la propiedad residualsubsidyvalue.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRESIDUALSUBSIDYVALUE() {
        return residualsubsidyvalue;
    }

    /**
     * Define el valor de la propiedad residualsubsidyvalue.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRESIDUALSUBSIDYVALUE(BigDecimal value) {
        this.residualsubsidyvalue = value;
    }

    /**
     * Obtiene el valor de la propiedad supplierid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUPPLIERID() {
        return supplierid;
    }

    /**
     * Define el valor de la propiedad supplierid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUPPLIERID(String value) {
        this.supplierid = value;
    }

    /**
     * Obtiene el valor de la propiedad faassetref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFAASSETREF() {
        return faassetref;
    }

    /**
     * Define el valor de la propiedad faassetref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFAASSETREF(String value) {
        this.faassetref = value;
    }

    /**
     * Obtiene el valor de la propiedad insurancecompcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSURANCECOMPCD() {
        return insurancecompcd;
    }

    /**
     * Define el valor de la propiedad insurancecompcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSURANCECOMPCD(String value) {
        this.insurancecompcd = value;
    }

    /**
     * Obtiene el valor de la propiedad leaseextend.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLEASEEXTEND() {
        return leaseextend;
    }

    /**
     * Define el valor de la propiedad leaseextend.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLEASEEXTEND(BigDecimal value) {
        this.leaseextend = value;
    }

    /**
     * Obtiene el valor de la propiedad calcreqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALCREQD() {
        return calcreqd;
    }

    /**
     * Define el valor de la propiedad calcreqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALCREQD(String value) {
        this.calcreqd = value;
    }

    /**
     * Obtiene el valor de la propiedad backvaleffdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBACKVALEFFDT() {
        return backvaleffdt;
    }

    /**
     * Define el valor de la propiedad backvaleffdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBACKVALEFFDT(XMLGregorianCalendar value) {
        this.backvaleffdt = value;
    }

    /**
     * Obtiene el valor de la propiedad ratecodepref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECODEPREF() {
        return ratecodepref;
    }

    /**
     * Define el valor de la propiedad ratecodepref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECODEPREF(String value) {
        this.ratecodepref = value;
    }

    /**
     * Obtiene el valor de la propiedad allowbackperiodentry.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWBACKPERIODENTRY() {
        return allowbackperiodentry;
    }

    /**
     * Define el valor de la propiedad allowbackperiodentry.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWBACKPERIODENTRY(String value) {
        this.allowbackperiodentry = value;
    }

    /**
     * Obtiene el valor de la propiedad intstmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTSTMT() {
        return intstmt;
    }

    /**
     * Define el valor de la propiedad intstmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTSTMT(String value) {
        this.intstmt = value;
    }

    /**
     * Obtiene el valor de la propiedad residualamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRESIDUALAMT() {
        return residualamt;
    }

    /**
     * Define el valor de la propiedad residualamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRESIDUALAMT(BigDecimal value) {
        this.residualamt = value;
    }

    /**
     * Obtiene el valor de la propiedad nextaccrdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEXTACCRDT() {
        return nextaccrdt;
    }

    /**
     * Define el valor de la propiedad nextaccrdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEXTACCRDT(XMLGregorianCalendar value) {
        this.nextaccrdt = value;
    }

    /**
     * Obtiene el valor de la propiedad hasprob.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHASPROB() {
        return hasprob;
    }

    /**
     * Define el valor de la propiedad hasprob.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHASPROB(String value) {
        this.hasprob = value;
    }

    /**
     * Obtiene el valor de la propiedad amtdsbr.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTDSBR() {
        return amtdsbr;
    }

    /**
     * Define el valor de la propiedad amtdsbr.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTDSBR(BigDecimal value) {
        this.amtdsbr = value;
    }

    /**
     * Obtiene el valor de la propiedad stopaccr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPACCR() {
        return stopaccr;
    }

    /**
     * Define el valor de la propiedad stopaccr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPACCR(String value) {
        this.stopaccr = value;
    }

    /**
     * Obtiene el valor de la propiedad fundedstat.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFUNDEDSTAT() {
        return fundedstat;
    }

    /**
     * Define el valor de la propiedad fundedstat.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFUNDEDSTAT(BigDecimal value) {
        this.fundedstat = value;
    }

    /**
     * Obtiene el valor de la propiedad amortized.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMORTIZED() {
        return amortized;
    }

    /**
     * Define el valor de la propiedad amortized.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMORTIZED(String value) {
        this.amortized = value;
    }

    /**
     * Obtiene el valor de la propiedad recalcaccd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECALCACCD() {
        return recalcaccd;
    }

    /**
     * Define el valor de la propiedad recalcaccd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECALCACCD(String value) {
        this.recalcaccd = value;
    }

    /**
     * Obtiene el valor de la propiedad arvnapplied.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getARVNAPPLIED() {
        return arvnapplied;
    }

    /**
     * Define el valor de la propiedad arvnapplied.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setARVNAPPLIED(String value) {
        this.arvnapplied = value;
    }

    /**
     * Obtiene el valor de la propiedad linkedref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINKEDREF() {
        return linkedref;
    }

    /**
     * Define el valor de la propiedad linkedref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINKEDREF(String value) {
        this.linkedref = value;
    }

    /**
     * Obtiene el valor de la propiedad linkagetype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINKAGETYPE() {
        return linkagetype;
    }

    /**
     * Define el valor de la propiedad linkagetype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINKAGETYPE(String value) {
        this.linkagetype = value;
    }

    /**
     * Obtiene el valor de la propiedad cutofftrans.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUTOFFTRANS() {
        return cutofftrans;
    }

    /**
     * Define el valor de la propiedad cutofftrans.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUTOFFTRANS(String value) {
        this.cutofftrans = value;
    }

    /**
     * Obtiene el valor de la propiedad delinquencyst.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDELINQUENCYST() {
        return delinquencyst;
    }

    /**
     * Define el valor de la propiedad delinquencyst.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDELINQUENCYST(String value) {
        this.delinquencyst = value;
    }

    /**
     * Obtiene el valor de la propiedad executiondt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXECUTIONDT() {
        return executiondt;
    }

    /**
     * Define el valor de la propiedad executiondt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXECUTIONDT(XMLGregorianCalendar value) {
        this.executiondt = value;
    }

    /**
     * Obtiene el valor de la propiedad migrationdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMIGRATIONDT() {
        return migrationdt;
    }

    /**
     * Define el valor de la propiedad migrationdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMIGRATIONDT(XMLGregorianCalendar value) {
        this.migrationdt = value;
    }

    /**
     * Obtiene el valor de la propiedad usgtst.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSGTST() {
        return usgtst;
    }

    /**
     * Define el valor de la propiedad usgtst.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSGTST(String value) {
        this.usgtst = value;
    }

    /**
     * Obtiene el valor de la propiedad lastintraaccrdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTINTRAACCRDT() {
        return lastintraaccrdt;
    }

    /**
     * Define el valor de la propiedad lastintraaccrdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTINTRAACCRDT(XMLGregorianCalendar value) {
        this.lastintraaccrdt = value;
    }

    /**
     * Obtiene el valor de la propiedad loantype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANTYPE() {
        return loantype;
    }

    /**
     * Define el valor de la propiedad loantype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANTYPE(String value) {
        this.loantype = value;
    }

    /**
     * Obtiene el valor de la propiedad lineid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINEID() {
        return lineid;
    }

    /**
     * Define el valor de la propiedad lineid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINEID(String value) {
        this.lineid = value;
    }

    /**
     * Obtiene el valor de la propiedad mortgagegrp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMORTGAGEGRP() {
        return mortgagegrp;
    }

    /**
     * Define el valor de la propiedad mortgagegrp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMORTGAGEGRP(String value) {
        this.mortgagegrp = value;
    }

    /**
     * Obtiene el valor de la propiedad primappname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMAPPNAME() {
        return primappname;
    }

    /**
     * Define el valor de la propiedad primappname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMAPPNAME(String value) {
        this.primappname = value;
    }

    /**
     * Obtiene el valor de la propiedad useguarantor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSEGUARANTOR() {
        return useguarantor;
    }

    /**
     * Define el valor de la propiedad useguarantor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSEGUARANTOR(String value) {
        this.useguarantor = value;
    }

    /**
     * Obtiene el valor de la propiedad streqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTREQD() {
        return streqd;
    }

    /**
     * Define el valor de la propiedad streqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTREQD(String value) {
        this.streqd = value;
    }

    /**
     * Obtiene el valor de la propiedad emifreq.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEMIFREQ() {
        return emifreq;
    }

    /**
     * Define el valor de la propiedad emifreq.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEMIFREQ(BigDecimal value) {
        this.emifreq = value;
    }

    /**
     * Obtiene el valor de la propiedad minemi.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINEMI() {
        return minemi;
    }

    /**
     * Define el valor de la propiedad minemi.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINEMI(BigDecimal value) {
        this.minemi = value;
    }

    /**
     * Obtiene el valor de la propiedad maxemi.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXEMI() {
        return maxemi;
    }

    /**
     * Define el valor de la propiedad maxemi.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXEMI(BigDecimal value) {
        this.maxemi = value;
    }

    /**
     * Obtiene el valor de la propiedad emifrequnit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMIFREQUNIT() {
        return emifrequnit;
    }

    /**
     * Define el valor de la propiedad emifrequnit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMIFREQUNIT(String value) {
        this.emifrequnit = value;
    }

    /**
     * Obtiene el valor de la propiedad enddate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getENDDATE() {
        return enddate;
    }

    /**
     * Define el valor de la propiedad enddate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setENDDATE(XMLGregorianCalendar value) {
        this.enddate = value;
    }

    /**
     * Obtiene el valor de la propiedad minamtduerule.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMINAMTDUERULE() {
        return minamtduerule;
    }

    /**
     * Define el valor de la propiedad minamtduerule.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMINAMTDUERULE(String value) {
        this.minamtduerule = value;
    }

    /**
     * Obtiene el valor de la propiedad firstpaybydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFIRSTPAYBYDATE() {
        return firstpaybydate;
    }

    /**
     * Define el valor de la propiedad firstpaybydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFIRSTPAYBYDATE(XMLGregorianCalendar value) {
        this.firstpaybydate = value;
    }

    /**
     * Obtiene el valor de la propiedad loanagainstsal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANAGAINSTSAL() {
        return loanagainstsal;
    }

    /**
     * Define el valor de la propiedad loanagainstsal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANAGAINSTSAL(String value) {
        this.loanagainstsal = value;
    }

    /**
     * Obtiene el valor de la propiedad projectaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROJECTACCOUNT() {
        return projectaccount;
    }

    /**
     * Define el valor de la propiedad projectaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROJECTACCOUNT(String value) {
        this.projectaccount = value;
    }

    /**
     * Obtiene el valor de la propiedad totalprin.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALPRIN() {
        return totalprin;
    }

    /**
     * Define el valor de la propiedad totalprin.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALPRIN(BigDecimal value) {
        this.totalprin = value;
    }

    /**
     * Obtiene el valor de la propiedad retriesadvicedays.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETRIESADVICEDAYS() {
        return retriesadvicedays;
    }

    /**
     * Define el valor de la propiedad retriesadvicedays.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETRIESADVICEDAYS(BigDecimal value) {
        this.retriesadvicedays = value;
    }

    /**
     * Obtiene el valor de la propiedad loanstlmntnoticeflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTLMNTNOTICEFLG() {
        return loanstlmntnoticeflg;
    }

    /**
     * Define el valor de la propiedad loanstlmntnoticeflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTLMNTNOTICEFLG(String value) {
        this.loanstlmntnoticeflg = value;
    }

    /**
     * Obtiene el valor de la propiedad noticedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNOTICEDATE() {
        return noticedate;
    }

    /**
     * Define el valor de la propiedad noticedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNOTICEDATE(XMLGregorianCalendar value) {
        this.noticedate = value;
    }

    /**
     * Obtiene el valor de la propiedad expectedclosuredate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPECTEDCLOSUREDATE() {
        return expectedclosuredate;
    }

    /**
     * Define el valor de la propiedad expectedclosuredate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPECTEDCLOSUREDATE(XMLGregorianCalendar value) {
        this.expectedclosuredate = value;
    }

    /**
     * Obtiene el valor de la propiedad productdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTDESC() {
        return productdesc;
    }

    /**
     * Define el valor de la propiedad productdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTDESC(String value) {
        this.productdesc = value;
    }

    /**
     * Obtiene el valor de la propiedad autoclosecollateral.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOCLOSECOLLATERAL() {
        return autoclosecollateral;
    }

    /**
     * Define el valor de la propiedad autoclosecollateral.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOCLOSECOLLATERAL(String value) {
        this.autoclosecollateral = value;
    }

    /**
     * Obtiene el valor de la propiedad maxrnog.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXRNOG() {
        return maxrnog;
    }

    /**
     * Define el valor de la propiedad maxrnog.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXRNOG(BigDecimal value) {
        this.maxrnog = value;
    }

    /**
     * Obtiene el valor de la propiedad rnogno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRNOGNO() {
        return rnogno;
    }

    /**
     * Define el valor de la propiedad rnogno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRNOGNO(BigDecimal value) {
        this.rnogno = value;
    }

    /**
     * Obtiene el valor de la propiedad secrstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSECRSTAT() {
        return secrstat;
    }

    /**
     * Define el valor de la propiedad secrstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSECRSTAT(String value) {
        this.secrstat = value;
    }

    /**
     * Obtiene el valor de la propiedad statuschangemode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSCHANGEMODE() {
        return statuschangemode;
    }

    /**
     * Define el valor de la propiedad statuschangemode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSCHANGEMODE(String value) {
        this.statuschangemode = value;
    }

    /**
     * Obtiene el valor de la propiedad colltakovr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOLLTAKOVR() {
        return colltakovr;
    }

    /**
     * Define el valor de la propiedad colltakovr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOLLTAKOVR(String value) {
        this.colltakovr = value;
    }

    /**
     * Obtiene el valor de la propiedad ratechangeaction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECHANGEACTION() {
        return ratechangeaction;
    }

    /**
     * Define el valor de la propiedad ratechangeaction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECHANGEACTION(String value) {
        this.ratechangeaction = value;
    }

    /**
     * Obtiene el valor de la propiedad amountblockflag.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMOUNTBLOCKFLAG() {
        return amountblockflag;
    }

    /**
     * Define el valor de la propiedad amountblockflag.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMOUNTBLOCKFLAG(String value) {
        this.amountblockflag = value;
    }

    /**
     * Obtiene el valor de la propiedad lcrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLCREFNO() {
        return lcrefno;
    }

    /**
     * Define el valor de la propiedad lcrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLCREFNO(String value) {
        this.lcrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad purchaserfno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPURCHASERFNO() {
        return purchaserfno;
    }

    /**
     * Define el valor de la propiedad purchaserfno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPURCHASERFNO(String value) {
        this.purchaserfno = value;
    }

    /**
     * Obtiene el valor de la propiedad settlementseqnum.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSETTLEMENTSEQNUM() {
        return settlementseqnum;
    }

    /**
     * Define el valor de la propiedad settlementseqnum.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSETTLEMENTSEQNUM(BigDecimal value) {
        this.settlementseqnum = value;
    }

    /**
     * Obtiene el valor de la propiedad provisioningmode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROVISIONINGMODE() {
        return provisioningmode;
    }

    /**
     * Define el valor de la propiedad provisioningmode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROVISIONINGMODE(String value) {
        this.provisioningmode = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentdetails2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTDETAILS2() {
        return paymentdetails2;
    }

    /**
     * Define el valor de la propiedad paymentdetails2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTDETAILS2(String value) {
        this.paymentdetails2 = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentdetails3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTDETAILS3() {
        return paymentdetails3;
    }

    /**
     * Define el valor de la propiedad paymentdetails3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTDETAILS3(String value) {
        this.paymentdetails3 = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentdetails4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTDETAILS4() {
        return paymentdetails4;
    }

    /**
     * Define el valor de la propiedad paymentdetails4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTDETAILS4(String value) {
        this.paymentdetails4 = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentdetails1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTDETAILS1() {
        return paymentdetails1;
    }

    /**
     * Define el valor de la propiedad paymentdetails1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTDETAILS1(String value) {
        this.paymentdetails1 = value;
    }

    /**
     * Obtiene el valor de la propiedad crprodac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRPRODAC() {
        return crprodac;
    }

    /**
     * Define el valor de la propiedad crprodac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRPRODAC(String value) {
        this.crprodac = value;
    }

    /**
     * Obtiene el valor de la propiedad drprodac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRPRODAC() {
        return drprodac;
    }

    /**
     * Define el valor de la propiedad drprodac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRPRODAC(String value) {
        this.drprodac = value;
    }

    /**
     * Obtiene el valor de la propiedad intcalcreq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTCALCREQ() {
        return intcalcreq;
    }

    /**
     * Define el valor de la propiedad intcalcreq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTCALCREQ(String value) {
        this.intcalcreq = value;
    }

    /**
     * Gets the value of the promotions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the promotions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPromotions().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Promotions }
     * 
     * 
     * @return
     *     The value of the promotions property.
     */
    public List<ReassignmentFullType.Promotions> getPromotions() {
        if (promotions == null) {
            promotions = new ArrayList<>();
        }
        return this.promotions;
    }

    /**
     * Gets the value of the accountStats property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accountStats property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccountStats().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.AccountStats }
     * 
     * 
     * @return
     *     The value of the accountStats property.
     */
    public List<ReassignmentFullType.AccountStats> getAccountStats() {
        if (accountStats == null) {
            accountStats = new ArrayList<>();
        }
        return this.accountStats;
    }

    /**
     * Gets the value of the othrApplicants property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the othrApplicants property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOthrApplicants().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.OthrApplicants }
     * 
     * 
     * @return
     *     The value of the othrApplicants property.
     */
    public List<ReassignmentFullType.OthrApplicants> getOthrApplicants() {
        if (othrApplicants == null) {
            othrApplicants = new ArrayList<>();
        }
        return this.othrApplicants;
    }

    /**
     * Gets the value of the holPeriods property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the holPeriods property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHolPeriods().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.HolPeriods }
     * 
     * 
     * @return
     *     The value of the holPeriods property.
     */
    public List<ReassignmentFullType.HolPeriods> getHolPeriods() {
        if (holPeriods == null) {
            holPeriods = new ArrayList<>();
        }
        return this.holPeriods;
    }

    /**
     * Gets the value of the effecDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the effecDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEffecDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.EffecDate }
     * 
     * 
     * @return
     *     The value of the effecDate property.
     */
    public List<ReassignmentFullType.EffecDate> getEffecDate() {
        if (effecDate == null) {
            effecDate = new ArrayList<>();
        }
        return this.effecDate;
    }

    /**
     * Gets the value of the rollComp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rollComp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRollComp().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.RollComp }
     * 
     * 
     * @return
     *     The value of the rollComp property.
     */
    public List<ReassignmentFullType.RollComp> getRollComp() {
        if (rollComp == null) {
            rollComp = new ArrayList<>();
        }
        return this.rollComp;
    }

    /**
     * Gets the value of the udeRateDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udeRateDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUdeRateDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.UdeRateDate }
     * 
     * 
     * @return
     *     The value of the udeRateDate property.
     */
    public List<ReassignmentFullType.UdeRateDate> getUdeRateDate() {
        if (udeRateDate == null) {
            udeRateDate = new ArrayList<>();
        }
        return this.udeRateDate;
    }

    /**
     * Gets the value of the checklist property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the checklist property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChecklist().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Checklist }
     * 
     * 
     * @return
     *     The value of the checklist property.
     */
    public List<ReassignmentFullType.Checklist> getChecklist() {
        if (checklist == null) {
            checklist = new ArrayList<>();
        }
        return this.checklist;
    }

    /**
     * Obtiene el valor de la propiedad remarks.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.Remarks }
     *     
     */
    public ReassignmentFullType.Remarks getRemarks() {
        return remarks;
    }

    /**
     * Define el valor de la propiedad remarks.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.Remarks }
     *     
     */
    public void setRemarks(ReassignmentFullType.Remarks value) {
        this.remarks = value;
    }

    /**
     * Gets the value of the components property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the components property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Components }
     * 
     * 
     * @return
     *     The value of the components property.
     */
    public List<ReassignmentFullType.Components> getComponents() {
        if (components == null) {
            components = new ArrayList<>();
        }
        return this.components;
    }

    /**
     * Gets the value of the chgComp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chgComp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChgComp().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.ChgComp }
     * 
     * 
     * @return
     *     The value of the chgComp property.
     */
    public List<ReassignmentFullType.ChgComp> getChgComp() {
        if (chgComp == null) {
            chgComp = new ArrayList<>();
        }
        return this.chgComp;
    }

    /**
     * Gets the value of the linkages property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the linkages property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLinkages().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Linkages }
     * 
     * 
     * @return
     *     The value of the linkages property.
     */
    public List<ReassignmentFullType.Linkages> getLinkages() {
        if (linkages == null) {
            linkages = new ArrayList<>();
        }
        return this.linkages;
    }

    /**
     * Gets the value of the advices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the advices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<ReassignmentFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Gets the value of the advSuppress property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the advSuppress property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvSuppress().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.AdvSuppress }
     * 
     * 
     * @return
     *     The value of the advSuppress property.
     */
    public List<ReassignmentFullType.AdvSuppress> getAdvSuppress() {
        if (advSuppress == null) {
            advSuppress = new ArrayList<>();
        }
        return this.advSuppress;
    }

    /**
     * Obtiene el valor de la propiedad creditScore.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.CreditScore }
     *     
     */
    public ReassignmentFullType.CreditScore getCreditScore() {
        return creditScore;
    }

    /**
     * Define el valor de la propiedad creditScore.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.CreditScore }
     *     
     */
    public void setCreditScore(ReassignmentFullType.CreditScore value) {
        this.creditScore = value;
    }

    /**
     * Obtiene el valor de la propiedad assetVehicle.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.AssetVehicle }
     *     
     */
    public ReassignmentFullType.AssetVehicle getAssetVehicle() {
        return assetVehicle;
    }

    /**
     * Define el valor de la propiedad assetVehicle.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.AssetVehicle }
     *     
     */
    public void setAssetVehicle(ReassignmentFullType.AssetVehicle value) {
        this.assetVehicle = value;
    }

    /**
     * Obtiene el valor de la propiedad assetHome.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.AssetHome }
     *     
     */
    public ReassignmentFullType.AssetHome getAssetHome() {
        return assetHome;
    }

    /**
     * Define el valor de la propiedad assetHome.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.AssetHome }
     *     
     */
    public void setAssetHome(ReassignmentFullType.AssetHome value) {
        this.assetHome = value;
    }

    /**
     * Gets the value of the assetValuations property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the assetValuations property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAssetValuations().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.AssetValuations }
     * 
     * 
     * @return
     *     The value of the assetValuations property.
     */
    public List<ReassignmentFullType.AssetValuations> getAssetValuations() {
        if (assetValuations == null) {
            assetValuations = new ArrayList<>();
        }
        return this.assetValuations;
    }

    /**
     * Obtiene el valor de la propiedad assetOthers.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.AssetOthers }
     *     
     */
    public ReassignmentFullType.AssetOthers getAssetOthers() {
        return assetOthers;
    }

    /**
     * Define el valor de la propiedad assetOthers.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.AssetOthers }
     *     
     */
    public void setAssetOthers(ReassignmentFullType.AssetOthers value) {
        this.assetOthers = value;
    }

    /**
     * Obtiene el valor de la propiedad assetProp.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.AssetProp }
     *     
     */
    public ReassignmentFullType.AssetProp getAssetProp() {
        return assetProp;
    }

    /**
     * Define el valor de la propiedad assetProp.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.AssetProp }
     *     
     */
    public void setAssetProp(ReassignmentFullType.AssetProp value) {
        this.assetProp = value;
    }

    /**
     * Gets the value of the financials property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the financials property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFinancials().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Financials }
     * 
     * 
     * @return
     *     The value of the financials property.
     */
    public List<ReassignmentFullType.Financials> getFinancials() {
        if (financials == null) {
            financials = new ArrayList<>();
        }
        return this.financials;
    }

    /**
     * Gets the value of the liabilities property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the liabilities property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLiabilities().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Liabilities }
     * 
     * 
     * @return
     *     The value of the liabilities property.
     */
    public List<ReassignmentFullType.Liabilities> getLiabilities() {
        if (liabilities == null) {
            liabilities = new ArrayList<>();
        }
        return this.liabilities;
    }

    /**
     * Gets the value of the otherIncome property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the otherIncome property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOtherIncome().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.OtherIncome }
     * 
     * 
     * @return
     *     The value of the otherIncome property.
     */
    public List<ReassignmentFullType.OtherIncome> getOtherIncome() {
        if (otherIncome == null) {
            otherIncome = new ArrayList<>();
        }
        return this.otherIncome;
    }

    /**
     * Obtiene el valor de la propiedad udf.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.Udf }
     *     
     */
    public ReassignmentFullType.Udf getUdf() {
        return udf;
    }

    /**
     * Define el valor de la propiedad udf.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.Udf }
     *     
     */
    public void setUdf(ReassignmentFullType.Udf value) {
        this.udf = value;
    }

    /**
     * Obtiene el valor de la propiedad collLinkagesA.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.CollLinkagesA }
     *     
     */
    public ReassignmentFullType.CollLinkagesA getCollLinkagesA() {
        return collLinkagesA;
    }

    /**
     * Define el valor de la propiedad collLinkagesA.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.CollLinkagesA }
     *     
     */
    public void setCollLinkagesA(ReassignmentFullType.CollLinkagesA value) {
        this.collLinkagesA = value;
    }

    /**
     * Gets the value of the irr property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the irr property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIrr().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Irr }
     * 
     * 
     * @return
     *     The value of the irr property.
     */
    public List<ReassignmentFullType.Irr> getIrr() {
        if (irr == null) {
            irr = new ArrayList<>();
        }
        return this.irr;
    }

    /**
     * Obtiene el valor de la propiedad swift.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.Swift }
     *     
     */
    public ReassignmentFullType.Swift getSwift() {
        return swift;
    }

    /**
     * Define el valor de la propiedad swift.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.Swift }
     *     
     */
    public void setSwift(ReassignmentFullType.Swift value) {
        this.swift = value;
    }

    /**
     * Obtiene el valor de la propiedad udfOthers.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.UdfOthers }
     *     
     */
    public ReassignmentFullType.UdfOthers getUdfOthers() {
        return udfOthers;
    }

    /**
     * Define el valor de la propiedad udfOthers.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.UdfOthers }
     *     
     */
    public void setUdfOthers(ReassignmentFullType.UdfOthers value) {
        this.udfOthers = value;
    }

    /**
     * Obtiene el valor de la propiedad cltbsAccountStatement.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.CltbsAccountStatement }
     *     
     */
    public ReassignmentFullType.CltbsAccountStatement getCltbsAccountStatement() {
        return cltbsAccountStatement;
    }

    /**
     * Define el valor de la propiedad cltbsAccountStatement.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.CltbsAccountStatement }
     *     
     */
    public void setCltbsAccountStatement(ReassignmentFullType.CltbsAccountStatement value) {
        this.cltbsAccountStatement = value;
    }

    /**
     * Gets the value of the accountEmiChg property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accountEmiChg property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccountEmiChg().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.AccountEmiChg }
     * 
     * 
     * @return
     *     The value of the accountEmiChg property.
     */
    public List<ReassignmentFullType.AccountEmiChg> getAccountEmiChg() {
        if (accountEmiChg == null) {
            accountEmiChg = new ArrayList<>();
        }
        return this.accountEmiChg;
    }

    /**
     * Gets the value of the intermediary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the intermediary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIntermediary().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.Intermediary }
     * 
     * 
     * @return
     *     The value of the intermediary property.
     */
    public List<ReassignmentFullType.Intermediary> getIntermediary() {
        if (intermediary == null) {
            intermediary = new ArrayList<>();
        }
        return this.intermediary;
    }

    /**
     * Gets the value of the collLinkages property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the collLinkages property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCollLinkages().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.CollLinkages }
     * 
     * 
     * @return
     *     The value of the collLinkages property.
     */
    public List<ReassignmentFullType.CollLinkages> getCollLinkages() {
        if (collLinkages == null) {
            collLinkages = new ArrayList<>();
        }
        return this.collLinkages;
    }

    /**
     * Gets the value of the clvwsAccountUdfChar property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfChar property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfChar().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<ReassignmentFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<>();
        }
        return this.clvwsAccountUdfChar;
    }

    /**
     * Gets the value of the clvwsAccountUdfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<ReassignmentFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Gets the value of the clvwsAccountUdfDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.ClvwsAccountUdfDate }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDate property.
     */
    public List<ReassignmentFullType.ClvwsAccountUdfDate> getClvwsAccountUdfDate() {
        if (clvwsAccountUdfDate == null) {
            clvwsAccountUdfDate = new ArrayList<>();
        }
        return this.clvwsAccountUdfDate;
    }

    /**
     * Gets the value of the accLiqOrder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accLiqOrder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccLiqOrder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ReassignmentFullType.AccLiqOrder }
     * 
     * 
     * @return
     *     The value of the accLiqOrder property.
     */
    public List<ReassignmentFullType.AccLiqOrder> getAccLiqOrder() {
        if (accLiqOrder == null) {
            accLiqOrder = new ArrayList<>();
        }
        return this.accLiqOrder;
    }

    /**
     * Obtiene el valor de la propiedad aprc.
     * 
     * @return
     *     possible object is
     *     {@link ReassignmentFullType.Aprc }
     *     
     */
    public ReassignmentFullType.Aprc getAprc() {
        return aprc;
    }

    /**
     * Define el valor de la propiedad aprc.
     * 
     * @param value
     *     allowed object is
     *     {@link ReassignmentFullType.Aprc }
     *     
     */
    public void setAprc(ReassignmentFullType.Aprc value) {
        this.aprc = value;
    }

    /**
     * Obtiene el valor de la propiedad misdetails.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISFullType }
     *     
     */
    public TxnMISFullType getMisdetails() {
        return misdetails;
    }

    /**
     * Define el valor de la propiedad misdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISFullType }
     *     
     */
    public void setMisdetails(TxnMISFullType value) {
        this.misdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad extsysWsMaster.
     * 
     * @return
     *     possible object is
     *     {@link TxnExtsysDtlsFullType }
     *     
     */
    public TxnExtsysDtlsFullType getExtsysWsMaster() {
        return extsysWsMaster;
    }

    /**
     * Define el valor de la propiedad extsysWsMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnExtsysDtlsFullType }
     *     
     */
    public void setExtsysWsMaster(TxnExtsysDtlsFullType value) {
        this.extsysWsMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad accountMain.
     * 
     * @return
     *     possible object is
     *     {@link TxnSecurityDtlsFullType }
     *     
     */
    public TxnSecurityDtlsFullType getAccountMain() {
        return accountMain;
    }

    /**
     * Define el valor de la propiedad accountMain.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnSecurityDtlsFullType }
     *     
     */
    public void setAccountMain(TxnSecurityDtlsFullType value) {
        this.accountMain = value;
    }

    /**
     * Obtiene el valor de la propiedad accMaster.
     * 
     * @return
     *     possible object is
     *     {@link CicmtastFullType }
     *     
     */
    public CicmtastFullType getAccMaster() {
        return accMaster;
    }

    /**
     * Define el valor de la propiedad accMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CicmtastFullType }
     *     
     */
    public void setAccMaster(CicmtastFullType value) {
        this.accMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CscdoctrFullType }
     *     
     */
    public CscdoctrFullType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CscdoctrFullType }
     *     
     */
    public void setMaster(CscdoctrFullType value) {
        this.master = value;
    }

    /**
     * Gets the value of the txnudfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the txnudfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTXNUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TXNUDFDETAILSType }
     * 
     * 
     * @return
     *     The value of the txnudfdetails property.
     */
    public List<TXNUDFDETAILSType> getTXNUDFDETAILS() {
        if (txnudfdetails == null) {
            txnudfdetails = new ArrayList<>();
        }
        return this.txnudfdetails;
    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Liq-Order1" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "status",
        "liqOrder1"
    })
    public static class AccLiqOrder {

        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "Liq-Order1")
        protected List<ReassignmentFullType.AccLiqOrder.LiqOrder1> liqOrder1;

        /**
         * Obtiene el valor de la propiedad status.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUS() {
            return status;
        }

        /**
         * Define el valor de la propiedad status.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUS(String value) {
            this.status = value;
        }

        /**
         * Gets the value of the liqOrder1 property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the liqOrder1 property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getLiqOrder1().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.AccLiqOrder.LiqOrder1 }
         * 
         * 
         * @return
         *     The value of the liqOrder1 property.
         */
        public List<ReassignmentFullType.AccLiqOrder.LiqOrder1> getLiqOrder1() {
            if (liqOrder1 == null) {
                liqOrder1 = new ArrayList<>();
            }
            return this.liqOrder1;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "componentname",
            "liqorder"
        })
        public static class LiqOrder1 {

            @XmlElement(name = "COMPONENT_NAME")
            protected String componentname;
            @XmlElement(name = "LIQ_ORDER")
            protected BigDecimal liqorder;

            /**
             * Obtiene el valor de la propiedad componentname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPONENTNAME() {
                return componentname;
            }

            /**
             * Define el valor de la propiedad componentname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPONENTNAME(String value) {
                this.componentname = value;
            }

            /**
             * Obtiene el valor de la propiedad liqorder.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLIQORDER() {
                return liqorder;
            }

            /**
             * Define el valor de la propiedad liqorder.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLIQORDER(BigDecimal value) {
                this.liqorder = value;
            }

        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "chgemiamt",
        "chgemipcnt",
        "effdt"
    })
    public static class AccountEmiChg {

        @XmlElement(name = "CHGEMIAMT")
        protected BigDecimal chgemiamt;
        @XmlElement(name = "CHGEMIPCNT")
        protected BigDecimal chgemipcnt;
        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

        /**
         * Obtiene el valor de la propiedad chgemiamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHGEMIAMT() {
            return chgemiamt;
        }

        /**
         * Define el valor de la propiedad chgemiamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHGEMIAMT(BigDecimal value) {
            this.chgemiamt = value;
        }

        /**
         * Obtiene el valor de la propiedad chgemipcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHGEMIPCNT() {
            return chgemipcnt;
        }

        /**
         * Define el valor de la propiedad chgemipcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHGEMIPCNT(BigDecimal value) {
            this.chgemipcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPECTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OUTSTANDING" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ADVANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "compname",
        "expected",
        "overdue",
        "outstanding",
        "advance",
        "compccy"
    })
    public static class AccountStats {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "EXPECTED")
        protected BigDecimal expected;
        @XmlElement(name = "OVERDUE")
        protected BigDecimal overdue;
        @XmlElement(name = "OUTSTANDING")
        protected BigDecimal outstanding;
        @XmlElement(name = "ADVANCE")
        protected BigDecimal advance;
        @XmlElement(name = "COMPCCY")
        protected String compccy;

        /**
         * Obtiene el valor de la propiedad compname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Define el valor de la propiedad compname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Obtiene el valor de la propiedad expected.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXPECTED() {
            return expected;
        }

        /**
         * Define el valor de la propiedad expected.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXPECTED(BigDecimal value) {
            this.expected = value;
        }

        /**
         * Obtiene el valor de la propiedad overdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERDUE() {
            return overdue;
        }

        /**
         * Define el valor de la propiedad overdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERDUE(BigDecimal value) {
            this.overdue = value;
        }

        /**
         * Obtiene el valor de la propiedad outstanding.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOUTSTANDING() {
            return outstanding;
        }

        /**
         * Define el valor de la propiedad outstanding.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOUTSTANDING(BigDecimal value) {
            this.outstanding = value;
        }

        /**
         * Obtiene el valor de la propiedad advance.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADVANCE() {
            return advance;
        }

        /**
         * Define el valor de la propiedad advance.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADVANCE(BigDecimal value) {
            this.advance = value;
        }

        /**
         * Obtiene el valor de la propiedad compccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCCY() {
            return compccy;
        }

        /**
         * Define el valor de la propiedad compccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCCY(String value) {
            this.compccy = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "evnt",
        "msgtype",
        "suppress",
        "priority"
    })
    public static class Advices {

        @XmlElement(name = "EVNT", required = true)
        protected String evnt;
        @XmlElement(name = "MSGTYPE", required = true)
        protected String msgtype;
        @XmlElement(name = "SUPPRESS")
        protected String suppress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;

        /**
         * Obtiene el valor de la propiedad evnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNT() {
            return evnt;
        }

        /**
         * Define el valor de la propiedad evnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNT(String value) {
            this.evnt = value;
        }

        /**
         * Obtiene el valor de la propiedad msgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYPE() {
            return msgtype;
        }

        /**
         * Define el valor de la propiedad msgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYPE(String value) {
            this.msgtype = value;
        }

        /**
         * Obtiene el valor de la propiedad suppress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUPPRESS() {
            return suppress;
        }

        /**
         * Define el valor de la propiedad suppress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUPPRESS(String value) {
            this.suppress = value;
        }

        /**
         * Obtiene el valor de la propiedad priority.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRIORITY() {
            return priority;
        }

        /**
         * Define el valor de la propiedad priority.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRIORITY(BigDecimal value) {
            this.priority = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "msgtype"
    })
    public static class AdvSuppress {

        @XmlElement(name = "MSGTYPE", required = true)
        protected String msgtype;

        /**
         * Obtiene el valor de la propiedad msgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYPE() {
            return msgtype;
        }

        /**
         * Define el valor de la propiedad msgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYPE(String value) {
            this.msgtype = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="EXTERNAL_COST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="APRC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "externalcost",
        "aprc"
    })
    public static class Aprc {

        @XmlElement(name = "EXTERNAL_COST")
        protected BigDecimal externalcost;
        @XmlElement(name = "APRC")
        protected BigDecimal aprc;

        /**
         * Obtiene el valor de la propiedad externalcost.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXTERNALCOST() {
            return externalcost;
        }

        /**
         * Define el valor de la propiedad externalcost.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXTERNALCOST(BigDecimal value) {
            this.externalcost = value;
        }

        /**
         * Obtiene el valor de la propiedad aprc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAPRC() {
            return aprc;
        }

        /**
         * Define el valor de la propiedad aprc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAPRC(BigDecimal value) {
            this.aprc = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OCCUPANCYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETWIDTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETLENGTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PURCHASEORDERNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GEOCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "assetclass",
        "assettyp",
        "assetsubtyp",
        "assetstatus",
        "occupancytyp",
        "assetyear",
        "assetmake",
        "assetmodel",
        "assetwidth",
        "assetlength",
        "purchaseorderno",
        "geocode",
        "bnacode",
        "msacode",
        "address1",
        "address2",
        "address3",
        "address4"
    })
    public static class AssetHome {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ASSETCLASS")
        protected String assetclass;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETSUBTYP")
        protected String assetsubtyp;
        @XmlElement(name = "ASSETSTATUS")
        protected String assetstatus;
        @XmlElement(name = "OCCUPANCYTYP")
        protected String occupancytyp;
        @XmlElement(name = "ASSETYEAR")
        protected String assetyear;
        @XmlElement(name = "ASSETMAKE")
        protected String assetmake;
        @XmlElement(name = "ASSETMODEL")
        protected String assetmodel;
        @XmlElement(name = "ASSETWIDTH")
        protected String assetwidth;
        @XmlElement(name = "ASSETLENGTH")
        protected String assetlength;
        @XmlElement(name = "PURCHASEORDERNO")
        protected String purchaseorderno;
        @XmlElement(name = "GEOCODE")
        protected String geocode;
        @XmlElement(name = "BNACODE")
        protected String bnacode;
        @XmlElement(name = "MSACODE")
        protected String msacode;
        @XmlElement(name = "ADDRESS1")
        protected String address1;
        @XmlElement(name = "ADDRESS2")
        protected String address2;
        @XmlElement(name = "ADDRESS3")
        protected String address3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad assetclass.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCLASS() {
            return assetclass;
        }

        /**
         * Define el valor de la propiedad assetclass.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCLASS(String value) {
            this.assetclass = value;
        }

        /**
         * Obtiene el valor de la propiedad assettyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Define el valor de la propiedad assettyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetsubtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSUBTYP() {
            return assetsubtyp;
        }

        /**
         * Define el valor de la propiedad assetsubtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSUBTYP(String value) {
            this.assetsubtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTATUS() {
            return assetstatus;
        }

        /**
         * Define el valor de la propiedad assetstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTATUS(String value) {
            this.assetstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad occupancytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOCCUPANCYTYP() {
            return occupancytyp;
        }

        /**
         * Define el valor de la propiedad occupancytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOCCUPANCYTYP(String value) {
            this.occupancytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetyear.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETYEAR() {
            return assetyear;
        }

        /**
         * Define el valor de la propiedad assetyear.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETYEAR(String value) {
            this.assetyear = value;
        }

        /**
         * Obtiene el valor de la propiedad assetmake.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMAKE() {
            return assetmake;
        }

        /**
         * Define el valor de la propiedad assetmake.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMAKE(String value) {
            this.assetmake = value;
        }

        /**
         * Obtiene el valor de la propiedad assetmodel.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMODEL() {
            return assetmodel;
        }

        /**
         * Define el valor de la propiedad assetmodel.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMODEL(String value) {
            this.assetmodel = value;
        }

        /**
         * Obtiene el valor de la propiedad assetwidth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETWIDTH() {
            return assetwidth;
        }

        /**
         * Define el valor de la propiedad assetwidth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETWIDTH(String value) {
            this.assetwidth = value;
        }

        /**
         * Obtiene el valor de la propiedad assetlength.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETLENGTH() {
            return assetlength;
        }

        /**
         * Define el valor de la propiedad assetlength.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETLENGTH(String value) {
            this.assetlength = value;
        }

        /**
         * Obtiene el valor de la propiedad purchaseorderno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPURCHASEORDERNO() {
            return purchaseorderno;
        }

        /**
         * Define el valor de la propiedad purchaseorderno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPURCHASEORDERNO(String value) {
            this.purchaseorderno = value;
        }

        /**
         * Obtiene el valor de la propiedad geocode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGEOCODE() {
            return geocode;
        }

        /**
         * Define el valor de la propiedad geocode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGEOCODE(String value) {
            this.geocode = value;
        }

        /**
         * Obtiene el valor de la propiedad bnacode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNACODE() {
            return bnacode;
        }

        /**
         * Define el valor de la propiedad bnacode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNACODE(String value) {
            this.bnacode = value;
        }

        /**
         * Obtiene el valor de la propiedad msacode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSACODE() {
            return msacode;
        }

        /**
         * Define el valor de la propiedad msacode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSACODE(String value) {
            this.msacode = value;
        }

        /**
         * Obtiene el valor de la propiedad address1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Define el valor de la propiedad address1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Obtiene el valor de la propiedad address2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Define el valor de la propiedad address2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
        }

        /**
         * Obtiene el valor de la propiedad address3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Define el valor de la propiedad address3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Obtiene el valor de la propiedad address4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Define el valor de la propiedad address4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "assetclass",
        "assettyp",
        "assetsubtyp",
        "assetstatus",
        "assetyear",
        "assetmake",
        "assetmodel",
        "assetbody",
        "identityno",
        "regno",
        "address3",
        "address4",
        "address1",
        "address2"
    })
    public static class AssetOthers {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ASSETCLASS")
        protected String assetclass;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETSUBTYP")
        protected String assetsubtyp;
        @XmlElement(name = "ASSETSTATUS")
        protected String assetstatus;
        @XmlElement(name = "ASSETYEAR")
        protected String assetyear;
        @XmlElement(name = "ASSETMAKE")
        protected String assetmake;
        @XmlElement(name = "ASSETMODEL")
        protected String assetmodel;
        @XmlElement(name = "ASSETBODY")
        protected String assetbody;
        @XmlElement(name = "IDENTITYNO")
        protected String identityno;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "ADDRESS3")
        protected String address3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;
        @XmlElement(name = "ADDRESS1")
        protected String address1;
        @XmlElement(name = "ADDRESS2")
        protected String address2;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad assetclass.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCLASS() {
            return assetclass;
        }

        /**
         * Define el valor de la propiedad assetclass.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCLASS(String value) {
            this.assetclass = value;
        }

        /**
         * Obtiene el valor de la propiedad assettyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Define el valor de la propiedad assettyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetsubtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSUBTYP() {
            return assetsubtyp;
        }

        /**
         * Define el valor de la propiedad assetsubtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSUBTYP(String value) {
            this.assetsubtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTATUS() {
            return assetstatus;
        }

        /**
         * Define el valor de la propiedad assetstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTATUS(String value) {
            this.assetstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad assetyear.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETYEAR() {
            return assetyear;
        }

        /**
         * Define el valor de la propiedad assetyear.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETYEAR(String value) {
            this.assetyear = value;
        }

        /**
         * Obtiene el valor de la propiedad assetmake.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMAKE() {
            return assetmake;
        }

        /**
         * Define el valor de la propiedad assetmake.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMAKE(String value) {
            this.assetmake = value;
        }

        /**
         * Obtiene el valor de la propiedad assetmodel.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMODEL() {
            return assetmodel;
        }

        /**
         * Define el valor de la propiedad assetmodel.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMODEL(String value) {
            this.assetmodel = value;
        }

        /**
         * Obtiene el valor de la propiedad assetbody.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETBODY() {
            return assetbody;
        }

        /**
         * Define el valor de la propiedad assetbody.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETBODY(String value) {
            this.assetbody = value;
        }

        /**
         * Obtiene el valor de la propiedad identityno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIDENTITYNO() {
            return identityno;
        }

        /**
         * Define el valor de la propiedad identityno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIDENTITYNO(String value) {
            this.identityno = value;
        }

        /**
         * Obtiene el valor de la propiedad regno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNO() {
            return regno;
        }

        /**
         * Define el valor de la propiedad regno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNO(String value) {
            this.regno = value;
        }

        /**
         * Obtiene el valor de la propiedad address3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Define el valor de la propiedad address3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Obtiene el valor de la propiedad address4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Define el valor de la propiedad address4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
        }

        /**
         * Obtiene el valor de la propiedad address1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Define el valor de la propiedad address1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Obtiene el valor de la propiedad address2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Define el valor de la propiedad address2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="OFFSETMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LENDMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPOWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "offsetmargin",
        "lendmargin",
        "valccy",
        "accno",
        "brn",
        "propname",
        "propaddress1",
        "propaddress2",
        "propaddress3",
        "propaddress4",
        "country",
        "propowner",
        "propage",
        "propval"
    })
    public static class AssetProp {

        @XmlElement(name = "OFFSETMARGIN")
        protected BigDecimal offsetmargin;
        @XmlElement(name = "LENDMARGIN")
        protected BigDecimal lendmargin;
        @XmlElement(name = "VALCCY")
        protected String valccy;
        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "PROPNAME")
        protected String propname;
        @XmlElement(name = "PROPADDRESS1")
        protected String propaddress1;
        @XmlElement(name = "PROPADDRESS2")
        protected String propaddress2;
        @XmlElement(name = "PROPADDRESS3")
        protected String propaddress3;
        @XmlElement(name = "PROPADDRESS4")
        protected String propaddress4;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "PROPOWNER")
        protected String propowner;
        @XmlElement(name = "PROPAGE")
        protected BigDecimal propage;
        @XmlElement(name = "PROPVAL")
        protected BigDecimal propval;

        /**
         * Obtiene el valor de la propiedad offsetmargin.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOFFSETMARGIN() {
            return offsetmargin;
        }

        /**
         * Define el valor de la propiedad offsetmargin.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOFFSETMARGIN(BigDecimal value) {
            this.offsetmargin = value;
        }

        /**
         * Obtiene el valor de la propiedad lendmargin.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLENDMARGIN() {
            return lendmargin;
        }

        /**
         * Define el valor de la propiedad lendmargin.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLENDMARGIN(BigDecimal value) {
            this.lendmargin = value;
        }

        /**
         * Obtiene el valor de la propiedad valccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALCCY() {
            return valccy;
        }

        /**
         * Define el valor de la propiedad valccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALCCY(String value) {
            this.valccy = value;
        }

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad propname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPNAME() {
            return propname;
        }

        /**
         * Define el valor de la propiedad propname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPNAME(String value) {
            this.propname = value;
        }

        /**
         * Obtiene el valor de la propiedad propaddress1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS1() {
            return propaddress1;
        }

        /**
         * Define el valor de la propiedad propaddress1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS1(String value) {
            this.propaddress1 = value;
        }

        /**
         * Obtiene el valor de la propiedad propaddress2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS2() {
            return propaddress2;
        }

        /**
         * Define el valor de la propiedad propaddress2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS2(String value) {
            this.propaddress2 = value;
        }

        /**
         * Obtiene el valor de la propiedad propaddress3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS3() {
            return propaddress3;
        }

        /**
         * Define el valor de la propiedad propaddress3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS3(String value) {
            this.propaddress3 = value;
        }

        /**
         * Obtiene el valor de la propiedad propaddress4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPADDRESS4() {
            return propaddress4;
        }

        /**
         * Define el valor de la propiedad propaddress4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPADDRESS4(String value) {
            this.propaddress4 = value;
        }

        /**
         * Obtiene el valor de la propiedad country.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRY() {
            return country;
        }

        /**
         * Define el valor de la propiedad country.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRY(String value) {
            this.country = value;
        }

        /**
         * Obtiene el valor de la propiedad propowner.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPOWNER() {
            return propowner;
        }

        /**
         * Define el valor de la propiedad propowner.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPOWNER(String value) {
            this.propowner = value;
        }

        /**
         * Obtiene el valor de la propiedad propage.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROPAGE() {
            return propage;
        }

        /**
         * Define el valor de la propiedad propage.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROPAGE(BigDecimal value) {
            this.propage = value;
        }

        /**
         * Obtiene el valor de la propiedad propval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROPVAL() {
            return propval;
        }

        /**
         * Define el valor de la propiedad propval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROPVAL(BigDecimal value) {
            this.propval = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ASSET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="VALSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALSUPPLEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALEDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WHOLESALEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RETAILVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="USGLVL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IMPACTUSGLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "asset",
        "valdt",
        "valsource",
        "valsupplement",
        "valedition",
        "wholesalevalue",
        "retailvalue",
        "usglvl",
        "impactusglvl",
        "totval"
    })
    public static class AssetValuations {

        @XmlElement(name = "ASSET")
        protected String asset;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "VALSOURCE")
        protected String valsource;
        @XmlElement(name = "VALSUPPLEMENT")
        protected String valsupplement;
        @XmlElement(name = "VALEDITION")
        protected String valedition;
        @XmlElement(name = "WHOLESALEVALUE")
        protected BigDecimal wholesalevalue;
        @XmlElement(name = "RETAILVALUE")
        protected BigDecimal retailvalue;
        @XmlElement(name = "USGLVL")
        protected String usglvl;
        @XmlElement(name = "IMPACTUSGLVL")
        protected BigDecimal impactusglvl;
        @XmlElement(name = "TOTVAL")
        protected BigDecimal totval;

        /**
         * Obtiene el valor de la propiedad asset.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSET() {
            return asset;
        }

        /**
         * Define el valor de la propiedad asset.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSET(String value) {
            this.asset = value;
        }

        /**
         * Obtiene el valor de la propiedad valdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALDT() {
            return valdt;
        }

        /**
         * Define el valor de la propiedad valdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALDT(XMLGregorianCalendar value) {
            this.valdt = value;
        }

        /**
         * Obtiene el valor de la propiedad valsource.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALSOURCE() {
            return valsource;
        }

        /**
         * Define el valor de la propiedad valsource.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALSOURCE(String value) {
            this.valsource = value;
        }

        /**
         * Obtiene el valor de la propiedad valsupplement.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALSUPPLEMENT() {
            return valsupplement;
        }

        /**
         * Define el valor de la propiedad valsupplement.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALSUPPLEMENT(String value) {
            this.valsupplement = value;
        }

        /**
         * Obtiene el valor de la propiedad valedition.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALEDITION() {
            return valedition;
        }

        /**
         * Define el valor de la propiedad valedition.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALEDITION(String value) {
            this.valedition = value;
        }

        /**
         * Obtiene el valor de la propiedad wholesalevalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getWHOLESALEVALUE() {
            return wholesalevalue;
        }

        /**
         * Define el valor de la propiedad wholesalevalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setWHOLESALEVALUE(BigDecimal value) {
            this.wholesalevalue = value;
        }

        /**
         * Obtiene el valor de la propiedad retailvalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRETAILVALUE() {
            return retailvalue;
        }

        /**
         * Define el valor de la propiedad retailvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRETAILVALUE(BigDecimal value) {
            this.retailvalue = value;
        }

        /**
         * Obtiene el valor de la propiedad usglvl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSGLVL() {
            return usglvl;
        }

        /**
         * Define el valor de la propiedad usglvl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSGLVL(String value) {
            this.usglvl = value;
        }

        /**
         * Obtiene el valor de la propiedad impactusglvl.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getIMPACTUSGLVL() {
            return impactusglvl;
        }

        /**
         * Define el valor de la propiedad impactusglvl.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setIMPACTUSGLVL(BigDecimal value) {
            this.impactusglvl = value;
        }

        /**
         * Obtiene el valor de la propiedad totval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTVAL() {
            return totval;
        }

        /**
         * Define el valor de la propiedad totval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTVAL(BigDecimal value) {
            this.totval = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETCLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETSUBTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETYEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSETMAKE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETBODY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IDENTITYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "assetclass",
        "assettyp",
        "assetsubtyp",
        "assetstatus",
        "assetyear",
        "assetmake",
        "assetmodel",
        "assetbody",
        "identityno",
        "regno",
        "address1",
        "address2",
        "address3",
        "address4"
    })
    public static class AssetVehicle {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ASSETCLASS")
        protected String assetclass;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETSUBTYP")
        protected String assetsubtyp;
        @XmlElement(name = "ASSETSTATUS")
        protected String assetstatus;
        @XmlElement(name = "ASSETYEAR")
        protected BigDecimal assetyear;
        @XmlElement(name = "ASSETMAKE")
        protected String assetmake;
        @XmlElement(name = "ASSETMODEL")
        protected String assetmodel;
        @XmlElement(name = "ASSETBODY")
        protected String assetbody;
        @XmlElement(name = "IDENTITYNO")
        protected String identityno;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "ADDRESS1")
        protected String address1;
        @XmlElement(name = "ADDRESS2")
        protected String address2;
        @XmlElement(name = "ADDRESS3")
        protected String address3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad assetclass.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCLASS() {
            return assetclass;
        }

        /**
         * Define el valor de la propiedad assetclass.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCLASS(String value) {
            this.assetclass = value;
        }

        /**
         * Obtiene el valor de la propiedad assettyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Define el valor de la propiedad assettyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetsubtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSUBTYP() {
            return assetsubtyp;
        }

        /**
         * Define el valor de la propiedad assetsubtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSUBTYP(String value) {
            this.assetsubtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTATUS() {
            return assetstatus;
        }

        /**
         * Define el valor de la propiedad assetstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTATUS(String value) {
            this.assetstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad assetyear.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSETYEAR() {
            return assetyear;
        }

        /**
         * Define el valor de la propiedad assetyear.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSETYEAR(BigDecimal value) {
            this.assetyear = value;
        }

        /**
         * Obtiene el valor de la propiedad assetmake.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMAKE() {
            return assetmake;
        }

        /**
         * Define el valor de la propiedad assetmake.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMAKE(String value) {
            this.assetmake = value;
        }

        /**
         * Obtiene el valor de la propiedad assetmodel.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETMODEL() {
            return assetmodel;
        }

        /**
         * Define el valor de la propiedad assetmodel.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETMODEL(String value) {
            this.assetmodel = value;
        }

        /**
         * Obtiene el valor de la propiedad assetbody.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETBODY() {
            return assetbody;
        }

        /**
         * Define el valor de la propiedad assetbody.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETBODY(String value) {
            this.assetbody = value;
        }

        /**
         * Obtiene el valor de la propiedad identityno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIDENTITYNO() {
            return identityno;
        }

        /**
         * Define el valor de la propiedad identityno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIDENTITYNO(String value) {
            this.identityno = value;
        }

        /**
         * Obtiene el valor de la propiedad regno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNO() {
            return regno;
        }

        /**
         * Define el valor de la propiedad regno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNO(String value) {
            this.regno = value;
        }

        /**
         * Obtiene el valor de la propiedad address1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Define el valor de la propiedad address1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Obtiene el valor de la propiedad address2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Define el valor de la propiedad address2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
        }

        /**
         * Obtiene el valor de la propiedad address3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Define el valor de la propiedad address3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Obtiene el valor de la propiedad address4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Define el valor de la propiedad address4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "desc",
        "checked"
    })
    public static class Checklist {

        @XmlElement(name = "DESC", required = true)
        protected String desc;
        @XmlElement(name = "CHECKED")
        protected String checked;

        /**
         * Obtiene el valor de la propiedad desc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Define el valor de la propiedad desc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
        }

        /**
         * Obtiene el valor de la propiedad checked.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKED() {
            return checked;
        }

        /**
         * Define el valor de la propiedad checked.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKED(String value) {
            this.checked = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DEF_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXCHANGERATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHANGERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Chg-Sch" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Chg-Dtls" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "payeradd1DR",
        "payeradd2DR",
        "payeradd3DR",
        "payeradd4DR",
        "giromodecr",
        "giroservicecr",
        "gironumbercr",
        "payeraccnocr",
        "payerbankcdcr",
        "payerbrncr",
        "payeradd1CR",
        "payeradd2CR",
        "payeradd3CR",
        "payeradd4CR",
        "irrappl",
        "svcaccbrn",
        "extaccnocr",
        "extaccnamecr",
        "clgbankcdcr",
        "clgbrncdcr",
        "pccatcr",
        "extaccnodr",
        "extaccnamedr",
        "clgbankcddr",
        "clgbrncddr",
        "clgprodcddr",
        "sectorcddr",
        "fundduringinit",
        "fundduringroll",
        "compchgccy",
        "upldsourcedr",
        "upldsourcecr",
        "compname",
        "draccbrn",
        "craccbrn",
        "svcaccac",
        "giromodedr",
        "giroservicedr",
        "gironumberdr",
        "payeraccnodr",
        "payerbankcddr",
        "payerbrndr",
        "pccatdr",
        "cardno",
        "instrunocr",
        "routingnocr",
        "endpointcr",
        "clgprodcdcr",
        "sectorcdcr",
        "instrunodr",
        "routingnodr",
        "endpointdr",
        "settlchgccy",
        "cmptype",
        "maincomp",
        "splint",
        "splintamt",
        "penalbasiscomp",
        "capitalized",
        "drpaymode",
        "crpaymode",
        "effdt",
        "liquidationmode",
        "settlementseqnum",
        "defcharge",
        "crprodac",
        "drprodac",
        "exchangeratedr",
        "exchangerate",
        "chgSch",
        "chgDtls"
    })
    public static class ChgComp {

        @XmlElement(name = "PAYERADD1DR")
        protected String payeradd1DR;
        @XmlElement(name = "PAYERADD2DR")
        protected String payeradd2DR;
        @XmlElement(name = "PAYERADD3DR")
        protected String payeradd3DR;
        @XmlElement(name = "PAYERADD4DR")
        protected String payeradd4DR;
        @XmlElement(name = "GIROMODECR")
        protected String giromodecr;
        @XmlElement(name = "GIROSERVICECR")
        protected String giroservicecr;
        @XmlElement(name = "GIRONUMBERCR")
        protected String gironumbercr;
        @XmlElement(name = "PAYERACCNOCR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYERBANKCDCR")
        protected String payerbankcdcr;
        @XmlElement(name = "PAYERBRNCR")
        protected String payerbrncr;
        @XmlElement(name = "PAYERADD1CR")
        protected String payeradd1CR;
        @XmlElement(name = "PAYERADD2CR")
        protected String payeradd2CR;
        @XmlElement(name = "PAYERADD3CR")
        protected String payeradd3CR;
        @XmlElement(name = "PAYERADD4CR")
        protected String payeradd4CR;
        @XmlElement(name = "IRRAPPL")
        protected String irrappl;
        @XmlElement(name = "SVCACCBRN")
        protected String svcaccbrn;
        @XmlElement(name = "EXTACCNOCR")
        protected String extaccnocr;
        @XmlElement(name = "EXTACCNAMECR")
        protected String extaccnamecr;
        @XmlElement(name = "CLGBANKCDCR")
        protected String clgbankcdcr;
        @XmlElement(name = "CLGBRNCDCR")
        protected String clgbrncdcr;
        @XmlElement(name = "PCCATCR")
        protected String pccatcr;
        @XmlElement(name = "EXTACCNODR")
        protected String extaccnodr;
        @XmlElement(name = "EXTACCNAMEDR")
        protected String extaccnamedr;
        @XmlElement(name = "CLGBANKCDDR")
        protected String clgbankcddr;
        @XmlElement(name = "CLGBRNCDDR")
        protected String clgbrncddr;
        @XmlElement(name = "CLGPRODCDDR")
        protected String clgprodcddr;
        @XmlElement(name = "SECTORCDDR")
        protected String sectorcddr;
        @XmlElement(name = "FUNDDURINGINIT")
        protected String fundduringinit;
        @XmlElement(name = "FUNDDURINGROLL")
        protected String fundduringroll;
        @XmlElement(name = "COMPCHGCCY")
        protected String compchgccy;
        @XmlElement(name = "UPLDSOURCEDR")
        protected String upldsourcedr;
        @XmlElement(name = "UPLDSOURCECR")
        protected String upldsourcecr;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "SVCACCAC")
        protected String svcaccac;
        @XmlElement(name = "GIROMODEDR")
        protected String giromodedr;
        @XmlElement(name = "GIROSERVICEDR")
        protected String giroservicedr;
        @XmlElement(name = "GIRONUMBERDR")
        protected String gironumberdr;
        @XmlElement(name = "PAYERACCNODR")
        protected String payeraccnodr;
        @XmlElement(name = "PAYERBANKCDDR")
        protected String payerbankcddr;
        @XmlElement(name = "PAYERBRNDR")
        protected String payerbrndr;
        @XmlElement(name = "PCCATDR")
        protected String pccatdr;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "INSTRUNOCR")
        protected String instrunocr;
        @XmlElement(name = "ROUTINGNOCR")
        protected String routingnocr;
        @XmlElement(name = "ENDPOINTCR")
        protected String endpointcr;
        @XmlElement(name = "CLGPRODCDCR")
        protected String clgprodcdcr;
        @XmlElement(name = "SECTORCDCR")
        protected String sectorcdcr;
        @XmlElement(name = "INSTRUNODR")
        protected String instrunodr;
        @XmlElement(name = "ROUTINGNODR")
        protected String routingnodr;
        @XmlElement(name = "ENDPOINTDR")
        protected String endpointdr;
        @XmlElement(name = "SETTLCHGCCY")
        protected String settlchgccy;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCOMP")
        protected String maincomp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "DRPAYMODE")
        protected String drpaymode;
        @XmlElement(name = "CRPAYMODE")
        protected String crpaymode;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "LIQUIDATION_MODE")
        protected String liquidationmode;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "DEF_CHARGE")
        protected String defcharge;
        @XmlElement(name = "CRPRODAC")
        protected String crprodac;
        @XmlElement(name = "DRPRODAC")
        protected String drprodac;
        @XmlElement(name = "EXCHANGERATEDR")
        protected BigDecimal exchangeratedr;
        @XmlElement(name = "EXCHANGERATE")
        protected BigDecimal exchangerate;
        @XmlElement(name = "Chg-Sch")
        protected List<ReassignmentFullType.ChgComp.ChgSch> chgSch;
        @XmlElement(name = "Chg-Dtls")
        protected List<ReassignmentFullType.ChgComp.ChgDtls> chgDtls;

        /**
         * Obtiene el valor de la propiedad payeradd1DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD1DR() {
            return payeradd1DR;
        }

        /**
         * Define el valor de la propiedad payeradd1DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD1DR(String value) {
            this.payeradd1DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd2DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD2DR() {
            return payeradd2DR;
        }

        /**
         * Define el valor de la propiedad payeradd2DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD2DR(String value) {
            this.payeradd2DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd3DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD3DR() {
            return payeradd3DR;
        }

        /**
         * Define el valor de la propiedad payeradd3DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD3DR(String value) {
            this.payeradd3DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd4DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD4DR() {
            return payeradd4DR;
        }

        /**
         * Define el valor de la propiedad payeradd4DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD4DR(String value) {
            this.payeradd4DR = value;
        }

        /**
         * Obtiene el valor de la propiedad giromodecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODECR() {
            return giromodecr;
        }

        /**
         * Define el valor de la propiedad giromodecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODECR(String value) {
            this.giromodecr = value;
        }

        /**
         * Obtiene el valor de la propiedad giroservicecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICECR() {
            return giroservicecr;
        }

        /**
         * Define el valor de la propiedad giroservicecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICECR(String value) {
            this.giroservicecr = value;
        }

        /**
         * Obtiene el valor de la propiedad gironumbercr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERCR() {
            return gironumbercr;
        }

        /**
         * Define el valor de la propiedad gironumbercr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERCR(String value) {
            this.gironumbercr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraccnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNOCR() {
            return payeraccnocr;
        }

        /**
         * Define el valor de la propiedad payeraccnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNOCR(String value) {
            this.payeraccnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbankcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDCR() {
            return payerbankcdcr;
        }

        /**
         * Define el valor de la propiedad payerbankcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDCR(String value) {
            this.payerbankcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbrncr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRNCR() {
            return payerbrncr;
        }

        /**
         * Define el valor de la propiedad payerbrncr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRNCR(String value) {
            this.payerbrncr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd1CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD1CR() {
            return payeradd1CR;
        }

        /**
         * Define el valor de la propiedad payeradd1CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD1CR(String value) {
            this.payeradd1CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd2CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD2CR() {
            return payeradd2CR;
        }

        /**
         * Define el valor de la propiedad payeradd2CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD2CR(String value) {
            this.payeradd2CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd3CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD3CR() {
            return payeradd3CR;
        }

        /**
         * Define el valor de la propiedad payeradd3CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD3CR(String value) {
            this.payeradd3CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd4CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD4CR() {
            return payeradd4CR;
        }

        /**
         * Define el valor de la propiedad payeradd4CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD4CR(String value) {
            this.payeradd4CR = value;
        }

        /**
         * Obtiene el valor de la propiedad irrappl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRAPPL() {
            return irrappl;
        }

        /**
         * Define el valor de la propiedad irrappl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRAPPL(String value) {
            this.irrappl = value;
        }

        /**
         * Obtiene el valor de la propiedad svcaccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSVCACCBRN() {
            return svcaccbrn;
        }

        /**
         * Define el valor de la propiedad svcaccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSVCACCBRN(String value) {
            this.svcaccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNOCR() {
            return extaccnocr;
        }

        /**
         * Define el valor de la propiedad extaccnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNOCR(String value) {
            this.extaccnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnamecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMECR() {
            return extaccnamecr;
        }

        /**
         * Define el valor de la propiedad extaccnamecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMECR(String value) {
            this.extaccnamecr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbankcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDCR() {
            return clgbankcdcr;
        }

        /**
         * Define el valor de la propiedad clgbankcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDCR(String value) {
            this.clgbankcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrncdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDCR() {
            return clgbrncdcr;
        }

        /**
         * Define el valor de la propiedad clgbrncdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDCR(String value) {
            this.clgbrncdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad pccatcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATCR() {
            return pccatcr;
        }

        /**
         * Define el valor de la propiedad pccatcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATCR(String value) {
            this.pccatcr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNODR() {
            return extaccnodr;
        }

        /**
         * Define el valor de la propiedad extaccnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNODR(String value) {
            this.extaccnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnamedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMEDR() {
            return extaccnamedr;
        }

        /**
         * Define el valor de la propiedad extaccnamedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMEDR(String value) {
            this.extaccnamedr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbankcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDDR() {
            return clgbankcddr;
        }

        /**
         * Define el valor de la propiedad clgbankcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDDR(String value) {
            this.clgbankcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrncddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDDR() {
            return clgbrncddr;
        }

        /**
         * Define el valor de la propiedad clgbrncddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDDR(String value) {
            this.clgbrncddr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgprodcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCDDR() {
            return clgprodcddr;
        }

        /**
         * Define el valor de la propiedad clgprodcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCDDR(String value) {
            this.clgprodcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDDR() {
            return sectorcddr;
        }

        /**
         * Define el valor de la propiedad sectorcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDDR(String value) {
            this.sectorcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad fundduringinit.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGINIT() {
            return fundduringinit;
        }

        /**
         * Define el valor de la propiedad fundduringinit.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGINIT(String value) {
            this.fundduringinit = value;
        }

        /**
         * Obtiene el valor de la propiedad fundduringroll.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGROLL() {
            return fundduringroll;
        }

        /**
         * Define el valor de la propiedad fundduringroll.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGROLL(String value) {
            this.fundduringroll = value;
        }

        /**
         * Obtiene el valor de la propiedad compchgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCHGCCY() {
            return compchgccy;
        }

        /**
         * Define el valor de la propiedad compchgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCHGCCY(String value) {
            this.compchgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad upldsourcedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCEDR() {
            return upldsourcedr;
        }

        /**
         * Define el valor de la propiedad upldsourcedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCEDR(String value) {
            this.upldsourcedr = value;
        }

        /**
         * Obtiene el valor de la propiedad upldsourcecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCECR() {
            return upldsourcecr;
        }

        /**
         * Define el valor de la propiedad upldsourcecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCECR(String value) {
            this.upldsourcecr = value;
        }

        /**
         * Obtiene el valor de la propiedad compname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Define el valor de la propiedad compname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Obtiene el valor de la propiedad draccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRACCBRN() {
            return draccbrn;
        }

        /**
         * Define el valor de la propiedad draccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRACCBRN(String value) {
            this.draccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad craccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRACCBRN() {
            return craccbrn;
        }

        /**
         * Define el valor de la propiedad craccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRACCBRN(String value) {
            this.craccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad svcaccac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSVCACCAC() {
            return svcaccac;
        }

        /**
         * Define el valor de la propiedad svcaccac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSVCACCAC(String value) {
            this.svcaccac = value;
        }

        /**
         * Obtiene el valor de la propiedad giromodedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODEDR() {
            return giromodedr;
        }

        /**
         * Define el valor de la propiedad giromodedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODEDR(String value) {
            this.giromodedr = value;
        }

        /**
         * Obtiene el valor de la propiedad giroservicedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICEDR() {
            return giroservicedr;
        }

        /**
         * Define el valor de la propiedad giroservicedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICEDR(String value) {
            this.giroservicedr = value;
        }

        /**
         * Obtiene el valor de la propiedad gironumberdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERDR() {
            return gironumberdr;
        }

        /**
         * Define el valor de la propiedad gironumberdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERDR(String value) {
            this.gironumberdr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraccnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNODR() {
            return payeraccnodr;
        }

        /**
         * Define el valor de la propiedad payeraccnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNODR(String value) {
            this.payeraccnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbankcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDDR() {
            return payerbankcddr;
        }

        /**
         * Define el valor de la propiedad payerbankcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDDR(String value) {
            this.payerbankcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbrndr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRNDR() {
            return payerbrndr;
        }

        /**
         * Define el valor de la propiedad payerbrndr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRNDR(String value) {
            this.payerbrndr = value;
        }

        /**
         * Obtiene el valor de la propiedad pccatdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATDR() {
            return pccatdr;
        }

        /**
         * Define el valor de la propiedad pccatdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATDR(String value) {
            this.pccatdr = value;
        }

        /**
         * Obtiene el valor de la propiedad cardno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Define el valor de la propiedad cardno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Obtiene el valor de la propiedad instrunocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNOCR() {
            return instrunocr;
        }

        /**
         * Define el valor de la propiedad instrunocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNOCR(String value) {
            this.instrunocr = value;
        }

        /**
         * Obtiene el valor de la propiedad routingnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNOCR() {
            return routingnocr;
        }

        /**
         * Define el valor de la propiedad routingnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNOCR(String value) {
            this.routingnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad endpointcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTCR() {
            return endpointcr;
        }

        /**
         * Define el valor de la propiedad endpointcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTCR(String value) {
            this.endpointcr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgprodcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCDCR() {
            return clgprodcdcr;
        }

        /**
         * Define el valor de la propiedad clgprodcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCDCR(String value) {
            this.clgprodcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDCR() {
            return sectorcdcr;
        }

        /**
         * Define el valor de la propiedad sectorcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDCR(String value) {
            this.sectorcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad instrunodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNODR() {
            return instrunodr;
        }

        /**
         * Define el valor de la propiedad instrunodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNODR(String value) {
            this.instrunodr = value;
        }

        /**
         * Obtiene el valor de la propiedad routingnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNODR() {
            return routingnodr;
        }

        /**
         * Define el valor de la propiedad routingnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNODR(String value) {
            this.routingnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad endpointdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTDR() {
            return endpointdr;
        }

        /**
         * Define el valor de la propiedad endpointdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTDR(String value) {
            this.endpointdr = value;
        }

        /**
         * Obtiene el valor de la propiedad settlchgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLCHGCCY() {
            return settlchgccy;
        }

        /**
         * Define el valor de la propiedad settlchgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLCHGCCY(String value) {
            this.settlchgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad cmptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPTYPE() {
            return cmptype;
        }

        /**
         * Define el valor de la propiedad cmptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPTYPE(String value) {
            this.cmptype = value;
        }

        /**
         * Obtiene el valor de la propiedad maincomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMP() {
            return maincomp;
        }

        /**
         * Define el valor de la propiedad maincomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMP(String value) {
            this.maincomp = value;
        }

        /**
         * Obtiene el valor de la propiedad splint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINT() {
            return splint;
        }

        /**
         * Define el valor de la propiedad splint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINT(String value) {
            this.splint = value;
        }

        /**
         * Obtiene el valor de la propiedad splintamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLINTAMT() {
            return splintamt;
        }

        /**
         * Define el valor de la propiedad splintamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLINTAMT(BigDecimal value) {
            this.splintamt = value;
        }

        /**
         * Obtiene el valor de la propiedad penalbasiscomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALBASISCOMP() {
            return penalbasiscomp;
        }

        /**
         * Define el valor de la propiedad penalbasiscomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALBASISCOMP(String value) {
            this.penalbasiscomp = value;
        }

        /**
         * Obtiene el valor de la propiedad capitalized.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCAPITALIZED() {
            return capitalized;
        }

        /**
         * Define el valor de la propiedad capitalized.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCAPITALIZED(String value) {
            this.capitalized = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMODE() {
            return drpaymode;
        }

        /**
         * Define el valor de la propiedad drpaymode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMODE(String value) {
            this.drpaymode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMODE() {
            return crpaymode;
        }

        /**
         * Define el valor de la propiedad crpaymode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMODE(String value) {
            this.crpaymode = value;
        }

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

        /**
         * Obtiene el valor de la propiedad liquidationmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQUIDATIONMODE() {
            return liquidationmode;
        }

        /**
         * Define el valor de la propiedad liquidationmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQUIDATIONMODE(String value) {
            this.liquidationmode = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigDecimal value) {
            this.settlementseqnum = value;
        }

        /**
         * Obtiene el valor de la propiedad defcharge.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEFCHARGE() {
            return defcharge;
        }

        /**
         * Define el valor de la propiedad defcharge.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEFCHARGE(String value) {
            this.defcharge = value;
        }

        /**
         * Obtiene el valor de la propiedad crprodac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRODAC() {
            return crprodac;
        }

        /**
         * Define el valor de la propiedad crprodac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRODAC(String value) {
            this.crprodac = value;
        }

        /**
         * Obtiene el valor de la propiedad drprodac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRODAC() {
            return drprodac;
        }

        /**
         * Define el valor de la propiedad drprodac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRODAC(String value) {
            this.drprodac = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangeratedr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATEDR() {
            return exchangeratedr;
        }

        /**
         * Define el valor de la propiedad exchangeratedr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATEDR(BigDecimal value) {
            this.exchangeratedr = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangerate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATE() {
            return exchangerate;
        }

        /**
         * Define el valor de la propiedad exchangerate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATE(BigDecimal value) {
            this.exchangerate = value;
        }

        /**
         * Gets the value of the chgSch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the chgSch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChgSch().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.ChgComp.ChgSch }
         * 
         * 
         * @return
         *     The value of the chgSch property.
         */
        public List<ReassignmentFullType.ChgComp.ChgSch> getChgSch() {
            if (chgSch == null) {
                chgSch = new ArrayList<>();
            }
            return this.chgSch;
        }

        /**
         * Gets the value of the chgDtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the chgDtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChgDtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.ChgComp.ChgDtls }
         * 
         * 
         * @return
         *     The value of the chgDtls property.
         */
        public List<ReassignmentFullType.ChgComp.ChgDtls> getChgDtls() {
            if (chgDtls == null) {
                chgDtls = new ArrayList<>();
            }
            return this.chgDtls;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "compname",
            "schduedt",
            "amtdue",
            "amtsettl",
            "waiverflg",
            "eventcd",
            "recordrowid"
        })
        public static class ChgDtls {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHDUEDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "EVENTCD", required = true)
            protected String eventcd;
            @XmlElement(name = "RECORDROWID")
            protected String recordrowid;

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad schduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHDUEDT() {
                return schduedt;
            }

            /**
             * Define el valor de la propiedad schduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHDUEDT(XMLGregorianCalendar value) {
                this.schduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Define el valor de la propiedad amtsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Define el valor de la propiedad waiverflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Obtiene el valor de la propiedad eventcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVENTCD() {
                return eventcd;
            }

            /**
             * Define el valor de la propiedad eventcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVENTCD(String value) {
                this.eventcd = value;
            }

            /**
             * Obtiene el valor de la propiedad recordrowid.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRECORDROWID() {
                return recordrowid;
            }

            /**
             * Define el valor de la propiedad recordrowid.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRECORDROWID(String value) {
                this.recordrowid = value;
            }

        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "duedate",
            "amtdue",
            "amtwaived",
            "formulaname",
            "schtype",
            "schstdate",
            "gracedays",
            "orgamt",
            "adjamt",
            "amtsettled",
            "amtoverdue",
            "accramt",
            "lcyequi",
            "dlyavgamt",
            "emiamt",
            "schflag",
            "waiver",
            "schlinkage",
            "capitalized",
            "processno",
            "amtreadjust",
            "adjsettled",
            "schstat",
            "accgl",
            "lastpmtvaldt",
            "retrystdt",
            "moraint",
            "schno",
            "writeoffamt",
            "readjsettled",
            "lastreadjrate",
            "suspamtdue",
            "suspamtsettled",
            "suspamtccy",
            "suspreadamt",
            "suspreadsettled",
            "lastsuspxrate",
            "irrapplicable",
            "listdays",
            "listavgamt"
        })
        public static class ChgSch {

            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "FORMULANAME")
            protected String formulaname;
            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "SCHSTDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdate;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "ORGAMT")
            protected BigDecimal orgamt;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "AMTSETTLED")
            protected BigDecimal amtsettled;
            @XmlElement(name = "AMTOVERDUE")
            protected BigDecimal amtoverdue;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "LCYEQUI")
            protected BigDecimal lcyequi;
            @XmlElement(name = "DLYAVGAMT")
            protected BigDecimal dlyavgamt;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "WAIVER")
            protected String waiver;
            @XmlElement(name = "SCHLINKAGE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlinkage;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PROCESSNO")
            protected BigDecimal processno;
            @XmlElement(name = "AMTREADJUST")
            protected BigDecimal amtreadjust;
            @XmlElement(name = "ADJSETTLED")
            protected BigDecimal adjsettled;
            @XmlElement(name = "SCHSTAT")
            protected String schstat;
            @XmlElement(name = "ACCGL")
            protected String accgl;
            @XmlElement(name = "LASTPMTVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastpmtvaldt;
            @XmlElement(name = "RETRYSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar retrystdt;
            @XmlElement(name = "MORAINT")
            protected BigDecimal moraint;
            @XmlElement(name = "SCHNO")
            protected BigDecimal schno;
            @XmlElement(name = "WRITEOFFAMT")
            protected BigDecimal writeoffamt;
            @XmlElement(name = "READJSETTLED")
            protected BigDecimal readjsettled;
            @XmlElement(name = "LASTREADJRATE")
            protected BigDecimal lastreadjrate;
            @XmlElement(name = "SUSPAMTDUE")
            protected BigDecimal suspamtdue;
            @XmlElement(name = "SUSPAMTSETTLED")
            protected BigDecimal suspamtsettled;
            @XmlElement(name = "SUSPAMTCCY")
            protected BigDecimal suspamtccy;
            @XmlElement(name = "SUSPREADAMT")
            protected BigDecimal suspreadamt;
            @XmlElement(name = "SUSPREADSETTLED")
            protected BigDecimal suspreadsettled;
            @XmlElement(name = "LASTSUSPXRATE")
            protected BigDecimal lastsuspxrate;
            @XmlElement(name = "IRRAPPLICABLE")
            protected String irrapplicable;
            @XmlElement(name = "LISTDAYS")
            protected String listdays;
            @XmlElement(name = "LISTAVGAMT")
            protected String listavgamt;

            /**
             * Obtiene el valor de la propiedad duedate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDATE() {
                return duedate;
            }

            /**
             * Define el valor de la propiedad duedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDATE(XMLGregorianCalendar value) {
                this.duedate = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtwaived.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTWAIVED() {
                return amtwaived;
            }

            /**
             * Define el valor de la propiedad amtwaived.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTWAIVED(BigDecimal value) {
                this.amtwaived = value;
            }

            /**
             * Obtiene el valor de la propiedad formulaname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULANAME() {
                return formulaname;
            }

            /**
             * Define el valor de la propiedad formulaname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULANAME(String value) {
                this.formulaname = value;
            }

            /**
             * Obtiene el valor de la propiedad schtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHTYPE() {
                return schtype;
            }

            /**
             * Define el valor de la propiedad schtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHTYPE(String value) {
                this.schtype = value;
            }

            /**
             * Obtiene el valor de la propiedad schstdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDATE() {
                return schstdate;
            }

            /**
             * Define el valor de la propiedad schstdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDATE(XMLGregorianCalendar value) {
                this.schstdate = value;
            }

            /**
             * Obtiene el valor de la propiedad gracedays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Define el valor de la propiedad gracedays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
            }

            /**
             * Obtiene el valor de la propiedad orgamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORGAMT() {
                return orgamt;
            }

            /**
             * Define el valor de la propiedad orgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORGAMT(BigDecimal value) {
                this.orgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad adjamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Define el valor de la propiedad adjamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTLED() {
                return amtsettled;
            }

            /**
             * Define el valor de la propiedad amtsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTLED(BigDecimal value) {
                this.amtsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad amtoverdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVERDUE() {
                return amtoverdue;
            }

            /**
             * Define el valor de la propiedad amtoverdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVERDUE(BigDecimal value) {
                this.amtoverdue = value;
            }

            /**
             * Obtiene el valor de la propiedad accramt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRAMT() {
                return accramt;
            }

            /**
             * Define el valor de la propiedad accramt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRAMT(BigDecimal value) {
                this.accramt = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyequi.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUI() {
                return lcyequi;
            }

            /**
             * Define el valor de la propiedad lcyequi.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUI(BigDecimal value) {
                this.lcyequi = value;
            }

            /**
             * Obtiene el valor de la propiedad dlyavgamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDLYAVGAMT() {
                return dlyavgamt;
            }

            /**
             * Define el valor de la propiedad dlyavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDLYAVGAMT(BigDecimal value) {
                this.dlyavgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
            }

            /**
             * Obtiene el valor de la propiedad schflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLAG() {
                return schflag;
            }

            /**
             * Define el valor de la propiedad schflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLAG(String value) {
                this.schflag = value;
            }

            /**
             * Obtiene el valor de la propiedad waiver.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVER() {
                return waiver;
            }

            /**
             * Define el valor de la propiedad waiver.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVER(String value) {
                this.waiver = value;
            }

            /**
             * Obtiene el valor de la propiedad schlinkage.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINKAGE() {
                return schlinkage;
            }

            /**
             * Define el valor de la propiedad schlinkage.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINKAGE(XMLGregorianCalendar value) {
                this.schlinkage = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad processno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPROCESSNO() {
                return processno;
            }

            /**
             * Define el valor de la propiedad processno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPROCESSNO(BigDecimal value) {
                this.processno = value;
            }

            /**
             * Obtiene el valor de la propiedad amtreadjust.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJUST() {
                return amtreadjust;
            }

            /**
             * Define el valor de la propiedad amtreadjust.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJUST(BigDecimal value) {
                this.amtreadjust = value;
            }

            /**
             * Obtiene el valor de la propiedad adjsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJSETTLED() {
                return adjsettled;
            }

            /**
             * Define el valor de la propiedad adjsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJSETTLED(BigDecimal value) {
                this.adjsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad schstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTAT() {
                return schstat;
            }

            /**
             * Define el valor de la propiedad schstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTAT(String value) {
                this.schstat = value;
            }

            /**
             * Obtiene el valor de la propiedad accgl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCGL() {
                return accgl;
            }

            /**
             * Define el valor de la propiedad accgl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCGL(String value) {
                this.accgl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastpmtvaldt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTPMTVALDT() {
                return lastpmtvaldt;
            }

            /**
             * Define el valor de la propiedad lastpmtvaldt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTPMTVALDT(XMLGregorianCalendar value) {
                this.lastpmtvaldt = value;
            }

            /**
             * Obtiene el valor de la propiedad retrystdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getRETRYSTDT() {
                return retrystdt;
            }

            /**
             * Define el valor de la propiedad retrystdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setRETRYSTDT(XMLGregorianCalendar value) {
                this.retrystdt = value;
            }

            /**
             * Obtiene el valor de la propiedad moraint.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMORAINT() {
                return moraint;
            }

            /**
             * Define el valor de la propiedad moraint.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMORAINT(BigDecimal value) {
                this.moraint = value;
            }

            /**
             * Obtiene el valor de la propiedad schno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Define el valor de la propiedad schno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
            }

            /**
             * Obtiene el valor de la propiedad writeoffamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getWRITEOFFAMT() {
                return writeoffamt;
            }

            /**
             * Define el valor de la propiedad writeoffamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setWRITEOFFAMT(BigDecimal value) {
                this.writeoffamt = value;
            }

            /**
             * Obtiene el valor de la propiedad readjsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREADJSETTLED() {
                return readjsettled;
            }

            /**
             * Define el valor de la propiedad readjsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREADJSETTLED(BigDecimal value) {
                this.readjsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad lastreadjrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTREADJRATE() {
                return lastreadjrate;
            }

            /**
             * Define el valor de la propiedad lastreadjrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTREADJRATE(BigDecimal value) {
                this.lastreadjrate = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTDUE() {
                return suspamtdue;
            }

            /**
             * Define el valor de la propiedad suspamtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTDUE(BigDecimal value) {
                this.suspamtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTSETTLED() {
                return suspamtsettled;
            }

            /**
             * Define el valor de la propiedad suspamtsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTSETTLED(BigDecimal value) {
                this.suspamtsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtccy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTCCY() {
                return suspamtccy;
            }

            /**
             * Define el valor de la propiedad suspamtccy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTCCY(BigDecimal value) {
                this.suspamtccy = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADAMT() {
                return suspreadamt;
            }

            /**
             * Define el valor de la propiedad suspreadamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADAMT(BigDecimal value) {
                this.suspreadamt = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADSETTLED() {
                return suspreadsettled;
            }

            /**
             * Define el valor de la propiedad suspreadsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADSETTLED(BigDecimal value) {
                this.suspreadsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad lastsuspxrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTSUSPXRATE() {
                return lastsuspxrate;
            }

            /**
             * Define el valor de la propiedad lastsuspxrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTSUSPXRATE(BigDecimal value) {
                this.lastsuspxrate = value;
            }

            /**
             * Obtiene el valor de la propiedad irrapplicable.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getIRRAPPLICABLE() {
                return irrapplicable;
            }

            /**
             * Define el valor de la propiedad irrapplicable.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setIRRAPPLICABLE(String value) {
                this.irrapplicable = value;
            }

            /**
             * Obtiene el valor de la propiedad listdays.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTDAYS() {
                return listdays;
            }

            /**
             * Define el valor de la propiedad listdays.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTDAYS(String value) {
                this.listdays = value;
            }

            /**
             * Obtiene el valor de la propiedad listavgamt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTAVGAMT() {
                return listavgamt;
            }

            /**
             * Define el valor de la propiedad listavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTAVGAMT(String value) {
                this.listavgamt = value;
            }

        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accountnumber",
        "branchcode",
        "frequency",
        "startdate",
        "frequencyunit"
    })
    public static class CltbsAccountStatement {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "FREQUENCY")
        protected String frequency;
        @XmlElement(name = "START_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar startdate;
        @XmlElement(name = "FREQUENCYUNIT")
        protected BigDecimal frequencyunit;

        /**
         * Obtiene el valor de la propiedad accountnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNTNUMBER() {
            return accountnumber;
        }

        /**
         * Define el valor de la propiedad accountnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNTNUMBER(String value) {
            this.accountnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad branchcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANCHCODE() {
            return branchcode;
        }

        /**
         * Define el valor de la propiedad branchcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANCHCODE(String value) {
            this.branchcode = value;
        }

        /**
         * Obtiene el valor de la propiedad frequency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQUENCY() {
            return frequency;
        }

        /**
         * Define el valor de la propiedad frequency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQUENCY(String value) {
            this.frequency = value;
        }

        /**
         * Obtiene el valor de la propiedad startdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTARTDATE() {
            return startdate;
        }

        /**
         * Define el valor de la propiedad startdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTARTDATE(XMLGregorianCalendar value) {
            this.startdate = value;
        }

        /**
         * Obtiene el valor de la propiedad frequencyunit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQUENCYUNIT() {
            return frequencyunit;
        }

        /**
         * Define el valor de la propiedad frequencyunit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQUENCYUNIT(BigDecimal value) {
            this.frequencyunit = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "fieldchar1",
        "fieldname",
        "description"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "FIELD_NAME")
        protected String fieldname;
        @XmlElement(name = "DESCRIPTION")
        protected String description;

        /**
         * Obtiene el valor de la propiedad fieldchar1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR1() {
            return fieldchar1;
        }

        /**
         * Define el valor de la propiedad fieldchar1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR1(String value) {
            this.fieldchar1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDNAME() {
            return fieldname;
        }

        /**
         * Define el valor de la propiedad fieldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDNAME(String value) {
            this.fieldname = value;
        }

        /**
         * Obtiene el valor de la propiedad description.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCRIPTION() {
            return description;
        }

        /**
         * Define el valor de la propiedad description.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCRIPTION(String value) {
            this.description = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "fielddate1",
        "lblfielddate"
    })
    public static class ClvwsAccountUdfDate {

        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "LBL_FIELD_DATE")
        protected String lblfielddate;

        /**
         * Obtiene el valor de la propiedad fielddate1.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE1() {
            return fielddate1;
        }

        /**
         * Define el valor de la propiedad fielddate1.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE1(XMLGregorianCalendar value) {
            this.fielddate1 = value;
        }

        /**
         * Obtiene el valor de la propiedad lblfielddate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDDATE() {
            return lblfielddate;
        }

        /**
         * Define el valor de la propiedad lblfielddate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDDATE(String value) {
            this.lblfielddate = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "fieldvalue",
        "lblfieldnum"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_VALUE")
        protected BigDecimal fieldvalue;
        @XmlElement(name = "LBL_FIELD_NUM")
        protected String lblfieldnum;

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDVALUE(BigDecimal value) {
            this.fieldvalue = value;
        }

        /**
         * Obtiene el valor de la propiedad lblfieldnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDNUM() {
            return lblfieldnum;
        }

        /**
         * Define el valor de la propiedad lblfieldnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDNUM(String value) {
            this.lblfieldnum = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKED_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OVERALL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="HAIRCUT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKED_PER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UTILIZATION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UTIL_AMT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COLLCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMMITMENTPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STATUS_NEW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TAKENOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABILITY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accountnumber",
        "branchcode",
        "linkagetype",
        "linkedrefno",
        "description",
        "branch",
        "ccy",
        "overallamount",
        "haircut",
        "limitamt",
        "linkedamount",
        "linkedper",
        "utilizationno",
        "utilamt1",
        "collcat",
        "commitmentprod",
        "statusnew",
        "takenover",
        "liabilityno"
    })
    public static class CollLinkages {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKED_REF_NO")
        protected String linkedrefno;
        @XmlElement(name = "DESCRIPTION")
        protected String description;
        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "OVERALL_AMOUNT")
        protected BigDecimal overallamount;
        @XmlElement(name = "HAIRCUT")
        protected String haircut;
        @XmlElement(name = "LIMITAMT")
        protected BigDecimal limitamt;
        @XmlElement(name = "LINKED_AMOUNT")
        protected BigDecimal linkedamount;
        @XmlElement(name = "LINKED_PER")
        protected BigDecimal linkedper;
        @XmlElement(name = "UTILIZATION_NO")
        protected BigDecimal utilizationno;
        @XmlElement(name = "UTIL_AMT1")
        protected BigDecimal utilamt1;
        @XmlElement(name = "COLLCAT")
        protected String collcat;
        @XmlElement(name = "COMMITMENTPROD")
        protected String commitmentprod;
        @XmlElement(name = "STATUS_NEW")
        protected String statusnew;
        @XmlElement(name = "TAKENOVER")
        protected String takenover;
        @XmlElement(name = "LIABILITY_NO")
        protected String liabilityno;

        /**
         * Obtiene el valor de la propiedad accountnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNTNUMBER() {
            return accountnumber;
        }

        /**
         * Define el valor de la propiedad accountnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNTNUMBER(String value) {
            this.accountnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad branchcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANCHCODE() {
            return branchcode;
        }

        /**
         * Define el valor de la propiedad branchcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANCHCODE(String value) {
            this.branchcode = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYPE() {
            return linkagetype;
        }

        /**
         * Define el valor de la propiedad linkagetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYPE(String value) {
            this.linkagetype = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFNO() {
            return linkedrefno;
        }

        /**
         * Define el valor de la propiedad linkedrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFNO(String value) {
            this.linkedrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad description.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCRIPTION() {
            return description;
        }

        /**
         * Define el valor de la propiedad description.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCRIPTION(String value) {
            this.description = value;
        }

        /**
         * Obtiene el valor de la propiedad branch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANCH() {
            return branch;
        }

        /**
         * Define el valor de la propiedad branch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANCH(String value) {
            this.branch = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad overallamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERALLAMOUNT() {
            return overallamount;
        }

        /**
         * Define el valor de la propiedad overallamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERALLAMOUNT(BigDecimal value) {
            this.overallamount = value;
        }

        /**
         * Obtiene el valor de la propiedad haircut.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHAIRCUT() {
            return haircut;
        }

        /**
         * Define el valor de la propiedad haircut.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHAIRCUT(String value) {
            this.haircut = value;
        }

        /**
         * Obtiene el valor de la propiedad limitamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIMITAMT() {
            return limitamt;
        }

        /**
         * Define el valor de la propiedad limitamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIMITAMT(BigDecimal value) {
            this.limitamt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMOUNT() {
            return linkedamount;
        }

        /**
         * Define el valor de la propiedad linkedamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMOUNT(BigDecimal value) {
            this.linkedamount = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedper.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDPER() {
            return linkedper;
        }

        /**
         * Define el valor de la propiedad linkedper.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDPER(BigDecimal value) {
            this.linkedper = value;
        }

        /**
         * Obtiene el valor de la propiedad utilizationno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUTILIZATIONNO() {
            return utilizationno;
        }

        /**
         * Define el valor de la propiedad utilizationno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUTILIZATIONNO(BigDecimal value) {
            this.utilizationno = value;
        }

        /**
         * Obtiene el valor de la propiedad utilamt1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUTILAMT1() {
            return utilamt1;
        }

        /**
         * Define el valor de la propiedad utilamt1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUTILAMT1(BigDecimal value) {
            this.utilamt1 = value;
        }

        /**
         * Obtiene el valor de la propiedad collcat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLLCAT() {
            return collcat;
        }

        /**
         * Define el valor de la propiedad collcat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLLCAT(String value) {
            this.collcat = value;
        }

        /**
         * Obtiene el valor de la propiedad commitmentprod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMITMENTPROD() {
            return commitmentprod;
        }

        /**
         * Define el valor de la propiedad commitmentprod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMITMENTPROD(String value) {
            this.commitmentprod = value;
        }

        /**
         * Obtiene el valor de la propiedad statusnew.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUSNEW() {
            return statusnew;
        }

        /**
         * Define el valor de la propiedad statusnew.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUSNEW(String value) {
            this.statusnew = value;
        }

        /**
         * Obtiene el valor de la propiedad takenover.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTAKENOVER() {
            return takenover;
        }

        /**
         * Define el valor de la propiedad takenover.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTAKENOVER(String value) {
            this.takenover = value;
        }

        /**
         * Obtiene el valor de la propiedad liabilityno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABILITYNO() {
            return liabilityno;
        }

        /**
         * Define el valor de la propiedad liabilityno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABILITYNO(String value) {
            this.liabilityno = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="Takeovrdet" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COLLATERAL_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMOUNT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="TAK_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DT_OF_TKOVR" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACCNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT_SEQUENCE_NUMBER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "takeovrdet"
    })
    public static class CollLinkagesA {

        @XmlElement(name = "Takeovrdet")
        protected List<ReassignmentFullType.CollLinkagesA.Takeovrdet> takeovrdet;

        /**
         * Gets the value of the takeovrdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the takeovrdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getTakeovrdet().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.CollLinkagesA.Takeovrdet }
         * 
         * 
         * @return
         *     The value of the takeovrdet property.
         */
        public List<ReassignmentFullType.CollLinkagesA.Takeovrdet> getTakeovrdet() {
            if (takeovrdet == null) {
                takeovrdet = new ArrayList<>();
            }
            return this.takeovrdet;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COLLATERAL_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMOUNT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="TAK_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DT_OF_TKOVR" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACCNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT_SEQUENCE_NUMBER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "branchcode",
            "collateralcode",
            "amountsettled",
            "takref",
            "dtoftkovr",
            "accnum",
            "eventsequencenumber"
        })
        public static class Takeovrdet {

            @XmlElement(name = "BRANCH_CODE")
            protected String branchcode;
            @XmlElement(name = "COLLATERAL_CODE")
            protected String collateralcode;
            @XmlElement(name = "AMOUNT_SETTLED")
            protected BigDecimal amountsettled;
            @XmlElement(name = "TAK_REF")
            protected String takref;
            @XmlElement(name = "DT_OF_TKOVR")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar dtoftkovr;
            @XmlElement(name = "ACCNUM")
            protected String accnum;
            @XmlElement(name = "EVENT_SEQUENCE_NUMBER")
            protected BigDecimal eventsequencenumber;

            /**
             * Obtiene el valor de la propiedad branchcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRANCHCODE() {
                return branchcode;
            }

            /**
             * Define el valor de la propiedad branchcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRANCHCODE(String value) {
                this.branchcode = value;
            }

            /**
             * Obtiene el valor de la propiedad collateralcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOLLATERALCODE() {
                return collateralcode;
            }

            /**
             * Define el valor de la propiedad collateralcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOLLATERALCODE(String value) {
                this.collateralcode = value;
            }

            /**
             * Obtiene el valor de la propiedad amountsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMOUNTSETTLED() {
                return amountsettled;
            }

            /**
             * Define el valor de la propiedad amountsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMOUNTSETTLED(BigDecimal value) {
                this.amountsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad takref.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTAKREF() {
                return takref;
            }

            /**
             * Define el valor de la propiedad takref.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTAKREF(String value) {
                this.takref = value;
            }

            /**
             * Obtiene el valor de la propiedad dtoftkovr.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDTOFTKOVR() {
                return dtoftkovr;
            }

            /**
             * Define el valor de la propiedad dtoftkovr.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDTOFTKOVR(XMLGregorianCalendar value) {
                this.dtoftkovr = value;
            }

            /**
             * Obtiene el valor de la propiedad accnum.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCNUM() {
                return accnum;
            }

            /**
             * Define el valor de la propiedad accnum.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCNUM(String value) {
                this.accnum = value;
            }

            /**
             * Obtiene el valor de la propiedad eventsequencenumber.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVENTSEQUENCENUMBER() {
                return eventsequencenumber;
            }

            /**
             * Define el valor de la propiedad eventsequencenumber.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVENTSEQUENCENUMBER(BigDecimal value) {
                this.eventsequencenumber = value;
            }

        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROMODECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROSERVICECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRONUMBERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNAMECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBANKCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRNCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACCNAMEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRNCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRDCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDDURINGINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDDURINGROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPLDSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPLDSOURCECR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SVCACCAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROMODEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIROSERVICEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRONUMBERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERACCNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBANKCDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPOINTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORCDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPOINTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXCHANGERATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATEDRATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATIONREFNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORGEXCHRATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHANGERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATEDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATIONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXP_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Comp-Sch" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Acc-Sch-Cmp" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Disbursals" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="TOT_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CUR_DISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="Cltbs-Split-Sttl-Detail" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="UI_SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Revisions" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="APPLIEDFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Comp-Gua-Cust" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CUSTNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Comp-Gua-Custacc" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="GUACIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="GUAACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="GUACCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="GUAACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "payeradd1DR",
        "payeradd2DR",
        "payeradd3DR",
        "payeradd4DR",
        "giromodecr",
        "giroservicecr",
        "gironumbercr",
        "payeraccnocr",
        "payerbankcdcr",
        "payerbrncr",
        "payeradd1CR",
        "payeradd2CR",
        "payeradd3CR",
        "payeradd4CR",
        "irrappl",
        "svcaccbrn",
        "extaccnocr",
        "extaccnamecr",
        "clgbankcdcr",
        "clgbrncdcr",
        "pccatcr",
        "extaccnodr",
        "extaccnamedr",
        "clgbankcddr",
        "clgbrncddr",
        "clgprdcddr",
        "sectorcddr",
        "fundduringinit",
        "fundduringroll",
        "compccy",
        "upldsourcedr",
        "upldsourcecr",
        "compname",
        "draccbrn",
        "craccbrn",
        "svcaccac",
        "waive",
        "verifyfunds",
        "giromodedr",
        "giroservicedr",
        "gironumberdr",
        "payeraccnodr",
        "payerbankcddr",
        "payerbrndr",
        "pccatdr",
        "cardno",
        "instrunocr",
        "routingnocr",
        "endpointcr",
        "clgprodcdcr",
        "sectorcdcr",
        "instrunodr",
        "routingnodr",
        "endpointdr",
        "settlccy",
        "cmptype",
        "maincomp",
        "splint",
        "splintamt",
        "penalbasiscomp",
        "drpaymentmode",
        "crpaymentmode",
        "exchangeratedr",
        "negotiatedratedr",
        "negotiationrefnodr",
        "orgexchratedr",
        "exchangerate",
        "negotiatedrate",
        "negotiationrefno",
        "orgexchrate",
        "liquidationmode",
        "expflag",
        "settlementseqnum1",
        "paymentdetails1",
        "paymentdetails3",
        "paymentdetails2",
        "paymentdetails4",
        "crprodac",
        "drprodac",
        "compSch",
        "accSchCmp",
        "disbursals",
        "revisions",
        "compGuaCust"
    })
    public static class Components {

        @XmlElement(name = "PAYERADD1DR")
        protected String payeradd1DR;
        @XmlElement(name = "PAYERADD2DR")
        protected String payeradd2DR;
        @XmlElement(name = "PAYERADD3DR")
        protected String payeradd3DR;
        @XmlElement(name = "PAYERADD4DR")
        protected String payeradd4DR;
        @XmlElement(name = "GIROMODECR")
        protected String giromodecr;
        @XmlElement(name = "GIROSERVICECR")
        protected String giroservicecr;
        @XmlElement(name = "GIRONUMBERCR")
        protected String gironumbercr;
        @XmlElement(name = "PAYERACCNOCR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYERBANKCDCR")
        protected String payerbankcdcr;
        @XmlElement(name = "PAYERBRNCR")
        protected String payerbrncr;
        @XmlElement(name = "PAYERADD1CR")
        protected String payeradd1CR;
        @XmlElement(name = "PAYERADD2CR")
        protected String payeradd2CR;
        @XmlElement(name = "PAYERADD3CR")
        protected String payeradd3CR;
        @XmlElement(name = "PAYERADD4CR")
        protected String payeradd4CR;
        @XmlElement(name = "IRRAPPL")
        protected String irrappl;
        @XmlElement(name = "SVCACCBRN")
        protected String svcaccbrn;
        @XmlElement(name = "EXTACCNOCR")
        protected String extaccnocr;
        @XmlElement(name = "EXTACCNAMECR")
        protected String extaccnamecr;
        @XmlElement(name = "CLGBANKCDCR")
        protected String clgbankcdcr;
        @XmlElement(name = "CLGBRNCDCR")
        protected String clgbrncdcr;
        @XmlElement(name = "PCCATCR")
        protected String pccatcr;
        @XmlElement(name = "EXTACCNODR")
        protected String extaccnodr;
        @XmlElement(name = "EXTACCNAMEDR")
        protected String extaccnamedr;
        @XmlElement(name = "CLGBANKCDDR")
        protected String clgbankcddr;
        @XmlElement(name = "CLGBRNCDDR")
        protected String clgbrncddr;
        @XmlElement(name = "CLGPRDCDDR")
        protected String clgprdcddr;
        @XmlElement(name = "SECTORCDDR")
        protected String sectorcddr;
        @XmlElement(name = "FUNDDURINGINIT")
        protected String fundduringinit;
        @XmlElement(name = "FUNDDURINGROLL")
        protected String fundduringroll;
        @XmlElement(name = "COMPCCY")
        protected String compccy;
        @XmlElement(name = "UPLDSOURCEDR")
        protected String upldsourcedr;
        @XmlElement(name = "UPLDSOURCECR")
        protected String upldsourcecr;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "SVCACCAC")
        protected String svcaccac;
        @XmlElement(name = "WAIVE")
        protected String waive;
        @XmlElement(name = "VERIFYFUNDS")
        protected String verifyfunds;
        @XmlElement(name = "GIROMODEDR")
        protected String giromodedr;
        @XmlElement(name = "GIROSERVICEDR")
        protected String giroservicedr;
        @XmlElement(name = "GIRONUMBERDR")
        protected String gironumberdr;
        @XmlElement(name = "PAYERACCNODR")
        protected String payeraccnodr;
        @XmlElement(name = "PAYERBANKCDDR")
        protected String payerbankcddr;
        @XmlElement(name = "PAYERBRNDR")
        protected String payerbrndr;
        @XmlElement(name = "PCCATDR")
        protected String pccatdr;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "INSTRUNOCR")
        protected String instrunocr;
        @XmlElement(name = "ROUTINGNOCR")
        protected String routingnocr;
        @XmlElement(name = "ENDPOINTCR")
        protected String endpointcr;
        @XmlElement(name = "CLGPRODCDCR")
        protected String clgprodcdcr;
        @XmlElement(name = "SECTORCDCR")
        protected String sectorcdcr;
        @XmlElement(name = "INSTRUNODR")
        protected String instrunodr;
        @XmlElement(name = "ROUTINGNODR")
        protected String routingnodr;
        @XmlElement(name = "ENDPOINTDR")
        protected String endpointdr;
        @XmlElement(name = "SETTLCCY")
        protected String settlccy;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCOMP")
        protected String maincomp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "DRPAYMENTMODE")
        protected String drpaymentmode;
        @XmlElement(name = "CRPAYMENTMODE")
        protected String crpaymentmode;
        @XmlElement(name = "EXCHANGERATEDR")
        protected BigDecimal exchangeratedr;
        @XmlElement(name = "NEGOTIATEDRATEDR")
        protected BigDecimal negotiatedratedr;
        @XmlElement(name = "NEGOTIATIONREFNODR")
        protected String negotiationrefnodr;
        @XmlElement(name = "ORGEXCHRATEDR")
        protected BigDecimal orgexchratedr;
        @XmlElement(name = "EXCHANGERATE")
        protected BigDecimal exchangerate;
        @XmlElement(name = "NEGOTIATEDRATE")
        protected BigDecimal negotiatedrate;
        @XmlElement(name = "NEGOTIATIONREFNO")
        protected String negotiationrefno;
        @XmlElement(name = "ORGEXCHRATE")
        protected BigDecimal orgexchrate;
        @XmlElement(name = "LIQUIDATION_MODE")
        protected String liquidationmode;
        @XmlElement(name = "EXP_FLAG")
        protected String expflag;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM1")
        protected BigDecimal settlementseqnum1;
        @XmlElement(name = "PAYMENT_DETAILS_1")
        protected String paymentdetails1;
        @XmlElement(name = "PAYMENT_DETAILS_3")
        protected String paymentdetails3;
        @XmlElement(name = "PAYMENT_DETAILS_2")
        protected String paymentdetails2;
        @XmlElement(name = "PAYMENT_DETAILS_4")
        protected String paymentdetails4;
        @XmlElement(name = "CRPRODAC")
        protected String crprodac;
        @XmlElement(name = "DRPRODAC")
        protected String drprodac;
        @XmlElement(name = "Comp-Sch")
        protected List<ReassignmentFullType.Components.CompSch> compSch;
        @XmlElement(name = "Acc-Sch-Cmp")
        protected List<ReassignmentFullType.Components.AccSchCmp> accSchCmp;
        @XmlElement(name = "Disbursals")
        protected List<ReassignmentFullType.Components.Disbursals> disbursals;
        @XmlElement(name = "Revisions")
        protected List<ReassignmentFullType.Components.Revisions> revisions;
        @XmlElement(name = "Comp-Gua-Cust")
        protected List<ReassignmentFullType.Components.CompGuaCust> compGuaCust;

        /**
         * Obtiene el valor de la propiedad payeradd1DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD1DR() {
            return payeradd1DR;
        }

        /**
         * Define el valor de la propiedad payeradd1DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD1DR(String value) {
            this.payeradd1DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd2DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD2DR() {
            return payeradd2DR;
        }

        /**
         * Define el valor de la propiedad payeradd2DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD2DR(String value) {
            this.payeradd2DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd3DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD3DR() {
            return payeradd3DR;
        }

        /**
         * Define el valor de la propiedad payeradd3DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD3DR(String value) {
            this.payeradd3DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd4DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD4DR() {
            return payeradd4DR;
        }

        /**
         * Define el valor de la propiedad payeradd4DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD4DR(String value) {
            this.payeradd4DR = value;
        }

        /**
         * Obtiene el valor de la propiedad giromodecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODECR() {
            return giromodecr;
        }

        /**
         * Define el valor de la propiedad giromodecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODECR(String value) {
            this.giromodecr = value;
        }

        /**
         * Obtiene el valor de la propiedad giroservicecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICECR() {
            return giroservicecr;
        }

        /**
         * Define el valor de la propiedad giroservicecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICECR(String value) {
            this.giroservicecr = value;
        }

        /**
         * Obtiene el valor de la propiedad gironumbercr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERCR() {
            return gironumbercr;
        }

        /**
         * Define el valor de la propiedad gironumbercr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERCR(String value) {
            this.gironumbercr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraccnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNOCR() {
            return payeraccnocr;
        }

        /**
         * Define el valor de la propiedad payeraccnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNOCR(String value) {
            this.payeraccnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbankcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDCR() {
            return payerbankcdcr;
        }

        /**
         * Define el valor de la propiedad payerbankcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDCR(String value) {
            this.payerbankcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbrncr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRNCR() {
            return payerbrncr;
        }

        /**
         * Define el valor de la propiedad payerbrncr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRNCR(String value) {
            this.payerbrncr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd1CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD1CR() {
            return payeradd1CR;
        }

        /**
         * Define el valor de la propiedad payeradd1CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD1CR(String value) {
            this.payeradd1CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd2CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD2CR() {
            return payeradd2CR;
        }

        /**
         * Define el valor de la propiedad payeradd2CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD2CR(String value) {
            this.payeradd2CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd3CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD3CR() {
            return payeradd3CR;
        }

        /**
         * Define el valor de la propiedad payeradd3CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD3CR(String value) {
            this.payeradd3CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeradd4CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADD4CR() {
            return payeradd4CR;
        }

        /**
         * Define el valor de la propiedad payeradd4CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADD4CR(String value) {
            this.payeradd4CR = value;
        }

        /**
         * Obtiene el valor de la propiedad irrappl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRAPPL() {
            return irrappl;
        }

        /**
         * Define el valor de la propiedad irrappl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRAPPL(String value) {
            this.irrappl = value;
        }

        /**
         * Obtiene el valor de la propiedad svcaccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSVCACCBRN() {
            return svcaccbrn;
        }

        /**
         * Define el valor de la propiedad svcaccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSVCACCBRN(String value) {
            this.svcaccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNOCR() {
            return extaccnocr;
        }

        /**
         * Define el valor de la propiedad extaccnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNOCR(String value) {
            this.extaccnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnamecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMECR() {
            return extaccnamecr;
        }

        /**
         * Define el valor de la propiedad extaccnamecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMECR(String value) {
            this.extaccnamecr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbankcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDCR() {
            return clgbankcdcr;
        }

        /**
         * Define el valor de la propiedad clgbankcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDCR(String value) {
            this.clgbankcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrncdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDCR() {
            return clgbrncdcr;
        }

        /**
         * Define el valor de la propiedad clgbrncdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDCR(String value) {
            this.clgbrncdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad pccatcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATCR() {
            return pccatcr;
        }

        /**
         * Define el valor de la propiedad pccatcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATCR(String value) {
            this.pccatcr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNODR() {
            return extaccnodr;
        }

        /**
         * Define el valor de la propiedad extaccnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNODR(String value) {
            this.extaccnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnamedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAMEDR() {
            return extaccnamedr;
        }

        /**
         * Define el valor de la propiedad extaccnamedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAMEDR(String value) {
            this.extaccnamedr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbankcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCDDR() {
            return clgbankcddr;
        }

        /**
         * Define el valor de la propiedad clgbankcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCDDR(String value) {
            this.clgbankcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrncddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCDDR() {
            return clgbrncddr;
        }

        /**
         * Define el valor de la propiedad clgbrncddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCDDR(String value) {
            this.clgbrncddr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgprdcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRDCDDR() {
            return clgprdcddr;
        }

        /**
         * Define el valor de la propiedad clgprdcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRDCDDR(String value) {
            this.clgprdcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDDR() {
            return sectorcddr;
        }

        /**
         * Define el valor de la propiedad sectorcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDDR(String value) {
            this.sectorcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad fundduringinit.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGINIT() {
            return fundduringinit;
        }

        /**
         * Define el valor de la propiedad fundduringinit.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGINIT(String value) {
            this.fundduringinit = value;
        }

        /**
         * Obtiene el valor de la propiedad fundduringroll.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDDURINGROLL() {
            return fundduringroll;
        }

        /**
         * Define el valor de la propiedad fundduringroll.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDDURINGROLL(String value) {
            this.fundduringroll = value;
        }

        /**
         * Obtiene el valor de la propiedad compccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCCY() {
            return compccy;
        }

        /**
         * Define el valor de la propiedad compccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCCY(String value) {
            this.compccy = value;
        }

        /**
         * Obtiene el valor de la propiedad upldsourcedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCEDR() {
            return upldsourcedr;
        }

        /**
         * Define el valor de la propiedad upldsourcedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCEDR(String value) {
            this.upldsourcedr = value;
        }

        /**
         * Obtiene el valor de la propiedad upldsourcecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSOURCECR() {
            return upldsourcecr;
        }

        /**
         * Define el valor de la propiedad upldsourcecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSOURCECR(String value) {
            this.upldsourcecr = value;
        }

        /**
         * Obtiene el valor de la propiedad compname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Define el valor de la propiedad compname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Obtiene el valor de la propiedad draccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRACCBRN() {
            return draccbrn;
        }

        /**
         * Define el valor de la propiedad draccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRACCBRN(String value) {
            this.draccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad craccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRACCBRN() {
            return craccbrn;
        }

        /**
         * Define el valor de la propiedad craccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRACCBRN(String value) {
            this.craccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad svcaccac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSVCACCAC() {
            return svcaccac;
        }

        /**
         * Define el valor de la propiedad svcaccac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSVCACCAC(String value) {
            this.svcaccac = value;
        }

        /**
         * Obtiene el valor de la propiedad waive.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVE() {
            return waive;
        }

        /**
         * Define el valor de la propiedad waive.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVE(String value) {
            this.waive = value;
        }

        /**
         * Obtiene el valor de la propiedad verifyfunds.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERIFYFUNDS() {
            return verifyfunds;
        }

        /**
         * Define el valor de la propiedad verifyfunds.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERIFYFUNDS(String value) {
            this.verifyfunds = value;
        }

        /**
         * Obtiene el valor de la propiedad giromodedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODEDR() {
            return giromodedr;
        }

        /**
         * Define el valor de la propiedad giromodedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODEDR(String value) {
            this.giromodedr = value;
        }

        /**
         * Obtiene el valor de la propiedad giroservicedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICEDR() {
            return giroservicedr;
        }

        /**
         * Define el valor de la propiedad giroservicedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICEDR(String value) {
            this.giroservicedr = value;
        }

        /**
         * Obtiene el valor de la propiedad gironumberdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERDR() {
            return gironumberdr;
        }

        /**
         * Define el valor de la propiedad gironumberdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERDR(String value) {
            this.gironumberdr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraccnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNODR() {
            return payeraccnodr;
        }

        /**
         * Define el valor de la propiedad payeraccnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNODR(String value) {
            this.payeraccnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbankcddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCDDR() {
            return payerbankcddr;
        }

        /**
         * Define el valor de la propiedad payerbankcddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCDDR(String value) {
            this.payerbankcddr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbrndr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRNDR() {
            return payerbrndr;
        }

        /**
         * Define el valor de la propiedad payerbrndr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRNDR(String value) {
            this.payerbrndr = value;
        }

        /**
         * Obtiene el valor de la propiedad pccatdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATDR() {
            return pccatdr;
        }

        /**
         * Define el valor de la propiedad pccatdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATDR(String value) {
            this.pccatdr = value;
        }

        /**
         * Obtiene el valor de la propiedad cardno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Define el valor de la propiedad cardno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Obtiene el valor de la propiedad instrunocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNOCR() {
            return instrunocr;
        }

        /**
         * Define el valor de la propiedad instrunocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNOCR(String value) {
            this.instrunocr = value;
        }

        /**
         * Obtiene el valor de la propiedad routingnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNOCR() {
            return routingnocr;
        }

        /**
         * Define el valor de la propiedad routingnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNOCR(String value) {
            this.routingnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad endpointcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTCR() {
            return endpointcr;
        }

        /**
         * Define el valor de la propiedad endpointcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTCR(String value) {
            this.endpointcr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgprodcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCDCR() {
            return clgprodcdcr;
        }

        /**
         * Define el valor de la propiedad clgprodcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCDCR(String value) {
            this.clgprodcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcdcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCDCR() {
            return sectorcdcr;
        }

        /**
         * Define el valor de la propiedad sectorcdcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCDCR(String value) {
            this.sectorcdcr = value;
        }

        /**
         * Obtiene el valor de la propiedad instrunodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUNODR() {
            return instrunodr;
        }

        /**
         * Define el valor de la propiedad instrunodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUNODR(String value) {
            this.instrunodr = value;
        }

        /**
         * Obtiene el valor de la propiedad routingnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNODR() {
            return routingnodr;
        }

        /**
         * Define el valor de la propiedad routingnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNODR(String value) {
            this.routingnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad endpointdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINTDR() {
            return endpointdr;
        }

        /**
         * Define el valor de la propiedad endpointdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINTDR(String value) {
            this.endpointdr = value;
        }

        /**
         * Obtiene el valor de la propiedad settlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLCCY() {
            return settlccy;
        }

        /**
         * Define el valor de la propiedad settlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLCCY(String value) {
            this.settlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad cmptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPTYPE() {
            return cmptype;
        }

        /**
         * Define el valor de la propiedad cmptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPTYPE(String value) {
            this.cmptype = value;
        }

        /**
         * Obtiene el valor de la propiedad maincomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMP() {
            return maincomp;
        }

        /**
         * Define el valor de la propiedad maincomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMP(String value) {
            this.maincomp = value;
        }

        /**
         * Obtiene el valor de la propiedad splint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINT() {
            return splint;
        }

        /**
         * Define el valor de la propiedad splint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINT(String value) {
            this.splint = value;
        }

        /**
         * Obtiene el valor de la propiedad splintamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLINTAMT() {
            return splintamt;
        }

        /**
         * Define el valor de la propiedad splintamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLINTAMT(BigDecimal value) {
            this.splintamt = value;
        }

        /**
         * Obtiene el valor de la propiedad penalbasiscomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALBASISCOMP() {
            return penalbasiscomp;
        }

        /**
         * Define el valor de la propiedad penalbasiscomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALBASISCOMP(String value) {
            this.penalbasiscomp = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymentmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMENTMODE() {
            return drpaymentmode;
        }

        /**
         * Define el valor de la propiedad drpaymentmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMENTMODE(String value) {
            this.drpaymentmode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymentmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMENTMODE() {
            return crpaymentmode;
        }

        /**
         * Define el valor de la propiedad crpaymentmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMENTMODE(String value) {
            this.crpaymentmode = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangeratedr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATEDR() {
            return exchangeratedr;
        }

        /**
         * Define el valor de la propiedad exchangeratedr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATEDR(BigDecimal value) {
            this.exchangeratedr = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiatedratedr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGOTIATEDRATEDR() {
            return negotiatedratedr;
        }

        /**
         * Define el valor de la propiedad negotiatedratedr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGOTIATEDRATEDR(BigDecimal value) {
            this.negotiatedratedr = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiationrefnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGOTIATIONREFNODR() {
            return negotiationrefnodr;
        }

        /**
         * Define el valor de la propiedad negotiationrefnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGOTIATIONREFNODR(String value) {
            this.negotiationrefnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad orgexchratedr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGEXCHRATEDR() {
            return orgexchratedr;
        }

        /**
         * Define el valor de la propiedad orgexchratedr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGEXCHRATEDR(BigDecimal value) {
            this.orgexchratedr = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangerate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATE() {
            return exchangerate;
        }

        /**
         * Define el valor de la propiedad exchangerate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATE(BigDecimal value) {
            this.exchangerate = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiatedrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGOTIATEDRATE() {
            return negotiatedrate;
        }

        /**
         * Define el valor de la propiedad negotiatedrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGOTIATEDRATE(BigDecimal value) {
            this.negotiatedrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiationrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGOTIATIONREFNO() {
            return negotiationrefno;
        }

        /**
         * Define el valor de la propiedad negotiationrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGOTIATIONREFNO(String value) {
            this.negotiationrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad orgexchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGEXCHRATE() {
            return orgexchrate;
        }

        /**
         * Define el valor de la propiedad orgexchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGEXCHRATE(BigDecimal value) {
            this.orgexchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad liquidationmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQUIDATIONMODE() {
            return liquidationmode;
        }

        /**
         * Define el valor de la propiedad liquidationmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQUIDATIONMODE(String value) {
            this.liquidationmode = value;
        }

        /**
         * Obtiene el valor de la propiedad expflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPFLAG() {
            return expflag;
        }

        /**
         * Define el valor de la propiedad expflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPFLAG(String value) {
            this.expflag = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTSEQNUM1() {
            return settlementseqnum1;
        }

        /**
         * Define el valor de la propiedad settlementseqnum1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTSEQNUM1(BigDecimal value) {
            this.settlementseqnum1 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS1() {
            return paymentdetails1;
        }

        /**
         * Define el valor de la propiedad paymentdetails1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS1(String value) {
            this.paymentdetails1 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS3() {
            return paymentdetails3;
        }

        /**
         * Define el valor de la propiedad paymentdetails3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS3(String value) {
            this.paymentdetails3 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS2() {
            return paymentdetails2;
        }

        /**
         * Define el valor de la propiedad paymentdetails2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS2(String value) {
            this.paymentdetails2 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS4() {
            return paymentdetails4;
        }

        /**
         * Define el valor de la propiedad paymentdetails4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS4(String value) {
            this.paymentdetails4 = value;
        }

        /**
         * Obtiene el valor de la propiedad crprodac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRODAC() {
            return crprodac;
        }

        /**
         * Define el valor de la propiedad crprodac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRODAC(String value) {
            this.crprodac = value;
        }

        /**
         * Obtiene el valor de la propiedad drprodac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRODAC() {
            return drprodac;
        }

        /**
         * Define el valor de la propiedad drprodac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRODAC(String value) {
            this.drprodac = value;
        }

        /**
         * Gets the value of the compSch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compSch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompSch().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.Components.CompSch }
         * 
         * 
         * @return
         *     The value of the compSch property.
         */
        public List<ReassignmentFullType.Components.CompSch> getCompSch() {
            if (compSch == null) {
                compSch = new ArrayList<>();
            }
            return this.compSch;
        }

        /**
         * Gets the value of the accSchCmp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accSchCmp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccSchCmp().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.Components.AccSchCmp }
         * 
         * 
         * @return
         *     The value of the accSchCmp property.
         */
        public List<ReassignmentFullType.Components.AccSchCmp> getAccSchCmp() {
            if (accSchCmp == null) {
                accSchCmp = new ArrayList<>();
            }
            return this.accSchCmp;
        }

        /**
         * Gets the value of the disbursals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the disbursals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDisbursals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.Components.Disbursals }
         * 
         * 
         * @return
         *     The value of the disbursals property.
         */
        public List<ReassignmentFullType.Components.Disbursals> getDisbursals() {
            if (disbursals == null) {
                disbursals = new ArrayList<>();
            }
            return this.disbursals;
        }

        /**
         * Gets the value of the revisions property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the revisions property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRevisions().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.Components.Revisions }
         * 
         * 
         * @return
         *     The value of the revisions property.
         */
        public List<ReassignmentFullType.Components.Revisions> getRevisions() {
            if (revisions == null) {
                revisions = new ArrayList<>();
            }
            return this.revisions;
        }

        /**
         * Gets the value of the compGuaCust property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compGuaCust property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompGuaCust().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.Components.CompGuaCust }
         * 
         * 
         * @return
         *     The value of the compGuaCust property.
         */
        public List<ReassignmentFullType.Components.CompGuaCust> getCompGuaCust() {
            if (compGuaCust == null) {
                compGuaCust = new ArrayList<>();
            }
            return this.compGuaCust;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "schstdt",
            "schduedt",
            "gracedays",
            "origamtdue",
            "amtdue",
            "adjamt",
            "amtsettl",
            "amtoverdue",
            "accramt",
            "lcyequiv",
            "dlyavgamt",
            "emamt",
            "schflg",
            "waiverflg",
            "schlink",
            "capitalized",
            "processno",
            "amtreadj",
            "adjsettl",
            "schstatus",
            "accgl",
            "lastpmntvaldt",
            "retrystdt",
            "moraint",
            "schno",
            "writeoffamt",
            "readjsettl",
            "lastreadjxrate",
            "suspamtdue",
            "suspamtsettl",
            "suspamtlcy",
            "suspreadamt",
            "suspreadsettl",
            "lastsuspxrate",
            "amtwaived",
            "irrappl",
            "listdays",
            "listavgamt",
            "amortprinc",
            "paybydate"
        })
        public static class AccSchCmp {

            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "ORIGAMTDUE")
            protected BigDecimal origamtdue;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "AMTOVERDUE")
            protected BigDecimal amtoverdue;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "LCYEQUIV")
            protected BigDecimal lcyequiv;
            @XmlElement(name = "DLYAVGAMT")
            protected BigDecimal dlyavgamt;
            @XmlElement(name = "EMAMT")
            protected BigDecimal emamt;
            @XmlElement(name = "SCHFLG")
            protected String schflg;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PROCESSNO")
            protected BigDecimal processno;
            @XmlElement(name = "AMTREADJ")
            protected BigDecimal amtreadj;
            @XmlElement(name = "ADJSETTL")
            protected BigDecimal adjsettl;
            @XmlElement(name = "SCHSTATUS")
            protected String schstatus;
            @XmlElement(name = "ACCGL")
            protected String accgl;
            @XmlElement(name = "LASTPMNTVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastpmntvaldt;
            @XmlElement(name = "RETRYSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar retrystdt;
            @XmlElement(name = "MORAINT")
            protected BigDecimal moraint;
            @XmlElement(name = "SCHNO")
            protected BigDecimal schno;
            @XmlElement(name = "WRITEOFFAMT")
            protected BigDecimal writeoffamt;
            @XmlElement(name = "READJSETTL")
            protected BigDecimal readjsettl;
            @XmlElement(name = "LASTREADJXRATE")
            protected BigDecimal lastreadjxrate;
            @XmlElement(name = "SUSPAMTDUE")
            protected BigDecimal suspamtdue;
            @XmlElement(name = "SUSPAMTSETTL")
            protected BigDecimal suspamtsettl;
            @XmlElement(name = "SUSPAMTLCY")
            protected BigDecimal suspamtlcy;
            @XmlElement(name = "SUSPREADAMT")
            protected BigDecimal suspreadamt;
            @XmlElement(name = "SUSPREADSETTL")
            protected BigDecimal suspreadsettl;
            @XmlElement(name = "LASTSUSPXRATE")
            protected BigDecimal lastsuspxrate;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "LISTDAYS")
            protected String listdays;
            @XmlElement(name = "LISTAVGAMT")
            protected String listavgamt;
            @XmlElement(name = "AMORTPRINC")
            protected String amortprinc;
            @XmlElement(name = "PAYBYDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar paybydate;

            /**
             * Obtiene el valor de la propiedad schstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDT() {
                return schstdt;
            }

            /**
             * Define el valor de la propiedad schstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDT(XMLGregorianCalendar value) {
                this.schstdt = value;
            }

            /**
             * Obtiene el valor de la propiedad schduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHDUEDT() {
                return schduedt;
            }

            /**
             * Define el valor de la propiedad schduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHDUEDT(XMLGregorianCalendar value) {
                this.schduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad gracedays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Define el valor de la propiedad gracedays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
            }

            /**
             * Obtiene el valor de la propiedad origamtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORIGAMTDUE() {
                return origamtdue;
            }

            /**
             * Define el valor de la propiedad origamtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORIGAMTDUE(BigDecimal value) {
                this.origamtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad adjamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Define el valor de la propiedad adjamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Define el valor de la propiedad amtsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad amtoverdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVERDUE() {
                return amtoverdue;
            }

            /**
             * Define el valor de la propiedad amtoverdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVERDUE(BigDecimal value) {
                this.amtoverdue = value;
            }

            /**
             * Obtiene el valor de la propiedad accramt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRAMT() {
                return accramt;
            }

            /**
             * Define el valor de la propiedad accramt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRAMT(BigDecimal value) {
                this.accramt = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyequiv.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUIV() {
                return lcyequiv;
            }

            /**
             * Define el valor de la propiedad lcyequiv.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUIV(BigDecimal value) {
                this.lcyequiv = value;
            }

            /**
             * Obtiene el valor de la propiedad dlyavgamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDLYAVGAMT() {
                return dlyavgamt;
            }

            /**
             * Define el valor de la propiedad dlyavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDLYAVGAMT(BigDecimal value) {
                this.dlyavgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad emamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMAMT() {
                return emamt;
            }

            /**
             * Define el valor de la propiedad emamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMAMT(BigDecimal value) {
                this.emamt = value;
            }

            /**
             * Obtiene el valor de la propiedad schflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLG() {
                return schflg;
            }

            /**
             * Define el valor de la propiedad schflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLG(String value) {
                this.schflg = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Define el valor de la propiedad waiverflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Obtiene el valor de la propiedad schlink.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Define el valor de la propiedad schlink.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad processno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPROCESSNO() {
                return processno;
            }

            /**
             * Define el valor de la propiedad processno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPROCESSNO(BigDecimal value) {
                this.processno = value;
            }

            /**
             * Obtiene el valor de la propiedad amtreadj.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJ() {
                return amtreadj;
            }

            /**
             * Define el valor de la propiedad amtreadj.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJ(BigDecimal value) {
                this.amtreadj = value;
            }

            /**
             * Obtiene el valor de la propiedad adjsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJSETTL() {
                return adjsettl;
            }

            /**
             * Define el valor de la propiedad adjsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJSETTL(BigDecimal value) {
                this.adjsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad schstatus.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTATUS() {
                return schstatus;
            }

            /**
             * Define el valor de la propiedad schstatus.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTATUS(String value) {
                this.schstatus = value;
            }

            /**
             * Obtiene el valor de la propiedad accgl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCGL() {
                return accgl;
            }

            /**
             * Define el valor de la propiedad accgl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCGL(String value) {
                this.accgl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastpmntvaldt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTPMNTVALDT() {
                return lastpmntvaldt;
            }

            /**
             * Define el valor de la propiedad lastpmntvaldt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTPMNTVALDT(XMLGregorianCalendar value) {
                this.lastpmntvaldt = value;
            }

            /**
             * Obtiene el valor de la propiedad retrystdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getRETRYSTDT() {
                return retrystdt;
            }

            /**
             * Define el valor de la propiedad retrystdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setRETRYSTDT(XMLGregorianCalendar value) {
                this.retrystdt = value;
            }

            /**
             * Obtiene el valor de la propiedad moraint.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMORAINT() {
                return moraint;
            }

            /**
             * Define el valor de la propiedad moraint.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMORAINT(BigDecimal value) {
                this.moraint = value;
            }

            /**
             * Obtiene el valor de la propiedad schno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Define el valor de la propiedad schno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
            }

            /**
             * Obtiene el valor de la propiedad writeoffamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getWRITEOFFAMT() {
                return writeoffamt;
            }

            /**
             * Define el valor de la propiedad writeoffamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setWRITEOFFAMT(BigDecimal value) {
                this.writeoffamt = value;
            }

            /**
             * Obtiene el valor de la propiedad readjsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREADJSETTL() {
                return readjsettl;
            }

            /**
             * Define el valor de la propiedad readjsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREADJSETTL(BigDecimal value) {
                this.readjsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastreadjxrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTREADJXRATE() {
                return lastreadjxrate;
            }

            /**
             * Define el valor de la propiedad lastreadjxrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTREADJXRATE(BigDecimal value) {
                this.lastreadjxrate = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTDUE() {
                return suspamtdue;
            }

            /**
             * Define el valor de la propiedad suspamtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTDUE(BigDecimal value) {
                this.suspamtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTSETTL() {
                return suspamtsettl;
            }

            /**
             * Define el valor de la propiedad suspamtsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTSETTL(BigDecimal value) {
                this.suspamtsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtlcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTLCY() {
                return suspamtlcy;
            }

            /**
             * Define el valor de la propiedad suspamtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTLCY(BigDecimal value) {
                this.suspamtlcy = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADAMT() {
                return suspreadamt;
            }

            /**
             * Define el valor de la propiedad suspreadamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADAMT(BigDecimal value) {
                this.suspreadamt = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADSETTL() {
                return suspreadsettl;
            }

            /**
             * Define el valor de la propiedad suspreadsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADSETTL(BigDecimal value) {
                this.suspreadsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastsuspxrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTSUSPXRATE() {
                return lastsuspxrate;
            }

            /**
             * Define el valor de la propiedad lastsuspxrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTSUSPXRATE(BigDecimal value) {
                this.lastsuspxrate = value;
            }

            /**
             * Obtiene el valor de la propiedad amtwaived.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTWAIVED() {
                return amtwaived;
            }

            /**
             * Define el valor de la propiedad amtwaived.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTWAIVED(BigDecimal value) {
                this.amtwaived = value;
            }

            /**
             * Obtiene el valor de la propiedad irrappl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getIRRAPPL() {
                return irrappl;
            }

            /**
             * Define el valor de la propiedad irrappl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setIRRAPPL(String value) {
                this.irrappl = value;
            }

            /**
             * Obtiene el valor de la propiedad listdays.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTDAYS() {
                return listdays;
            }

            /**
             * Define el valor de la propiedad listdays.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTDAYS(String value) {
                this.listdays = value;
            }

            /**
             * Obtiene el valor de la propiedad listavgamt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTAVGAMT() {
                return listavgamt;
            }

            /**
             * Define el valor de la propiedad listavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTAVGAMT(String value) {
                this.listavgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amortprinc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMORTPRINC() {
                return amortprinc;
            }

            /**
             * Define el valor de la propiedad amortprinc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORTPRINC(String value) {
                this.amortprinc = value;
            }

            /**
             * Obtiene el valor de la propiedad paybydate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getPAYBYDATE() {
                return paybydate;
            }

            /**
             * Define el valor de la propiedad paybydate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setPAYBYDATE(XMLGregorianCalendar value) {
                this.paybydate = value;
            }

        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CUSTNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Comp-Gua-Custacc" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="GUACIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="GUAACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="GUACCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="GUAACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "brn",
            "accno",
            "compname",
            "liqord",
            "custnum",
            "custname",
            "compGuaCustacc"
        })
        public static class CompGuaCust {

            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "LIQORD")
            protected BigDecimal liqord;
            @XmlElement(name = "CUSTNUM")
            protected String custnum;
            @XmlElement(name = "CUSTNAME")
            protected String custname;
            @XmlElement(name = "Comp-Gua-Custacc")
            protected List<ReassignmentFullType.Components.CompGuaCust.CompGuaCustacc> compGuaCustacc;

            /**
             * Obtiene el valor de la propiedad brn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRN() {
                return brn;
            }

            /**
             * Define el valor de la propiedad brn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRN(String value) {
                this.brn = value;
            }

            /**
             * Obtiene el valor de la propiedad accno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCNO() {
                return accno;
            }

            /**
             * Define el valor de la propiedad accno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCNO(String value) {
                this.accno = value;
            }

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad liqord.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLIQORD() {
                return liqord;
            }

            /**
             * Define el valor de la propiedad liqord.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLIQORD(BigDecimal value) {
                this.liqord = value;
            }

            /**
             * Obtiene el valor de la propiedad custnum.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTNUM() {
                return custnum;
            }

            /**
             * Define el valor de la propiedad custnum.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTNUM(String value) {
                this.custnum = value;
            }

            /**
             * Obtiene el valor de la propiedad custname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTNAME() {
                return custname;
            }

            /**
             * Define el valor de la propiedad custname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTNAME(String value) {
                this.custname = value;
            }

            /**
             * Gets the value of the compGuaCustacc property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the compGuaCustacc property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getCompGuaCustacc().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ReassignmentFullType.Components.CompGuaCust.CompGuaCustacc }
             * 
             * 
             * @return
             *     The value of the compGuaCustacc property.
             */
            public List<ReassignmentFullType.Components.CompGuaCust.CompGuaCustacc> getCompGuaCustacc() {
                if (compGuaCustacc == null) {
                    compGuaCustacc = new ArrayList<>();
                }
                return this.compGuaCustacc;
            }


            /**
             * <p>Clase Java para anonymous complex type.
             * 
             * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>{@code
             * <complexType>
             *   <complexContent>
             *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       <sequence>
             *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="GUACIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LIQORD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="GUAACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="GUACCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="GUAACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *       </sequence>
             *     </restriction>
             *   </complexContent>
             * </complexType>
             * }</pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = {
                "brn",
                "accno",
                "compname",
                "guacifid",
                "liqord",
                "guaaccbrn",
                "guaccy",
                "guaacc"
            })
            public static class CompGuaCustacc {

                @XmlElement(name = "BRN")
                protected String brn;
                @XmlElement(name = "ACCNO")
                protected String accno;
                @XmlElement(name = "COMPNAME")
                protected String compname;
                @XmlElement(name = "GUACIFID")
                protected String guacifid;
                @XmlElement(name = "LIQORD")
                protected BigDecimal liqord;
                @XmlElement(name = "GUAACCBRN")
                protected String guaaccbrn;
                @XmlElement(name = "GUACCY")
                protected String guaccy;
                @XmlElement(name = "GUAACC")
                protected String guaacc;

                /**
                 * Obtiene el valor de la propiedad brn.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBRN() {
                    return brn;
                }

                /**
                 * Define el valor de la propiedad brn.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBRN(String value) {
                    this.brn = value;
                }

                /**
                 * Obtiene el valor de la propiedad accno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCNO() {
                    return accno;
                }

                /**
                 * Define el valor de la propiedad accno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCNO(String value) {
                    this.accno = value;
                }

                /**
                 * Obtiene el valor de la propiedad compname.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPNAME() {
                    return compname;
                }

                /**
                 * Define el valor de la propiedad compname.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPNAME(String value) {
                    this.compname = value;
                }

                /**
                 * Obtiene el valor de la propiedad guacifid.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGUACIFID() {
                    return guacifid;
                }

                /**
                 * Define el valor de la propiedad guacifid.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGUACIFID(String value) {
                    this.guacifid = value;
                }

                /**
                 * Obtiene el valor de la propiedad liqord.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getLIQORD() {
                    return liqord;
                }

                /**
                 * Define el valor de la propiedad liqord.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setLIQORD(BigDecimal value) {
                    this.liqord = value;
                }

                /**
                 * Obtiene el valor de la propiedad guaaccbrn.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGUAACCBRN() {
                    return guaaccbrn;
                }

                /**
                 * Define el valor de la propiedad guaaccbrn.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGUAACCBRN(String value) {
                    this.guaaccbrn = value;
                }

                /**
                 * Obtiene el valor de la propiedad guaccy.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGUACCY() {
                    return guaccy;
                }

                /**
                 * Define el valor de la propiedad guaccy.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGUACCY(String value) {
                    this.guaccy = value;
                }

                /**
                 * Obtiene el valor de la propiedad guaacc.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGUAACC() {
                    return guaacc;
                }

                /**
                 * Define el valor de la propiedad guaacc.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGUAACC(String value) {
                    this.guaacc = value;
                }

            }

        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "unit",
            "schenddt",
            "amt",
            "paymode",
            "pmntprodac",
            "paydtls",
            "benacc",
            "benbank",
            "benname",
            "capitalized",
            "firstduedt",
            "waiverflg",
            "compounddays",
            "compoundmonths",
            "compoundyears",
            "emiamt",
            "duedateson",
            "daysmth",
            "daysyear",
            "freq",
            "formulaname",
            "schstartdt",
            "noofsch",
            "schtyp",
            "schflg"
        })
        public static class CompSch {

            @XmlElement(name = "UNIT")
            protected String unit;
            @XmlElement(name = "SCHENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schenddt;
            @XmlElement(name = "AMT")
            protected BigDecimal amt;
            @XmlElement(name = "PAYMODE")
            protected String paymode;
            @XmlElement(name = "PMNTPRODAC")
            protected String pmntprodac;
            @XmlElement(name = "PAYDTLS")
            protected String paydtls;
            @XmlElement(name = "BENACC")
            protected String benacc;
            @XmlElement(name = "BENBANK")
            protected String benbank;
            @XmlElement(name = "BENNAME")
            protected String benname;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "FIRSTDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar firstduedt;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "COMPOUNDDAYS")
            protected BigDecimal compounddays;
            @XmlElement(name = "COMPOUNDMONTHS")
            protected BigDecimal compoundmonths;
            @XmlElement(name = "COMPOUNDYEARS")
            protected BigDecimal compoundyears;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "DUEDATESON")
            protected BigDecimal duedateson;
            @XmlElement(name = "DAYSMTH")
            protected String daysmth;
            @XmlElement(name = "DAYSYEAR")
            protected String daysyear;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "FORMULANAME")
            protected String formulaname;
            @XmlElement(name = "SCHSTARTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstartdt;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "SCHTYP")
            protected String schtyp;
            @XmlElement(name = "SCHFLG")
            protected String schflg;

            /**
             * Obtiene el valor de la propiedad unit.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUNIT() {
                return unit;
            }

            /**
             * Define el valor de la propiedad unit.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUNIT(String value) {
                this.unit = value;
            }

            /**
             * Obtiene el valor de la propiedad schenddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHENDDT() {
                return schenddt;
            }

            /**
             * Define el valor de la propiedad schenddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHENDDT(XMLGregorianCalendar value) {
                this.schenddt = value;
            }

            /**
             * Obtiene el valor de la propiedad amt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMT() {
                return amt;
            }

            /**
             * Define el valor de la propiedad amt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMT(BigDecimal value) {
                this.amt = value;
            }

            /**
             * Obtiene el valor de la propiedad paymode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYMODE() {
                return paymode;
            }

            /**
             * Define el valor de la propiedad paymode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYMODE(String value) {
                this.paymode = value;
            }

            /**
             * Obtiene el valor de la propiedad pmntprodac.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPMNTPRODAC() {
                return pmntprodac;
            }

            /**
             * Define el valor de la propiedad pmntprodac.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPMNTPRODAC(String value) {
                this.pmntprodac = value;
            }

            /**
             * Obtiene el valor de la propiedad paydtls.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYDTLS() {
                return paydtls;
            }

            /**
             * Define el valor de la propiedad paydtls.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYDTLS(String value) {
                this.paydtls = value;
            }

            /**
             * Obtiene el valor de la propiedad benacc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENACC() {
                return benacc;
            }

            /**
             * Define el valor de la propiedad benacc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENACC(String value) {
                this.benacc = value;
            }

            /**
             * Obtiene el valor de la propiedad benbank.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENBANK() {
                return benbank;
            }

            /**
             * Define el valor de la propiedad benbank.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENBANK(String value) {
                this.benbank = value;
            }

            /**
             * Obtiene el valor de la propiedad benname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENNAME() {
                return benname;
            }

            /**
             * Define el valor de la propiedad benname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENNAME(String value) {
                this.benname = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad firstduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getFIRSTDUEDT() {
                return firstduedt;
            }

            /**
             * Define el valor de la propiedad firstduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setFIRSTDUEDT(XMLGregorianCalendar value) {
                this.firstduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Define el valor de la propiedad waiverflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Obtiene el valor de la propiedad compounddays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDDAYS() {
                return compounddays;
            }

            /**
             * Define el valor de la propiedad compounddays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDDAYS(BigDecimal value) {
                this.compounddays = value;
            }

            /**
             * Obtiene el valor de la propiedad compoundmonths.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDMONTHS() {
                return compoundmonths;
            }

            /**
             * Define el valor de la propiedad compoundmonths.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDMONTHS(BigDecimal value) {
                this.compoundmonths = value;
            }

            /**
             * Obtiene el valor de la propiedad compoundyears.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDYEARS() {
                return compoundyears;
            }

            /**
             * Define el valor de la propiedad compoundyears.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDYEARS(BigDecimal value) {
                this.compoundyears = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
            }

            /**
             * Obtiene el valor de la propiedad duedateson.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDUEDATESON() {
                return duedateson;
            }

            /**
             * Define el valor de la propiedad duedateson.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDUEDATESON(BigDecimal value) {
                this.duedateson = value;
            }

            /**
             * Obtiene el valor de la propiedad daysmth.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDAYSMTH() {
                return daysmth;
            }

            /**
             * Define el valor de la propiedad daysmth.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDAYSMTH(String value) {
                this.daysmth = value;
            }

            /**
             * Obtiene el valor de la propiedad daysyear.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDAYSYEAR() {
                return daysyear;
            }

            /**
             * Define el valor de la propiedad daysyear.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDAYSYEAR(String value) {
                this.daysyear = value;
            }

            /**
             * Obtiene el valor de la propiedad freq.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFREQ() {
                return freq;
            }

            /**
             * Define el valor de la propiedad freq.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFREQ(BigDecimal value) {
                this.freq = value;
            }

            /**
             * Obtiene el valor de la propiedad formulaname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULANAME() {
                return formulaname;
            }

            /**
             * Define el valor de la propiedad formulaname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULANAME(String value) {
                this.formulaname = value;
            }

            /**
             * Obtiene el valor de la propiedad schstartdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTARTDT() {
                return schstartdt;
            }

            /**
             * Define el valor de la propiedad schstartdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTARTDT(XMLGregorianCalendar value) {
                this.schstartdt = value;
            }

            /**
             * Obtiene el valor de la propiedad noofsch.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFSCH() {
                return noofsch;
            }

            /**
             * Define el valor de la propiedad noofsch.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFSCH(BigDecimal value) {
                this.noofsch = value;
            }

            /**
             * Obtiene el valor de la propiedad schtyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHTYP() {
                return schtyp;
            }

            /**
             * Define el valor de la propiedad schtyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHTYP(String value) {
                this.schtyp = value;
            }

            /**
             * Obtiene el valor de la propiedad schflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLG() {
                return schflg;
            }

            /**
             * Define el valor de la propiedad schflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLG(String value) {
                this.schflg = value;
            }

        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="TOT_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CUR_DISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="Cltbs-Split-Sttl-Detail" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="UI_SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "dtype",
            "manualamtdsbr",
            "accno",
            "brn",
            "compname",
            "schstdt",
            "schduedt",
            "totdisbr",
            "schlink",
            "curdisamt",
            "amtdisbursed",
            "cltbsSplitSttlDetail"
        })
        public static class Disbursals {

            @XmlElement(name = "DTYPE")
            protected String dtype;
            @XmlElement(name = "MANUALAMTDSBR")
            protected BigDecimal manualamtdsbr;
            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHSTDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "TOT_DISBR")
            protected BigDecimal totdisbr;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;
            @XmlElement(name = "CUR_DISAMT")
            protected BigDecimal curdisamt;
            @XmlElement(name = "AMTDISBURSED")
            protected BigDecimal amtdisbursed;
            @XmlElement(name = "Cltbs-Split-Sttl-Detail")
            protected List<ReassignmentFullType.Components.Disbursals.CltbsSplitSttlDetail> cltbsSplitSttlDetail;

            /**
             * Obtiene el valor de la propiedad dtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDTYPE() {
                return dtype;
            }

            /**
             * Define el valor de la propiedad dtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDTYPE(String value) {
                this.dtype = value;
            }

            /**
             * Obtiene el valor de la propiedad manualamtdsbr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMANUALAMTDSBR() {
                return manualamtdsbr;
            }

            /**
             * Define el valor de la propiedad manualamtdsbr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMANUALAMTDSBR(BigDecimal value) {
                this.manualamtdsbr = value;
            }

            /**
             * Obtiene el valor de la propiedad accno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCNO() {
                return accno;
            }

            /**
             * Define el valor de la propiedad accno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCNO(String value) {
                this.accno = value;
            }

            /**
             * Obtiene el valor de la propiedad brn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRN() {
                return brn;
            }

            /**
             * Define el valor de la propiedad brn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRN(String value) {
                this.brn = value;
            }

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad schstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDT() {
                return schstdt;
            }

            /**
             * Define el valor de la propiedad schstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDT(XMLGregorianCalendar value) {
                this.schstdt = value;
            }

            /**
             * Obtiene el valor de la propiedad schduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHDUEDT() {
                return schduedt;
            }

            /**
             * Define el valor de la propiedad schduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHDUEDT(XMLGregorianCalendar value) {
                this.schduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad totdisbr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getTOTDISBR() {
                return totdisbr;
            }

            /**
             * Define el valor de la propiedad totdisbr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setTOTDISBR(BigDecimal value) {
                this.totdisbr = value;
            }

            /**
             * Obtiene el valor de la propiedad schlink.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Define el valor de la propiedad schlink.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
            }

            /**
             * Obtiene el valor de la propiedad curdisamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCURDISAMT() {
                return curdisamt;
            }

            /**
             * Define el valor de la propiedad curdisamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCURDISAMT(BigDecimal value) {
                this.curdisamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdisbursed.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDISBURSED() {
                return amtdisbursed;
            }

            /**
             * Define el valor de la propiedad amtdisbursed.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDISBURSED(BigDecimal value) {
                this.amtdisbursed = value;
            }

            /**
             * Gets the value of the cltbsSplitSttlDetail property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the cltbsSplitSttlDetail property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getCltbsSplitSttlDetail().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ReassignmentFullType.Components.Disbursals.CltbsSplitSttlDetail }
             * 
             * 
             * @return
             *     The value of the cltbsSplitSttlDetail property.
             */
            public List<ReassignmentFullType.Components.Disbursals.CltbsSplitSttlDetail> getCltbsSplitSttlDetail() {
                if (cltbsSplitSttlDetail == null) {
                    cltbsSplitSttlDetail = new ArrayList<>();
                }
                return this.cltbsSplitSttlDetail;
            }


            /**
             * <p>Clase Java para anonymous complex type.
             * 
             * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>{@code
             * <complexType>
             *   <complexContent>
             *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       <sequence>
             *         <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="UI_SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *       </sequence>
             *     </restriction>
             *   </complexContent>
             * </complexType>
             * }</pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = {
                "splseqno",
                "splcustomer",
                "splaccccy",
                "splpercentage",
                "splitamt",
                "splpaymd",
                "splaccno",
                "splaccbrn",
                "acdesc",
                "settlementseqnum2",
                "netdebits",
                "suppressmsg",
                "uisplaccno"
            })
            public static class CltbsSplitSttlDetail {

                @XmlElement(name = "SPLSEQNO")
                protected BigDecimal splseqno;
                @XmlElement(name = "SPLCUSTOMER")
                protected String splcustomer;
                @XmlElement(name = "SPLACCCCY")
                protected String splaccccy;
                @XmlElement(name = "SPLPERCENTAGE")
                protected BigDecimal splpercentage;
                @XmlElement(name = "SPLIT_AMT")
                protected BigDecimal splitamt;
                @XmlElement(name = "SPLPAYMD")
                protected String splpaymd;
                @XmlElement(name = "SPLACCNO")
                protected String splaccno;
                @XmlElement(name = "SPLACCBRN")
                protected String splaccbrn;
                @XmlElement(name = "AC_DESC")
                protected String acdesc;
                @XmlElement(name = "SETTLEMENT_SEQ_NUM2")
                protected BigDecimal settlementseqnum2;
                @XmlElement(name = "NET_DEBITS")
                protected String netdebits;
                @XmlElement(name = "SUPPRESS_MSG")
                protected String suppressmsg;
                @XmlElement(name = "UI_SPLACCNO")
                protected String uisplaccno;

                /**
                 * Obtiene el valor de la propiedad splseqno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSPLSEQNO() {
                    return splseqno;
                }

                /**
                 * Define el valor de la propiedad splseqno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSPLSEQNO(BigDecimal value) {
                    this.splseqno = value;
                }

                /**
                 * Obtiene el valor de la propiedad splcustomer.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLCUSTOMER() {
                    return splcustomer;
                }

                /**
                 * Define el valor de la propiedad splcustomer.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLCUSTOMER(String value) {
                    this.splcustomer = value;
                }

                /**
                 * Obtiene el valor de la propiedad splaccccy.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLACCCCY() {
                    return splaccccy;
                }

                /**
                 * Define el valor de la propiedad splaccccy.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLACCCCY(String value) {
                    this.splaccccy = value;
                }

                /**
                 * Obtiene el valor de la propiedad splpercentage.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSPLPERCENTAGE() {
                    return splpercentage;
                }

                /**
                 * Define el valor de la propiedad splpercentage.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSPLPERCENTAGE(BigDecimal value) {
                    this.splpercentage = value;
                }

                /**
                 * Obtiene el valor de la propiedad splitamt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSPLITAMT() {
                    return splitamt;
                }

                /**
                 * Define el valor de la propiedad splitamt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSPLITAMT(BigDecimal value) {
                    this.splitamt = value;
                }

                /**
                 * Obtiene el valor de la propiedad splpaymd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLPAYMD() {
                    return splpaymd;
                }

                /**
                 * Define el valor de la propiedad splpaymd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLPAYMD(String value) {
                    this.splpaymd = value;
                }

                /**
                 * Obtiene el valor de la propiedad splaccno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLACCNO() {
                    return splaccno;
                }

                /**
                 * Define el valor de la propiedad splaccno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLACCNO(String value) {
                    this.splaccno = value;
                }

                /**
                 * Obtiene el valor de la propiedad splaccbrn.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLACCBRN() {
                    return splaccbrn;
                }

                /**
                 * Define el valor de la propiedad splaccbrn.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLACCBRN(String value) {
                    this.splaccbrn = value;
                }

                /**
                 * Obtiene el valor de la propiedad acdesc.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACDESC() {
                    return acdesc;
                }

                /**
                 * Define el valor de la propiedad acdesc.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACDESC(String value) {
                    this.acdesc = value;
                }

                /**
                 * Obtiene el valor de la propiedad settlementseqnum2.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSETTLEMENTSEQNUM2() {
                    return settlementseqnum2;
                }

                /**
                 * Define el valor de la propiedad settlementseqnum2.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSETTLEMENTSEQNUM2(BigDecimal value) {
                    this.settlementseqnum2 = value;
                }

                /**
                 * Obtiene el valor de la propiedad netdebits.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getNETDEBITS() {
                    return netdebits;
                }

                /**
                 * Define el valor de la propiedad netdebits.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setNETDEBITS(String value) {
                    this.netdebits = value;
                }

                /**
                 * Obtiene el valor de la propiedad suppressmsg.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSUPPRESSMSG() {
                    return suppressmsg;
                }

                /**
                 * Define el valor de la propiedad suppressmsg.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSUPPRESSMSG(String value) {
                    this.suppressmsg = value;
                }

                /**
                 * Obtiene el valor de la propiedad uisplaccno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getUISPLACCNO() {
                    return uisplaccno;
                }

                /**
                 * Define el valor de la propiedad uisplaccno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setUISPLACCNO(String value) {
                    this.uisplaccno = value;
                }

            }

        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="APPLIEDFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "accno",
            "brn",
            "compname",
            "schstdt",
            "schduedt",
            "appliedflg",
            "schlink"
        })
        public static class Revisions {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "APPLIEDFLG")
            protected String appliedflg;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;

            /**
             * Obtiene el valor de la propiedad accno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCNO() {
                return accno;
            }

            /**
             * Define el valor de la propiedad accno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCNO(String value) {
                this.accno = value;
            }

            /**
             * Obtiene el valor de la propiedad brn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRN() {
                return brn;
            }

            /**
             * Define el valor de la propiedad brn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRN(String value) {
                this.brn = value;
            }

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad schstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDT() {
                return schstdt;
            }

            /**
             * Define el valor de la propiedad schstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDT(XMLGregorianCalendar value) {
                this.schstdt = value;
            }

            /**
             * Obtiene el valor de la propiedad schduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHDUEDT() {
                return schduedt;
            }

            /**
             * Define el valor de la propiedad schduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHDUEDT(XMLGregorianCalendar value) {
                this.schduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad appliedflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAPPLIEDFLG() {
                return appliedflg;
            }

            /**
             * Define el valor de la propiedad appliedflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAPPLIEDFLG(String value) {
                this.appliedflg = value;
            }

            /**
             * Obtiene el valor de la propiedad schlink.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Define el valor de la propiedad schlink.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
            }

        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="CREDIRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AUTOCRSCORE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AGENCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTCRSCORE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RULENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "credirscore",
        "autocrscore",
        "agencycd",
        "extcrscore",
        "rulename"
    })
    public static class CreditScore {

        @XmlElement(name = "CREDIRSCORE")
        protected BigDecimal credirscore;
        @XmlElement(name = "AUTOCRSCORE")
        protected BigDecimal autocrscore;
        @XmlElement(name = "AGENCYCD")
        protected String agencycd;
        @XmlElement(name = "EXTCRSCORE")
        protected String extcrscore;
        @XmlElement(name = "RULENAME")
        protected String rulename;

        /**
         * Obtiene el valor de la propiedad credirscore.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCREDIRSCORE() {
            return credirscore;
        }

        /**
         * Define el valor de la propiedad credirscore.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCREDIRSCORE(BigDecimal value) {
            this.credirscore = value;
        }

        /**
         * Obtiene el valor de la propiedad autocrscore.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAUTOCRSCORE() {
            return autocrscore;
        }

        /**
         * Define el valor de la propiedad autocrscore.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAUTOCRSCORE(BigDecimal value) {
            this.autocrscore = value;
        }

        /**
         * Obtiene el valor de la propiedad agencycd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENCYCD() {
            return agencycd;
        }

        /**
         * Define el valor de la propiedad agencycd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENCYCD(String value) {
            this.agencycd = value;
        }

        /**
         * Obtiene el valor de la propiedad extcrscore.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTCRSCORE() {
            return extcrscore;
        }

        /**
         * Define el valor de la propiedad extcrscore.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTCRSCORE(String value) {
            this.extcrscore = value;
        }

        /**
         * Obtiene el valor de la propiedad rulename.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULENAME() {
            return rulename;
        }

        /**
         * Define el valor de la propiedad rulename.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULENAME(String value) {
            this.rulename = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="Ude-Vals" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DATE_FIELD1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "effdt",
        "udeVals"
    })
    public static class EffecDate {

        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "Ude-Vals")
        protected List<ReassignmentFullType.EffecDate.UdeVals> udeVals;

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

        /**
         * Gets the value of the udeVals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udeVals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUdeVals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReassignmentFullType.EffecDate.UdeVals }
         * 
         * 
         * @return
         *     The value of the udeVals property.
         */
        public List<ReassignmentFullType.EffecDate.UdeVals> getUdeVals() {
            if (udeVals == null) {
                udeVals = new ArrayList<>();
            }
            return this.udeVals;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>{@code
         * <complexType>
         *   <complexContent>
         *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       <sequence>
         *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DATE_FIELD1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       </sequence>
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "udeid",
            "udeval",
            "ratecode",
            "codeusage",
            "resolvedval",
            "charfield2",
            "charfield1",
            "datefield1",
            "ratebasis"
        })
        public static class UdeVals {

            @XmlElement(name = "UDEID", required = true)
            protected String udeid;
            @XmlElement(name = "UDEVAL")
            protected BigDecimal udeval;
            @XmlElement(name = "RATECODE")
            protected String ratecode;
            @XmlElement(name = "CODEUSAGE")
            protected String codeusage;
            @XmlElement(name = "RESOLVEDVAL")
            protected BigDecimal resolvedval;
            @XmlElement(name = "CHAR_FIELD2")
            protected String charfield2;
            @XmlElement(name = "CHAR_FIELD1")
            protected String charfield1;
            @XmlElement(name = "DATE_FIELD1")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar datefield1;
            @XmlElement(name = "RATE_BASIS")
            protected String ratebasis;

            /**
             * Obtiene el valor de la propiedad udeid.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUDEID() {
                return udeid;
            }

            /**
             * Define el valor de la propiedad udeid.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUDEID(String value) {
                this.udeid = value;
            }

            /**
             * Obtiene el valor de la propiedad udeval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getUDEVAL() {
                return udeval;
            }

            /**
             * Define el valor de la propiedad udeval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setUDEVAL(BigDecimal value) {
                this.udeval = value;
            }

            /**
             * Obtiene el valor de la propiedad ratecode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATECODE() {
                return ratecode;
            }

            /**
             * Define el valor de la propiedad ratecode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATECODE(String value) {
                this.ratecode = value;
            }

            /**
             * Obtiene el valor de la propiedad codeusage.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODEUSAGE() {
                return codeusage;
            }

            /**
             * Define el valor de la propiedad codeusage.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODEUSAGE(String value) {
                this.codeusage = value;
            }

            /**
             * Obtiene el valor de la propiedad resolvedval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRESOLVEDVAL() {
                return resolvedval;
            }

            /**
             * Define el valor de la propiedad resolvedval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRESOLVEDVAL(BigDecimal value) {
                this.resolvedval = value;
            }

            /**
             * Obtiene el valor de la propiedad charfield2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARFIELD2() {
                return charfield2;
            }

            /**
             * Define el valor de la propiedad charfield2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARFIELD2(String value) {
                this.charfield2 = value;
            }

            /**
             * Obtiene el valor de la propiedad charfield1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARFIELD1() {
                return charfield1;
            }

            /**
             * Define el valor de la propiedad charfield1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARFIELD1(String value) {
                this.charfield1 = value;
            }

            /**
             * Obtiene el valor de la propiedad datefield1.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDATEFIELD1() {
                return datefield1;
            }

            /**
             * Define el valor de la propiedad datefield1.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDATEFIELD1(XMLGregorianCalendar value) {
                this.datefield1 = value;
            }

            /**
             * Obtiene el valor de la propiedad ratebasis.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATEBASIS() {
                return ratebasis;
            }

            /**
             * Define el valor de la propiedad ratebasis.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATEBASIS(String value) {
                this.ratebasis = value;
            }

        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FINANCETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FINSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "seqno",
        "financetyp",
        "finsource",
        "ccy",
        "amt",
        "commentdet"
    })
    public static class Financials {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "SEQNO")
        protected BigDecimal seqno;
        @XmlElement(name = "FINANCETYP")
        protected String financetyp;
        @XmlElement(name = "FINSOURCE")
        protected String finsource;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "COMMENTDET")
        protected String commentdet;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad seqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQNO() {
            return seqno;
        }

        /**
         * Define el valor de la propiedad seqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQNO(BigDecimal value) {
            this.seqno = value;
        }

        /**
         * Obtiene el valor de la propiedad financetyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFINANCETYP() {
            return financetyp;
        }

        /**
         * Define el valor de la propiedad financetyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFINANCETYP(String value) {
            this.financetyp = value;
        }

        /**
         * Obtiene el valor de la propiedad finsource.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFINSOURCE() {
            return finsource;
        }

        /**
         * Define el valor de la propiedad finsource.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFINSOURCE(String value) {
            this.finsource = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad amt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Define el valor de la propiedad amt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Obtiene el valor de la propiedad commentdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMENTDET() {
            return commentdet;
        }

        /**
         * Define el valor de la propiedad commentdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMENTDET(String value) {
            this.commentdet = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="HOLPERDS" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "holperds"
    })
    public static class HolPeriods {

        @XmlElement(name = "HOLPERDS", required = true)
        protected String holperds;

        /**
         * Obtiene el valor de la propiedad holperds.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLPERDS() {
            return holperds;
        }

        /**
         * Define el valor de la propiedad holperds.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLPERDS(String value) {
            this.holperds = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="INTERMEDIARY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY_RATIO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "intermediarycode",
        "intermediaryname",
        "intermediaryratio"
    })
    public static class Intermediary {

        @XmlElement(name = "INTERMEDIARY_CODE")
        protected String intermediarycode;
        @XmlElement(name = "INTERMEDIARYNAME")
        protected String intermediaryname;
        @XmlElement(name = "INTERMEDIARY_RATIO")
        protected BigDecimal intermediaryratio;

        /**
         * Obtiene el valor de la propiedad intermediarycode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARYCODE() {
            return intermediarycode;
        }

        /**
         * Define el valor de la propiedad intermediarycode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARYCODE(String value) {
            this.intermediarycode = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediaryname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARYNAME() {
            return intermediaryname;
        }

        /**
         * Define el valor de la propiedad intermediaryname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARYNAME(String value) {
            this.intermediaryname = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediaryratio.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTERMEDIARYRATIO() {
            return intermediaryratio;
        }

        /**
         * Define el valor de la propiedad intermediaryratio.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTERMEDIARYRATIO(BigDecimal value) {
            this.intermediaryratio = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="IRR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ACQTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CURNPVACCR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CALCNPV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NPVCALCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "effdt",
        "irr",
        "accramt",
        "npv",
        "acqtyp",
        "curnpvaccr",
        "calcnpv",
        "npvcalcdt"
    })
    public static class Irr {

        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "IRR")
        protected BigDecimal irr;
        @XmlElement(name = "ACCRAMT")
        protected BigDecimal accramt;
        @XmlElement(name = "NPV")
        protected BigDecimal npv;
        @XmlElement(name = "ACQTYP")
        protected String acqtyp;
        @XmlElement(name = "CURNPVACCR")
        protected BigDecimal curnpvaccr;
        @XmlElement(name = "CALCNPV")
        protected BigDecimal calcnpv;
        @XmlElement(name = "NPVCALCDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar npvcalcdt;

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

        /**
         * Obtiene el valor de la propiedad irr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getIRR() {
            return irr;
        }

        /**
         * Define el valor de la propiedad irr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setIRR(BigDecimal value) {
            this.irr = value;
        }

        /**
         * Obtiene el valor de la propiedad accramt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRAMT() {
            return accramt;
        }

        /**
         * Define el valor de la propiedad accramt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRAMT(BigDecimal value) {
            this.accramt = value;
        }

        /**
         * Obtiene el valor de la propiedad npv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNPV() {
            return npv;
        }

        /**
         * Define el valor de la propiedad npv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNPV(BigDecimal value) {
            this.npv = value;
        }

        /**
         * Obtiene el valor de la propiedad acqtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACQTYP() {
            return acqtyp;
        }

        /**
         * Define el valor de la propiedad acqtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACQTYP(String value) {
            this.acqtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad curnpvaccr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCURNPVACCR() {
            return curnpvaccr;
        }

        /**
         * Define el valor de la propiedad curnpvaccr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCURNPVACCR(BigDecimal value) {
            this.curnpvaccr = value;
        }

        /**
         * Obtiene el valor de la propiedad calcnpv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCALCNPV() {
            return calcnpv;
        }

        /**
         * Define el valor de la propiedad calcnpv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCALCNPV(BigDecimal value) {
            this.calcnpv = value;
        }

        /**
         * Obtiene el valor de la propiedad npvcalcdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNPVCALCDT() {
            return npvcalcdt;
        }

        /**
         * Define el valor de la propiedad npvcalcdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNPVCALCDT(XMLGregorianCalendar value) {
            this.npvcalcdt = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMMENTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "seqno",
        "liabtyp",
        "acctyp",
        "ccy",
        "amt",
        "freq",
        "bal",
        "commentdet"
    })
    public static class Liabilities {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "SEQNO")
        protected BigDecimal seqno;
        @XmlElement(name = "LIABTYP")
        protected String liabtyp;
        @XmlElement(name = "ACCTYP")
        protected String acctyp;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "FREQ")
        protected String freq;
        @XmlElement(name = "BAL")
        protected BigDecimal bal;
        @XmlElement(name = "COMMENTDET")
        protected String commentdet;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad seqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQNO() {
            return seqno;
        }

        /**
         * Define el valor de la propiedad seqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQNO(BigDecimal value) {
            this.seqno = value;
        }

        /**
         * Obtiene el valor de la propiedad liabtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABTYP() {
            return liabtyp;
        }

        /**
         * Define el valor de la propiedad liabtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABTYP(String value) {
            this.liabtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad acctyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCTYP() {
            return acctyp;
        }

        /**
         * Define el valor de la propiedad acctyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCTYP(String value) {
            this.acctyp = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad amt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Define el valor de la propiedad amt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Obtiene el valor de la propiedad freq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQ() {
            return freq;
        }

        /**
         * Define el valor de la propiedad freq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQ(String value) {
            this.freq = value;
        }

        /**
         * Obtiene el valor de la propiedad bal.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBAL() {
            return bal;
        }

        /**
         * Define el valor de la propiedad bal.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBAL(BigDecimal value) {
            this.bal = value;
        }

        /**
         * Obtiene el valor de la propiedad commentdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMENTDET() {
            return commentdet;
        }

        /**
         * Define el valor de la propiedad commentdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMENTDET(String value) {
            this.commentdet = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINKCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTBLKNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONVERTLINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONVERTPAIDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKED_PERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "brn",
        "linktyp",
        "linkrefno",
        "linkccy",
        "linkamt",
        "amtblkno",
        "custid",
        "linkbrn",
        "linkseqno",
        "exrate",
        "convertlinkamt",
        "convertpaidamt",
        "linkedpercent"
    })
    public static class Linkages {

        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "LINKTYP", required = true)
        protected String linktyp;
        @XmlElement(name = "LINKREFNO", required = true)
        protected String linkrefno;
        @XmlElement(name = "LINKCCY")
        protected String linkccy;
        @XmlElement(name = "LINKAMT")
        protected BigDecimal linkamt;
        @XmlElement(name = "AMTBLKNO")
        protected String amtblkno;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "LINKBRN")
        protected String linkbrn;
        @XmlElement(name = "LINKSEQNO")
        protected BigDecimal linkseqno;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "CONVERTLINKAMT")
        protected BigDecimal convertlinkamt;
        @XmlElement(name = "CONVERTPAIDAMT")
        protected BigDecimal convertpaidamt;
        @XmlElement(name = "LINKED_PERCENT")
        protected BigDecimal linkedpercent;

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad linktyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKTYP() {
            return linktyp;
        }

        /**
         * Define el valor de la propiedad linktyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKTYP(String value) {
            this.linktyp = value;
        }

        /**
         * Obtiene el valor de la propiedad linkrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKREFNO() {
            return linkrefno;
        }

        /**
         * Define el valor de la propiedad linkrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKREFNO(String value) {
            this.linkrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKCCY() {
            return linkccy;
        }

        /**
         * Define el valor de la propiedad linkccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKCCY(String value) {
            this.linkccy = value;
        }

        /**
         * Obtiene el valor de la propiedad linkamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAMT() {
            return linkamt;
        }

        /**
         * Define el valor de la propiedad linkamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAMT(BigDecimal value) {
            this.linkamt = value;
        }

        /**
         * Obtiene el valor de la propiedad amtblkno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMTBLKNO() {
            return amtblkno;
        }

        /**
         * Define el valor de la propiedad amtblkno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMTBLKNO(String value) {
            this.amtblkno = value;
        }

        /**
         * Obtiene el valor de la propiedad custid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTID() {
            return custid;
        }

        /**
         * Define el valor de la propiedad custid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTID(String value) {
            this.custid = value;
        }

        /**
         * Obtiene el valor de la propiedad linkbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKBRN() {
            return linkbrn;
        }

        /**
         * Define el valor de la propiedad linkbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKBRN(String value) {
            this.linkbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad linkseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKSEQNO() {
            return linkseqno;
        }

        /**
         * Define el valor de la propiedad linkseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKSEQNO(BigDecimal value) {
            this.linkseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad exrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXRATE() {
            return exrate;
        }

        /**
         * Define el valor de la propiedad exrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXRATE(BigDecimal value) {
            this.exrate = value;
        }

        /**
         * Obtiene el valor de la propiedad convertlinkamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONVERTLINKAMT() {
            return convertlinkamt;
        }

        /**
         * Define el valor de la propiedad convertlinkamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONVERTLINKAMT(BigDecimal value) {
            this.convertlinkamt = value;
        }

        /**
         * Obtiene el valor de la propiedad convertpaidamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONVERTPAIDAMT() {
            return convertpaidamt;
        }

        /**
         * Define el valor de la propiedad convertpaidamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONVERTPAIDAMT(BigDecimal value) {
            this.convertpaidamt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedpercent.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDPERCENT() {
            return linkedpercent;
        }

        /**
         * Define el valor de la propiedad linkedpercent.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDPERCENT(BigDecimal value) {
            this.linkedpercent = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INCOMETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "seqno",
        "incometyp",
        "ccy",
        "amt",
        "freq"
    })
    public static class OtherIncome {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "SEQNO")
        protected BigDecimal seqno;
        @XmlElement(name = "INCOMETYP")
        protected String incometyp;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "FREQ")
        protected String freq;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad seqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQNO() {
            return seqno;
        }

        /**
         * Define el valor de la propiedad seqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQNO(BigDecimal value) {
            this.seqno = value;
        }

        /**
         * Obtiene el valor de la propiedad incometyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCOMETYP() {
            return incometyp;
        }

        /**
         * Define el valor de la propiedad incometyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCOMETYP(String value) {
            this.incometyp = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad amt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMT() {
            return amt;
        }

        /**
         * Define el valor de la propiedad amt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMT(BigDecimal value) {
            this.amt = value;
        }

        /**
         * Obtiene el valor de la propiedad freq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQ() {
            return freq;
        }

        /**
         * Define el valor de la propiedad freq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQ(String value) {
            this.freq = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RESPONSIBILITY" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LIABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABILITYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EFFECDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "custid",
        "custname",
        "responsibility",
        "liability",
        "liabilityamt",
        "effecdate"
    })
    public static class OthrApplicants {

        @XmlElement(name = "CUSTID", required = true)
        protected String custid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "RESPONSIBILITY", required = true)
        protected String responsibility;
        @XmlElement(name = "LIABILITY")
        protected BigDecimal liability;
        @XmlElement(name = "LIABILITYAMT")
        protected BigDecimal liabilityamt;
        @XmlElement(name = "EFFECDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effecdate;

        /**
         * Obtiene el valor de la propiedad custid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTID() {
            return custid;
        }

        /**
         * Define el valor de la propiedad custid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTID(String value) {
            this.custid = value;
        }

        /**
         * Obtiene el valor de la propiedad custname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTNAME() {
            return custname;
        }

        /**
         * Define el valor de la propiedad custname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTNAME(String value) {
            this.custname = value;
        }

        /**
         * Obtiene el valor de la propiedad responsibility.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRESPONSIBILITY() {
            return responsibility;
        }

        /**
         * Define el valor de la propiedad responsibility.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRESPONSIBILITY(String value) {
            this.responsibility = value;
        }

        /**
         * Obtiene el valor de la propiedad liability.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABILITY() {
            return liability;
        }

        /**
         * Define el valor de la propiedad liability.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABILITY(BigDecimal value) {
            this.liability = value;
        }

        /**
         * Obtiene el valor de la propiedad liabilityamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABILITYAMT() {
            return liabilityamt;
        }

        /**
         * Define el valor de la propiedad liabilityamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABILITYAMT(BigDecimal value) {
            this.liabilityamt = value;
        }

        /**
         * Obtiene el valor de la propiedad effecdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFECDATE() {
            return effecdate;
        }

        /**
         * Define el valor de la propiedad effecdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFECDATE(XMLGregorianCalendar value) {
            this.effecdate = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="BENCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PROMOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROMOID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "bencif",
        "priority",
        "promotyp",
        "promoid"
    })
    public static class Promotions {

        @XmlElement(name = "BENCIF")
        protected String bencif;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "PROMOTYP")
        protected String promotyp;
        @XmlElement(name = "PROMOID")
        protected String promoid;

        /**
         * Obtiene el valor de la propiedad bencif.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENCIF() {
            return bencif;
        }

        /**
         * Define el valor de la propiedad bencif.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENCIF(String value) {
            this.bencif = value;
        }

        /**
         * Obtiene el valor de la propiedad priority.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRIORITY() {
            return priority;
        }

        /**
         * Define el valor de la propiedad priority.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRIORITY(BigDecimal value) {
            this.priority = value;
        }

        /**
         * Obtiene el valor de la propiedad promotyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOTYP() {
            return promotyp;
        }

        /**
         * Define el valor de la propiedad promotyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOTYP(String value) {
            this.promotyp = value;
        }

        /**
         * Obtiene el valor de la propiedad promoid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOID() {
            return promoid;
        }

        /**
         * Define el valor de la propiedad promoid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOID(String value) {
            this.promoid = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "remark1",
        "remark2",
        "remark3",
        "remark4",
        "remark5",
        "remark6",
        "remark7",
        "remark8",
        "remark9",
        "remark10"
    })
    public static class Remarks {

        @XmlElement(name = "REMARK1")
        protected String remark1;
        @XmlElement(name = "REMARK2")
        protected String remark2;
        @XmlElement(name = "REMARK3")
        protected String remark3;
        @XmlElement(name = "REMARK4")
        protected String remark4;
        @XmlElement(name = "REMARK5")
        protected String remark5;
        @XmlElement(name = "REMARK6")
        protected String remark6;
        @XmlElement(name = "REMARK7")
        protected String remark7;
        @XmlElement(name = "REMARK8")
        protected String remark8;
        @XmlElement(name = "REMARK9")
        protected String remark9;
        @XmlElement(name = "REMARK10")
        protected String remark10;

        /**
         * Obtiene el valor de la propiedad remark1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK1() {
            return remark1;
        }

        /**
         * Define el valor de la propiedad remark1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK1(String value) {
            this.remark1 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK2() {
            return remark2;
        }

        /**
         * Define el valor de la propiedad remark2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK2(String value) {
            this.remark2 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK3() {
            return remark3;
        }

        /**
         * Define el valor de la propiedad remark3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK3(String value) {
            this.remark3 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK4() {
            return remark4;
        }

        /**
         * Define el valor de la propiedad remark4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK4(String value) {
            this.remark4 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK5() {
            return remark5;
        }

        /**
         * Define el valor de la propiedad remark5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK5(String value) {
            this.remark5 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK6() {
            return remark6;
        }

        /**
         * Define el valor de la propiedad remark6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK6(String value) {
            this.remark6 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK7() {
            return remark7;
        }

        /**
         * Define el valor de la propiedad remark7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK7(String value) {
            this.remark7 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK8() {
            return remark8;
        }

        /**
         * Define el valor de la propiedad remark8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK8(String value) {
            this.remark8 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK9() {
            return remark9;
        }

        /**
         * Define el valor de la propiedad remark9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK9(String value) {
            this.remark9 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK10() {
            return remark10;
        }

        /**
         * Define el valor de la propiedad remark10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK10(String value) {
            this.remark10 = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "compname"
    })
    public static class RollComp {

        @XmlElement(name = "COMPNAME", required = true)
        protected String compname;

        /**
         * Obtiene el valor de la propiedad compname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Define el valor de la propiedad compname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRNSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OURCORRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST1CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST2CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST3CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST4CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST5CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "accno",
        "brncode",
        "acccy",
        "trnstyp",
        "covrreq",
        "chrgdet",
        "ourcorresp",
        "recvr",
        "intriminst1",
        "intriminst2",
        "intriminst3",
        "intriminst4",
        "intriminst5",
        "rcvrcorresp1",
        "rcvrcorresp2",
        "rcvrcorresp3",
        "rcvrcorresp4",
        "rcvrcorresp5",
        "intrmdry1",
        "intrmdry2",
        "intrmdry3",
        "intrmdry4",
        "intrmdry5",
        "accinst1",
        "accinst2",
        "accinst3",
        "accinst4",
        "accinst5",
        "pymtdtls1",
        "pymtdtls2",
        "pymtdtls3",
        "pymtdtls4",
        "sndrrcvrinfo1",
        "sndrrcvrinfo2",
        "sndrrcvrinfo3",
        "sndrrcvrinfo4",
        "sndrrcvrinfo5",
        "sndrrcvrinfo6",
        "ordrinstutn1",
        "ordrinstutn2",
        "ordrinstutn3",
        "ordrinstutn4",
        "ordrinstutn5",
        "ordrcust1",
        "ordrcust2",
        "ordrcust3",
        "ordrcust4",
        "ordrcust5",
        "bnfinstutn1",
        "bnfinstutn2",
        "bnfinstutn3",
        "bnfinstutn4",
        "bnfinstutn5",
        "ultbenf1",
        "ultbenf2",
        "ultbenf3",
        "ultbenf4",
        "ultbenf5",
        "bnfinst1CVR",
        "bnfinst2CVR",
        "bnfinst3CVR",
        "bnfinst4CVR",
        "bnfinst5CVR"
    })
    public static class Swift {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRNCODE")
        protected String brncode;
        @XmlElement(name = "ACCCY")
        protected String acccy;
        @XmlElement(name = "TRNSTYP")
        protected String trnstyp;
        @XmlElement(name = "COVRREQ")
        protected String covrreq;
        @XmlElement(name = "CHRGDET")
        protected String chrgdet;
        @XmlElement(name = "OURCORRESP")
        protected String ourcorresp;
        @XmlElement(name = "RECVR")
        protected String recvr;
        @XmlElement(name = "INTRIMINST1")
        protected String intriminst1;
        @XmlElement(name = "INTRIMINST2")
        protected String intriminst2;
        @XmlElement(name = "INTRIMINST3")
        protected String intriminst3;
        @XmlElement(name = "INTRIMINST4")
        protected String intriminst4;
        @XmlElement(name = "INTRIMINST5")
        protected String intriminst5;
        @XmlElement(name = "RCVRCORRESP1")
        protected String rcvrcorresp1;
        @XmlElement(name = "RCVRCORRESP2")
        protected String rcvrcorresp2;
        @XmlElement(name = "RCVRCORRESP3")
        protected String rcvrcorresp3;
        @XmlElement(name = "RCVRCORRESP4")
        protected String rcvrcorresp4;
        @XmlElement(name = "RCVRCORRESP5")
        protected String rcvrcorresp5;
        @XmlElement(name = "INTRMDRY1")
        protected String intrmdry1;
        @XmlElement(name = "INTRMDRY2")
        protected String intrmdry2;
        @XmlElement(name = "INTRMDRY3")
        protected String intrmdry3;
        @XmlElement(name = "INTRMDRY4")
        protected String intrmdry4;
        @XmlElement(name = "INTRMDRY5")
        protected String intrmdry5;
        @XmlElement(name = "ACCINST1")
        protected String accinst1;
        @XmlElement(name = "ACCINST2")
        protected String accinst2;
        @XmlElement(name = "ACCINST3")
        protected String accinst3;
        @XmlElement(name = "ACCINST4")
        protected String accinst4;
        @XmlElement(name = "ACCINST5")
        protected String accinst5;
        @XmlElement(name = "PYMTDTLS1")
        protected String pymtdtls1;
        @XmlElement(name = "PYMTDTLS2")
        protected String pymtdtls2;
        @XmlElement(name = "PYMTDTLS3")
        protected String pymtdtls3;
        @XmlElement(name = "PYMTDTLS4")
        protected String pymtdtls4;
        @XmlElement(name = "SNDRRCVRINFO1")
        protected String sndrrcvrinfo1;
        @XmlElement(name = "SNDRRCVRINFO2")
        protected String sndrrcvrinfo2;
        @XmlElement(name = "SNDRRCVRINFO3")
        protected String sndrrcvrinfo3;
        @XmlElement(name = "SNDRRCVRINFO4")
        protected String sndrrcvrinfo4;
        @XmlElement(name = "SNDRRCVRINFO5")
        protected String sndrrcvrinfo5;
        @XmlElement(name = "SNDRRCVRINFO6")
        protected String sndrrcvrinfo6;
        @XmlElement(name = "ORDRINSTUTN1")
        protected String ordrinstutn1;
        @XmlElement(name = "ORDRINSTUTN2")
        protected String ordrinstutn2;
        @XmlElement(name = "ORDRINSTUTN3")
        protected String ordrinstutn3;
        @XmlElement(name = "ORDRINSTUTN4")
        protected String ordrinstutn4;
        @XmlElement(name = "ORDRINSTUTN5")
        protected String ordrinstutn5;
        @XmlElement(name = "ORDRCUST1")
        protected String ordrcust1;
        @XmlElement(name = "ORDRCUST2")
        protected String ordrcust2;
        @XmlElement(name = "ORDRCUST3")
        protected String ordrcust3;
        @XmlElement(name = "ORDRCUST4")
        protected String ordrcust4;
        @XmlElement(name = "ORDRCUST5")
        protected String ordrcust5;
        @XmlElement(name = "BNFINSTUTN1")
        protected String bnfinstutn1;
        @XmlElement(name = "BNFINSTUTN2")
        protected String bnfinstutn2;
        @XmlElement(name = "BNFINSTUTN3")
        protected String bnfinstutn3;
        @XmlElement(name = "BNFINSTUTN4")
        protected String bnfinstutn4;
        @XmlElement(name = "BNFINSTUTN5")
        protected String bnfinstutn5;
        @XmlElement(name = "ULTBENF1")
        protected String ultbenf1;
        @XmlElement(name = "ULTBENF2")
        protected String ultbenf2;
        @XmlElement(name = "ULTBENF3")
        protected String ultbenf3;
        @XmlElement(name = "ULTBENF4")
        protected String ultbenf4;
        @XmlElement(name = "ULTBENF5")
        protected String ultbenf5;
        @XmlElement(name = "BNFINST1CVR")
        protected String bnfinst1CVR;
        @XmlElement(name = "BNFINST2CVR")
        protected String bnfinst2CVR;
        @XmlElement(name = "BNFINST3CVR")
        protected String bnfinst3CVR;
        @XmlElement(name = "BNFINST4CVR")
        protected String bnfinst4CVR;
        @XmlElement(name = "BNFINST5CVR")
        protected String bnfinst5CVR;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brncode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRNCODE() {
            return brncode;
        }

        /**
         * Define el valor de la propiedad brncode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRNCODE(String value) {
            this.brncode = value;
        }

        /**
         * Obtiene el valor de la propiedad acccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCY() {
            return acccy;
        }

        /**
         * Define el valor de la propiedad acccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCY(String value) {
            this.acccy = value;
        }

        /**
         * Obtiene el valor de la propiedad trnstyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRNSTYP() {
            return trnstyp;
        }

        /**
         * Define el valor de la propiedad trnstyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRNSTYP(String value) {
            this.trnstyp = value;
        }

        /**
         * Obtiene el valor de la propiedad covrreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVRREQ() {
            return covrreq;
        }

        /**
         * Define el valor de la propiedad covrreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVRREQ(String value) {
            this.covrreq = value;
        }

        /**
         * Obtiene el valor de la propiedad chrgdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGDET() {
            return chrgdet;
        }

        /**
         * Define el valor de la propiedad chrgdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGDET(String value) {
            this.chrgdet = value;
        }

        /**
         * Obtiene el valor de la propiedad ourcorresp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOURCORRESP() {
            return ourcorresp;
        }

        /**
         * Define el valor de la propiedad ourcorresp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOURCORRESP(String value) {
            this.ourcorresp = value;
        }

        /**
         * Obtiene el valor de la propiedad recvr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECVR() {
            return recvr;
        }

        /**
         * Define el valor de la propiedad recvr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECVR(String value) {
            this.recvr = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST1() {
            return intriminst1;
        }

        /**
         * Define el valor de la propiedad intriminst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST1(String value) {
            this.intriminst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST2() {
            return intriminst2;
        }

        /**
         * Define el valor de la propiedad intriminst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST2(String value) {
            this.intriminst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST3() {
            return intriminst3;
        }

        /**
         * Define el valor de la propiedad intriminst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST3(String value) {
            this.intriminst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST4() {
            return intriminst4;
        }

        /**
         * Define el valor de la propiedad intriminst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST4(String value) {
            this.intriminst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST5() {
            return intriminst5;
        }

        /**
         * Define el valor de la propiedad intriminst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST5(String value) {
            this.intriminst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP1() {
            return rcvrcorresp1;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP1(String value) {
            this.rcvrcorresp1 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP2() {
            return rcvrcorresp2;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP2(String value) {
            this.rcvrcorresp2 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP3() {
            return rcvrcorresp3;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP3(String value) {
            this.rcvrcorresp3 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP4() {
            return rcvrcorresp4;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP4(String value) {
            this.rcvrcorresp4 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP5() {
            return rcvrcorresp5;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP5(String value) {
            this.rcvrcorresp5 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY1() {
            return intrmdry1;
        }

        /**
         * Define el valor de la propiedad intrmdry1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY1(String value) {
            this.intrmdry1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY2() {
            return intrmdry2;
        }

        /**
         * Define el valor de la propiedad intrmdry2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY2(String value) {
            this.intrmdry2 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY3() {
            return intrmdry3;
        }

        /**
         * Define el valor de la propiedad intrmdry3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY3(String value) {
            this.intrmdry3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY4() {
            return intrmdry4;
        }

        /**
         * Define el valor de la propiedad intrmdry4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY4(String value) {
            this.intrmdry4 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY5() {
            return intrmdry5;
        }

        /**
         * Define el valor de la propiedad intrmdry5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY5(String value) {
            this.intrmdry5 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST1() {
            return accinst1;
        }

        /**
         * Define el valor de la propiedad accinst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST1(String value) {
            this.accinst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST2() {
            return accinst2;
        }

        /**
         * Define el valor de la propiedad accinst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST2(String value) {
            this.accinst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST3() {
            return accinst3;
        }

        /**
         * Define el valor de la propiedad accinst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST3(String value) {
            this.accinst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST4() {
            return accinst4;
        }

        /**
         * Define el valor de la propiedad accinst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST4(String value) {
            this.accinst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST5() {
            return accinst5;
        }

        /**
         * Define el valor de la propiedad accinst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST5(String value) {
            this.accinst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS1() {
            return pymtdtls1;
        }

        /**
         * Define el valor de la propiedad pymtdtls1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS1(String value) {
            this.pymtdtls1 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS2() {
            return pymtdtls2;
        }

        /**
         * Define el valor de la propiedad pymtdtls2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS2(String value) {
            this.pymtdtls2 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS3() {
            return pymtdtls3;
        }

        /**
         * Define el valor de la propiedad pymtdtls3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS3(String value) {
            this.pymtdtls3 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS4() {
            return pymtdtls4;
        }

        /**
         * Define el valor de la propiedad pymtdtls4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS4(String value) {
            this.pymtdtls4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO1() {
            return sndrrcvrinfo1;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO1(String value) {
            this.sndrrcvrinfo1 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO2() {
            return sndrrcvrinfo2;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO2(String value) {
            this.sndrrcvrinfo2 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO3() {
            return sndrrcvrinfo3;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO3(String value) {
            this.sndrrcvrinfo3 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO4() {
            return sndrrcvrinfo4;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO4(String value) {
            this.sndrrcvrinfo4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO5() {
            return sndrrcvrinfo5;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO5(String value) {
            this.sndrrcvrinfo5 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO6() {
            return sndrrcvrinfo6;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO6(String value) {
            this.sndrrcvrinfo6 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN1() {
            return ordrinstutn1;
        }

        /**
         * Define el valor de la propiedad ordrinstutn1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN1(String value) {
            this.ordrinstutn1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN2() {
            return ordrinstutn2;
        }

        /**
         * Define el valor de la propiedad ordrinstutn2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN2(String value) {
            this.ordrinstutn2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN3() {
            return ordrinstutn3;
        }

        /**
         * Define el valor de la propiedad ordrinstutn3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN3(String value) {
            this.ordrinstutn3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN4() {
            return ordrinstutn4;
        }

        /**
         * Define el valor de la propiedad ordrinstutn4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN4(String value) {
            this.ordrinstutn4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN5() {
            return ordrinstutn5;
        }

        /**
         * Define el valor de la propiedad ordrinstutn5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN5(String value) {
            this.ordrinstutn5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST1() {
            return ordrcust1;
        }

        /**
         * Define el valor de la propiedad ordrcust1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST1(String value) {
            this.ordrcust1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST2() {
            return ordrcust2;
        }

        /**
         * Define el valor de la propiedad ordrcust2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST2(String value) {
            this.ordrcust2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST3() {
            return ordrcust3;
        }

        /**
         * Define el valor de la propiedad ordrcust3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST3(String value) {
            this.ordrcust3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST4() {
            return ordrcust4;
        }

        /**
         * Define el valor de la propiedad ordrcust4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST4(String value) {
            this.ordrcust4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST5() {
            return ordrcust5;
        }

        /**
         * Define el valor de la propiedad ordrcust5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST5(String value) {
            this.ordrcust5 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN1() {
            return bnfinstutn1;
        }

        /**
         * Define el valor de la propiedad bnfinstutn1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN1(String value) {
            this.bnfinstutn1 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN2() {
            return bnfinstutn2;
        }

        /**
         * Define el valor de la propiedad bnfinstutn2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN2(String value) {
            this.bnfinstutn2 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN3() {
            return bnfinstutn3;
        }

        /**
         * Define el valor de la propiedad bnfinstutn3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN3(String value) {
            this.bnfinstutn3 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN4() {
            return bnfinstutn4;
        }

        /**
         * Define el valor de la propiedad bnfinstutn4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN4(String value) {
            this.bnfinstutn4 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN5() {
            return bnfinstutn5;
        }

        /**
         * Define el valor de la propiedad bnfinstutn5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN5(String value) {
            this.bnfinstutn5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF1() {
            return ultbenf1;
        }

        /**
         * Define el valor de la propiedad ultbenf1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF1(String value) {
            this.ultbenf1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF2() {
            return ultbenf2;
        }

        /**
         * Define el valor de la propiedad ultbenf2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF2(String value) {
            this.ultbenf2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF3() {
            return ultbenf3;
        }

        /**
         * Define el valor de la propiedad ultbenf3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF3(String value) {
            this.ultbenf3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF4() {
            return ultbenf4;
        }

        /**
         * Define el valor de la propiedad ultbenf4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF4(String value) {
            this.ultbenf4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF5() {
            return ultbenf5;
        }

        /**
         * Define el valor de la propiedad ultbenf5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF5(String value) {
            this.ultbenf5 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst1CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST1CVR() {
            return bnfinst1CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst1CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST1CVR(String value) {
            this.bnfinst1CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst2CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST2CVR() {
            return bnfinst2CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst2CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST2CVR(String value) {
            this.bnfinst2CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst3CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST3CVR() {
            return bnfinst3CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst3CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST3CVR(String value) {
            this.bnfinst3CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst4CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST4CVR() {
            return bnfinst4CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst4CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST4CVR(String value) {
            this.bnfinst4CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst5CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST5CVR() {
            return bnfinst5CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst5CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST5CVR(String value) {
            this.bnfinst5CVR = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="PERIODSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PERIODENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "periodstdt",
        "periodenddt"
    })
    public static class UdeRateDate {

        @XmlElement(name = "PERIODSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodstdt;
        @XmlElement(name = "PERIODENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodenddt;

        /**
         * Obtiene el valor de la propiedad periodstdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODSTDT() {
            return periodstdt;
        }

        /**
         * Define el valor de la propiedad periodstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODSTDT(XMLGregorianCalendar value) {
            this.periodstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad periodenddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODENDDT() {
            return periodenddt;
        }

        /**
         * Define el valor de la propiedad periodenddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODENDDT(XMLGregorianCalendar value) {
            this.periodenddt = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="FLDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDDATE6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDATE7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "fldchar1",
        "fldchar2",
        "fldchar6",
        "fldchar7",
        "fldchar8",
        "fldchar9",
        "fldchar10",
        "flddate6",
        "flddate7"
    })
    public static class Udf {

        @XmlElement(name = "FLDCHAR1")
        protected String fldchar1;
        @XmlElement(name = "FLDCHAR2")
        protected String fldchar2;
        @XmlElement(name = "FLDCHAR6")
        protected String fldchar6;
        @XmlElement(name = "FLDCHAR7")
        protected String fldchar7;
        @XmlElement(name = "FLDCHAR8")
        protected String fldchar8;
        @XmlElement(name = "FLDCHAR9")
        protected String fldchar9;
        @XmlElement(name = "FLDCHAR10")
        protected String fldchar10;
        @XmlElement(name = "FLDDATE6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddate6;
        @XmlElement(name = "FLDDATE7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddate7;

        /**
         * Obtiene el valor de la propiedad fldchar1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR1() {
            return fldchar1;
        }

        /**
         * Define el valor de la propiedad fldchar1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR1(String value) {
            this.fldchar1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR2() {
            return fldchar2;
        }

        /**
         * Define el valor de la propiedad fldchar2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR2(String value) {
            this.fldchar2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR6() {
            return fldchar6;
        }

        /**
         * Define el valor de la propiedad fldchar6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR6(String value) {
            this.fldchar6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR7() {
            return fldchar7;
        }

        /**
         * Define el valor de la propiedad fldchar7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR7(String value) {
            this.fldchar7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR8() {
            return fldchar8;
        }

        /**
         * Define el valor de la propiedad fldchar8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR8(String value) {
            this.fldchar8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR9() {
            return fldchar9;
        }

        /**
         * Define el valor de la propiedad fldchar9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR9(String value) {
            this.fldchar9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR10() {
            return fldchar10;
        }

        /**
         * Define el valor de la propiedad fldchar10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR10(String value) {
            this.fldchar10 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddate6.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDATE6() {
            return flddate6;
        }

        /**
         * Define el valor de la propiedad flddate6.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDATE6(XMLGregorianCalendar value) {
            this.flddate6 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddate7.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDATE7() {
            return flddate7;
        }

        /**
         * Define el valor de la propiedad flddate7.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDATE7(XMLGregorianCalendar value) {
            this.flddate7 = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="DESCCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR37" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "descchar1",
        "descchar2",
        "descchar3",
        "descchar4",
        "descchar5",
        "descchar6",
        "descchar7",
        "descchar8",
        "descchar9",
        "descchar10",
        "descchar11",
        "descchar12",
        "descchar13",
        "descchar14",
        "descchar15",
        "descchar16",
        "descchar17",
        "descchar18",
        "descchar19",
        "descchar20",
        "descchar22",
        "descchar23",
        "descchar24",
        "descchar25",
        "descchar26",
        "descchar27",
        "descchar28",
        "descchar29",
        "descchar30",
        "descchar31",
        "descchar32",
        "descchar33",
        "descchar34",
        "descchar36",
        "descchar37",
        "descchar38",
        "descchar39",
        "descchar40",
        "descchar41",
        "descchar42",
        "descchar43",
        "descchar45",
        "descchar46",
        "descchar47",
        "descchar48",
        "descchar49"
    })
    public static class UdfOthers {

        @XmlElement(name = "DESCCHAR1")
        protected String descchar1;
        @XmlElement(name = "DESCCHAR2")
        protected String descchar2;
        @XmlElement(name = "DESCCHAR3")
        protected String descchar3;
        @XmlElement(name = "DESCCHAR4")
        protected String descchar4;
        @XmlElement(name = "DESCCHAR5")
        protected String descchar5;
        @XmlElement(name = "DESCCHAR6")
        protected String descchar6;
        @XmlElement(name = "DESCCHAR7")
        protected String descchar7;
        @XmlElement(name = "DESCCHAR8")
        protected String descchar8;
        @XmlElement(name = "DESCCHAR9")
        protected String descchar9;
        @XmlElement(name = "DESCCHAR10")
        protected String descchar10;
        @XmlElement(name = "DESCCHAR11")
        protected String descchar11;
        @XmlElement(name = "DESCCHAR12")
        protected String descchar12;
        @XmlElement(name = "DESCCHAR13")
        protected String descchar13;
        @XmlElement(name = "DESCCHAR14")
        protected String descchar14;
        @XmlElement(name = "DESCCHAR15")
        protected String descchar15;
        @XmlElement(name = "DESCCHAR16")
        protected String descchar16;
        @XmlElement(name = "DESCCHAR17")
        protected String descchar17;
        @XmlElement(name = "DESCCHAR18")
        protected String descchar18;
        @XmlElement(name = "DESCCHAR19")
        protected String descchar19;
        @XmlElement(name = "DESCCHAR20")
        protected String descchar20;
        @XmlElement(name = "DESCCHAR22")
        protected String descchar22;
        @XmlElement(name = "DESCCHAR23")
        protected String descchar23;
        @XmlElement(name = "DESCCHAR24")
        protected String descchar24;
        @XmlElement(name = "DESCCHAR25")
        protected String descchar25;
        @XmlElement(name = "DESCCHAR26")
        protected String descchar26;
        @XmlElement(name = "DESCCHAR27")
        protected String descchar27;
        @XmlElement(name = "DESCCHAR28")
        protected String descchar28;
        @XmlElement(name = "DESCCHAR29")
        protected String descchar29;
        @XmlElement(name = "DESCCHAR30")
        protected String descchar30;
        @XmlElement(name = "DESCCHAR31")
        protected String descchar31;
        @XmlElement(name = "DESCCHAR32")
        protected String descchar32;
        @XmlElement(name = "DESCCHAR33")
        protected String descchar33;
        @XmlElement(name = "DESCCHAR34")
        protected String descchar34;
        @XmlElement(name = "DESCCHAR36")
        protected String descchar36;
        @XmlElement(name = "DESCCHAR37")
        protected String descchar37;
        @XmlElement(name = "DESCCHAR38")
        protected String descchar38;
        @XmlElement(name = "DESCCHAR39")
        protected String descchar39;
        @XmlElement(name = "DESCCHAR40")
        protected String descchar40;
        @XmlElement(name = "DESCCHAR41")
        protected String descchar41;
        @XmlElement(name = "DESCCHAR42")
        protected String descchar42;
        @XmlElement(name = "DESCCHAR43")
        protected String descchar43;
        @XmlElement(name = "DESCCHAR45")
        protected String descchar45;
        @XmlElement(name = "DESCCHAR46")
        protected String descchar46;
        @XmlElement(name = "DESCCHAR47")
        protected String descchar47;
        @XmlElement(name = "DESCCHAR48")
        protected String descchar48;
        @XmlElement(name = "DESCCHAR49")
        protected String descchar49;

        /**
         * Obtiene el valor de la propiedad descchar1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR1() {
            return descchar1;
        }

        /**
         * Define el valor de la propiedad descchar1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR1(String value) {
            this.descchar1 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR2() {
            return descchar2;
        }

        /**
         * Define el valor de la propiedad descchar2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR2(String value) {
            this.descchar2 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR3() {
            return descchar3;
        }

        /**
         * Define el valor de la propiedad descchar3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR3(String value) {
            this.descchar3 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR4() {
            return descchar4;
        }

        /**
         * Define el valor de la propiedad descchar4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR4(String value) {
            this.descchar4 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR5() {
            return descchar5;
        }

        /**
         * Define el valor de la propiedad descchar5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR5(String value) {
            this.descchar5 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR6() {
            return descchar6;
        }

        /**
         * Define el valor de la propiedad descchar6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR6(String value) {
            this.descchar6 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR7() {
            return descchar7;
        }

        /**
         * Define el valor de la propiedad descchar7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR7(String value) {
            this.descchar7 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR8() {
            return descchar8;
        }

        /**
         * Define el valor de la propiedad descchar8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR8(String value) {
            this.descchar8 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR9() {
            return descchar9;
        }

        /**
         * Define el valor de la propiedad descchar9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR9(String value) {
            this.descchar9 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR10() {
            return descchar10;
        }

        /**
         * Define el valor de la propiedad descchar10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR10(String value) {
            this.descchar10 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR11() {
            return descchar11;
        }

        /**
         * Define el valor de la propiedad descchar11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR11(String value) {
            this.descchar11 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR12() {
            return descchar12;
        }

        /**
         * Define el valor de la propiedad descchar12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR12(String value) {
            this.descchar12 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar13.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR13() {
            return descchar13;
        }

        /**
         * Define el valor de la propiedad descchar13.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR13(String value) {
            this.descchar13 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar14.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR14() {
            return descchar14;
        }

        /**
         * Define el valor de la propiedad descchar14.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR14(String value) {
            this.descchar14 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar15.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR15() {
            return descchar15;
        }

        /**
         * Define el valor de la propiedad descchar15.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR15(String value) {
            this.descchar15 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar16.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR16() {
            return descchar16;
        }

        /**
         * Define el valor de la propiedad descchar16.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR16(String value) {
            this.descchar16 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar17.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR17() {
            return descchar17;
        }

        /**
         * Define el valor de la propiedad descchar17.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR17(String value) {
            this.descchar17 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar18.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR18() {
            return descchar18;
        }

        /**
         * Define el valor de la propiedad descchar18.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR18(String value) {
            this.descchar18 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar19.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR19() {
            return descchar19;
        }

        /**
         * Define el valor de la propiedad descchar19.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR19(String value) {
            this.descchar19 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar20.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR20() {
            return descchar20;
        }

        /**
         * Define el valor de la propiedad descchar20.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR20(String value) {
            this.descchar20 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar22.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR22() {
            return descchar22;
        }

        /**
         * Define el valor de la propiedad descchar22.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR22(String value) {
            this.descchar22 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar23.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR23() {
            return descchar23;
        }

        /**
         * Define el valor de la propiedad descchar23.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR23(String value) {
            this.descchar23 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar24.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR24() {
            return descchar24;
        }

        /**
         * Define el valor de la propiedad descchar24.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR24(String value) {
            this.descchar24 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar25.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR25() {
            return descchar25;
        }

        /**
         * Define el valor de la propiedad descchar25.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR25(String value) {
            this.descchar25 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar26.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR26() {
            return descchar26;
        }

        /**
         * Define el valor de la propiedad descchar26.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR26(String value) {
            this.descchar26 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar27.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR27() {
            return descchar27;
        }

        /**
         * Define el valor de la propiedad descchar27.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR27(String value) {
            this.descchar27 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar28.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR28() {
            return descchar28;
        }

        /**
         * Define el valor de la propiedad descchar28.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR28(String value) {
            this.descchar28 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar29.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR29() {
            return descchar29;
        }

        /**
         * Define el valor de la propiedad descchar29.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR29(String value) {
            this.descchar29 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar30.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR30() {
            return descchar30;
        }

        /**
         * Define el valor de la propiedad descchar30.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR30(String value) {
            this.descchar30 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar31.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR31() {
            return descchar31;
        }

        /**
         * Define el valor de la propiedad descchar31.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR31(String value) {
            this.descchar31 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar32.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR32() {
            return descchar32;
        }

        /**
         * Define el valor de la propiedad descchar32.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR32(String value) {
            this.descchar32 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar33.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR33() {
            return descchar33;
        }

        /**
         * Define el valor de la propiedad descchar33.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR33(String value) {
            this.descchar33 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar34.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR34() {
            return descchar34;
        }

        /**
         * Define el valor de la propiedad descchar34.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR34(String value) {
            this.descchar34 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar36.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR36() {
            return descchar36;
        }

        /**
         * Define el valor de la propiedad descchar36.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR36(String value) {
            this.descchar36 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar37.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR37() {
            return descchar37;
        }

        /**
         * Define el valor de la propiedad descchar37.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR37(String value) {
            this.descchar37 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar38.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR38() {
            return descchar38;
        }

        /**
         * Define el valor de la propiedad descchar38.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR38(String value) {
            this.descchar38 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar39.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR39() {
            return descchar39;
        }

        /**
         * Define el valor de la propiedad descchar39.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR39(String value) {
            this.descchar39 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar40.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR40() {
            return descchar40;
        }

        /**
         * Define el valor de la propiedad descchar40.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR40(String value) {
            this.descchar40 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar41.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR41() {
            return descchar41;
        }

        /**
         * Define el valor de la propiedad descchar41.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR41(String value) {
            this.descchar41 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar42.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR42() {
            return descchar42;
        }

        /**
         * Define el valor de la propiedad descchar42.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR42(String value) {
            this.descchar42 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar43.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR43() {
            return descchar43;
        }

        /**
         * Define el valor de la propiedad descchar43.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR43(String value) {
            this.descchar43 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar45.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR45() {
            return descchar45;
        }

        /**
         * Define el valor de la propiedad descchar45.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR45(String value) {
            this.descchar45 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar46.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR46() {
            return descchar46;
        }

        /**
         * Define el valor de la propiedad descchar46.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR46(String value) {
            this.descchar46 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar47.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR47() {
            return descchar47;
        }

        /**
         * Define el valor de la propiedad descchar47.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR47(String value) {
            this.descchar47 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar48.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR48() {
            return descchar48;
        }

        /**
         * Define el valor de la propiedad descchar48.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR48(String value) {
            this.descchar48 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar49.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR49() {
            return descchar49;
        }

        /**
         * Define el valor de la propiedad descchar49.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR49(String value) {
            this.descchar49 = value;
        }

    }

}
