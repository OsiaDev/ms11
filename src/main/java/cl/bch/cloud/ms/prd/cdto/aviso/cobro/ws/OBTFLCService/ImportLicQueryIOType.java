
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ImportLic-Query-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ImportLic-Query-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ImportLic-Query-IO-Type", propOrder = {
    "customerno",
    "goodscode"
})
public class ImportLicQueryIOType {

    @XmlElement(name = "CUSTOMER_NO")
    protected String customerno;
    @XmlElement(name = "GOODS_CODE")
    protected String goodscode;

    /**
     * Obtiene el valor de la propiedad customerno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERNO() {
        return customerno;
    }

    /**
     * Define el valor de la propiedad customerno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERNO(String value) {
        this.customerno = value;
    }

    /**
     * Obtiene el valor de la propiedad goodscode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGOODSCODE() {
        return goodscode;
    }

    /**
     * Define el valor de la propiedad goodscode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGOODSCODE(String value) {
        this.goodscode = value;
    }

}
