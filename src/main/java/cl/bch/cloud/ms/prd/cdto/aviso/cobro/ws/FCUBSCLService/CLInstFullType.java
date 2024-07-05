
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
 * <p>Clase Java para CLInst-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLInst-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO1" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRNCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USRDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMOUNTUTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Inst-Summary" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SCHDLDUDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SCHDLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MINAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHEDULE_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Inst-Detail" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Amt-Paid" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="PAIDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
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
 *         <element name="Inst-Summary-Oll" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AVAILABLECREDITLIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNBILLEDUTILIZATION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "CLInst-Full-Type", propOrder = {
    "accno1",
    "brncode",
    "applno",
    "customerid",
    "prodcd",
    "valdt",
    "matdt",
    "ccy",
    "amtfinanced",
    "usrdefstat",
    "altacc",
    "amountutilized",
    "instSummary",
    "instSummaryOll"
})
public class CLInstFullType {

    @XmlElement(name = "ACCNO1", required = true)
    protected String accno1;
    @XmlElement(name = "BRNCODE", required = true)
    protected String brncode;
    @XmlElement(name = "APPLNO")
    protected String applno;
    @XmlElement(name = "CUSTOMER_ID")
    protected String customerid;
    @XmlElement(name = "PRODCD")
    protected String prodcd;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "AMTFINANCED")
    protected BigDecimal amtfinanced;
    @XmlElement(name = "USRDEFSTAT")
    protected String usrdefstat;
    @XmlElement(name = "ALTACC")
    protected String altacc;
    @XmlElement(name = "AMOUNTUTILIZED")
    protected BigDecimal amountutilized;
    @XmlElement(name = "Inst-Summary")
    protected List<CLInstFullType.InstSummary> instSummary;
    @XmlElement(name = "Inst-Summary-Oll")
    protected CLInstFullType.InstSummaryOll instSummaryOll;

    /**
     * Obtiene el valor de la propiedad accno1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNO1() {
        return accno1;
    }

    /**
     * Define el valor de la propiedad accno1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNO1(String value) {
        this.accno1 = value;
    }

    /**
     * Obtiene el valor de la propiedad brncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNCODE() {
        return brncode;
    }

    /**
     * Define el valor de la propiedad brncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNCODE(String value) {
        this.brncode = value;
    }

    /**
     * Obtiene el valor de la propiedad applno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLNO() {
        return applno;
    }

    /**
     * Define el valor de la propiedad applno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLNO(String value) {
        this.applno = value;
    }

    /**
     * Obtiene el valor de la propiedad customerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERID() {
        return customerid;
    }

    /**
     * Define el valor de la propiedad customerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERID(String value) {
        this.customerid = value;
    }

    /**
     * Obtiene el valor de la propiedad prodcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODCD() {
        return prodcd;
    }

    /**
     * Define el valor de la propiedad prodcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODCD(String value) {
        this.prodcd = value;
    }

    /**
     * Obtiene el valor de la propiedad valdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALDT() {
        return valdt;
    }

    /**
     * Define el valor de la propiedad valdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALDT(XMLGregorianCalendar value) {
        this.valdt = value;
    }

    /**
     * Obtiene el valor de la propiedad matdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATDT() {
        return matdt;
    }

    /**
     * Define el valor de la propiedad matdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATDT(XMLGregorianCalendar value) {
        this.matdt = value;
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
     * Obtiene el valor de la propiedad amtfinanced.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTFINANCED() {
        return amtfinanced;
    }

    /**
     * Define el valor de la propiedad amtfinanced.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTFINANCED(BigDecimal value) {
        this.amtfinanced = value;
    }

    /**
     * Obtiene el valor de la propiedad usrdefstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSRDEFSTAT() {
        return usrdefstat;
    }

    /**
     * Define el valor de la propiedad usrdefstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSRDEFSTAT(String value) {
        this.usrdefstat = value;
    }

    /**
     * Obtiene el valor de la propiedad altacc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACC() {
        return altacc;
    }

    /**
     * Define el valor de la propiedad altacc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACC(String value) {
        this.altacc = value;
    }

    /**
     * Obtiene el valor de la propiedad amountutilized.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNTUTILIZED() {
        return amountutilized;
    }

    /**
     * Define el valor de la propiedad amountutilized.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNTUTILIZED(BigDecimal value) {
        this.amountutilized = value;
    }

    /**
     * Gets the value of the instSummary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the instSummary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInstSummary().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLInstFullType.InstSummary }
     * 
     * 
     * @return
     *     The value of the instSummary property.
     */
    public List<CLInstFullType.InstSummary> getInstSummary() {
        if (instSummary == null) {
            instSummary = new ArrayList<>();
        }
        return this.instSummary;
    }

    /**
     * Obtiene el valor de la propiedad instSummaryOll.
     * 
     * @return
     *     possible object is
     *     {@link CLInstFullType.InstSummaryOll }
     *     
     */
    public CLInstFullType.InstSummaryOll getInstSummaryOll() {
        return instSummaryOll;
    }

    /**
     * Define el valor de la propiedad instSummaryOll.
     * 
     * @param value
     *     allowed object is
     *     {@link CLInstFullType.InstSummaryOll }
     *     
     */
    public void setInstSummaryOll(CLInstFullType.InstSummaryOll value) {
        this.instSummaryOll = value;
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
     *         <element name="SCHDLDUDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SCHDLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MINAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHEDULE_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Inst-Detail" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Amt-Paid" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="PAIDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "schdldudt",
        "schdlno",
        "comccy",
        "totamtdue",
        "paybydate",
        "minamtdue",
        "schedulestartdate",
        "instDetail"
    })
    public static class InstSummary {

        @XmlElement(name = "SCHDLDUDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schdldudt;
        @XmlElement(name = "SCHDLNO")
        protected BigDecimal schdlno;
        @XmlElement(name = "COMCCY")
        protected String comccy;
        @XmlElement(name = "TOTAMTDUE")
        protected BigDecimal totamtdue;
        @XmlElement(name = "PAYBYDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar paybydate;
        @XmlElement(name = "MINAMTDUE")
        protected BigDecimal minamtdue;
        @XmlElement(name = "SCHEDULE_START_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schedulestartdate;
        @XmlElement(name = "Inst-Detail")
        protected List<CLInstFullType.InstSummary.InstDetail> instDetail;

        /**
         * Obtiene el valor de la propiedad schdldudt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHDLDUDT() {
            return schdldudt;
        }

        /**
         * Define el valor de la propiedad schdldudt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHDLDUDT(XMLGregorianCalendar value) {
            this.schdldudt = value;
        }

        /**
         * Obtiene el valor de la propiedad schdlno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSCHDLNO() {
            return schdlno;
        }

        /**
         * Define el valor de la propiedad schdlno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSCHDLNO(BigDecimal value) {
            this.schdlno = value;
        }

        /**
         * Obtiene el valor de la propiedad comccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMCCY() {
            return comccy;
        }

        /**
         * Define el valor de la propiedad comccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMCCY(String value) {
            this.comccy = value;
        }

        /**
         * Obtiene el valor de la propiedad totamtdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTDUE() {
            return totamtdue;
        }

        /**
         * Define el valor de la propiedad totamtdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTDUE(BigDecimal value) {
            this.totamtdue = value;
        }

        /**
         * Obtiene el valor de la propiedad paybydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPAYBYDATE() {
            return paybydate;
        }

        /**
         * Define el valor de la propiedad paybydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPAYBYDATE(XMLGregorianCalendar value) {
            this.paybydate = value;
        }

        /**
         * Obtiene el valor de la propiedad minamtdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINAMTDUE() {
            return minamtdue;
        }

        /**
         * Define el valor de la propiedad minamtdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINAMTDUE(BigDecimal value) {
            this.minamtdue = value;
        }

        /**
         * Obtiene el valor de la propiedad schedulestartdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHEDULESTARTDATE() {
            return schedulestartdate;
        }

        /**
         * Define el valor de la propiedad schedulestartdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHEDULESTARTDATE(XMLGregorianCalendar value) {
            this.schedulestartdate = value;
        }

        /**
         * Gets the value of the instDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the instDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getInstDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CLInstFullType.InstSummary.InstDetail }
         * 
         * 
         * @return
         *     The value of the instDetail property.
         */
        public List<CLInstFullType.InstSummary.InstDetail> getInstDetail() {
            if (instDetail == null) {
                instDetail = new ArrayList<>();
            }
            return this.instDetail;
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
         *         <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Amt-Paid" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="PAIDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "stlccy",
            "amtdue",
            "schstat",
            "amtPaid"
        })
        public static class InstDetail {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "STLCCY")
            protected String stlccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "SCHSTAT")
            protected String schstat;
            @XmlElement(name = "Amt-Paid")
            protected List<CLInstFullType.InstSummary.InstDetail.AmtPaid> amtPaid;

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
             * Obtiene el valor de la propiedad stlccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTLCCY() {
                return stlccy;
            }

            /**
             * Define el valor de la propiedad stlccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTLCCY(String value) {
                this.stlccy = value;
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
             * Obtiene el valor de la propiedad schstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTAT() {
                return schstat;
            }

            /**
             * Define el valor de la propiedad schstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTAT(String value) {
                this.schstat = value;
            }

            /**
             * Gets the value of the amtPaid property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the amtPaid property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getAmtPaid().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link CLInstFullType.InstSummary.InstDetail.AmtPaid }
             * 
             * 
             * @return
             *     The value of the amtPaid property.
             */
            public List<CLInstFullType.InstSummary.InstDetail.AmtPaid> getAmtPaid() {
                if (amtPaid == null) {
                    amtPaid = new ArrayList<>();
                }
                return this.amtPaid;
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
             *         <element name="DUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="PAIDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
                "duedt",
                "paiddt",
                "esn",
                "amtpaid",
                "amtwvd",
                "amtcap",
                "execdt",
                "paidstat",
                "startdate"
            })
            public static class AmtPaid {

                @XmlElement(name = "DUEDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedt;
                @XmlElement(name = "PAIDDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar paiddt;
                @XmlElement(name = "ESN")
                protected BigDecimal esn;
                @XmlElement(name = "AMTPAID")
                protected BigDecimal amtpaid;
                @XmlElement(name = "AMTWVD")
                protected BigDecimal amtwvd;
                @XmlElement(name = "AMTCAP")
                protected BigDecimal amtcap;
                @XmlElement(name = "EXECDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar execdt;
                @XmlElement(name = "PAIDSTAT")
                protected String paidstat;
                @XmlElement(name = "START_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar startdate;

                /**
                 * Obtiene el valor de la propiedad duedt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getDUEDT() {
                    return duedt;
                }

                /**
                 * Define el valor de la propiedad duedt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setDUEDT(XMLGregorianCalendar value) {
                    this.duedt = value;
                }

                /**
                 * Obtiene el valor de la propiedad paiddt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getPAIDDT() {
                    return paiddt;
                }

                /**
                 * Define el valor de la propiedad paiddt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setPAIDDT(XMLGregorianCalendar value) {
                    this.paiddt = value;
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
                 * Obtiene el valor de la propiedad amtpaid.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMTPAID() {
                    return amtpaid;
                }

                /**
                 * Define el valor de la propiedad amtpaid.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMTPAID(BigDecimal value) {
                    this.amtpaid = value;
                }

                /**
                 * Obtiene el valor de la propiedad amtwvd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMTWVD() {
                    return amtwvd;
                }

                /**
                 * Define el valor de la propiedad amtwvd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMTWVD(BigDecimal value) {
                    this.amtwvd = value;
                }

                /**
                 * Obtiene el valor de la propiedad amtcap.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMTCAP() {
                    return amtcap;
                }

                /**
                 * Define el valor de la propiedad amtcap.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMTCAP(BigDecimal value) {
                    this.amtcap = value;
                }

                /**
                 * Obtiene el valor de la propiedad execdt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getEXECDT() {
                    return execdt;
                }

                /**
                 * Define el valor de la propiedad execdt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setEXECDT(XMLGregorianCalendar value) {
                    this.execdt = value;
                }

                /**
                 * Obtiene el valor de la propiedad paidstat.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPAIDSTAT() {
                    return paidstat;
                }

                /**
                 * Define el valor de la propiedad paidstat.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPAIDSTAT(String value) {
                    this.paidstat = value;
                }

                /**
                 * Obtiene el valor de la propiedad startdate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSTARTDATE() {
                    return startdate;
                }

                /**
                 * Define el valor de la propiedad startdate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSTARTDATE(XMLGregorianCalendar value) {
                    this.startdate = value;
                }

            }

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
     *         <element name="AVAILABLECREDITLIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNBILLEDUTILIZATION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "availablecreditlimit",
        "unbilledutilization"
    })
    public static class InstSummaryOll {

        @XmlElement(name = "AVAILABLECREDITLIMIT")
        protected BigDecimal availablecreditlimit;
        @XmlElement(name = "UNBILLEDUTILIZATION")
        protected BigDecimal unbilledutilization;

        /**
         * Obtiene el valor de la propiedad availablecreditlimit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAVAILABLECREDITLIMIT() {
            return availablecreditlimit;
        }

        /**
         * Define el valor de la propiedad availablecreditlimit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAVAILABLECREDITLIMIT(BigDecimal value) {
            this.availablecreditlimit = value;
        }

        /**
         * Obtiene el valor de la propiedad unbilledutilization.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUNBILLEDUTILIZATION() {
            return unbilledutilization;
        }

        /**
         * Define el valor de la propiedad unbilledutilization.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUNBILLEDUTILIZATION(BigDecimal value) {
            this.unbilledutilization = value;
        }

    }

}
