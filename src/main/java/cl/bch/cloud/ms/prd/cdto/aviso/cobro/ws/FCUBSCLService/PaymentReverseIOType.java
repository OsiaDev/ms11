
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Payment-Reverse-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Payment-Reverse-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LNBRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Payment-Reverse-IO-Type", propOrder = {
    "actno",
    "lnbrn",
    "esn",
    "altaccno",
    "revtxnid"
})
public class PaymentReverseIOType {

    @XmlElement(name = "ACTNO", required = true)
    protected String actno;
    @XmlElement(name = "LNBRN", required = true)
    protected String lnbrn;
    @XmlElement(name = "ESN", required = true)
    protected BigDecimal esn;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "REVTXNID")
    protected String revtxnid;

    /**
     * Obtiene el valor de la propiedad actno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACTNO() {
        return actno;
    }

    /**
     * Define el valor de la propiedad actno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACTNO(String value) {
        this.actno = value;
    }

    /**
     * Obtiene el valor de la propiedad lnbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLNBRN() {
        return lnbrn;
    }

    /**
     * Define el valor de la propiedad lnbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLNBRN(String value) {
        this.lnbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad esn.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getESN() {
        return esn;
    }

    /**
     * Define el valor de la propiedad esn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setESN(BigDecimal value) {
        this.esn = value;
    }

    /**
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad revtxnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVTXNID() {
        return revtxnid;
    }

    /**
     * Define el valor de la propiedad revtxnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVTXNID(String value) {
        this.revtxnid = value;
    }

}
