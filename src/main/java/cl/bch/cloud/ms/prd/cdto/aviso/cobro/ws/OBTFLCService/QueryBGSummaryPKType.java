
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryBGSummary-PK-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="QueryBGSummary-PK-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ARCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryBGSummary-PK-Type", propOrder = {
    "archtype"
})
public class QueryBGSummaryPKType {

    @XmlElement(name = "ARCHTYPE")
    protected String archtype;

    /**
     * Obtiene el valor de la propiedad archtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getARCHTYPE() {
        return archtype;
    }

    /**
     * Define el valor de la propiedad archtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setARCHTYPE(String value) {
        this.archtype = value;
    }

}
