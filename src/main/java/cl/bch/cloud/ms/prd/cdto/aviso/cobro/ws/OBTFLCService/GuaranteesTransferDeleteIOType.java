
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para GuaranteesTransfer-Delete-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteesTransfer-Delete-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteesTransfer-Delete-IO-Type", propOrder = {
    "frmref",
    "remarks"
})
public class GuaranteesTransferDeleteIOType {

    @XmlElement(name = "FRMREF", required = true)
    protected String frmref;
    @XmlElement(name = "REMARKS")
    protected String remarks;

    /**
     * Obtiene el valor de la propiedad frmref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFRMREF() {
        return frmref;
    }

    /**
     * Define el valor de la propiedad frmref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFRMREF(String value) {
        this.frmref = value;
    }

    /**
     * Obtiene el valor de la propiedad remarks.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMARKS() {
        return remarks;
    }

    /**
     * Define el valor de la propiedad remarks.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMARKS(String value) {
        this.remarks = value;
    }

}
