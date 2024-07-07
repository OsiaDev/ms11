
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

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
 * <p>Clase Java para AuthInstStatChgResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AuthInstStatChgResponse">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CURRSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="NEWSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACC_STSH_CHARGES" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_COMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="SETTLE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOAN_CCY_EQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLE_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_ACC_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_ACC_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLG_BANK_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLG_BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PC_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLG_PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="END_POINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARD_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCOUNT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="CLEVTUDF" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlType(name = "AuthInstStatChgResponse", propOrder = {
    "accno",
    "brn",
    "compname",
    "schduedt",
    "effdt",
    "currstat",
    "newstat",
    "authstat",
    "esn",
    "accstshcharges",
    "clevtudf"
})
public class AuthInstStatChgResponse {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "COMPNAME", required = true)
    protected String compname;
    @XmlElement(name = "SCHDUEDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar schduedt;
    @XmlElement(name = "EFFDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdt;
    @XmlElement(name = "CURRSTAT", required = true)
    protected String currstat;
    @XmlElement(name = "NEWSTAT", required = true)
    protected String newstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "ACC_STSH_CHARGES")
    protected List<AuthInstStatChgResponse.ACCSTSHCHARGES> accstshcharges;
    @XmlElement(name = "CLEVTUDF")
    protected List<AuthInstStatChgResponse.CLEVTUDF> clevtudf;

    /**
     * Obtiene el valor de la propiedad accno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNO() {
        return accno;
    }

    /**
     * Define el valor de la propiedad accno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNO(String value) {
        this.accno = value;
    }

    /**
     * Obtiene el valor de la propiedad brn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRN() {
        return brn;
    }

    /**
     * Define el valor de la propiedad brn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRN(String value) {
        this.brn = value;
    }

    /**
     * Obtiene el valor de la propiedad compname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMPNAME() {
        return compname;
    }

    /**
     * Define el valor de la propiedad compname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMPNAME(String value) {
        this.compname = value;
    }

    /**
     * Obtiene el valor de la propiedad schduedt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSCHDUEDT() {
        return schduedt;
    }

    /**
     * Define el valor de la propiedad schduedt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSCHDUEDT(XMLGregorianCalendar value) {
        this.schduedt = value;
    }

    /**
     * Obtiene el valor de la propiedad effdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDT() {
        return effdt;
    }

    /**
     * Define el valor de la propiedad effdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDT(XMLGregorianCalendar value) {
        this.effdt = value;
    }

    /**
     * Obtiene el valor de la propiedad currstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRSTAT() {
        return currstat;
    }

    /**
     * Define el valor de la propiedad currstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRSTAT(String value) {
        this.currstat = value;
    }

    /**
     * Obtiene el valor de la propiedad newstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNEWSTAT() {
        return newstat;
    }

    /**
     * Define el valor de la propiedad newstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNEWSTAT(String value) {
        this.newstat = value;
    }

    /**
     * Obtiene el valor de la propiedad authstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Define el valor de la propiedad authstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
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
     * Gets the value of the accstshcharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accstshcharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getACCSTSHCHARGES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthInstStatChgResponse.ACCSTSHCHARGES }
     * 
     * 
     * @return
     *     The value of the accstshcharges property.
     */
    public List<AuthInstStatChgResponse.ACCSTSHCHARGES> getACCSTSHCHARGES() {
        if (accstshcharges == null) {
            accstshcharges = new ArrayList<>();
        }
        return this.accstshcharges;
    }

    /**
     * Gets the value of the clevtudf property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clevtudf property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLEVTUDF().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthInstStatChgResponse.CLEVTUDF }
     * 
     * 
     * @return
     *     The value of the clevtudf property.
     */
    public List<AuthInstStatChgResponse.CLEVTUDF> getCLEVTUDF() {
        if (clevtudf == null) {
            clevtudf = new ArrayList<>();
        }
        return this.clevtudf;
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
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_COMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="SETTLE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOAN_CCY_EQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLE_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_ACC_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_ACC_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLG_BANK_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLG_BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PC_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLG_PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="END_POINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARD_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCOUNT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "accno",
        "brn",
        "compname",
        "chargecompname",
        "schduedt",
        "settlemode",
        "settleccy",
        "settleamt",
        "exchrate",
        "loanccyeqv",
        "settlebrn",
        "settleacc",
        "settleprod",
        "instrumentno",
        "esn",
        "extaccname",
        "extaccnumber",
        "clgbankcode",
        "clgbranchcode",
        "pccategory",
        "clgprodcode",
        "endpoint",
        "routingno",
        "cardno",
        "sectorcode",
        "accountstatus"
    })
    public static class ACCSTSHCHARGES {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "CHARGE_COMP_NAME")
        protected String chargecompname;
        @XmlElement(name = "SCHDUEDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "SETTLE_MODE")
        protected String settlemode;
        @XmlElement(name = "SETTLE_CCY")
        protected String settleccy;
        @XmlElement(name = "SETTLE_AMT")
        protected BigDecimal settleamt;
        @XmlElement(name = "EXCH_RATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "LOAN_CCY_EQV")
        protected BigDecimal loanccyeqv;
        @XmlElement(name = "SETTLE_BRN")
        protected String settlebrn;
        @XmlElement(name = "SETTLE_ACC")
        protected String settleacc;
        @XmlElement(name = "SETTLE_PROD")
        protected String settleprod;
        @XmlElement(name = "INSTRUMENT_NO")
        protected String instrumentno;
        @XmlElement(name = "ESN")
        protected String esn;
        @XmlElement(name = "EXT_ACC_NAME")
        protected String extaccname;
        @XmlElement(name = "EXT_ACC_NUMBER")
        protected String extaccnumber;
        @XmlElement(name = "CLG_BANK_CODE")
        protected String clgbankcode;
        @XmlElement(name = "CLG_BRANCH_CODE")
        protected String clgbranchcode;
        @XmlElement(name = "PC_CATEGORY")
        protected String pccategory;
        @XmlElement(name = "CLG_PROD_CODE")
        protected String clgprodcode;
        @XmlElement(name = "END_POINT")
        protected String endpoint;
        @XmlElement(name = "ROUTING_NO")
        protected String routingno;
        @XmlElement(name = "CARD_NO")
        protected String cardno;
        @XmlElement(name = "SECTOR_CODE")
        protected String sectorcode;
        @XmlElement(name = "ACCOUNT_STATUS")
        protected String accountstatus;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad compname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Define el valor de la propiedad compname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Obtiene el valor de la propiedad chargecompname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECOMPNAME() {
            return chargecompname;
        }

        /**
         * Define el valor de la propiedad chargecompname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECOMPNAME(String value) {
            this.chargecompname = value;
        }

        /**
         * Obtiene el valor de la propiedad schduedt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHDUEDT() {
            return schduedt;
        }

        /**
         * Define el valor de la propiedad schduedt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHDUEDT(XMLGregorianCalendar value) {
            this.schduedt = value;
        }

        /**
         * Obtiene el valor de la propiedad settlemode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMODE() {
            return settlemode;
        }

        /**
         * Define el valor de la propiedad settlemode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMODE(String value) {
            this.settlemode = value;
        }

        /**
         * Obtiene el valor de la propiedad settleccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLECCY() {
            return settleccy;
        }

        /**
         * Define el valor de la propiedad settleccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLECCY(String value) {
            this.settleccy = value;
        }

        /**
         * Obtiene el valor de la propiedad settleamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEAMT() {
            return settleamt;
        }

        /**
         * Define el valor de la propiedad settleamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEAMT(BigDecimal value) {
            this.settleamt = value;
        }

        /**
         * Obtiene el valor de la propiedad exchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATE() {
            return exchrate;
        }

        /**
         * Define el valor de la propiedad exchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATE(BigDecimal value) {
            this.exchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad loanccyeqv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANCCYEQV() {
            return loanccyeqv;
        }

        /**
         * Define el valor de la propiedad loanccyeqv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANCCYEQV(BigDecimal value) {
            this.loanccyeqv = value;
        }

        /**
         * Obtiene el valor de la propiedad settlebrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEBRN() {
            return settlebrn;
        }

        /**
         * Define el valor de la propiedad settlebrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEBRN(String value) {
            this.settlebrn = value;
        }

        /**
         * Obtiene el valor de la propiedad settleacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEACC() {
            return settleacc;
        }

        /**
         * Define el valor de la propiedad settleacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEACC(String value) {
            this.settleacc = value;
        }

        /**
         * Obtiene el valor de la propiedad settleprod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEPROD() {
            return settleprod;
        }

        /**
         * Define el valor de la propiedad settleprod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEPROD(String value) {
            this.settleprod = value;
        }

        /**
         * Obtiene el valor de la propiedad instrumentno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUMENTNO() {
            return instrumentno;
        }

        /**
         * Define el valor de la propiedad instrumentno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUMENTNO(String value) {
            this.instrumentno = value;
        }

        /**
         * Obtiene el valor de la propiedad esn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getESN() {
            return esn;
        }

        /**
         * Define el valor de la propiedad esn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setESN(String value) {
            this.esn = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAME() {
            return extaccname;
        }

        /**
         * Define el valor de la propiedad extaccname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAME(String value) {
            this.extaccname = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNUMBER() {
            return extaccnumber;
        }

        /**
         * Define el valor de la propiedad extaccnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNUMBER(String value) {
            this.extaccnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbankcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCODE() {
            return clgbankcode;
        }

        /**
         * Define el valor de la propiedad clgbankcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCODE(String value) {
            this.clgbankcode = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbranchcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRANCHCODE() {
            return clgbranchcode;
        }

        /**
         * Define el valor de la propiedad clgbranchcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRANCHCODE(String value) {
            this.clgbranchcode = value;
        }

        /**
         * Obtiene el valor de la propiedad pccategory.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATEGORY() {
            return pccategory;
        }

        /**
         * Define el valor de la propiedad pccategory.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATEGORY(String value) {
            this.pccategory = value;
        }

        /**
         * Obtiene el valor de la propiedad clgprodcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCODE() {
            return clgprodcode;
        }

        /**
         * Define el valor de la propiedad clgprodcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCODE(String value) {
            this.clgprodcode = value;
        }

        /**
         * Obtiene el valor de la propiedad endpoint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINT() {
            return endpoint;
        }

        /**
         * Define el valor de la propiedad endpoint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINT(String value) {
            this.endpoint = value;
        }

        /**
         * Obtiene el valor de la propiedad routingno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNO() {
            return routingno;
        }

        /**
         * Define el valor de la propiedad routingno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNO(String value) {
            this.routingno = value;
        }

        /**
         * Obtiene el valor de la propiedad cardno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Define el valor de la propiedad cardno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCODE() {
            return sectorcode;
        }

        /**
         * Define el valor de la propiedad sectorcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCODE(String value) {
            this.sectorcode = value;
        }

        /**
         * Obtiene el valor de la propiedad accountstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNTSTATUS() {
            return accountstatus;
        }

        /**
         * Define el valor de la propiedad accountstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNTSTATUS(String value) {
            this.accountstatus = value;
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
     *         <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/>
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
        "fieldname",
        "fieldvalue"
    })
    public static class CLEVTUDF {

        @XmlElement(name = "FIELD_NAME")
        protected List<String> fieldname;
        @XmlElement(name = "FIELD_VALUE")
        protected List<String> fieldvalue;

        /**
         * Gets the value of the fieldname property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fieldname property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFIELDNAME().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link String }
         * 
         * 
         * @return
         *     The value of the fieldname property.
         */
        public List<String> getFIELDNAME() {
            if (fieldname == null) {
                fieldname = new ArrayList<>();
            }
            return this.fieldname;
        }

        /**
         * Gets the value of the fieldvalue property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fieldvalue property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFIELDVALUE().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link String }
         * 
         * 
         * @return
         *     The value of the fieldvalue property.
         */
        public List<String> getFIELDVALUE() {
            if (fieldvalue == null) {
                fieldvalue = new ArrayList<>();
            }
            return this.fieldvalue;
        }

    }

}
