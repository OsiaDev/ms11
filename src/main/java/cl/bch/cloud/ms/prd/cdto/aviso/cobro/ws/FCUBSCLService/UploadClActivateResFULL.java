
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para UploadClActivateRes-FULL complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="UploadClActivateRes-FULL">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMOUNTFIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PRDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMOUNTDIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="STOPACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "UploadClActivateRes-FULL", propOrder = {
    "accno",
    "brn",
    "isavail",
    "curr",
    "appnum",
    "custid",
    "amountfin",
    "prdcode",
    "prdcat",
    "bookdt",
    "valdt",
    "matdt",
    "altaccno",
    "authstat",
    "amountdis",
    "stopacc",
    "makerid"
})
public class UploadClActivateResFULL {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ISAVAIL")
    protected String isavail;
    @XmlElement(name = "CURR")
    protected String curr;
    @XmlElement(name = "APPNUM")
    protected String appnum;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "AMOUNTFIN")
    protected BigDecimal amountfin;
    @XmlElement(name = "PRDCODE")
    protected String prdcode;
    @XmlElement(name = "PRDCAT")
    protected String prdcat;
    @XmlElement(name = "BOOKDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "VALDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "ALTACCNO", required = true)
    protected String altaccno;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "AMOUNTDIS")
    protected BigDecimal amountdis;
    @XmlElement(name = "STOPACC")
    protected String stopacc;
    @XmlElement(name = "MAKERID")
    protected String makerid;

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
     * Obtiene el valor de la propiedad isavail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISAVAIL() {
        return isavail;
    }

    /**
     * Define el valor de la propiedad isavail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISAVAIL(String value) {
        this.isavail = value;
    }

    /**
     * Obtiene el valor de la propiedad curr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURR() {
        return curr;
    }

    /**
     * Define el valor de la propiedad curr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURR(String value) {
        this.curr = value;
    }

    /**
     * Obtiene el valor de la propiedad appnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPNUM() {
        return appnum;
    }

    /**
     * Define el valor de la propiedad appnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPNUM(String value) {
        this.appnum = value;
    }

    /**
     * Obtiene el valor de la propiedad custid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTID() {
        return custid;
    }

    /**
     * Define el valor de la propiedad custid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTID(String value) {
        this.custid = value;
    }

    /**
     * Obtiene el valor de la propiedad amountfin.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNTFIN() {
        return amountfin;
    }

    /**
     * Define el valor de la propiedad amountfin.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNTFIN(BigDecimal value) {
        this.amountfin = value;
    }

    /**
     * Obtiene el valor de la propiedad prdcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCODE() {
        return prdcode;
    }

    /**
     * Define el valor de la propiedad prdcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCODE(String value) {
        this.prdcode = value;
    }

    /**
     * Obtiene el valor de la propiedad prdcat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCAT() {
        return prdcat;
    }

    /**
     * Define el valor de la propiedad prdcat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCAT(String value) {
        this.prdcat = value;
    }

    /**
     * Obtiene el valor de la propiedad bookdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBOOKDT() {
        return bookdt;
    }

    /**
     * Define el valor de la propiedad bookdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBOOKDT(XMLGregorianCalendar value) {
        this.bookdt = value;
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
     * Obtiene el valor de la propiedad matdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATDT() {
        return matdt;
    }

    /**
     * Define el valor de la propiedad matdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATDT(XMLGregorianCalendar value) {
        this.matdt = value;
    }

    /**
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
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
     * Obtiene el valor de la propiedad amountdis.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNTDIS() {
        return amountdis;
    }

    /**
     * Define el valor de la propiedad amountdis.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNTDIS(BigDecimal value) {
        this.amountdis = value;
    }

    /**
     * Obtiene el valor de la propiedad stopacc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPACC() {
        return stopacc;
    }

    /**
     * Define el valor de la propiedad stopacc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPACC(String value) {
        this.stopacc = value;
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
