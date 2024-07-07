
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
 * <p>Clase Java para GuaranteeClaimPmntSim-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeClaimPmntSim-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLAIMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OUTSTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CPTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="CLMEXPDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUACLMDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STTL_ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Summary" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTERPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLAIMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BENEFICIARY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Payment" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CLAIM_PAYMENT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CLAIM_PAYMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLAIM_PAYMENT_REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_CLAIM_STLMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDCOLLAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OFCL_REQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EVENTCOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="LATESTESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRCRND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                             <element name="OVDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AYTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="CONREFNOMSG" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LATESNNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="LATVERNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVENTCDMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RECEIVERMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SWIFTMSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NAMEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TESTINGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="MAKERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHSTATUSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHECKERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LATESTVERMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="REMARKSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REJECTREASONMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="REFERENCENOMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SENDERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SWIFTMSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTRAILERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LANGMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Msv" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MESSAGEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RUNNINGNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Bcpref" type="{http://fcubs.ofss.com/service/OBTFLCService}Bcctrprf-Full-Type" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Full-Type" minOccurs="0"/>
 *         <element name="Split" type="{http://fcubs.ofss.com/service/OBTFLCService}TFSplitDtls-Full-Type" minOccurs="0"/>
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
@XmlType(name = "GuaranteeClaimPmntSim-Full-Type", propOrder = {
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
    "cptyname",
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
    "clmexpdate",
    "guaclmdate",
    "setacbrn",
    "sttlaccccy",
    "setlacc",
    "chgsdrbrn",
    "chgsdrccy",
    "chgsdracc",
    "ancmsg",
    "ancmsgfunction",
    "txnstat",
    "advices",
    "summary",
    "payment",
    "eventDetails",
    "contractAcentry",
    "message",
    "settlements",
    "charges",
    "taxes",
    "remarksMain",
    "bcpref",
    "collateralDetails",
    "split",
    "instruction"
})
public class GuaranteeClaimPmntSimFullType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "CLAIM_SEQNO", required = true)
    protected BigDecimal claimseqno;
    @XmlElement(name = "CLAIMDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimdt;
    @XmlElement(name = "CLAIMAMT")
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
    @XmlElement(name = "CPTY_NAME")
    protected String cptyname;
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
    @XmlElement(name = "CLMEXPDATE")
    protected String clmexpdate;
    @XmlElement(name = "GUACLMDATE")
    protected String guaclmdate;
    @XmlElement(name = "SETACBRN")
    protected String setacbrn;
    @XmlElement(name = "STTL_ACC_CCY")
    protected String sttlaccccy;
    @XmlElement(name = "SETLACC")
    protected String setlacc;
    @XmlElement(name = "CHGS_DR_BRN")
    protected String chgsdrbrn;
    @XmlElement(name = "CHGS_DR_CCY")
    protected String chgsdrccy;
    @XmlElement(name = "CHGS_DR_ACC")
    protected String chgsdracc;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "Advices")
    protected List<GuaranteeClaimPmntSimFullType.Advices> advices;
    @XmlElement(name = "Summary")
    protected GuaranteeClaimPmntSimFullType.Summary summary;
    @XmlElement(name = "Payment")
    protected GuaranteeClaimPmntSimFullType.Payment payment;
    @XmlElement(name = "Event-Details")
    protected List<GuaranteeClaimPmntSimFullType.EventDetails> eventDetails;
    @XmlElement(name = "Contract-Acentry")
    protected GuaranteeClaimPmntSimFullType.ContractAcentry contractAcentry;
    @XmlElement(name = "Message")
    protected GuaranteeClaimPmntSimFullType.Message message;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsFullType settlements;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsFullType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsFullType remarksMain;
    @XmlElement(name = "Bcpref")
    protected BcctrprfFullType bcpref;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlFullType collateralDetails;
    @XmlElement(name = "Split")
    protected TFSplitDtlsFullType split;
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
     * Obtiene el valor de la propiedad cptyname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYNAME() {
        return cptyname;
    }

    /**
     * Define el valor de la propiedad cptyname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYNAME(String value) {
        this.cptyname = value;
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
     * Obtiene el valor de la propiedad clmexpdate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLMEXPDATE() {
        return clmexpdate;
    }

    /**
     * Define el valor de la propiedad clmexpdate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLMEXPDATE(String value) {
        this.clmexpdate = value;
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
     * {@link GuaranteeClaimPmntSimFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<GuaranteeClaimPmntSimFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Obtiene el valor de la propiedad summary.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimPmntSimFullType.Summary }
     *     
     */
    public GuaranteeClaimPmntSimFullType.Summary getSummary() {
        return summary;
    }

    /**
     * Define el valor de la propiedad summary.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimFullType.Summary }
     *     
     */
    public void setSummary(GuaranteeClaimPmntSimFullType.Summary value) {
        this.summary = value;
    }

    /**
     * Obtiene el valor de la propiedad payment.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimPmntSimFullType.Payment }
     *     
     */
    public GuaranteeClaimPmntSimFullType.Payment getPayment() {
        return payment;
    }

    /**
     * Define el valor de la propiedad payment.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimFullType.Payment }
     *     
     */
    public void setPayment(GuaranteeClaimPmntSimFullType.Payment value) {
        this.payment = value;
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
     * {@link GuaranteeClaimPmntSimFullType.EventDetails }
     * 
     * 
     * @return
     *     The value of the eventDetails property.
     */
    public List<GuaranteeClaimPmntSimFullType.EventDetails> getEventDetails() {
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
     *     {@link GuaranteeClaimPmntSimFullType.ContractAcentry }
     *     
     */
    public GuaranteeClaimPmntSimFullType.ContractAcentry getContractAcentry() {
        return contractAcentry;
    }

    /**
     * Define el valor de la propiedad contractAcentry.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimFullType.ContractAcentry }
     *     
     */
    public void setContractAcentry(GuaranteeClaimPmntSimFullType.ContractAcentry value) {
        this.contractAcentry = value;
    }

    /**
     * Obtiene el valor de la propiedad message.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimPmntSimFullType.Message }
     *     
     */
    public GuaranteeClaimPmntSimFullType.Message getMessage() {
        return message;
    }

    /**
     * Define el valor de la propiedad message.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimFullType.Message }
     *     
     */
    public void setMessage(GuaranteeClaimPmntSimFullType.Message value) {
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
        protected List<GuaranteeClaimPmntSimFullType.Advices.Ffts> ffts;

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
         * {@link GuaranteeClaimPmntSimFullType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<GuaranteeClaimPmntSimFullType.Advices.Ffts> getFfts() {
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
     *         <element name="LATESTESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRCRND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
     *                   <element name="OVDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AYTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "latestesn",
        "event",
        "accountAcentry",
        "override"
    })
    public static class ContractAcentry {

        @XmlElement(name = "CONREFNO", required = true)
        protected String conrefno;
        @XmlElement(name = "LATESTESN", required = true)
        protected BigDecimal latestesn;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "Account-Acentry")
        protected List<GuaranteeClaimPmntSimFullType.ContractAcentry.AccountAcentry> accountAcentry;
        @XmlElement(name = "Override")
        protected List<GuaranteeClaimPmntSimFullType.ContractAcentry.Override> override;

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
         * Obtiene el valor de la propiedad latestesn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLATESTESN() {
            return latestesn;
        }

        /**
         * Define el valor de la propiedad latestesn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLATESTESN(BigDecimal value) {
            this.latestesn = value;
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
         * {@link GuaranteeClaimPmntSimFullType.ContractAcentry.AccountAcentry }
         * 
         * 
         * @return
         *     The value of the accountAcentry property.
         */
        public List<GuaranteeClaimPmntSimFullType.ContractAcentry.AccountAcentry> getAccountAcentry() {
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
         * {@link GuaranteeClaimPmntSimFullType.ContractAcentry.Override }
         * 
         * 
         * @return
         *     The value of the override property.
         */
        public List<GuaranteeClaimPmntSimFullType.ContractAcentry.Override> getOverride() {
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
         *         <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRCRND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "lcyamt",
            "trndt",
            "valdt",
            "event",
            "acbrn",
            "acno",
            "acccy",
            "drcrnd",
            "trncd",
            "amttag",
            "fcyamt",
            "exrate"
        })
        public static class AccountAcentry {

            @XmlElement(name = "LCYAMT")
            protected BigDecimal lcyamt;
            @XmlElement(name = "TRNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trndt;
            @XmlElement(name = "VALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valdt;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "ACBRN")
            protected String acbrn;
            @XmlElement(name = "ACNO")
            protected String acno;
            @XmlElement(name = "ACCCY")
            protected String acccy;
            @XmlElement(name = "DRCRND")
            protected String drcrnd;
            @XmlElement(name = "TRNCD")
            protected String trncd;
            @XmlElement(name = "AMTTAG")
            protected String amttag;
            @XmlElement(name = "FCYAMT")
            protected BigDecimal fcyamt;
            @XmlElement(name = "EXRATE")
            protected BigDecimal exrate;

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
             * Obtiene el valor de la propiedad drcrnd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRCRND() {
                return drcrnd;
            }

            /**
             * Define el valor de la propiedad drcrnd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRCRND(String value) {
                this.drcrnd = value;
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
         *         <element name="OVDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AYTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "ovdseqno",
            "authby",
            "aythdtstamp",
            "ovdremarks",
            "ovdstatus"
        })
        public static class Override {

            @XmlElement(name = "OVDSEQNO")
            protected BigDecimal ovdseqno;
            @XmlElement(name = "AUTHBY")
            protected String authby;
            @XmlElement(name = "AYTHDTSTAMP")
            protected String aythdtstamp;
            @XmlElement(name = "OVDREMARKS")
            protected String ovdremarks;
            @XmlElement(name = "OVDSTATUS")
            protected String ovdstatus;

            /**
             * Obtiene el valor de la propiedad ovdseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getOVDSEQNO() {
                return ovdseqno;
            }

            /**
             * Define el valor de la propiedad ovdseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setOVDSEQNO(BigDecimal value) {
                this.ovdseqno = value;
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
             * Obtiene el valor de la propiedad aythdtstamp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAYTHDTSTAMP() {
                return aythdtstamp;
            }

            /**
             * Define el valor de la propiedad aythdtstamp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAYTHDTSTAMP(String value) {
                this.aythdtstamp = value;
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
     *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EVENTCOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "makerid",
        "checkerid",
        "eventno",
        "eventdt",
        "eventcod",
        "authstatus"
    })
    public static class EventDetails {

        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "EVENTNO", required = true)
        protected BigDecimal eventno;
        @XmlElement(name = "EVENTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar eventdt;
        @XmlElement(name = "EVENTCOD")
        protected String eventcod;
        @XmlElement(name = "AUTHSTATUS")
        protected String authstatus;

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
         * Obtiene el valor de la propiedad eventcod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCOD() {
            return eventcod;
        }

        /**
         * Define el valor de la propiedad eventcod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCOD(String value) {
            this.eventcod = value;
        }

        /**
         * Obtiene el valor de la propiedad authstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTHSTATUS() {
            return authstatus;
        }

        /**
         * Define el valor de la propiedad authstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTHSTATUS(String value) {
            this.authstatus = value;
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
     *         <element name="CONREFNOMSG" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LATESNNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="LATVERNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVENTCDMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RECEIVERMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SWIFTMSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NAMEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TESTINGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="MAKERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHSTATUSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHECKERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LATESTVERMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="REMARKSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REJECTREASONMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="REFERENCENOMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SENDERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SWIFTMSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTRAILERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LANGMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Msv" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MESSAGEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RUNNINGNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "conrefnomsg",
        "latesnnomsg",
        "latvernomsg",
        "eventcdmsg",
        "messageDetails",
        "msvMain"
    })
    public static class Message {

        @XmlElement(name = "CONREFNOMSG", required = true)
        protected String conrefnomsg;
        @XmlElement(name = "LATESNNOMSG", required = true)
        protected BigDecimal latesnnomsg;
        @XmlElement(name = "LATVERNOMSG")
        protected BigDecimal latvernomsg;
        @XmlElement(name = "EVENTCDMSG")
        protected String eventcdmsg;
        @XmlElement(name = "Message-Details")
        protected List<GuaranteeClaimPmntSimFullType.Message.MessageDetails> messageDetails;
        @XmlElement(name = "Msv-Main")
        protected GuaranteeClaimPmntSimFullType.Message.MsvMain msvMain;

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
         * Obtiene el valor de la propiedad latesnnomsg.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLATESNNOMSG() {
            return latesnnomsg;
        }

        /**
         * Define el valor de la propiedad latesnnomsg.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLATESNNOMSG(BigDecimal value) {
            this.latesnnomsg = value;
        }

        /**
         * Obtiene el valor de la propiedad latvernomsg.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLATVERNOMSG() {
            return latvernomsg;
        }

        /**
         * Define el valor de la propiedad latvernomsg.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLATVERNOMSG(BigDecimal value) {
            this.latvernomsg = value;
        }

        /**
         * Obtiene el valor de la propiedad eventcdmsg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCDMSG() {
            return eventcdmsg;
        }

        /**
         * Define el valor de la propiedad eventcdmsg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCDMSG(String value) {
            this.eventcdmsg = value;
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
         * {@link GuaranteeClaimPmntSimFullType.Message.MessageDetails }
         * 
         * 
         * @return
         *     The value of the messageDetails property.
         */
        public List<GuaranteeClaimPmntSimFullType.Message.MessageDetails> getMessageDetails() {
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
         *     {@link GuaranteeClaimPmntSimFullType.Message.MsvMain }
         *     
         */
        public GuaranteeClaimPmntSimFullType.Message.MsvMain getMsvMain() {
            return msvMain;
        }

        /**
         * Define el valor de la propiedad msvMain.
         * 
         * @param value
         *     allowed object is
         *     {@link GuaranteeClaimPmntSimFullType.Message.MsvMain }
         *     
         */
        public void setMsvMain(GuaranteeClaimPmntSimFullType.Message.MsvMain value) {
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
         *         <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RECEIVERMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SWIFTMSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NAMEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TESTINGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "dcnmsgd",
            "msgtypemsgd",
            "receivermsgd",
            "swiftmsgtypemsgd",
            "namemsgd",
            "msgstatusmsgd",
            "authstatmsgd",
            "mediamsgd",
            "testingstatusmsgd",
            "message"
        })
        public static class MessageDetails {

            @XmlElement(name = "DCNMSGD")
            protected String dcnmsgd;
            @XmlElement(name = "MSGTYPEMSGD")
            protected String msgtypemsgd;
            @XmlElement(name = "RECEIVERMSGD")
            protected String receivermsgd;
            @XmlElement(name = "SWIFTMSGTYPEMSGD")
            protected String swiftmsgtypemsgd;
            @XmlElement(name = "NAMEMSGD")
            protected String namemsgd;
            @XmlElement(name = "MSGSTATUSMSGD")
            protected String msgstatusmsgd;
            @XmlElement(name = "AUTHSTATMSGD")
            protected String authstatmsgd;
            @XmlElement(name = "MEDIAMSGD")
            protected String mediamsgd;
            @XmlElement(name = "TESTINGSTATUSMSGD")
            protected String testingstatusmsgd;
            @XmlElement(name = "MESSAGE")
            protected String message;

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
             * Obtiene el valor de la propiedad msgtypemsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMSGTYPEMSGD() {
                return msgtypemsgd;
            }

            /**
             * Define el valor de la propiedad msgtypemsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMSGTYPEMSGD(String value) {
                this.msgtypemsgd = value;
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
             * Obtiene el valor de la propiedad swiftmsgtypemsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSWIFTMSGTYPEMSGD() {
                return swiftmsgtypemsgd;
            }

            /**
             * Define el valor de la propiedad swiftmsgtypemsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSWIFTMSGTYPEMSGD(String value) {
                this.swiftmsgtypemsgd = value;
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
             * Obtiene el valor de la propiedad authstatmsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHSTATMSGD() {
                return authstatmsgd;
            }

            /**
             * Define el valor de la propiedad authstatmsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHSTATMSGD(String value) {
                this.authstatmsgd = value;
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
             * Obtiene el valor de la propiedad testingstatusmsgd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTESTINGSTATUSMSGD() {
                return testingstatusmsgd;
            }

            /**
             * Define el valor de la propiedad testingstatusmsgd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTESTINGSTATUSMSGD(String value) {
                this.testingstatusmsgd = value;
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
         *         <element name="MAKERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHSTATUSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHECKERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LATESTVERMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="REMARKSMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REJECTREASONMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="REFERENCENOMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SENDERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SWIFTMSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTRAILERMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LANGMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTYPEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Msv" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MESSAGEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RUNNINGNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "makermsv",
            "makerdtmsv",
            "authstatusmsv",
            "checkerdtmsv",
            "checkermsv",
            "latestvermsv",
            "remarksmsv",
            "rejectreasonmsv",
            "dcnmsv",
            "referencenomsv",
            "sendermsv",
            "mediamsv",
            "swiftmsgtypemsv",
            "nodemsv",
            "msgtrailermsv",
            "langmsv",
            "msgtypemsv",
            "msv"
        })
        public static class MsvMain {

            @XmlElement(name = "MAKERMSV")
            protected String makermsv;
            @XmlElement(name = "MAKERDTMSV")
            protected String makerdtmsv;
            @XmlElement(name = "AUTHSTATUSMSV")
            protected String authstatusmsv;
            @XmlElement(name = "CHECKERDTMSV")
            protected String checkerdtmsv;
            @XmlElement(name = "CHECKERMSV")
            protected String checkermsv;
            @XmlElement(name = "LATESTVERMSV")
            protected BigDecimal latestvermsv;
            @XmlElement(name = "REMARKSMSV")
            protected String remarksmsv;
            @XmlElement(name = "REJECTREASONMSV")
            protected String rejectreasonmsv;
            @XmlElement(name = "DCNMSV", required = true)
            protected String dcnmsv;
            @XmlElement(name = "REFERENCENOMSV")
            protected String referencenomsv;
            @XmlElement(name = "SENDERMSV")
            protected String sendermsv;
            @XmlElement(name = "MEDIAMSV")
            protected String mediamsv;
            @XmlElement(name = "SWIFTMSGTYPEMSV")
            protected String swiftmsgtypemsv;
            @XmlElement(name = "NODEMSV")
            protected String nodemsv;
            @XmlElement(name = "MSGTRAILERMSV")
            protected String msgtrailermsv;
            @XmlElement(name = "LANGMSV")
            protected String langmsv;
            @XmlElement(name = "MSGTYPEMSV")
            protected String msgtypemsv;
            @XmlElement(name = "Msv")
            protected List<GuaranteeClaimPmntSimFullType.Message.MsvMain.Msv> msv;

            /**
             * Obtiene el valor de la propiedad makermsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMAKERMSV() {
                return makermsv;
            }

            /**
             * Define el valor de la propiedad makermsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMAKERMSV(String value) {
                this.makermsv = value;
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
             * Obtiene el valor de la propiedad authstatusmsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHSTATUSMSV() {
                return authstatusmsv;
            }

            /**
             * Define el valor de la propiedad authstatusmsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHSTATUSMSV(String value) {
                this.authstatusmsv = value;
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
             * Obtiene el valor de la propiedad checkermsv.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHECKERMSV() {
                return checkermsv;
            }

            /**
             * Define el valor de la propiedad checkermsv.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHECKERMSV(String value) {
                this.checkermsv = value;
            }

            /**
             * Obtiene el valor de la propiedad latestvermsv.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLATESTVERMSV() {
                return latestvermsv;
            }

            /**
             * Define el valor de la propiedad latestvermsv.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLATESTVERMSV(BigDecimal value) {
                this.latestvermsv = value;
            }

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
             * {@link GuaranteeClaimPmntSimFullType.Message.MsvMain.Msv }
             * 
             * 
             * @return
             *     The value of the msv property.
             */
            public List<GuaranteeClaimPmntSimFullType.Message.MsvMain.Msv> getMsv() {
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
             *         <element name="DCNMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MESSAGEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RUNNINGNOMSV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "dcnmsv",
                "messagemsv",
                "runningnomsv"
            })
            public static class Msv {

                @XmlElement(name = "DCNMSV")
                protected String dcnmsv;
                @XmlElement(name = "MESSAGEMSV")
                protected String messagemsv;
                @XmlElement(name = "RUNNINGNOMSV")
                protected BigDecimal runningnomsv;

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
                 * Obtiene el valor de la propiedad messagemsv.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMESSAGEMSV() {
                    return messagemsv;
                }

                /**
                 * Define el valor de la propiedad messagemsv.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMESSAGEMSV(String value) {
                    this.messagemsv = value;
                }

                /**
                 * Obtiene el valor de la propiedad runningnomsv.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getRUNNINGNOMSV() {
                    return runningnomsv;
                }

                /**
                 * Define el valor de la propiedad runningnomsv.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setRUNNINGNOMSV(BigDecimal value) {
                    this.runningnomsv = value;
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
     *         <element name="CLAIM_PAYMENT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CLAIM_PAYMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLAIM_PAYMENT_REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_CLAIM_STLMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDCOLLAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OFCL_REQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "claimpaymentamount",
        "claimpaymentdate",
        "claimpaymentremarks",
        "loanclaimstlmnt",
        "liqdcollat",
        "ofclreqstat",
        "extcharge",
        "settleamt"
    })
    public static class Payment {

        @XmlElement(name = "CLAIM_PAYMENT_AMOUNT")
        protected BigDecimal claimpaymentamount;
        @XmlElement(name = "CLAIM_PAYMENT_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar claimpaymentdate;
        @XmlElement(name = "CLAIM_PAYMENT_REMARKS")
        protected String claimpaymentremarks;
        @XmlElement(name = "LOAN_CLAIM_STLMNT")
        protected String loanclaimstlmnt;
        @XmlElement(name = "LIQDCOLLAT")
        protected String liqdcollat;
        @XmlElement(name = "OFCL_REQSTAT")
        protected String ofclreqstat;
        @XmlElement(name = "EXT_CHARGE")
        protected String extcharge;
        @XmlElement(name = "SETTLEAMT")
        protected String settleamt;

        /**
         * Obtiene el valor de la propiedad claimpaymentamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCLAIMPAYMENTAMOUNT() {
            return claimpaymentamount;
        }

        /**
         * Define el valor de la propiedad claimpaymentamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCLAIMPAYMENTAMOUNT(BigDecimal value) {
            this.claimpaymentamount = value;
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
         * Obtiene el valor de la propiedad claimpaymentremarks.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLAIMPAYMENTREMARKS() {
            return claimpaymentremarks;
        }

        /**
         * Define el valor de la propiedad claimpaymentremarks.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLAIMPAYMENTREMARKS(String value) {
            this.claimpaymentremarks = value;
        }

        /**
         * Obtiene el valor de la propiedad loanclaimstlmnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANCLAIMSTLMNT() {
            return loanclaimstlmnt;
        }

        /**
         * Define el valor de la propiedad loanclaimstlmnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANCLAIMSTLMNT(String value) {
            this.loanclaimstlmnt = value;
        }

        /**
         * Obtiene el valor de la propiedad liqdcollat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQDCOLLAT() {
            return liqdcollat;
        }

        /**
         * Define el valor de la propiedad liqdcollat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQDCOLLAT(String value) {
            this.liqdcollat = value;
        }

        /**
         * Obtiene el valor de la propiedad ofclreqstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOFCLREQSTAT() {
            return ofclreqstat;
        }

        /**
         * Define el valor de la propiedad ofclreqstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOFCLREQSTAT(String value) {
            this.ofclreqstat = value;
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
         * Obtiene el valor de la propiedad settleamt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEAMT() {
            return settleamt;
        }

        /**
         * Define el valor de la propiedad settleamt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEAMT(String value) {
            this.settleamt = value;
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
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTERPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLAIMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BENEFICIARY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "authstat",
        "contstat",
        "conrefno",
        "userrefno",
        "esn",
        "prcd",
        "branch",
        "counterparty",
        "contccy",
        "contamt",
        "issdt",
        "expdt",
        "claimdt",
        "claimamt",
        "beneficiary",
        "claimseqno"
    })
    public static class Summary {

        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "CONTSTAT")
        protected String contstat;
        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "USERREFNO")
        protected String userrefno;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "PRCD")
        protected String prcd;
        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "COUNTERPARTY")
        protected String counterparty;
        @XmlElement(name = "CONTCCY")
        protected String contccy;
        @XmlElement(name = "CONTAMT")
        protected BigDecimal contamt;
        @XmlElement(name = "ISSDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar issdt;
        @XmlElement(name = "EXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expdt;
        @XmlElement(name = "CLAIMDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar claimdt;
        @XmlElement(name = "CLAIMAMT")
        protected BigDecimal claimamt;
        @XmlElement(name = "BENEFICIARY")
        protected String beneficiary;
        @XmlElement(name = "CLAIM_SEQNO")
        protected BigDecimal claimseqno;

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
         * Obtiene el valor de la propiedad contstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTSTAT() {
            return contstat;
        }

        /**
         * Define el valor de la propiedad contstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTSTAT(String value) {
            this.contstat = value;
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
         * Obtiene el valor de la propiedad prcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRCD() {
            return prcd;
        }

        /**
         * Define el valor de la propiedad prcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRCD(String value) {
            this.prcd = value;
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
         * Obtiene el valor de la propiedad counterparty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTERPARTY() {
            return counterparty;
        }

        /**
         * Define el valor de la propiedad counterparty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTERPARTY(String value) {
            this.counterparty = value;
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
         * Obtiene el valor de la propiedad beneficiary.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFICIARY() {
            return beneficiary;
        }

        /**
         * Define el valor de la propiedad beneficiary.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFICIARY(String value) {
            this.beneficiary = value;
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

    }

}
