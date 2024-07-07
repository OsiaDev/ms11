
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Lccilutl-Liquidate-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Lccilutl-Liquidate-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="License-Utils-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMTQ_UT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTQ_RE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Lccilutl-Liquidate-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "licenseUtilsDetail"
})
public class LccilutlLiquidateIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "License-Utils-Detail")
    protected List<LccilutlLiquidateIOType.LicenseUtilsDetail> licenseUtilsDetail;

    /**
     * Obtiene el valor de la propiedad conrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNO() {
        return conrefno;
    }

    /**
     * Define el valor de la propiedad conrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNO(String value) {
        this.conrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad latevnseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATEVNSEQNO() {
        return latevnseqno;
    }

    /**
     * Define el valor de la propiedad latevnseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATEVNSEQNO(BigDecimal value) {
        this.latevnseqno = value;
    }

    /**
     * Gets the value of the licenseUtilsDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the licenseUtilsDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLicenseUtilsDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LccilutlLiquidateIOType.LicenseUtilsDetail }
     * 
     * 
     * @return
     *     The value of the licenseUtilsDetail property.
     */
    public List<LccilutlLiquidateIOType.LicenseUtilsDetail> getLicenseUtilsDetail() {
        if (licenseUtilsDetail == null) {
            licenseUtilsDetail = new ArrayList<>();
        }
        return this.licenseUtilsDetail;
    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="AMTQ_UT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTQ_RE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "amtqut",
        "amtqre"
    })
    public static class LicenseUtilsDetail {

        @XmlElement(name = "AMTQ_UT")
        protected BigDecimal amtqut;
        @XmlElement(name = "AMTQ_RE")
        protected BigDecimal amtqre;

        /**
         * Obtiene el valor de la propiedad amtqut.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTQUT() {
            return amtqut;
        }

        /**
         * Define el valor de la propiedad amtqut.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTQUT(BigDecimal value) {
            this.amtqut = value;
        }

        /**
         * Obtiene el valor de la propiedad amtqre.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTQRE() {
            return amtqre;
        }

        /**
         * Define el valor de la propiedad amtqre.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTQRE(BigDecimal value) {
            this.amtqre = value;
        }

    }

}
