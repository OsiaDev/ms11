
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ProdRestr-Delete-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ProdRestr-Delete-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProdRestr-Delete-IO-Type", propOrder = {
    "prdcode"
})
public class ProdRestrDeleteIOType {

    @XmlElement(name = "PRDCODE", required = true)
    protected String prdcode;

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

}
