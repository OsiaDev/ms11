
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.infra.mci.cabeceraservicios.v._3;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DatosConsumidor complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="DatosConsumidor">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="usuario" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio"/>
 *         <element name="pathServices" type="{http://osb.bancochile.cl/ent/bch/infra/mci/comun/v/3}StringNoVacio"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DatosConsumidor", propOrder = {
    "usuario",
    "pathServices"
})
public class DatosConsumidor {

    @XmlElement(required = true)
    protected String usuario;
    @XmlElement(required = true)
    protected String pathServices;

    /**
     * Obtiene el valor de la propiedad usuario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Define el valor de la propiedad usuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsuario(String value) {
        this.usuario = value;
    }

    /**
     * Obtiene el valor de la propiedad pathServices.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPathServices() {
        return pathServices;
    }

    /**
     * Define el valor de la propiedad pathServices.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPathServices(String value) {
        this.pathServices = value;
    }

}
