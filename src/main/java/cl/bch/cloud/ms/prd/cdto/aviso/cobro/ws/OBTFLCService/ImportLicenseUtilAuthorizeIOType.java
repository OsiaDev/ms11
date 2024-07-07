
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ImportLicenseUtil-Authorize-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ImportLicenseUtil-Authorize-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="UTIL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="UTIL_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ImportLicenseUtil-Authorize-IO-Type", propOrder = {
    "utilrefno",
    "importlicenseno",
    "utilesn"
})
public class ImportLicenseUtilAuthorizeIOType {

    @XmlElement(name = "UTIL_REF_NO", required = true)
    protected String utilrefno;
    @XmlElement(name = "IMPORT_LICENSE_NO", required = true)
    protected String importlicenseno;
    @XmlElement(name = "UTIL_ESN", required = true)
    protected BigDecimal utilesn;

    /**
     * Obtiene el valor de la propiedad utilrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUTILREFNO() {
        return utilrefno;
    }

    /**
     * Define el valor de la propiedad utilrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUTILREFNO(String value) {
        this.utilrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad importlicenseno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIMPORTLICENSENO() {
        return importlicenseno;
    }

    /**
     * Define el valor de la propiedad importlicenseno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIMPORTLICENSENO(String value) {
        this.importlicenseno = value;
    }

    /**
     * Obtiene el valor de la propiedad utilesn.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUTILESN() {
        return utilesn;
    }

    /**
     * Define el valor de la propiedad utilesn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUTILESN(BigDecimal value) {
        this.utilesn = value;
    }

}
