
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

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
 * <p>Clase Java para Guarantee-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Guarantee-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="OPERCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRAKLMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRDLIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REIMTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGFRMBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDAMTCOVERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHRGCCYISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGMSTISB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHRGFRMISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCFORISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSBDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMNDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXTREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDT1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="MAXLIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="GUARNTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PURPOSEOFGUA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RULENARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRAVAIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OSLIAB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ALLOWREPAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONF_INSTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKNREVCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="URRPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGCLAIM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNDEREXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UNDRTKNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AVLDUNDRTKGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USRLCREFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USGTST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUSCNTRLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LANGUAGE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="SNCK_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SNC_CHK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ACKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRESENTATIONNARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICE_OF_REDUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OPR_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFER_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STANDARD_WORD_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STANDARD_WORD_LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COLLATERAL_PCT_OBP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AUTO_EXTN_PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTN_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FINAL_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOCAL_GUA_FINAL_EXP_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NON_EXT_NOTIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTIFICATION_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_APPL_RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_AUTO_EXTN_PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CHG_FROM_BEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CLAIM_IND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CRD_AVL_WITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXP_COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXP_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXTN_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_NOTIF_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_NOTIF_PRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_RULE_NARRAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_TRANSFERABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_TRNF_COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_CURR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYMT_RETN_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PYMT_RETN_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NO_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TYP_ACTIVITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYMT_RETN_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYTM_RETN_ADDITIONAL_DTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRINTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPRINTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTCUSTNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BACKEDBYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BASEAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BASECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BGCREATIONDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLAIMPAYMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIMPAYMENTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIMPAYEMNTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DATA1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDORSABLITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXCHANGERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ROLLDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXTENDEDMATURITYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="GUARANTEEBLKCDE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEBLOCKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUERSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPCUSTOMERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPCUSTOMERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTOLIQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SECTORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLDERBUSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLDERINSTCOMCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENBUSINESSCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENCOMPCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIMPAIDTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Party-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYCIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="Party-Other-Addresses" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Advice-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Fft-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SINGLEFFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Documents-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Clause-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Shipment-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Tracer-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TRACERCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="TRACERDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACERPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXTRACER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SENTTODATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STRTDYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LASTTRACDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Drafts" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PCTAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUCOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUCO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TELEPHNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FAXNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OPNPLCYFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICYUTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CVRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSURANCEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TELEXADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAREHOUSEADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Control-Lc" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Transdet" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FROMLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRANSAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRANSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NEWEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NEWLATSHIPMENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TRANSFER_LC_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Contract-Limits" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIMITUAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABILITY_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Goods-Details-Master" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NUM_FIELD20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Goods-Details-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Splcond-Ben" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONDITIONS_FOR_BEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Splcond-Recv" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONDITIONS_FOR_RECVBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Assignee-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="ASSIGNEE_ID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ASSIGNEE_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Terms-Conds" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Reverse" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVENTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Schedule" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clos-Settlement-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLMNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Reabj-Event" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RELATEDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSACTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Readj-Entries" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCOUNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENTFCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EVENTLCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LOGFCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LOGLCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRANSACTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="TRNREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *         <element name="Readjmaster" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RELATEDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Gl-Balances" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCOUNTGLFCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCOUNTGLLCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Print-Log" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NATIONALVALSEQNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OPERATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRINTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Pickup-Pickedup-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RUTIDCREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RUTIDPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RUTNAMECREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RUTNAMEPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Full-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Full-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Full-Type" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Full-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Full-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Full-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Full-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnMIS-Full-Type" minOccurs="0"/>
 *         <element name="Lctbs-Lccbclnk-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccbclnk-Full-Type" minOccurs="0"/>
 *         <element name="Split" type="{http://fcubs.ofss.com/service/OBTFLCService}TFSplitDtls-Full-Type" minOccurs="0"/>
 *         <element name="Bcpref" type="{http://fcubs.ofss.com/service/OBTFLCService}Bcctrprf-Full-Type" minOccurs="0"/>
 *         <element name="Brok-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Bccbrdet-Full-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Full-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Full-Type" minOccurs="0"/>
 *         <element name="ComnmsgMaster" type="{http://fcubs.ofss.com/service/OBTFLCService}ComnGrpMsg-Full-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Full-Type" minOccurs="0"/>
 *         <element name="Event" type="{http://fcubs.ofss.com/service/OBTFLCService}EvntsDetails-Full-Type" minOccurs="0"/>
 *         <element name="MMODESDTLS" type="{http://fcubs.ofss.com/service/OBTFLCService}Cscmmstl-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Guarantee-Full-Type", propOrder = {
    "latverno",
    "prdcd",
    "opercd",
    "prddesc",
    "prdtp",
    "conrefno",
    "userefno",
    "source",
    "branch",
    "traklmt",
    "prtytyp",
    "crdlin",
    "reimtyp",
    "chrgfrmben",
    "addamtcoverd",
    "days",
    "chrgccyisb",
    "chrgmstisb",
    "chrgfrmisb",
    "accforisb",
    "issbdt",
    "amndno",
    "extrefnum",
    "stopdt1",
    "contccy",
    "contamt",
    "maxliabamt",
    "issdt",
    "effdt",
    "tenor",
    "expdt",
    "expplace",
    "closdt",
    "guarntyp",
    "purposeofgua",
    "apprule",
    "rulenarrative",
    "cifid",
    "custname",
    "custtyp",
    "custrefdt",
    "custrefno",
    "settltyp",
    "settlmth",
    "creditavlwith",
    "paymntdt",
    "curravail",
    "osliab",
    "allowrepay",
    "clostyp",
    "transble",
    "confinstr",
    "remark",
    "maker",
    "makdttime",
    "chkr",
    "chkdttime",
    "authstats",
    "acknrevcd",
    "ackdt",
    "amddt",
    "urrpref",
    "chgclaim",
    "templateid",
    "underexpdt",
    "undrtknamt",
    "avldundrtkgamt",
    "usrlcreference",
    "usgtst",
    "statuscntrlcd",
    "userdefstat",
    "language",
    "snckstat",
    "lastsncchkdate",
    "ackrefno",
    "claimexpirydate",
    "claimdt",
    "desc",
    "expirytype",
    "presentationnarrative",
    "draccbrn",
    "dracccy",
    "dracc",
    "chgsdrbrn",
    "chgsdrccy",
    "chgsdracc",
    "adviceofreduction",
    "contractrefno",
    "claimindicator",
    "eventcode",
    "expirycondition",
    "eventseqno",
    "expirydate",
    "versionno",
    "issuedate",
    "extcharge",
    "ancmsg",
    "ancmsgfunction",
    "oprdesc",
    "reqconfirmparty",
    "transferconditions",
    "benacc",
    "standardwordreqd",
    "standardwordlang",
    "collateralpctobp",
    "autoextnperiod",
    "extndetails",
    "finalexpirydate",
    "localguafinalexpdate",
    "nonextnotif",
    "notificationperiod",
    "localguaapplrule",
    "localguaautoextnprd",
    "localguachgfromben",
    "localguaclaimind",
    "localguacontractamt",
    "localguacontractccy",
    "localguacrdavlwith",
    "localguaexpcond",
    "localguaexptype",
    "localguaextndetails",
    "localguanotifdetails",
    "localguanotifprd",
    "localguarulenarrat",
    "localguatransferable",
    "localguatrnfcond",
    "localcurrcode",
    "liabtyp",
    "pymtretnamount",
    "pymtretnpercentage",
    "noperiod",
    "typactivity",
    "pymtretnunit",
    "pytmretnadditionaldtls",
    "printstatus",
    "reprintstatus",
    "altcustno",
    "backedbyloan",
    "baseamount",
    "baseccy",
    "bgcreationdate",
    "claimpaymentbranch",
    "claimpaymentccy",
    "claimpayemntdate",
    "data1",
    "data2",
    "data3",
    "data4",
    "data5",
    "data6",
    "data7",
    "data8",
    "data9",
    "endorsablitytype",
    "exchangerate",
    "rolldate",
    "extendedmaturitydate",
    "guaranteeblkcde",
    "guaranteeblocktype",
    "reissue",
    "reissuersn",
    "repcustomerid",
    "repcustomername",
    "rollovercount",
    "sourcecode",
    "loanaccno",
    "advicetype",
    "autoliqd",
    "sectorcd",
    "holderbuscd",
    "holderinstcomcd",
    "revtxnid",
    "contractstatus",
    "benbusinesscode",
    "bencompcode",
    "bankcode",
    "claimpaidto",
    "partyDetails",
    "adviceDetails",
    "documentsDetails",
    "shipmentDetails",
    "tracerDetails",
    "drafts",
    "controlLc",
    "transdet",
    "contractLimits",
    "goodsDetailsMaster",
    "goodsDetailsDetail",
    "splcondBen",
    "splcondRecv",
    "assigneeDet",
    "termsConds",
    "reverse",
    "schedule",
    "closSettlementDetails",
    "reabjEvent",
    "readjmaster",
    "printLog",
    "pickupPickedupDetails",
    "commission",
    "charges",
    "settlements",
    "collateralDetails",
    "taxes",
    "linkages",
    "txnFldMaster",
    "misdetails",
    "lctbsLccbclnkMaster",
    "split",
    "bcpref",
    "brokMaster",
    "master",
    "remarksMain",
    "comnmsgMaster",
    "instruction",
    "event",
    "mmodesdtls"
})
public class GuaranteeFullType {

    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "PRDCD", required = true)
    protected String prdcd;
    @XmlElement(name = "OPERCD", required = true)
    protected String opercd;
    @XmlElement(name = "PRDDESC")
    protected String prddesc;
    @XmlElement(name = "PRDTP")
    protected String prdtp;
    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "SOURCE")
    protected String source;
    @XmlElement(name = "BRANCH")
    protected String branch;
    @XmlElement(name = "TRAKLMT")
    protected String traklmt;
    @XmlElement(name = "PRTYTYP")
    protected String prtytyp;
    @XmlElement(name = "CRDLIN")
    protected String crdlin;
    @XmlElement(name = "REIMTYP")
    protected String reimtyp;
    @XmlElement(name = "CHRGFRMBEN")
    protected String chrgfrmben;
    @XmlElement(name = "ADDAMTCOVERD")
    protected String addamtcoverd;
    @XmlElement(name = "DAYS")
    protected BigDecimal days;
    @XmlElement(name = "CHRGCCYISB")
    protected String chrgccyisb;
    @XmlElement(name = "CHRGMSTISB")
    protected BigDecimal chrgmstisb;
    @XmlElement(name = "CHRGFRMISB")
    protected String chrgfrmisb;
    @XmlElement(name = "ACCFORISB")
    protected String accforisb;
    @XmlElement(name = "ISSBDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issbdt;
    @XmlElement(name = "AMNDNO")
    protected BigDecimal amndno;
    @XmlElement(name = "EXTREFNUM")
    protected String extrefnum;
    @XmlElement(name = "STOPDT1")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stopdt1;
    @XmlElement(name = "CONTCCY", required = true)
    protected String contccy;
    @XmlElement(name = "CONTAMT", required = true)
    protected BigDecimal contamt;
    @XmlElement(name = "MAXLIABAMT")
    protected BigDecimal maxliabamt;
    @XmlElement(name = "ISSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdt;
    @XmlElement(name = "EFFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdt;
    @XmlElement(name = "TENOR")
    protected String tenor;
    @XmlElement(name = "EXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expdt;
    @XmlElement(name = "EXPPLACE")
    protected String expplace;
    @XmlElement(name = "CLOSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar closdt;
    @XmlElement(name = "GUARNTYP")
    protected String guarntyp;
    @XmlElement(name = "PURPOSEOFGUA")
    protected String purposeofgua;
    @XmlElement(name = "APPRULE")
    protected String apprule;
    @XmlElement(name = "RULENARRATIVE")
    protected String rulenarrative;
    @XmlElement(name = "CIFID")
    protected String cifid;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "CUSTTYP", required = true)
    protected String custtyp;
    @XmlElement(name = "CUSTREFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar custrefdt;
    @XmlElement(name = "CUSTREFNO")
    protected String custrefno;
    @XmlElement(name = "SETTLTYP")
    protected String settltyp;
    @XmlElement(name = "SETTLMTH")
    protected String settlmth;
    @XmlElement(name = "CREDITAVLWITH")
    protected String creditavlwith;
    @XmlElement(name = "PAYMNTDT")
    protected String paymntdt;
    @XmlElement(name = "CURRAVAIL")
    protected BigDecimal curravail;
    @XmlElement(name = "OSLIAB")
    protected BigDecimal osliab;
    @XmlElement(name = "ALLOWREPAY")
    protected String allowrepay;
    @XmlElement(name = "CLOSTYP")
    protected String clostyp;
    @XmlElement(name = "TRANSBLE")
    protected String transble;
    @XmlElement(name = "CONF_INSTR")
    protected String confinstr;
    @XmlElement(name = "REMARK")
    protected String remark;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKDTTIME")
    protected String makdttime;
    @XmlElement(name = "CHKR")
    protected String chkr;
    @XmlElement(name = "CHKDTTIME")
    protected String chkdttime;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "ACKNREVCD")
    protected String acknrevcd;
    @XmlElement(name = "ACKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar ackdt;
    @XmlElement(name = "AMDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amddt;
    @XmlElement(name = "URRPREF")
    protected String urrpref;
    @XmlElement(name = "CHGCLAIM")
    protected String chgclaim;
    @XmlElement(name = "TEMPLATEID")
    protected String templateid;
    @XmlElement(name = "UNDEREXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar underexpdt;
    @XmlElement(name = "UNDRTKNAMT")
    protected BigDecimal undrtknamt;
    @XmlElement(name = "AVLDUNDRTKGAMT")
    protected BigDecimal avldundrtkgamt;
    @XmlElement(name = "USRLCREFERENCE")
    protected String usrlcreference;
    @XmlElement(name = "USGTST")
    protected String usgtst;
    @XmlElement(name = "STATUSCNTRLCD")
    protected String statuscntrlcd;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "LANGUAGE", required = true)
    protected String language;
    @XmlElement(name = "SNCK_STAT")
    protected String snckstat;
    @XmlElement(name = "LAST_SNC_CHK_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastsncchkdate;
    @XmlElement(name = "ACKREFNO")
    protected String ackrefno;
    @XmlElement(name = "CLAIM_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimexpirydate;
    @XmlElement(name = "CLAIMDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimdt;
    @XmlElement(name = "DESC")
    protected String desc;
    @XmlElement(name = "EXPIRY_TYPE")
    protected String expirytype;
    @XmlElement(name = "PRESENTATIONNARRATIVE")
    protected String presentationnarrative;
    @XmlElement(name = "DRACCBRN")
    protected String draccbrn;
    @XmlElement(name = "DRACCCY")
    protected String dracccy;
    @XmlElement(name = "DRACC")
    protected String dracc;
    @XmlElement(name = "CHGS_DR_BRN")
    protected String chgsdrbrn;
    @XmlElement(name = "CHGS_DR_CCY")
    protected String chgsdrccy;
    @XmlElement(name = "CHGS_DR_ACC")
    protected String chgsdracc;
    @XmlElement(name = "ADVICE_OF_REDUCTION")
    protected String adviceofreduction;
    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "CLAIM_INDICATOR")
    protected String claimindicator;
    @XmlElement(name = "EVENT_CODE")
    protected String eventcode;
    @XmlElement(name = "EXPIRY_CONDITION")
    protected String expirycondition;
    @XmlElement(name = "EVENT_SEQ_NO")
    protected BigDecimal eventseqno;
    @XmlElement(name = "EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expirydate;
    @XmlElement(name = "VERSION_NO")
    protected BigDecimal versionno;
    @XmlElement(name = "ISSUE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issuedate;
    @XmlElement(name = "EXT_CHARGE")
    protected String extcharge;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "OPR_DESC")
    protected String oprdesc;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "TRANSFER_CONDITIONS")
    protected String transferconditions;
    @XmlElement(name = "BENACC")
    protected String benacc;
    @XmlElement(name = "STANDARD_WORD_REQD")
    protected String standardwordreqd;
    @XmlElement(name = "STANDARD_WORD_LANG")
    protected String standardwordlang;
    @XmlElement(name = "COLLATERAL_PCT_OBP")
    protected BigDecimal collateralpctobp;
    @XmlElement(name = "AUTO_EXTN_PERIOD")
    protected String autoextnperiod;
    @XmlElement(name = "EXTN_DETAILS")
    protected String extndetails;
    @XmlElement(name = "FINAL_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar finalexpirydate;
    @XmlElement(name = "LOCAL_GUA_FINAL_EXP_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar localguafinalexpdate;
    @XmlElement(name = "NON_EXT_NOTIF")
    protected String nonextnotif;
    @XmlElement(name = "NOTIFICATION_PERIOD")
    protected BigDecimal notificationperiod;
    @XmlElement(name = "LOCAL_GUA_APPL_RULE")
    protected String localguaapplrule;
    @XmlElement(name = "LOCAL_GUA_AUTO_EXTN_PRD")
    protected String localguaautoextnprd;
    @XmlElement(name = "LOCAL_GUA_CHG_FROM_BEN")
    protected String localguachgfromben;
    @XmlElement(name = "LOCAL_GUA_CLAIM_IND")
    protected String localguaclaimind;
    @XmlElement(name = "LOCAL_GUA_CONTRACT_AMT")
    protected BigDecimal localguacontractamt;
    @XmlElement(name = "LOCAL_GUA_CONTRACT_CCY")
    protected String localguacontractccy;
    @XmlElement(name = "LOCAL_GUA_CRD_AVL_WITH")
    protected String localguacrdavlwith;
    @XmlElement(name = "LOCAL_GUA_EXP_COND")
    protected String localguaexpcond;
    @XmlElement(name = "LOCAL_GUA_EXP_TYPE")
    protected String localguaexptype;
    @XmlElement(name = "LOCAL_GUA_EXTN_DETAILS")
    protected String localguaextndetails;
    @XmlElement(name = "LOCAL_GUA_NOTIF_DETAILS")
    protected String localguanotifdetails;
    @XmlElement(name = "LOCAL_GUA_NOTIF_PRD")
    protected BigDecimal localguanotifprd;
    @XmlElement(name = "LOCAL_GUA_RULE_NARRAT")
    protected String localguarulenarrat;
    @XmlElement(name = "LOCAL_GUA_TRANSFERABLE")
    protected String localguatransferable;
    @XmlElement(name = "LOCAL_GUA_TRNF_COND")
    protected String localguatrnfcond;
    @XmlElement(name = "LOCAL_CURR_CODE")
    protected String localcurrcode;
    @XmlElement(name = "LIABTYP")
    protected String liabtyp;
    @XmlElement(name = "PYMT_RETN_AMOUNT")
    protected BigDecimal pymtretnamount;
    @XmlElement(name = "PYMT_RETN_PERCENTAGE")
    protected BigDecimal pymtretnpercentage;
    @XmlElement(name = "NO_PERIOD")
    protected BigDecimal noperiod;
    @XmlElement(name = "TYP_ACTIVITY")
    protected String typactivity;
    @XmlElement(name = "PYMT_RETN_UNIT")
    protected String pymtretnunit;
    @XmlElement(name = "PYTM_RETN_ADDITIONAL_DTLS")
    protected String pytmretnadditionaldtls;
    @XmlElement(name = "PRINTSTATUS")
    protected String printstatus;
    @XmlElement(name = "REPRINTSTATUS")
    protected String reprintstatus;
    @XmlElement(name = "ALTCUSTNO", required = true)
    protected String altcustno;
    @XmlElement(name = "BACKEDBYLOAN")
    protected String backedbyloan;
    @XmlElement(name = "BASEAMOUNT")
    protected BigDecimal baseamount;
    @XmlElement(name = "BASECCY")
    protected String baseccy;
    @XmlElement(name = "BGCREATIONDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bgcreationdate;
    @XmlElement(name = "CLAIMPAYMENTBRANCH")
    protected String claimpaymentbranch;
    @XmlElement(name = "CLAIMPAYMENTCCY")
    protected String claimpaymentccy;
    @XmlElement(name = "CLAIMPAYEMNTDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimpayemntdate;
    @XmlElement(name = "DATA1")
    protected String data1;
    @XmlElement(name = "DATA2")
    protected String data2;
    @XmlElement(name = "DATA3")
    protected String data3;
    @XmlElement(name = "DATA4")
    protected String data4;
    @XmlElement(name = "DATA5")
    protected String data5;
    @XmlElement(name = "DATA6")
    protected String data6;
    @XmlElement(name = "DATA7")
    protected String data7;
    @XmlElement(name = "DATA8")
    protected String data8;
    @XmlElement(name = "DATA9")
    protected String data9;
    @XmlElement(name = "ENDORSABLITYTYPE")
    protected String endorsablitytype;
    @XmlElement(name = "EXCHANGERATE")
    protected BigDecimal exchangerate;
    @XmlElement(name = "ROLLDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar rolldate;
    @XmlElement(name = "EXTENDEDMATURITYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar extendedmaturitydate;
    @XmlElement(name = "GUARANTEEBLKCDE")
    protected String guaranteeblkcde;
    @XmlElement(name = "GUARANTEEBLOCKTYPE")
    protected String guaranteeblocktype;
    @XmlElement(name = "REISSUE")
    protected String reissue;
    @XmlElement(name = "REISSUERSN")
    protected String reissuersn;
    @XmlElement(name = "REPCUSTOMERID")
    protected String repcustomerid;
    @XmlElement(name = "REPCUSTOMERNAME")
    protected String repcustomername;
    @XmlElement(name = "ROLLOVERCOUNT")
    protected BigDecimal rollovercount;
    @XmlElement(name = "SOURCE_CODE")
    protected String sourcecode;
    @XmlElement(name = "LOANACCNO")
    protected String loanaccno;
    @XmlElement(name = "ADVICETYPE")
    protected String advicetype;
    @XmlElement(name = "AUTOLIQD")
    protected String autoliqd;
    @XmlElement(name = "SECTORCD")
    protected String sectorcd;
    @XmlElement(name = "HOLDERBUSCD")
    protected String holderbuscd;
    @XmlElement(name = "HOLDERINSTCOMCD")
    protected String holderinstcomcd;
    @XmlElement(name = "REVTXNID")
    protected String revtxnid;
    @XmlElement(name = "CONTRACTSTATUS")
    protected String contractstatus;
    @XmlElement(name = "BENBUSINESSCODE")
    protected String benbusinesscode;
    @XmlElement(name = "BENCOMPCODE")
    protected String bencompcode;
    @XmlElement(name = "BANKCODE")
    protected String bankcode;
    @XmlElement(name = "CLAIMPAIDTO")
    protected String claimpaidto;
    @XmlElement(name = "Party-Details", required = true)
    protected List<GuaranteeFullType.PartyDetails> partyDetails;
    @XmlElement(name = "Advice-Details")
    protected List<GuaranteeFullType.AdviceDetails> adviceDetails;
    @XmlElement(name = "Documents-Details")
    protected List<GuaranteeFullType.DocumentsDetails> documentsDetails;
    @XmlElement(name = "Shipment-Details")
    protected GuaranteeFullType.ShipmentDetails shipmentDetails;
    @XmlElement(name = "Tracer-Details")
    protected List<GuaranteeFullType.TracerDetails> tracerDetails;
    @XmlElement(name = "Drafts")
    protected List<GuaranteeFullType.Drafts> drafts;
    @XmlElement(name = "Control-Lc")
    protected GuaranteeFullType.ControlLc controlLc;
    @XmlElement(name = "Transdet")
    protected List<GuaranteeFullType.Transdet> transdet;
    @XmlElement(name = "Contract-Limits")
    protected List<GuaranteeFullType.ContractLimits> contractLimits;
    @XmlElement(name = "Goods-Details-Master")
    protected GuaranteeFullType.GoodsDetailsMaster goodsDetailsMaster;
    @XmlElement(name = "Goods-Details-Detail")
    protected List<GuaranteeFullType.GoodsDetailsDetail> goodsDetailsDetail;
    @XmlElement(name = "Splcond-Ben")
    protected GuaranteeFullType.SplcondBen splcondBen;
    @XmlElement(name = "Splcond-Recv")
    protected GuaranteeFullType.SplcondRecv splcondRecv;
    @XmlElement(name = "Assignee-Det")
    protected List<GuaranteeFullType.AssigneeDet> assigneeDet;
    @XmlElement(name = "Terms-Conds")
    protected List<GuaranteeFullType.TermsConds> termsConds;
    @XmlElement(name = "Reverse")
    protected GuaranteeFullType.Reverse reverse;
    @XmlElement(name = "Schedule")
    protected List<GuaranteeFullType.Schedule> schedule;
    @XmlElement(name = "Clos-Settlement-Details")
    protected GuaranteeFullType.ClosSettlementDetails closSettlementDetails;
    @XmlElement(name = "Reabj-Event")
    protected List<GuaranteeFullType.ReabjEvent> reabjEvent;
    @XmlElement(name = "Readjmaster")
    protected GuaranteeFullType.Readjmaster readjmaster;
    @XmlElement(name = "Print-Log")
    protected List<GuaranteeFullType.PrintLog> printLog;
    @XmlElement(name = "Pickup-Pickedup-Details")
    protected GuaranteeFullType.PickupPickedupDetails pickupPickedupDetails;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsFullType commission;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsFullType charges;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsFullType settlements;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlFullType collateralDetails;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsFullType linkages;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFFullType txnFldMaster;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "Lctbs-Lccbclnk-Master")
    protected LccbclnkFullType lctbsLccbclnkMaster;
    @XmlElement(name = "Split")
    protected TFSplitDtlsFullType split;
    @XmlElement(name = "Bcpref")
    protected BcctrprfFullType bcpref;
    @XmlElement(name = "Brok-Master")
    protected BccbrdetFullType brokMaster;
    @XmlElement(name = "Master")
    protected CSCTFDOCFullType master;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsFullType remarksMain;
    @XmlElement(name = "ComnmsgMaster")
    protected ComnGrpMsgFullType comnmsgMaster;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsFullType instruction;
    @XmlElement(name = "Event")
    protected EvntsDetailsFullType event;
    @XmlElement(name = "MMODESDTLS")
    protected CscmmstlFullType mmodesdtls;

    /**
     * Obtiene el valor de la propiedad latverno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATVERNO() {
        return latverno;
    }

    /**
     * Define el valor de la propiedad latverno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATVERNO(BigDecimal value) {
        this.latverno = value;
    }

    /**
     * Obtiene el valor de la propiedad prdcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Define el valor de la propiedad prdcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
    }

    /**
     * Obtiene el valor de la propiedad opercd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPERCD() {
        return opercd;
    }

    /**
     * Define el valor de la propiedad opercd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPERCD(String value) {
        this.opercd = value;
    }

    /**
     * Obtiene el valor de la propiedad prddesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDDESC() {
        return prddesc;
    }

    /**
     * Define el valor de la propiedad prddesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDDESC(String value) {
        this.prddesc = value;
    }

    /**
     * Obtiene el valor de la propiedad prdtp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDTP() {
        return prdtp;
    }

    /**
     * Define el valor de la propiedad prdtp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDTP(String value) {
        this.prdtp = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNO() {
        return conrefno;
    }

    /**
     * Define el valor de la propiedad conrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNO(String value) {
        this.conrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad userefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSEREFNO() {
        return userefno;
    }

    /**
     * Define el valor de la propiedad userefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSEREFNO(String value) {
        this.userefno = value;
    }

    /**
     * Obtiene el valor de la propiedad source.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCE() {
        return source;
    }

    /**
     * Define el valor de la propiedad source.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCE(String value) {
        this.source = value;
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
     * Obtiene el valor de la propiedad traklmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRAKLMT() {
        return traklmt;
    }

    /**
     * Define el valor de la propiedad traklmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRAKLMT(String value) {
        this.traklmt = value;
    }

    /**
     * Obtiene el valor de la propiedad prtytyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRTYTYP() {
        return prtytyp;
    }

    /**
     * Define el valor de la propiedad prtytyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRTYTYP(String value) {
        this.prtytyp = value;
    }

    /**
     * Obtiene el valor de la propiedad crdlin.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRDLIN() {
        return crdlin;
    }

    /**
     * Define el valor de la propiedad crdlin.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRDLIN(String value) {
        this.crdlin = value;
    }

    /**
     * Obtiene el valor de la propiedad reimtyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREIMTYP() {
        return reimtyp;
    }

    /**
     * Define el valor de la propiedad reimtyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREIMTYP(String value) {
        this.reimtyp = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgfrmben.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHRGFRMBEN() {
        return chrgfrmben;
    }

    /**
     * Define el valor de la propiedad chrgfrmben.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHRGFRMBEN(String value) {
        this.chrgfrmben = value;
    }

    /**
     * Obtiene el valor de la propiedad addamtcoverd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDAMTCOVERD() {
        return addamtcoverd;
    }

    /**
     * Define el valor de la propiedad addamtcoverd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDAMTCOVERD(String value) {
        this.addamtcoverd = value;
    }

    /**
     * Obtiene el valor de la propiedad days.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDAYS() {
        return days;
    }

    /**
     * Define el valor de la propiedad days.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDAYS(BigDecimal value) {
        this.days = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgccyisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHRGCCYISB() {
        return chrgccyisb;
    }

    /**
     * Define el valor de la propiedad chrgccyisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHRGCCYISB(String value) {
        this.chrgccyisb = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgmstisb.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCHRGMSTISB() {
        return chrgmstisb;
    }

    /**
     * Define el valor de la propiedad chrgmstisb.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCHRGMSTISB(BigDecimal value) {
        this.chrgmstisb = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgfrmisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHRGFRMISB() {
        return chrgfrmisb;
    }

    /**
     * Define el valor de la propiedad chrgfrmisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHRGFRMISB(String value) {
        this.chrgfrmisb = value;
    }

    /**
     * Obtiene el valor de la propiedad accforisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCFORISB() {
        return accforisb;
    }

    /**
     * Define el valor de la propiedad accforisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCFORISB(String value) {
        this.accforisb = value;
    }

    /**
     * Obtiene el valor de la propiedad issbdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSBDT() {
        return issbdt;
    }

    /**
     * Define el valor de la propiedad issbdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSBDT(XMLGregorianCalendar value) {
        this.issbdt = value;
    }

    /**
     * Obtiene el valor de la propiedad amndno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMNDNO() {
        return amndno;
    }

    /**
     * Define el valor de la propiedad amndno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMNDNO(BigDecimal value) {
        this.amndno = value;
    }

    /**
     * Obtiene el valor de la propiedad extrefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNUM() {
        return extrefnum;
    }

    /**
     * Define el valor de la propiedad extrefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNUM(String value) {
        this.extrefnum = value;
    }

    /**
     * Obtiene el valor de la propiedad stopdt1.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSTOPDT1() {
        return stopdt1;
    }

    /**
     * Define el valor de la propiedad stopdt1.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSTOPDT1(XMLGregorianCalendar value) {
        this.stopdt1 = value;
    }

    /**
     * Obtiene el valor de la propiedad contccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTCCY() {
        return contccy;
    }

    /**
     * Define el valor de la propiedad contccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTCCY(String value) {
        this.contccy = value;
    }

    /**
     * Obtiene el valor de la propiedad contamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONTAMT() {
        return contamt;
    }

    /**
     * Define el valor de la propiedad contamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONTAMT(BigDecimal value) {
        this.contamt = value;
    }

    /**
     * Obtiene el valor de la propiedad maxliabamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXLIABAMT() {
        return maxliabamt;
    }

    /**
     * Define el valor de la propiedad maxliabamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXLIABAMT(BigDecimal value) {
        this.maxliabamt = value;
    }

    /**
     * Obtiene el valor de la propiedad issdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSDT() {
        return issdt;
    }

    /**
     * Define el valor de la propiedad issdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSDT(XMLGregorianCalendar value) {
        this.issdt = value;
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
     * Obtiene el valor de la propiedad tenor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENOR() {
        return tenor;
    }

    /**
     * Define el valor de la propiedad tenor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENOR(String value) {
        this.tenor = value;
    }

    /**
     * Obtiene el valor de la propiedad expdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPDT() {
        return expdt;
    }

    /**
     * Define el valor de la propiedad expdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPDT(XMLGregorianCalendar value) {
        this.expdt = value;
    }

    /**
     * Obtiene el valor de la propiedad expplace.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPPLACE() {
        return expplace;
    }

    /**
     * Define el valor de la propiedad expplace.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPPLACE(String value) {
        this.expplace = value;
    }

    /**
     * Obtiene el valor de la propiedad closdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLOSDT() {
        return closdt;
    }

    /**
     * Define el valor de la propiedad closdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLOSDT(XMLGregorianCalendar value) {
        this.closdt = value;
    }

    /**
     * Obtiene el valor de la propiedad guarntyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARNTYP() {
        return guarntyp;
    }

    /**
     * Define el valor de la propiedad guarntyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARNTYP(String value) {
        this.guarntyp = value;
    }

    /**
     * Obtiene el valor de la propiedad purposeofgua.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPURPOSEOFGUA() {
        return purposeofgua;
    }

    /**
     * Define el valor de la propiedad purposeofgua.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPURPOSEOFGUA(String value) {
        this.purposeofgua = value;
    }

    /**
     * Obtiene el valor de la propiedad apprule.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPRULE() {
        return apprule;
    }

    /**
     * Define el valor de la propiedad apprule.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPRULE(String value) {
        this.apprule = value;
    }

    /**
     * Obtiene el valor de la propiedad rulenarrative.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRULENARRATIVE() {
        return rulenarrative;
    }

    /**
     * Define el valor de la propiedad rulenarrative.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRULENARRATIVE(String value) {
        this.rulenarrative = value;
    }

    /**
     * Obtiene el valor de la propiedad cifid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCIFID() {
        return cifid;
    }

    /**
     * Define el valor de la propiedad cifid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCIFID(String value) {
        this.cifid = value;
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
     * Obtiene el valor de la propiedad custtyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTTYP() {
        return custtyp;
    }

    /**
     * Define el valor de la propiedad custtyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTTYP(String value) {
        this.custtyp = value;
    }

    /**
     * Obtiene el valor de la propiedad custrefdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCUSTREFDT() {
        return custrefdt;
    }

    /**
     * Define el valor de la propiedad custrefdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCUSTREFDT(XMLGregorianCalendar value) {
        this.custrefdt = value;
    }

    /**
     * Obtiene el valor de la propiedad custrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTREFNO() {
        return custrefno;
    }

    /**
     * Define el valor de la propiedad custrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTREFNO(String value) {
        this.custrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad settltyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLTYP() {
        return settltyp;
    }

    /**
     * Define el valor de la propiedad settltyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLTYP(String value) {
        this.settltyp = value;
    }

    /**
     * Obtiene el valor de la propiedad settlmth.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLMTH() {
        return settlmth;
    }

    /**
     * Define el valor de la propiedad settlmth.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLMTH(String value) {
        this.settlmth = value;
    }

    /**
     * Obtiene el valor de la propiedad creditavlwith.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCREDITAVLWITH() {
        return creditavlwith;
    }

    /**
     * Define el valor de la propiedad creditavlwith.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCREDITAVLWITH(String value) {
        this.creditavlwith = value;
    }

    /**
     * Obtiene el valor de la propiedad paymntdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMNTDT() {
        return paymntdt;
    }

    /**
     * Define el valor de la propiedad paymntdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMNTDT(String value) {
        this.paymntdt = value;
    }

    /**
     * Obtiene el valor de la propiedad curravail.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCURRAVAIL() {
        return curravail;
    }

    /**
     * Define el valor de la propiedad curravail.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCURRAVAIL(BigDecimal value) {
        this.curravail = value;
    }

    /**
     * Obtiene el valor de la propiedad osliab.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOSLIAB() {
        return osliab;
    }

    /**
     * Define el valor de la propiedad osliab.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOSLIAB(BigDecimal value) {
        this.osliab = value;
    }

    /**
     * Obtiene el valor de la propiedad allowrepay.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWREPAY() {
        return allowrepay;
    }

    /**
     * Define el valor de la propiedad allowrepay.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWREPAY(String value) {
        this.allowrepay = value;
    }

    /**
     * Obtiene el valor de la propiedad clostyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLOSTYP() {
        return clostyp;
    }

    /**
     * Define el valor de la propiedad clostyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLOSTYP(String value) {
        this.clostyp = value;
    }

    /**
     * Obtiene el valor de la propiedad transble.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSBLE() {
        return transble;
    }

    /**
     * Define el valor de la propiedad transble.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSBLE(String value) {
        this.transble = value;
    }

    /**
     * Obtiene el valor de la propiedad confinstr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONFINSTR() {
        return confinstr;
    }

    /**
     * Define el valor de la propiedad confinstr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONFINSTR(String value) {
        this.confinstr = value;
    }

    /**
     * Obtiene el valor de la propiedad remark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMARK() {
        return remark;
    }

    /**
     * Define el valor de la propiedad remark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMARK(String value) {
        this.remark = value;
    }

    /**
     * Obtiene el valor de la propiedad maker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Define el valor de la propiedad maker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
    }

    /**
     * Obtiene el valor de la propiedad makdttime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKDTTIME() {
        return makdttime;
    }

    /**
     * Define el valor de la propiedad makdttime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKDTTIME(String value) {
        this.makdttime = value;
    }

    /**
     * Obtiene el valor de la propiedad chkr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKR() {
        return chkr;
    }

    /**
     * Define el valor de la propiedad chkr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKR(String value) {
        this.chkr = value;
    }

    /**
     * Obtiene el valor de la propiedad chkdttime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKDTTIME() {
        return chkdttime;
    }

    /**
     * Define el valor de la propiedad chkdttime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKDTTIME(String value) {
        this.chkdttime = value;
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
     * Obtiene el valor de la propiedad acknrevcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACKNREVCD() {
        return acknrevcd;
    }

    /**
     * Define el valor de la propiedad acknrevcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACKNREVCD(String value) {
        this.acknrevcd = value;
    }

    /**
     * Obtiene el valor de la propiedad ackdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getACKDT() {
        return ackdt;
    }

    /**
     * Define el valor de la propiedad ackdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setACKDT(XMLGregorianCalendar value) {
        this.ackdt = value;
    }

    /**
     * Obtiene el valor de la propiedad amddt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAMDDT() {
        return amddt;
    }

    /**
     * Define el valor de la propiedad amddt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAMDDT(XMLGregorianCalendar value) {
        this.amddt = value;
    }

    /**
     * Obtiene el valor de la propiedad urrpref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getURRPREF() {
        return urrpref;
    }

    /**
     * Define el valor de la propiedad urrpref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setURRPREF(String value) {
        this.urrpref = value;
    }

    /**
     * Obtiene el valor de la propiedad chgclaim.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGCLAIM() {
        return chgclaim;
    }

    /**
     * Define el valor de la propiedad chgclaim.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGCLAIM(String value) {
        this.chgclaim = value;
    }

    /**
     * Obtiene el valor de la propiedad templateid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTEMPLATEID() {
        return templateid;
    }

    /**
     * Define el valor de la propiedad templateid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTEMPLATEID(String value) {
        this.templateid = value;
    }

    /**
     * Obtiene el valor de la propiedad underexpdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getUNDEREXPDT() {
        return underexpdt;
    }

    /**
     * Define el valor de la propiedad underexpdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setUNDEREXPDT(XMLGregorianCalendar value) {
        this.underexpdt = value;
    }

    /**
     * Obtiene el valor de la propiedad undrtknamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUNDRTKNAMT() {
        return undrtknamt;
    }

    /**
     * Define el valor de la propiedad undrtknamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUNDRTKNAMT(BigDecimal value) {
        this.undrtknamt = value;
    }

    /**
     * Obtiene el valor de la propiedad avldundrtkgamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAVLDUNDRTKGAMT() {
        return avldundrtkgamt;
    }

    /**
     * Define el valor de la propiedad avldundrtkgamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAVLDUNDRTKGAMT(BigDecimal value) {
        this.avldundrtkgamt = value;
    }

    /**
     * Obtiene el valor de la propiedad usrlcreference.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSRLCREFERENCE() {
        return usrlcreference;
    }

    /**
     * Define el valor de la propiedad usrlcreference.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSRLCREFERENCE(String value) {
        this.usrlcreference = value;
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
     * Obtiene el valor de la propiedad statuscntrlcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSCNTRLCD() {
        return statuscntrlcd;
    }

    /**
     * Define el valor de la propiedad statuscntrlcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSCNTRLCD(String value) {
        this.statuscntrlcd = value;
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
     * Obtiene el valor de la propiedad language.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLANGUAGE() {
        return language;
    }

    /**
     * Define el valor de la propiedad language.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLANGUAGE(String value) {
        this.language = value;
    }

    /**
     * Obtiene el valor de la propiedad snckstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSNCKSTAT() {
        return snckstat;
    }

    /**
     * Define el valor de la propiedad snckstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSNCKSTAT(String value) {
        this.snckstat = value;
    }

    /**
     * Obtiene el valor de la propiedad lastsncchkdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTSNCCHKDATE() {
        return lastsncchkdate;
    }

    /**
     * Define el valor de la propiedad lastsncchkdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTSNCCHKDATE(XMLGregorianCalendar value) {
        this.lastsncchkdate = value;
    }

    /**
     * Obtiene el valor de la propiedad ackrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACKREFNO() {
        return ackrefno;
    }

    /**
     * Define el valor de la propiedad ackrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACKREFNO(String value) {
        this.ackrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad claimexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMEXPIRYDATE() {
        return claimexpirydate;
    }

    /**
     * Define el valor de la propiedad claimexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMEXPIRYDATE(XMLGregorianCalendar value) {
        this.claimexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad claimdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMDT() {
        return claimdt;
    }

    /**
     * Define el valor de la propiedad claimdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMDT(XMLGregorianCalendar value) {
        this.claimdt = value;
    }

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
     * Obtiene el valor de la propiedad expirytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPIRYTYPE() {
        return expirytype;
    }

    /**
     * Define el valor de la propiedad expirytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPIRYTYPE(String value) {
        this.expirytype = value;
    }

    /**
     * Obtiene el valor de la propiedad presentationnarrative.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRESENTATIONNARRATIVE() {
        return presentationnarrative;
    }

    /**
     * Define el valor de la propiedad presentationnarrative.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRESENTATIONNARRATIVE(String value) {
        this.presentationnarrative = value;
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
     * Obtiene el valor de la propiedad dracccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACCCY() {
        return dracccy;
    }

    /**
     * Define el valor de la propiedad dracccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACCCY(String value) {
        this.dracccy = value;
    }

    /**
     * Obtiene el valor de la propiedad dracc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACC() {
        return dracc;
    }

    /**
     * Define el valor de la propiedad dracc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACC(String value) {
        this.dracc = value;
    }

    /**
     * Obtiene el valor de la propiedad chgsdrbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGSDRBRN() {
        return chgsdrbrn;
    }

    /**
     * Define el valor de la propiedad chgsdrbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGSDRBRN(String value) {
        this.chgsdrbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad chgsdrccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGSDRCCY() {
        return chgsdrccy;
    }

    /**
     * Define el valor de la propiedad chgsdrccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGSDRCCY(String value) {
        this.chgsdrccy = value;
    }

    /**
     * Obtiene el valor de la propiedad chgsdracc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGSDRACC() {
        return chgsdracc;
    }

    /**
     * Define el valor de la propiedad chgsdracc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGSDRACC(String value) {
        this.chgsdracc = value;
    }

    /**
     * Obtiene el valor de la propiedad adviceofreduction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADVICEOFREDUCTION() {
        return adviceofreduction;
    }

    /**
     * Define el valor de la propiedad adviceofreduction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADVICEOFREDUCTION(String value) {
        this.adviceofreduction = value;
    }

    /**
     * Obtiene el valor de la propiedad contractrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTREFNO() {
        return contractrefno;
    }

    /**
     * Define el valor de la propiedad contractrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTREFNO(String value) {
        this.contractrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad claimindicator.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAIMINDICATOR() {
        return claimindicator;
    }

    /**
     * Define el valor de la propiedad claimindicator.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAIMINDICATOR(String value) {
        this.claimindicator = value;
    }

    /**
     * Obtiene el valor de la propiedad eventcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEVENTCODE() {
        return eventcode;
    }

    /**
     * Define el valor de la propiedad eventcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEVENTCODE(String value) {
        this.eventcode = value;
    }

    /**
     * Obtiene el valor de la propiedad expirycondition.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPIRYCONDITION() {
        return expirycondition;
    }

    /**
     * Define el valor de la propiedad expirycondition.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPIRYCONDITION(String value) {
        this.expirycondition = value;
    }

    /**
     * Obtiene el valor de la propiedad eventseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEVENTSEQNO() {
        return eventseqno;
    }

    /**
     * Define el valor de la propiedad eventseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEVENTSEQNO(BigDecimal value) {
        this.eventseqno = value;
    }

    /**
     * Obtiene el valor de la propiedad expirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPIRYDATE() {
        return expirydate;
    }

    /**
     * Define el valor de la propiedad expirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPIRYDATE(XMLGregorianCalendar value) {
        this.expirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad versionno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERSIONNO() {
        return versionno;
    }

    /**
     * Define el valor de la propiedad versionno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERSIONNO(BigDecimal value) {
        this.versionno = value;
    }

    /**
     * Obtiene el valor de la propiedad issuedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSUEDATE() {
        return issuedate;
    }

    /**
     * Define el valor de la propiedad issuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSUEDATE(XMLGregorianCalendar value) {
        this.issuedate = value;
    }

    /**
     * Obtiene el valor de la propiedad extcharge.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTCHARGE() {
        return extcharge;
    }

    /**
     * Define el valor de la propiedad extcharge.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTCHARGE(String value) {
        this.extcharge = value;
    }

    /**
     * Obtiene el valor de la propiedad ancmsg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANCMSG() {
        return ancmsg;
    }

    /**
     * Define el valor de la propiedad ancmsg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANCMSG(String value) {
        this.ancmsg = value;
    }

    /**
     * Obtiene el valor de la propiedad ancmsgfunction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANCMSGFUNCTION() {
        return ancmsgfunction;
    }

    /**
     * Define el valor de la propiedad ancmsgfunction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANCMSGFUNCTION(String value) {
        this.ancmsgfunction = value;
    }

    /**
     * Obtiene el valor de la propiedad oprdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPRDESC() {
        return oprdesc;
    }

    /**
     * Define el valor de la propiedad oprdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPRDESC(String value) {
        this.oprdesc = value;
    }

    /**
     * Obtiene el valor de la propiedad reqconfirmparty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREQCONFIRMPARTY() {
        return reqconfirmparty;
    }

    /**
     * Define el valor de la propiedad reqconfirmparty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREQCONFIRMPARTY(String value) {
        this.reqconfirmparty = value;
    }

    /**
     * Obtiene el valor de la propiedad transferconditions.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERCONDITIONS() {
        return transferconditions;
    }

    /**
     * Define el valor de la propiedad transferconditions.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERCONDITIONS(String value) {
        this.transferconditions = value;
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
     * Obtiene el valor de la propiedad standardwordreqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTANDARDWORDREQD() {
        return standardwordreqd;
    }

    /**
     * Define el valor de la propiedad standardwordreqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTANDARDWORDREQD(String value) {
        this.standardwordreqd = value;
    }

    /**
     * Obtiene el valor de la propiedad standardwordlang.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTANDARDWORDLANG() {
        return standardwordlang;
    }

    /**
     * Define el valor de la propiedad standardwordlang.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTANDARDWORDLANG(String value) {
        this.standardwordlang = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralpctobp.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCOLLATERALPCTOBP() {
        return collateralpctobp;
    }

    /**
     * Define el valor de la propiedad collateralpctobp.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCOLLATERALPCTOBP(BigDecimal value) {
        this.collateralpctobp = value;
    }

    /**
     * Obtiene el valor de la propiedad autoextnperiod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOEXTNPERIOD() {
        return autoextnperiod;
    }

    /**
     * Define el valor de la propiedad autoextnperiod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOEXTNPERIOD(String value) {
        this.autoextnperiod = value;
    }

    /**
     * Obtiene el valor de la propiedad extndetails.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTNDETAILS() {
        return extndetails;
    }

    /**
     * Define el valor de la propiedad extndetails.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTNDETAILS(String value) {
        this.extndetails = value;
    }

    /**
     * Obtiene el valor de la propiedad finalexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFINALEXPIRYDATE() {
        return finalexpirydate;
    }

    /**
     * Define el valor de la propiedad finalexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFINALEXPIRYDATE(XMLGregorianCalendar value) {
        this.finalexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad localguafinalexpdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLOCALGUAFINALEXPDATE() {
        return localguafinalexpdate;
    }

    /**
     * Define el valor de la propiedad localguafinalexpdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLOCALGUAFINALEXPDATE(XMLGregorianCalendar value) {
        this.localguafinalexpdate = value;
    }

    /**
     * Obtiene el valor de la propiedad nonextnotif.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNONEXTNOTIF() {
        return nonextnotif;
    }

    /**
     * Define el valor de la propiedad nonextnotif.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNONEXTNOTIF(String value) {
        this.nonextnotif = value;
    }

    /**
     * Obtiene el valor de la propiedad notificationperiod.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOTIFICATIONPERIOD() {
        return notificationperiod;
    }

    /**
     * Define el valor de la propiedad notificationperiod.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOTIFICATIONPERIOD(BigDecimal value) {
        this.notificationperiod = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaapplrule.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAAPPLRULE() {
        return localguaapplrule;
    }

    /**
     * Define el valor de la propiedad localguaapplrule.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAAPPLRULE(String value) {
        this.localguaapplrule = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaautoextnprd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAAUTOEXTNPRD() {
        return localguaautoextnprd;
    }

    /**
     * Define el valor de la propiedad localguaautoextnprd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAAUTOEXTNPRD(String value) {
        this.localguaautoextnprd = value;
    }

    /**
     * Obtiene el valor de la propiedad localguachgfromben.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUACHGFROMBEN() {
        return localguachgfromben;
    }

    /**
     * Define el valor de la propiedad localguachgfromben.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUACHGFROMBEN(String value) {
        this.localguachgfromben = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaclaimind.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUACLAIMIND() {
        return localguaclaimind;
    }

    /**
     * Define el valor de la propiedad localguaclaimind.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUACLAIMIND(String value) {
        this.localguaclaimind = value;
    }

    /**
     * Obtiene el valor de la propiedad localguacontractamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOCALGUACONTRACTAMT() {
        return localguacontractamt;
    }

    /**
     * Define el valor de la propiedad localguacontractamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOCALGUACONTRACTAMT(BigDecimal value) {
        this.localguacontractamt = value;
    }

    /**
     * Obtiene el valor de la propiedad localguacontractccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUACONTRACTCCY() {
        return localguacontractccy;
    }

    /**
     * Define el valor de la propiedad localguacontractccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUACONTRACTCCY(String value) {
        this.localguacontractccy = value;
    }

    /**
     * Obtiene el valor de la propiedad localguacrdavlwith.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUACRDAVLWITH() {
        return localguacrdavlwith;
    }

    /**
     * Define el valor de la propiedad localguacrdavlwith.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUACRDAVLWITH(String value) {
        this.localguacrdavlwith = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaexpcond.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAEXPCOND() {
        return localguaexpcond;
    }

    /**
     * Define el valor de la propiedad localguaexpcond.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAEXPCOND(String value) {
        this.localguaexpcond = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaexptype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAEXPTYPE() {
        return localguaexptype;
    }

    /**
     * Define el valor de la propiedad localguaexptype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAEXPTYPE(String value) {
        this.localguaexptype = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaextndetails.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAEXTNDETAILS() {
        return localguaextndetails;
    }

    /**
     * Define el valor de la propiedad localguaextndetails.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAEXTNDETAILS(String value) {
        this.localguaextndetails = value;
    }

    /**
     * Obtiene el valor de la propiedad localguanotifdetails.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUANOTIFDETAILS() {
        return localguanotifdetails;
    }

    /**
     * Define el valor de la propiedad localguanotifdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUANOTIFDETAILS(String value) {
        this.localguanotifdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad localguanotifprd.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOCALGUANOTIFPRD() {
        return localguanotifprd;
    }

    /**
     * Define el valor de la propiedad localguanotifprd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOCALGUANOTIFPRD(BigDecimal value) {
        this.localguanotifprd = value;
    }

    /**
     * Obtiene el valor de la propiedad localguarulenarrat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUARULENARRAT() {
        return localguarulenarrat;
    }

    /**
     * Define el valor de la propiedad localguarulenarrat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUARULENARRAT(String value) {
        this.localguarulenarrat = value;
    }

    /**
     * Obtiene el valor de la propiedad localguatransferable.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUATRANSFERABLE() {
        return localguatransferable;
    }

    /**
     * Define el valor de la propiedad localguatransferable.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUATRANSFERABLE(String value) {
        this.localguatransferable = value;
    }

    /**
     * Obtiene el valor de la propiedad localguatrnfcond.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUATRNFCOND() {
        return localguatrnfcond;
    }

    /**
     * Define el valor de la propiedad localguatrnfcond.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUATRNFCOND(String value) {
        this.localguatrnfcond = value;
    }

    /**
     * Obtiene el valor de la propiedad localcurrcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALCURRCODE() {
        return localcurrcode;
    }

    /**
     * Define el valor de la propiedad localcurrcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALCURRCODE(String value) {
        this.localcurrcode = value;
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
     * Obtiene el valor de la propiedad pymtretnamount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPYMTRETNAMOUNT() {
        return pymtretnamount;
    }

    /**
     * Define el valor de la propiedad pymtretnamount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPYMTRETNAMOUNT(BigDecimal value) {
        this.pymtretnamount = value;
    }

    /**
     * Obtiene el valor de la propiedad pymtretnpercentage.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPYMTRETNPERCENTAGE() {
        return pymtretnpercentage;
    }

    /**
     * Define el valor de la propiedad pymtretnpercentage.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPYMTRETNPERCENTAGE(BigDecimal value) {
        this.pymtretnpercentage = value;
    }

    /**
     * Obtiene el valor de la propiedad noperiod.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOPERIOD() {
        return noperiod;
    }

    /**
     * Define el valor de la propiedad noperiod.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOPERIOD(BigDecimal value) {
        this.noperiod = value;
    }

    /**
     * Obtiene el valor de la propiedad typactivity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTYPACTIVITY() {
        return typactivity;
    }

    /**
     * Define el valor de la propiedad typactivity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTYPACTIVITY(String value) {
        this.typactivity = value;
    }

    /**
     * Obtiene el valor de la propiedad pymtretnunit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPYMTRETNUNIT() {
        return pymtretnunit;
    }

    /**
     * Define el valor de la propiedad pymtretnunit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPYMTRETNUNIT(String value) {
        this.pymtretnunit = value;
    }

    /**
     * Obtiene el valor de la propiedad pytmretnadditionaldtls.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPYTMRETNADDITIONALDTLS() {
        return pytmretnadditionaldtls;
    }

    /**
     * Define el valor de la propiedad pytmretnadditionaldtls.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPYTMRETNADDITIONALDTLS(String value) {
        this.pytmretnadditionaldtls = value;
    }

    /**
     * Obtiene el valor de la propiedad printstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRINTSTATUS() {
        return printstatus;
    }

    /**
     * Define el valor de la propiedad printstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRINTSTATUS(String value) {
        this.printstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad reprintstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREPRINTSTATUS() {
        return reprintstatus;
    }

    /**
     * Define el valor de la propiedad reprintstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREPRINTSTATUS(String value) {
        this.reprintstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad altcustno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTCUSTNO() {
        return altcustno;
    }

    /**
     * Define el valor de la propiedad altcustno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTCUSTNO(String value) {
        this.altcustno = value;
    }

    /**
     * Obtiene el valor de la propiedad backedbyloan.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBACKEDBYLOAN() {
        return backedbyloan;
    }

    /**
     * Define el valor de la propiedad backedbyloan.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBACKEDBYLOAN(String value) {
        this.backedbyloan = value;
    }

    /**
     * Obtiene el valor de la propiedad baseamount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBASEAMOUNT() {
        return baseamount;
    }

    /**
     * Define el valor de la propiedad baseamount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBASEAMOUNT(BigDecimal value) {
        this.baseamount = value;
    }

    /**
     * Obtiene el valor de la propiedad baseccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBASECCY() {
        return baseccy;
    }

    /**
     * Define el valor de la propiedad baseccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBASECCY(String value) {
        this.baseccy = value;
    }

    /**
     * Obtiene el valor de la propiedad bgcreationdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBGCREATIONDATE() {
        return bgcreationdate;
    }

    /**
     * Define el valor de la propiedad bgcreationdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBGCREATIONDATE(XMLGregorianCalendar value) {
        this.bgcreationdate = value;
    }

    /**
     * Obtiene el valor de la propiedad claimpaymentbranch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAIMPAYMENTBRANCH() {
        return claimpaymentbranch;
    }

    /**
     * Define el valor de la propiedad claimpaymentbranch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAIMPAYMENTBRANCH(String value) {
        this.claimpaymentbranch = value;
    }

    /**
     * Obtiene el valor de la propiedad claimpaymentccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAIMPAYMENTCCY() {
        return claimpaymentccy;
    }

    /**
     * Define el valor de la propiedad claimpaymentccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAIMPAYMENTCCY(String value) {
        this.claimpaymentccy = value;
    }

    /**
     * Obtiene el valor de la propiedad claimpayemntdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMPAYEMNTDATE() {
        return claimpayemntdate;
    }

    /**
     * Define el valor de la propiedad claimpayemntdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMPAYEMNTDATE(XMLGregorianCalendar value) {
        this.claimpayemntdate = value;
    }

    /**
     * Obtiene el valor de la propiedad data1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA1() {
        return data1;
    }

    /**
     * Define el valor de la propiedad data1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA1(String value) {
        this.data1 = value;
    }

    /**
     * Obtiene el valor de la propiedad data2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA2() {
        return data2;
    }

    /**
     * Define el valor de la propiedad data2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA2(String value) {
        this.data2 = value;
    }

    /**
     * Obtiene el valor de la propiedad data3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA3() {
        return data3;
    }

    /**
     * Define el valor de la propiedad data3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA3(String value) {
        this.data3 = value;
    }

    /**
     * Obtiene el valor de la propiedad data4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA4() {
        return data4;
    }

    /**
     * Define el valor de la propiedad data4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA4(String value) {
        this.data4 = value;
    }

    /**
     * Obtiene el valor de la propiedad data5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA5() {
        return data5;
    }

    /**
     * Define el valor de la propiedad data5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA5(String value) {
        this.data5 = value;
    }

    /**
     * Obtiene el valor de la propiedad data6.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA6() {
        return data6;
    }

    /**
     * Define el valor de la propiedad data6.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA6(String value) {
        this.data6 = value;
    }

    /**
     * Obtiene el valor de la propiedad data7.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA7() {
        return data7;
    }

    /**
     * Define el valor de la propiedad data7.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA7(String value) {
        this.data7 = value;
    }

    /**
     * Obtiene el valor de la propiedad data8.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA8() {
        return data8;
    }

    /**
     * Define el valor de la propiedad data8.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA8(String value) {
        this.data8 = value;
    }

    /**
     * Obtiene el valor de la propiedad data9.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATA9() {
        return data9;
    }

    /**
     * Define el valor de la propiedad data9.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATA9(String value) {
        this.data9 = value;
    }

    /**
     * Obtiene el valor de la propiedad endorsablitytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getENDORSABLITYTYPE() {
        return endorsablitytype;
    }

    /**
     * Define el valor de la propiedad endorsablitytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setENDORSABLITYTYPE(String value) {
        this.endorsablitytype = value;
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
     * Obtiene el valor de la propiedad rolldate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getROLLDATE() {
        return rolldate;
    }

    /**
     * Define el valor de la propiedad rolldate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setROLLDATE(XMLGregorianCalendar value) {
        this.rolldate = value;
    }

    /**
     * Obtiene el valor de la propiedad extendedmaturitydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXTENDEDMATURITYDATE() {
        return extendedmaturitydate;
    }

    /**
     * Define el valor de la propiedad extendedmaturitydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXTENDEDMATURITYDATE(XMLGregorianCalendar value) {
        this.extendedmaturitydate = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteeblkcde.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEEBLKCDE() {
        return guaranteeblkcde;
    }

    /**
     * Define el valor de la propiedad guaranteeblkcde.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEEBLKCDE(String value) {
        this.guaranteeblkcde = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteeblocktype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEEBLOCKTYPE() {
        return guaranteeblocktype;
    }

    /**
     * Define el valor de la propiedad guaranteeblocktype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEEBLOCKTYPE(String value) {
        this.guaranteeblocktype = value;
    }

    /**
     * Obtiene el valor de la propiedad reissue.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREISSUE() {
        return reissue;
    }

    /**
     * Define el valor de la propiedad reissue.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREISSUE(String value) {
        this.reissue = value;
    }

    /**
     * Obtiene el valor de la propiedad reissuersn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREISSUERSN() {
        return reissuersn;
    }

    /**
     * Define el valor de la propiedad reissuersn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREISSUERSN(String value) {
        this.reissuersn = value;
    }

    /**
     * Obtiene el valor de la propiedad repcustomerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREPCUSTOMERID() {
        return repcustomerid;
    }

    /**
     * Define el valor de la propiedad repcustomerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREPCUSTOMERID(String value) {
        this.repcustomerid = value;
    }

    /**
     * Obtiene el valor de la propiedad repcustomername.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREPCUSTOMERNAME() {
        return repcustomername;
    }

    /**
     * Define el valor de la propiedad repcustomername.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREPCUSTOMERNAME(String value) {
        this.repcustomername = value;
    }

    /**
     * Obtiene el valor de la propiedad rollovercount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getROLLOVERCOUNT() {
        return rollovercount;
    }

    /**
     * Define el valor de la propiedad rollovercount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setROLLOVERCOUNT(BigDecimal value) {
        this.rollovercount = value;
    }

    /**
     * Obtiene el valor de la propiedad sourcecode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCECODE() {
        return sourcecode;
    }

    /**
     * Define el valor de la propiedad sourcecode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCECODE(String value) {
        this.sourcecode = value;
    }

    /**
     * Obtiene el valor de la propiedad loanaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANACCNO() {
        return loanaccno;
    }

    /**
     * Define el valor de la propiedad loanaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANACCNO(String value) {
        this.loanaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad advicetype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADVICETYPE() {
        return advicetype;
    }

    /**
     * Define el valor de la propiedad advicetype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADVICETYPE(String value) {
        this.advicetype = value;
    }

    /**
     * Obtiene el valor de la propiedad autoliqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQD() {
        return autoliqd;
    }

    /**
     * Define el valor de la propiedad autoliqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQD(String value) {
        this.autoliqd = value;
    }

    /**
     * Obtiene el valor de la propiedad sectorcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSECTORCD() {
        return sectorcd;
    }

    /**
     * Define el valor de la propiedad sectorcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSECTORCD(String value) {
        this.sectorcd = value;
    }

    /**
     * Obtiene el valor de la propiedad holderbuscd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLDERBUSCD() {
        return holderbuscd;
    }

    /**
     * Define el valor de la propiedad holderbuscd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLDERBUSCD(String value) {
        this.holderbuscd = value;
    }

    /**
     * Obtiene el valor de la propiedad holderinstcomcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLDERINSTCOMCD() {
        return holderinstcomcd;
    }

    /**
     * Define el valor de la propiedad holderinstcomcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLDERINSTCOMCD(String value) {
        this.holderinstcomcd = value;
    }

    /**
     * Obtiene el valor de la propiedad revtxnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVTXNID() {
        return revtxnid;
    }

    /**
     * Define el valor de la propiedad revtxnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVTXNID(String value) {
        this.revtxnid = value;
    }

    /**
     * Obtiene el valor de la propiedad contractstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTSTATUS() {
        return contractstatus;
    }

    /**
     * Define el valor de la propiedad contractstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTSTATUS(String value) {
        this.contractstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad benbusinesscode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENBUSINESSCODE() {
        return benbusinesscode;
    }

    /**
     * Define el valor de la propiedad benbusinesscode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENBUSINESSCODE(String value) {
        this.benbusinesscode = value;
    }

    /**
     * Obtiene el valor de la propiedad bencompcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENCOMPCODE() {
        return bencompcode;
    }

    /**
     * Define el valor de la propiedad bencompcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENCOMPCODE(String value) {
        this.bencompcode = value;
    }

    /**
     * Obtiene el valor de la propiedad bankcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBANKCODE() {
        return bankcode;
    }

    /**
     * Define el valor de la propiedad bankcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBANKCODE(String value) {
        this.bankcode = value;
    }

    /**
     * Obtiene el valor de la propiedad claimpaidto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAIMPAIDTO() {
        return claimpaidto;
    }

    /**
     * Define el valor de la propiedad claimpaidto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAIMPAIDTO(String value) {
        this.claimpaidto = value;
    }

    /**
     * Gets the value of the partyDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the partyDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPartyDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.PartyDetails }
     * 
     * 
     * @return
     *     The value of the partyDetails property.
     */
    public List<GuaranteeFullType.PartyDetails> getPartyDetails() {
        if (partyDetails == null) {
            partyDetails = new ArrayList<>();
        }
        return this.partyDetails;
    }

    /**
     * Gets the value of the adviceDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the adviceDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdviceDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.AdviceDetails }
     * 
     * 
     * @return
     *     The value of the adviceDetails property.
     */
    public List<GuaranteeFullType.AdviceDetails> getAdviceDetails() {
        if (adviceDetails == null) {
            adviceDetails = new ArrayList<>();
        }
        return this.adviceDetails;
    }

    /**
     * Gets the value of the documentsDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the documentsDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocumentsDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.DocumentsDetails }
     * 
     * 
     * @return
     *     The value of the documentsDetails property.
     */
    public List<GuaranteeFullType.DocumentsDetails> getDocumentsDetails() {
        if (documentsDetails == null) {
            documentsDetails = new ArrayList<>();
        }
        return this.documentsDetails;
    }

    /**
     * Obtiene el valor de la propiedad shipmentDetails.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.ShipmentDetails }
     *     
     */
    public GuaranteeFullType.ShipmentDetails getShipmentDetails() {
        return shipmentDetails;
    }

    /**
     * Define el valor de la propiedad shipmentDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.ShipmentDetails }
     *     
     */
    public void setShipmentDetails(GuaranteeFullType.ShipmentDetails value) {
        this.shipmentDetails = value;
    }

    /**
     * Gets the value of the tracerDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the tracerDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTracerDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.TracerDetails }
     * 
     * 
     * @return
     *     The value of the tracerDetails property.
     */
    public List<GuaranteeFullType.TracerDetails> getTracerDetails() {
        if (tracerDetails == null) {
            tracerDetails = new ArrayList<>();
        }
        return this.tracerDetails;
    }

    /**
     * Gets the value of the drafts property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the drafts property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDrafts().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<GuaranteeFullType.Drafts> getDrafts() {
        if (drafts == null) {
            drafts = new ArrayList<>();
        }
        return this.drafts;
    }

    /**
     * Obtiene el valor de la propiedad controlLc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.ControlLc }
     *     
     */
    public GuaranteeFullType.ControlLc getControlLc() {
        return controlLc;
    }

    /**
     * Define el valor de la propiedad controlLc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.ControlLc }
     *     
     */
    public void setControlLc(GuaranteeFullType.ControlLc value) {
        this.controlLc = value;
    }

    /**
     * Gets the value of the transdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the transdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransdet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.Transdet }
     * 
     * 
     * @return
     *     The value of the transdet property.
     */
    public List<GuaranteeFullType.Transdet> getTransdet() {
        if (transdet == null) {
            transdet = new ArrayList<>();
        }
        return this.transdet;
    }

    /**
     * Gets the value of the contractLimits property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the contractLimits property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getContractLimits().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.ContractLimits }
     * 
     * 
     * @return
     *     The value of the contractLimits property.
     */
    public List<GuaranteeFullType.ContractLimits> getContractLimits() {
        if (contractLimits == null) {
            contractLimits = new ArrayList<>();
        }
        return this.contractLimits;
    }

    /**
     * Obtiene el valor de la propiedad goodsDetailsMaster.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.GoodsDetailsMaster }
     *     
     */
    public GuaranteeFullType.GoodsDetailsMaster getGoodsDetailsMaster() {
        return goodsDetailsMaster;
    }

    /**
     * Define el valor de la propiedad goodsDetailsMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.GoodsDetailsMaster }
     *     
     */
    public void setGoodsDetailsMaster(GuaranteeFullType.GoodsDetailsMaster value) {
        this.goodsDetailsMaster = value;
    }

    /**
     * Gets the value of the goodsDetailsDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the goodsDetailsDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGoodsDetailsDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.GoodsDetailsDetail }
     * 
     * 
     * @return
     *     The value of the goodsDetailsDetail property.
     */
    public List<GuaranteeFullType.GoodsDetailsDetail> getGoodsDetailsDetail() {
        if (goodsDetailsDetail == null) {
            goodsDetailsDetail = new ArrayList<>();
        }
        return this.goodsDetailsDetail;
    }

    /**
     * Obtiene el valor de la propiedad splcondBen.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.SplcondBen }
     *     
     */
    public GuaranteeFullType.SplcondBen getSplcondBen() {
        return splcondBen;
    }

    /**
     * Define el valor de la propiedad splcondBen.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.SplcondBen }
     *     
     */
    public void setSplcondBen(GuaranteeFullType.SplcondBen value) {
        this.splcondBen = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondRecv.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.SplcondRecv }
     *     
     */
    public GuaranteeFullType.SplcondRecv getSplcondRecv() {
        return splcondRecv;
    }

    /**
     * Define el valor de la propiedad splcondRecv.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.SplcondRecv }
     *     
     */
    public void setSplcondRecv(GuaranteeFullType.SplcondRecv value) {
        this.splcondRecv = value;
    }

    /**
     * Gets the value of the assigneeDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the assigneeDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAssigneeDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.AssigneeDet }
     * 
     * 
     * @return
     *     The value of the assigneeDet property.
     */
    public List<GuaranteeFullType.AssigneeDet> getAssigneeDet() {
        if (assigneeDet == null) {
            assigneeDet = new ArrayList<>();
        }
        return this.assigneeDet;
    }

    /**
     * Gets the value of the termsConds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the termsConds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTermsConds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.TermsConds }
     * 
     * 
     * @return
     *     The value of the termsConds property.
     */
    public List<GuaranteeFullType.TermsConds> getTermsConds() {
        if (termsConds == null) {
            termsConds = new ArrayList<>();
        }
        return this.termsConds;
    }

    /**
     * Obtiene el valor de la propiedad reverse.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.Reverse }
     *     
     */
    public GuaranteeFullType.Reverse getReverse() {
        return reverse;
    }

    /**
     * Define el valor de la propiedad reverse.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.Reverse }
     *     
     */
    public void setReverse(GuaranteeFullType.Reverse value) {
        this.reverse = value;
    }

    /**
     * Gets the value of the schedule property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the schedule property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSchedule().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.Schedule }
     * 
     * 
     * @return
     *     The value of the schedule property.
     */
    public List<GuaranteeFullType.Schedule> getSchedule() {
        if (schedule == null) {
            schedule = new ArrayList<>();
        }
        return this.schedule;
    }

    /**
     * Obtiene el valor de la propiedad closSettlementDetails.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.ClosSettlementDetails }
     *     
     */
    public GuaranteeFullType.ClosSettlementDetails getClosSettlementDetails() {
        return closSettlementDetails;
    }

    /**
     * Define el valor de la propiedad closSettlementDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.ClosSettlementDetails }
     *     
     */
    public void setClosSettlementDetails(GuaranteeFullType.ClosSettlementDetails value) {
        this.closSettlementDetails = value;
    }

    /**
     * Gets the value of the reabjEvent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the reabjEvent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getReabjEvent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.ReabjEvent }
     * 
     * 
     * @return
     *     The value of the reabjEvent property.
     */
    public List<GuaranteeFullType.ReabjEvent> getReabjEvent() {
        if (reabjEvent == null) {
            reabjEvent = new ArrayList<>();
        }
        return this.reabjEvent;
    }

    /**
     * Obtiene el valor de la propiedad readjmaster.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.Readjmaster }
     *     
     */
    public GuaranteeFullType.Readjmaster getReadjmaster() {
        return readjmaster;
    }

    /**
     * Define el valor de la propiedad readjmaster.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.Readjmaster }
     *     
     */
    public void setReadjmaster(GuaranteeFullType.Readjmaster value) {
        this.readjmaster = value;
    }

    /**
     * Gets the value of the printLog property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the printLog property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPrintLog().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeFullType.PrintLog }
     * 
     * 
     * @return
     *     The value of the printLog property.
     */
    public List<GuaranteeFullType.PrintLog> getPrintLog() {
        if (printLog == null) {
            printLog = new ArrayList<>();
        }
        return this.printLog;
    }

    /**
     * Obtiene el valor de la propiedad pickupPickedupDetails.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeFullType.PickupPickedupDetails }
     *     
     */
    public GuaranteeFullType.PickupPickedupDetails getPickupPickedupDetails() {
        return pickupPickedupDetails;
    }

    /**
     * Define el valor de la propiedad pickupPickedupDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeFullType.PickupPickedupDetails }
     *     
     */
    public void setPickupPickedupDetails(GuaranteeFullType.PickupPickedupDetails value) {
        this.pickupPickedupDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsFullType }
     *     
     */
    public TxnCommDtlsFullType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsFullType }
     *     
     */
    public void setCommission(TxnCommDtlsFullType value) {
        this.commission = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsFullType }
     *     
     */
    public TFTxnChgDtlsFullType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsFullType }
     *     
     */
    public void setCharges(TFTxnChgDtlsFullType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsFullType }
     *     
     */
    public TFTxnSetlDtlsFullType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsFullType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsFullType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlFullType }
     *     
     */
    public TXnCltrlFullType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlFullType }
     *     
     */
    public void setCollateralDetails(TXnCltrlFullType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxFullType }
     *     
     */
    public TxnTaxFullType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxFullType }
     *     
     */
    public void setTaxes(TxnTaxFullType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsFullType }
     *     
     */
    public TxnLnkDtlsFullType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsFullType }
     *     
     */
    public void setLinkages(TxnLnkDtlsFullType value) {
        this.linkages = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFFullType }
     *     
     */
    public CSCTFUDFFullType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFFullType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFFullType value) {
        this.txnFldMaster = value;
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
     * Obtiene el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccbclnkFullType }
     *     
     */
    public LccbclnkFullType getLctbsLccbclnkMaster() {
        return lctbsLccbclnkMaster;
    }

    /**
     * Define el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccbclnkFullType }
     *     
     */
    public void setLctbsLccbclnkMaster(LccbclnkFullType value) {
        this.lctbsLccbclnkMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad split.
     * 
     * @return
     *     possible object is
     *     {@link TFSplitDtlsFullType }
     *     
     */
    public TFSplitDtlsFullType getSplit() {
        return split;
    }

    /**
     * Define el valor de la propiedad split.
     * 
     * @param value
     *     allowed object is
     *     {@link TFSplitDtlsFullType }
     *     
     */
    public void setSplit(TFSplitDtlsFullType value) {
        this.split = value;
    }

    /**
     * Obtiene el valor de la propiedad bcpref.
     * 
     * @return
     *     possible object is
     *     {@link BcctrprfFullType }
     *     
     */
    public BcctrprfFullType getBcpref() {
        return bcpref;
    }

    /**
     * Define el valor de la propiedad bcpref.
     * 
     * @param value
     *     allowed object is
     *     {@link BcctrprfFullType }
     *     
     */
    public void setBcpref(BcctrprfFullType value) {
        this.bcpref = value;
    }

    /**
     * Obtiene el valor de la propiedad brokMaster.
     * 
     * @return
     *     possible object is
     *     {@link BccbrdetFullType }
     *     
     */
    public BccbrdetFullType getBrokMaster() {
        return brokMaster;
    }

    /**
     * Define el valor de la propiedad brokMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link BccbrdetFullType }
     *     
     */
    public void setBrokMaster(BccbrdetFullType value) {
        this.brokMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCFullType }
     *     
     */
    public CSCTFDOCFullType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCFullType }
     *     
     */
    public void setMaster(CSCTFDOCFullType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsFullType }
     *     
     */
    public RemarksDtlsFullType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsFullType }
     *     
     */
    public void setRemarksMain(RemarksDtlsFullType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad comnmsgMaster.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgFullType }
     *     
     */
    public ComnGrpMsgFullType getComnmsgMaster() {
        return comnmsgMaster;
    }

    /**
     * Define el valor de la propiedad comnmsgMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgFullType }
     *     
     */
    public void setComnmsgMaster(ComnGrpMsgFullType value) {
        this.comnmsgMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsFullType }
     *     
     */
    public TFContInsDtlsFullType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsFullType }
     *     
     */
    public void setInstruction(TFContInsDtlsFullType value) {
        this.instruction = value;
    }

    /**
     * Obtiene el valor de la propiedad event.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsFullType }
     *     
     */
    public EvntsDetailsFullType getEvent() {
        return event;
    }

    /**
     * Define el valor de la propiedad event.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsFullType }
     *     
     */
    public void setEvent(EvntsDetailsFullType value) {
        this.event = value;
    }

    /**
     * Obtiene el valor de la propiedad mmodesdtls.
     * 
     * @return
     *     possible object is
     *     {@link CscmmstlFullType }
     *     
     */
    public CscmmstlFullType getMMODESDTLS() {
        return mmodesdtls;
    }

    /**
     * Define el valor de la propiedad mmodesdtls.
     * 
     * @param value
     *     allowed object is
     *     {@link CscmmstlFullType }
     *     
     */
    public void setMMODESDTLS(CscmmstlFullType value) {
        this.mmodesdtls = value;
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
     *         <element name="MSGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Fft-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SINGLEFFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "msgtyp",
        "prty",
        "prtyid",
        "prtyname",
        "medium",
        "priority",
        "supress",
        "chgreqd",
        "esn",
        "fftDetails"
    })
    public static class AdviceDetails {

        @XmlElement(name = "MSGTYP")
        protected String msgtyp;
        @XmlElement(name = "PRTY")
        protected String prty;
        @XmlElement(name = "PRTYID")
        protected String prtyid;
        @XmlElement(name = "PRTYNAME")
        protected String prtyname;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "CHGREQD")
        protected String chgreqd;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "Fft-Details")
        protected List<GuaranteeFullType.AdviceDetails.FftDetails> fftDetails;

        /**
         * Obtiene el valor de la propiedad msgtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYP() {
            return msgtyp;
        }

        /**
         * Define el valor de la propiedad msgtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYP(String value) {
            this.msgtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad prty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTY() {
            return prty;
        }

        /**
         * Define el valor de la propiedad prty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTY(String value) {
            this.prty = value;
        }

        /**
         * Obtiene el valor de la propiedad prtyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYID() {
            return prtyid;
        }

        /**
         * Define el valor de la propiedad prtyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYID(String value) {
            this.prtyid = value;
        }

        /**
         * Obtiene el valor de la propiedad prtyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYNAME() {
            return prtyname;
        }

        /**
         * Define el valor de la propiedad prtyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYNAME(String value) {
            this.prtyname = value;
        }

        /**
         * Obtiene el valor de la propiedad medium.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDIUM() {
            return medium;
        }

        /**
         * Define el valor de la propiedad medium.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDIUM(String value) {
            this.medium = value;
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
         * Obtiene el valor de la propiedad supress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUPRESS() {
            return supress;
        }

        /**
         * Define el valor de la propiedad supress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUPRESS(String value) {
            this.supress = value;
        }

        /**
         * Obtiene el valor de la propiedad chgreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGREQD() {
            return chgreqd;
        }

        /**
         * Define el valor de la propiedad chgreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGREQD(String value) {
            this.chgreqd = value;
        }

        /**
         * Obtiene el valor de la propiedad esn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getESN() {
            return esn;
        }

        /**
         * Define el valor de la propiedad esn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setESN(BigDecimal value) {
            this.esn = value;
        }

        /**
         * Gets the value of the fftDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fftDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFftDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeFullType.AdviceDetails.FftDetails }
         * 
         * 
         * @return
         *     The value of the fftDetails property.
         */
        public List<GuaranteeFullType.AdviceDetails.FftDetails> getFftDetails() {
            if (fftDetails == null) {
                fftDetails = new ArrayList<>();
            }
            return this.fftDetails;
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
         *         <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SINGLEFFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "fftinscd",
            "fftinsdesc",
            "singlefft"
        })
        public static class FftDetails {

            @XmlElement(name = "FFTINSCD")
            protected String fftinscd;
            @XmlElement(name = "FFTINSDESC")
            protected String fftinsdesc;
            @XmlElement(name = "SINGLEFFT")
            protected String singlefft;

            /**
             * Obtiene el valor de la propiedad fftinscd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFFTINSCD() {
                return fftinscd;
            }

            /**
             * Define el valor de la propiedad fftinscd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFFTINSCD(String value) {
                this.fftinscd = value;
            }

            /**
             * Obtiene el valor de la propiedad fftinsdesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFFTINSDESC() {
                return fftinsdesc;
            }

            /**
             * Define el valor de la propiedad fftinsdesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFFTINSDESC(String value) {
                this.fftinsdesc = value;
            }

            /**
             * Obtiene el valor de la propiedad singlefft.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSINGLEFFT() {
                return singlefft;
            }

            /**
             * Define el valor de la propiedad singlefft.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSINGLEFFT(String value) {
                this.singlefft = value;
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
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="ASSIGNEE_ID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ASSIGNEE_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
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
        "account",
        "acccy",
        "amtbillccy",
        "assigneeid",
        "assigneename",
        "sequence"
    })
    public static class AssigneeDet {

        @XmlElement(name = "ACCOUNT", required = true)
        protected String account;
        @XmlElement(name = "ACCCY", required = true)
        protected String acccy;
        @XmlElement(name = "AMT_BILL_CCY", required = true)
        protected BigDecimal amtbillccy;
        @XmlElement(name = "ASSIGNEE_ID", required = true)
        protected String assigneeid;
        @XmlElement(name = "ASSIGNEE_NAME")
        protected String assigneename;
        @XmlElement(name = "SEQUENCE", required = true)
        protected BigDecimal sequence;

        /**
         * Obtiene el valor de la propiedad account.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNT() {
            return account;
        }

        /**
         * Define el valor de la propiedad account.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNT(String value) {
            this.account = value;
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
         * Obtiene el valor de la propiedad amtbillccy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTBILLCCY() {
            return amtbillccy;
        }

        /**
         * Define el valor de la propiedad amtbillccy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTBILLCCY(BigDecimal value) {
            this.amtbillccy = value;
        }

        /**
         * Obtiene el valor de la propiedad assigneeid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSIGNEEID() {
            return assigneeid;
        }

        /**
         * Define el valor de la propiedad assigneeid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSIGNEEID(String value) {
            this.assigneeid = value;
        }

        /**
         * Obtiene el valor de la propiedad assigneename.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSIGNEENAME() {
            return assigneename;
        }

        /**
         * Define el valor de la propiedad assigneename.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSIGNEENAME(String value) {
            this.assigneename = value;
        }

        /**
         * Obtiene el valor de la propiedad sequence.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCE() {
            return sequence;
        }

        /**
         * Define el valor de la propiedad sequence.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCE(BigDecimal value) {
            this.sequence = value;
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
     *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLMNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contractrefno",
        "eventseqno",
        "sttlacc",
        "sttlbrn",
        "sttlmntccy",
        "sttlamt",
        "sttlmode"
    })
    public static class ClosSettlementDetails {

        @XmlElement(name = "CONTRACTREFNO")
        protected String contractrefno;
        @XmlElement(name = "EVENTSEQNO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLMNTCCY")
        protected String sttlmntccy;
        @XmlElement(name = "STTLAMT")
        protected BigDecimal sttlamt;
        @XmlElement(name = "STTLMODE")
        protected String sttlmode;

        /**
         * Obtiene el valor de la propiedad contractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Define el valor de la propiedad contractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Define el valor de la propiedad eventseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLACC() {
            return sttlacc;
        }

        /**
         * Define el valor de la propiedad sttlacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLACC(String value) {
            this.sttlacc = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLBRN() {
            return sttlbrn;
        }

        /**
         * Define el valor de la propiedad sttlbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLBRN(String value) {
            this.sttlbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlmntccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMNTCCY() {
            return sttlmntccy;
        }

        /**
         * Define el valor de la propiedad sttlmntccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMNTCCY(String value) {
            this.sttlmntccy = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTTLAMT() {
            return sttlamt;
        }

        /**
         * Define el valor de la propiedad sttlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTTLAMT(BigDecimal value) {
            this.sttlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMODE() {
            return sttlmode;
        }

        /**
         * Define el valor de la propiedad sttlmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMODE(String value) {
            this.sttlmode = value;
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
     *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIMITUAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABILITY_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "amounttag",
        "custno",
        "linkagetype",
        "linkageperc",
        "partytyp",
        "limituamt",
        "slno",
        "linkedrefno",
        "liabilitynumber"
    })
    public static class ContractLimits {

        @XmlElement(name = "AMOUNTTAG")
        protected String amounttag;
        @XmlElement(name = "CUSTNO")
        protected String custno;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKAGEPERC")
        protected BigDecimal linkageperc;
        @XmlElement(name = "PARTYTYP")
        protected String partytyp;
        @XmlElement(name = "LIMITUAMT")
        protected BigDecimal limituamt;
        @XmlElement(name = "SLNO")
        protected BigDecimal slno;
        @XmlElement(name = "LINKEDREFNO")
        protected String linkedrefno;
        @XmlElement(name = "LIABILITY_NUMBER")
        protected String liabilitynumber;

        /**
         * Obtiene el valor de la propiedad amounttag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTTAG() {
            return amounttag;
        }

        /**
         * Define el valor de la propiedad amounttag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTTAG(String value) {
            this.amounttag = value;
        }

        /**
         * Obtiene el valor de la propiedad custno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTNO() {
            return custno;
        }

        /**
         * Define el valor de la propiedad custno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTNO(String value) {
            this.custno = value;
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
         * Obtiene el valor de la propiedad linkageperc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAGEPERC() {
            return linkageperc;
        }

        /**
         * Define el valor de la propiedad linkageperc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAGEPERC(BigDecimal value) {
            this.linkageperc = value;
        }

        /**
         * Obtiene el valor de la propiedad partytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTYP() {
            return partytyp;
        }

        /**
         * Define el valor de la propiedad partytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTYP(String value) {
            this.partytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad limituamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIMITUAMT() {
            return limituamt;
        }

        /**
         * Define el valor de la propiedad limituamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIMITUAMT(BigDecimal value) {
            this.limituamt = value;
        }

        /**
         * Obtiene el valor de la propiedad slno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNO() {
            return slno;
        }

        /**
         * Define el valor de la propiedad slno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNO(BigDecimal value) {
            this.slno = value;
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
         * Obtiene el valor de la propiedad liabilitynumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABILITYNUMBER() {
            return liabilitynumber;
        }

        /**
         * Define el valor de la propiedad liabilitynumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABILITYNUMBER(String value) {
            this.liabilitynumber = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class ControlLc {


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
     *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Clause-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
        "doccd",
        "doctyp",
        "docdesc",
        "docref",
        "doccpy",
        "nooforiginals",
        "docoriginal",
        "docdate",
        "clauseDetails"
    })
    public static class DocumentsDetails {

        @XmlElement(name = "DOCCD")
        protected String doccd;
        @XmlElement(name = "DOCTYP")
        protected String doctyp;
        @XmlElement(name = "DOCDESC")
        protected String docdesc;
        @XmlElement(name = "DOC_REF")
        protected String docref;
        @XmlElement(name = "DOCCPY")
        protected BigDecimal doccpy;
        @XmlElement(name = "NOOFORIGINALS")
        protected String nooforiginals;
        @XmlElement(name = "DOCORIGINAL")
        protected String docoriginal;
        @XmlElement(name = "DOC_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar docdate;
        @XmlElement(name = "Clause-Details")
        protected List<GuaranteeFullType.DocumentsDetails.ClauseDetails> clauseDetails;

        /**
         * Obtiene el valor de la propiedad doccd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCCD() {
            return doccd;
        }

        /**
         * Define el valor de la propiedad doccd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCCD(String value) {
            this.doccd = value;
        }

        /**
         * Obtiene el valor de la propiedad doctyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCTYP() {
            return doctyp;
        }

        /**
         * Define el valor de la propiedad doctyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCTYP(String value) {
            this.doctyp = value;
        }

        /**
         * Obtiene el valor de la propiedad docdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCDESC() {
            return docdesc;
        }

        /**
         * Define el valor de la propiedad docdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCDESC(String value) {
            this.docdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad docref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCREF() {
            return docref;
        }

        /**
         * Define el valor de la propiedad docref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCREF(String value) {
            this.docref = value;
        }

        /**
         * Obtiene el valor de la propiedad doccpy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOCCPY() {
            return doccpy;
        }

        /**
         * Define el valor de la propiedad doccpy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOCCPY(BigDecimal value) {
            this.doccpy = value;
        }

        /**
         * Obtiene el valor de la propiedad nooforiginals.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOOFORIGINALS() {
            return nooforiginals;
        }

        /**
         * Define el valor de la propiedad nooforiginals.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOOFORIGINALS(String value) {
            this.nooforiginals = value;
        }

        /**
         * Obtiene el valor de la propiedad docoriginal.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCORIGINAL() {
            return docoriginal;
        }

        /**
         * Define el valor de la propiedad docoriginal.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCORIGINAL(String value) {
            this.docoriginal = value;
        }

        /**
         * Obtiene el valor de la propiedad docdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDOCDATE() {
            return docdate;
        }

        /**
         * Define el valor de la propiedad docdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDOCDATE(XMLGregorianCalendar value) {
            this.docdate = value;
        }

        /**
         * Gets the value of the clauseDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clauseDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getClauseDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeFullType.DocumentsDetails.ClauseDetails }
         * 
         * 
         * @return
         *     The value of the clauseDetails property.
         */
        public List<GuaranteeFullType.DocumentsDetails.ClauseDetails> getClauseDetails() {
            if (clauseDetails == null) {
                clauseDetails = new ArrayList<>();
            }
            return this.clauseDetails;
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
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class ClauseDetails {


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
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PCTAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUCOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUCO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TELEPHNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FAXNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OPNPLCYFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICYUTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CVRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSURANCEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TELEXADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAREHOUSEADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "drftslno",
        "drfttnr",
        "pctamt",
        "crdaysfrm",
        "drawee",
        "addrs1",
        "addrs2",
        "addrs3",
        "insucompcd",
        "insuco",
        "addrsln1",
        "addrsln2",
        "addrsln3",
        "addrsln4",
        "insuexpdt",
        "insupolcyno",
        "telephno",
        "faxnumber",
        "opnplcyflg",
        "policyutlamt",
        "cvrdt",
        "insuranceamt",
        "telexaddr",
        "warehouseaddr",
        "draftamt",
        "draftpct",
        "draftDetails"
    })
    public static class Drafts {

        @XmlElement(name = "DRFTSLNO", required = true)
        protected BigDecimal drftslno;
        @XmlElement(name = "DRFTTNR")
        protected BigDecimal drfttnr;
        @XmlElement(name = "PCTAMT")
        protected String pctamt;
        @XmlElement(name = "CRDAYSFRM")
        protected String crdaysfrm;
        @XmlElement(name = "DRAWEE")
        protected String drawee;
        @XmlElement(name = "ADDRS1")
        protected String addrs1;
        @XmlElement(name = "ADDRS2")
        protected String addrs2;
        @XmlElement(name = "ADDRS3")
        protected String addrs3;
        @XmlElement(name = "INSUCOMPCD")
        protected String insucompcd;
        @XmlElement(name = "INSUCO")
        protected String insuco;
        @XmlElement(name = "ADDRSLN1")
        protected String addrsln1;
        @XmlElement(name = "ADDRSLN2")
        protected String addrsln2;
        @XmlElement(name = "ADDRSLN3")
        protected String addrsln3;
        @XmlElement(name = "ADDRSLN4")
        protected String addrsln4;
        @XmlElement(name = "INSUEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar insuexpdt;
        @XmlElement(name = "INSUPOLCYNO")
        protected String insupolcyno;
        @XmlElement(name = "TELEPHNO")
        protected String telephno;
        @XmlElement(name = "FAXNUMBER")
        protected String faxnumber;
        @XmlElement(name = "OPNPLCYFLG")
        protected String opnplcyflg;
        @XmlElement(name = "POLICYUTLAMT")
        protected BigDecimal policyutlamt;
        @XmlElement(name = "CVRDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar cvrdt;
        @XmlElement(name = "INSURANCEAMT")
        protected BigDecimal insuranceamt;
        @XmlElement(name = "TELEXADDR")
        protected String telexaddr;
        @XmlElement(name = "WAREHOUSEADDR")
        protected String warehouseaddr;
        @XmlElement(name = "DRAFTAMT")
        protected BigDecimal draftamt;
        @XmlElement(name = "DRAFTPCT")
        protected BigDecimal draftpct;
        @XmlElement(name = "Draft-Details")
        protected List<GuaranteeFullType.Drafts.DraftDetails> draftDetails;

        /**
         * Obtiene el valor de la propiedad drftslno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRFTSLNO() {
            return drftslno;
        }

        /**
         * Define el valor de la propiedad drftslno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRFTSLNO(BigDecimal value) {
            this.drftslno = value;
        }

        /**
         * Obtiene el valor de la propiedad drfttnr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRFTTNR() {
            return drfttnr;
        }

        /**
         * Define el valor de la propiedad drfttnr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRFTTNR(BigDecimal value) {
            this.drfttnr = value;
        }

        /**
         * Obtiene el valor de la propiedad pctamt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCTAMT() {
            return pctamt;
        }

        /**
         * Define el valor de la propiedad pctamt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCTAMT(String value) {
            this.pctamt = value;
        }

        /**
         * Obtiene el valor de la propiedad crdaysfrm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRDAYSFRM() {
            return crdaysfrm;
        }

        /**
         * Define el valor de la propiedad crdaysfrm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRDAYSFRM(String value) {
            this.crdaysfrm = value;
        }

        /**
         * Obtiene el valor de la propiedad drawee.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRAWEE() {
            return drawee;
        }

        /**
         * Define el valor de la propiedad drawee.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRAWEE(String value) {
            this.drawee = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS1() {
            return addrs1;
        }

        /**
         * Define el valor de la propiedad addrs1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS1(String value) {
            this.addrs1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS2() {
            return addrs2;
        }

        /**
         * Define el valor de la propiedad addrs2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS2(String value) {
            this.addrs2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS3() {
            return addrs3;
        }

        /**
         * Define el valor de la propiedad addrs3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS3(String value) {
            this.addrs3 = value;
        }

        /**
         * Obtiene el valor de la propiedad insucompcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUCOMPCD() {
            return insucompcd;
        }

        /**
         * Define el valor de la propiedad insucompcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUCOMPCD(String value) {
            this.insucompcd = value;
        }

        /**
         * Obtiene el valor de la propiedad insuco.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUCO() {
            return insuco;
        }

        /**
         * Define el valor de la propiedad insuco.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUCO(String value) {
            this.insuco = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN1() {
            return addrsln1;
        }

        /**
         * Define el valor de la propiedad addrsln1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN1(String value) {
            this.addrsln1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN2() {
            return addrsln2;
        }

        /**
         * Define el valor de la propiedad addrsln2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN2(String value) {
            this.addrsln2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN3() {
            return addrsln3;
        }

        /**
         * Define el valor de la propiedad addrsln3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN3(String value) {
            this.addrsln3 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN4() {
            return addrsln4;
        }

        /**
         * Define el valor de la propiedad addrsln4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN4(String value) {
            this.addrsln4 = value;
        }

        /**
         * Obtiene el valor de la propiedad insuexpdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSUEXPDT() {
            return insuexpdt;
        }

        /**
         * Define el valor de la propiedad insuexpdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSUEXPDT(XMLGregorianCalendar value) {
            this.insuexpdt = value;
        }

        /**
         * Obtiene el valor de la propiedad insupolcyno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUPOLCYNO() {
            return insupolcyno;
        }

        /**
         * Define el valor de la propiedad insupolcyno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUPOLCYNO(String value) {
            this.insupolcyno = value;
        }

        /**
         * Obtiene el valor de la propiedad telephno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEPHNO() {
            return telephno;
        }

        /**
         * Define el valor de la propiedad telephno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEPHNO(String value) {
            this.telephno = value;
        }

        /**
         * Obtiene el valor de la propiedad faxnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFAXNUMBER() {
            return faxnumber;
        }

        /**
         * Define el valor de la propiedad faxnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFAXNUMBER(String value) {
            this.faxnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad opnplcyflg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOPNPLCYFLG() {
            return opnplcyflg;
        }

        /**
         * Define el valor de la propiedad opnplcyflg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOPNPLCYFLG(String value) {
            this.opnplcyflg = value;
        }

        /**
         * Obtiene el valor de la propiedad policyutlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPOLICYUTLAMT() {
            return policyutlamt;
        }

        /**
         * Define el valor de la propiedad policyutlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPOLICYUTLAMT(BigDecimal value) {
            this.policyutlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad cvrdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCVRDT() {
            return cvrdt;
        }

        /**
         * Define el valor de la propiedad cvrdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCVRDT(XMLGregorianCalendar value) {
            this.cvrdt = value;
        }

        /**
         * Obtiene el valor de la propiedad insuranceamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSURANCEAMT() {
            return insuranceamt;
        }

        /**
         * Define el valor de la propiedad insuranceamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSURANCEAMT(BigDecimal value) {
            this.insuranceamt = value;
        }

        /**
         * Obtiene el valor de la propiedad telexaddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEXADDR() {
            return telexaddr;
        }

        /**
         * Define el valor de la propiedad telexaddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEXADDR(String value) {
            this.telexaddr = value;
        }

        /**
         * Obtiene el valor de la propiedad warehouseaddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAREHOUSEADDR() {
            return warehouseaddr;
        }

        /**
         * Define el valor de la propiedad warehouseaddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAREHOUSEADDR(String value) {
            this.warehouseaddr = value;
        }

        /**
         * Obtiene el valor de la propiedad draftamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRAFTAMT() {
            return draftamt;
        }

        /**
         * Define el valor de la propiedad draftamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRAFTAMT(BigDecimal value) {
            this.draftamt = value;
        }

        /**
         * Obtiene el valor de la propiedad draftpct.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRAFTPCT() {
            return draftpct;
        }

        /**
         * Define el valor de la propiedad draftpct.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRAFTPCT(BigDecimal value) {
            this.draftpct = value;
        }

        /**
         * Gets the value of the draftDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the draftDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDraftDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeFullType.Drafts.DraftDetails }
         * 
         * 
         * @return
         *     The value of the draftDetails property.
         */
        public List<GuaranteeFullType.Drafts.DraftDetails> getDraftDetails() {
            if (draftDetails == null) {
                draftDetails = new ArrayList<>();
            }
            return this.draftDetails;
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
         *         <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "amtnam",
            "amt"
        })
        public static class DraftDetails {

            @XmlElement(name = "AMTNAM", required = true)
            protected String amtnam;
            @XmlElement(name = "AMT")
            protected BigDecimal amt;

            /**
             * Obtiene el valor de la propiedad amtnam.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMTNAM() {
                return amtnam;
            }

            /**
             * Define el valor de la propiedad amtnam.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMTNAM(String value) {
                this.amtnam = value;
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
     *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "goodscode",
        "goodsdescr",
        "noofunits",
        "priceperunit",
        "avlunits"
    })
    public static class GoodsDetailsDetail {

        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;
        @XmlElement(name = "GOODS_DESCR")
        protected String goodsdescr;
        @XmlElement(name = "NO_OF_UNITS")
        protected BigDecimal noofunits;
        @XmlElement(name = "PRICE_PER_UNIT")
        protected BigDecimal priceperunit;
        @XmlElement(name = "AVL_UNITS")
        protected BigDecimal avlunits;

        /**
         * Obtiene el valor de la propiedad goodscode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSCODE() {
            return goodscode;
        }

        /**
         * Define el valor de la propiedad goodscode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSCODE(String value) {
            this.goodscode = value;
        }

        /**
         * Obtiene el valor de la propiedad goodsdescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSDESCR() {
            return goodsdescr;
        }

        /**
         * Define el valor de la propiedad goodsdescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSDESCR(String value) {
            this.goodsdescr = value;
        }

        /**
         * Obtiene el valor de la propiedad noofunits.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFUNITS() {
            return noofunits;
        }

        /**
         * Define el valor de la propiedad noofunits.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFUNITS(BigDecimal value) {
            this.noofunits = value;
        }

        /**
         * Obtiene el valor de la propiedad priceperunit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRICEPERUNIT() {
            return priceperunit;
        }

        /**
         * Define el valor de la propiedad priceperunit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRICEPERUNIT(BigDecimal value) {
            this.priceperunit = value;
        }

        /**
         * Obtiene el valor de la propiedad avlunits.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAVLUNITS() {
            return avlunits;
        }

        /**
         * Define el valor de la propiedad avlunits.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAVLUNITS(BigDecimal value) {
            this.avlunits = value;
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
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NUM_FIELD20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "ccy",
        "numfield20"
    })
    public static class GoodsDetailsMaster {

        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "NUM_FIELD20")
        protected BigDecimal numfield20;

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
         * Obtiene el valor de la propiedad numfield20.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMFIELD20() {
            return numfield20;
        }

        /**
         * Define el valor de la propiedad numfield20.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMFIELD20(BigDecimal value) {
            this.numfield20 = value;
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
     *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYCIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="Party-Other-Addresses" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "prtytyp",
        "partydesc",
        "partycifid",
        "custname",
        "custaddlin1",
        "custaddlin2",
        "custaddlin3",
        "custaddlin4",
        "countrycd",
        "custrefno",
        "custrefdate",
        "langcd",
        "altpartyid",
        "partyOtherAddresses"
    })
    public static class PartyDetails {

        @XmlElement(name = "PRTYTYP", required = true)
        protected String prtytyp;
        @XmlElement(name = "PARTYDESC")
        protected String partydesc;
        @XmlElement(name = "PARTYCIFID")
        protected String partycifid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "CUSTADDLIN1")
        protected String custaddlin1;
        @XmlElement(name = "CUSTADDLIN2")
        protected String custaddlin2;
        @XmlElement(name = "CUSTADDLIN3")
        protected String custaddlin3;
        @XmlElement(name = "CUSTADDLIN4")
        protected String custaddlin4;
        @XmlElement(name = "COUNTRYCD")
        protected String countrycd;
        @XmlElement(name = "CUSTREFNO")
        protected String custrefno;
        @XmlElement(name = "CUSTREFDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdate;
        @XmlElement(name = "LANGCD")
        protected String langcd;
        @XmlElement(name = "ALTPARTYID", required = true)
        protected String altpartyid;
        @XmlElement(name = "Party-Other-Addresses")
        protected List<GuaranteeFullType.PartyDetails.PartyOtherAddresses> partyOtherAddresses;

        /**
         * Obtiene el valor de la propiedad prtytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYTYP() {
            return prtytyp;
        }

        /**
         * Define el valor de la propiedad prtytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYTYP(String value) {
            this.prtytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad partydesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYDESC() {
            return partydesc;
        }

        /**
         * Define el valor de la propiedad partydesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYDESC(String value) {
            this.partydesc = value;
        }

        /**
         * Obtiene el valor de la propiedad partycifid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYCIFID() {
            return partycifid;
        }

        /**
         * Define el valor de la propiedad partycifid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYCIFID(String value) {
            this.partycifid = value;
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
         * Obtiene el valor de la propiedad custaddlin1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN1() {
            return custaddlin1;
        }

        /**
         * Define el valor de la propiedad custaddlin1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN1(String value) {
            this.custaddlin1 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN2() {
            return custaddlin2;
        }

        /**
         * Define el valor de la propiedad custaddlin2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN2(String value) {
            this.custaddlin2 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN3() {
            return custaddlin3;
        }

        /**
         * Define el valor de la propiedad custaddlin3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN3(String value) {
            this.custaddlin3 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN4() {
            return custaddlin4;
        }

        /**
         * Define el valor de la propiedad custaddlin4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN4(String value) {
            this.custaddlin4 = value;
        }

        /**
         * Obtiene el valor de la propiedad countrycd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRYCD() {
            return countrycd;
        }

        /**
         * Define el valor de la propiedad countrycd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRYCD(String value) {
            this.countrycd = value;
        }

        /**
         * Obtiene el valor de la propiedad custrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTREFNO() {
            return custrefno;
        }

        /**
         * Define el valor de la propiedad custrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTREFNO(String value) {
            this.custrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad custrefdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCUSTREFDATE() {
            return custrefdate;
        }

        /**
         * Define el valor de la propiedad custrefdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCUSTREFDATE(XMLGregorianCalendar value) {
            this.custrefdate = value;
        }

        /**
         * Obtiene el valor de la propiedad langcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLANGCD() {
            return langcd;
        }

        /**
         * Define el valor de la propiedad langcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLANGCD(String value) {
            this.langcd = value;
        }

        /**
         * Obtiene el valor de la propiedad altpartyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALTPARTYID() {
            return altpartyid;
        }

        /**
         * Define el valor de la propiedad altpartyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALTPARTYID(String value) {
            this.altpartyid = value;
        }

        /**
         * Gets the value of the partyOtherAddresses property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the partyOtherAddresses property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPartyOtherAddresses().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeFullType.PartyDetails.PartyOtherAddresses }
         * 
         * 
         * @return
         *     The value of the partyOtherAddresses property.
         */
        public List<GuaranteeFullType.PartyDetails.PartyOtherAddresses> getPartyOtherAddresses() {
            if (partyOtherAddresses == null) {
                partyOtherAddresses = new ArrayList<>();
            }
            return this.partyOtherAddresses;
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
         *         <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "medtyp",
            "medaddr",
            "accno"
        })
        public static class PartyOtherAddresses {

            @XmlElement(name = "MEDTYP", required = true)
            protected String medtyp;
            @XmlElement(name = "MEDADDR")
            protected String medaddr;
            @XmlElement(name = "ACCNO")
            protected String accno;

            /**
             * Obtiene el valor de la propiedad medtyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDTYP() {
                return medtyp;
            }

            /**
             * Define el valor de la propiedad medtyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDTYP(String value) {
                this.medtyp = value;
            }

            /**
             * Obtiene el valor de la propiedad medaddr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDADDR() {
                return medaddr;
            }

            /**
             * Define el valor de la propiedad medaddr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDADDR(String value) {
                this.medaddr = value;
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
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RUTIDCREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RUTIDPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RUTNAMECREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RUTNAMEPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "branch",
        "rutidcreate",
        "rutidprint",
        "rutnamecreate",
        "rutnameprint"
    })
    public static class PickupPickedupDetails {

        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "RUTIDCREATE")
        protected String rutidcreate;
        @XmlElement(name = "RUTIDPRINT")
        protected String rutidprint;
        @XmlElement(name = "RUTNAMECREATE")
        protected String rutnamecreate;
        @XmlElement(name = "RUTNAMEPRINT")
        protected String rutnameprint;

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
         * Obtiene el valor de la propiedad rutidcreate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRUTIDCREATE() {
            return rutidcreate;
        }

        /**
         * Define el valor de la propiedad rutidcreate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRUTIDCREATE(String value) {
            this.rutidcreate = value;
        }

        /**
         * Obtiene el valor de la propiedad rutidprint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRUTIDPRINT() {
            return rutidprint;
        }

        /**
         * Define el valor de la propiedad rutidprint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRUTIDPRINT(String value) {
            this.rutidprint = value;
        }

        /**
         * Obtiene el valor de la propiedad rutnamecreate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRUTNAMECREATE() {
            return rutnamecreate;
        }

        /**
         * Define el valor de la propiedad rutnamecreate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRUTNAMECREATE(String value) {
            this.rutnamecreate = value;
        }

        /**
         * Obtiene el valor de la propiedad rutnameprint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRUTNAMEPRINT() {
            return rutnameprint;
        }

        /**
         * Define el valor de la propiedad rutnameprint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRUTNAMEPRINT(String value) {
            this.rutnameprint = value;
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
     *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NATIONALVALSEQNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OPERATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRINTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contractrefno",
        "eventseqno",
        "sequence",
        "nationalvalseqno",
        "operation",
        "printdate",
        "userrefno"
    })
    public static class PrintLog {

        @XmlElement(name = "CONTRACTREFNO")
        protected String contractrefno;
        @XmlElement(name = "EVENTSEQNO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "SEQUENCE")
        protected BigDecimal sequence;
        @XmlElement(name = "NATIONALVALSEQNO")
        protected String nationalvalseqno;
        @XmlElement(name = "OPERATION")
        protected String operation;
        @XmlElement(name = "PRINTDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar printdate;
        @XmlElement(name = "USERREFNO")
        protected String userrefno;

        /**
         * Obtiene el valor de la propiedad contractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Define el valor de la propiedad contractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Define el valor de la propiedad eventseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad sequence.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCE() {
            return sequence;
        }

        /**
         * Define el valor de la propiedad sequence.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCE(BigDecimal value) {
            this.sequence = value;
        }

        /**
         * Obtiene el valor de la propiedad nationalvalseqno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNATIONALVALSEQNO() {
            return nationalvalseqno;
        }

        /**
         * Define el valor de la propiedad nationalvalseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNATIONALVALSEQNO(String value) {
            this.nationalvalseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad operation.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOPERATION() {
            return operation;
        }

        /**
         * Define el valor de la propiedad operation.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOPERATION(String value) {
            this.operation = value;
        }

        /**
         * Obtiene el valor de la propiedad printdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPRINTDATE() {
            return printdate;
        }

        /**
         * Define el valor de la propiedad printdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPRINTDATE(XMLGregorianCalendar value) {
            this.printdate = value;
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
     *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RELATEDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSACTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Readj-Entries" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCOUNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENTFCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EVENTLCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LOGFCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LOGLCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRANSACTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="TRNREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "branchcode",
        "event",
        "eventdesc",
        "relatedacc",
        "transactiondt",
        "readjEntries"
    })
    public static class ReabjEvent {

        @XmlElement(name = "BRANCHCODE")
        protected String branchcode;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "EVENTDESC")
        protected String eventdesc;
        @XmlElement(name = "RELATEDACC")
        protected String relatedacc;
        @XmlElement(name = "TRANSACTIONDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar transactiondt;
        @XmlElement(name = "Readj-Entries")
        protected List<GuaranteeFullType.ReabjEvent.ReadjEntries> readjEntries;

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
         * Obtiene el valor de la propiedad event.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENT() {
            return event;
        }

        /**
         * Define el valor de la propiedad event.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENT(String value) {
            this.event = value;
        }

        /**
         * Obtiene el valor de la propiedad eventdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTDESC() {
            return eventdesc;
        }

        /**
         * Define el valor de la propiedad eventdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTDESC(String value) {
            this.eventdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad relatedacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELATEDACC() {
            return relatedacc;
        }

        /**
         * Define el valor de la propiedad relatedacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELATEDACC(String value) {
            this.relatedacc = value;
        }

        /**
         * Obtiene el valor de la propiedad transactiondt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTRANSACTIONDT() {
            return transactiondt;
        }

        /**
         * Define el valor de la propiedad transactiondt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTRANSACTIONDT(XMLGregorianCalendar value) {
            this.transactiondt = value;
        }

        /**
         * Gets the value of the readjEntries property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the readjEntries property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getReadjEntries().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeFullType.ReabjEvent.ReadjEntries }
         * 
         * 
         * @return
         *     The value of the readjEntries property.
         */
        public List<GuaranteeFullType.ReabjEvent.ReadjEntries> getReadjEntries() {
            if (readjEntries == null) {
                readjEntries = new ArrayList<>();
            }
            return this.readjEntries;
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
         *         <element name="ACCOUNTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENTFCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EVENTLCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LOGFCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LOGLCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRANSACTIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="TRNREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "accountccy",
            "acdesc",
            "acno",
            "amounttag",
            "branchcode",
            "drcrind",
            "event",
            "eventfcyamount",
            "eventlcyamount",
            "exchrate",
            "logfcyamount",
            "loglcyamount",
            "relatedaccount",
            "trncode",
            "transactiondt",
            "trnrefno",
            "valuedt"
        })
        public static class ReadjEntries {

            @XmlElement(name = "ACCOUNTCCY")
            protected String accountccy;
            @XmlElement(name = "ACDESC")
            protected String acdesc;
            @XmlElement(name = "ACNO")
            protected String acno;
            @XmlElement(name = "AMOUNTTAG")
            protected String amounttag;
            @XmlElement(name = "BRANCHCODE")
            protected String branchcode;
            @XmlElement(name = "DRCRIND")
            protected String drcrind;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "EVENTFCYAMOUNT")
            protected BigDecimal eventfcyamount;
            @XmlElement(name = "EVENTLCYAMOUNT")
            protected BigDecimal eventlcyamount;
            @XmlElement(name = "EXCHRATE")
            protected BigDecimal exchrate;
            @XmlElement(name = "LOGFCYAMOUNT")
            protected BigDecimal logfcyamount;
            @XmlElement(name = "LOGLCYAMOUNT")
            protected BigDecimal loglcyamount;
            @XmlElement(name = "RELATEDACCOUNT")
            protected String relatedaccount;
            @XmlElement(name = "TRNCODE")
            protected String trncode;
            @XmlElement(name = "TRANSACTIONDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar transactiondt;
            @XmlElement(name = "TRNREFNO")
            protected String trnrefno;
            @XmlElement(name = "VALUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valuedt;

            /**
             * Obtiene el valor de la propiedad accountccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCOUNTCCY() {
                return accountccy;
            }

            /**
             * Define el valor de la propiedad accountccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCOUNTCCY(String value) {
                this.accountccy = value;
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
             * Obtiene el valor de la propiedad acno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACNO() {
                return acno;
            }

            /**
             * Define el valor de la propiedad acno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACNO(String value) {
                this.acno = value;
            }

            /**
             * Obtiene el valor de la propiedad amounttag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMOUNTTAG() {
                return amounttag;
            }

            /**
             * Define el valor de la propiedad amounttag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMOUNTTAG(String value) {
                this.amounttag = value;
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
             * Obtiene el valor de la propiedad drcrind.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRCRIND() {
                return drcrind;
            }

            /**
             * Define el valor de la propiedad drcrind.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRCRIND(String value) {
                this.drcrind = value;
            }

            /**
             * Obtiene el valor de la propiedad event.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVENT() {
                return event;
            }

            /**
             * Define el valor de la propiedad event.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVENT(String value) {
                this.event = value;
            }

            /**
             * Obtiene el valor de la propiedad eventfcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVENTFCYAMOUNT() {
                return eventfcyamount;
            }

            /**
             * Define el valor de la propiedad eventfcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVENTFCYAMOUNT(BigDecimal value) {
                this.eventfcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad eventlcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVENTLCYAMOUNT() {
                return eventlcyamount;
            }

            /**
             * Define el valor de la propiedad eventlcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVENTLCYAMOUNT(BigDecimal value) {
                this.eventlcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad exchrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEXCHRATE() {
                return exchrate;
            }

            /**
             * Define el valor de la propiedad exchrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEXCHRATE(BigDecimal value) {
                this.exchrate = value;
            }

            /**
             * Obtiene el valor de la propiedad logfcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLOGFCYAMOUNT() {
                return logfcyamount;
            }

            /**
             * Define el valor de la propiedad logfcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLOGFCYAMOUNT(BigDecimal value) {
                this.logfcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad loglcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLOGLCYAMOUNT() {
                return loglcyamount;
            }

            /**
             * Define el valor de la propiedad loglcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLOGLCYAMOUNT(BigDecimal value) {
                this.loglcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad relatedaccount.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRELATEDACCOUNT() {
                return relatedaccount;
            }

            /**
             * Define el valor de la propiedad relatedaccount.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRELATEDACCOUNT(String value) {
                this.relatedaccount = value;
            }

            /**
             * Obtiene el valor de la propiedad trncode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNCODE() {
                return trncode;
            }

            /**
             * Define el valor de la propiedad trncode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNCODE(String value) {
                this.trncode = value;
            }

            /**
             * Obtiene el valor de la propiedad transactiondt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getTRANSACTIONDT() {
                return transactiondt;
            }

            /**
             * Define el valor de la propiedad transactiondt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setTRANSACTIONDT(XMLGregorianCalendar value) {
                this.transactiondt = value;
            }

            /**
             * Obtiene el valor de la propiedad trnrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNREFNO() {
                return trnrefno;
            }

            /**
             * Define el valor de la propiedad trnrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNREFNO(String value) {
                this.trnrefno = value;
            }

            /**
             * Obtiene el valor de la propiedad valuedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getVALUEDT() {
                return valuedt;
            }

            /**
             * Define el valor de la propiedad valuedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setVALUEDT(XMLGregorianCalendar value) {
                this.valuedt = value;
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
     *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RELATEDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Gl-Balances" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCOUNTGLFCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCOUNTGLLCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "branchcode",
        "relatedacc",
        "glBalances"
    })
    public static class Readjmaster {

        @XmlElement(name = "BRANCHCODE")
        protected String branchcode;
        @XmlElement(name = "RELATEDACC")
        protected String relatedacc;
        @XmlElement(name = "Gl-Balances")
        protected List<GuaranteeFullType.Readjmaster.GlBalances> glBalances;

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
         * Obtiene el valor de la propiedad relatedacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELATEDACC() {
            return relatedacc;
        }

        /**
         * Define el valor de la propiedad relatedacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELATEDACC(String value) {
            this.relatedacc = value;
        }

        /**
         * Gets the value of the glBalances property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the glBalances property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getGlBalances().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeFullType.Readjmaster.GlBalances }
         * 
         * 
         * @return
         *     The value of the glBalances property.
         */
        public List<GuaranteeFullType.Readjmaster.GlBalances> getGlBalances() {
            if (glBalances == null) {
                glBalances = new ArrayList<>();
            }
            return this.glBalances;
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
         *         <element name="ACCOUNTGLFCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCOUNTGLLCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "accountglfcybal",
            "accountgllcybal",
            "branchcode",
            "compname",
            "drcrind",
            "glcode",
            "relatedaccount"
        })
        public static class GlBalances {

            @XmlElement(name = "ACCOUNTGLFCYBAL")
            protected BigDecimal accountglfcybal;
            @XmlElement(name = "ACCOUNTGLLCYBAL")
            protected BigDecimal accountgllcybal;
            @XmlElement(name = "BRANCHCODE")
            protected String branchcode;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "DRCRIND")
            protected String drcrind;
            @XmlElement(name = "GLCODE")
            protected String glcode;
            @XmlElement(name = "RELATEDACCOUNT")
            protected String relatedaccount;

            /**
             * Obtiene el valor de la propiedad accountglfcybal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCOUNTGLFCYBAL() {
                return accountglfcybal;
            }

            /**
             * Define el valor de la propiedad accountglfcybal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCOUNTGLFCYBAL(BigDecimal value) {
                this.accountglfcybal = value;
            }

            /**
             * Obtiene el valor de la propiedad accountgllcybal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCOUNTGLLCYBAL() {
                return accountgllcybal;
            }

            /**
             * Define el valor de la propiedad accountgllcybal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCOUNTGLLCYBAL(BigDecimal value) {
                this.accountgllcybal = value;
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
             * Obtiene el valor de la propiedad drcrind.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRCRIND() {
                return drcrind;
            }

            /**
             * Define el valor de la propiedad drcrind.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRCRIND(String value) {
                this.drcrind = value;
            }

            /**
             * Obtiene el valor de la propiedad glcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLCODE() {
                return glcode;
            }

            /**
             * Define el valor de la propiedad glcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLCODE(String value) {
                this.glcode = value;
            }

            /**
             * Obtiene el valor de la propiedad relatedaccount.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRELATEDACCOUNT() {
                return relatedaccount;
            }

            /**
             * Define el valor de la propiedad relatedaccount.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRELATEDACCOUNT(String value) {
                this.relatedaccount = value;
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
     *         <element name="EVENTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "eventcode"
    })
    public static class Reverse {

        @XmlElement(name = "EVENTCODE")
        protected String eventcode;

        /**
         * Obtiene el valor de la propiedad eventcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCODE() {
            return eventcode;
        }

        /**
         * Define el valor de la propiedad eventcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCODE(String value) {
            this.eventcode = value;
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
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "contractrefno",
        "sequenceno",
        "schduedt",
        "amount",
        "liabtyp",
        "percentage"
    })
    public static class Schedule {

        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "SEQUENCE_NO")
        protected BigDecimal sequenceno;
        @XmlElement(name = "SCHDUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "LIABTYP")
        protected String liabtyp;
        @XmlElement(name = "PERCENTAGE")
        protected BigDecimal percentage;

        /**
         * Obtiene el valor de la propiedad contractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Define el valor de la propiedad contractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad sequenceno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCENO() {
            return sequenceno;
        }

        /**
         * Define el valor de la propiedad sequenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCENO(BigDecimal value) {
            this.sequenceno = value;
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
         * Obtiene el valor de la propiedad amount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNT() {
            return amount;
        }

        /**
         * Define el valor de la propiedad amount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNT(BigDecimal value) {
            this.amount = value;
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
         * Obtiene el valor de la propiedad percentage.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENTAGE() {
            return percentage;
        }

        /**
         * Define el valor de la propiedad percentage.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENTAGE(BigDecimal value) {
            this.percentage = value;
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
     *         <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "toplace"
    })
    public static class ShipmentDetails {

        @XmlElement(name = "TOPLACE")
        protected String toplace;

        /**
         * Obtiene el valor de la propiedad toplace.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOPLACE() {
            return toplace;
        }

        /**
         * Define el valor de la propiedad toplace.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOPLACE(String value) {
            this.toplace = value;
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
     *         <element name="CONDITIONS_FOR_BEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conditionsforben"
    })
    public static class SplcondBen {

        @XmlElement(name = "CONDITIONS_FOR_BEN")
        protected String conditionsforben;

        /**
         * Obtiene el valor de la propiedad conditionsforben.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONDITIONSFORBEN() {
            return conditionsforben;
        }

        /**
         * Define el valor de la propiedad conditionsforben.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONDITIONSFORBEN(String value) {
            this.conditionsforben = value;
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
     *         <element name="CONDITIONS_FOR_RECVBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conditionsforrecvbank"
    })
    public static class SplcondRecv {

        @XmlElement(name = "CONDITIONS_FOR_RECVBANK")
        protected String conditionsforrecvbank;

        /**
         * Obtiene el valor de la propiedad conditionsforrecvbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONDITIONSFORRECVBANK() {
            return conditionsforrecvbank;
        }

        /**
         * Define el valor de la propiedad conditionsforrecvbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONDITIONSFORRECVBANK(String value) {
            this.conditionsforrecvbank = value;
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
     *         <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "termsconditions",
        "lineserial",
        "type"
    })
    public static class TermsConds {

        @XmlElement(name = "TERMS_CONDITIONS", required = true)
        protected String termsconditions;
        @XmlElement(name = "LINE_SERIAL")
        protected BigDecimal lineserial;
        @XmlElement(name = "TYPE", required = true)
        protected String type;

        /**
         * Obtiene el valor de la propiedad termsconditions.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTERMSCONDITIONS() {
            return termsconditions;
        }

        /**
         * Define el valor de la propiedad termsconditions.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTERMSCONDITIONS(String value) {
            this.termsconditions = value;
        }

        /**
         * Obtiene el valor de la propiedad lineserial.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINESERIAL() {
            return lineserial;
        }

        /**
         * Define el valor de la propiedad lineserial.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINESERIAL(BigDecimal value) {
            this.lineserial = value;
        }

        /**
         * Obtiene el valor de la propiedad type.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTYPE() {
            return type;
        }

        /**
         * Define el valor de la propiedad type.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTYPE(String value) {
            this.type = value;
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
     *         <element name="TRACERCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="TRACERDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACERPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXTRACER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SENTTODATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STRTDYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LASTTRACDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "tracercd",
        "tracerdesc",
        "tracerprty",
        "reqrd",
        "maxtracer",
        "senttodate",
        "strtdys",
        "lasttracdt",
        "medium",
        "freq",
        "templateid"
    })
    public static class TracerDetails {

        @XmlElement(name = "TRACERCD", required = true)
        protected String tracercd;
        @XmlElement(name = "TRACERDESC")
        protected String tracerdesc;
        @XmlElement(name = "TRACERPRTY")
        protected String tracerprty;
        @XmlElement(name = "REQRD")
        protected String reqrd;
        @XmlElement(name = "MAXTRACER")
        protected BigDecimal maxtracer;
        @XmlElement(name = "SENTTODATE")
        protected BigDecimal senttodate;
        @XmlElement(name = "STRTDYS")
        protected BigDecimal strtdys;
        @XmlElement(name = "LASTTRACDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lasttracdt;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "FREQ")
        protected BigDecimal freq;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;

        /**
         * Obtiene el valor de la propiedad tracercd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACERCD() {
            return tracercd;
        }

        /**
         * Define el valor de la propiedad tracercd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACERCD(String value) {
            this.tracercd = value;
        }

        /**
         * Obtiene el valor de la propiedad tracerdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACERDESC() {
            return tracerdesc;
        }

        /**
         * Define el valor de la propiedad tracerdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACERDESC(String value) {
            this.tracerdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad tracerprty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACERPRTY() {
            return tracerprty;
        }

        /**
         * Define el valor de la propiedad tracerprty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACERPRTY(String value) {
            this.tracerprty = value;
        }

        /**
         * Obtiene el valor de la propiedad reqrd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREQRD() {
            return reqrd;
        }

        /**
         * Define el valor de la propiedad reqrd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREQRD(String value) {
            this.reqrd = value;
        }

        /**
         * Obtiene el valor de la propiedad maxtracer.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXTRACER() {
            return maxtracer;
        }

        /**
         * Define el valor de la propiedad maxtracer.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXTRACER(BigDecimal value) {
            this.maxtracer = value;
        }

        /**
         * Obtiene el valor de la propiedad senttodate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSENTTODATE() {
            return senttodate;
        }

        /**
         * Define el valor de la propiedad senttodate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSENTTODATE(BigDecimal value) {
            this.senttodate = value;
        }

        /**
         * Obtiene el valor de la propiedad strtdys.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTRTDYS() {
            return strtdys;
        }

        /**
         * Define el valor de la propiedad strtdys.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTRTDYS(BigDecimal value) {
            this.strtdys = value;
        }

        /**
         * Obtiene el valor de la propiedad lasttracdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLASTTRACDT() {
            return lasttracdt;
        }

        /**
         * Define el valor de la propiedad lasttracdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLASTTRACDT(XMLGregorianCalendar value) {
            this.lasttracdt = value;
        }

        /**
         * Obtiene el valor de la propiedad medium.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDIUM() {
            return medium;
        }

        /**
         * Define el valor de la propiedad medium.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDIUM(String value) {
            this.medium = value;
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
         * Obtiene el valor de la propiedad templateid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTEMPLATEID() {
            return templateid;
        }

        /**
         * Define el valor de la propiedad templateid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTEMPLATEID(String value) {
            this.templateid = value;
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
     *         <element name="FROMLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRANSAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRANSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NEWEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NEWLATSHIPMENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TRANSFER_LC_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fromlcref",
        "tolcref",
        "slno",
        "esn",
        "transamt",
        "transdt",
        "newexpdt",
        "newlatshipmentdt",
        "transferlcstatus"
    })
    public static class Transdet {

        @XmlElement(name = "FROMLCREF")
        protected String fromlcref;
        @XmlElement(name = "TOLCREF")
        protected String tolcref;
        @XmlElement(name = "SLNO")
        protected BigDecimal slno;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "TRANSAMT")
        protected BigDecimal transamt;
        @XmlElement(name = "TRANSDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar transdt;
        @XmlElement(name = "NEWEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar newexpdt;
        @XmlElement(name = "NEWLATSHIPMENTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar newlatshipmentdt;
        @XmlElement(name = "TRANSFER_LC_STATUS")
        protected String transferlcstatus;

        /**
         * Obtiene el valor de la propiedad fromlcref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFROMLCREF() {
            return fromlcref;
        }

        /**
         * Define el valor de la propiedad fromlcref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFROMLCREF(String value) {
            this.fromlcref = value;
        }

        /**
         * Obtiene el valor de la propiedad tolcref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOLCREF() {
            return tolcref;
        }

        /**
         * Define el valor de la propiedad tolcref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOLCREF(String value) {
            this.tolcref = value;
        }

        /**
         * Obtiene el valor de la propiedad slno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNO() {
            return slno;
        }

        /**
         * Define el valor de la propiedad slno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNO(BigDecimal value) {
            this.slno = value;
        }

        /**
         * Obtiene el valor de la propiedad esn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getESN() {
            return esn;
        }

        /**
         * Define el valor de la propiedad esn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setESN(BigDecimal value) {
            this.esn = value;
        }

        /**
         * Obtiene el valor de la propiedad transamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTRANSAMT() {
            return transamt;
        }

        /**
         * Define el valor de la propiedad transamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTRANSAMT(BigDecimal value) {
            this.transamt = value;
        }

        /**
         * Obtiene el valor de la propiedad transdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTRANSDT() {
            return transdt;
        }

        /**
         * Define el valor de la propiedad transdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTRANSDT(XMLGregorianCalendar value) {
            this.transdt = value;
        }

        /**
         * Obtiene el valor de la propiedad newexpdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNEWEXPDT() {
            return newexpdt;
        }

        /**
         * Define el valor de la propiedad newexpdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNEWEXPDT(XMLGregorianCalendar value) {
            this.newexpdt = value;
        }

        /**
         * Obtiene el valor de la propiedad newlatshipmentdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNEWLATSHIPMENTDT() {
            return newlatshipmentdt;
        }

        /**
         * Define el valor de la propiedad newlatshipmentdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNEWLATSHIPMENTDT(XMLGregorianCalendar value) {
            this.newlatshipmentdt = value;
        }

        /**
         * Obtiene el valor de la propiedad transferlcstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERLCSTATUS() {
            return transferlcstatus;
        }

        /**
         * Define el valor de la propiedad transferlcstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERLCSTATUS(String value) {
            this.transferlcstatus = value;
        }

    }

}
