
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
 * <p>Clase Java para GuaranteeClaimPmntSim-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeClaimPmntSim-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH_CONT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STTL_ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Advices" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="CLAIM_PAYMENT_REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_CLAIM_STLMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDCOLLAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRCRND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="LATVERNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SWIFTMSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Create-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Bcpref" type="{http://fcubs.ofss.com/service/OBTFLCService}Bcctrprf-Create-IO-Type" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Create-IO-Type" minOccurs="0"/>
 *         <element name="Split" type="{http://fcubs.ofss.com/service/OBTFLCService}TFSplitDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Create-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteeClaimPmntSim-Create-IO-Type", propOrder = {
    "conrefno",
    "claimseqno",
    "latevnseqno",
    "latverno",
    "branchcont",
    "setacbrn",
    "sttlaccccy",
    "setlacc",
    "chgsdrbrn",
    "chgsdrccy",
    "chgsdracc",
    "ancmsg",
    "ancmsgfunction",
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
public class GuaranteeClaimPmntSimCreateIOType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "CLAIM_SEQNO", required = true)
    protected BigDecimal claimseqno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "BRANCH_CONT")
    protected String branchcont;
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
    @XmlElement(name = "Advices")
    protected List<GuaranteeClaimPmntSimCreateIOType.Advices> advices;
    @XmlElement(name = "Summary")
    protected GuaranteeClaimPmntSimCreateIOType.Summary summary;
    @XmlElement(name = "Payment")
    protected GuaranteeClaimPmntSimCreateIOType.Payment payment;
    @XmlElement(name = "Event-Details")
    protected List<GuaranteeClaimPmntSimCreateIOType.EventDetails> eventDetails;
    @XmlElement(name = "Contract-Acentry")
    protected GuaranteeClaimPmntSimCreateIOType.ContractAcentry contractAcentry;
    @XmlElement(name = "Message")
    protected GuaranteeClaimPmntSimCreateIOType.Message message;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsCreateIOType settlements;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsCreateIOType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxCreateIOType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsCreateIOType remarksMain;
    @XmlElement(name = "Bcpref")
    protected BcctrprfCreateIOType bcpref;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlCreateIOType collateralDetails;
    @XmlElement(name = "Split")
    protected TFSplitDtlsCreateIOType split;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsCreateIOType instruction;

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
     * {@link GuaranteeClaimPmntSimCreateIOType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<GuaranteeClaimPmntSimCreateIOType.Advices> getAdvices() {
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
     *     {@link GuaranteeClaimPmntSimCreateIOType.Summary }
     *     
     */
    public GuaranteeClaimPmntSimCreateIOType.Summary getSummary() {
        return summary;
    }

    /**
     * Define el valor de la propiedad summary.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimCreateIOType.Summary }
     *     
     */
    public void setSummary(GuaranteeClaimPmntSimCreateIOType.Summary value) {
        this.summary = value;
    }

    /**
     * Obtiene el valor de la propiedad payment.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimPmntSimCreateIOType.Payment }
     *     
     */
    public GuaranteeClaimPmntSimCreateIOType.Payment getPayment() {
        return payment;
    }

    /**
     * Define el valor de la propiedad payment.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimCreateIOType.Payment }
     *     
     */
    public void setPayment(GuaranteeClaimPmntSimCreateIOType.Payment value) {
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
     * {@link GuaranteeClaimPmntSimCreateIOType.EventDetails }
     * 
     * 
     * @return
     *     The value of the eventDetails property.
     */
    public List<GuaranteeClaimPmntSimCreateIOType.EventDetails> getEventDetails() {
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
     *     {@link GuaranteeClaimPmntSimCreateIOType.ContractAcentry }
     *     
     */
    public GuaranteeClaimPmntSimCreateIOType.ContractAcentry getContractAcentry() {
        return contractAcentry;
    }

    /**
     * Define el valor de la propiedad contractAcentry.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimCreateIOType.ContractAcentry }
     *     
     */
    public void setContractAcentry(GuaranteeClaimPmntSimCreateIOType.ContractAcentry value) {
        this.contractAcentry = value;
    }

    /**
     * Obtiene el valor de la propiedad message.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeClaimPmntSimCreateIOType.Message }
     *     
     */
    public GuaranteeClaimPmntSimCreateIOType.Message getMessage() {
        return message;
    }

    /**
     * Define el valor de la propiedad message.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimPmntSimCreateIOType.Message }
     *     
     */
    public void setMessage(GuaranteeClaimPmntSimCreateIOType.Message value) {
        this.message = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsCreateIOType }
     *     
     */
    public TFTxnSetlDtlsCreateIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsCreateIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsCreateIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsCreateIOType }
     *     
     */
    public TFTxnChgDtlsCreateIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsCreateIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsCreateIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxCreateIOType }
     *     
     */
    public TxnTaxCreateIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxCreateIOType }
     *     
     */
    public void setTaxes(TxnTaxCreateIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsCreateIOType }
     *     
     */
    public RemarksDtlsCreateIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsCreateIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsCreateIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad bcpref.
     * 
     * @return
     *     possible object is
     *     {@link BcctrprfCreateIOType }
     *     
     */
    public BcctrprfCreateIOType getBcpref() {
        return bcpref;
    }

    /**
     * Define el valor de la propiedad bcpref.
     * 
     * @param value
     *     allowed object is
     *     {@link BcctrprfCreateIOType }
     *     
     */
    public void setBcpref(BcctrprfCreateIOType value) {
        this.bcpref = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlCreateIOType }
     *     
     */
    public TXnCltrlCreateIOType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlCreateIOType }
     *     
     */
    public void setCollateralDetails(TXnCltrlCreateIOType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad split.
     * 
     * @return
     *     possible object is
     *     {@link TFSplitDtlsCreateIOType }
     *     
     */
    public TFSplitDtlsCreateIOType getSplit() {
        return split;
    }

    /**
     * Define el valor de la propiedad split.
     * 
     * @param value
     *     allowed object is
     *     {@link TFSplitDtlsCreateIOType }
     *     
     */
    public void setSplit(TFSplitDtlsCreateIOType value) {
        this.split = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsCreateIOType }
     *     
     */
    public TFContInsDtlsCreateIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsCreateIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsCreateIOType value) {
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
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "supress",
        "priority",
        "medium",
        "chgreqd",
        "ffts"
    })
    public static class Advices {

        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "CHGREQD")
        protected String chgreqd;
        @XmlElement(name = "Ffts")
        protected List<GuaranteeClaimPmntSimCreateIOType.Advices.Ffts> ffts;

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
         * {@link GuaranteeClaimPmntSimCreateIOType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<GuaranteeClaimPmntSimCreateIOType.Advices.Ffts> getFfts() {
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
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRCRND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "event",
        "accountAcentry",
        "override"
    })
    public static class ContractAcentry {

        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "Account-Acentry")
        protected List<GuaranteeClaimPmntSimCreateIOType.ContractAcentry.AccountAcentry> accountAcentry;
        @XmlElement(name = "Override")
        protected List<GuaranteeClaimPmntSimCreateIOType.ContractAcentry.Override> override;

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
         * {@link GuaranteeClaimPmntSimCreateIOType.ContractAcentry.AccountAcentry }
         * 
         * 
         * @return
         *     The value of the accountAcentry property.
         */
        public List<GuaranteeClaimPmntSimCreateIOType.ContractAcentry.AccountAcentry> getAccountAcentry() {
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
         * {@link GuaranteeClaimPmntSimCreateIOType.ContractAcentry.Override }
         * 
         * 
         * @return
         *     The value of the override property.
         */
        public List<GuaranteeClaimPmntSimCreateIOType.ContractAcentry.Override> getOverride() {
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
         *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRCRND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "trndt",
            "valdt",
            "acbrn",
            "drcrnd",
            "trncd"
        })
        public static class AccountAcentry {

            @XmlElement(name = "TRNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trndt;
            @XmlElement(name = "VALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valdt;
            @XmlElement(name = "ACBRN")
            protected String acbrn;
            @XmlElement(name = "DRCRND")
            protected String drcrnd;
            @XmlElement(name = "TRNCD")
            protected String trncd;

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
            "ovdseqno"
        })
        public static class Override {

            @XmlElement(name = "OVDSEQNO")
            protected BigDecimal ovdseqno;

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
        "checkerid"
    })
    public static class EventDetails {

        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;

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
     *         <element name="LATVERNOMSG" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SWIFTMSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "latvernomsg",
        "messageDetails",
        "msvMain"
    })
    public static class Message {

        @XmlElement(name = "LATVERNOMSG")
        protected BigDecimal latvernomsg;
        @XmlElement(name = "Message-Details")
        protected List<GuaranteeClaimPmntSimCreateIOType.Message.MessageDetails> messageDetails;
        @XmlElement(name = "Msv-Main")
        protected GuaranteeClaimPmntSimCreateIOType.Message.MsvMain msvMain;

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
         * {@link GuaranteeClaimPmntSimCreateIOType.Message.MessageDetails }
         * 
         * 
         * @return
         *     The value of the messageDetails property.
         */
        public List<GuaranteeClaimPmntSimCreateIOType.Message.MessageDetails> getMessageDetails() {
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
         *     {@link GuaranteeClaimPmntSimCreateIOType.Message.MsvMain }
         *     
         */
        public GuaranteeClaimPmntSimCreateIOType.Message.MsvMain getMsvMain() {
            return msvMain;
        }

        /**
         * Define el valor de la propiedad msvMain.
         * 
         * @param value
         *     allowed object is
         *     {@link GuaranteeClaimPmntSimCreateIOType.Message.MsvMain }
         *     
         */
        public void setMsvMain(GuaranteeClaimPmntSimCreateIOType.Message.MsvMain value) {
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
         *         <element name="SWIFTMSGTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "swiftmsgtypemsgd",
            "msgstatusmsgd",
            "authstatmsgd",
            "mediamsgd",
            "testingstatusmsgd",
            "message"
        })
        public static class MessageDetails {

            @XmlElement(name = "DCNMSGD")
            protected String dcnmsgd;
            @XmlElement(name = "SWIFTMSGTYPEMSGD")
            protected String swiftmsgtypemsgd;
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
         *         <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "mediamsv",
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
            @XmlElement(name = "MEDIAMSV")
            protected String mediamsv;
            @XmlElement(name = "NODEMSV")
            protected String nodemsv;
            @XmlElement(name = "MSGTRAILERMSV")
            protected String msgtrailermsv;
            @XmlElement(name = "LANGMSV")
            protected String langmsv;
            @XmlElement(name = "MSGTYPEMSV")
            protected String msgtypemsv;
            @XmlElement(name = "Msv")
            protected List<GuaranteeClaimPmntSimCreateIOType.Message.MsvMain.Msv> msv;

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
             * {@link GuaranteeClaimPmntSimCreateIOType.Message.MsvMain.Msv }
             * 
             * 
             * @return
             *     The value of the msv property.
             */
            public List<GuaranteeClaimPmntSimCreateIOType.Message.MsvMain.Msv> getMsv() {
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
     *         <element name="CLAIM_PAYMENT_REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_CLAIM_STLMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDCOLLAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "claimpaymentremarks",
        "loanclaimstlmnt",
        "liqdcollat",
        "extcharge",
        "settleamt"
    })
    public static class Payment {

        @XmlElement(name = "CLAIM_PAYMENT_REMARKS")
        protected String claimpaymentremarks;
        @XmlElement(name = "LOAN_CLAIM_STLMNT")
        protected String loanclaimstlmnt;
        @XmlElement(name = "LIQDCOLLAT")
        protected String liqdcollat;
        @XmlElement(name = "EXT_CHARGE")
        protected String extcharge;
        @XmlElement(name = "SETTLEAMT")
        protected String settleamt;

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
