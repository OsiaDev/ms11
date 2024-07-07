
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Account-Stats-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Account-Stats-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Acc-Stats" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPECTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OUTSTANDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADVANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPBALBRKUP" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Acc-High-Oust-Bal" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXOUSTBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Account-Stats-Full-Type", propOrder = {
    "prod",
    "brn",
    "accno",
    "altaccno",
    "accStats",
    "accHighOustBal"
})
public class AccountStatsFullType {

    @XmlElement(name = "PROD")
    protected String prod;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "Acc-Stats")
    protected List<AccountStatsFullType.AccStats> accStats;
    @XmlElement(name = "Acc-High-Oust-Bal")
    protected List<AccountStatsFullType.AccHighOustBal> accHighOustBal;

    /**
     * Obtiene el valor de la propiedad prod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROD() {
        return prod;
    }

    /**
     * Define el valor de la propiedad prod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROD(String value) {
        this.prod = value;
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
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Gets the value of the accStats property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accStats property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccStats().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AccountStatsFullType.AccStats }
     * 
     * 
     * @return
     *     The value of the accStats property.
     */
    public List<AccountStatsFullType.AccStats> getAccStats() {
        if (accStats == null) {
            accStats = new ArrayList<>();
        }
        return this.accStats;
    }

    /**
     * Gets the value of the accHighOustBal property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accHighOustBal property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccHighOustBal().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AccountStatsFullType.AccHighOustBal }
     * 
     * 
     * @return
     *     The value of the accHighOustBal property.
     */
    public List<AccountStatsFullType.AccHighOustBal> getAccHighOustBal() {
        if (accHighOustBal == null) {
            accHighOustBal = new ArrayList<>();
        }
        return this.accHighOustBal;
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
     *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXOUSTBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "acccy",
        "maxoustbal",
        "month"
    })
    public static class AccHighOustBal {

        @XmlElement(name = "ACCCY")
        protected String acccy;
        @XmlElement(name = "MAXOUSTBAL")
        protected BigDecimal maxoustbal;
        @XmlElement(name = "MONTH")
        protected String month;

        /**
         * Obtiene el valor de la propiedad acccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCY() {
            return acccy;
        }

        /**
         * Define el valor de la propiedad acccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCY(String value) {
            this.acccy = value;
        }

        /**
         * Obtiene el valor de la propiedad maxoustbal.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXOUSTBAL() {
            return maxoustbal;
        }

        /**
         * Define el valor de la propiedad maxoustbal.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXOUSTBAL(BigDecimal value) {
            this.maxoustbal = value;
        }

        /**
         * Obtiene el valor de la propiedad month.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMONTH() {
            return month;
        }

        /**
         * Define el valor de la propiedad month.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMONTH(String value) {
            this.month = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPECTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OUTSTANDING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADVANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPBALBRKUP" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compname",
        "compccy",
        "expected",
        "overdue",
        "outstanding",
        "advance",
        "lcybal",
        "valdt",
        "compbalbrkup"
    })
    public static class AccStats {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "COMPCCY")
        protected String compccy;
        @XmlElement(name = "EXPECTED")
        protected BigDecimal expected;
        @XmlElement(name = "OVERDUE")
        protected BigDecimal overdue;
        @XmlElement(name = "OUTSTANDING")
        protected String outstanding;
        @XmlElement(name = "ADVANCE")
        protected BigDecimal advance;
        @XmlElement(name = "LCY_BAL")
        protected BigDecimal lcybal;
        @XmlElement(name = "VALDT")
        protected String valdt;
        @XmlElement(name = "COMPBALBRKUP")
        protected List<AccountStatsFullType.AccStats.COMPBALBRKUP> compbalbrkup;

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
         * Obtiene el valor de la propiedad compccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCCY() {
            return compccy;
        }

        /**
         * Define el valor de la propiedad compccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCCY(String value) {
            this.compccy = value;
        }

        /**
         * Obtiene el valor de la propiedad expected.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXPECTED() {
            return expected;
        }

        /**
         * Define el valor de la propiedad expected.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXPECTED(BigDecimal value) {
            this.expected = value;
        }

        /**
         * Obtiene el valor de la propiedad overdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERDUE() {
            return overdue;
        }

        /**
         * Define el valor de la propiedad overdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERDUE(BigDecimal value) {
            this.overdue = value;
        }

        /**
         * Obtiene el valor de la propiedad outstanding.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOUTSTANDING() {
            return outstanding;
        }

        /**
         * Define el valor de la propiedad outstanding.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOUTSTANDING(String value) {
            this.outstanding = value;
        }

        /**
         * Obtiene el valor de la propiedad advance.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADVANCE() {
            return advance;
        }

        /**
         * Define el valor de la propiedad advance.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADVANCE(BigDecimal value) {
            this.advance = value;
        }

        /**
         * Obtiene el valor de la propiedad lcybal.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLCYBAL() {
            return lcybal;
        }

        /**
         * Define el valor de la propiedad lcybal.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLCYBAL(BigDecimal value) {
            this.lcybal = value;
        }

        /**
         * Obtiene el valor de la propiedad valdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALDT() {
            return valdt;
        }

        /**
         * Define el valor de la propiedad valdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALDT(String value) {
            this.valdt = value;
        }

        /**
         * Gets the value of the compbalbrkup property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compbalbrkup property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPBALBRKUP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AccountStatsFullType.AccStats.COMPBALBRKUP }
         * 
         * 
         * @return
         *     The value of the compbalbrkup property.
         */
        public List<AccountStatsFullType.AccStats.COMPBALBRKUP> getCOMPBALBRKUP() {
            if (compbalbrkup == null) {
                compbalbrkup = new ArrayList<>();
            }
            return this.compbalbrkup;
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "compname",
            "balance",
            "glcode",
            "gltype",
            "lcybal",
            "status"
        })
        public static class COMPBALBRKUP {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "BALANCE")
            protected BigDecimal balance;
            @XmlElement(name = "GLCODE")
            protected String glcode;
            @XmlElement(name = "GLTYPE")
            protected String gltype;
            @XmlElement(name = "LCYBAL")
            protected BigDecimal lcybal;
            @XmlElement(name = "STATUS")
            protected String status;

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
             * Obtiene el valor de la propiedad balance.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getBALANCE() {
                return balance;
            }

            /**
             * Define el valor de la propiedad balance.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setBALANCE(BigDecimal value) {
                this.balance = value;
            }

            /**
             * Obtiene el valor de la propiedad glcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLCODE() {
                return glcode;
            }

            /**
             * Define el valor de la propiedad glcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLCODE(String value) {
                this.glcode = value;
            }

            /**
             * Obtiene el valor de la propiedad gltype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLTYPE() {
                return gltype;
            }

            /**
             * Define el valor de la propiedad gltype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLTYPE(String value) {
                this.gltype = value;
            }

            /**
             * Obtiene el valor de la propiedad lcybal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYBAL() {
                return lcybal;
            }

            /**
             * Define el valor de la propiedad lcybal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYBAL(BigDecimal value) {
                this.lcybal = value;
            }

            /**
             * Obtiene el valor de la propiedad status.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATUS() {
                return status;
            }

            /**
             * Define el valor de la propiedad status.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATUS(String value) {
                this.status = value;
            }

        }

    }

}
