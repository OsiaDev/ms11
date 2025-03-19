
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi;

import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Credito complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="Credito">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="numeroCredito" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="fechaOperacion" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}Fecha"/>
 *         <element name="sucursalOperacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fechaVencimientoOriginal" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}Fecha"/>
 *         <element name="fechaVencimientoNueva" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}Fecha" minOccurs="0"/>
 *         <element name="fechaPrimerVencimientoNueva" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}Fecha"/>
 *         <element name="valorTasa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="oficinaCuentaCorriente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cuentaCorriente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="componenteCuota" type="{http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRq/mpi}ComponenteCuota" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Credito", propOrder = {
    "numeroCredito",
    "fechaOperacion",
    "sucursalOperacion",
    "fechaVencimientoOriginal",
    "fechaVencimientoNueva",
    "fechaPrimerVencimientoNueva",
    "valorTasa",
    "oficinaCuentaCorriente",
    "cuentaCorriente",
    "componenteCuota"
})
public class Credito {

    /**
     * Numero Credito
     * 
     */
    @XmlElement(required = true)
    protected String numeroCredito;
    /**
     * Fecha Operacion
     * 
     */
    @XmlElement(required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fechaOperacion;
    /**
     * Sucursal Operacion
     * 
     */
    protected String sucursalOperacion;
    /**
     * Fecha Vencimiento Original
     * 
     */
    @XmlElement(required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fechaVencimientoOriginal;
    /**
     * Fecha Vencimiento Nueva
     * 
     */
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fechaVencimientoNueva;
    /**
     * fecha Primer Vencimiento Nueva
     * 
     */
    @XmlElement(required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fechaPrimerVencimientoNueva;
    /**
     * Valor Tasa
     * 
     */
    protected String valorTasa;
    /**
     * oficina Cuenta Corriente
     * 
     */
    protected String oficinaCuentaCorriente;
    /**
     * cuenta Corriente
     * 
     */
    protected String cuentaCorriente;
    /**
     * Componente Cuota
     * 
     */
    protected List<ComponenteCuota> componenteCuota;

    /**
     * Numero Credito
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroCredito() {
        return numeroCredito;
    }

    /**
     * Define el valor de la propiedad numeroCredito.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getNumeroCredito()
     */
    public void setNumeroCredito(String value) {
        this.numeroCredito = value;
    }

    /**
     * Fecha Operacion
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaOperacion() {
        return fechaOperacion;
    }

    /**
     * Define el valor de la propiedad fechaOperacion.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     * @see #getFechaOperacion()
     */
    public void setFechaOperacion(XMLGregorianCalendar value) {
        this.fechaOperacion = value;
    }

    /**
     * Sucursal Operacion
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSucursalOperacion() {
        return sucursalOperacion;
    }

    /**
     * Define el valor de la propiedad sucursalOperacion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getSucursalOperacion()
     */
    public void setSucursalOperacion(String value) {
        this.sucursalOperacion = value;
    }

    /**
     * Fecha Vencimiento Original
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaVencimientoOriginal() {
        return fechaVencimientoOriginal;
    }

    /**
     * Define el valor de la propiedad fechaVencimientoOriginal.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     * @see #getFechaVencimientoOriginal()
     */
    public void setFechaVencimientoOriginal(XMLGregorianCalendar value) {
        this.fechaVencimientoOriginal = value;
    }

    /**
     * Fecha Vencimiento Nueva
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaVencimientoNueva() {
        return fechaVencimientoNueva;
    }

    /**
     * Define el valor de la propiedad fechaVencimientoNueva.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     * @see #getFechaVencimientoNueva()
     */
    public void setFechaVencimientoNueva(XMLGregorianCalendar value) {
        this.fechaVencimientoNueva = value;
    }

    /**
     * fecha Primer Vencimiento Nueva
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaPrimerVencimientoNueva() {
        return fechaPrimerVencimientoNueva;
    }

    /**
     * Define el valor de la propiedad fechaPrimerVencimientoNueva.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     * @see #getFechaPrimerVencimientoNueva()
     */
    public void setFechaPrimerVencimientoNueva(XMLGregorianCalendar value) {
        this.fechaPrimerVencimientoNueva = value;
    }

    /**
     * Valor Tasa
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValorTasa() {
        return valorTasa;
    }

    /**
     * Define el valor de la propiedad valorTasa.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getValorTasa()
     */
    public void setValorTasa(String value) {
        this.valorTasa = value;
    }

    /**
     * oficina Cuenta Corriente
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOficinaCuentaCorriente() {
        return oficinaCuentaCorriente;
    }

    /**
     * Define el valor de la propiedad oficinaCuentaCorriente.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getOficinaCuentaCorriente()
     */
    public void setOficinaCuentaCorriente(String value) {
        this.oficinaCuentaCorriente = value;
    }

    /**
     * cuenta Corriente
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCuentaCorriente() {
        return cuentaCorriente;
    }

    /**
     * Define el valor de la propiedad cuentaCorriente.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getCuentaCorriente()
     */
    public void setCuentaCorriente(String value) {
        this.cuentaCorriente = value;
    }

    /**
     * Componente Cuota
     * 
     * Gets the value of the componenteCuota property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the componenteCuota property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getComponenteCuota().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ComponenteCuota }
     * </p>
     * 
     * 
     * @return
     *     The value of the componenteCuota property.
     */
    public List<ComponenteCuota> getComponenteCuota() {
        if (componenteCuota == null) {
            componenteCuota = new ArrayList<>();
        }
        return this.componenteCuota;
    }

}
