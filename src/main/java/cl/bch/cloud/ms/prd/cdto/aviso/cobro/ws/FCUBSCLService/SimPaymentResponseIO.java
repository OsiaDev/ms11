
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para SimPaymentResponseIO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SimPaymentResponseIO">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XrefType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PREPMNT_RECOMP_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PREPMNT_RECOMP_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSTALLMENT_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIMIT_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COLLECTION_AGENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTPAIDBACK" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="PAIDDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="CLPMNTDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SETTLEMENT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLRBNK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="CLCOMPPMNT" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="PAYMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimPaymentResponseIO", propOrder = {
    "scode",
    "xrefType",
    "accno",
    "brn",
    "esn",
    "valdt",
    "execdt",
    "prepmntrecompbasis",
    "prepmntrecompfrom",
    "installmentpayment",
    "limitdate",
    "collectionagent",
    "amtpaidback",
    "paiddet",
    "paymenttype"
})
public class SimPaymentResponseIO {

    @XmlElement(name = "SCODE")
    protected String scode;
    @XmlElement(name = "XrefType")
    protected String xrefType;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ESN", required = true)
    protected BigInteger esn;
    @XmlElement(name = "VALDT")
    protected String valdt;
    @XmlElement(name = "EXECDT")
    protected String execdt;
    @XmlElement(name = "PREPMNT_RECOMP_BASIS")
    protected String prepmntrecompbasis;
    @XmlElement(name = "PREPMNT_RECOMP_FROM")
    protected String prepmntrecompfrom;
    @XmlElement(name = "INSTALLMENT_PAYMENT")
    protected String installmentpayment;
    @XmlElement(name = "LIMIT_DATE")
    protected String limitdate;
    @XmlElement(name = "COLLECTION_AGENT")
    protected String collectionagent;
    @XmlElement(name = "AMTPAIDBACK")
    protected BigInteger amtpaidback;
    @XmlElement(name = "PAIDDET")
    protected List<SimPaymentResponseIO.PAIDDET> paiddet;
    @XmlElement(name = "PAYMENT_TYPE")
    protected String paymenttype;

    /**
     * Obtiene el valor de la propiedad scode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCODE() {
        return scode;
    }

    /**
     * Define el valor de la propiedad scode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCODE(String value) {
        this.scode = value;
    }

    /**
     * Obtiene el valor de la propiedad xrefType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXrefType() {
        return xrefType;
    }

    /**
     * Define el valor de la propiedad xrefType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXrefType(String value) {
        this.xrefType = value;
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
     * Obtiene el valor de la propiedad esn.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getESN() {
        return esn;
    }

    /**
     * Define el valor de la propiedad esn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setESN(BigInteger value) {
        this.esn = value;
    }

    /**
     * Obtiene el valor de la propiedad valdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVALDT() {
        return valdt;
    }

    /**
     * Define el valor de la propiedad valdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVALDT(String value) {
        this.valdt = value;
    }

    /**
     * Obtiene el valor de la propiedad execdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXECDT() {
        return execdt;
    }

    /**
     * Define el valor de la propiedad execdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXECDT(String value) {
        this.execdt = value;
    }

    /**
     * Obtiene el valor de la propiedad prepmntrecompbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPREPMNTRECOMPBASIS() {
        return prepmntrecompbasis;
    }

    /**
     * Define el valor de la propiedad prepmntrecompbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPREPMNTRECOMPBASIS(String value) {
        this.prepmntrecompbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad prepmntrecompfrom.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPREPMNTRECOMPFROM() {
        return prepmntrecompfrom;
    }

    /**
     * Define el valor de la propiedad prepmntrecompfrom.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPREPMNTRECOMPFROM(String value) {
        this.prepmntrecompfrom = value;
    }

    /**
     * Obtiene el valor de la propiedad installmentpayment.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSTALLMENTPAYMENT() {
        return installmentpayment;
    }

    /**
     * Define el valor de la propiedad installmentpayment.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSTALLMENTPAYMENT(String value) {
        this.installmentpayment = value;
    }

    /**
     * Obtiene el valor de la propiedad limitdate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIMITDATE() {
        return limitdate;
    }

    /**
     * Define el valor de la propiedad limitdate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIMITDATE(String value) {
        this.limitdate = value;
    }

    /**
     * Obtiene el valor de la propiedad collectionagent.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOLLECTIONAGENT() {
        return collectionagent;
    }

    /**
     * Define el valor de la propiedad collectionagent.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOLLECTIONAGENT(String value) {
        this.collectionagent = value;
    }

    /**
     * Obtiene el valor de la propiedad amtpaidback.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getAMTPAIDBACK() {
        return amtpaidback;
    }

    /**
     * Define el valor de la propiedad amtpaidback.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setAMTPAIDBACK(BigInteger value) {
        this.amtpaidback = value;
    }

    /**
     * Gets the value of the paiddet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the paiddet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPAIDDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SimPaymentResponseIO.PAIDDET }
     * 
     * 
     * @return
     *     The value of the paiddet property.
     */
    public List<SimPaymentResponseIO.PAIDDET> getPAIDDET() {
        if (paiddet == null) {
            paiddet = new ArrayList<>();
        }
        return this.paiddet;
    }

