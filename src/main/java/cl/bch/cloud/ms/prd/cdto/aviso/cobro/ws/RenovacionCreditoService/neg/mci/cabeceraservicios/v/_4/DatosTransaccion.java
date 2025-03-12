
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.neg.mci.cabeceraservicios.v._4;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.*;

import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para DatosTransaccion complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="DatosTransaccion">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="idTransaccionNegocio" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio"/>
 *         <element name="internalCode" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio" minOccurs="0"/>
 *         <element name="fechaHora" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
 *         <element name="idCanal" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio"/>
 *         <element name="numeroSucursal" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio" minOccurs="0"/>
 *         <element name="prioridad" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DatosTransaccion", propOrder = {
    "idTransaccionNegocio",
    "internalCode",
    "fechaHora",
    "idCanal",
    "numeroSucursal",
    "prioridad"
})
public class DatosTransaccion {

    @XmlElement(required = true)
    protected String idTransaccionNegocio;
    protected String internalCode;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaHora;
    @XmlElement(required = true)
    protected String idCanal;
    protected String numeroSucursal;
    @XmlElementRef(name = "prioridad", namespace = "http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", type = JAXBElement.class, required = false)
    protected JAXBElement<String> prioridad;

    /**
     * Obtiene el valor de la propiedad idTransaccionNegocio.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdTransaccionNegocio() {
        return idTransaccionNegocio;
    }

    /**
     * Define el valor de la propiedad idTransaccionNegocio.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdTransaccionNegocio(String value) {
        this.idTransaccionNegocio = value;
    }

    /**
     * Obtiene el valor de la propiedad internalCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInternalCode() {
        return internalCode;
    }

    /**
     * Define el valor de la propiedad internalCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInternalCode(String value) {
        this.internalCode = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaHora.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaHora() {
        return fechaHora;
    }

    /**
     * Define el valor de la propiedad fechaHora.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaHora(XMLGregorianCalendar value) {
        this.fechaHora = value;
    }

    /**
     * Obtiene el valor de la propiedad idCanal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdCanal() {
        return idCanal;
    }

    /**
     * Define el valor de la propiedad idCanal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdCanal(String value) {
        this.idCanal = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroSucursal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroSucursal() {
        return numeroSucursal;
    }

    /**
     * Define el valor de la propiedad numeroSucursal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroSucursal(String value) {
        this.numeroSucursal = value;
    }

    /**
     * Obtiene el valor de la propiedad prioridad.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPrioridad() {
        return prioridad;
    }

    /**
     * Define el valor de la propiedad prioridad.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPrioridad(JAXBElement<String> value) {
        this.prioridad = value;
    }

}
