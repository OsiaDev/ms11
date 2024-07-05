
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Bccbrdet-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Bccbrdet-Modify-IO-Type">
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
 *                   <element name="BROKNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BCREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BROKER" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="BRKACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRKPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BRKAMTACCCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ORGEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BRKAMTCONCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIQSTATUS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "Bccbrdet-Modify-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "brokpercent",
    "brokamt",
    "brokDetail"
})
public class BccbrdetModifyIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "BROKPERCENT")
    protected BigDecimal brokpercent;
    @XmlElement(name = "BROKAMT")
    protected BigDecimal brokamt;
    @XmlElement(name = "Brok-Detail")
    protected List<BccbrdetModifyIOType.BrokDetail> brokDetail;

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
     * {@link BccbrdetModifyIOType.BrokDetail }
     * 
     * 
     * @return
     *     The value of the brokDetail property.
     */
    public List<BccbrdetModifyIOType.BrokDetail> getBrokDetail() {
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
     *         <element name="BROKNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BCREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BROKER" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="BRKACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRKPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BRKAMTACCCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ORGEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BRKAMTCONCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIQSTATUS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "brokname",
        "bcrefno",
        "eventseqno",
        "broker",
        "brkaccccy",
        "brkpercent",
        "brkamtaccccy",
        "exrate",
        "orgexrate",
        "negrate",
        "negrefno",
        "remarks",
        "sqno",
        "brkamtconccy",
        "liqstatus"
    })
    public static class BrokDetail {

        @XmlElement(name = "BROKNAME")
        protected String brokname;
        @XmlElement(name = "BCREFNO")
        protected String bcrefno;
        @XmlElement(name = "EVENTSEQNO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "BROKER", required = true)
        protected String broker;
        @XmlElement(name = "BRKACCCCY")
        protected String brkaccccy;
        @XmlElement(name = "BRKPERCENT")
        protected BigDecimal brkpercent;
        @XmlElement(name = "BRKAMTACCCCY")
        protected BigDecimal brkamtaccccy;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "ORGEXRATE")
        protected BigDecimal orgexrate;
        @XmlElement(name = "NEGRATE")
        protected BigDecimal negrate;
        @XmlElement(name = "NEGREFNO")
        protected String negrefno;
        @XmlElement(name = "REMARKS")
        protected String remarks;
        @XmlElement(name = "SQNO")
        protected BigDecimal sqno;
        @XmlElement(name = "BRKAMTCONCCY")
        protected BigDecimal brkamtconccy;
        @XmlElement(name = "LIQSTATUS")
        protected BigDecimal liqstatus;

        /**
         * Obtiene el valor de la propiedad brokname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBROKNAME() {
            return brokname;
        }

        /**
         * Define el valor de la propiedad brokname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBROKNAME(String value) {
            this.brokname = value;
        }

        /**
         * Obtiene el valor de la propiedad bcrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBCREFNO() {
            return bcrefno;
        }

        /**
         * Define el valor de la propiedad bcrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBCREFNO(String value) {
            this.bcrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Define el valor de la propiedad eventseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad broker.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBROKER() {
            return broker;
        }

        /**
         * Define el valor de la propiedad broker.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBROKER(String value) {
            this.broker = value;
        }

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
         * Obtiene el valor de la propiedad brkamtaccccy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBRKAMTACCCCY() {
            return brkamtaccccy;
        }

        /**
         * Define el valor de la propiedad brkamtaccccy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBRKAMTACCCCY(BigDecimal value) {
            this.brkamtaccccy = value;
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
         * Obtiene el valor de la propiedad orgexrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGEXRATE() {
            return orgexrate;
        }

        /**
         * Define el valor de la propiedad orgexrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGEXRATE(BigDecimal value) {
            this.orgexrate = value;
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
         * Obtiene el valor de la propiedad sqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSQNO() {
            return sqno;
        }

        /**
         * Define el valor de la propiedad sqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSQNO(BigDecimal value) {
            this.sqno = value;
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
         * Obtiene el valor de la propiedad liqstatus.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIQSTATUS() {
            return liqstatus;
        }

        /**
         * Define el valor de la propiedad liqstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIQSTATUS(BigDecimal value) {
            this.liqstatus = value;
        }

    }

}
