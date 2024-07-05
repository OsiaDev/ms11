
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Tax-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Tax-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALIDITY_TILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UDE_ID1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDE_ID2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FROM_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOAN_MAT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOAN_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TAX_BASIS_UF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOTAL_TAX_COLL_UF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TAX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXCHANGE_RATE_CUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXCHANGE_RATE_CUF_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOTAL_MONTHS_CAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CAPITALIZATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LCY_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOTAL_TAX_COLL_CLP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TAX_BASIS_CLP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INTERNAL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHARGE_COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHANGE_LOG_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHANGE_LOG_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Clvw-Bch-Tax" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="L_CUF_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALIDITY_TILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UDE_ID1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDE_ID2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FROM_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LOAN_MAT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TAX_BASIS_UF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TAX_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TAX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHANGE_RATE_CUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHANGE_RATE_CUF_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_MONTHS_CAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CAPITALIZATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LCY_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_TAX_COLL_CLP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOAN_TAX_BASIS_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTERNAL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHANGE_LOG_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHANGE_LOG_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Tax-Full-Type", propOrder = {
    "accountnumber",
    "branchcode",
    "componentname",
    "validitytill",
    "udeid1",
    "udeid2",
    "fromdate",
    "loanmatdate",
    "loanccy",
    "taxbasisuf",
    "totaltaxcolluf",
    "taxrate",
    "exchangeratecuf",
    "exchangeratecuflcy",
    "event",
    "eventseqno",
    "totalmonthscal",
    "capitalization",
    "lcyamt",
    "totaltaxcollclp",
    "taxbasisclp",
    "internalrefno",
    "chargecomp",
    "changelogno",
    "changelogdate",
    "status",
    "clvwBchTax"
})
public class TaxFullType {

