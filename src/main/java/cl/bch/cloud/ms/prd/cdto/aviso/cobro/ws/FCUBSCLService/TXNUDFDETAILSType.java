
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TXNUDFDETAILSType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TXNUDFDETAILSType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="FLDVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TXNUDFDETAILSType", propOrder = {
    "fldname",
    "fldval"
})
public class TXNUDFDETAILSType {

    @XmlElement(name = "FLDNAME", required = true)
    protected String fldname;
    @XmlElement(name = "FLDVAL")
    protected String fldval;

    /**
     * Obtiene el valor de la propiedad fldname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDNAME() {
        return fldname;
    }

    /**
     * Define el valor de la propiedad fldname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDNAME(String value) {
        this.fldname = value;
    }

    /**
     * Obtiene el valor de la propiedad fldval.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDVAL() {
        return fldval;
    }

    /**
     * Define el valor de la propiedad fldval.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDVAL(String value) {
        this.fldval = value;
    }

}
