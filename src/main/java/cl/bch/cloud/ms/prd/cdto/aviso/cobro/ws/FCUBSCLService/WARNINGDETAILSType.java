
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para WARNINGDETAILSType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="WARNINGDETAILSType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="WCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="WDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "WARNINGDETAILSType", propOrder = {
    "wcode",
    "wdesc"
})
public class WARNINGDETAILSType {

    @XmlElement(name = "WCODE", required = true)
    protected String wcode;
    @XmlElement(name = "WDESC", required = true)
    protected String wdesc;

    /**
     * Obtiene el valor de la propiedad wcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWCODE() {
        return wcode;
    }

    /**
     * Define el valor de la propiedad wcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWCODE(String value) {
        this.wcode = value;
    }

    /**
     * Obtiene el valor de la propiedad wdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWDESC() {
        return wdesc;
    }

    /**
     * Define el valor de la propiedad wdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWDESC(String value) {
        this.wdesc = value;
    }

}
