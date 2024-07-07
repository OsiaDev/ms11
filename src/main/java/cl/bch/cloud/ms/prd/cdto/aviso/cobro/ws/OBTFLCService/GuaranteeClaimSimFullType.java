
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
 * <p>Clase Java para GuaranteeClaimSim-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeClaimSim-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CLAIMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="REMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OUTSTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="APPLICANTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COUNT_PARTYREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEFNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH_CONT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUACLMDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LEGAL_INJUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STTL_ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHG_DEBIT_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHG_DEBIT_ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UI_CHG_DEBIT_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTEND_OR_PAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NEW_EXP_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LATEST_REPLY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Advices" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Ffts" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Guarantee-Docs" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DOC_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_RECEIVED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Event-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Contract-Acentry" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Override" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Message" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVNTCDMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LATEVENSEQNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="CONREFNOMSG" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SWIFTTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NAMEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RECEIVERMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TESTSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIUMMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Msv-Main" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="REMARKSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LATVERNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="REJECTREASONMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHSTATMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REFERENCENOMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SENDERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SWIFTMSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHECKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="LANGMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTRAILERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Msv" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="RUNNINGNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Full-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Full-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Full-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Full-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteeClaimSim-Full-Type", propOrder = {
    "conrefno",
    "claimseqno",
    "claimdt",
    "claimamt",
    "remrks",
    "templateid",
    "issdt",
    "expdate",
    "accccy",
    "amnt",
    "outstamt",
    "applicantname",
    "addr",
    "cptytyp",
    "countpartyref",
    "benefname",
    "benaddr",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "authstat",
    "latevnseqno",
    "latverno",
    "branchcont",
    "claimstatus",
    "claimexpirydate",
    "guaclmdate",
    "legalinjunction",
    "setacbrn",
    "sttlaccccy",
    "setlacc",
    "chgdebitaccbrn",
    "chgdebitaccccy",
    "uichgdebitaccount",
    "extendorpay",
    "newexpdt",
    "latestreplydate",
    "extcharge",
    "ancmsg",
    "ancmsgfunction",
    "txnstat",
    "benacc",
    "advices",
    "guaranteeDocs",
    "eventDetails",
    "contractAcentry",
    "message",
    "settlements",
    "charges",
    "taxes",
    "remarksMain",
    "instruction"
})
public class GuaranteeClaimSimFullType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "CLAIM_SEQNO", required = true)
    protected BigDecimal claimseqno;
    @XmlElement(name = "CLAIMDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimdt;
    @XmlElement(name = "CLAIMAMT", required = true)
    protected BigDecimal claimamt;
    @XmlElement(name = "REMRKS")
    protected String remrks;
    @XmlElement(name = "TEMPLATEID")
    protected String templateid;
    @XmlElement(name = "ISSDT")
    protected String issdt;
    @XmlElement(name = "EXPDATE")
    protected String expdate;
    @XmlElement(name = "ACC_CCY")
    protected String accccy;
    @XmlElement(name = "AMNT")
    protected BigDecimal amnt;
    @XmlElement(name = "OUTSTAMT")
    protected BigDecimal outstamt;
    @XmlElement(name = "APPLICANTNAME")
    protected String applicantname;
    @XmlElement(name = "ADDR")
    protected String addr;
    @XmlElement(name = "CPTYTYP")
    protected String cptytyp;
    @XmlElement(name = "COUNT_PARTYREF")
    protected String countpartyref;
    @XmlElement(name = "BENEFNAME")
    protected String benefname;
    @XmlElement(name = "BENADDR")
    protected String benaddr;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "BRANCH_CONT")
    protected String branchcont;
    @XmlElement(name = "CLAIM_STATUS")
    protected String claimstatus;
    @XmlElement(name = "CLAIM_EXPIRY_DATE")
    protected String claimexpirydate;
    @XmlElement(name = "GUACLMDATE")
    protected String guaclmdate;
    @XmlElement(name = "LEGAL_INJUNCTION")
    protected String legalinjunction;
    @XmlElement(name = "SETACBRN")
    protected String setacbrn;
    @XmlElement(name = "STTL_ACC_CCY")
    protected String sttlaccccy;
    @XmlElement(name = "SETLACC")
    protected String setlacc;
    @XmlElement(name = "CHG_DEBIT_ACC_BRN")
    protected String chgdebitaccbrn;
    @XmlElement(name = "CHG_DEBIT_ACC_CCY")
    protected String chgdebitaccccy;
    @XmlElement(name = "UI_CHG_DEBIT_ACCOUNT")
    protected String uichgdebitaccount;
    @XmlElement(name = "EXTEND_OR_PAY")
    protected String extendorpay;
    @XmlElement(name = "NEW_EXP_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar newexpdt;
    @XmlElement(name = "LATEST_REPLY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar latestreplydate;
    @XmlElement(name = "EXT_CHARGE")
    protected String extcharge;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "BENACC")
    protected String benacc;
    @XmlElement(name = "Advices")
    protected List<GuaranteeClaimSimFullType.Advices> advices;
    @XmlElement(name = "Guarantee-Docs")
    protected List<GuaranteeClaimSimFullType.GuaranteeDocs> guaranteeDocs;
    @XmlElement(name = "Event-Details")
    protected List<GuaranteeClaimSimFullType.EventDetails> eventDetails;
    @XmlElement(name = "Contract-Acentry")
    protected GuaranteeClaimSimFullType.ContractAcentry contractAcentry;
    @XmlElement(name = "Message")
    protected GuaranteeClaimSimFullType.Message message;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsFullType settlements;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsFullType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsFullType remarksMain;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsFullType instruction;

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
     * Obtiene el valor de la propiedad claimseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCLAIMSEQNO() {
        return claimseqno;
    }

    /**
     * Define el valor de la propiedad claimseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCLAIMSEQNO(BigDecimal value) {
        this.claimseqno = value;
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
     * Obtiene el valor de la propiedad claimamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCLAIMAMT() {
        return claimamt;
    }

    /**
     * Define el valor de la propiedad claimamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCLAIMAMT(BigDecimal value) {
        this.claimamt = value;
    }

    /**
     * Obtiene el valor de la propiedad remrks.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMRKS() {
        return remrks;
    }

    /**
     * Define el valor de la propiedad remrks.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMRKS(String value) {
        this.remrks = value;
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
     * Obtiene el valor de la propiedad issdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISSDT() {
        return issdt;
    }

    /**
     * Define el valor de la propiedad issdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISSDT(String value) {
        this.issdt = value;
    }

    /**
     * Obtiene el valor de la propiedad expdate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPDATE() {
        return expdate;
    }

    /**
     * Define el valor de la propiedad expdate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPDATE(String value) {
        this.expdate = value;
    }

    /**
     * Obtiene el valor de la propiedad accccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCCCY() {
        return accccy;
    }

    /**
     * Define el valor de la propiedad accccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCCCY(String value) {
        this.accccy = value;
    }

    /**
     * Obtiene el valor de la propiedad amnt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMNT() {
        return amnt;
    }

    /**
     * Define el valor de la propiedad amnt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMNT(BigDecimal value) {
        this.amnt = value;
    }

    /**
     * Obtiene el valor de la propiedad outstamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOUTSTAMT() {
        return outstamt;
    }

    /**
     * Define el valor de la propiedad outstamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOUTSTAMT(BigDecimal value) {
        this.outstamt = value;
    }

    /**
     * Obtiene el valor de la propiedad applicantname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLICANTNAME() {
        return applicantname;
    }

    /**
     * Define el valor de la propiedad applicantname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLICANTNAME(String value) {
        this.applicantname = value;
    }

    /**
     * Obtiene el valor de la propiedad addr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDR() {
        return addr;
    }

    /**
     * Define el valor de la propiedad addr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDR(String value) {
        this.addr = value;
    }

    /**
     * Obtiene el valor de la propiedad cptytyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYTYP() {
        return cptytyp;
    }

    /**
     * Define el valor de la propiedad cptytyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYTYP(String value) {
        this.cptytyp = value;
    }

    /**
     * Obtiene el valor de la propiedad countpartyref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOUNTPARTYREF() {
        return countpartyref;
    }

    /**
     * Define el valor de la propiedad countpartyref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOUNTPARTYREF(String value) {
        this.countpartyref = value;
    }

    /**
     * Obtiene el valor de la propiedad benefname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENEFNAME() {
        return benefname;
    }

    /**
     * Define el valor de la propiedad benefname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENEFNAME(String value) {
        this.benefname = value;
    }

    /**
     * Obtiene el valor de la propiedad benaddr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENADDR() {
        return benaddr;
    }

    /**
     * Define el valor de la propiedad benaddr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENADDR(String value) {
        this.benaddr = value;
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
     * Obtiene el valor de la propiedad makerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Define el valor de la propiedad makerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad checker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKER() {
        return checker;
    }

    /**
     * Define el valor de la propiedad checker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKER(String value) {
        this.checker = value;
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
     * Obtiene el valor de la propiedad authstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Define el valor de la propiedad authstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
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
     * Obtiene el valor de la propiedad branchcont.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCHCONT() {
        return branchcont;
    }

    /**
     * Define el valor de la propiedad branchcont.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCHCONT(String value) {
        this.branchcont = value;
    }

    /**
     * Obtiene el valor de la propiedad claimstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAIMSTATUS() {
        return claimstatus;
    }

    /**
     * Define el valor de la propiedad claimstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAIMSTATUS(String value) {
        this.claimstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad claimexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAIMEXPIRYDATE() {
        return claimexpirydate;
    }

    /**
     * Define el valor de la propiedad claimexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAIMEXPIRYDATE(String value) {
        this.claimexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad guaclmdate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUACLMDATE() {
        return guaclmdate;
    }

    /**
     * Define el valor de la propiedad guaclmdate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUACLMDATE(String value) {
        this.guaclmdate = value;
    }

    /**
     * Obtiene el valor de la propiedad legalinjunction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEGALINJUNCTION() {
        return legalinjunction;
    }

    /**
     * Define el valor de la propiedad legalinjunction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEGALINJUNCTION(String value) {
        this.legalinjunction = value;
    }

    /**
     * Obtiene el valor de la propiedad setacbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETACBRN() {
        return setacbrn;
    }

    /**
     * Define el valor de la propiedad setacbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETACBRN(String value) {
        this.setacbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad sttlaccccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTTLACCCCY() {
        return sttlaccccy;
    }

    /**
     * Define el valor de la propiedad sttlaccccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTTLACCCCY(String value) {
        this.sttlaccccy = value;
    }

    /**
     * Obtiene el valor de la propiedad setlacc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETLACC() {
        return setlacc;
    }

    /**
     * Define el valor de la propiedad setlacc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETLACC(String value) {
        this.setlacc = value;
    }

    /**
     * Obtiene el valor de la propiedad chgdebitaccbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGDEBITACCBRN() {
        return chgdebitaccbrn;
    }

    /**
     * Define el valor de la propiedad chgdebitaccbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGDEBITACCBRN(String value) {
        this.chgdebitaccbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad chgdebitaccccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGDEBITACCCCY() {
        return chgdebitaccccy;
    }

    /**
     * Define el valor de la propiedad chgdebitaccccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGDEBITACCCCY(String value) {
        this.chgdebitaccccy = value;
    }

    /**
     * Obtiene el valor de la propiedad uichgdebitaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUICHGDEBITACCOUNT() {
        return uichgdebitaccount;
    }

    /**
     * Define el valor de la propiedad uichgdebitaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUICHGDEBITACCOUNT(String value) {
        this.uichgdebitaccount = value;
    }

    /**
     * Obtiene el valor de la propiedad extendorpay.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTENDORPAY() {
        return extendorpay;
    }

    /**
     * Define el valor de la propiedad extendorpay.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTENDORPAY(String value) {
        this.extendorpay = value;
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
     * Obtiene el valor de la propiedad latestreplydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLATESTREPLYDATE() {
        return latestreplydate;
    }

    /**
     * Define el valor de la propiedad latestreplydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLATESTREPLYDATE(XMLGregorianCalendar value) {
        this.latestreplydate = value;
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
     * {@link GuaranteeClaimSimFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<GuaranteeClaimSimFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Gets the value of the guaranteeDocs property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the guaranteeDocs property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGuaranteeDocs().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeClaimSimFullType.GuaranteeDocs }
     * 
     * 
     * @return
     *     The value of the guaranteeDocs property.
     */
    public List<GuaranteeClaimSimFullType.GuaranteeDocs> getGuaranteeDocs() {
        if (guaranteeDocs == null) {
            guaranteeDocs = new ArrayList<>();
        }
        return this.guaranteeDocs;
    }

    /**
     * Gets the value of the eventDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the eventDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEventDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeClaimSimFullType.EventDetails }
     * 
     * 
     * @return
     *     The value of the eventDetails property.
     */
    public List<GuaranteeClaimSimFullType.EventDetails> getEventDetails() {
        if (eventDetails == null) {
            eventDetails = new ArrayList<>();
        }
        return this.eventDetails;
    }

    /**
     * Obtiene el valor de la propiedad contractAcentry.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimSimFullType.ContractAcentry }
     *     
     */
    public GuaranteeClaimSimFullType.ContractAcentry getContractAcentry() {
        return contractAcentry;
    }

    /**
     * Define el valor de la propiedad contractAcentry.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimSimFullType.ContractAcentry }
     *     
     */
    public void setContractAcentry(GuaranteeClaimSimFullType.ContractAcentry value) {
        this.contractAcentry = value;
    }

    /**
     * Obtiene el valor de la propiedad message.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimSimFullType.Message }
     *     
     */
    public GuaranteeClaimSimFullType.Message getMessage() {
        return message;
    }

    /**
     * Define el valor de la propiedad message.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimSimFullType.Message }
     *     
     */
    public void setMessage(GuaranteeClaimSimFullType.Message value) {
        this.message = value;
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
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Ffts" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "msgtype",
        "supress",
        "priority",
        "prty",
        "medium",
        "prtyid",
        "prtyname",
        "chgreqd",
        "ffts"
    })
    public static class Advices {

        @XmlElement(name = "MSGTYPE")
        protected String msgtype;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "PRTY")
        protected String prty;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PRTYID")
        protected String prtyid;
        @XmlElement(name = "PRTYNAME")
        protected String prtyname;
        @XmlElement(name = "CHGREQD")
        protected String chgreqd;
        @XmlElement(name = "Ffts")
        protected List<GuaranteeClaimSimFullType.Advices.Ffts> ffts;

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
         * Gets the value of the ffts property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the ffts property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFfts().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeClaimSimFullType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<GuaranteeClaimSimFullType.Advices.Ffts> getFfts() {
            if (ffts == null) {
                ffts = new ArrayList<>();
            }
            return this.ffts;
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
            "fftinsdesc"
        })
        public static class Ffts {

            @XmlElement(name = "FFTINSCD")
            protected String fftinscd;
            @XmlElement(name = "FFTINSDESC")
            protected String fftinsdesc;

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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Override" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conrefno",
        "latevnseqno",
        "event",
        "accountAcentry",
        "override"
    })
    public static class ContractAcentry {

        @XmlElement(name = "CONREFNO", required = true)
        protected String conrefno;
        @XmlElement(name = "LATEVNSEQNO", required = true)
        protected BigDecimal latevnseqno;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "Account-Acentry")
        protected List<GuaranteeClaimSimFullType.ContractAcentry.AccountAcentry> accountAcentry;
        @XmlElement(name = "Override")
        protected List<GuaranteeClaimSimFullType.ContractAcentry.Override> override;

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
         * Gets the value of the accountAcentry property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accountAcentry property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccountAcentry().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeClaimSimFullType.ContractAcentry.AccountAcentry }
         * 
         * 
         * @return
         *     The value of the accountAcentry property.
         */
        public List<GuaranteeClaimSimFullType.ContractAcentry.AccountAcentry> getAccountAcentry() {
            if (accountAcentry == null) {
                accountAcentry = new ArrayList<>();
            }
            return this.accountAcentry;
        }

        /**
         * Gets the value of the override property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the override property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getOverride().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeClaimSimFullType.ContractAcentry.Override }
         * 
         * 
         * @return
         *     The value of the override property.
         */
        public List<GuaranteeClaimSimFullType.ContractAcentry.Override> getOverride() {
            if (override == null) {
                override = new ArrayList<>();
            }
            return this.override;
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
         *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "acccy",
            "acno",
            "lcyamt",
            "amttag",
            "event",
            "fcyamt",
            "acbrn",
            "drcrind",
            "trndt",
            "valdt",
            "trncd",
            "exrate",
            "acdesc"
        })
        public static class AccountAcentry {

            @XmlElement(name = "ACCCY")
            protected String acccy;
            @XmlElement(name = "ACNO")
            protected String acno;
            @XmlElement(name = "LCYAMT")
            protected BigDecimal lcyamt;
            @XmlElement(name = "AMTTAG")
            protected String amttag;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "FCYAMT")
            protected BigDecimal fcyamt;
            @XmlElement(name = "ACBRN")
            protected String acbrn;
            @XmlElement(name = "DRCRIND")
            protected String drcrind;
            @XmlElement(name = "TRNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trndt;
            @XmlElement(name = "VALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valdt;
            @XmlElement(name = "TRNCD")
            protected String trncd;
            @XmlElement(name = "EXRATE")
            protected BigDecimal exrate;
            @XmlElement(name = "AC_DESC")
            protected String acdesc;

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
             * Obtiene el valor de la propiedad lcyamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYAMT() {
                return lcyamt;
            }

            /**
             * Define el valor de la propiedad lcyamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYAMT(BigDecimal value) {
                this.lcyamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amttag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMTTAG() {
                return amttag;
            }

            /**
             * Define el valor de la propiedad amttag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMTTAG(String value) {
                this.amttag = value;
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
             * Obtiene el valor de la propiedad fcyamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFCYAMT() {
                return fcyamt;
            }

            /**
             * Define el valor de la propiedad fcyamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFCYAMT(BigDecimal value) {
                this.fcyamt = value;
            }

            /**
             * Obtiene el valor de la propiedad acbrn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACBRN() {
                return acbrn;
            }

            /**
             * Define el valor de la propiedad acbrn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACBRN(String value) {
                this.acbrn = value;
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
             * Obtiene el valor de la propiedad trncd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNCD() {
                return trncd;
            }

            /**
             * Define el valor de la propiedad trncd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNCD(String value) {
                this.trncd = value;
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
         *         <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "ovdstatus",
            "authdtstamp",
            "authby",
            "ovdremarks"
        })
        public static class Override {

            @XmlElement(name = "OVDSTATUS")
            protected String ovdstatus;
            @XmlElement(name = "AUTHDTSTAMP")
            protected String authdtstamp;
            @XmlElement(name = "AUTHBY")
            protected String authby;
            @XmlElement(name = "OVDREMARKS")
            protected String ovdremarks;

            /**
             * Obtiene el valor de la propiedad ovdstatus.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOVDSTATUS() {
                return ovdstatus;
            }

            /**
             * Define el valor de la propiedad ovdstatus.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOVDSTATUS(String value) {
                this.ovdstatus = value;
            }

            /**
             * Obtiene el valor de la propiedad authdtstamp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHDTSTAMP() {
                return authdtstamp;
            }

            /**
             * Define el valor de la propiedad authdtstamp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHDTSTAMP(String value) {
                this.authdtstamp = value;
            }

            /**
             * Obtiene el valor de la propiedad authby.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHBY() {
                return authby;
            }

            /**
             * Define el valor de la propiedad authby.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHBY(String value) {
                this.authby = value;
            }

            /**
             * Obtiene el valor de la propiedad ovdremarks.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOVDREMARKS() {
                return ovdremarks;
            }

            /**
             * Define el valor de la propiedad ovdremarks.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOVDREMARKS(String value) {
                this.ovdremarks = value;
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
     *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "checkerid",
        "makerid",
        "autstat",
        "eventno",
        "eventdt",
        "eventcd",
        "desc"
    })
    public static class EventDetails {

        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "AUTSTAT")
        protected String autstat;
        @XmlElement(name = "EVENTNO", required = true)
        protected BigDecimal eventno;
        @XmlElement(name = "EVENTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar eventdt;
        @XmlElement(name = "EVENTCD")
        protected String eventcd;
        @XmlElement(name = "DESC")
        protected String desc;

        /**
         * Obtiene el valor de la propiedad checkerid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKERID() {
            return checkerid;
        }

        /**
         * Define el valor de la propiedad checkerid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKERID(String value) {
            this.checkerid = value;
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
         * Obtiene el valor de la propiedad autstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTSTAT() {
            return autstat;
        }

        /**
         * Define el valor de la propiedad autstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTSTAT(String value) {
            this.autstat = value;
        }

        /**
         * Obtiene el valor de la propiedad eventno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTNO() {
            return eventno;
        }

        /**
         * Define el valor de la propiedad eventno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTNO(BigDecimal value) {
            this.eventno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEVENTDT() {
            return eventdt;
        }

        /**
         * Define el valor de la propiedad eventdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEVENTDT(XMLGregorianCalendar value) {
            this.eventdt = value;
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
     *         <element name="DOC_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_RECEIVED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "doccode",
        "doctype",
        "docdescr",
        "docreceived"
    })
    public static class GuaranteeDocs {

        @XmlElement(name = "DOC_CODE")
        protected String doccode;
        @XmlElement(name = "DOC_TYPE")
        protected String doctype;
        @XmlElement(name = "DOC_DESCR")
        protected String docdescr;
        @XmlElement(name = "DOC_RECEIVED")
        protected String docreceived;

        /**
         * Obtiene el valor de la propiedad doccode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCCODE() {
            return doccode;
        }

        /**
         * Define el valor de la propiedad doccode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCCODE(String value) {
            this.doccode = value;
        }

        /**
         * Obtiene el valor de la propiedad doctype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCTYPE() {
            return doctype;
        }

        /**
         * Define el valor de la propiedad doctype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCTYPE(String value) {
            this.doctype = value;
        }

        /**
         * Obtiene el valor de la propiedad docdescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCDESCR() {
            return docdescr;
        }

        /**
         * Define el valor de la propiedad docdescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCDESCR(String value) {
            this.docdescr = value;
        }

        /**
         * Obtiene el valor de la propiedad docreceived.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCRECEIVED() {
            return docreceived;
        }

        /**
         * Define el valor de la propiedad docreceived.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCRECEIVED(String value) {
            this.docreceived = value;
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
     *         <element name="EVNTCDMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LATEVENSEQNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="CONREFNOMSG" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SWIFTTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NAMEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RECEIVERMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TESTSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIUMMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Msv-Main" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="REMARKSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LATVERNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="REJECTREASONMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHSTATMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REFERENCENOMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SENDERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SWIFTMSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHECKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="LANGMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTRAILERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Msv" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="RUNNINGNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "evntcdmsg",
        "latevenseqnomsg",
        "conrefnomsg",
        "messageDetails",
        "msvMain"
    })
    public static class Message {

        @XmlElement(name = "EVNTCDMSG")
        protected String evntcdmsg;
        @XmlElement(name = "LATEVENSEQNOMSG", required = true)
        protected BigDecimal latevenseqnomsg;
        @XmlElement(name = "CONREFNOMSG", required = true)
        protected String conrefnomsg;
        @XmlElement(name = "Message-Details")
        protected List<GuaranteeClaimSimFullType.Message.MessageDetails> messageDetails;
        @XmlElement(name = "Msv-Main")
        protected GuaranteeClaimSimFullType.Message.MsvMain msvMain;

        /**
         * Obtiene el valor de la propiedad evntcdmsg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTCDMSG() {
            return evntcdmsg;
        }

        /**
         * Define el valor de la propiedad evntcdmsg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTCDMSG(String value) {
            this.evntcdmsg = value;
        }

        /**
         * Obtiene el valor de la propiedad latevenseqnomsg.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLATEVENSEQNOMSG() {
            return latevenseqnomsg;
        }

        /**
         * Define el valor de la propiedad latevenseqnomsg.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLATEVENSEQNOMSG(BigDecimal value) {
            this.latevenseqnomsg = value;
        }

        /**
         * Obtiene el valor de la propiedad conrefnomsg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONREFNOMSG() {
            return conrefnomsg;
        }

        /**
         * Define el valor de la propiedad conrefnomsg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONREFNOMSG(String value) {
            this.conrefnomsg = value;
        }

        /**
         * Gets the value of the messageDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the messageDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMessageDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteeClaimSimFullType.Message.MessageDetails }
         * 
         * 
         * @return
         *     The value of the messageDetails property.
         */
        public List<GuaranteeClaimSimFullType.Message.MessageDetails> getMessageDetails() {
            if (messageDetails == null) {
                messageDetails = new ArrayList<>();
            }
            return this.messageDetails;
        }

        /**
         * Obtiene el valor de la propiedad msvMain.
         * 
         * @return
         *     possible object is
         *     {@link GuaranteeClaimSimFullType.Message.MsvMain }
         *     
         */
        public GuaranteeClaimSimFullType.Message.MsvMain getMsvMain() {
            return msvMain;
        }

        /**
         * Define el valor de la propiedad msvMain.
         * 
         * @param value
         *     allowed object is
         *     {@link GuaranteeClaimSimFullType.Message.MsvMain }
         *     
         */
        public void setMsvMain(GuaranteeClaimSimFullType.Message.MsvMain value) {
            this.msvMain = value;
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
         *         <element name="SWIFTTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NAMEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RECEIVERMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TESTSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIUMMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "swifttypemsgd",
            "namemsgd",
            "msgstatusmsgd",
            "mediamsgd",
            "receivermsgd",
            "dcnmsgd",
            "authstatusmsgd",
            "teststatmsgd",
            "mediummsgd",
            "message"
        })
        public static class MessageDetails {

            @XmlElement(name = "SWIFTTYPEMSGD")
            protected String swifttypemsgd;
            @XmlElement(name = "NAMEMSGD")
            protected String namemsgd;
            @XmlElement(name = "MSGSTATUSMSGD")
            protected String msgstatusmsgd;
            @XmlElement(name = "MEDIAMSGD")
            protected String mediamsgd;
            @XmlElement(name = "RECEIVERMSGD")
            protected String receivermsgd;
            @XmlElement(name = "DCNMSGD")
            protected String dcnmsgd;
            @XmlElement(name = "AUTHSTATUSMSGD")
            protected String authstatusmsgd;
            @XmlElement(name = "TESTSTATMSGD")
            protected String teststatmsgd;
            @XmlElement(name = "MEDIUMMSGD")
            protected String mediummsgd;
            @XmlElement(name = "MESSAGE")
            protected String message;

            /**
             * Obtiene el valor de la propiedad swifttypemsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSWIFTTYPEMSGD() {
                return swifttypemsgd;
            }

            /**
             * Define el valor de la propiedad swifttypemsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSWIFTTYPEMSGD(String value) {
                this.swifttypemsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad namemsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNAMEMSGD() {
                return namemsgd;
            }

            /**
             * Define el valor de la propiedad namemsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNAMEMSGD(String value) {
                this.namemsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad msgstatusmsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMSGSTATUSMSGD() {
                return msgstatusmsgd;
            }

            /**
             * Define el valor de la propiedad msgstatusmsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMSGSTATUSMSGD(String value) {
                this.msgstatusmsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad mediamsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDIAMSGD() {
                return mediamsgd;
            }

            /**
             * Define el valor de la propiedad mediamsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDIAMSGD(String value) {
                this.mediamsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad receivermsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRECEIVERMSGD() {
                return receivermsgd;
            }

            /**
             * Define el valor de la propiedad receivermsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRECEIVERMSGD(String value) {
                this.receivermsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad dcnmsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDCNMSGD() {
                return dcnmsgd;
            }

            /**
             * Define el valor de la propiedad dcnmsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDCNMSGD(String value) {
                this.dcnmsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad authstatusmsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHSTATUSMSGD() {
                return authstatusmsgd;
            }

            /**
             * Define el valor de la propiedad authstatusmsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHSTATUSMSGD(String value) {
                this.authstatusmsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad teststatmsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTESTSTATMSGD() {
                return teststatmsgd;
            }

            /**
             * Define el valor de la propiedad teststatmsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTESTSTATMSGD(String value) {
                this.teststatmsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad mediummsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDIUMMSGD() {
                return mediummsgd;
            }

            /**
             * Define el valor de la propiedad mediummsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDIUMMSGD(String value) {
                this.mediummsgd = value;
            }

            /**
             * Obtiene el valor de la propiedad message.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMESSAGE() {
                return message;
            }

            /**
             * Define el valor de la propiedad message.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMESSAGE(String value) {
                this.message = value;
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
         *         <element name="REMARKSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LATVERNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="REJECTREASONMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHSTATMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REFERENCENOMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SENDERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SWIFTMSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHECKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="LANGMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTRAILERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Msv" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="RUNNINGNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "remarksmsv",
            "nodemsv",
            "latvernomsv",
            "rejectreasonmsv",
            "authstatmsv",
            "makerdtmsv",
            "referencenomsv",
            "sendermsv",
            "mediamsv",
            "swiftmsgtypemsv",
            "makeridmsv",
            "checkeridmsv",
            "checkerdtmsv",
            "dcnmsv",
            "langmsv",
            "msgtypemsv",
            "msgtrailermsv",
            "msv"
        })
        public static class MsvMain {

            @XmlElement(name = "REMARKSMSV")
            protected String remarksmsv;
            @XmlElement(name = "NODEMSV")
            protected String nodemsv;
            @XmlElement(name = "LATVERNOMSV")
            protected BigDecimal latvernomsv;
            @XmlElement(name = "REJECTREASONMSV")
            protected String rejectreasonmsv;
            @XmlElement(name = "AUTHSTATMSV")
            protected String authstatmsv;
            @XmlElement(name = "MAKERDTMSV")
            protected String makerdtmsv;
            @XmlElement(name = "REFERENCENOMSV")
            protected String referencenomsv;
            @XmlElement(name = "SENDERMSV")
            protected String sendermsv;
            @XmlElement(name = "MEDIAMSV")
            protected String mediamsv;
            @XmlElement(name = "SWIFTMSGTYPEMSV")
            protected String swiftmsgtypemsv;
            @XmlElement(name = "MAKERIDMSV")
            protected String makeridmsv;
            @XmlElement(name = "CHECKERIDMSV")
            protected String checkeridmsv;
            @XmlElement(name = "CHECKERDTMSV")
            protected String checkerdtmsv;
            @XmlElement(name = "DCNMSV", required = true)
            protected String dcnmsv;
            @XmlElement(name = "LANGMSV")
            protected String langmsv;
            @XmlElement(name = "MSGTYPEMSV")
            protected String msgtypemsv;
            @XmlElement(name = "MSGTRAILERMSV")
            protected String msgtrailermsv;
            @XmlElement(name = "Msv")
            protected List<GuaranteeClaimSimFullType.Message.MsvMain.Msv> msv;

            /**
             * Obtiene el valor de la propiedad remarksmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREMARKSMSV() {
                return remarksmsv;
            }

            /**
             * Define el valor de la propiedad remarksmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREMARKSMSV(String value) {
                this.remarksmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad nodemsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNODEMSV() {
                return nodemsv;
            }

            /**
             * Define el valor de la propiedad nodemsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNODEMSV(String value) {
                this.nodemsv = value;
            }

            /**
             * Obtiene el valor de la propiedad latvernomsv.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLATVERNOMSV() {
                return latvernomsv;
            }

            /**
             * Define el valor de la propiedad latvernomsv.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLATVERNOMSV(BigDecimal value) {
                this.latvernomsv = value;
            }

            /**
             * Obtiene el valor de la propiedad rejectreasonmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREJECTREASONMSV() {
                return rejectreasonmsv;
            }

            /**
             * Define el valor de la propiedad rejectreasonmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREJECTREASONMSV(String value) {
                this.rejectreasonmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad authstatmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHSTATMSV() {
                return authstatmsv;
            }

            /**
             * Define el valor de la propiedad authstatmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHSTATMSV(String value) {
                this.authstatmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad makerdtmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMAKERDTMSV() {
                return makerdtmsv;
            }

            /**
             * Define el valor de la propiedad makerdtmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMAKERDTMSV(String value) {
                this.makerdtmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad referencenomsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREFERENCENOMSV() {
                return referencenomsv;
            }

            /**
             * Define el valor de la propiedad referencenomsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREFERENCENOMSV(String value) {
                this.referencenomsv = value;
            }

            /**
             * Obtiene el valor de la propiedad sendermsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSENDERMSV() {
                return sendermsv;
            }

            /**
             * Define el valor de la propiedad sendermsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSENDERMSV(String value) {
                this.sendermsv = value;
            }

            /**
             * Obtiene el valor de la propiedad mediamsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDIAMSV() {
                return mediamsv;
            }

            /**
             * Define el valor de la propiedad mediamsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDIAMSV(String value) {
                this.mediamsv = value;
            }

            /**
             * Obtiene el valor de la propiedad swiftmsgtypemsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSWIFTMSGTYPEMSV() {
                return swiftmsgtypemsv;
            }

            /**
             * Define el valor de la propiedad swiftmsgtypemsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSWIFTMSGTYPEMSV(String value) {
                this.swiftmsgtypemsv = value;
            }

            /**
             * Obtiene el valor de la propiedad makeridmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMAKERIDMSV() {
                return makeridmsv;
            }

            /**
             * Define el valor de la propiedad makeridmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMAKERIDMSV(String value) {
                this.makeridmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad checkeridmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHECKERIDMSV() {
                return checkeridmsv;
            }

            /**
             * Define el valor de la propiedad checkeridmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHECKERIDMSV(String value) {
                this.checkeridmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad checkerdtmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHECKERDTMSV() {
                return checkerdtmsv;
            }

            /**
             * Define el valor de la propiedad checkerdtmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHECKERDTMSV(String value) {
                this.checkerdtmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad dcnmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDCNMSV() {
                return dcnmsv;
            }

            /**
             * Define el valor de la propiedad dcnmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDCNMSV(String value) {
                this.dcnmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad langmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLANGMSV() {
                return langmsv;
            }

            /**
             * Define el valor de la propiedad langmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLANGMSV(String value) {
                this.langmsv = value;
            }

            /**
             * Obtiene el valor de la propiedad msgtypemsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMSGTYPEMSV() {
                return msgtypemsv;
            }

            /**
             * Define el valor de la propiedad msgtypemsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMSGTYPEMSV(String value) {
                this.msgtypemsv = value;
            }

            /**
             * Obtiene el valor de la propiedad msgtrailermsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMSGTRAILERMSV() {
                return msgtrailermsv;
            }

            /**
             * Define el valor de la propiedad msgtrailermsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMSGTRAILERMSV(String value) {
                this.msgtrailermsv = value;
            }

            /**
             * Gets the value of the msv property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the msv property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getMsv().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link GuaranteeClaimSimFullType.Message.MsvMain.Msv }
             * 
             * 
             * @return
             *     The value of the msv property.
             */
            public List<GuaranteeClaimSimFullType.Message.MsvMain.Msv> getMsv() {
                if (msv == null) {
                    msv = new ArrayList<>();
                }
                return this.msv;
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
             *         <element name="RUNNINGNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "runningno",
                "message",
                "dcn"
            })
            public static class Msv {

                @XmlElement(name = "RUNNINGNO")
                protected BigDecimal runningno;
                @XmlElement(name = "MESSAGE")
                protected String message;
                @XmlElement(name = "DCN")
                protected String dcn;

                /**
                 * Obtiene el valor de la propiedad runningno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getRUNNINGNO() {
                    return runningno;
                }

                /**
                 * Define el valor de la propiedad runningno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setRUNNINGNO(BigDecimal value) {
                    this.runningno = value;
                }

                /**
                 * Obtiene el valor de la propiedad message.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMESSAGE() {
                    return message;
                }

                /**
                 * Define el valor de la propiedad message.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMESSAGE(String value) {
                    this.message = value;
                }

                /**
                 * Obtiene el valor de la propiedad dcn.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDCN() {
                    return dcn;
                }

                /**
                 * Define el valor de la propiedad dcn.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDCN(String value) {
                    this.dcn = value;
                }

            }

        }

    }

}
