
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
 * <p>Clase Java para GuaranteeDetail-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeDetail-Full-Type">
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
 *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXCONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIABTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXLIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOLTXT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="GUARNTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PURPOSEOFGUA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INCOTRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RULENARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRAVAIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OSLIAB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REVOLVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REINTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALLOWREPAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONF_INSTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER_ID1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKNREVCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CHGCLAIM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNDEREXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UNDRTKNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AVLDUNDRTKGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USRLCREFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USGTST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUSCNTRLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LANGUAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SNCK_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SNC_CHK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ACKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALIDITY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOAN_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="STANDARD_WORD_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STANDARD_WORD_LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COLLATERAL_PCT_OBP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AUTO_EXTN_PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTCUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTN_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDORSABLITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FINAL_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOCAL_GUA_FINAL_EXP_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRINTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NON_EXT_NOTIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPRINTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTIFICATION_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REVTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BACKEDBYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTOLIQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BASEAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BASECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXCHANGERATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REPCUSTOMERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REPCUSTOMERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DATA9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GLOBALACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SECTORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLDERBUSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLDERINSTCOMCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BGCREATIONDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="BENBUSINESSCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENCOMPCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEBLOCKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIMPAYMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIMPAYMENTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIMPAYMENTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REISSUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUERSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTRACTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTENDEDMATURITYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ARCHIVEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ARCHIVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Party-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="RUTNAMECREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RUTIDPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RUTNAMEPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Fields" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
 *                   <element name="TRANDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *                             <element name="DCIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENTRYAMTFCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *         <element name="MMODESDTLS" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNTNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MODULECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MULTISETTLEMENTMODEDETAILS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CHEQUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLEARING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="INSTRUMENTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ISSUBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MODE_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROUTINGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SETTLEMENTACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SETTLEMENTCURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SETTLEMENTAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SETTLEMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SETTLEMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRAWEE_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FCCREFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SETTLEMENTGLOBALACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Accounting-Entries" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Event" type="{http://fcubs.ofss.com/service/OBTFLCService}EvntsDetails-Full-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteeDetail-Full-Type", propOrder = {
    "latverno",
    "prdcd",
    "opercd",
    "prddesc",
    "prdtp",
    "conrefno",
    "userefno",
    "extrefno",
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
    "postol",
    "negtol",
    "maxcontamt",
    "liabtol",
    "maxliabamt",
    "toltxt",
    "issdt",
    "effdt",
    "tenor",
    "expdt",
    "expplace",
    "closdt",
    "guarntyp",
    "purposeofgua",
    "incotrm",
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
    "revolve",
    "reintyp",
    "allowrepay",
    "clostyp",
    "transble",
    "confinstr",
    "remark",
    "makerid1",
    "makdttime",
    "chkr",
    "chkdttime",
    "authstats",
    "acknrevcd",
    "ackdt",
    "amddt",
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
    "validitytype",
    "loanstatus",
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
    "standardwordreqd",
    "standardwordlang",
    "collateralpctobp",
    "autoextnperiod",
    "altcustno",
    "extndetails",
    "endorsablitytype",
    "finalexpirydate",
    "localguafinalexpdate",
    "printstatus",
    "nonextnotif",
    "reprintstatus",
    "notificationperiod",
    "revtxnid",
    "backedbyloan",
    "advicetype",
    "autoliqd",
    "baseamount",
    "baseccy",
    "exchangerate",
    "repcustomerid",
    "repcustomername",
    "data1",
    "data2",
    "data3",
    "data4",
    "data5",
    "data6",
    "data7",
    "data8",
    "data9",
    "globalaccount",
    "sectorcd",
    "holderbuscd",
    "holderinstcomcd",
    "loanaccno",
    "bgcreationdate",
    "benbusinesscode",
    "bencompcode",
    "bankcode",
    "guaranteeblocktype",
    "claimpaymentbranch",
    "claimpaymentccy",
    "claimpaymentdate",
    "rollovercount",
    "reissue",
    "reissuersn",
    "rolldate",
    "contractstatus",
    "extendedmaturitydate",
    "archivedate",
    "archival",
    "partyDetails",
    "pickupPickedupDetails",
    "printLog",
    "closSettlementDetails",
    "fields",
    "reabjEvent",
    "readjmaster",
    "mmodesdtls",
    "event",
    "txnFldMaster"
})
public class GuaranteeDetailFullType {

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
    @XmlElement(name = "CONTCCY")
    protected String contccy;
    @XmlElement(name = "CONTAMT")
    protected BigDecimal contamt;
    @XmlElement(name = "POSTOL")
    protected BigDecimal postol;
    @XmlElement(name = "NEGTOL")
    protected BigDecimal negtol;
    @XmlElement(name = "MAXCONTAMT")
    protected BigDecimal maxcontamt;
    @XmlElement(name = "LIABTOL")
    protected BigDecimal liabtol;
    @XmlElement(name = "MAXLIABAMT")
    protected BigDecimal maxliabamt;
    @XmlElement(name = "TOLTXT")
    protected String toltxt;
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
    @XmlElement(name = "INCOTRM")
    protected String incotrm;
    @XmlElement(name = "APPRULE")
    protected String apprule;
    @XmlElement(name = "RULENARRATIVE")
    protected String rulenarrative;
    @XmlElement(name = "CIFID")
    protected String cifid;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "CUSTTYP")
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
    @XmlElement(name = "REVOLVE")
    protected String revolve;
    @XmlElement(name = "REINTYP")
    protected String reintyp;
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
    @XmlElement(name = "MAKER_ID1")
    protected String makerid1;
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
    @XmlElement(name = "LANGUAGE")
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
    @XmlElement(name = "VALIDITY_TYPE")
    protected String validitytype;
    @XmlElement(name = "LOAN_STATUS")
    protected String loanstatus;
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
    @XmlElement(name = "STANDARD_WORD_REQD")
    protected String standardwordreqd;
    @XmlElement(name = "STANDARD_WORD_LANG")
    protected String standardwordlang;
    @XmlElement(name = "COLLATERAL_PCT_OBP")
    protected BigDecimal collateralpctobp;
    @XmlElement(name = "AUTO_EXTN_PERIOD")
    protected String autoextnperiod;
    @XmlElement(name = "ALTCUSTNO")
    protected String altcustno;
    @XmlElement(name = "EXTN_DETAILS")
    protected String extndetails;
    @XmlElement(name = "ENDORSABLITYTYPE")
    protected String endorsablitytype;
    @XmlElement(name = "FINAL_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar finalexpirydate;
    @XmlElement(name = "LOCAL_GUA_FINAL_EXP_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar localguafinalexpdate;
    @XmlElement(name = "PRINTSTATUS")
    protected String printstatus;
    @XmlElement(name = "NON_EXT_NOTIF")
    protected String nonextnotif;
    @XmlElement(name = "REPRINTSTATUS")
    protected String reprintstatus;
    @XmlElement(name = "NOTIFICATION_PERIOD")
    protected BigDecimal notificationperiod;
    @XmlElement(name = "REVTXNID")
    protected String revtxnid;
    @XmlElement(name = "BACKEDBYLOAN")
    protected String backedbyloan;
    @XmlElement(name = "ADVICETYPE")
    protected String advicetype;
    @XmlElement(name = "AUTOLIQD")
    protected String autoliqd;
    @XmlElement(name = "BASEAMOUNT")
    protected BigDecimal baseamount;
    @XmlElement(name = "BASECCY")
    protected String baseccy;
    @XmlElement(name = "EXCHANGERATE")
    protected BigDecimal exchangerate;
    @XmlElement(name = "REPCUSTOMERID")
    protected String repcustomerid;
    @XmlElement(name = "REPCUSTOMERNAME")
    protected String repcustomername;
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
    @XmlElement(name = "GLOBALACCOUNT")
    protected String globalaccount;
    @XmlElement(name = "SECTORCD")
    protected String sectorcd;
    @XmlElement(name = "HOLDERBUSCD")
    protected String holderbuscd;
    @XmlElement(name = "HOLDERINSTCOMCD")
    protected String holderinstcomcd;
    @XmlElement(name = "LOANACCNO")
    protected String loanaccno;
    @XmlElement(name = "BGCREATIONDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bgcreationdate;
    @XmlElement(name = "BENBUSINESSCODE")
    protected String benbusinesscode;
    @XmlElement(name = "BENCOMPCODE")
    protected String bencompcode;
    @XmlElement(name = "BANKCODE")
    protected String bankcode;
    @XmlElement(name = "GUARANTEEBLOCKTYPE")
    protected String guaranteeblocktype;
    @XmlElement(name = "CLAIMPAYMENTBRANCH")
    protected String claimpaymentbranch;
    @XmlElement(name = "CLAIMPAYMENTCCY")
    protected String claimpaymentccy;
    @XmlElement(name = "CLAIMPAYMENTDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimpaymentdate;
    @XmlElement(name = "ROLLOVERCOUNT")
    protected BigDecimal rollovercount;
    @XmlElement(name = "REISSUE")
    protected String reissue;
    @XmlElement(name = "REISSUERSN")
    protected String reissuersn;
    @XmlElement(name = "ROLLDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar rolldate;
    @XmlElement(name = "CONTRACTSTATUS")
    protected String contractstatus;
    @XmlElement(name = "EXTENDEDMATURITYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar extendedmaturitydate;
    @XmlElement(name = "ARCHIVEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar archivedate;
    @XmlElement(name = "ARCHIVAL")
    protected String archival;
    @XmlElement(name = "Party-Details")
    protected List<GuaranteeDetailFullType.PartyDetails> partyDetails;
    @XmlElement(name = "Pickup-Pickedup-Details")
    protected GuaranteeDetailFullType.PickupPickedupDetails pickupPickedupDetails;
    @XmlElement(name = "Print-Log")
    protected List<GuaranteeDetailFullType.PrintLog> printLog;
    @XmlElement(name = "Clos-Settlement-Details")
    protected GuaranteeDetailFullType.ClosSettlementDetails closSettlementDetails;
    @XmlElement(name = "Fields")
    protected GuaranteeDetailFullType.Fields fields;
    @XmlElement(name = "Reabj-Event")
    protected List<GuaranteeDetailFullType.ReabjEvent> reabjEvent;
    @XmlElement(name = "Readjmaster")
    protected GuaranteeDetailFullType.Readjmaster readjmaster;
    @XmlElement(name = "MMODESDTLS")
    protected GuaranteeDetailFullType.MMODESDTLS mmodesdtls;
    @XmlElement(name = "Event")
    protected EvntsDetailsFullType event;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFFullType txnFldMaster;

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
     * Obtiene el valor de la propiedad reintyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREINTYP() {
        return reintyp;
    }

    /**
     * Define el valor de la propiedad reintyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREINTYP(String value) {
        this.reintyp = value;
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
     * Obtiene el valor de la propiedad makerid1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID1() {
        return makerid1;
    }

    /**
     * Define el valor de la propiedad makerid1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID1(String value) {
        this.makerid1 = value;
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
     * Obtiene el valor de la propiedad validitytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVALIDITYTYPE() {
        return validitytype;
    }

    /**
     * Define el valor de la propiedad validitytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVALIDITYTYPE(String value) {
        this.validitytype = value;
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
     * Obtiene el valor de la propiedad globalaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGLOBALACCOUNT() {
        return globalaccount;
    }

    /**
     * Define el valor de la propiedad globalaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGLOBALACCOUNT(String value) {
        this.globalaccount = value;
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
     * Obtiene el valor de la propiedad claimpaymentdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMPAYMENTDATE() {
        return claimpaymentdate;
    }

    /**
     * Define el valor de la propiedad claimpaymentdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMPAYMENTDATE(XMLGregorianCalendar value) {
        this.claimpaymentdate = value;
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
     * Obtiene el valor de la propiedad archivedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getARCHIVEDATE() {
        return archivedate;
    }

    /**
     * Define el valor de la propiedad archivedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setARCHIVEDATE(XMLGregorianCalendar value) {
        this.archivedate = value;
    }

    /**
     * Obtiene el valor de la propiedad archival.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getARCHIVAL() {
        return archival;
    }

    /**
     * Define el valor de la propiedad archival.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setARCHIVAL(String value) {
        this.archival = value;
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
     * {@link GuaranteeDetailFullType.PartyDetails }
     * 
     * 
     * @return
     *     The value of the partyDetails property.
     */
    public List<GuaranteeDetailFullType.PartyDetails> getPartyDetails() {
        if (partyDetails == null) {
            partyDetails = new ArrayList<>();
        }
        return this.partyDetails;
    }

    /**
     * Obtiene el valor de la propiedad pickupPickedupDetails.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailFullType.PickupPickedupDetails }
     *     
     */
    public GuaranteeDetailFullType.PickupPickedupDetails getPickupPickedupDetails() {
        return pickupPickedupDetails;
    }

    /**
     * Define el valor de la propiedad pickupPickedupDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailFullType.PickupPickedupDetails }
     *     
     */
    public void setPickupPickedupDetails(GuaranteeDetailFullType.PickupPickedupDetails value) {
        this.pickupPickedupDetails = value;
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
     * {@link GuaranteeDetailFullType.PrintLog }
     * 
     * 
     * @return
     *     The value of the printLog property.
     */
    public List<GuaranteeDetailFullType.PrintLog> getPrintLog() {
        if (printLog == null) {
            printLog = new ArrayList<>();
        }
        return this.printLog;
    }

    /**
     * Obtiene el valor de la propiedad closSettlementDetails.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailFullType.ClosSettlementDetails }
     *     
     */
    public GuaranteeDetailFullType.ClosSettlementDetails getClosSettlementDetails() {
        return closSettlementDetails;
    }

    /**
     * Define el valor de la propiedad closSettlementDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailFullType.ClosSettlementDetails }
     *     
     */
    public void setClosSettlementDetails(GuaranteeDetailFullType.ClosSettlementDetails value) {
        this.closSettlementDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad fields.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailFullType.Fields }
     *     
     */
    public GuaranteeDetailFullType.Fields getFields() {
        return fields;
    }

    /**
     * Define el valor de la propiedad fields.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailFullType.Fields }
     *     
     */
    public void setFields(GuaranteeDetailFullType.Fields value) {
        this.fields = value;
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
     * {@link GuaranteeDetailFullType.ReabjEvent }
     * 
     * 
     * @return
     *     The value of the reabjEvent property.
     */
    public List<GuaranteeDetailFullType.ReabjEvent> getReabjEvent() {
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
     *     {@link GuaranteeDetailFullType.Readjmaster }
     *     
     */
    public GuaranteeDetailFullType.Readjmaster getReadjmaster() {
        return readjmaster;
    }

    /**
     * Define el valor de la propiedad readjmaster.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailFullType.Readjmaster }
     *     
     */
    public void setReadjmaster(GuaranteeDetailFullType.Readjmaster value) {
        this.readjmaster = value;
    }

    /**
     * Obtiene el valor de la propiedad mmodesdtls.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailFullType.MMODESDTLS }
     *     
     */
    public GuaranteeDetailFullType.MMODESDTLS getMMODESDTLS() {
        return mmodesdtls;
    }

    /**
     * Define el valor de la propiedad mmodesdtls.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailFullType.MMODESDTLS }
     *     
     */
    public void setMMODESDTLS(GuaranteeDetailFullType.MMODESDTLS value) {
        this.mmodesdtls = value;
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
     *         <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "sttlmode",
        "sttlamt"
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
        @XmlElement(name = "STTLMODE")
        protected String sttlmode;
        @XmlElement(name = "STTLAMT")
        protected BigDecimal sttlamt;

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
    public static class Fields {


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
     *         <element name="ACCOUNTNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MODULECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MULTISETTLEMENTMODEDETAILS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CHEQUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLEARING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="INSTRUMENTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ISSUBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MODE_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ROUTINGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SETTLEMENTACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SETTLEMENTCURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SETTLEMENTAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SETTLEMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SETTLEMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRAWEE_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FCCREFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SETTLEMENTGLOBALACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Accounting-Entries" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "accountnumber",
        "branchcode",
        "modulecode",
        "referenceno",
        "settlementtype",
        "multisettlementmodedetails"
    })
    public static class MMODESDTLS {

        @XmlElement(name = "ACCOUNTNUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCHCODE")
        protected String branchcode;
        @XmlElement(name = "MODULECODE")
        protected String modulecode;
        @XmlElement(name = "REFERENCENO")
        protected String referenceno;
        @XmlElement(name = "SETTLEMENT_TYPE")
        protected String settlementtype;
        @XmlElement(name = "MULTISETTLEMENTMODEDETAILS")
        protected List<GuaranteeDetailFullType.MMODESDTLS.MULTISETTLEMENTMODEDETAILS> multisettlementmodedetails;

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
         * Obtiene el valor de la propiedad modulecode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODULECODE() {
            return modulecode;
        }

        /**
         * Define el valor de la propiedad modulecode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODULECODE(String value) {
            this.modulecode = value;
        }

        /**
         * Obtiene el valor de la propiedad referenceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFERENCENO() {
            return referenceno;
        }

        /**
         * Define el valor de la propiedad referenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFERENCENO(String value) {
            this.referenceno = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTTYPE() {
            return settlementtype;
        }

        /**
         * Define el valor de la propiedad settlementtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTTYPE(String value) {
            this.settlementtype = value;
        }

        /**
         * Gets the value of the multisettlementmodedetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the multisettlementmodedetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMULTISETTLEMENTMODEDETAILS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeDetailFullType.MMODESDTLS.MULTISETTLEMENTMODEDETAILS }
         * 
         * 
         * @return
         *     The value of the multisettlementmodedetails property.
         */
        public List<GuaranteeDetailFullType.MMODESDTLS.MULTISETTLEMENTMODEDETAILS> getMULTISETTLEMENTMODEDETAILS() {
            if (multisettlementmodedetails == null) {
                multisettlementmodedetails = new ArrayList<>();
            }
            return this.multisettlementmodedetails;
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
         *         <element name="CHEQUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLEARING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="INSTRUMENTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ISSUBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MODE_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ROUTINGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SETTLEMENTACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SETTLEMENTCURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SETTLEMENTAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SETTLEMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SETTLEMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRAWEE_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FCCREFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SETTLEMENTGLOBALACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Accounting-Entries" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "chequedate",
            "clearingbank",
            "clearingbranch",
            "clearingtype",
            "exchrate",
            "instrumentno",
            "issubrn",
            "moderefno",
            "orgexchrate",
            "event",
            "routingno",
            "settlementaccount",
            "settlementcurrency",
            "settlementamount",
            "settlementbranch",
            "settlementmode",
            "draweeaccount",
            "fccreferenceno",
            "settlementglobalacc",
            "accountingEntries"
        })
        public static class MULTISETTLEMENTMODEDETAILS {

            @XmlElement(name = "CHEQUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar chequedate;
            @XmlElement(name = "CLEARING_BANK")
            protected String clearingbank;
            @XmlElement(name = "CLEARING_BRANCH")
            protected String clearingbranch;
            @XmlElement(name = "CLEARING_TYPE")
            protected String clearingtype;
            @XmlElement(name = "EXCHRATE")
            protected BigDecimal exchrate;
            @XmlElement(name = "INSTRUMENTNO")
            protected String instrumentno;
            @XmlElement(name = "ISSUBRN")
            protected String issubrn;
            @XmlElement(name = "MODE_REF_NO")
            protected String moderefno;
            @XmlElement(name = "ORGEXCHRATE")
            protected BigDecimal orgexchrate;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "ROUTINGNO")
            protected String routingno;
            @XmlElement(name = "SETTLEMENTACCOUNT")
            protected String settlementaccount;
            @XmlElement(name = "SETTLEMENTCURRENCY")
            protected String settlementcurrency;
            @XmlElement(name = "SETTLEMENTAMOUNT")
            protected BigDecimal settlementamount;
            @XmlElement(name = "SETTLEMENTBRANCH")
            protected String settlementbranch;
            @XmlElement(name = "SETTLEMENTMODE")
            protected String settlementmode;
            @XmlElement(name = "DRAWEE_ACCOUNT")
            protected String draweeaccount;
            @XmlElement(name = "FCCREFERENCENO")
            protected String fccreferenceno;
            @XmlElement(name = "SETTLEMENTGLOBALACC")
            protected String settlementglobalacc;
            @XmlElement(name = "Accounting-Entries")
            protected List<GuaranteeDetailFullType.MMODESDTLS.MULTISETTLEMENTMODEDETAILS.AccountingEntries> accountingEntries;

            /**
             * Obtiene el valor de la propiedad chequedate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCHEQUEDATE() {
                return chequedate;
            }

            /**
             * Define el valor de la propiedad chequedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCHEQUEDATE(XMLGregorianCalendar value) {
                this.chequedate = value;
            }

            /**
             * Obtiene el valor de la propiedad clearingbank.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLEARINGBANK() {
                return clearingbank;
            }

            /**
             * Define el valor de la propiedad clearingbank.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLEARINGBANK(String value) {
                this.clearingbank = value;
            }

            /**
             * Obtiene el valor de la propiedad clearingbranch.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLEARINGBRANCH() {
                return clearingbranch;
            }

            /**
             * Define el valor de la propiedad clearingbranch.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLEARINGBRANCH(String value) {
                this.clearingbranch = value;
            }

            /**
             * Obtiene el valor de la propiedad clearingtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLEARINGTYPE() {
                return clearingtype;
            }

            /**
             * Define el valor de la propiedad clearingtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLEARINGTYPE(String value) {
                this.clearingtype = value;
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
             * Obtiene el valor de la propiedad instrumentno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRUMENTNO() {
                return instrumentno;
            }

            /**
             * Define el valor de la propiedad instrumentno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRUMENTNO(String value) {
                this.instrumentno = value;
            }

            /**
             * Obtiene el valor de la propiedad issubrn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISSUBRN() {
                return issubrn;
            }

            /**
             * Define el valor de la propiedad issubrn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISSUBRN(String value) {
                this.issubrn = value;
            }

            /**
             * Obtiene el valor de la propiedad moderefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMODEREFNO() {
                return moderefno;
            }

            /**
             * Define el valor de la propiedad moderefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMODEREFNO(String value) {
                this.moderefno = value;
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
             * Obtiene el valor de la propiedad routingno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getROUTINGNO() {
                return routingno;
            }

            /**
             * Define el valor de la propiedad routingno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setROUTINGNO(String value) {
                this.routingno = value;
            }

            /**
             * Obtiene el valor de la propiedad settlementaccount.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLEMENTACCOUNT() {
                return settlementaccount;
            }

            /**
             * Define el valor de la propiedad settlementaccount.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLEMENTACCOUNT(String value) {
                this.settlementaccount = value;
            }

            /**
             * Obtiene el valor de la propiedad settlementcurrency.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLEMENTCURRENCY() {
                return settlementcurrency;
            }

            /**
             * Define el valor de la propiedad settlementcurrency.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLEMENTCURRENCY(String value) {
                this.settlementcurrency = value;
            }

            /**
             * Obtiene el valor de la propiedad settlementamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSETTLEMENTAMOUNT() {
                return settlementamount;
            }

            /**
             * Define el valor de la propiedad settlementamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSETTLEMENTAMOUNT(BigDecimal value) {
                this.settlementamount = value;
            }

            /**
             * Obtiene el valor de la propiedad settlementbranch.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLEMENTBRANCH() {
                return settlementbranch;
            }

            /**
             * Define el valor de la propiedad settlementbranch.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLEMENTBRANCH(String value) {
                this.settlementbranch = value;
            }

            /**
             * Obtiene el valor de la propiedad settlementmode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLEMENTMODE() {
                return settlementmode;
            }

            /**
             * Define el valor de la propiedad settlementmode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLEMENTMODE(String value) {
                this.settlementmode = value;
            }

            /**
             * Obtiene el valor de la propiedad draweeaccount.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRAWEEACCOUNT() {
                return draweeaccount;
            }

            /**
             * Define el valor de la propiedad draweeaccount.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRAWEEACCOUNT(String value) {
                this.draweeaccount = value;
            }

            /**
             * Obtiene el valor de la propiedad fccreferenceno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFCCREFERENCENO() {
                return fccreferenceno;
            }

            /**
             * Define el valor de la propiedad fccreferenceno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFCCREFERENCENO(String value) {
                this.fccreferenceno = value;
            }

            /**
             * Obtiene el valor de la propiedad settlementglobalacc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLEMENTGLOBALACC() {
                return settlementglobalacc;
            }

            /**
             * Define el valor de la propiedad settlementglobalacc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLEMENTGLOBALACC(String value) {
                this.settlementglobalacc = value;
            }

            /**
             * Gets the value of the accountingEntries property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the accountingEntries property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getAccountingEntries().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link GuaranteeDetailFullType.MMODESDTLS.MULTISETTLEMENTMODEDETAILS.AccountingEntries }
             * 
             * 
             * @return
             *     The value of the accountingEntries property.
             */
            public List<GuaranteeDetailFullType.MMODESDTLS.MULTISETTLEMENTMODEDETAILS.AccountingEntries> getAccountingEntries() {
                if (accountingEntries == null) {
                    accountingEntries = new ArrayList<>();
                }
                return this.accountingEntries;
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
             *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "acccy",
                "acno",
                "amounttag",
                "drcrind",
                "event",
                "exchrate",
                "fcyamount",
                "lcyamount",
                "trncode",
                "trndt",
                "valuedt",
                "acentrysrno"
            })
            public static class AccountingEntries {

                @XmlElement(name = "BRANCH")
                protected String branch;
                @XmlElement(name = "ACCCY")
                protected String acccy;
                @XmlElement(name = "ACNO")
                protected String acno;
                @XmlElement(name = "AMOUNTTAG")
                protected String amounttag;
                @XmlElement(name = "DRCRIND")
                protected String drcrind;
                @XmlElement(name = "EVENT")
                protected String event;
                @XmlElement(name = "EXCHRATE")
                protected BigDecimal exchrate;
                @XmlElement(name = "FCYAMOUNT")
                protected BigDecimal fcyamount;
                @XmlElement(name = "LCYAMOUNT")
                protected BigDecimal lcyamount;
                @XmlElement(name = "TRNCODE")
                protected String trncode;
                @XmlElement(name = "TRNDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar trndt;
                @XmlElement(name = "VALUEDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar valuedt;
                @XmlElement(name = "ACENTRYSRNO")
                protected BigDecimal acentrysrno;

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
                 * Obtiene el valor de la propiedad fcyamount.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getFCYAMOUNT() {
                    return fcyamount;
                }

                /**
                 * Define el valor de la propiedad fcyamount.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setFCYAMOUNT(BigDecimal value) {
                    this.fcyamount = value;
                }

                /**
                 * Obtiene el valor de la propiedad lcyamount.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getLCYAMOUNT() {
                    return lcyamount;
                }

                /**
                 * Define el valor de la propiedad lcyamount.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setLCYAMOUNT(BigDecimal value) {
                    this.lcyamount = value;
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
                 * Obtiene el valor de la propiedad trndt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getTRNDT() {
                    return trndt;
                }

                /**
                 * Define el valor de la propiedad trndt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setTRNDT(XMLGregorianCalendar value) {
                    this.trndt = value;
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

                /**
                 * Obtiene el valor de la propiedad acentrysrno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getACENTRYSRNO() {
                    return acentrysrno;
                }

                /**
                 * Define el valor de la propiedad acentrysrno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setACENTRYSRNO(BigDecimal value) {
                    this.acentrysrno = value;
                }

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
     *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "custname",
        "custaddlin1",
        "custaddlin2",
        "custaddlin3",
        "custaddlin4",
        "countrycd",
        "custrefdate",
        "langcd",
        "issbank",
        "altpartyid"
    })
    public static class PartyDetails {

        @XmlElement(name = "PRTYTYP")
        protected String prtytyp;
        @XmlElement(name = "PARTYDESC")
        protected String partydesc;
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
        @XmlElement(name = "CUSTREFDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdate;
        @XmlElement(name = "LANGCD")
        protected String langcd;
        @XmlElement(name = "ISSBANK")
        protected String issbank;
        @XmlElement(name = "ALTPARTYID")
        protected String altpartyid;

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
     *         <element name="RUTNAMECREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RUTIDPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "rutnamecreate",
        "rutidprint",
        "rutnameprint"
    })
    public static class PickupPickedupDetails {

        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "RUTIDCREATE")
        protected String rutidcreate;
        @XmlElement(name = "RUTNAMECREATE")
        protected String rutnamecreate;
        @XmlElement(name = "RUTIDPRINT")
        protected String rutidprint;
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
        "printdate"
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
     *         <element name="TRANDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
     *                   <element name="DCIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENTRYAMTFCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TXNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "trandt",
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
        @XmlElement(name = "TRANDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar trandt;
        @XmlElement(name = "Readj-Entries")
        protected List<GuaranteeDetailFullType.ReabjEvent.ReadjEntries> readjEntries;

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
         * Obtiene el valor de la propiedad trandt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTRANDT() {
            return trandt;
        }

        /**
         * Define el valor de la propiedad trandt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTRANDT(XMLGregorianCalendar value) {
            this.trandt = value;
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
         * {@link GuaranteeDetailFullType.ReabjEvent.ReadjEntries }
         * 
         * 
         * @return
         *     The value of the readjEntries property.
         */
        public List<GuaranteeDetailFullType.ReabjEvent.ReadjEntries> getReadjEntries() {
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
         *         <element name="DCIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENTRYAMTFCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RELATEDACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TXNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "dcind",
            "event",
            "entryamtfcy",
            "elcy",
            "exchrate",
            "fcyamount",
            "lcyamount",
            "relatedaccount",
            "trncode",
            "txndt",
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
            @XmlElement(name = "DCIND")
            protected String dcind;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "ENTRYAMTFCY")
            protected BigDecimal entryamtfcy;
            @XmlElement(name = "ELCY")
            protected BigDecimal elcy;
            @XmlElement(name = "EXCHRATE")
            protected BigDecimal exchrate;
            @XmlElement(name = "FCYAMOUNT")
            protected BigDecimal fcyamount;
            @XmlElement(name = "LCYAMOUNT")
            protected BigDecimal lcyamount;
            @XmlElement(name = "RELATEDACCOUNT")
            protected String relatedaccount;
            @XmlElement(name = "TRNCODE")
            protected String trncode;
            @XmlElement(name = "TXNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar txndt;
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
             * Obtiene el valor de la propiedad dcind.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDCIND() {
                return dcind;
            }

            /**
             * Define el valor de la propiedad dcind.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDCIND(String value) {
                this.dcind = value;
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
             * Obtiene el valor de la propiedad entryamtfcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getENTRYAMTFCY() {
                return entryamtfcy;
            }

            /**
             * Define el valor de la propiedad entryamtfcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setENTRYAMTFCY(BigDecimal value) {
                this.entryamtfcy = value;
            }

            /**
             * Obtiene el valor de la propiedad elcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getELCY() {
                return elcy;
            }

            /**
             * Define el valor de la propiedad elcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setELCY(BigDecimal value) {
                this.elcy = value;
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
             * Obtiene el valor de la propiedad fcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFCYAMOUNT() {
                return fcyamount;
            }

            /**
             * Define el valor de la propiedad fcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFCYAMOUNT(BigDecimal value) {
                this.fcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYAMOUNT() {
                return lcyamount;
            }

            /**
             * Define el valor de la propiedad lcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYAMOUNT(BigDecimal value) {
                this.lcyamount = value;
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
             * Obtiene el valor de la propiedad txndt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getTXNDT() {
                return txndt;
            }

            /**
             * Define el valor de la propiedad txndt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setTXNDT(XMLGregorianCalendar value) {
                this.txndt = value;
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
        protected List<GuaranteeDetailFullType.Readjmaster.GlBalances> glBalances;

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
         * {@link GuaranteeDetailFullType.Readjmaster.GlBalances }
         * 
         * 
         * @return
         *     The value of the glBalances property.
         */
        public List<GuaranteeDetailFullType.Readjmaster.GlBalances> getGlBalances() {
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

}
