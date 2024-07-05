
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para BCCTRLNK-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="BCCTRLNK-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="BILLREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Bcfx-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FX_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKED_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "BCCTRLNK-Create-IO-Type", propOrder = {
    "billrefno",
    "esn",
    "bcfxDetails"
})
public class BCCTRLNKCreateIOType {

    @XmlElement(name = "BILLREFNO")
    protected String billrefno;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "Bcfx-Details")
    protected List<BCCTRLNKCreateIOType.BcfxDetails> bcfxDetails;

    /**
     * Obtiene el valor de la propiedad billrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBILLREFNO() {
        return billrefno;
    }

    /**
     * Define el valor de la propiedad billrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBILLREFNO(String value) {
        this.billrefno = value;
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
     * Gets the value of the bcfxDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the bcfxDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBcfxDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BCCTRLNKCreateIOType.BcfxDetails }
     * 
     * 
     * @return
     *     The value of the bcfxDetails property.
     */
    public List<BCCTRLNKCreateIOType.BcfxDetails> getBcfxDetails() {
        if (bcfxDetails == null) {
            bcfxDetails = new ArrayList<>();
        }
        return this.bcfxDetails;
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
     *         <element name="FX_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKED_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fxrefno",
        "linkedamt",
        "linkedfrom"
    })
    public static class BcfxDetails {

        @XmlElement(name = "FX_REF_NO")
        protected String fxrefno;
        @XmlElement(name = "LINKEDAMT")
        protected BigDecimal linkedamt;
        @XmlElement(name = "LINKED_FROM")
        protected String linkedfrom;

        /**
         * Obtiene el valor de la propiedad fxrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFXREFNO() {
            return fxrefno;
        }

        /**
         * Define el valor de la propiedad fxrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFXREFNO(String value) {
            this.fxrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMT() {
            return linkedamt;
        }

        /**
         * Define el valor de la propiedad linkedamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMT(BigDecimal value) {
            this.linkedamt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedfrom.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDFROM() {
            return linkedfrom;
        }

        /**
         * Define el valor de la propiedad linkedfrom.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDFROM(String value) {
            this.linkedfrom = value;
        }

    }

}
