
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
 * <p>Clase Java para TxnCommDtls-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnCommDtls-Create-IO-Type">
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
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INITIAL_COMM_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COLLPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATEPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="ACCRRQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="GOODDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FOLLWRUL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RNDPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RNDRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ACQRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMMCALCBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "TxnCommDtls-Create-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "commissionDetails",
    "commExternalPricing"
})
public class TxnCommDtlsCreateIOType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Commission-Details")
    protected List<TxnCommDtlsCreateIOType.CommissionDetails> commissionDetails;
    @XmlElement(name = "Comm-External-Pricing")
    protected List<TxnCommDtlsCreateIOType.CommExternalPricing> commExternalPricing;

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
     * {@link TxnCommDtlsCreateIOType.CommissionDetails }
     * 
     * 
     * @return
     *     The value of the commissionDetails property.
     */
    public List<TxnCommDtlsCreateIOType.CommissionDetails> getCommissionDetails() {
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
     * {@link TxnCommDtlsCreateIOType.CommExternalPricing }
     * 
     * 
     * @return
     *     The value of the commExternalPricing property.
     */
    public List<TxnCommDtlsCreateIOType.CommExternalPricing> getCommExternalPricing() {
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
        "rateper",
        "variancetype"
    })
    public static class CommExternalPricing {

        @XmlElement(name = "RATEPER")
        protected BigDecimal rateper;
        @XmlElement(name = "VARIANCE_TYPE")
        protected String variancetype;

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
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INITIAL_COMM_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COLLPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATEPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="ACCRRQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="GOODDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FOLLWRUL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RNDPER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RNDRAT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ACQRDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMMCALCBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "ccy",
        "initialcommamt",
        "collperd",
        "rateper",
        "waiver",
        "rate",
        "stopdt",
        "accrrqrd",
        "party",
        "startdt",
        "gooddate",
        "follwrul",
        "rndper",
        "rndrat",
        "acqrdamt",
        "commcalcbasis"
    })
    public static class CommissionDetails {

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
        @XmlElement(name = "STOPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar stopdt;
        @XmlElement(name = "ACCRRQRD")
        protected String accrrqrd;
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
        @XmlElement(name = "ACQRDAMT")
        protected BigDecimal acqrdamt;
        @XmlElement(name = "COMMCALCBASIS")
        protected BigDecimal commcalcbasis;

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

    }

}
