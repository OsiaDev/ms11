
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
 * <p>Clase Java para GuaranteeClaimSim-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeClaimSim-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CLAIMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="REMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH_CONT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Guarantee-Docs" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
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
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SWIFTTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TESTSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTATMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Create-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Create-IO-Type" minOccurs="0"/>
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
@XmlType(name = "GuaranteeClaimSim-Create-IO-Type", propOrder = {
    "conrefno",
    "claimseqno",
    "claimdt",
    "claimamt",
    "remrks",
    "templateid",
    "latevnseqno",
    "latverno",
    "branchcont",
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
    "ancmsg",
    "ancmsgfunction",
    "advices",
    "guaranteeDocs",
    "eventDetails",
    "contractAcentry",
    "messageDetails",
    "msvMain",
    "settlements",
    "charges",
    "taxes",
    "remarksMain",
    "instruction"
})
public class GuaranteeClaimSimCreateIOType {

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
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "BRANCH_CONT")
    protected String branchcont;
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
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "Advices")
    protected List<GuaranteeClaimSimCreateIOType.Advices> advices;
    @XmlElement(name = "Guarantee-Docs")
    protected List<GuaranteeClaimSimCreateIOType.GuaranteeDocs> guaranteeDocs;
    @XmlElement(name = "Event-Details")
    protected List<GuaranteeClaimSimCreateIOType.EventDetails> eventDetails;
    @XmlElement(name = "Contract-Acentry")
    protected GuaranteeClaimSimCreateIOType.ContractAcentry contractAcentry;
    @XmlElement(name = "Message-Details")
    protected List<GuaranteeClaimSimCreateIOType.MessageDetails> messageDetails;
    @XmlElement(name = "Msv-Main")
    protected GuaranteeClaimSimCreateIOType.MsvMain msvMain;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsCreateIOType settlements;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsCreateIOType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxCreateIOType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsCreateIOType remarksMain;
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
     * {@link GuaranteeClaimSimCreateIOType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<GuaranteeClaimSimCreateIOType.Advices> getAdvices() {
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
     * {@link GuaranteeClaimSimCreateIOType.GuaranteeDocs }
     * 
     * 
     * @return
     *     The value of the guaranteeDocs property.
     */
    public List<GuaranteeClaimSimCreateIOType.GuaranteeDocs> getGuaranteeDocs() {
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
     * {@link GuaranteeClaimSimCreateIOType.EventDetails }
     * 
     * 
     * @return
     *     The value of the eventDetails property.
     */
    public List<GuaranteeClaimSimCreateIOType.EventDetails> getEventDetails() {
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
     *     {@link GuaranteeClaimSimCreateIOType.ContractAcentry }
     *     
     */
    public GuaranteeClaimSimCreateIOType.ContractAcentry getContractAcentry() {
        return contractAcentry;
    }

    /**
     * Define el valor de la propiedad contractAcentry.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimSimCreateIOType.ContractAcentry }
     *     
     */
    public void setContractAcentry(GuaranteeClaimSimCreateIOType.ContractAcentry value) {
        this.contractAcentry = value;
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
     * {@link GuaranteeClaimSimCreateIOType.MessageDetails }
     * 
     * 
     * @return
     *     The value of the messageDetails property.
     */
    public List<GuaranteeClaimSimCreateIOType.MessageDetails> getMessageDetails() {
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
     *     {@link GuaranteeClaimSimCreateIOType.MsvMain }
     *     
     */
    public GuaranteeClaimSimCreateIOType.MsvMain getMsvMain() {
        return msvMain;
    }

    /**
     * Define el valor de la propiedad msvMain.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeClaimSimCreateIOType.MsvMain }
     *     
     */
    public void setMsvMain(GuaranteeClaimSimCreateIOType.MsvMain value) {
        this.msvMain = value;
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
        protected List<GuaranteeClaimSimCreateIOType.Advices.Ffts> ffts;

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
         * {@link GuaranteeClaimSimCreateIOType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<GuaranteeClaimSimCreateIOType.Advices.Ffts> getFfts() {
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
        protected List<GuaranteeClaimSimCreateIOType.ContractAcentry.AccountAcentry> accountAcentry;
        @XmlElement(name = "Override")
        protected List<GuaranteeClaimSimCreateIOType.ContractAcentry.Override> override;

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
         * {@link GuaranteeClaimSimCreateIOType.ContractAcentry.AccountAcentry }
         * 
         * 
         * @return
         *     The value of the accountAcentry property.
         */
        public List<GuaranteeClaimSimCreateIOType.ContractAcentry.AccountAcentry> getAccountAcentry() {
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
         * {@link GuaranteeClaimSimCreateIOType.ContractAcentry.Override }
         * 
         * 
         * @return
         *     The value of the override property.
         */
        public List<GuaranteeClaimSimCreateIOType.ContractAcentry.Override> getOverride() {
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
            "acdesc"
        })
        public static class AccountAcentry {

            @XmlElement(name = "AC_DESC")
            protected String acdesc;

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
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class Override {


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
        "makerid"
    })
    public static class EventDetails {

        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "MAKERID")
        protected String makerid;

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
        "docreceived"
    })
    public static class GuaranteeDocs {

        @XmlElement(name = "DOC_RECEIVED")
        protected String docreceived;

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
     *         <element name="SWIFTTYPEMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSGSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIAMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DCNMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTATUSMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TESTSTATMSGD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "msgstatusmsgd",
        "mediamsgd",
        "dcnmsgd",
        "authstatusmsgd",
        "teststatmsgd",
        "message"
    })
    public static class MessageDetails {

        @XmlElement(name = "SWIFTTYPEMSGD")
        protected String swifttypemsgd;
        @XmlElement(name = "MSGSTATUSMSGD")
        protected String msgstatusmsgd;
        @XmlElement(name = "MEDIAMSGD")
        protected String mediamsgd;
        @XmlElement(name = "DCNMSGD")
        protected String dcnmsgd;
        @XmlElement(name = "AUTHSTATUSMSGD")
        protected String authstatusmsgd;
        @XmlElement(name = "TESTSTATMSGD")
        protected String teststatmsgd;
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
     *         <element name="NODEMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTATMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIAMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERIDMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERDTMSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "nodemsv",
        "authstatmsv",
        "makerdtmsv",
        "mediamsv",
        "makeridmsv",
        "checkeridmsv",
        "checkerdtmsv",
        "langmsv",
        "msgtypemsv",
        "msgtrailermsv",
        "msv"
    })
    public static class MsvMain {

        @XmlElement(name = "NODEMSV")
        protected String nodemsv;
        @XmlElement(name = "AUTHSTATMSV")
        protected String authstatmsv;
        @XmlElement(name = "MAKERDTMSV")
        protected String makerdtmsv;
        @XmlElement(name = "MEDIAMSV")
        protected String mediamsv;
        @XmlElement(name = "MAKERIDMSV")
        protected String makeridmsv;
        @XmlElement(name = "CHECKERIDMSV")
        protected String checkeridmsv;
        @XmlElement(name = "CHECKERDTMSV")
        protected String checkerdtmsv;
        @XmlElement(name = "LANGMSV")
        protected String langmsv;
        @XmlElement(name = "MSGTYPEMSV")
        protected String msgtypemsv;
        @XmlElement(name = "MSGTRAILERMSV")
        protected String msgtrailermsv;
        @XmlElement(name = "Msv")
        protected List<GuaranteeClaimSimCreateIOType.MsvMain.Msv> msv;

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
         * {@link GuaranteeClaimSimCreateIOType.MsvMain.Msv }
         * 
         * 
         * @return
         *     The value of the msv property.
         */
        public List<GuaranteeClaimSimCreateIOType.MsvMain.Msv> getMsv() {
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
