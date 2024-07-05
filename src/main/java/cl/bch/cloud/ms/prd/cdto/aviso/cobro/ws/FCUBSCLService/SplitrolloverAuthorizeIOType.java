
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Splitrollover-Authorize-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Splitrollover-Authorize-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SPLIT_TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Splitrollover-Authorize-IO-Type", propOrder = {
    "splittxnrefno"
})
public class SplitrolloverAuthorizeIOType {

    @XmlElement(name = "SPLIT_TXN_REF_NO")
    protected String splittxnrefno;

    /**
     * Obtiene el valor de la propiedad splittxnrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPLITTXNREFNO() {
        return splittxnrefno;
    }

    /**
     * Define el valor de la propiedad splittxnrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPLITTXNREFNO(String value) {
        this.splittxnrefno = value;
    }

}