    /**
     * Obtiene el valor de la propiedad paymenttype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTTYPE() {
        return paymenttype;
    }

    /**
     * Define el valor de la propiedad paymenttype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTTYPE(String value) {
        this.paymenttype = value;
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
     *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="CLPMNTDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SETTLEMENT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLRBNK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="CLCOMPPMNT" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "duedate",
        "esn",
        "paiddt",
        "paidstatus",
        "settlementseqnum",
        "clpmntdet",
        "clcomppmnt"
    })
    public static class PAIDDET {

        @XmlElement(name = "DUEDATE")
        protected String duedate;
        @XmlElement(name = "ESN")
        protected String esn;
        @XmlElement(name = "PAIDDT")
        protected String paiddt;
        @XmlElement(name = "PAIDSTATUS")
        protected String paidstatus;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "CLPMNTDET")
        protected List<SimPaymentResponseIO.PAIDDET.CLPMNTDET> clpmntdet;
        @XmlElement(name = "CLCOMPPMNT")
        protected List<SimPaymentResponseIO.PAIDDET.CLCOMPPMNT> clcomppmnt;

        /**
         * Obtiene el valor de la propiedad duedate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDUEDATE() {
            return duedate;
        }

        /**
         * Define el valor de la propiedad duedate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDUEDATE(String value) {
            this.duedate = value;
        }

        /**
         * Obtiene el valor de la propiedad esn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getESN() {
            return esn;
        }

        /**
         * Define el valor de la propiedad esn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setESN(String value) {
            this.esn = value;
        }

        /**
         * Obtiene el valor de la propiedad paiddt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAIDDT() {
            return paiddt;
        }

        /**
         * Define el valor de la propiedad paiddt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAIDDT(String value) {
            this.paiddt = value;
        }

        /**
         * Obtiene el valor de la propiedad paidstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAIDSTATUS() {
            return paidstatus;
        }

        /**
         * Define el valor de la propiedad paidstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAIDSTATUS(String value) {
            this.paidstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigInteger value) {
            this.settlementseqnum = value;
        }

        /**
         * Gets the value of the clpmntdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clpmntdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLPMNTDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SimPaymentResponseIO.PAIDDET.CLPMNTDET }
         * 
         * 
         * @return
         *     The value of the clpmntdet property.
         */
        public List<SimPaymentResponseIO.PAIDDET.CLPMNTDET> getCLPMNTDET() {
            if (clpmntdet == null) {
                clpmntdet = new ArrayList<>();
            }
            return this.clpmntdet;
        }

