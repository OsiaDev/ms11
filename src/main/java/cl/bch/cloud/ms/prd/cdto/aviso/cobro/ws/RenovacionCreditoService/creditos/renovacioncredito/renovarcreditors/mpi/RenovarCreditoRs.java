
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditors.mpi;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RenovarCreditoRs complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RenovarCreditoRs">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="codigoRespuesta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="glosaRespuesta" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="respuesta" type="{http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRs/mpi}Respuesta" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RenovarCreditoRs", propOrder = {
    "codigoRespuesta",
    "glosaRespuesta",
    "respuesta"
})
public class RenovarCreditoRs {

    /**
     * Codigo de la Respuesta.
     * 
     */
    @XmlElement(required = true)
    protected String codigoRespuesta;
    /**
     * Descripcion de la respuesta.
     * 
     */
    @XmlElement(required = true)
    protected String glosaRespuesta;
    /**
     * Contenedor Respuesta.
     * 
     */
    protected Respuesta respuesta;

    /**
     * Codigo de la Respuesta.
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
     * Descripcion de la respuesta.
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

    /**
     * Contenedor Respuesta.
     * 
     * @return
     *     possible object is
     *     {@link Respuesta }
     *     
     */
    public Respuesta getRespuesta() {
        return respuesta;
    }

    /**
     * Define el valor de la propiedad respuesta.
     * 
     * @param value
     *     allowed object is
     *     {@link Respuesta }
     *     
     * @see #getRespuesta()
     */
    public void setRespuesta(Respuesta value) {
        this.respuesta = value;
    }

}
