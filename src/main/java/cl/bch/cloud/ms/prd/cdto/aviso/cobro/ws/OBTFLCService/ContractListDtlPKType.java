
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ContractListDtl-PK-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ContractListDtl-PK-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPLICANT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEFICIARY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FROM_ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="TO_ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="FROM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="TO_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="FROM_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="TO_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FROM_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="TO_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="DRAWING_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMEND_PENDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUING_BANK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRASFERABLELCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BACK_TO_BACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRENT_AVAILABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ContractListDtl-PK-Type", propOrder = {
    "contractrefno",
    "customerid",
    "contractstatus",
    "applicant",
    "beneficiary",
    "producttype",
    "fromissuedate",
    "toissuedate",
    "fromexpirydate",
    "toexpirydate",
    "fromshipmentdate",
    "toshipmentdate",
    "contractccy",
    "fromcontractamt",
    "tocontractamt",
    "drawingstatus",
    "expirystat",
    "amendpending",
    "authstatus",
    "issuingbank",
    "issuingbankrefno",
    "trasferablelcflag",
    "transferredlc",
    "transferredamount",
    "branch",
    "backtoback",
    "currentavailability"
})
public class ContractListDtlPKType {

    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "CUSTOMER_ID")
    protected String customerid;
    @XmlElement(name = "CONTRACT_STATUS")
    protected String contractstatus;
    @XmlElement(name = "APPLICANT")
    protected String applicant;
    @XmlElement(name = "BENEFICIARY")
    protected String beneficiary;
    @XmlElement(name = "PRODUCT_TYPE")
    protected String producttype;
    @XmlElement(name = "FROM_ISSUE_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromissuedate;
    @XmlElement(name = "TO_ISSUE_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar toissuedate;
    @XmlElement(name = "FROM_EXPIRY_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromexpirydate;
    @XmlElement(name = "TO_EXPIRY_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar toexpirydate;
    @XmlElement(name = "FROM_SHIPMENT_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromshipmentdate;
    @XmlElement(name = "TO_SHIPMENT_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar toshipmentdate;
    @XmlElement(name = "CONTRACT_CCY")
    protected String contractccy;
    @XmlElement(name = "FROM_CONTRACT_AMT", required = true)
    protected BigDecimal fromcontractamt;
    @XmlElement(name = "TO_CONTRACT_AMT", required = true)
    protected BigDecimal tocontractamt;
    @XmlElement(name = "DRAWING_STATUS")
    protected String drawingstatus;
    @XmlElement(name = "EXPIRY_STAT")
    protected String expirystat;
    @XmlElement(name = "AMEND_PENDING")
    protected String amendpending;
    @XmlElement(name = "AUTH_STATUS")
    protected String authstatus;
    @XmlElement(name = "ISSUING_BANK")
    protected String issuingbank;
    @XmlElement(name = "ISSUING_BANK_REF_NO")
    protected String issuingbankrefno;
    @XmlElement(name = "TRASFERABLELCFLAG")
    protected String trasferablelcflag;
    @XmlElement(name = "TRANSFERRED_LC")
    protected String transferredlc;
    @XmlElement(name = "TRANSFERRED_AMOUNT", required = true)
    protected BigDecimal transferredamount;
    @XmlElement(name = "BRANCH")
    protected String branch;
    @XmlElement(name = "BACK_TO_BACK")
    protected String backtoback;
    @XmlElement(name = "CURRENT_AVAILABILITY", required = true)
    protected BigDecimal currentavailability;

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
     * Obtiene el valor de la propiedad customerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERID() {
        return customerid;
    }

    /**
     * Define el valor de la propiedad customerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERID(String value) {
        this.customerid = value;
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
     * Obtiene el valor de la propiedad applicant.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLICANT() {
        return applicant;
    }

    /**
     * Define el valor de la propiedad applicant.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLICANT(String value) {
        this.applicant = value;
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
     * Obtiene el valor de la propiedad producttype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTTYPE() {
        return producttype;
    }

    /**
     * Define el valor de la propiedad producttype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTTYPE(String value) {
        this.producttype = value;
    }

    /**
     * Obtiene el valor de la propiedad fromissuedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMISSUEDATE() {
        return fromissuedate;
    }

    /**
     * Define el valor de la propiedad fromissuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMISSUEDATE(XMLGregorianCalendar value) {
        this.fromissuedate = value;
    }

    /**
     * Obtiene el valor de la propiedad toissuedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTOISSUEDATE() {
        return toissuedate;
    }

    /**
     * Define el valor de la propiedad toissuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTOISSUEDATE(XMLGregorianCalendar value) {
        this.toissuedate = value;
    }

    /**
     * Obtiene el valor de la propiedad fromexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMEXPIRYDATE() {
        return fromexpirydate;
    }

    /**
     * Define el valor de la propiedad fromexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMEXPIRYDATE(XMLGregorianCalendar value) {
        this.fromexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad toexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTOEXPIRYDATE() {
        return toexpirydate;
    }

    /**
     * Define el valor de la propiedad toexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTOEXPIRYDATE(XMLGregorianCalendar value) {
        this.toexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad fromshipmentdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMSHIPMENTDATE() {
        return fromshipmentdate;
    }

    /**
     * Define el valor de la propiedad fromshipmentdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMSHIPMENTDATE(XMLGregorianCalendar value) {
        this.fromshipmentdate = value;
    }

    /**
     * Obtiene el valor de la propiedad toshipmentdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTOSHIPMENTDATE() {
        return toshipmentdate;
    }

    /**
     * Define el valor de la propiedad toshipmentdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTOSHIPMENTDATE(XMLGregorianCalendar value) {
        this.toshipmentdate = value;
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
     * Obtiene el valor de la propiedad fromcontractamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFROMCONTRACTAMT() {
        return fromcontractamt;
    }

    /**
     * Define el valor de la propiedad fromcontractamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFROMCONTRACTAMT(BigDecimal value) {
        this.fromcontractamt = value;
    }

    /**
     * Obtiene el valor de la propiedad tocontractamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOCONTRACTAMT() {
        return tocontractamt;
    }

    /**
     * Define el valor de la propiedad tocontractamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOCONTRACTAMT(BigDecimal value) {
        this.tocontractamt = value;
    }

    /**
     * Obtiene el valor de la propiedad drawingstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRAWINGSTATUS() {
        return drawingstatus;
    }

    /**
     * Define el valor de la propiedad drawingstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRAWINGSTATUS(String value) {
        this.drawingstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad expirystat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPIRYSTAT() {
        return expirystat;
    }

    /**
     * Define el valor de la propiedad expirystat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPIRYSTAT(String value) {
        this.expirystat = value;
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
     * Obtiene el valor de la propiedad issuingbank.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISSUINGBANK() {
        return issuingbank;
    }

    /**
     * Define el valor de la propiedad issuingbank.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISSUINGBANK(String value) {
        this.issuingbank = value;
    }

    /**
     * Obtiene el valor de la propiedad issuingbankrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISSUINGBANKREFNO() {
        return issuingbankrefno;
    }

    /**
     * Define el valor de la propiedad issuingbankrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISSUINGBANKREFNO(String value) {
        this.issuingbankrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad trasferablelcflag.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRASFERABLELCFLAG() {
        return trasferablelcflag;
    }

    /**
     * Define el valor de la propiedad trasferablelcflag.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRASFERABLELCFLAG(String value) {
        this.trasferablelcflag = value;
    }

    /**
     * Obtiene el valor de la propiedad transferredlc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERREDLC() {
        return transferredlc;
    }

    /**
     * Define el valor de la propiedad transferredlc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERREDLC(String value) {
        this.transferredlc = value;
    }

    /**
     * Obtiene el valor de la propiedad transferredamount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTRANSFERREDAMOUNT() {
        return transferredamount;
    }

    /**
     * Define el valor de la propiedad transferredamount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTRANSFERREDAMOUNT(BigDecimal value) {
        this.transferredamount = value;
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
     * Obtiene el valor de la propiedad currentavailability.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCURRENTAVAILABILITY() {
        return currentavailability;
    }

    /**
     * Define el valor de la propiedad currentavailability.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCURRENTAVAILABILITY(BigDecimal value) {
        this.currentavailability = value;
    }

}
