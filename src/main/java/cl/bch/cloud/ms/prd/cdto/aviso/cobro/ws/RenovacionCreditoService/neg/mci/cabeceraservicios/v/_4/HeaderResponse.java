
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.neg.mci.cabeceraservicios.v._4;

import jakarta.xml.bind.annotation.*;

import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para HeaderResponse complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="HeaderResponse">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="idTransaccionNegocio" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio"/>
 *         <element name="fechaInicioTrx" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="fechaFinTrx" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="internalCode" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HeaderResponse", propOrder = {
    "idTransaccionNegocio",
    "fechaInicioTrx",
    "fechaFinTrx",
    "internalCode"
})
public class HeaderResponse {

    @XmlElement(required = true)
    protected String idTransaccionNegocio;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaInicioTrx;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaFinTrx;
    protected String internalCode;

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
     * Obtiene el valor de la propiedad fechaInicioTrx.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaInicioTrx() {
        return fechaInicioTrx;
    }

    /**
     * Define el valor de la propiedad fechaInicioTrx.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaInicioTrx(XMLGregorianCalendar value) {
        this.fechaInicioTrx = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaFinTrx.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaFinTrx() {
        return fechaFinTrx;
    }

    /**
     * Define el valor de la propiedad fechaFinTrx.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaFinTrx(XMLGregorianCalendar value) {
        this.fechaFinTrx = value;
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

}
