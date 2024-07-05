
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
 * <p>Clase Java para ContractListDtl-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ContractListDtl-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="APPLICANT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEFICIARY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRAWING_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FROM_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FROM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FROM_ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FROM_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TO_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TO_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TO_ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TO_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMEND_PENDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRASFERABLELCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUING_BANK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BACK_TO_BACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRENT_AVAILABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Contract-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="APPLICANT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEFICIARY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CIF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CURRENT_AVAILABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CUST_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LATEST_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MAX_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OS_LC_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OS_LIABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRODUCT_DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RELATED_LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUING_BANK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRASFERABLELCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFERRED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPIRY_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CURRENT_AVAILABILITY_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOCAL_CURR_LCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HAS_OPEN_CLAIM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ContractListDtl-Full-Type", propOrder = {
    "applicant",
    "beneficiary",
    "contractccy",
    "contractrefno",
    "customerid",
    "drawingstatus",
    "expirystat",
    "fromcontractamt",
    "fromexpirydate",
    "fromissuedate",
    "fromshipmentdate",
    "producttype",
    "tocontractamt",
    "toexpirydate",
    "toissuedate",
    "toshipmentdate",
    "amendpending",
    "authstatus",
    "trasferablelcflag",
    "issuingbankrefno",
    "issuingbank",
    "transferredlc",
    "transferredamount",
    "branch",
    "backtoback",
    "currentavailability",
    "contractstatus",
    "contractList"
})
public class ContractListDtlFullType {

