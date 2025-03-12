
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditors.mpi;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Respuesta complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="Respuesta">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="credito" type="{http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRs/mpi}Credito" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Respuesta", propOrder = {
    "credito"
})
public class Respuesta {

    /**
     * Credito
     * 
     */
    protected Credito credito;

    /**
     * Credito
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
