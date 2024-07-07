
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ManualStatusChange-Authorize-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ManualStatusChange-Authorize-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CURRSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="NEWSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ManualStatusChange-Authorize-IO-Type", propOrder = {
    "accountnumber",
    "brn",
    "esn",
    "effdt",
    "currstat",
    "newstat"
})
public class ManualStatusChangeAuthorizeIOType {

    @XmlElement(name = "ACCOUNT_NUMBER", required = true)
    protected String accountnumber;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "EFFDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdt;
    @XmlElement(name = "CURRSTAT", required = true)
    protected String currstat;
    @XmlElement(name = "NEWSTAT", required = true)
    protected String newstat;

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
     * Obtiene el valor de la propiedad effdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDT() {
        return effdt;
    }

    /**
     * Define el valor de la propiedad effdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDT(XMLGregorianCalendar value) {
        this.effdt = value;
    }

    /**
     * Obtiene el valor de la propiedad currstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRSTAT() {
        return currstat;
    }

    /**
     * Define el valor de la propiedad currstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRSTAT(String value) {
        this.currstat = value;
    }

    /**
     * Obtiene el valor de la propiedad newstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNEWSTAT() {
        return newstat;
    }

    /**
     * Define el valor de la propiedad newstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNEWSTAT(String value) {
        this.newstat = value;
    }

}
