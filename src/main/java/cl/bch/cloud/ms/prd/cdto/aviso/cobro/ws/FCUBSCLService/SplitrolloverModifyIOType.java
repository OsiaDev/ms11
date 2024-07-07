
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
 * <p>Clase Java para Splitrollover-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Splitrollover-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SPLIT_TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UDE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLIDAY_PREF_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTH_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER_DT_STAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER_DT_STAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GI_PROCESS_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Clvws-Roll-Split-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPLIT_ACCOUNT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAX_ROLL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHEDULE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NO_OF_INSTALLMENTS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INST_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Roll-Ude-Eff-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Clvws-Roll-Ude-Values" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="UDEI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Splitrollover-Modify-IO-Type", propOrder = {
    "splittxnrefno",
    "accountnumber",
    "branchcode",
    "valuedate",
    "udebasis",
    "holidayprefbasis",
    "authstat",
    "makerid",
    "makerdtstamp",
    "checkerid",
    "checkerdtstamp",
    "ccy",
    "giprocessstatus",
    "clvwsRollSplitDetail",
    "clvwsRollUdeEffDate"
})
public class SplitrolloverModifyIOType {

    @XmlElement(name = "SPLIT_TXN_REF_NO")
    protected String splittxnrefno;
    @XmlElement(name = "ACCOUNT_NUMBER")
    protected String accountnumber;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "VALUE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valuedate;
    @XmlElement(name = "UDE_BASIS")
    protected String udebasis;
    @XmlElement(name = "HOLIDAY_PREF_BASIS")
    protected String holidayprefbasis;
    @XmlElement(name = "AUTH_STAT")
    protected String authstat;
    @XmlElement(name = "MAKER_ID")
    protected String makerid;
    @XmlElement(name = "MAKER_DT_STAMP")
    protected String makerdtstamp;
    @XmlElement(name = "CHECKER_ID")
    protected String checkerid;
    @XmlElement(name = "CHECKER_DT_STAMP")
    protected String checkerdtstamp;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "GI_PROCESS_STATUS")
    protected String giprocessstatus;
    @XmlElement(name = "Clvws-Roll-Split-Detail")
    protected List<SplitrolloverModifyIOType.ClvwsRollSplitDetail> clvwsRollSplitDetail;
    @XmlElement(name = "Clvws-Roll-Ude-Eff-Date")
    protected List<SplitrolloverModifyIOType.ClvwsRollUdeEffDate> clvwsRollUdeEffDate;

    /**
     * Obtiene el valor de la propiedad splittxnrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPLITTXNREFNO() {
        return splittxnrefno;
    }

    /**
     * Define el valor de la propiedad splittxnrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPLITTXNREFNO(String value) {
        this.splittxnrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad accountnumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUMBER() {
        return accountnumber;
    }

    /**
     * Define el valor de la propiedad accountnumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUMBER(String value) {
        this.accountnumber = value;
    }

    /**
     * Obtiene el valor de la propiedad branchcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCHCODE() {
        return branchcode;
    }

    /**
     * Define el valor de la propiedad branchcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCHCODE(String value) {
        this.branchcode = value;
    }

    /**
     * Obtiene el valor de la propiedad valuedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALUEDATE() {
        return valuedate;
    }

    /**
     * Define el valor de la propiedad valuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALUEDATE(XMLGregorianCalendar value) {
        this.valuedate = value;
    }

    /**
     * Obtiene el valor de la propiedad udebasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEBASIS() {
        return udebasis;
    }

    /**
     * Define el valor de la propiedad udebasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEBASIS(String value) {
        this.udebasis = value;
    }

    /**
     * Obtiene el valor de la propiedad holidayprefbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLIDAYPREFBASIS() {
        return holidayprefbasis;
    }

    /**
     * Define el valor de la propiedad holidayprefbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLIDAYPREFBASIS(String value) {
        this.holidayprefbasis = value;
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
     * Obtiene el valor de la propiedad makerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID() {
        return makerid;
    }

    /**
     * Define el valor de la propiedad makerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID(String value) {
        this.makerid = value;
    }

    /**
     * Obtiene el valor de la propiedad makerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDTSTAMP() {
        return makerdtstamp;
    }

    /**
     * Define el valor de la propiedad makerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDTSTAMP(String value) {
        this.makerdtstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERID() {
        return checkerid;
    }

    /**
     * Define el valor de la propiedad checkerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERID(String value) {
        this.checkerid = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERDTSTAMP() {
        return checkerdtstamp;
    }

    /**
     * Define el valor de la propiedad checkerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERDTSTAMP(String value) {
        this.checkerdtstamp = value;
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
     * Obtiene el valor de la propiedad giprocessstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGIPROCESSSTATUS() {
        return giprocessstatus;
    }

    /**
     * Define el valor de la propiedad giprocessstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGIPROCESSSTATUS(String value) {
        this.giprocessstatus = value;
    }

    /**
     * Gets the value of the clvwsRollSplitDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsRollSplitDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollSplitDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SplitrolloverModifyIOType.ClvwsRollSplitDetail }
     * 
     * 
     * @return
     *     The value of the clvwsRollSplitDetail property.
     */
    public List<SplitrolloverModifyIOType.ClvwsRollSplitDetail> getClvwsRollSplitDetail() {
        if (clvwsRollSplitDetail == null) {
            clvwsRollSplitDetail = new ArrayList<>();
        }
        return this.clvwsRollSplitDetail;
    }

    /**
     * Gets the value of the clvwsRollUdeEffDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsRollUdeEffDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollUdeEffDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SplitrolloverModifyIOType.ClvwsRollUdeEffDate }
     * 
     * 
     * @return
     *     The value of the clvwsRollUdeEffDate property.
     */
    public List<SplitrolloverModifyIOType.ClvwsRollUdeEffDate> getClvwsRollUdeEffDate() {
        if (clvwsRollUdeEffDate == null) {
            clvwsRollUdeEffDate = new ArrayList<>();
        }
        return this.clvwsRollUdeEffDate;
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
     *         <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPLIT_ACCOUNT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAX_ROLL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHEDULE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NO_OF_INSTALLMENTS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INST_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "sequenceno",
        "splitaccountno",
        "maxrollamount",
        "schedulebasis",
        "maturitydate",
        "frequencyunit",
        "frequency",
        "noofinstallments",
        "inststartdate",
        "emamt",
        "duedateson"
    })
    public static class ClvwsRollSplitDetail {

        @XmlElement(name = "SEQUENCE_NO")
        protected BigDecimal sequenceno;
        @XmlElement(name = "SPLIT_ACCOUNT_NO")
        protected String splitaccountno;
        @XmlElement(name = "MAX_ROLL_AMOUNT")
        protected BigDecimal maxrollamount;
        @XmlElement(name = "SCHEDULE_BASIS")
        protected String schedulebasis;
        @XmlElement(name = "MATURITY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar maturitydate;
        @XmlElement(name = "FREQUENCYUNIT")
        protected String frequencyunit;
        @XmlElement(name = "FREQUENCY")
        protected BigDecimal frequency;
        @XmlElement(name = "NO_OF_INSTALLMENTS")
        protected BigDecimal noofinstallments;
        @XmlElement(name = "INST_START_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar inststartdate;
        @XmlElement(name = "EMAMT")
        protected BigDecimal emamt;
        @XmlElement(name = "DUE_DATES_ON")
        protected BigDecimal duedateson;

        /**
         * Obtiene el valor de la propiedad sequenceno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCENO() {
            return sequenceno;
        }

        /**
         * Define el valor de la propiedad sequenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCENO(BigDecimal value) {
            this.sequenceno = value;
        }

        /**
         * Obtiene el valor de la propiedad splitaccountno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLITACCOUNTNO() {
            return splitaccountno;
        }

        /**
         * Define el valor de la propiedad splitaccountno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLITACCOUNTNO(String value) {
            this.splitaccountno = value;
        }

        /**
         * Obtiene el valor de la propiedad maxrollamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXROLLAMOUNT() {
            return maxrollamount;
        }

        /**
         * Define el valor de la propiedad maxrollamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXROLLAMOUNT(BigDecimal value) {
            this.maxrollamount = value;
        }

        /**
         * Obtiene el valor de la propiedad schedulebasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEBASIS() {
            return schedulebasis;
        }

        /**
         * Define el valor de la propiedad schedulebasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEBASIS(String value) {
            this.schedulebasis = value;
        }

        /**
         * Obtiene el valor de la propiedad maturitydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMATURITYDATE() {
            return maturitydate;
        }

        /**
         * Define el valor de la propiedad maturitydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMATURITYDATE(XMLGregorianCalendar value) {
            this.maturitydate = value;
        }

        /**
         * Obtiene el valor de la propiedad frequencyunit.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQUENCYUNIT() {
            return frequencyunit;
        }

        /**
         * Define el valor de la propiedad frequencyunit.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQUENCYUNIT(String value) {
            this.frequencyunit = value;
        }

        /**
         * Obtiene el valor de la propiedad frequency.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQUENCY() {
            return frequency;
        }

        /**
         * Define el valor de la propiedad frequency.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQUENCY(BigDecimal value) {
            this.frequency = value;
        }

        /**
         * Obtiene el valor de la propiedad noofinstallments.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFINSTALLMENTS() {
            return noofinstallments;
        }

        /**
         * Define el valor de la propiedad noofinstallments.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFINSTALLMENTS(BigDecimal value) {
            this.noofinstallments = value;
        }

        /**
         * Obtiene el valor de la propiedad inststartdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSTSTARTDATE() {
            return inststartdate;
        }

        /**
         * Define el valor de la propiedad inststartdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSTSTARTDATE(XMLGregorianCalendar value) {
            this.inststartdate = value;
        }

        /**
         * Obtiene el valor de la propiedad emamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMAMT() {
            return emamt;
        }

        /**
         * Define el valor de la propiedad emamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMAMT(BigDecimal value) {
            this.emamt = value;
        }

        /**
         * Obtiene el valor de la propiedad duedateson.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDUEDATESON() {
            return duedateson;
        }

        /**
         * Define el valor de la propiedad duedateson.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDUEDATESON(BigDecimal value) {
            this.duedateson = value;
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
     *         <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Clvws-Roll-Ude-Values" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="UDEI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "effectivedate",
        "clvwsRollUdeValues"
    })
    public static class ClvwsRollUdeEffDate {

        @XmlElement(name = "EFFECTIVE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effectivedate;
        @XmlElement(name = "Clvws-Roll-Ude-Values")
        protected List<SplitrolloverModifyIOType.ClvwsRollUdeEffDate.ClvwsRollUdeValues> clvwsRollUdeValues;

        /**
         * Obtiene el valor de la propiedad effectivedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFECTIVEDATE() {
            return effectivedate;
        }

        /**
         * Define el valor de la propiedad effectivedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFECTIVEDATE(XMLGregorianCalendar value) {
            this.effectivedate = value;
        }

        /**
         * Gets the value of the clvwsRollUdeValues property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clvwsRollUdeValues property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getClvwsRollUdeValues().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SplitrolloverModifyIOType.ClvwsRollUdeEffDate.ClvwsRollUdeValues }
         * 
         * 
         * @return
         *     The value of the clvwsRollUdeValues property.
         */
        public List<SplitrolloverModifyIOType.ClvwsRollUdeEffDate.ClvwsRollUdeValues> getClvwsRollUdeValues() {
            if (clvwsRollUdeValues == null) {
                clvwsRollUdeValues = new ArrayList<>();
            }
            return this.clvwsRollUdeValues;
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
         *         <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="UDEI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "effectivedate",
            "udei",
            "udevalue",
            "ratecode",
            "rateusage",
            "branch",
            "ratebasis"
        })
        public static class ClvwsRollUdeValues {

            @XmlElement(name = "EFFECTIVE_DATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effectivedate;
            @XmlElement(name = "UDEI")
            protected String udei;
            @XmlElement(name = "UDEVALUE")
            protected BigDecimal udevalue;
            @XmlElement(name = "RATE_CODE")
            protected String ratecode;
            @XmlElement(name = "RATE_USAGE")
            protected String rateusage;
            @XmlElement(name = "BRANCH")
            protected String branch;
            @XmlElement(name = "RATE_BASIS")
            protected String ratebasis;

            /**
             * Obtiene el valor de la propiedad effectivedate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEFFECTIVEDATE() {
                return effectivedate;
            }

            /**
             * Define el valor de la propiedad effectivedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEFFECTIVEDATE(XMLGregorianCalendar value) {
                this.effectivedate = value;
            }

            /**
             * Obtiene el valor de la propiedad udei.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUDEI() {
                return udei;
            }

            /**
             * Define el valor de la propiedad udei.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUDEI(String value) {
                this.udei = value;
            }

            /**
             * Obtiene el valor de la propiedad udevalue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getUDEVALUE() {
                return udevalue;
            }

            /**
             * Define el valor de la propiedad udevalue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setUDEVALUE(BigDecimal value) {
                this.udevalue = value;
            }

            /**
             * Obtiene el valor de la propiedad ratecode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATECODE() {
                return ratecode;
            }

            /**
             * Define el valor de la propiedad ratecode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATECODE(String value) {
                this.ratecode = value;
            }

            /**
             * Obtiene el valor de la propiedad rateusage.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATEUSAGE() {
                return rateusage;
            }

            /**
             * Define el valor de la propiedad rateusage.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATEUSAGE(String value) {
                this.rateusage = value;
            }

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
             * Obtiene el valor de la propiedad ratebasis.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATEBASIS() {
                return ratebasis;
            }

            /**
             * Define el valor de la propiedad ratebasis.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATEBASIS(String value) {
                this.ratebasis = value;
            }

        }

    }

}
