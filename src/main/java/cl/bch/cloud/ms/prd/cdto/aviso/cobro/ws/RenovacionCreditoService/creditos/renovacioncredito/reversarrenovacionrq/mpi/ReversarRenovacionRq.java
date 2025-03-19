
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ReversarRenovacionRq complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="ReversarRenovacionRq">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="transaccionIdReversar" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReversarRenovacionRq", propOrder = {
    "transaccionIdReversar"
})
public class ReversarRenovacionRq {

    /**
     * Id transaccion que se debe reversar
     * 
     */
    @XmlElement(required = true)
    protected String transaccionIdReversar;

    /**
     * Id transaccion que se debe reversar
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransaccionIdReversar() {
        return transaccionIdReversar;
    }

    /**
     * Define el valor de la propiedad transaccionIdReversar.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getTransaccionIdReversar()
     */
    public void setTransaccionIdReversar(String value) {
        this.transaccionIdReversar = value;
    }

}
