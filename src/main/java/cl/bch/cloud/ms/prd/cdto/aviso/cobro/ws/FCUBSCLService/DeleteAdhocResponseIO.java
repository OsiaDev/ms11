
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DeleteAdhocResponseIO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="DeleteAdhocResponseIO">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="INTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CHGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CHGINCURDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DeleteAdhocResponseIO", propOrder = {
    "accno",
    "brn",
    "intrefno",
    "comp",
    "chgtype",
    "chgincurdt",
    "ccy",
    "amt"
})
public class DeleteAdhocResponseIO {

    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "INTREFNO")
    protected String intrefno;
    @XmlElement(name = "COMP", required = true)
    protected String comp;
    @XmlElement(name = "CHGTYPE", required = true)
    protected String chgtype;
    @XmlElement(name = "CHGINCURDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar chgincurdt;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "AMT")
    protected BigDecimal amt;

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
     * Obtiene el valor de la propiedad chgincurdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCHGINCURDT() {
        return chgincurdt;
    }

    /**
     * Define el valor de la propiedad chgincurdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCHGINCURDT(XMLGregorianCalendar value) {
        this.chgincurdt = value;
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
     * Obtiene el valor de la propiedad amt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMT() {
        return amt;
    }

    /**
     * Define el valor de la propiedad amt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMT(BigDecimal value) {
        this.amt = value;
    }

}
