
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
 * <p>Clase Java para TxnCommDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnCommDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Commission-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="PICKESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INITIAL_COMM_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COLLPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATEPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PAYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="ACCRRQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="GOODDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FOLLWRUL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RNDPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RNDRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="APPRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACQRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMMCALCBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PRICING_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Comm-External-Pricing" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATEPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VARIANCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TxnCommDtls-Full-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "commissionDetails",
    "commExternalPricing"
})
public class TxnCommDtlsFullType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Commission-Details")
    protected List<TxnCommDtlsFullType.CommissionDetails> commissionDetails;
    @XmlElement(name = "Comm-External-Pricing")
    protected List<TxnCommDtlsFullType.CommExternalPricing> commExternalPricing;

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
     * Gets the value of the commissionDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the commissionDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCommissionDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnCommDtlsFullType.CommissionDetails }
     * 
     * 
     * @return
     *     The value of the commissionDetails property.
     */
    public List<TxnCommDtlsFullType.CommissionDetails> getCommissionDetails() {
        if (commissionDetails == null) {
            commissionDetails = new ArrayList<>();
        }
        return this.commissionDetails;
    }

    /**
     * Gets the value of the commExternalPricing property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the commExternalPricing property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCommExternalPricing().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnCommDtlsFullType.CommExternalPricing }
     * 
     * 
     * @return
     *     The value of the commExternalPricing property.
     */
    public List<TxnCommDtlsFullType.CommExternalPricing> getCommExternalPricing() {
        if (commExternalPricing == null) {
            commExternalPricing = new ArrayList<>();
        }
        return this.commExternalPricing;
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
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATEPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "rate",
        "rateper",
        "variancetype"
    })
    public static class CommExternalPricing {

        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "COMPONENT")
        protected String component;
        @XmlElement(name = "CURRENCY")
        protected String currency;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "RATEPER")
        protected BigDecimal rateper;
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
         * Obtiene el valor de la propiedad rateper.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATEPER() {
            return rateper;
        }

        /**
         * Define el valor de la propiedad rateper.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATEPER(BigDecimal value) {
            this.rateper = value;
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
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="PICKESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INITIAL_COMM_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COLLPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATEPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PAYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="ACCRRQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="GOODDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FOLLWRUL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RNDPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RNDRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="APPRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACQRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMMCALCBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "pickesn",
        "event",
        "ccy",
        "initialcommamt",
        "collperd",
        "rateper",
        "waiver",
        "rate",
        "paytyp",
        "stopdt",
        "accrrqrd",
        "calcmeth",
        "party",
        "startdt",
        "gooddate",
        "follwrul",
        "rndper",
        "rndrat",
        "apprate",
        "acqrdamt",
        "commcalcbasis",
        "evntdesc",
        "compdesc",
        "extpricingreqd"
    })
    public static class CommissionDetails {

        @XmlElement(name = "COMPNT", required = true)
        protected String compnt;
        @XmlElement(name = "PICKESN", required = true)
        protected BigDecimal pickesn;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "INITIAL_COMM_AMT")
        protected BigDecimal initialcommamt;
        @XmlElement(name = "COLLPERD")
        protected BigDecimal collperd;
        @XmlElement(name = "RATEPER")
        protected BigDecimal rateper;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "RATE")
        protected BigDecimal rate;
        @XmlElement(name = "PAYTYP")
        protected String paytyp;
        @XmlElement(name = "STOPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar stopdt;
        @XmlElement(name = "ACCRRQRD")
        protected String accrrqrd;
        @XmlElement(name = "CALCMETH")
        protected String calcmeth;
        @XmlElement(name = "PARTY")
        protected String party;
        @XmlElement(name = "STARTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar startdt;
        @XmlElement(name = "GOODDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar gooddate;
        @XmlElement(name = "FOLLWRUL")
        protected String follwrul;
        @XmlElement(name = "RNDPER")
        protected BigDecimal rndper;
        @XmlElement(name = "RNDRAT")
        protected BigDecimal rndrat;
        @XmlElement(name = "APPRATE")
        protected String apprate;
        @XmlElement(name = "ACQRDAMT")
        protected BigDecimal acqrdamt;
        @XmlElement(name = "COMMCALCBASIS")
        protected BigDecimal commcalcbasis;
        @XmlElement(name = "EVNTDESC")
        protected String evntdesc;
        @XmlElement(name = "COMPDESC")
        protected String compdesc;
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
         * Obtiene el valor de la propiedad pickesn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPICKESN() {
            return pickesn;
        }

        /**
         * Define el valor de la propiedad pickesn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPICKESN(BigDecimal value) {
            this.pickesn = value;
        }

        /**
         * Obtiene el valor de la propiedad event.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENT() {
            return event;
        }

        /**
         * Define el valor de la propiedad event.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENT(String value) {
            this.event = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad initialcommamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINITIALCOMMAMT() {
            return initialcommamt;
        }

        /**
         * Define el valor de la propiedad initialcommamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINITIALCOMMAMT(BigDecimal value) {
            this.initialcommamt = value;
        }

        /**
         * Obtiene el valor de la propiedad collperd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOLLPERD() {
            return collperd;
        }

        /**
         * Define el valor de la propiedad collperd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOLLPERD(BigDecimal value) {
            this.collperd = value;
        }

        /**
         * Obtiene el valor de la propiedad rateper.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATEPER() {
            return rateper;
        }

        /**
         * Define el valor de la propiedad rateper.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATEPER(BigDecimal value) {
            this.rateper = value;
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
         * Obtiene el valor de la propiedad paytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYTYP() {
            return paytyp;
        }

        /**
         * Define el valor de la propiedad paytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYTYP(String value) {
            this.paytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad stopdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTOPDT() {
            return stopdt;
        }

        /**
         * Define el valor de la propiedad stopdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTOPDT(XMLGregorianCalendar value) {
            this.stopdt = value;
        }

        /**
         * Obtiene el valor de la propiedad accrrqrd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRRQRD() {
            return accrrqrd;
        }

        /**
         * Define el valor de la propiedad accrrqrd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRRQRD(String value) {
            this.accrrqrd = value;
        }

        /**
         * Obtiene el valor de la propiedad calcmeth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCMETH() {
            return calcmeth;
        }

        /**
         * Define el valor de la propiedad calcmeth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCMETH(String value) {
            this.calcmeth = value;
        }

        /**
         * Obtiene el valor de la propiedad party.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTY() {
            return party;
        }

        /**
         * Define el valor de la propiedad party.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTY(String value) {
            this.party = value;
        }

        /**
         * Obtiene el valor de la propiedad startdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTARTDT() {
            return startdt;
        }

        /**
         * Define el valor de la propiedad startdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTARTDT(XMLGregorianCalendar value) {
            this.startdt = value;
        }

        /**
         * Obtiene el valor de la propiedad gooddate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getGOODDATE() {
            return gooddate;
        }

        /**
         * Define el valor de la propiedad gooddate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setGOODDATE(XMLGregorianCalendar value) {
            this.gooddate = value;
        }

        /**
         * Obtiene el valor de la propiedad follwrul.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFOLLWRUL() {
            return follwrul;
        }

        /**
         * Define el valor de la propiedad follwrul.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFOLLWRUL(String value) {
            this.follwrul = value;
        }

        /**
         * Obtiene el valor de la propiedad rndper.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRNDPER() {
            return rndper;
        }

        /**
         * Define el valor de la propiedad rndper.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRNDPER(BigDecimal value) {
            this.rndper = value;
        }

        /**
         * Obtiene el valor de la propiedad rndrat.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRNDRAT() {
            return rndrat;
        }

        /**
         * Define el valor de la propiedad rndrat.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRNDRAT(BigDecimal value) {
            this.rndrat = value;
        }

        /**
         * Obtiene el valor de la propiedad apprate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPRATE() {
            return apprate;
        }

        /**
         * Define el valor de la propiedad apprate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPRATE(String value) {
            this.apprate = value;
        }

        /**
         * Obtiene el valor de la propiedad acqrdamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACQRDAMT() {
            return acqrdamt;
        }

        /**
         * Define el valor de la propiedad acqrdamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACQRDAMT(BigDecimal value) {
            this.acqrdamt = value;
        }

        /**
         * Obtiene el valor de la propiedad commcalcbasis.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOMMCALCBASIS() {
            return commcalcbasis;
        }

        /**
         * Define el valor de la propiedad commcalcbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOMMCALCBASIS(BigDecimal value) {
            this.commcalcbasis = value;
        }

        /**
         * Obtiene el valor de la propiedad evntdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNTDESC() {
            return evntdesc;
        }

        /**
         * Define el valor de la propiedad evntdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNTDESC(String value) {
            this.evntdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad compdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPDESC() {
            return compdesc;
        }

        /**
         * Define el valor de la propiedad compdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPDESC(String value) {
            this.compdesc = value;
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

}
