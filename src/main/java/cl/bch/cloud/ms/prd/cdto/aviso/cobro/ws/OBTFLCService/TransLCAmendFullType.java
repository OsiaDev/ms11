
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
 * <p>Clase Java para TransLCAmend-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TransLCAmend-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FIRST_BENEFICIARY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SECOND_BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FROM_NEW_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FROM_TRANSFER_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FROM_TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TO_NEW_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TO_TRANSFER_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TO_TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TRANSFER_LCREF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARENT_LCREF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMEND_PENDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Tranf-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TRANSFER_LCREF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECOND_BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIRST_BENEFICIARY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIRST_BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFERAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NEW_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PARENT_LCREF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TransLCAmend-Full-Type", propOrder = {
    "firstbeneficiaryid",
    "secondbenname",
    "contractstatus",
    "contractccy",
    "fromnewexpirydate",
    "fromtransferamt",
    "fromtransferdate",
    "tonewexpirydate",
    "totransferamt",
    "totransferdate",
    "transferlcrefno",
    "parentlcrefno",
    "authstatus",
    "amendpending",
    "modulecode",
    "tranfList"
})
public class TransLCAmendFullType {

    @XmlElement(name = "FIRST_BENEFICIARY_ID")
    protected String firstbeneficiaryid;
    @XmlElement(name = "SECOND_BEN_NAME")
    protected String secondbenname;
    @XmlElement(name = "CONTRACT_STATUS")
    protected String contractstatus;
    @XmlElement(name = "CONTRACT_CCY")
    protected String contractccy;
    @XmlElement(name = "FROM_NEW_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromnewexpirydate;
    @XmlElement(name = "FROM_TRANSFER_AMT")
    protected BigDecimal fromtransferamt;
    @XmlElement(name = "FROM_TRANSFER_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromtransferdate;
    @XmlElement(name = "TO_NEW_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar tonewexpirydate;
    @XmlElement(name = "TO_TRANSFER_AMT")
    protected BigDecimal totransferamt;
    @XmlElement(name = "TO_TRANSFER_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar totransferdate;
    @XmlElement(name = "TRANSFER_LCREF_NO")
    protected String transferlcrefno;
    @XmlElement(name = "PARENT_LCREF_NO")
    protected String parentlcrefno;
    @XmlElement(name = "AUTH_STATUS")
    protected String authstatus;
    @XmlElement(name = "AMEND_PENDING")
    protected String amendpending;
    @XmlElement(name = "MODULE_CODE")
    protected String modulecode;
    @XmlElement(name = "Tranf-List")
    protected List<TransLCAmendFullType.TranfList> tranfList;

    /**
     * Obtiene el valor de la propiedad firstbeneficiaryid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFIRSTBENEFICIARYID() {
        return firstbeneficiaryid;
    }

    /**
     * Define el valor de la propiedad firstbeneficiaryid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFIRSTBENEFICIARYID(String value) {
        this.firstbeneficiaryid = value;
    }

    /**
     * Obtiene el valor de la propiedad secondbenname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSECONDBENNAME() {
        return secondbenname;
    }

    /**
     * Define el valor de la propiedad secondbenname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSECONDBENNAME(String value) {
        this.secondbenname = value;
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
     * Obtiene el valor de la propiedad contractccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTCCY() {
        return contractccy;
    }

    /**
     * Define el valor de la propiedad contractccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTCCY(String value) {
        this.contractccy = value;
    }

    /**
     * Obtiene el valor de la propiedad fromnewexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMNEWEXPIRYDATE() {
        return fromnewexpirydate;
    }

    /**
     * Define el valor de la propiedad fromnewexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMNEWEXPIRYDATE(XMLGregorianCalendar value) {
        this.fromnewexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad fromtransferamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFROMTRANSFERAMT() {
        return fromtransferamt;
    }

    /**
     * Define el valor de la propiedad fromtransferamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFROMTRANSFERAMT(BigDecimal value) {
        this.fromtransferamt = value;
    }

    /**
     * Obtiene el valor de la propiedad fromtransferdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMTRANSFERDATE() {
        return fromtransferdate;
    }

    /**
     * Define el valor de la propiedad fromtransferdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMTRANSFERDATE(XMLGregorianCalendar value) {
        this.fromtransferdate = value;
    }

    /**
     * Obtiene el valor de la propiedad tonewexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTONEWEXPIRYDATE() {
        return tonewexpirydate;
    }

    /**
     * Define el valor de la propiedad tonewexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTONEWEXPIRYDATE(XMLGregorianCalendar value) {
        this.tonewexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad totransferamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTRANSFERAMT() {
        return totransferamt;
    }

    /**
     * Define el valor de la propiedad totransferamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTRANSFERAMT(BigDecimal value) {
        this.totransferamt = value;
    }

    /**
     * Obtiene el valor de la propiedad totransferdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTOTRANSFERDATE() {
        return totransferdate;
    }

    /**
     * Define el valor de la propiedad totransferdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTOTRANSFERDATE(XMLGregorianCalendar value) {
        this.totransferdate = value;
    }

    /**
     * Obtiene el valor de la propiedad transferlcrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERLCREFNO() {
        return transferlcrefno;
    }

    /**
     * Define el valor de la propiedad transferlcrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERLCREFNO(String value) {
        this.transferlcrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad parentlcrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARENTLCREFNO() {
        return parentlcrefno;
    }

    /**
     * Define el valor de la propiedad parentlcrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARENTLCREFNO(String value) {
        this.parentlcrefno = value;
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

    /**
     * Obtiene el valor de la propiedad amendpending.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDPENDING() {
        return amendpending;
    }

    /**
     * Define el valor de la propiedad amendpending.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDPENDING(String value) {
        this.amendpending = value;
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
     * Gets the value of the tranfList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the tranfList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTranfList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TransLCAmendFullType.TranfList }
     * 
     * 
     * @return
     *     The value of the tranfList property.
     */
    public List<TransLCAmendFullType.TranfList> getTranfList() {
        if (tranfList == null) {
            tranfList = new ArrayList<>();
        }
        return this.tranfList;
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
     *         <element name="TRANSFER_LCREF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECOND_BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIRST_BENEFICIARY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIRST_BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFERAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NEW_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PARENT_LCREF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "transferlcrefno",
        "applicantname",
        "secondbenname",
        "firstbeneficiaryid",
        "firstbenname",
        "contractstatus",
        "contractccy",
        "transferamt",
        "transferdate",
        "newexpirydate",
        "parentlcrefno",
        "authstatus"
    })
    public static class TranfList {

        @XmlElement(name = "TRANSFER_LCREF_NO")
        protected String transferlcrefno;
        @XmlElement(name = "APPLICANT_NAME")
        protected String applicantname;
        @XmlElement(name = "SECOND_BEN_NAME")
        protected String secondbenname;
        @XmlElement(name = "FIRST_BENEFICIARY_ID")
        protected String firstbeneficiaryid;
        @XmlElement(name = "FIRST_BEN_NAME")
        protected String firstbenname;
        @XmlElement(name = "CONTRACT_STATUS")
        protected String contractstatus;
        @XmlElement(name = "CONTRACT_CCY")
        protected String contractccy;
        @XmlElement(name = "TRANSFERAMT")
        protected BigDecimal transferamt;
        @XmlElement(name = "TRANSFER_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar transferdate;
        @XmlElement(name = "NEW_EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar newexpirydate;
        @XmlElement(name = "PARENT_LCREF_NO")
        protected String parentlcrefno;
        @XmlElement(name = "AUTH_STATUS")
        protected String authstatus;

        /**
         * Obtiene el valor de la propiedad transferlcrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERLCREFNO() {
            return transferlcrefno;
        }

        /**
         * Define el valor de la propiedad transferlcrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERLCREFNO(String value) {
            this.transferlcrefno = value;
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
         * Obtiene el valor de la propiedad secondbenname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECONDBENNAME() {
            return secondbenname;
        }

        /**
         * Define el valor de la propiedad secondbenname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECONDBENNAME(String value) {
            this.secondbenname = value;
        }

        /**
         * Obtiene el valor de la propiedad firstbeneficiaryid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIRSTBENEFICIARYID() {
            return firstbeneficiaryid;
        }

        /**
         * Define el valor de la propiedad firstbeneficiaryid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIRSTBENEFICIARYID(String value) {
            this.firstbeneficiaryid = value;
        }

        /**
         * Obtiene el valor de la propiedad firstbenname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIRSTBENNAME() {
            return firstbenname;
        }

        /**
         * Define el valor de la propiedad firstbenname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIRSTBENNAME(String value) {
            this.firstbenname = value;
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
         * Obtiene el valor de la propiedad contractccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTCCY() {
            return contractccy;
        }

        /**
         * Define el valor de la propiedad contractccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTCCY(String value) {
            this.contractccy = value;
        }

        /**
         * Obtiene el valor de la propiedad transferamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTRANSFERAMT() {
            return transferamt;
        }

        /**
         * Define el valor de la propiedad transferamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTRANSFERAMT(BigDecimal value) {
            this.transferamt = value;
        }

        /**
         * Obtiene el valor de la propiedad transferdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTRANSFERDATE() {
            return transferdate;
        }

        /**
         * Define el valor de la propiedad transferdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTRANSFERDATE(XMLGregorianCalendar value) {
            this.transferdate = value;
        }

        /**
         * Obtiene el valor de la propiedad newexpirydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNEWEXPIRYDATE() {
            return newexpirydate;
        }

        /**
         * Define el valor de la propiedad newexpirydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNEWEXPIRYDATE(XMLGregorianCalendar value) {
            this.newexpirydate = value;
        }

        /**
         * Obtiene el valor de la propiedad parentlcrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARENTLCREFNO() {
            return parentlcrefno;
        }

        /**
         * Define el valor de la propiedad parentlcrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARENTLCREFNO(String value) {
            this.parentlcrefno = value;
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

}
