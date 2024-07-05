
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Bccbrdet-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Bccbrdet-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BROKPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BROKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Brok-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRKACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRKPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRKAMTCONCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BRKACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Bccbrdet-Create-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "brokpercent",
    "brokamt",
    "brokDetail"
})
public class BccbrdetCreateIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "BROKPERCENT")
    protected BigDecimal brokpercent;
    @XmlElement(name = "BROKAMT")
    protected BigDecimal brokamt;
    @XmlElement(name = "Brok-Detail")
    protected List<BccbrdetCreateIOType.BrokDetail> brokDetail;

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
     * Obtiene el valor de la propiedad brokpercent.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBROKPERCENT() {
        return brokpercent;
    }

    /**
     * Define el valor de la propiedad brokpercent.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBROKPERCENT(BigDecimal value) {
        this.brokpercent = value;
    }

    /**
     * Obtiene el valor de la propiedad brokamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBROKAMT() {
        return brokamt;
    }

    /**
     * Define el valor de la propiedad brokamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBROKAMT(BigDecimal value) {
        this.brokamt = value;
    }

    /**
     * Gets the value of the brokDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the brokDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBrokDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BccbrdetCreateIOType.BrokDetail }
     * 
     * 
     * @return
     *     The value of the brokDetail property.
     */
    public List<BccbrdetCreateIOType.BrokDetail> getBrokDetail() {
        if (brokDetail == null) {
            brokDetail = new ArrayList<>();
        }
        return this.brokDetail;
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
     *         <element name="BRKACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRKPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRKAMTCONCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BRKACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "brkaccccy",
        "brkpercent",
        "exrate",
        "negrate",
        "negrefno",
        "remarks",
        "brkamtconccy",
        "brkacc"
    })
    public static class BrokDetail {

        @XmlElement(name = "BRKACCCCY")
        protected String brkaccccy;
        @XmlElement(name = "BRKPERCENT")
        protected BigDecimal brkpercent;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "NEGRATE")
        protected BigDecimal negrate;
        @XmlElement(name = "NEGREFNO")
        protected String negrefno;
        @XmlElement(name = "REMARKS")
        protected String remarks;
        @XmlElement(name = "BRKAMTCONCCY")
        protected BigDecimal brkamtconccy;
        @XmlElement(name = "BRKACC")
        protected String brkacc;

        /**
         * Obtiene el valor de la propiedad brkaccccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRKACCCCY() {
            return brkaccccy;
        }

        /**
         * Define el valor de la propiedad brkaccccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRKACCCCY(String value) {
            this.brkaccccy = value;
        }

        /**
         * Obtiene el valor de la propiedad brkpercent.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBRKPERCENT() {
            return brkpercent;
        }

        /**
         * Define el valor de la propiedad brkpercent.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBRKPERCENT(BigDecimal value) {
            this.brkpercent = value;
        }

        /**
         * Obtiene el valor de la propiedad exrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXRATE() {
            return exrate;
        }

        /**
         * Define el valor de la propiedad exrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXRATE(BigDecimal value) {
            this.exrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGRATE() {
            return negrate;
        }

        /**
         * Define el valor de la propiedad negrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGRATE(BigDecimal value) {
            this.negrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGREFNO() {
            return negrefno;
        }

        /**
         * Define el valor de la propiedad negrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGREFNO(String value) {
            this.negrefno = value;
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

        /**
         * Obtiene el valor de la propiedad brkamtconccy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBRKAMTCONCCY() {
            return brkamtconccy;
        }

        /**
         * Define el valor de la propiedad brkamtconccy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBRKAMTCONCCY(BigDecimal value) {
            this.brkamtconccy = value;
        }

        /**
         * Obtiene el valor de la propiedad brkacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRKACC() {
            return brkacc;
        }

        /**
         * Define el valor de la propiedad brkacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRKACC(String value) {
            this.brkacc = value;
        }

    }

}
