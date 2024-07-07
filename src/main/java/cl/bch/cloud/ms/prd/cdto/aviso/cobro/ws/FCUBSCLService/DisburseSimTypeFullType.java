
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
 * <p>Clase Java para DisburseSimType-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="DisburseSimType-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMNT_TO_BE_DISBUR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMOUNT_DISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMOUNT_FINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CCY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SIM_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TRN_BRN_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Mdsbr-Component" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Acc-Schedules" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMT_SETTLD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="SCH_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
@XmlType(name = "DisburseSimType-Full-Type", propOrder = {
    "acno",
    "amnttobedisbur",
    "amountdisbursed",
    "amountfinanced",
    "ccy3",
    "custid",
    "prcode",
    "refnum",
    "simdate",
    "trnbrncode",
    "mdsbrComponent"
})
public class DisburseSimTypeFullType {

    @XmlElement(name = "AC_NO", required = true)
    protected String acno;
    @XmlElement(name = "AMNT_TO_BE_DISBUR")
    protected BigDecimal amnttobedisbur;
    @XmlElement(name = "AMOUNT_DISBURSED")
    protected BigDecimal amountdisbursed;
    @XmlElement(name = "AMOUNT_FINANCED")
    protected BigDecimal amountfinanced;
    @XmlElement(name = "CCY3")
    protected String ccy3;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "PRCODE")
    protected String prcode;
    @XmlElement(name = "REFNUM")
    protected String refnum;
    @XmlElement(name = "SIM_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar simdate;
    @XmlElement(name = "TRN_BRN_CODE", required = true)
    protected String trnbrncode;
    @XmlElement(name = "Mdsbr-Component")
    protected List<DisburseSimTypeFullType.MdsbrComponent> mdsbrComponent;

    /**
     * Obtiene el valor de la propiedad acno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACNO() {
        return acno;
    }

    /**
     * Define el valor de la propiedad acno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACNO(String value) {
        this.acno = value;
    }

    /**
     * Obtiene el valor de la propiedad amnttobedisbur.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMNTTOBEDISBUR() {
        return amnttobedisbur;
    }

    /**
     * Define el valor de la propiedad amnttobedisbur.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMNTTOBEDISBUR(BigDecimal value) {
        this.amnttobedisbur = value;
    }

    /**
     * Obtiene el valor de la propiedad amountdisbursed.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNTDISBURSED() {
        return amountdisbursed;
    }

    /**
     * Define el valor de la propiedad amountdisbursed.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNTDISBURSED(BigDecimal value) {
        this.amountdisbursed = value;
    }

    /**
     * Obtiene el valor de la propiedad amountfinanced.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNTFINANCED() {
        return amountfinanced;
    }

    /**
     * Define el valor de la propiedad amountfinanced.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNTFINANCED(BigDecimal value) {
        this.amountfinanced = value;
    }

    /**
     * Obtiene el valor de la propiedad ccy3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCY3() {
        return ccy3;
    }

    /**
     * Define el valor de la propiedad ccy3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCY3(String value) {
        this.ccy3 = value;
    }

    /**
     * Obtiene el valor de la propiedad custid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTID() {
        return custid;
    }

    /**
     * Define el valor de la propiedad custid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTID(String value) {
        this.custid = value;
    }

    /**
     * Obtiene el valor de la propiedad prcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRCODE() {
        return prcode;
    }

    /**
     * Define el valor de la propiedad prcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRCODE(String value) {
        this.prcode = value;
    }

    /**
     * Obtiene el valor de la propiedad refnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFNUM() {
        return refnum;
    }

    /**
     * Define el valor de la propiedad refnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFNUM(String value) {
        this.refnum = value;
    }

    /**
     * Obtiene el valor de la propiedad simdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSIMDATE() {
        return simdate;
    }

    /**
     * Define el valor de la propiedad simdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSIMDATE(XMLGregorianCalendar value) {
        this.simdate = value;
    }

    /**
     * Obtiene el valor de la propiedad trnbrncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRNBRNCODE() {
        return trnbrncode;
    }

    /**
     * Define el valor de la propiedad trnbrncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRNBRNCODE(String value) {
        this.trnbrncode = value;
    }

    /**
     * Gets the value of the mdsbrComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the mdsbrComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMdsbrComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisburseSimTypeFullType.MdsbrComponent }
     * 
     * 
     * @return
     *     The value of the mdsbrComponent property.
     */
    public List<DisburseSimTypeFullType.MdsbrComponent> getMdsbrComponent() {
        if (mdsbrComponent == null) {
            mdsbrComponent = new ArrayList<>();
        }
        return this.mdsbrComponent;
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
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Acc-Schedules" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMT_SETTLD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="SCH_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "accountnumber",
        "branchcode",
        "componentname",
        "accSchedules"
    })
    public static class MdsbrComponent {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "COMPONENT_NAME")
        protected String componentname;
        @XmlElement(name = "Acc-Schedules")
        protected List<DisburseSimTypeFullType.MdsbrComponent.AccSchedules> accSchedules;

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
         * Obtiene el valor de la propiedad componentname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENTNAME() {
            return componentname;
        }

        /**
         * Define el valor de la propiedad componentname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENTNAME(String value) {
            this.componentname = value;
        }

        /**
         * Gets the value of the accSchedules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accSchedules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccSchedules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DisburseSimTypeFullType.MdsbrComponent.AccSchedules }
         * 
         * 
         * @return
         *     The value of the accSchedules property.
         */
        public List<DisburseSimTypeFullType.MdsbrComponent.AccSchedules> getAccSchedules() {
            if (accSchedules == null) {
                accSchedules = new ArrayList<>();
            }
            return this.accSchedules;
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
         *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMT_SETTLD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="SCH_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "accountnumber",
            "branchcode",
            "componentname",
            "accruedamount",
            "amtdue",
            "amtsettld",
            "amountwaived",
            "emiamt",
            "eventseqno",
            "scheduleduedate",
            "schno",
            "schstdt"
        })
        public static class AccSchedules {

            @XmlElement(name = "ACCOUNT_NUMBER")
            protected String accountnumber;
            @XmlElement(name = "BRANCH_CODE")
            protected String branchcode;
            @XmlElement(name = "COMPONENT_NAME")
            protected String componentname;
            @XmlElement(name = "ACCRUED_AMOUNT")
            protected BigDecimal accruedamount;
            @XmlElement(name = "AMT_DUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMT_SETTLD")
            protected BigDecimal amtsettld;
            @XmlElement(name = "AMOUNT_WAIVED")
            protected BigDecimal amountwaived;
            @XmlElement(name = "EMI_AMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "EVENT_SEQ_NO")
            protected BigDecimal eventseqno;
            @XmlElement(name = "SCHEDULE_DUE_DATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar scheduleduedate;
            @XmlElement(name = "SCH_NO")
            protected BigDecimal schno;
            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;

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
             * Obtiene el valor de la propiedad componentname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPONENTNAME() {
                return componentname;
            }

            /**
             * Define el valor de la propiedad componentname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPONENTNAME(String value) {
                this.componentname = value;
            }

            /**
             * Obtiene el valor de la propiedad accruedamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRUEDAMOUNT() {
                return accruedamount;
            }

            /**
             * Define el valor de la propiedad accruedamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRUEDAMOUNT(BigDecimal value) {
                this.accruedamount = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettld.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTLD() {
                return amtsettld;
            }

            /**
             * Define el valor de la propiedad amtsettld.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTLD(BigDecimal value) {
                this.amtsettld = value;
            }

            /**
             * Obtiene el valor de la propiedad amountwaived.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMOUNTWAIVED() {
                return amountwaived;
            }

            /**
             * Define el valor de la propiedad amountwaived.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMOUNTWAIVED(BigDecimal value) {
                this.amountwaived = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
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
             * Obtiene el valor de la propiedad scheduleduedate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                return scheduleduedate;
            }

            /**
             * Define el valor de la propiedad scheduleduedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                this.scheduleduedate = value;
            }

            /**
             * Obtiene el valor de la propiedad schno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Define el valor de la propiedad schno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
            }

            /**
             * Obtiene el valor de la propiedad schstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDT() {
                return schstdt;
            }

            /**
             * Define el valor de la propiedad schstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDT(XMLGregorianCalendar value) {
                this.schstdt = value;
            }

        }

    }

}
