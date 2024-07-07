
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para SaveCLAdhocIO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SaveCLAdhocIO">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CHGINCURDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REASON" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="INTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CRACC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SaveCLAdhocIO", propOrder = {
    "accno",
    "brn",
    "comp",
    "chgincurdt",
    "reason",
    "amt",
    "chgtype",
    "intrefno",
    "cracc",
    "ccy",
    "exchrt",
    "authstat"
})
public class SaveCLAdhocIO {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "COMP", required = true)
    protected String comp;
    @XmlElement(name = "CHGINCURDT")
    protected String chgincurdt;
    @XmlElement(name = "REASON", required = true)
    protected String reason;
    @XmlElement(name = "AMT")
    protected String amt;
    @XmlElement(name = "CHGTYPE", required = true)
    protected String chgtype;
    @XmlElement(name = "INTREFNO", required = true)
    protected String intrefno;
    @XmlElement(name = "CRACC", required = true)
    protected String cracc;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "EXCHRT")
    protected String exchrt;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;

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
     * Obtiene el valor de la propiedad comp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMP() {
        return comp;
    }

    /**
     * Define el valor de la propiedad comp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMP(String value) {
        this.comp = value;
    }

    /**
     * Obtiene el valor de la propiedad chgincurdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGINCURDT() {
        return chgincurdt;
    }

    /**
     * Define el valor de la propiedad chgincurdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGINCURDT(String value) {
        this.chgincurdt = value;
    }

    /**
     * Obtiene el valor de la propiedad reason.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREASON() {
        return reason;
    }

    /**
     * Define el valor de la propiedad reason.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREASON(String value) {
        this.reason = value;
    }

    /**
     * Obtiene el valor de la propiedad amt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMT() {
        return amt;
    }

    /**
     * Define el valor de la propiedad amt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMT(String value) {
        this.amt = value;
    }

    /**
     * Obtiene el valor de la propiedad chgtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGTYPE() {
        return chgtype;
    }

    /**
     * Define el valor de la propiedad chgtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGTYPE(String value) {
        this.chgtype = value;
    }

    /**
     * Obtiene el valor de la propiedad intrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTREFNO() {
        return intrefno;
    }

    /**
     * Define el valor de la propiedad intrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTREFNO(String value) {
        this.intrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad cracc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRACC() {
        return cracc;
    }

    /**
     * Define el valor de la propiedad cracc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRACC(String value) {
        this.cracc = value;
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
     * Obtiene el valor de la propiedad exchrt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXCHRT() {
        return exchrt;
    }

    /**
     * Define el valor de la propiedad exchrt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXCHRT(String value) {
        this.exchrt = value;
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

}
