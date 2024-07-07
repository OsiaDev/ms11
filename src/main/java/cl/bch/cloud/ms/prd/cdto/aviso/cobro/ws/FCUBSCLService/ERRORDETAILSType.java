
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ERRORDETAILSType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ERRORDETAILSType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ECODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ERRORDETAILSType", propOrder = {
    "ecode",
    "edesc"
})
public class ERRORDETAILSType {

    @XmlElement(name = "ECODE", required = true)
    protected String ecode;
    @XmlElement(name = "EDESC", required = true)
    protected String edesc;

    /**
     * Obtiene el valor de la propiedad ecode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getECODE() {
        return ecode;
    }

    /**
     * Define el valor de la propiedad ecode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setECODE(String value) {
        this.ecode = value;
    }

    /**
     * Obtiene el valor de la propiedad edesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEDESC() {
        return edesc;
    }

    /**
     * Define el valor de la propiedad edesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEDESC(String value) {
        this.edesc = value;
    }

}
