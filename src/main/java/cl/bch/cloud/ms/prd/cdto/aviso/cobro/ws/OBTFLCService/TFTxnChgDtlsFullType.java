
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFTxnChgDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFTxnChgDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Charge-Association" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CREATESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_BILLING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PRICING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Application" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CREATESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="TGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Liquidation" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIQDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cftbs-External-Pricing" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VARIANCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="External-Charge-Req" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CIF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="External-Charge" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHG_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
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
@XmlType(name = "TFTxnChgDtls-Full-Type", propOrder = {
    "latevnseqno",
    "conrefno",
    "chargeAssociation",
    "chargeApplication",
    "chargeLiquidation",
    "cftbsExternalPricing",
    "externalChargeReq"
})
public class TFTxnChgDtlsFullType {

    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "Charge-Association")
    protected List<TFTxnChgDtlsFullType.ChargeAssociation> chargeAssociation;
    @XmlElement(name = "Charge-Application")
    protected List<TFTxnChgDtlsFullType.ChargeApplication> chargeApplication;
    @XmlElement(name = "Charge-Liquidation")
    protected List<TFTxnChgDtlsFullType.ChargeLiquidation> chargeLiquidation;
    @XmlElement(name = "Cftbs-External-Pricing")
    protected List<TFTxnChgDtlsFullType.CftbsExternalPricing> cftbsExternalPricing;
    @XmlElement(name = "External-Charge-Req")
    protected TFTxnChgDtlsFullType.ExternalChargeReq externalChargeReq;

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
     * Gets the value of the chargeAssociation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeAssociation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeAssociation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsFullType.ChargeAssociation }
     * 
     * 
     * @return
     *     The value of the chargeAssociation property.
     */
    public List<TFTxnChgDtlsFullType.ChargeAssociation> getChargeAssociation() {
        if (chargeAssociation == null) {
            chargeAssociation = new ArrayList<>();
        }
        return this.chargeAssociation;
    }

    /**
     * Gets the value of the chargeApplication property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeApplication property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeApplication().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsFullType.ChargeApplication }
     * 
     * 
     * @return
     *     The value of the chargeApplication property.
     */
    public List<TFTxnChgDtlsFullType.ChargeApplication> getChargeApplication() {
        if (chargeApplication == null) {
            chargeApplication = new ArrayList<>();
        }
        return this.chargeApplication;
    }

    /**
     * Gets the value of the chargeLiquidation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeLiquidation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeLiquidation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsFullType.ChargeLiquidation }
     * 
     * 
     * @return
     *     The value of the chargeLiquidation property.
     */
    public List<TFTxnChgDtlsFullType.ChargeLiquidation> getChargeLiquidation() {
        if (chargeLiquidation == null) {
            chargeLiquidation = new ArrayList<>();
        }
        return this.chargeLiquidation;
    }

    /**
     * Gets the value of the cftbsExternalPricing property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cftbsExternalPricing property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCftbsExternalPricing().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsFullType.CftbsExternalPricing }
     * 
     * 
     * @return
     *     The value of the cftbsExternalPricing property.
     */
    public List<TFTxnChgDtlsFullType.CftbsExternalPricing> getCftbsExternalPricing() {
        if (cftbsExternalPricing == null) {
            cftbsExternalPricing = new ArrayList<>();
        }
        return this.cftbsExternalPricing;
    }

    /**
     * Obtiene el valor de la propiedad externalChargeReq.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsFullType.ExternalChargeReq }
     *     
     */
    public TFTxnChgDtlsFullType.ExternalChargeReq getExternalChargeReq() {
        return externalChargeReq;
    }

    /**
     * Define el valor de la propiedad externalChargeReq.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsFullType.ExternalChargeReq }
     *     
     */
    public void setExternalChargeReq(TFTxnChgDtlsFullType.ExternalChargeReq value) {
        this.externalChargeReq = value;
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
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VARIANCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "amount",
        "component",
        "currency",
        "eventseqno",
        "pickupesn",
        "rate",
        "variancetype"
    })
    public static class CftbsExternalPricing {

        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "CURRENCY")
        protected String currency;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "PICKUP_ESN")
        protected BigDecimal pickupesn;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "VARIANCE_TYPE")
        protected String variancetype;

        /**
         * Obtiene el valor de la propiedad amount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNT() {
            return amount;
        }

        /**
         * Define el valor de la propiedad amount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNT(BigDecimal value) {
            this.amount = value;
        }

        /**
         * Obtiene el valor de la propiedad component.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENT() {
            return component;
        }

        /**
         * Define el valor de la propiedad component.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENT(String value) {
            this.component = value;
        }

        /**
         * Obtiene el valor de la propiedad currency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCURRENCY() {
            return currency;
        }

        /**
         * Define el valor de la propiedad currency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCURRENCY(String value) {
            this.currency = value;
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
         * Obtiene el valor de la propiedad pickupesn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPICKUPESN() {
            return pickupesn;
        }

        /**
         * Define el valor de la propiedad pickupesn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPICKUPESN(BigDecimal value) {
            this.pickupesn = value;
        }

        /**
         * Obtiene el valor de la propiedad rate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATE() {
            return rate;
        }

        /**
         * Define el valor de la propiedad rate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATE(BigDecimal value) {
            this.rate = value;
        }

        /**
         * Obtiene el valor de la propiedad variancetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVARIANCETYPE() {
            return variancetype;
        }

        /**
         * Define el valor de la propiedad variancetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVARIANCETYPE(String value) {
            this.variancetype = value;
        }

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
     *         <element name="CREATESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="TGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "createsn",
        "compnt",
        "tgccy",
        "tgamt",
        "chrgccy",
        "chrgamt",
        "disaccrappl",
        "waiver",
        "liqdind",
        "arapflag"
    })
    public static class ChargeApplication {

        @XmlElement(name = "CREATESN")
        protected BigDecimal createsn;
        @XmlElement(name = "COMPNT", required = true)
        protected String compnt;
        @XmlElement(name = "TGCCY")
        protected String tgccy;
        @XmlElement(name = "TGAMT")
        protected BigDecimal tgamt;
        @XmlElement(name = "CHRGCCY")
        protected String chrgccy;
        @XmlElement(name = "CHRGAMT")
        protected BigDecimal chrgamt;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "LIQDIND")
        protected String liqdind;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

        /**
         * Obtiene el valor de la propiedad createsn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCREATESN() {
            return createsn;
        }

        /**
         * Define el valor de la propiedad createsn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCREATESN(BigDecimal value) {
            this.createsn = value;
        }

        /**
         * Obtiene el valor de la propiedad compnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNT() {
            return compnt;
        }

        /**
         * Define el valor de la propiedad compnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNT(String value) {
            this.compnt = value;
        }

        /**
         * Obtiene el valor de la propiedad tgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTGCCY() {
            return tgccy;
        }

        /**
         * Define el valor de la propiedad tgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTGCCY(String value) {
            this.tgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad tgamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTGAMT() {
            return tgamt;
        }

        /**
         * Define el valor de la propiedad tgamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTGAMT(BigDecimal value) {
            this.tgamt = value;
        }

        /**
         * Obtiene el valor de la propiedad chrgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGCCY() {
            return chrgccy;
        }

        /**
         * Define el valor de la propiedad chrgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGCCY(String value) {
            this.chrgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad chrgamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHRGAMT() {
            return chrgamt;
        }

        /**
         * Define el valor de la propiedad chrgamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHRGAMT(BigDecimal value) {
            this.chrgamt = value;
        }

        /**
         * Obtiene el valor de la propiedad disaccrappl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISACCRAPPL() {
            return disaccrappl;
        }

        /**
         * Define el valor de la propiedad disaccrappl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISACCRAPPL(String value) {
            this.disaccrappl = value;
        }

        /**
         * Obtiene el valor de la propiedad waiver.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVER() {
            return waiver;
        }

        /**
         * Define el valor de la propiedad waiver.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVER(String value) {
            this.waiver = value;
        }

        /**
         * Obtiene el valor de la propiedad liqdind.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQDIND() {
            return liqdind;
        }

        /**
         * Define el valor de la propiedad liqdind.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQDIND(String value) {
            this.liqdind = value;
        }

        /**
         * Obtiene el valor de la propiedad arapflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARAPFLAG() {
            return arapflag;
        }

        /**
         * Define el valor de la propiedad arapflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARAPFLAG(String value) {
            this.arapflag = value;
        }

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
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CREATESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_BILLING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_PRICING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compnt",
        "createsn",
        "rule",
        "waiver",
        "disaccrappl",
        "accrreqd",
        "desc",
        "extbillingreqd",
        "extpricingreqd"
    })
    public static class ChargeAssociation {

        @XmlElement(name = "COMPNT", required = true)
        protected String compnt;
        @XmlElement(name = "CREATESN")
        protected BigDecimal createsn;
        @XmlElement(name = "RULE")
        protected String rule;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "ACCRREQD")
        protected String accrreqd;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "EXT_BILLING_REQD")
        protected String extbillingreqd;
        @XmlElement(name = "EXT_PRICING_REQD")
        protected String extpricingreqd;

        /**
         * Obtiene el valor de la propiedad compnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNT() {
            return compnt;
        }

        /**
         * Define el valor de la propiedad compnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNT(String value) {
            this.compnt = value;
        }

        /**
         * Obtiene el valor de la propiedad createsn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCREATESN() {
            return createsn;
        }

        /**
         * Define el valor de la propiedad createsn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCREATESN(BigDecimal value) {
            this.createsn = value;
        }

        /**
         * Obtiene el valor de la propiedad rule.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULE() {
            return rule;
        }

        /**
         * Define el valor de la propiedad rule.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULE(String value) {
            this.rule = value;
        }

        /**
         * Obtiene el valor de la propiedad waiver.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVER() {
            return waiver;
        }

        /**
         * Define el valor de la propiedad waiver.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVER(String value) {
            this.waiver = value;
        }

        /**
         * Obtiene el valor de la propiedad disaccrappl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISACCRAPPL() {
            return disaccrappl;
        }

        /**
         * Define el valor de la propiedad disaccrappl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISACCRAPPL(String value) {
            this.disaccrappl = value;
        }

        /**
         * Obtiene el valor de la propiedad accrreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRREQD() {
            return accrreqd;
        }

        /**
         * Define el valor de la propiedad accrreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRREQD(String value) {
            this.accrreqd = value;
        }

        /**
         * Obtiene el valor de la propiedad desc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Define el valor de la propiedad desc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
        }

        /**
         * Obtiene el valor de la propiedad extbillingreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTBILLINGREQD() {
            return extbillingreqd;
        }

        /**
         * Define el valor de la propiedad extbillingreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTBILLINGREQD(String value) {
            this.extbillingreqd = value;
        }

        /**
         * Obtiene el valor de la propiedad extpricingreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPRICINGREQD() {
            return extpricingreqd;
        }

        /**
         * Define el valor de la propiedad extpricingreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPRICINGREQD(String value) {
            this.extpricingreqd = value;
        }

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
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIQDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "esn",
        "compnt",
        "chrgccy",
        "chrgamt",
        "liqdstat",
        "arapflag"
    })
    public static class ChargeLiquidation {

        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "COMPNT")
        protected String compnt;
        @XmlElement(name = "CHRGCCY")
        protected String chrgccy;
        @XmlElement(name = "CHRGAMT")
        protected BigDecimal chrgamt;
        @XmlElement(name = "LIQDSTAT")
        protected String liqdstat;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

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
         * Obtiene el valor de la propiedad compnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNT() {
            return compnt;
        }

        /**
         * Define el valor de la propiedad compnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNT(String value) {
            this.compnt = value;
        }

        /**
         * Obtiene el valor de la propiedad chrgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGCCY() {
            return chrgccy;
        }

        /**
         * Define el valor de la propiedad chrgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGCCY(String value) {
            this.chrgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad chrgamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHRGAMT() {
            return chrgamt;
        }

        /**
         * Define el valor de la propiedad chrgamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHRGAMT(BigDecimal value) {
            this.chrgamt = value;
        }

        /**
         * Obtiene el valor de la propiedad liqdstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQDSTAT() {
            return liqdstat;
        }

        /**
         * Define el valor de la propiedad liqdstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQDSTAT(String value) {
            this.liqdstat = value;
        }

        /**
         * Obtiene el valor de la propiedad arapflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARAPFLAG() {
            return arapflag;
        }

        /**
         * Define el valor de la propiedad arapflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARAPFLAG(String value) {
            this.arapflag = value;
        }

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
     *         <element name="CIF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="External-Charge" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHG_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "cifid",
        "contractamt",
        "contractccy",
        "eventdate",
        "productcode",
        "externalCharge"
    })
    public static class ExternalChargeReq {

        @XmlElement(name = "CIF_ID")
        protected String cifid;
        @XmlElement(name = "CONTRACT_AMT")
        protected BigDecimal contractamt;
        @XmlElement(name = "CONTRACT_CCY")
        protected String contractccy;
        @XmlElement(name = "EVENTDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar eventdate;
        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;
        @XmlElement(name = "External-Charge")
        protected List<TFTxnChgDtlsFullType.ExternalChargeReq.ExternalCharge> externalCharge;

        /**
         * Obtiene el valor de la propiedad cifid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCIFID() {
            return cifid;
        }

        /**
         * Define el valor de la propiedad cifid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCIFID(String value) {
            this.cifid = value;
        }

        /**
         * Obtiene el valor de la propiedad contractamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMT() {
            return contractamt;
        }

        /**
         * Define el valor de la propiedad contractamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMT(BigDecimal value) {
            this.contractamt = value;
        }

        /**
         * Obtiene el valor de la propiedad contractccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTCCY() {
            return contractccy;
        }

        /**
         * Define el valor de la propiedad contractccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTCCY(String value) {
            this.contractccy = value;
        }

        /**
         * Obtiene el valor de la propiedad eventdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEVENTDATE() {
            return eventdate;
        }

        /**
         * Define el valor de la propiedad eventdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEVENTDATE(XMLGregorianCalendar value) {
            this.eventdate = value;
        }

        /**
         * Obtiene el valor de la propiedad productcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCODE() {
            return productcode;
        }

        /**
         * Define el valor de la propiedad productcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCODE(String value) {
            this.productcode = value;
        }

        /**
         * Gets the value of the externalCharge property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the externalCharge property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getExternalCharge().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TFTxnChgDtlsFullType.ExternalChargeReq.ExternalCharge }
         * 
         * 
         * @return
         *     The value of the externalCharge property.
         */
        public List<TFTxnChgDtlsFullType.ExternalChargeReq.ExternalCharge> getExternalCharge() {
            if (externalCharge == null) {
                externalCharge = new ArrayList<>();
            }
            return this.externalCharge;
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
         *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHG_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "branch",
            "chargeamount",
            "chargeccy",
            "chargecode",
            "chgdesc",
            "chgsl",
            "contractrefno",
            "eventseqno",
            "pickupesn"
        })
        public static class ExternalCharge {

            @XmlElement(name = "BRANCH")
            protected String branch;
            @XmlElement(name = "CHARGE_AMOUNT")
            protected BigDecimal chargeamount;
            @XmlElement(name = "CHARGE_CCY")
            protected String chargeccy;
            @XmlElement(name = "CHARGE_CODE")
            protected String chargecode;
            @XmlElement(name = "CHG_DESC")
            protected String chgdesc;
            @XmlElement(name = "CHG_SL")
            protected String chgsl;
            @XmlElement(name = "CONTRACT_REF_NO")
            protected String contractrefno;
            @XmlElement(name = "EVENT_SEQ_NO")
            protected BigDecimal eventseqno;
            @XmlElement(name = "PICKUP_ESN")
            protected BigDecimal pickupesn;

            /**
             * Obtiene el valor de la propiedad branch.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRANCH() {
                return branch;
            }

            /**
             * Define el valor de la propiedad branch.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRANCH(String value) {
                this.branch = value;
            }

            /**
             * Obtiene el valor de la propiedad chargeamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCHARGEAMOUNT() {
                return chargeamount;
            }

            /**
             * Define el valor de la propiedad chargeamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCHARGEAMOUNT(BigDecimal value) {
                this.chargeamount = value;
            }

            /**
             * Obtiene el valor de la propiedad chargeccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARGECCY() {
                return chargeccy;
            }

            /**
             * Define el valor de la propiedad chargeccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARGECCY(String value) {
                this.chargeccy = value;
            }

            /**
             * Obtiene el valor de la propiedad chargecode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARGECODE() {
                return chargecode;
            }

            /**
             * Define el valor de la propiedad chargecode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARGECODE(String value) {
                this.chargecode = value;
            }

            /**
             * Obtiene el valor de la propiedad chgdesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHGDESC() {
                return chgdesc;
            }

            /**
             * Define el valor de la propiedad chgdesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHGDESC(String value) {
                this.chgdesc = value;
            }

            /**
             * Obtiene el valor de la propiedad chgsl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHGSL() {
                return chgsl;
            }

            /**
             * Define el valor de la propiedad chgsl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHGSL(String value) {
                this.chgsl = value;
            }

            /**
             * Obtiene el valor de la propiedad contractrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTRACTREFNO() {
                return contractrefno;
            }

            /**
             * Define el valor de la propiedad contractrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTRACTREFNO(String value) {
                this.contractrefno = value;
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
             * Obtiene el valor de la propiedad pickupesn.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPICKUPESN() {
                return pickupesn;
            }

            /**
             * Define el valor de la propiedad pickupesn.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPICKUPESN(BigDecimal value) {
                this.pickupesn = value;
            }

        }

    }

}
