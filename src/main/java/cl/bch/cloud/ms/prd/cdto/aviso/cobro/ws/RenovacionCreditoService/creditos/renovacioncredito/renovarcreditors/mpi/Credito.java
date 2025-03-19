
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditors.mpi;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;

import java.util.ArrayList;
import java.util.List;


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
 *         <element name="numeroCredito" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fechaOperacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="sucursalOperacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fechaVencimientoOriginal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fechaVencimientoNueva" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fechaPrimerVencimientoNueva" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="valorTasa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="oficinaCuentaCorriente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cuentaCorriente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="componenteCuota" type="{http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRs/mpi}ComponenteCuota" maxOccurs="unbounded" minOccurs="0"/>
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
    protected String numeroCredito;
    /**
     * Fecha Operacion
     * 
     */
    protected String fechaOperacion;
    /**
     * Sucursal Operacion
     * 
     */
    protected String sucursalOperacion;
    /**
     * Fecha Vencimiento Original
     * 
     */
    protected String fechaVencimientoOriginal;
    /**
     * Fecha Vencimiento Nueva
     * 
     */
    protected String fechaVencimientoNueva;
    /**
     * Fecha Primer Vencimiento Nueva
     * 
     */
    protected String fechaPrimerVencimientoNueva;
    /**
     * Valor Tasa
     * 
     */
    protected String valorTasa;
    /**
     * Oficina Cuenta Corriente
     * 
     */
    protected String oficinaCuentaCorriente;
    /**
     * Cuenta Corriente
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
     *     {@link String }
     *     
     */
    public String getFechaOperacion() {
        return fechaOperacion;
    }

    /**
     * Define el valor de la propiedad fechaOperacion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaOperacion()
     */
    public void setFechaOperacion(String value) {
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
     *     {@link String }
     *     
     */
    public String getFechaVencimientoOriginal() {
        return fechaVencimientoOriginal;
    }

    /**
     * Define el valor de la propiedad fechaVencimientoOriginal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaVencimientoOriginal()
     */
    public void setFechaVencimientoOriginal(String value) {
        this.fechaVencimientoOriginal = value;
    }

    /**
     * Fecha Vencimiento Nueva
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaVencimientoNueva() {
        return fechaVencimientoNueva;
    }

    /**
     * Define el valor de la propiedad fechaVencimientoNueva.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaVencimientoNueva()
     */
    public void setFechaVencimientoNueva(String value) {
        this.fechaVencimientoNueva = value;
    }

    /**
     * Fecha Primer Vencimiento Nueva
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaPrimerVencimientoNueva() {
        return fechaPrimerVencimientoNueva;
    }

    /**
     * Define el valor de la propiedad fechaPrimerVencimientoNueva.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaPrimerVencimientoNueva()
     */
    public void setFechaPrimerVencimientoNueva(String value) {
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
     * Oficina Cuenta Corriente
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
     * Cuenta Corriente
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
