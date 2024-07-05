
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CLDPINSM-Delete-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLDPINSM-Delete-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTIVATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="ACCOUNT_NUM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CLDPINSM-Delete-IO-Type", propOrder = {
    "activationdate",
    "accountnum"
})
public class CLDPINSMDeleteIOType {

    @XmlElement(name = "ACTIVATION_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar activationdate;
    @XmlElement(name = "ACCOUNT_NUM", required = true)
    protected String accountnum;

    /**
     * Obtiene el valor de la propiedad activationdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getACTIVATIONDATE() {
        return activationdate;
    }

    /**
     * Define el valor de la propiedad activationdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setACTIVATIONDATE(XMLGregorianCalendar value) {
        this.activationdate = value;
    }

    /**
     * Obtiene el valor de la propiedad accountnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUM() {
        return accountnum;
    }

    /**
     * Define el valor de la propiedad accountnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUM(String value) {
        this.accountnum = value;
    }

}
