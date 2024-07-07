
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Reassign-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Reassign-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NEWID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Reassign-Create-IO-Type", propOrder = {
    "contrefnno",
    "prdcd",
    "newid"
})
public class ReassignCreateIOType {

    @XmlElement(name = "CONTREFNNO")
    protected String contrefnno;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "NEWID", required = true)
    protected String newid;

    /**
     * Obtiene el valor de la propiedad contrefnno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFNNO() {
        return contrefnno;
    }

    /**
     * Define el valor de la propiedad contrefnno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFNNO(String value) {
        this.contrefnno = value;
    }

    /**
     * Obtiene el valor de la propiedad prdcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Define el valor de la propiedad prdcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
    }

    /**
     * Obtiene el valor de la propiedad newid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNEWID() {
        return newid;
    }

    /**
     * Define el valor de la propiedad newid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNEWID(String value) {
        this.newid = value;
    }

}
