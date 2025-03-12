
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.infra.mci.errordetails.v._6;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para details complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="details">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="fault" type="{http://osb.bancochile.cl/ent/bch/infra/mci/errorDetails/v/6}fault" minOccurs="0"/>
 *         <element name="fechaHoraInicioTrx" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}FechaHora"/>
 *         <element name="fechaHoraFinTrx" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}FechaHora"/>
 *         <element name="idTransaccionNegocio" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="errorCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="errorList" type="{http://osb.bancochile.cl/ent/bch/infra/mci/errorDetails/v/6}errorList" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "details", propOrder = {
    "fault",
    "fechaHoraInicioTrx",
    "fechaHoraFinTrx",
    "idTransaccionNegocio",
    "errorCode",
    "errorList"
})
public class Details {

    protected Fault fault;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaHoraInicioTrx;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaHoraFinTrx;
    @XmlElement(required = true)
    protected String idTransaccionNegocio;
    @XmlElement(required = true)
    protected String errorCode;
    protected ErrorList errorList;

    /**
     * Obtiene el valor de la propiedad fault.
     * 
     * @return
     *     possible object is
     *     {@link Fault }
     *     
     */
    public Fault getFault() {
        return fault;
    }

    /**
     * Define el valor de la propiedad fault.
     * 
     * @param value
     *     allowed object is
     *     {@link Fault }
     *     
     */
    public void setFault(Fault value) {
        this.fault = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaHoraInicioTrx.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaHoraInicioTrx() {
        return fechaHoraInicioTrx;
    }

    /**
     * Define el valor de la propiedad fechaHoraInicioTrx.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaHoraInicioTrx(XMLGregorianCalendar value) {
        this.fechaHoraInicioTrx = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaHoraFinTrx.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaHoraFinTrx() {
        return fechaHoraFinTrx;
    }

    /**
     * Define el valor de la propiedad fechaHoraFinTrx.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaHoraFinTrx(XMLGregorianCalendar value) {
        this.fechaHoraFinTrx = value;
    }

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
     * Obtiene el valor de la propiedad errorCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Define el valor de la propiedad errorCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setErrorCode(String value) {
        this.errorCode = value;
    }

    /**
     * Obtiene el valor de la propiedad errorList.
     * 
     * @return
     *     possible object is
     *     {@link ErrorList }
     *     
     */
    public ErrorList getErrorList() {
        return errorList;
    }

    /**
     * Define el valor de la propiedad errorList.
     * 
     * @param value
     *     allowed object is
     *     {@link ErrorList }
     *     
     */
    public void setErrorList(ErrorList value) {
        this.errorList = value;
    }

}
