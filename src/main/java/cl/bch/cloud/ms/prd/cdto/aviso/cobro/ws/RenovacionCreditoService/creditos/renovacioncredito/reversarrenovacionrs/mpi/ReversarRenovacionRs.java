
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrs.mpi;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ReversarRenovacionRs complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="ReversarRenovacionRs">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="codigoRespuesta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="glosaRespuesta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReversarRenovacionRs", propOrder = {
    "codigoRespuesta",
    "glosaRespuesta"
})
public class ReversarRenovacionRs {

    /**
     * Codigo Respuesta
     * 
     */
    @XmlElement(required = true)
    protected String codigoRespuesta;
    /**
     * Glosa Respuesta
     * 
     */
    @XmlElement(required = true)
    protected String glosaRespuesta;

    /**
     * Codigo Respuesta
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoRespuesta() {
        return codigoRespuesta;
    }

    /**
     * Define el valor de la propiedad codigoRespuesta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getCodigoRespuesta()
     */
    public void setCodigoRespuesta(String value) {
        this.codigoRespuesta = value;
    }

    /**
     * Glosa Respuesta
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlosaRespuesta() {
        return glosaRespuesta;
    }

    /**
     * Define el valor de la propiedad glosaRespuesta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getGlosaRespuesta()
     */
    public void setGlosaRespuesta(String value) {
        this.glosaRespuesta = value;
    }

}
