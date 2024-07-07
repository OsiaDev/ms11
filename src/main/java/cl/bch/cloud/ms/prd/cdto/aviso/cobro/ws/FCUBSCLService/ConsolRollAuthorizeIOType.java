
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ConsolRoll-Authorize-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ConsolRoll-Authorize-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONSOL_TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsolRoll-Authorize-IO-Type", propOrder = {
    "consoltxnrefno"
})
public class ConsolRollAuthorizeIOType {

    @XmlElement(name = "CONSOL_TXN_REF_NO")
    protected String consoltxnrefno;

    /**
     * Obtiene el valor de la propiedad consoltxnrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONSOLTXNREFNO() {
        return consoltxnrefno;
    }

    /**
     * Define el valor de la propiedad consoltxnrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONSOLTXNREFNO(String value) {
        this.consoltxnrefno = value;
    }

}