    @XmlElement(name = "ACCOUNT_NUMBER")
    protected String accountnumber;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "COMPONENT_NAME")
    protected String componentname;
    @XmlElement(name = "VALIDITY_TILL")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar validitytill;
    @XmlElement(name = "UDE_ID1")
    protected String udeid1;
    @XmlElement(name = "UDE_ID2")
    protected String udeid2;
    @XmlElement(name = "FROM_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromdate;
    @XmlElement(name = "LOAN_MAT_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar loanmatdate;
    @XmlElement(name = "LOAN_CCY")
    protected String loanccy;
    @XmlElement(name = "TAX_BASIS_UF")
    protected BigDecimal taxbasisuf;
    @XmlElement(name = "TOTAL_TAX_COLL_UF")
    protected BigDecimal totaltaxcolluf;
    @XmlElement(name = "TAX_RATE")
    protected BigDecimal taxrate;
    @XmlElement(name = "EXCHANGE_RATE_CUF")
    protected BigDecimal exchangeratecuf;
    @XmlElement(name = "EXCHANGE_RATE_CUF_LCY")
    protected BigDecimal exchangeratecuflcy;
    @XmlElement(name = "EVENT")
    protected String event;
    @XmlElement(name = "EVENT_SEQ_NO")
    protected BigDecimal eventseqno;
    @XmlElement(name = "TOTAL_MONTHS_CAL")
    protected BigDecimal totalmonthscal;
    @XmlElement(name = "CAPITALIZATION")
    protected String capitalization;
    @XmlElement(name = "LCY_AMT")
    protected BigDecimal lcyamt;
    @XmlElement(name = "TOTAL_TAX_COLL_CLP")
    protected BigDecimal totaltaxcollclp;
    @XmlElement(name = "TAX_BASIS_CLP")
    protected BigDecimal taxbasisclp;
    @XmlElement(name = "INTERNAL_REF_NO")
    protected String internalrefno;
    @XmlElement(name = "CHARGE_COMP")
    protected String chargecomp;
    @XmlElement(name = "CHANGE_LOG_NO")
    protected BigDecimal changelogno;
    @XmlElement(name = "CHANGE_LOG_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar changelogdate;
    @XmlElement(name = "STATUS")
    protected String status;
    @XmlElement(name = "Clvw-Bch-Tax")
    protected TaxFullType.ClvwBchTax clvwBchTax;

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
     * Obtiene el valor de la propiedad componentname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMPONENTNAME() {
        return componentname;
    }

    /**
     * Define el valor de la propiedad componentname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMPONENTNAME(String value) {
        this.componentname = value;
    }

    /**
     * Obtiene el valor de la propiedad validitytill.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALIDITYTILL() {
        return validitytill;
    }

    /**
     * Define el valor de la propiedad validitytill.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALIDITYTILL(XMLGregorianCalendar value) {
        this.validitytill = value;
    }

    /**
     * Obtiene el valor de la propiedad udeid1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEID1() {
        return udeid1;
    }

    /**
     * Define el valor de la propiedad udeid1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEID1(String value) {
        this.udeid1 = value;
    }

    /**
     * Obtiene el valor de la propiedad udeid2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEID2() {
        return udeid2;
    }

    /**
     * Define el valor de la propiedad udeid2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEID2(String value) {
        this.udeid2 = value;
    }

    /**
     * Obtiene el valor de la propiedad fromdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMDATE() {
        return fromdate;
    }

    /**
     * Define el valor de la propiedad fromdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMDATE(XMLGregorianCalendar value) {
        this.fromdate = value;
    }

    /**
     * Obtiene el valor de la propiedad loanmatdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLOANMATDATE() {
        return loanmatdate;
    }

    /**
     * Define el valor de la propiedad loanmatdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLOANMATDATE(XMLGregorianCalendar value) {
        this.loanmatdate = value;
    }

    /**
     * Obtiene el valor de la propiedad loanccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANCCY() {
        return loanccy;
    }

    /**
     * Define el valor de la propiedad loanccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANCCY(String value) {
        this.loanccy = value;
    }

    /**
     * Obtiene el valor de la propiedad taxbasisuf.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTAXBASISUF() {
        return taxbasisuf;
    }

    /**
     * Define el valor de la propiedad taxbasisuf.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTAXBASISUF(BigDecimal value) {
        this.taxbasisuf = value;
    }

    /**
     * Obtiene el valor de la propiedad totaltaxcolluf.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALTAXCOLLUF() {
        return totaltaxcolluf;
    }

    /**
     * Define el valor de la propiedad totaltaxcolluf.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALTAXCOLLUF(BigDecimal value) {
        this.totaltaxcolluf = value;
    }

    /**
     * Obtiene el valor de la propiedad taxrate.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTAXRATE() {
        return taxrate;
    }

    /**
     * Define el valor de la propiedad taxrate.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTAXRATE(BigDecimal value) {
        this.taxrate = value;
    }

    /**
     * Obtiene el valor de la propiedad exchangeratecuf.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEXCHANGERATECUF() {
        return exchangeratecuf;
    }

    /**
     * Define el valor de la propiedad exchangeratecuf.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEXCHANGERATECUF(BigDecimal value) {
        this.exchangeratecuf = value;
    }

    /**
     * Obtiene el valor de la propiedad exchangeratecuflcy.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEXCHANGERATECUFLCY() {
        return exchangeratecuflcy;
    }

    /**
     * Define el valor de la propiedad exchangeratecuflcy.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEXCHANGERATECUFLCY(BigDecimal value) {
        this.exchangeratecuflcy = value;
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
     * Obtiene el valor de la propiedad totalmonthscal.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALMONTHSCAL() {
        return totalmonthscal;
    }

    /**
     * Define el valor de la propiedad totalmonthscal.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALMONTHSCAL(BigDecimal value) {
        this.totalmonthscal = value;
    }

    /**
     * Obtiene el valor de la propiedad capitalization.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCAPITALIZATION() {
        return capitalization;
    }

    /**
     * Define el valor de la propiedad capitalization.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCAPITALIZATION(String value) {
        this.capitalization = value;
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
     * Obtiene el valor de la propiedad totaltaxcollclp.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALTAXCOLLCLP() {
        return totaltaxcollclp;
    }

    /**
     * Define el valor de la propiedad totaltaxcollclp.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALTAXCOLLCLP(BigDecimal value) {
        this.totaltaxcollclp = value;
    }

    /**
     * Obtiene el valor de la propiedad taxbasisclp.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTAXBASISCLP() {
        return taxbasisclp;
    }

    /**
     * Define el valor de la propiedad taxbasisclp.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTAXBASISCLP(BigDecimal value) {
        this.taxbasisclp = value;
    }

    /**
     * Obtiene el valor de la propiedad internalrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERNALREFNO() {
        return internalrefno;
    }

    /**
     * Define el valor de la propiedad internalrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERNALREFNO(String value) {
        this.internalrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad chargecomp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHARGECOMP() {
        return chargecomp;
    }

    /**
     * Define el valor de la propiedad chargecomp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHARGECOMP(String value) {
        this.chargecomp = value;
    }

    /**
     * Obtiene el valor de la propiedad changelogno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCHANGELOGNO() {
        return changelogno;
    }

    /**
     * Define el valor de la propiedad changelogno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCHANGELOGNO(BigDecimal value) {
        this.changelogno = value;
    }

    /**
     * Obtiene el valor de la propiedad changelogdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCHANGELOGDATE() {
        return changelogdate;
    }

    /**
     * Define el valor de la propiedad changelogdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCHANGELOGDATE(XMLGregorianCalendar value) {
        this.changelogdate = value;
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

    /**
     * Obtiene el valor de la propiedad clvwBchTax.
     * 
     * @return
     *     possible object is
     *     {@link TaxFullType.ClvwBchTax }
     *     
     */
    public TaxFullType.ClvwBchTax getClvwBchTax() {
        return clvwBchTax;
    }

    /**
     * Define el valor de la propiedad clvwBchTax.
     * 
     * @param value
     *     allowed object is
     *     {@link TaxFullType.ClvwBchTax }
     *     
     */
    public void setClvwBchTax(TaxFullType.ClvwBchTax value) {
        this.clvwBchTax = value;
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
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="L_CUF_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALIDITY_TILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UDE_ID1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDE_ID2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FROM_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LOAN_MAT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TAX_BASIS_UF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TAX_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TAX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHANGE_RATE_CUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHANGE_RATE_CUF_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_MONTHS_CAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CAPITALIZATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LCY_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_TAX_COLL_CLP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOAN_TAX_BASIS_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTERNAL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHANGE_LOG_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHANGE_LOG_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "accountnumber",
        "branchcode",
        "lcufccy",
        "loanccy",
        "componentname",
        "validitytill",
        "udeid1",
        "udeid2",
        "fromdate",
        "loanmatdate",
        "taxbasisuf",
        "taxamount",
        "taxrate",
        "exchangeratecuf",
        "exchangeratecuflcy",
        "event",
        "eventseqno",
        "totalmonthscal",
        "capitalization",
        "lcyamt",
        "totaltaxcollclp",
        "loantaxbasisamt",
        "internalrefno",
        "chargecomp",
        "changelogno",
        "changelogdate",
        "status"
    })
    public static class ClvwBchTax {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "L_CUF_CCY")
        protected String lcufccy;
        @XmlElement(name = "LOAN_CCY")
        protected String loanccy;
        @XmlElement(name = "COMPONENT_NAME")
        protected String componentname;
        @XmlElement(name = "VALIDITY_TILL")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar validitytill;
        @XmlElement(name = "UDE_ID1")
        protected String udeid1;
        @XmlElement(name = "UDE_ID2")
        protected String udeid2;
        @XmlElement(name = "FROM_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fromdate;
        @XmlElement(name = "LOAN_MAT_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar loanmatdate;
        @XmlElement(name = "TAX_BASIS_UF")
        protected BigDecimal taxbasisuf;
        @XmlElement(name = "TAX_AMOUNT")
        protected BigDecimal taxamount;
        @XmlElement(name = "TAX_RATE")
        protected BigDecimal taxrate;
        @XmlElement(name = "EXCHANGE_RATE_CUF")
        protected BigDecimal exchangeratecuf;
        @XmlElement(name = "EXCHANGE_RATE_CUF_LCY")
        protected BigDecimal exchangeratecuflcy;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "TOTAL_MONTHS_CAL")
        protected BigDecimal totalmonthscal;
        @XmlElement(name = "CAPITALIZATION")
        protected String capitalization;
        @XmlElement(name = "LCY_AMT")
        protected BigDecimal lcyamt;
        @XmlElement(name = "TOTAL_TAX_COLL_CLP")
        protected BigDecimal totaltaxcollclp;
        @XmlElement(name = "LOAN_TAX_BASIS_AMT")
        protected BigDecimal loantaxbasisamt;
        @XmlElement(name = "INTERNAL_REF_NO")
        protected String internalrefno;
        @XmlElement(name = "CHARGE_COMP")
        protected String chargecomp;
        @XmlElement(name = "CHANGE_LOG_NO")
        protected BigDecimal changelogno;
        @XmlElement(name = "CHANGE_LOG_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar changelogdate;
        @XmlElement(name = "STATUS")
        protected String status;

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
         * Obtiene el valor de la propiedad lcufccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCUFCCY() {
            return lcufccy;
        }

        /**
         * Define el valor de la propiedad lcufccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCUFCCY(String value) {
            this.lcufccy = value;
        }

        /**
         * Obtiene el valor de la propiedad loanccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANCCY() {
            return loanccy;
        }

        /**
         * Define el valor de la propiedad loanccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANCCY(String value) {
            this.loanccy = value;
        }

        /**
         * Obtiene el valor de la propiedad componentname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENTNAME() {
            return componentname;
        }

        /**
         * Define el valor de la propiedad componentname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENTNAME(String value) {
            this.componentname = value;
        }

        /**
         * Obtiene el valor de la propiedad validitytill.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALIDITYTILL() {
            return validitytill;
        }

        /**
         * Define el valor de la propiedad validitytill.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALIDITYTILL(XMLGregorianCalendar value) {
            this.validitytill = value;
        }

        /**
         * Obtiene el valor de la propiedad udeid1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEID1() {
            return udeid1;
        }

        /**
         * Define el valor de la propiedad udeid1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEID1(String value) {
            this.udeid1 = value;
        }

        /**
         * Obtiene el valor de la propiedad udeid2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEID2() {
            return udeid2;
        }

        /**
         * Define el valor de la propiedad udeid2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEID2(String value) {
            this.udeid2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fromdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFROMDATE() {
            return fromdate;
        }

        /**
         * Define el valor de la propiedad fromdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFROMDATE(XMLGregorianCalendar value) {
            this.fromdate = value;
        }

        /**
         * Obtiene el valor de la propiedad loanmatdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLOANMATDATE() {
            return loanmatdate;
        }

        /**
         * Define el valor de la propiedad loanmatdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLOANMATDATE(XMLGregorianCalendar value) {
            this.loanmatdate = value;
        }

        /**
         * Obtiene el valor de la propiedad taxbasisuf.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXBASISUF() {
            return taxbasisuf;
        }

        /**
         * Define el valor de la propiedad taxbasisuf.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXBASISUF(BigDecimal value) {
            this.taxbasisuf = value;
        }

        /**
         * Obtiene el valor de la propiedad taxamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXAMOUNT() {
            return taxamount;
        }

        /**
         * Define el valor de la propiedad taxamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXAMOUNT(BigDecimal value) {
            this.taxamount = value;
        }

        /**
         * Obtiene el valor de la propiedad taxrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXRATE() {
            return taxrate;
        }

        /**
         * Define el valor de la propiedad taxrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXRATE(BigDecimal value) {
            this.taxrate = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangeratecuf.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATECUF() {
            return exchangeratecuf;
        }

        /**
         * Define el valor de la propiedad exchangeratecuf.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATECUF(BigDecimal value) {
            this.exchangeratecuf = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangeratecuflcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATECUFLCY() {
            return exchangeratecuflcy;
        }

        /**
         * Define el valor de la propiedad exchangeratecuflcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATECUFLCY(BigDecimal value) {
            this.exchangeratecuflcy = value;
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
         * Obtiene el valor de la propiedad totalmonthscal.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALMONTHSCAL() {
            return totalmonthscal;
        }

        /**
         * Define el valor de la propiedad totalmonthscal.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALMONTHSCAL(BigDecimal value) {
            this.totalmonthscal = value;
        }

        /**
         * Obtiene el valor de la propiedad capitalization.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCAPITALIZATION() {
            return capitalization;
        }

        /**
         * Define el valor de la propiedad capitalization.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCAPITALIZATION(String value) {
            this.capitalization = value;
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
         * Obtiene el valor de la propiedad totaltaxcollclp.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALTAXCOLLCLP() {
            return totaltaxcollclp;
        }

        /**
         * Define el valor de la propiedad totaltaxcollclp.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALTAXCOLLCLP(BigDecimal value) {
            this.totaltaxcollclp = value;
        }

        /**
         * Obtiene el valor de la propiedad loantaxbasisamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANTAXBASISAMT() {
            return loantaxbasisamt;
        }

        /**
         * Define el valor de la propiedad loantaxbasisamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANTAXBASISAMT(BigDecimal value) {
            this.loantaxbasisamt = value;
        }

        /**
         * Obtiene el valor de la propiedad internalrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERNALREFNO() {
            return internalrefno;
        }

        /**
         * Define el valor de la propiedad internalrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERNALREFNO(String value) {
            this.internalrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad chargecomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECOMP() {
            return chargecomp;
        }

        /**
         * Define el valor de la propiedad chargecomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECOMP(String value) {
            this.chargecomp = value;
        }

        /**
         * Obtiene el valor de la propiedad changelogno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHANGELOGNO() {
            return changelogno;
        }

        /**
         * Define el valor de la propiedad changelogno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHANGELOGNO(BigDecimal value) {
            this.changelogno = value;
        }

        /**
         * Obtiene el valor de la propiedad changelogdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCHANGELOGDATE() {
            return changelogdate;
        }

        /**
         * Define el valor de la propiedad changelogdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCHANGELOGDATE(XMLGregorianCalendar value) {
            this.changelogdate = value;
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

}
