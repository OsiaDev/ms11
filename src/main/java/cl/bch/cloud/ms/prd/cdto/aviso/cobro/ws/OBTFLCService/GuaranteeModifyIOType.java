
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
 * <p>Clase Java para Guarantee-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Guarantee-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OPERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USRDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRAKLMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRDLIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LINECID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LMTTRTENOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SUBSYSSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DEALSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDT1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXCONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIABTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOLTXT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="GUARNTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PURPOSEOFGUA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INCOTRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INCODESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RULENARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LICEXPDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRAVAIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OSLIAB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REVOLVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ALLOWREPAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONF_INSTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RELLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFNOLOG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AVAILESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BACKTOBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKNREVCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMNDCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CALLINGFNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="URRPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PARCONALLOW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGCLAIM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARTIALCLOS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNDEREXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UNDRTKNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AVLDUNDRTKGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="UCNFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="STATUSCNTRLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENCONFREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CON_REF_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SNCK_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SNC_CHK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ACKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TRANSFERRABLE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOAN_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRESENTATIONNARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICE_OF_REDUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFER_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STANDARD_WORD_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STANDARD_WORD_LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTO_EXTN_PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTN_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FINAL_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOCAL_GUA_FINAL_EXP_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NON_EXT_NOTIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTIFICATION_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_APPL_RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_AUTO_EXTN_PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CHG_FROM_BEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CRD_AVL_WITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXP_COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXP_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXTN_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_NOTIF_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_NOTIF_PRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_RULE_NARRAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_TRANSFERABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_TRNF_COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_CURR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMT_TAG_FILTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYMT_RETN_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PYMT_RETN_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NO_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TYP_ACTIVITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYMT_RETN_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYTM_RETN_ADDITIONAL_DTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTCUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDORSABLITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEBLKCDE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEBLOCKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPCUSTOMERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPCUSTOMERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLDERBUSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLDERINSTCOMCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Party-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *                   <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Party-Other-Addresses" maxOccurs="unbounded">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Advice-Details" maxOccurs="unbounded">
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
 *                   <element name="Fft-Details" maxOccurs="unbounded">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Documents-Details" maxOccurs="unbounded">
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
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOC_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Clause-Details" maxOccurs="unbounded">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Shipment-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FROMPALCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPMNTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPMNTMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORTDISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORTLOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PARSHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRASHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSPORTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSPORTDETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Tracer-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Drafts" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Draft-Details" maxOccurs="unbounded">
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
 *         <element name="Control-Lc" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Transdet" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
 *         <element name="Goods-Details-Detail" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHAR_FIELD35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHAR_FIELD8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Assignee-Det" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSIGNEE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSIGNEE_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Terms-Conds" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Schedule" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnMIS-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Lctbs-Lccbclnk-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccbclnk-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Split" type="{http://fcubs.ofss.com/service/OBTFLCService}TFSplitDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Bcpref" type="{http://fcubs.ofss.com/service/OBTFLCService}Bcctrprf-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Brok-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Bccbrdet-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="ComnmsgMaster" type="{http://fcubs.ofss.com/service/OBTFLCService}ComnGrpMsg-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Event" type="{http://fcubs.ofss.com/service/OBTFLCService}EvntsDetails-Modify-IO-Type" minOccurs="0"/>
 *         <element name="MMODESDTLS" type="{http://fcubs.ofss.com/service/OBTFLCService}Cscmmstl-Modify-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Guarantee-Modify-IO-Type", propOrder = {
    "latverno",
    "prdcd",
    "opercd",
    "prddesc",
    "prdtp",
    "conrefno",
    "userefno",
    "extrefno",
    "source",
    "bookdt",
    "latevnseqno",
    "branch",
    "modulecd",
    "usrdefstat",
    "traklmt",
    "prtytyp",
    "crdlin",
    "linecid",
    "lmttrtenotyp",
    "subsysstat",
    "esn",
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
    "eventcd",
    "dealsrc",
    "extrefnum",
    "stopdt1",
    "contrefno",
    "postol",
    "negtol",
    "maxcontamt",
    "liabtol",
    "toltxt",
    "effdt",
    "tenor",
    "expdt",
    "expplace",
    "closdt",
    "stopdt",
    "guarntyp",
    "purposeofgua",
    "incotrm",
    "incodesc",
    "apprule",
    "rulenarrative",
    "cifid",
    "custname",
    "custrefdt",
    "custrefno",
    "licexpdt",
    "settltyp",
    "settlmth",
    "creditavlwith",
    "paymntdt",
    "curravail",
    "osliab",
    "revolve",
    "units",
    "freq",
    "allowrepay",
    "clostyp",
    "transble",
    "confinstr",
    "remark",
    "rellcref",
    "conrefnolog",
    "maker",
    "makdttime",
    "chkr",
    "chkdttime",
    "txnstat",
    "constat",
    "authstats",
    "availesn",
    "backtoback",
    "acknrevcd",
    "ackdt",
    "amddt",
    "amndchk",
    "callingfnid",
    "urrpref",
    "confamt",
    "parconallow",
    "chgclaim",
    "partialclos",
    "templateid",
    "underexpdt",
    "undrtknamt",
    "avldundrtkgamt",
    "conpercent",
    "ucnfamt",
    "statuscntrlcd",
    "userdefstat",
    "benconfreqd",
    "conrefnum",
    "snckstat",
    "lastsncchkdate",
    "ackrefno",
    "claimexpirydate",
    "claimdt",
    "transferrableamt",
    "desc",
    "expirytype",
    "loanstatus",
    "presentationnarrative",
    "adviceofreduction",
    "contractrefno",
    "eventcode",
    "expirycondition",
    "eventseqno",
    "expirydate",
    "versionno",
    "ancmsg",
    "ancmsgfunction",
    "reqconfirmparty",
    "transferconditions",
    "standardwordreqd",
    "standardwordlang",
    "autoextnperiod",
    "extndetails",
    "finalexpirydate",
    "localguafinalexpdate",
    "nonextnotif",
    "notificationperiod",
    "localguaapplrule",
    "localguaautoextnprd",
    "localguachgfromben",
    "localguacontractamt",
    "localguacrdavlwith",
    "localguaexpcond",
    "localguaexptype",
    "localguaextndetails",
    "localguanotifdetails",
    "localguanotifprd",
    "localguarulenarrat",
    "localguatransferable",
    "localguatrnfcond",
    "localcurr",
    "amttagfilter",
    "liabtyp",
    "pymtretnamount",
    "pymtretnpercentage",
    "noperiod",
    "typactivity",
    "pymtretnunit",
    "pytmretnadditionaldtls",
    "altcustno",
    "endorsablitytype",
    "guaranteeblkcde",
    "guaranteeblocktype",
    "repcustomerid",
    "repcustomername",
    "sourcecode",
    "loanaccno",
    "advicetype",
    "holderbuscd",
    "holderinstcomcd",
    "partyDetails",
    "adviceDetails",
    "documentsDetails",
    "shipmentDetails",
    "tracerDetails",
    "drafts",
    "controlLc",
    "transdet",
    "contractLimits",
    "goodsDetailsDetail",
    "splcondBen",
    "splcondRecv",
    "assigneeDet",
    "termsConds",
    "reverse",
    "schedule",
    "closSettlementDetails",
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
public class GuaranteeModifyIOType {

    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "OPERCD")
    protected String opercd;
    @XmlElement(name = "PRDDESC")
    protected String prddesc;
    @XmlElement(name = "PRDTP")
    protected String prdtp;
    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "EXTREFNO")
    protected String extrefno;
    @XmlElement(name = "SOURCE")
    protected String source;
    @XmlElement(name = "BOOKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "BRANCH")
    protected String branch;
    @XmlElement(name = "MODULECD")
    protected String modulecd;
    @XmlElement(name = "USRDEFSTAT")
    protected String usrdefstat;
    @XmlElement(name = "TRAKLMT")
    protected String traklmt;
    @XmlElement(name = "PRTYTYP")
    protected String prtytyp;
    @XmlElement(name = "CRDLIN")
    protected String crdlin;
    @XmlElement(name = "LINECID")
    protected String linecid;
    @XmlElement(name = "LMTTRTENOTYP")
    protected String lmttrtenotyp;
    @XmlElement(name = "SUBSYSSTAT")
    protected String subsysstat;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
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
    @XmlElement(name = "EVENTCD")
    protected String eventcd;
    @XmlElement(name = "DEALSRC")
    protected String dealsrc;
    @XmlElement(name = "EXTREFNUM")
    protected String extrefnum;
    @XmlElement(name = "STOPDT1")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stopdt1;
    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "POSTOL")
    protected BigDecimal postol;
    @XmlElement(name = "NEGTOL")
    protected BigDecimal negtol;
    @XmlElement(name = "MAXCONTAMT")
    protected BigDecimal maxcontamt;
    @XmlElement(name = "LIABTOL")
    protected BigDecimal liabtol;
    @XmlElement(name = "TOLTXT")
    protected String toltxt;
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
    @XmlElement(name = "STOPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stopdt;
    @XmlElement(name = "GUARNTYP")
    protected String guarntyp;
    @XmlElement(name = "PURPOSEOFGUA")
    protected String purposeofgua;
    @XmlElement(name = "INCOTRM")
    protected String incotrm;
    @XmlElement(name = "INCODESC")
    protected String incodesc;
    @XmlElement(name = "APPRULE")
    protected String apprule;
    @XmlElement(name = "RULENARRATIVE")
    protected String rulenarrative;
    @XmlElement(name = "CIFID")
    protected String cifid;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "CUSTREFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar custrefdt;
    @XmlElement(name = "CUSTREFNO")
    protected String custrefno;
    @XmlElement(name = "LICEXPDT")
    protected String licexpdt;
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
    @XmlElement(name = "REVOLVE")
    protected String revolve;
    @XmlElement(name = "UNITS")
    protected String units;
    @XmlElement(name = "FREQ")
    protected BigDecimal freq;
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
    @XmlElement(name = "RELLCREF")
    protected String rellcref;
    @XmlElement(name = "CONREFNOLOG")
    protected String conrefnolog;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKDTTIME")
    protected String makdttime;
    @XmlElement(name = "CHKR")
    protected String chkr;
    @XmlElement(name = "CHKDTTIME")
    protected String chkdttime;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "CONSTAT")
    protected String constat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "AVAILESN")
    protected BigDecimal availesn;
    @XmlElement(name = "BACKTOBACK")
    protected String backtoback;
    @XmlElement(name = "ACKNREVCD")
    protected String acknrevcd;
    @XmlElement(name = "ACKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar ackdt;
    @XmlElement(name = "AMDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amddt;
    @XmlElement(name = "AMNDCHK")
    protected String amndchk;
    @XmlElement(name = "CALLINGFNID")
    protected String callingfnid;
    @XmlElement(name = "URRPREF")
    protected String urrpref;
    @XmlElement(name = "CONFAMT")
    protected BigDecimal confamt;
    @XmlElement(name = "PARCONALLOW")
    protected String parconallow;
    @XmlElement(name = "CHGCLAIM")
    protected String chgclaim;
    @XmlElement(name = "PARTIALCLOS")
    protected String partialclos;
    @XmlElement(name = "TEMPLATEID")
    protected String templateid;
    @XmlElement(name = "UNDEREXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar underexpdt;
    @XmlElement(name = "UNDRTKNAMT")
    protected BigDecimal undrtknamt;
    @XmlElement(name = "AVLDUNDRTKGAMT")
    protected BigDecimal avldundrtkgamt;
    @XmlElement(name = "CONPERCENT")
    protected BigDecimal conpercent;
    @XmlElement(name = "UCNFAMT")
    protected BigDecimal ucnfamt;
    @XmlElement(name = "STATUSCNTRLCD")
    protected String statuscntrlcd;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "BENCONFREQD")
    protected String benconfreqd;
    @XmlElement(name = "CON_REF_NUM")
    protected String conrefnum;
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
    @XmlElement(name = "TRANSFERRABLE_AMT")
    protected BigDecimal transferrableamt;
    @XmlElement(name = "DESC")
    protected String desc;
    @XmlElement(name = "EXPIRY_TYPE")
    protected String expirytype;
    @XmlElement(name = "LOAN_STATUS")
    protected String loanstatus;
    @XmlElement(name = "PRESENTATIONNARRATIVE")
    protected String presentationnarrative;
    @XmlElement(name = "ADVICE_OF_REDUCTION")
    protected String adviceofreduction;
    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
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
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "TRANSFER_CONDITIONS")
    protected String transferconditions;
    @XmlElement(name = "STANDARD_WORD_REQD")
    protected String standardwordreqd;
    @XmlElement(name = "STANDARD_WORD_LANG")
    protected String standardwordlang;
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
    @XmlElement(name = "LOCAL_GUA_CONTRACT_AMT")
    protected BigDecimal localguacontractamt;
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
    @XmlElement(name = "LOCAL_CURR")
    protected BigDecimal localcurr;
    @XmlElement(name = "AMT_TAG_FILTER")
    protected String amttagfilter;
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
    @XmlElement(name = "ALTCUSTNO")
    protected String altcustno;
    @XmlElement(name = "ENDORSABLITYTYPE")
    protected String endorsablitytype;
    @XmlElement(name = "GUARANTEEBLKCDE")
    protected String guaranteeblkcde;
    @XmlElement(name = "GUARANTEEBLOCKTYPE")
    protected String guaranteeblocktype;
    @XmlElement(name = "REPCUSTOMERID")
    protected String repcustomerid;
    @XmlElement(name = "REPCUSTOMERNAME")
    protected String repcustomername;
    @XmlElement(name = "SOURCE_CODE")
    protected String sourcecode;
    @XmlElement(name = "LOANACCNO")
    protected String loanaccno;
    @XmlElement(name = "ADVICETYPE")
    protected String advicetype;
    @XmlElement(name = "HOLDERBUSCD")
    protected String holderbuscd;
    @XmlElement(name = "HOLDERINSTCOMCD")
    protected String holderinstcomcd;
    @XmlElement(name = "Party-Details", required = true)
    protected List<GuaranteeModifyIOType.PartyDetails> partyDetails;
    @XmlElement(name = "Advice-Details", required = true)
    protected List<GuaranteeModifyIOType.AdviceDetails> adviceDetails;
    @XmlElement(name = "Documents-Details", required = true)
    protected List<GuaranteeModifyIOType.DocumentsDetails> documentsDetails;
    @XmlElement(name = "Shipment-Details")
    protected GuaranteeModifyIOType.ShipmentDetails shipmentDetails;
    @XmlElement(name = "Tracer-Details", required = true)
    protected List<GuaranteeModifyIOType.TracerDetails> tracerDetails;
    @XmlElement(name = "Drafts", required = true)
    protected List<GuaranteeModifyIOType.Drafts> drafts;
    @XmlElement(name = "Control-Lc")
    protected GuaranteeModifyIOType.ControlLc controlLc;
    @XmlElement(name = "Transdet", required = true)
    protected List<GuaranteeModifyIOType.Transdet> transdet;
    @XmlElement(name = "Contract-Limits")
    protected List<GuaranteeModifyIOType.ContractLimits> contractLimits;
    @XmlElement(name = "Goods-Details-Detail", required = true)
    protected List<GuaranteeModifyIOType.GoodsDetailsDetail> goodsDetailsDetail;
    @XmlElement(name = "Splcond-Ben")
    protected GuaranteeModifyIOType.SplcondBen splcondBen;
    @XmlElement(name = "Splcond-Recv")
    protected GuaranteeModifyIOType.SplcondRecv splcondRecv;
    @XmlElement(name = "Assignee-Det", required = true)
    protected List<GuaranteeModifyIOType.AssigneeDet> assigneeDet;
    @XmlElement(name = "Terms-Conds", required = true)
    protected List<GuaranteeModifyIOType.TermsConds> termsConds;
    @XmlElement(name = "Reverse")
    protected GuaranteeModifyIOType.Reverse reverse;
    @XmlElement(name = "Schedule", required = true)
    protected List<GuaranteeModifyIOType.Schedule> schedule;
    @XmlElement(name = "Clos-Settlement-Details")
    protected GuaranteeModifyIOType.ClosSettlementDetails closSettlementDetails;
    @XmlElement(name = "Pickup-Pickedup-Details")
    protected GuaranteeModifyIOType.PickupPickedupDetails pickupPickedupDetails;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsModifyIOType commission;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsModifyIOType charges;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsModifyIOType settlements;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlModifyIOType collateralDetails;
    @XmlElement(name = "Taxes")
    protected TxnTaxModifyIOType taxes;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsModifyIOType linkages;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFModifyIOType txnFldMaster;
    @XmlElement(name = "Misdetails")
    protected TxnMISModifyIOType misdetails;
    @XmlElement(name = "Lctbs-Lccbclnk-Master")
    protected LccbclnkModifyIOType lctbsLccbclnkMaster;
    @XmlElement(name = "Split")
    protected TFSplitDtlsModifyIOType split;
    @XmlElement(name = "Bcpref")
    protected BcctrprfModifyIOType bcpref;
    @XmlElement(name = "Brok-Master")
    protected BccbrdetModifyIOType brokMaster;
    @XmlElement(name = "Master")
    protected CSCTFDOCModifyIOType master;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsModifyIOType remarksMain;
    @XmlElement(name = "ComnmsgMaster")
    protected ComnGrpMsgModifyIOType comnmsgMaster;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsModifyIOType instruction;
    @XmlElement(name = "Event")
    protected EvntsDetailsModifyIOType event;
    @XmlElement(name = "MMODESDTLS")
    protected CscmmstlModifyIOType mmodesdtls;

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
     * Obtiene el valor de la propiedad extrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNO() {
        return extrefno;
    }

    /**
     * Define el valor de la propiedad extrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNO(String value) {
        this.extrefno = value;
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
     * Obtiene el valor de la propiedad latevnseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATEVNSEQNO() {
        return latevnseqno;
    }

    /**
     * Define el valor de la propiedad latevnseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATEVNSEQNO(BigDecimal value) {
        this.latevnseqno = value;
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
     * Obtiene el valor de la propiedad modulecd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULECD() {
        return modulecd;
    }

    /**
     * Define el valor de la propiedad modulecd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULECD(String value) {
        this.modulecd = value;
    }

    /**
     * Obtiene el valor de la propiedad usrdefstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSRDEFSTAT() {
        return usrdefstat;
    }

    /**
     * Define el valor de la propiedad usrdefstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSRDEFSTAT(String value) {
        this.usrdefstat = value;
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
     * Obtiene el valor de la propiedad linecid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINECID() {
        return linecid;
    }

    /**
     * Define el valor de la propiedad linecid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINECID(String value) {
        this.linecid = value;
    }

    /**
     * Obtiene el valor de la propiedad lmttrtenotyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLMTTRTENOTYP() {
        return lmttrtenotyp;
    }

    /**
     * Define el valor de la propiedad lmttrtenotyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLMTTRTENOTYP(String value) {
        this.lmttrtenotyp = value;
    }

    /**
     * Obtiene el valor de la propiedad subsysstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSYSSTAT() {
        return subsysstat;
    }

    /**
     * Define el valor de la propiedad subsysstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSYSSTAT(String value) {
        this.subsysstat = value;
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
     * Obtiene el valor de la propiedad dealsrc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDEALSRC() {
        return dealsrc;
    }

    /**
     * Define el valor de la propiedad dealsrc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDEALSRC(String value) {
        this.dealsrc = value;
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
     * Obtiene el valor de la propiedad contrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFNO() {
        return contrefno;
    }

    /**
     * Define el valor de la propiedad contrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFNO(String value) {
        this.contrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad postol.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPOSTOL() {
        return postol;
    }

    /**
     * Define el valor de la propiedad postol.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPOSTOL(BigDecimal value) {
        this.postol = value;
    }

    /**
     * Obtiene el valor de la propiedad negtol.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNEGTOL() {
        return negtol;
    }

    /**
     * Define el valor de la propiedad negtol.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNEGTOL(BigDecimal value) {
        this.negtol = value;
    }

    /**
     * Obtiene el valor de la propiedad maxcontamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXCONTAMT() {
        return maxcontamt;
    }

    /**
     * Define el valor de la propiedad maxcontamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXCONTAMT(BigDecimal value) {
        this.maxcontamt = value;
    }

    /**
     * Obtiene el valor de la propiedad liabtol.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLIABTOL() {
        return liabtol;
    }

    /**
     * Define el valor de la propiedad liabtol.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLIABTOL(BigDecimal value) {
        this.liabtol = value;
    }

    /**
     * Obtiene el valor de la propiedad toltxt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOLTXT() {
        return toltxt;
    }

    /**
     * Define el valor de la propiedad toltxt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOLTXT(String value) {
        this.toltxt = value;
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
     * Obtiene el valor de la propiedad stopdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSTOPDT() {
        return stopdt;
    }

    /**
     * Define el valor de la propiedad stopdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSTOPDT(XMLGregorianCalendar value) {
        this.stopdt = value;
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
     * Obtiene el valor de la propiedad incotrm.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINCOTRM() {
        return incotrm;
    }

    /**
     * Define el valor de la propiedad incotrm.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINCOTRM(String value) {
        this.incotrm = value;
    }

    /**
     * Obtiene el valor de la propiedad incodesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINCODESC() {
        return incodesc;
    }

    /**
     * Define el valor de la propiedad incodesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINCODESC(String value) {
        this.incodesc = value;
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
     * Obtiene el valor de la propiedad licexpdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLICEXPDT() {
        return licexpdt;
    }

    /**
     * Define el valor de la propiedad licexpdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLICEXPDT(String value) {
        this.licexpdt = value;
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
     * Obtiene el valor de la propiedad revolve.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVOLVE() {
        return revolve;
    }

    /**
     * Define el valor de la propiedad revolve.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVOLVE(String value) {
        this.revolve = value;
    }

    /**
     * Obtiene el valor de la propiedad units.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUNITS() {
        return units;
    }

    /**
     * Define el valor de la propiedad units.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUNITS(String value) {
        this.units = value;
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
     * Obtiene el valor de la propiedad rellcref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRELLCREF() {
        return rellcref;
    }

    /**
     * Define el valor de la propiedad rellcref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRELLCREF(String value) {
        this.rellcref = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefnolog.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNOLOG() {
        return conrefnolog;
    }

    /**
     * Define el valor de la propiedad conrefnolog.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNOLOG(String value) {
        this.conrefnolog = value;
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
     * Obtiene el valor de la propiedad constat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONSTAT() {
        return constat;
    }

    /**
     * Define el valor de la propiedad constat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONSTAT(String value) {
        this.constat = value;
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
     * Obtiene el valor de la propiedad availesn.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAVAILESN() {
        return availesn;
    }

    /**
     * Define el valor de la propiedad availesn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAVAILESN(BigDecimal value) {
        this.availesn = value;
    }

    /**
     * Obtiene el valor de la propiedad backtoback.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBACKTOBACK() {
        return backtoback;
    }

    /**
     * Define el valor de la propiedad backtoback.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBACKTOBACK(String value) {
        this.backtoback = value;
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
     * Obtiene el valor de la propiedad amndchk.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMNDCHK() {
        return amndchk;
    }

    /**
     * Define el valor de la propiedad amndchk.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMNDCHK(String value) {
        this.amndchk = value;
    }

    /**
     * Obtiene el valor de la propiedad callingfnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALLINGFNID() {
        return callingfnid;
    }

    /**
     * Define el valor de la propiedad callingfnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALLINGFNID(String value) {
        this.callingfnid = value;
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
     * Obtiene el valor de la propiedad confamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONFAMT() {
        return confamt;
    }

    /**
     * Define el valor de la propiedad confamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONFAMT(BigDecimal value) {
        this.confamt = value;
    }

    /**
     * Obtiene el valor de la propiedad parconallow.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARCONALLOW() {
        return parconallow;
    }

    /**
     * Define el valor de la propiedad parconallow.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARCONALLOW(String value) {
        this.parconallow = value;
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
     * Obtiene el valor de la propiedad partialclos.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTIALCLOS() {
        return partialclos;
    }

    /**
     * Define el valor de la propiedad partialclos.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTIALCLOS(String value) {
        this.partialclos = value;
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
     * Obtiene el valor de la propiedad conpercent.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONPERCENT() {
        return conpercent;
    }

    /**
     * Define el valor de la propiedad conpercent.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONPERCENT(BigDecimal value) {
        this.conpercent = value;
    }

    /**
     * Obtiene el valor de la propiedad ucnfamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUCNFAMT() {
        return ucnfamt;
    }

    /**
     * Define el valor de la propiedad ucnfamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUCNFAMT(BigDecimal value) {
        this.ucnfamt = value;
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
     * Obtiene el valor de la propiedad benconfreqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENCONFREQD() {
        return benconfreqd;
    }

    /**
     * Define el valor de la propiedad benconfreqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENCONFREQD(String value) {
        this.benconfreqd = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNUM() {
        return conrefnum;
    }

    /**
     * Define el valor de la propiedad conrefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNUM(String value) {
        this.conrefnum = value;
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
     * Obtiene el valor de la propiedad transferrableamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTRANSFERRABLEAMT() {
        return transferrableamt;
    }

    /**
     * Define el valor de la propiedad transferrableamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTRANSFERRABLEAMT(BigDecimal value) {
        this.transferrableamt = value;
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
     * Obtiene el valor de la propiedad loanstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTATUS() {
        return loanstatus;
    }

    /**
     * Define el valor de la propiedad loanstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTATUS(String value) {
        this.loanstatus = value;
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
     * Obtiene el valor de la propiedad localcurr.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOCALCURR() {
        return localcurr;
    }

    /**
     * Define el valor de la propiedad localcurr.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOCALCURR(BigDecimal value) {
        this.localcurr = value;
    }

    /**
     * Obtiene el valor de la propiedad amttagfilter.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMTTAGFILTER() {
        return amttagfilter;
    }

    /**
     * Define el valor de la propiedad amttagfilter.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMTTAGFILTER(String value) {
        this.amttagfilter = value;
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
     * {@link GuaranteeModifyIOType.PartyDetails }
     * 
     * 
     * @return
     *     The value of the partyDetails property.
     */
    public List<GuaranteeModifyIOType.PartyDetails> getPartyDetails() {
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
     * {@link GuaranteeModifyIOType.AdviceDetails }
     * 
     * 
     * @return
     *     The value of the adviceDetails property.
     */
    public List<GuaranteeModifyIOType.AdviceDetails> getAdviceDetails() {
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
     * {@link GuaranteeModifyIOType.DocumentsDetails }
     * 
     * 
     * @return
     *     The value of the documentsDetails property.
     */
    public List<GuaranteeModifyIOType.DocumentsDetails> getDocumentsDetails() {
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
     *     {@link GuaranteeModifyIOType.ShipmentDetails }
     *     
     */
    public GuaranteeModifyIOType.ShipmentDetails getShipmentDetails() {
        return shipmentDetails;
    }

    /**
     * Define el valor de la propiedad shipmentDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.ShipmentDetails }
     *     
     */
    public void setShipmentDetails(GuaranteeModifyIOType.ShipmentDetails value) {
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
     * {@link GuaranteeModifyIOType.TracerDetails }
     * 
     * 
     * @return
     *     The value of the tracerDetails property.
     */
    public List<GuaranteeModifyIOType.TracerDetails> getTracerDetails() {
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
     * {@link GuaranteeModifyIOType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<GuaranteeModifyIOType.Drafts> getDrafts() {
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
     *     {@link GuaranteeModifyIOType.ControlLc }
     *     
     */
    public GuaranteeModifyIOType.ControlLc getControlLc() {
        return controlLc;
    }

    /**
     * Define el valor de la propiedad controlLc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.ControlLc }
     *     
     */
    public void setControlLc(GuaranteeModifyIOType.ControlLc value) {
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
     * {@link GuaranteeModifyIOType.Transdet }
     * 
     * 
     * @return
     *     The value of the transdet property.
     */
    public List<GuaranteeModifyIOType.Transdet> getTransdet() {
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
     * {@link GuaranteeModifyIOType.ContractLimits }
     * 
     * 
     * @return
     *     The value of the contractLimits property.
     */
    public List<GuaranteeModifyIOType.ContractLimits> getContractLimits() {
        if (contractLimits == null) {
            contractLimits = new ArrayList<>();
        }
        return this.contractLimits;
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
     * {@link GuaranteeModifyIOType.GoodsDetailsDetail }
     * 
     * 
     * @return
     *     The value of the goodsDetailsDetail property.
     */
    public List<GuaranteeModifyIOType.GoodsDetailsDetail> getGoodsDetailsDetail() {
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
     *     {@link GuaranteeModifyIOType.SplcondBen }
     *     
     */
    public GuaranteeModifyIOType.SplcondBen getSplcondBen() {
        return splcondBen;
    }

    /**
     * Define el valor de la propiedad splcondBen.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.SplcondBen }
     *     
     */
    public void setSplcondBen(GuaranteeModifyIOType.SplcondBen value) {
        this.splcondBen = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondRecv.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeModifyIOType.SplcondRecv }
     *     
     */
    public GuaranteeModifyIOType.SplcondRecv getSplcondRecv() {
        return splcondRecv;
    }

    /**
     * Define el valor de la propiedad splcondRecv.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.SplcondRecv }
     *     
     */
    public void setSplcondRecv(GuaranteeModifyIOType.SplcondRecv value) {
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
     * {@link GuaranteeModifyIOType.AssigneeDet }
     * 
     * 
     * @return
     *     The value of the assigneeDet property.
     */
    public List<GuaranteeModifyIOType.AssigneeDet> getAssigneeDet() {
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
     * {@link GuaranteeModifyIOType.TermsConds }
     * 
     * 
     * @return
     *     The value of the termsConds property.
     */
    public List<GuaranteeModifyIOType.TermsConds> getTermsConds() {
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
     *     {@link GuaranteeModifyIOType.Reverse }
     *     
     */
    public GuaranteeModifyIOType.Reverse getReverse() {
        return reverse;
    }

    /**
     * Define el valor de la propiedad reverse.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.Reverse }
     *     
     */
    public void setReverse(GuaranteeModifyIOType.Reverse value) {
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
     * {@link GuaranteeModifyIOType.Schedule }
     * 
     * 
     * @return
     *     The value of the schedule property.
     */
    public List<GuaranteeModifyIOType.Schedule> getSchedule() {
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
     *     {@link GuaranteeModifyIOType.ClosSettlementDetails }
     *     
     */
    public GuaranteeModifyIOType.ClosSettlementDetails getClosSettlementDetails() {
        return closSettlementDetails;
    }

    /**
     * Define el valor de la propiedad closSettlementDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.ClosSettlementDetails }
     *     
     */
    public void setClosSettlementDetails(GuaranteeModifyIOType.ClosSettlementDetails value) {
        this.closSettlementDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad pickupPickedupDetails.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeModifyIOType.PickupPickedupDetails }
     *     
     */
    public GuaranteeModifyIOType.PickupPickedupDetails getPickupPickedupDetails() {
        return pickupPickedupDetails;
    }

    /**
     * Define el valor de la propiedad pickupPickedupDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeModifyIOType.PickupPickedupDetails }
     *     
     */
    public void setPickupPickedupDetails(GuaranteeModifyIOType.PickupPickedupDetails value) {
        this.pickupPickedupDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsModifyIOType }
     *     
     */
    public TxnCommDtlsModifyIOType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsModifyIOType }
     *     
     */
    public void setCommission(TxnCommDtlsModifyIOType value) {
        this.commission = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsModifyIOType }
     *     
     */
    public TFTxnChgDtlsModifyIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsModifyIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsModifyIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsModifyIOType }
     *     
     */
    public TFTxnSetlDtlsModifyIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsModifyIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsModifyIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlModifyIOType }
     *     
     */
    public TXnCltrlModifyIOType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlModifyIOType }
     *     
     */
    public void setCollateralDetails(TXnCltrlModifyIOType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public TxnTaxModifyIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public void setTaxes(TxnTaxModifyIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsModifyIOType }
     *     
     */
    public TxnLnkDtlsModifyIOType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsModifyIOType }
     *     
     */
    public void setLinkages(TxnLnkDtlsModifyIOType value) {
        this.linkages = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFModifyIOType }
     *     
     */
    public CSCTFUDFModifyIOType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFModifyIOType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFModifyIOType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad misdetails.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISModifyIOType }
     *     
     */
    public TxnMISModifyIOType getMisdetails() {
        return misdetails;
    }

    /**
     * Define el valor de la propiedad misdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISModifyIOType }
     *     
     */
    public void setMisdetails(TxnMISModifyIOType value) {
        this.misdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccbclnkModifyIOType }
     *     
     */
    public LccbclnkModifyIOType getLctbsLccbclnkMaster() {
        return lctbsLccbclnkMaster;
    }

    /**
     * Define el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccbclnkModifyIOType }
     *     
     */
    public void setLctbsLccbclnkMaster(LccbclnkModifyIOType value) {
        this.lctbsLccbclnkMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad split.
     * 
     * @return
     *     possible object is
     *     {@link TFSplitDtlsModifyIOType }
     *     
     */
    public TFSplitDtlsModifyIOType getSplit() {
        return split;
    }

    /**
     * Define el valor de la propiedad split.
     * 
     * @param value
     *     allowed object is
     *     {@link TFSplitDtlsModifyIOType }
     *     
     */
    public void setSplit(TFSplitDtlsModifyIOType value) {
        this.split = value;
    }

    /**
     * Obtiene el valor de la propiedad bcpref.
     * 
     * @return
     *     possible object is
     *     {@link BcctrprfModifyIOType }
     *     
     */
    public BcctrprfModifyIOType getBcpref() {
        return bcpref;
    }

    /**
     * Define el valor de la propiedad bcpref.
     * 
     * @param value
     *     allowed object is
     *     {@link BcctrprfModifyIOType }
     *     
     */
    public void setBcpref(BcctrprfModifyIOType value) {
        this.bcpref = value;
    }

    /**
     * Obtiene el valor de la propiedad brokMaster.
     * 
     * @return
     *     possible object is
     *     {@link BccbrdetModifyIOType }
     *     
     */
    public BccbrdetModifyIOType getBrokMaster() {
        return brokMaster;
    }

    /**
     * Define el valor de la propiedad brokMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link BccbrdetModifyIOType }
     *     
     */
    public void setBrokMaster(BccbrdetModifyIOType value) {
        this.brokMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCModifyIOType }
     *     
     */
    public CSCTFDOCModifyIOType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCModifyIOType }
     *     
     */
    public void setMaster(CSCTFDOCModifyIOType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsModifyIOType }
     *     
     */
    public RemarksDtlsModifyIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsModifyIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsModifyIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad comnmsgMaster.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgModifyIOType }
     *     
     */
    public ComnGrpMsgModifyIOType getComnmsgMaster() {
        return comnmsgMaster;
    }

    /**
     * Define el valor de la propiedad comnmsgMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgModifyIOType }
     *     
     */
    public void setComnmsgMaster(ComnGrpMsgModifyIOType value) {
        this.comnmsgMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsModifyIOType }
     *     
     */
    public TFContInsDtlsModifyIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsModifyIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsModifyIOType value) {
        this.instruction = value;
    }

    /**
     * Obtiene el valor de la propiedad event.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsModifyIOType }
     *     
     */
    public EvntsDetailsModifyIOType getEvent() {
        return event;
    }

    /**
     * Define el valor de la propiedad event.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsModifyIOType }
     *     
     */
    public void setEvent(EvntsDetailsModifyIOType value) {
        this.event = value;
    }

    /**
     * Obtiene el valor de la propiedad mmodesdtls.
     * 
     * @return
     *     possible object is
     *     {@link CscmmstlModifyIOType }
     *     
     */
    public CscmmstlModifyIOType getMMODESDTLS() {
        return mmodesdtls;
    }

    /**
     * Define el valor de la propiedad mmodesdtls.
     * 
     * @param value
     *     allowed object is
     *     {@link CscmmstlModifyIOType }
     *     
     */
    public void setMMODESDTLS(CscmmstlModifyIOType value) {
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
     *         <element name="Fft-Details" maxOccurs="unbounded">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        @XmlElement(name = "Fft-Details", required = true)
        protected List<GuaranteeModifyIOType.AdviceDetails.FftDetails> fftDetails;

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
         * {@link GuaranteeModifyIOType.AdviceDetails.FftDetails }
         * 
         * 
         * @return
         *     The value of the fftDetails property.
         */
        public List<GuaranteeModifyIOType.AdviceDetails.FftDetails> getFftDetails() {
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
         *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "conrefno",
            "esn",
            "fftinscd",
            "fftinsdesc",
            "singlefft"
        })
        public static class FftDetails {

            @XmlElement(name = "CONREFNO")
            protected String conrefno;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "FFTINSCD")
            protected String fftinscd;
            @XmlElement(name = "FFTINSDESC")
            protected String fftinsdesc;
            @XmlElement(name = "SINGLEFFT")
            protected String singlefft;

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
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSIGNEE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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

        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "ACCCY")
        protected String acccy;
        @XmlElement(name = "AMT_BILL_CCY")
        protected BigDecimal amtbillccy;
        @XmlElement(name = "ASSIGNEE_ID")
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
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOC_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Clause-Details" maxOccurs="unbounded">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "doccd",
        "doctyp",
        "docdesc",
        "docref",
        "doccpy",
        "nooforiginals",
        "docoriginal",
        "esn",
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
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "DOC_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar docdate;
        @XmlElement(name = "Clause-Details", required = true)
        protected List<GuaranteeModifyIOType.DocumentsDetails.ClauseDetails> clauseDetails;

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
         * {@link GuaranteeModifyIOType.DocumentsDetails.ClauseDetails }
         * 
         * 
         * @return
         *     The value of the clauseDetails property.
         */
        public List<GuaranteeModifyIOType.DocumentsDetails.ClauseDetails> getClauseDetails() {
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
         *       <sequence>
         *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "conrefno",
            "esn",
            "doccd",
            "clausecd",
            "clausedesc"
        })
        public static class ClauseDetails {

            @XmlElement(name = "CONREFNO")
            protected String conrefno;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "DOCCD")
            protected String doccd;
            @XmlElement(name = "CLAUSECD")
            protected String clausecd;
            @XmlElement(name = "CLAUSEDESC")
            protected String clausedesc;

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
             * Obtiene el valor de la propiedad clausecd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAUSECD() {
                return clausecd;
            }

            /**
             * Define el valor de la propiedad clausecd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAUSECD(String value) {
                this.clausecd = value;
            }

            /**
             * Obtiene el valor de la propiedad clausedesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAUSEDESC() {
                return clausedesc;
            }

            /**
             * Define el valor de la propiedad clausedesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAUSEDESC(String value) {
                this.clausedesc = value;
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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Draft-Details" maxOccurs="unbounded">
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
        "conrefno",
        "esn",
        "drftslno",
        "drfttnr",
        "draftDetails"
    })
    public static class Drafts {

        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "DRFTSLNO", required = true)
        protected BigDecimal drftslno;
        @XmlElement(name = "DRFTTNR")
        protected BigDecimal drfttnr;
        @XmlElement(name = "Draft-Details", required = true)
        protected List<GuaranteeModifyIOType.Drafts.DraftDetails> draftDetails;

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
         * {@link GuaranteeModifyIOType.Drafts.DraftDetails }
         * 
         * 
         * @return
         *     The value of the draftDetails property.
         */
        public List<GuaranteeModifyIOType.Drafts.DraftDetails> getDraftDetails() {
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
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class DraftDetails {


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
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHAR_FIELD35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHAR_FIELD8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contractrefno",
        "eventseqno",
        "goodscode",
        "goodsdescr",
        "noofunits",
        "ccy",
        "priceperunit",
        "versionno",
        "charfield35",
        "charfield8",
        "avlunits"
    })
    public static class GoodsDetailsDetail {

        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;
        @XmlElement(name = "GOODS_DESCR")
        protected String goodsdescr;
        @XmlElement(name = "NO_OF_UNITS")
        protected BigDecimal noofunits;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "PRICE_PER_UNIT")
        protected BigDecimal priceperunit;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;
        @XmlElement(name = "CHAR_FIELD35")
        protected String charfield35;
        @XmlElement(name = "CHAR_FIELD8")
        protected String charfield8;
        @XmlElement(name = "AVL_UNITS")
        protected BigDecimal avlunits;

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
         * Obtiene el valor de la propiedad charfield35.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD35() {
            return charfield35;
        }

        /**
         * Define el valor de la propiedad charfield35.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD35(String value) {
            this.charfield35 = value;
        }

        /**
         * Obtiene el valor de la propiedad charfield8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD8() {
            return charfield8;
        }

        /**
         * Define el valor de la propiedad charfield8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD8(String value) {
            this.charfield8 = value;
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
     *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *         <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Party-Other-Addresses" maxOccurs="unbounded">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "issbank",
        "templateid",
        "altpartyid",
        "partyOtherAddresses"
    })
    public static class PartyDetails {

        @XmlElement(name = "PRTYTYP", required = true)
        protected String prtytyp;
        @XmlElement(name = "PARTYDESC", required = true)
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
        @XmlElement(name = "ISSBANK")
        protected String issbank;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;
        @XmlElement(name = "ALTPARTYID")
        protected String altpartyid;
        @XmlElement(name = "Party-Other-Addresses", required = true)
        protected List<GuaranteeModifyIOType.PartyDetails.PartyOtherAddresses> partyOtherAddresses;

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
         * Obtiene el valor de la propiedad issbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSBANK() {
            return issbank;
        }

        /**
         * Define el valor de la propiedad issbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSBANK(String value) {
            this.issbank = value;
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
         * {@link GuaranteeModifyIOType.PartyDetails.PartyOtherAddresses }
         * 
         * 
         * @return
         *     The value of the partyOtherAddresses property.
         */
        public List<GuaranteeModifyIOType.PartyDetails.PartyOtherAddresses> getPartyOtherAddresses() {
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
         *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "conrefno",
            "esn",
            "verno",
            "prtytyp",
            "medtyp",
            "medaddr",
            "accno"
        })
        public static class PartyOtherAddresses {

            @XmlElement(name = "CONREFNO")
            protected String conrefno;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "VERNO")
            protected BigDecimal verno;
            @XmlElement(name = "PRTYTYP")
            protected String prtytyp;
            @XmlElement(name = "MEDTYP")
            protected String medtyp;
            @XmlElement(name = "MEDADDR")
            protected String medaddr;
            @XmlElement(name = "ACCNO")
            protected String accno;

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
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "sequenceno",
        "schduedt",
        "amount",
        "liabtyp",
        "percentage",
        "status"
    })
    public static class Schedule {

        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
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
        @XmlElement(name = "STATUS")
        protected String status;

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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FROMPALCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPMNTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPMNTMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORTDISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORTLOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PARSHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRASHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSPORTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSPORTDETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conrefno",
        "esn",
        "frompalce",
        "toplace",
        "partialshpmnt",
        "transshpmnt",
        "latshipdt",
        "shpperd",
        "shpmntdet",
        "shpmntmark",
        "portdischarge",
        "portloading",
        "shpdays",
        "parshipdet",
        "trashipdet",
        "transportmode",
        "transportdetails"
    })
    public static class ShipmentDetails {

        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "FROMPALCE")
        protected String frompalce;
        @XmlElement(name = "TOPLACE")
        protected String toplace;
        @XmlElement(name = "PARTIALSHPMNT")
        protected String partialshpmnt;
        @XmlElement(name = "TRANSSHPMNT")
        protected String transshpmnt;
        @XmlElement(name = "LATSHIPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latshipdt;
        @XmlElement(name = "SHPPERD")
        protected String shpperd;
        @XmlElement(name = "SHPMNTDET")
        protected String shpmntdet;
        @XmlElement(name = "SHPMNTMARK")
        protected String shpmntmark;
        @XmlElement(name = "PORTDISCHARGE")
        protected String portdischarge;
        @XmlElement(name = "PORTLOADING")
        protected String portloading;
        @XmlElement(name = "SHPDAYS")
        protected BigDecimal shpdays;
        @XmlElement(name = "PARSHIPDET")
        protected String parshipdet;
        @XmlElement(name = "TRASHIPDET")
        protected String trashipdet;
        @XmlElement(name = "TRANSPORTMODE")
        protected String transportmode;
        @XmlElement(name = "TRANSPORTDETAILS")
        protected String transportdetails;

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
         * Obtiene el valor de la propiedad frompalce.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFROMPALCE() {
            return frompalce;
        }

        /**
         * Define el valor de la propiedad frompalce.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFROMPALCE(String value) {
            this.frompalce = value;
        }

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

        /**
         * Obtiene el valor de la propiedad partialshpmnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTIALSHPMNT() {
            return partialshpmnt;
        }

        /**
         * Define el valor de la propiedad partialshpmnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTIALSHPMNT(String value) {
            this.partialshpmnt = value;
        }

        /**
         * Obtiene el valor de la propiedad transshpmnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSSHPMNT() {
            return transshpmnt;
        }

        /**
         * Define el valor de la propiedad transshpmnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSSHPMNT(String value) {
            this.transshpmnt = value;
        }

        /**
         * Obtiene el valor de la propiedad latshipdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLATSHIPDT() {
            return latshipdt;
        }

        /**
         * Define el valor de la propiedad latshipdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLATSHIPDT(XMLGregorianCalendar value) {
            this.latshipdt = value;
        }

        /**
         * Obtiene el valor de la propiedad shpperd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHPPERD() {
            return shpperd;
        }

        /**
         * Define el valor de la propiedad shpperd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHPPERD(String value) {
            this.shpperd = value;
        }

        /**
         * Obtiene el valor de la propiedad shpmntdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHPMNTDET() {
            return shpmntdet;
        }

        /**
         * Define el valor de la propiedad shpmntdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHPMNTDET(String value) {
            this.shpmntdet = value;
        }

        /**
         * Obtiene el valor de la propiedad shpmntmark.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHPMNTMARK() {
            return shpmntmark;
        }

        /**
         * Define el valor de la propiedad shpmntmark.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHPMNTMARK(String value) {
            this.shpmntmark = value;
        }

        /**
         * Obtiene el valor de la propiedad portdischarge.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPORTDISCHARGE() {
            return portdischarge;
        }

        /**
         * Define el valor de la propiedad portdischarge.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPORTDISCHARGE(String value) {
            this.portdischarge = value;
        }

        /**
         * Obtiene el valor de la propiedad portloading.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPORTLOADING() {
            return portloading;
        }

        /**
         * Define el valor de la propiedad portloading.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPORTLOADING(String value) {
            this.portloading = value;
        }

        /**
         * Obtiene el valor de la propiedad shpdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSHPDAYS() {
            return shpdays;
        }

        /**
         * Define el valor de la propiedad shpdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSHPDAYS(BigDecimal value) {
            this.shpdays = value;
        }

        /**
         * Obtiene el valor de la propiedad parshipdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARSHIPDET() {
            return parshipdet;
        }

        /**
         * Define el valor de la propiedad parshipdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARSHIPDET(String value) {
            this.parshipdet = value;
        }

        /**
         * Obtiene el valor de la propiedad trashipdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRASHIPDET() {
            return trashipdet;
        }

        /**
         * Define el valor de la propiedad trashipdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRASHIPDET(String value) {
            this.trashipdet = value;
        }

        /**
         * Obtiene el valor de la propiedad transportmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSPORTMODE() {
            return transportmode;
        }

        /**
         * Define el valor de la propiedad transportmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSPORTMODE(String value) {
            this.transportmode = value;
        }

        /**
         * Obtiene el valor de la propiedad transportdetails.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSPORTDETAILS() {
            return transportdetails;
        }

        /**
         * Define el valor de la propiedad transportdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSPORTDETAILS(String value) {
            this.transportdetails = value;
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
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "termsconditions",
        "lineserial",
        "type"
    })
    public static class TermsConds {

        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "TERMS_CONDITIONS")
        protected String termsconditions;
        @XmlElement(name = "LINE_SERIAL")
        protected BigDecimal lineserial;
        @XmlElement(name = "TYPE")
        protected String type;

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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "conrefno",
        "esn",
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

        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class Transdet {


    }

}
