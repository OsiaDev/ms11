
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RenovarCreditoRq complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RenovarCreditoRq">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="credito" type="{http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRq/mpi}Credito"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RenovarCreditoRq", propOrder = {
    "credito"
})
public class RenovarCreditoRq {

    /**
     * Componente Credito
     * 
     */
    @XmlElement(required = true)
    protected Credito credito;

    /**
     * Componente Credito
     * 
     * @return
     *     possible object is
     *     {@link Credito }
     *     
     */
    public Credito getCredito() {
        return credito;
    }

    /**
     * Define el valor de la propiedad credito.
     * 
     * @param value
     *     allowed object is
     *     {@link Credito }
     *     
     * @see #getCredito()
     */
    public void setCredito(Credito value) {
        this.credito = value;
    }

}
