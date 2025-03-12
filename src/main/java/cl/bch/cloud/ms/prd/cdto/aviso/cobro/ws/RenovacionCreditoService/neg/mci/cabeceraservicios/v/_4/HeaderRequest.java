
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.neg.mci.cabeceraservicios.v._4;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.infra.mci.cabeceraservicios.v._3.DatosConsumidor;
import jakarta.xml.bind.annotation.*;

import javax.xml.namespace.QName;
import java.util.HashMap;
import java.util.Map;


/**
 * <p>Clase Java para HeaderRequest complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="HeaderRequest">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="datosConsumidor" type="{http://osb.bancochile.cl/ent/bch/infra/mci/cabeceraServicios/v/3}DatosConsumidor"/>
 *         <element name="datosTransaccion" type="{http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4}DatosTransaccion"/>
 *       </sequence>
 *       <anyAttribute processContents='lax' namespace='##other'/>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HeaderRequest", propOrder = {
    "datosConsumidor",
    "datosTransaccion"
})
public class HeaderRequest {

    @XmlElement(required = true)
    protected DatosConsumidor datosConsumidor;
    @XmlElement(required = true)
    protected DatosTransaccion datosTransaccion;
    @XmlAnyAttribute
    private Map<QName, String> otherAttributes = new HashMap<>();

    /**
     * Obtiene el valor de la propiedad datosConsumidor.
     * 
     * @return
     *     possible object is
     *     {@link DatosConsumidor }
     *     
     */
    public DatosConsumidor getDatosConsumidor() {
        return datosConsumidor;
    }

    /**
     * Define el valor de la propiedad datosConsumidor.
     * 
     * @param value
     *     allowed object is
     *     {@link DatosConsumidor }
     *     
     */
    public void setDatosConsumidor(DatosConsumidor value) {
        this.datosConsumidor = value;
    }

    /**
     * Obtiene el valor de la propiedad datosTransaccion.
     * 
     * @return
     *     possible object is
     *     {@link DatosTransaccion }
     *     
     */
    public DatosTransaccion getDatosTransaccion() {
        return datosTransaccion;
    }

    /**
     * Define el valor de la propiedad datosTransaccion.
     * 
     * @param value
     *     allowed object is
     *     {@link DatosTransaccion }
     *     
     */
    public void setDatosTransaccion(DatosTransaccion value) {
        this.datosTransaccion = value;
    }

    /**
     * Gets a map that contains attributes that aren't bound to any typed property on this class.
     * 
     * <p>
     * the map is keyed by the name of the attribute and 
     * the value is the string value of the attribute.
     * 
     * the map returned by this method is live, and you can add new attribute
     * by updating the map directly. Because of this design, there's no setter.
     * 
     * 
     * @return
     *     always non-null
     */
    public Map<QName, String> getOtherAttributes() {
        return otherAttributes;
    }

}
