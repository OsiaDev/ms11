
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DisburseSimType-PK-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="DisburseSimType-PK-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TRN_BRN_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DisburseSimType-PK-Type", propOrder = {
    "acno",
    "trnbrncode"
})
public class DisburseSimTypePKType {

    @XmlElement(name = "AC_NO", required = true)
    protected String acno;
    @XmlElement(name = "TRN_BRN_CODE", required = true)
    protected String trnbrncode;

    /**
     * Obtiene el valor de la propiedad acno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACNO() {
        return acno;
    }

    /**
     * Define el valor de la propiedad acno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACNO(String value) {
        this.acno = value;
    }

    /**
     * Obtiene el valor de la propiedad trnbrncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRNBRNCODE() {
        return trnbrncode;
    }

    /**
     * Define el valor de la propiedad trnbrncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRNBRNCODE(String value) {
        this.trnbrncode = value;
    }

}