        /**
         * Gets the value of the clcomppmnt property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clcomppmnt property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLCOMPPMNT().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SimPaymentResponseIO.PAIDDET.CLCOMPPMNT }
         * 
         * 
         * @return
         *     The value of the clcomppmnt property.
         */
        public List<SimPaymentResponseIO.PAIDDET.CLCOMPPMNT> getCLCOMPPMNT() {
            if (clcomppmnt == null) {
                clcomppmnt = new ArrayList<>();
            }
            return this.clcomppmnt;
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
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "esn",
            "compname",
            "ccy",
            "amtdue",
            "adjdue",
            "amtovdue",
            "amtnotdue",
            "amtwaived",
            "amtcap",
            "amtpaid"
        })
        public static class CLCOMPPMNT {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigInteger esn;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "CCY")
            protected String ccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "ADJDUE")
            protected BigDecimal adjdue;
            @XmlElement(name = "AMTOVDUE")
            protected BigDecimal amtovdue;
            @XmlElement(name = "AMTNOTDUE")
            protected BigDecimal amtnotdue;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "AMTCAP")
            protected BigDecimal amtcap;
            @XmlElement(name = "AMTPAID")
            protected BigDecimal amtpaid;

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
             * Obtiene el valor de la propiedad esn.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getESN() {
                return esn;
            }

            /**
             * Define el valor de la propiedad esn.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setESN(BigInteger value) {
                this.esn = value;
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
             * Obtiene el valor de la propiedad adjdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJDUE() {
                return adjdue;
            }

            /**
             * Define el valor de la propiedad adjdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJDUE(BigDecimal value) {
                this.adjdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtovdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVDUE() {
                return amtovdue;
            }

            /**
             * Define el valor de la propiedad amtovdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVDUE(BigDecimal value) {
                this.amtovdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtnotdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTNOTDUE() {
                return amtnotdue;
            }

            /**
             * Define el valor de la propiedad amtnotdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTNOTDUE(BigDecimal value) {
                this.amtnotdue = value;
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
             * Obtiene el valor de la propiedad amtcap.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTCAP() {
                return amtcap;
            }

            /**
             * Define el valor de la propiedad amtcap.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTCAP(BigDecimal value) {
                this.amtcap = value;
            }

            /**
             * Obtiene el valor de la propiedad amtpaid.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTPAID() {
                return amtpaid;
            }

            /**
             * Define el valor de la propiedad amtpaid.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTPAID(BigDecimal value) {
                this.amtpaid = value;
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
         *         <element name="SETTLEMENT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLRBNK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "settlementrefno",
            "reversed",
            "sttlccy",
            "amtsttl",
            "exchrate",
            "sttlprd",
            "instrno",
            "endpt",
            "cardno",
            "extacno",
            "extacnm",
            "clrbnk",
            "upldsrc",
            "rtngno",
            "sctrcd",
            "amtsttlacy",
            "sttlbrn",
            "sttlacc",
            "clrbrn",
            "pmntmode"
        })
        public static class CLPMNTDET {

            @XmlElement(name = "SETTLEMENT_REF_NO")
            protected String settlementrefno;
            @XmlElement(name = "REVERSED")
            protected String reversed;
            @XmlElement(name = "STTLCCY")
            protected String sttlccy;
            @XmlElement(name = "AMTSTTL")
            protected BigDecimal amtsttl;
            @XmlElement(name = "EXCHRATE")
            protected BigDecimal exchrate;
            @XmlElement(name = "STTLPRD")
            protected String sttlprd;
            @XmlElement(name = "INSTRNO")
            protected String instrno;
            @XmlElement(name = "ENDPT")
            protected String endpt;
            @XmlElement(name = "CARDNO")
            protected String cardno;
            @XmlElement(name = "EXTACNO")
            protected String extacno;
            @XmlElement(name = "EXTACNM")
            protected String extacnm;
            @XmlElement(name = "CLRBNK")
            protected String clrbnk;
            @XmlElement(name = "UPLDSRC")
            protected String upldsrc;
            @XmlElement(name = "RTNGNO")
            protected String rtngno;
            @XmlElement(name = "SCTRCD")
            protected String sctrcd;
            @XmlElement(name = "AMTSTTLACY")
            protected BigDecimal amtsttlacy;
            @XmlElement(name = "STTLBRN")
            protected String sttlbrn;
            @XmlElement(name = "STTLACC")
            protected String sttlacc;
            @XmlElement(name = "CLRBRN")
            protected String clrbrn;
            @XmlElement(name = "PMNTMODE")
            protected String pmntmode;

            /**
             * Obtiene el valor de la propiedad settlementrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSETTLEMENTREFNO() {
                return settlementrefno;
            }

            /**
             * Define el valor de la propiedad settlementrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSETTLEMENTREFNO(String value) {
                this.settlementrefno = value;
            }

            /**
             * Obtiene el valor de la propiedad reversed.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREVERSED() {
                return reversed;
            }

            /**
             * Define el valor de la propiedad reversed.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREVERSED(String value) {
                this.reversed = value;
            }

            /**
             * Obtiene el valor de la propiedad sttlccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTTLCCY() {
                return sttlccy;
            }

            /**
             * Define el valor de la propiedad sttlccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTTLCCY(String value) {
                this.sttlccy = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsttl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSTTL() {
                return amtsttl;
            }

            /**
             * Define el valor de la propiedad amtsttl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSTTL(BigDecimal value) {
                this.amtsttl = value;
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
             * Obtiene el valor de la propiedad sttlprd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTTLPRD() {
                return sttlprd;
            }

            /**
             * Define el valor de la propiedad sttlprd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTTLPRD(String value) {
                this.sttlprd = value;
            }

            /**
             * Obtiene el valor de la propiedad instrno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRNO() {
                return instrno;
            }

            /**
             * Define el valor de la propiedad instrno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRNO(String value) {
                this.instrno = value;
            }

            /**
             * Obtiene el valor de la propiedad endpt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENDPT() {
                return endpt;
            }

            /**
             * Define el valor de la propiedad endpt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENDPT(String value) {
                this.endpt = value;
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
             * Obtiene el valor de la propiedad extacno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNO() {
                return extacno;
            }

            /**
             * Define el valor de la propiedad extacno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNO(String value) {
                this.extacno = value;
            }

            /**
             * Obtiene el valor de la propiedad extacnm.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNM() {
                return extacnm;
            }

            /**
             * Define el valor de la propiedad extacnm.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNM(String value) {
                this.extacnm = value;
            }

            /**
             * Obtiene el valor de la propiedad clrbnk.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLRBNK() {
                return clrbnk;
            }

            /**
             * Define el valor de la propiedad clrbnk.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLRBNK(String value) {
                this.clrbnk = value;
            }

            /**
             * Obtiene el valor de la propiedad upldsrc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUPLDSRC() {
                return upldsrc;
            }

            /**
             * Define el valor de la propiedad upldsrc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUPLDSRC(String value) {
                this.upldsrc = value;
            }

            /**
             * Obtiene el valor de la propiedad rtngno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRTNGNO() {
                return rtngno;
            }

            /**
             * Define el valor de la propiedad rtngno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRTNGNO(String value) {
                this.rtngno = value;
            }

            /**
             * Obtiene el valor de la propiedad sctrcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCTRCD() {
                return sctrcd;
            }

            /**
             * Define el valor de la propiedad sctrcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCTRCD(String value) {
                this.sctrcd = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsttlacy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSTTLACY() {
                return amtsttlacy;
            }

            /**
             * Define el valor de la propiedad amtsttlacy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSTTLACY(BigDecimal value) {
                this.amtsttlacy = value;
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
             * Obtiene el valor de la propiedad clrbrn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLRBRN() {
                return clrbrn;
            }

            /**
             * Define el valor de la propiedad clrbrn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLRBRN(String value) {
                this.clrbrn = value;
            }

            /**
             * Obtiene el valor de la propiedad pmntmode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPMNTMODE() {
                return pmntmode;
            }

            /**
             * Define el valor de la propiedad pmntmode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPMNTMODE(String value) {
                this.pmntmode = value;
            }

        }

    }

}