    @XmlElement(name = "APPLICANT")
    protected String applicant;
    @XmlElement(name = "BENEFICIARY")
    protected String beneficiary;
    @XmlElement(name = "CONTRACT_CCY")
    protected String contractccy;
    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "CUSTOMER_ID")
    protected String customerid;
    @XmlElement(name = "DRAWING_STATUS")
    protected String drawingstatus;
    @XmlElement(name = "EXPIRY_STAT")
    protected String expirystat;
    @XmlElement(name = "FROM_CONTRACT_AMT")
    protected BigDecimal fromcontractamt;
    @XmlElement(name = "FROM_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromexpirydate;
    @XmlElement(name = "FROM_ISSUE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromissuedate;
    @XmlElement(name = "FROM_SHIPMENT_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromshipmentdate;
    @XmlElement(name = "PRODUCT_TYPE")
    protected String producttype;
    @XmlElement(name = "TO_CONTRACT_AMT")
    protected BigDecimal tocontractamt;
    @XmlElement(name = "TO_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar toexpirydate;
    @XmlElement(name = "TO_ISSUE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar toissuedate;
    @XmlElement(name = "TO_SHIPMENT_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar toshipmentdate;
    @XmlElement(name = "AMEND_PENDING")
    protected String amendpending;
    @XmlElement(name = "AUTH_STATUS")
    protected String authstatus;
    @XmlElement(name = "TRASFERABLELCFLAG")
    protected String trasferablelcflag;
    @XmlElement(name = "ISSUING_BANK_REF_NO")
    protected String issuingbankrefno;
    @XmlElement(name = "ISSUING_BANK")
    protected String issuingbank;
    @XmlElement(name = "TRANSFERRED_LC")
    protected String transferredlc;
    @XmlElement(name = "TRANSFERRED_AMOUNT")
    protected BigDecimal transferredamount;
    @XmlElement(name = "BRANCH")
    protected String branch;
    @XmlElement(name = "BACK_TO_BACK")
    protected String backtoback;
    @XmlElement(name = "CURRENT_AVAILABILITY")
    protected BigDecimal currentavailability;
    @XmlElement(name = "CONTRACT_STATUS")
    protected String contractstatus;
    @XmlElement(name = "Contract-List")
    protected List<ContractListDtlFullType.ContractList> contractList;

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
     * Gets the value of the contractList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the contractList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getContractList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractListDtlFullType.ContractList }
     * 
     * 
     * @return
     *     The value of the contractList property.
     */
    public List<ContractListDtlFullType.ContractList> getContractList() {
        if (contractList == null) {
            contractList = new ArrayList<>();
        }
        return this.contractList;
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
     *         <element name="APPLICANT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEFICIARY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CIF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CURRENT_AVAILABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CUST_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LATEST_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MAX_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OS_LC_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OS_LIABILITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRODUCT_DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RELATED_LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUING_BANK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRASFERABLELCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFERRED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPIRY_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CURRENT_AVAILABILITY_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOCAL_CURR_LCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HAS_OPEN_CLAIM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "applicant",
        "beneficiary",
        "cifid",
        "contractamt",
        "contractccy",
        "contractrefno",
        "contractstatus",
        "currentavailability",
        "custrefno",
        "expirydate",
        "issuedate",
        "latestshipmentdate",
        "maxcontractamt",
        "oslcamount",
        "osliability",
        "productdescription",
        "producttype",
        "relatedlcrefno",
        "authstatus",
        "issuingbankrefno",
        "issuingbank",
        "trasferablelcflag",
        "transferredlc",
        "transferredamount",
        "applicantid",
        "expirystat",
        "contractamtlcy",
        "currentavailabilitylcy",
        "localcurrlcy",
        "hasopenclaim"
    })
    public static class ContractList {

        @XmlElement(name = "APPLICANT")
        protected String applicant;
        @XmlElement(name = "BENEFICIARY")
        protected String beneficiary;
        @XmlElement(name = "CIF_ID")
        protected String cifid;
        @XmlElement(name = "CONTRACT_AMT")
        protected BigDecimal contractamt;
        @XmlElement(name = "CONTRACT_CCY")
        protected String contractccy;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "CONTRACT_STATUS")
        protected String contractstatus;
        @XmlElement(name = "CURRENT_AVAILABILITY")
        protected BigDecimal currentavailability;
        @XmlElement(name = "CUST_REF_NO")
        protected String custrefno;
        @XmlElement(name = "EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expirydate;
        @XmlElement(name = "ISSUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar issuedate;
        @XmlElement(name = "LATEST_SHIPMENT_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latestshipmentdate;
        @XmlElement(name = "MAX_CONTRACT_AMT")
        protected BigDecimal maxcontractamt;
        @XmlElement(name = "OS_LC_AMOUNT")
        protected BigDecimal oslcamount;
        @XmlElement(name = "OS_LIABILITY")
        protected BigDecimal osliability;
        @XmlElement(name = "PRODUCT_DESCRIPTION")
        protected String productdescription;
        @XmlElement(name = "PRODUCT_TYPE")
        protected String producttype;
        @XmlElement(name = "RELATED_LC_REF_NO")
        protected String relatedlcrefno;
        @XmlElement(name = "AUTH_STATUS")
        protected String authstatus;
        @XmlElement(name = "ISSUING_BANK_REF_NO")
        protected String issuingbankrefno;
        @XmlElement(name = "ISSUING_BANK")
        protected String issuingbank;
        @XmlElement(name = "TRASFERABLELCFLAG")
        protected String trasferablelcflag;
        @XmlElement(name = "TRANSFERRED_LC")
        protected String transferredlc;
        @XmlElement(name = "TRANSFERRED_AMOUNT")
        protected BigDecimal transferredamount;
        @XmlElement(name = "APPLICANT_ID")
        protected String applicantid;
        @XmlElement(name = "EXPIRY_STAT")
        protected String expirystat;
        @XmlElement(name = "CONTRACT_AMT_LCY")
        protected BigDecimal contractamtlcy;
        @XmlElement(name = "CURRENT_AVAILABILITY_LCY")
        protected BigDecimal currentavailabilitylcy;
        @XmlElement(name = "LOCAL_CURR_LCY")
        protected String localcurrlcy;
        @XmlElement(name = "HAS_OPEN_CLAIM")
        protected String hasopenclaim;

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
         * Obtiene el valor de la propiedad contractamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMT() {
            return contractamt;
        }

        /**
         * Define el valor de la propiedad contractamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMT(BigDecimal value) {
            this.contractamt = value;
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
         * Obtiene el valor de la propiedad latestshipmentdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLATESTSHIPMENTDATE() {
            return latestshipmentdate;
        }

        /**
         * Define el valor de la propiedad latestshipmentdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLATESTSHIPMENTDATE(XMLGregorianCalendar value) {
            this.latestshipmentdate = value;
        }

        /**
         * Obtiene el valor de la propiedad maxcontractamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXCONTRACTAMT() {
            return maxcontractamt;
        }

        /**
         * Define el valor de la propiedad maxcontractamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXCONTRACTAMT(BigDecimal value) {
            this.maxcontractamt = value;
        }

        /**
         * Obtiene el valor de la propiedad oslcamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSLCAMOUNT() {
            return oslcamount;
        }

        /**
         * Define el valor de la propiedad oslcamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSLCAMOUNT(BigDecimal value) {
            this.oslcamount = value;
        }

        /**
         * Obtiene el valor de la propiedad osliability.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSLIABILITY() {
            return osliability;
        }

        /**
         * Define el valor de la propiedad osliability.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSLIABILITY(BigDecimal value) {
            this.osliability = value;
        }

        /**
         * Obtiene el valor de la propiedad productdescription.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTDESCRIPTION() {
            return productdescription;
        }

        /**
         * Define el valor de la propiedad productdescription.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTDESCRIPTION(String value) {
            this.productdescription = value;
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
         * Obtiene el valor de la propiedad relatedlcrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELATEDLCREFNO() {
            return relatedlcrefno;
        }

        /**
         * Define el valor de la propiedad relatedlcrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELATEDLCREFNO(String value) {
            this.relatedlcrefno = value;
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
         * Obtiene el valor de la propiedad applicantid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLICANTID() {
            return applicantid;
        }

        /**
         * Define el valor de la propiedad applicantid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLICANTID(String value) {
            this.applicantid = value;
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
         * Obtiene el valor de la propiedad contractamtlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMTLCY() {
            return contractamtlcy;
        }

        /**
         * Define el valor de la propiedad contractamtlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMTLCY(BigDecimal value) {
            this.contractamtlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad currentavailabilitylcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCURRENTAVAILABILITYLCY() {
            return currentavailabilitylcy;
        }

        /**
         * Define el valor de la propiedad currentavailabilitylcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCURRENTAVAILABILITYLCY(BigDecimal value) {
            this.currentavailabilitylcy = value;
        }

        /**
         * Obtiene el valor de la propiedad localcurrlcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOCALCURRLCY() {
            return localcurrlcy;
        }

        /**
         * Define el valor de la propiedad localcurrlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOCALCURRLCY(String value) {
            this.localcurrlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad hasopenclaim.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHASOPENCLAIM() {
            return hasopenclaim;
        }

        /**
         * Define el valor de la propiedad hasopenclaim.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHASOPENCLAIM(String value) {
            this.hasopenclaim = value;
        }

    }

}
