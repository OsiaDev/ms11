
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
 * <p>Clase Java para ImportLicenseUtil-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ImportLicenseUtil-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="UTIL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="UTIL_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="License-Utils-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="QUANTITY_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIC_AMOUNT_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="QUANTITY_REINSTATED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIC_AMOUNT_REINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTREMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIC_QUANTITY_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIC_QUANTITY_REINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Summary" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EXPDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LICENSE_UTIL_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UTIL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UTIL_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOT_LICENSE_AMNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOT_LIC_AMT_UTIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOT_LIC_AMT_REIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOT_LIC_AMT_AVAIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REINSTATEMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UTIL_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ImportLicenseUtil-Create-IO-Type", propOrder = {
    "utilrefno",
    "authstat",
    "importlicenseno",
    "utilesn",
    "licenseUtilsDetail",
    "summary"
})
public class ImportLicenseUtilCreateIOType {

    @XmlElement(name = "UTIL_REF_NO", required = true)
    protected String utilrefno;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "IMPORT_LICENSE_NO", required = true)
    protected String importlicenseno;
    @XmlElement(name = "UTIL_ESN", required = true)
    protected BigDecimal utilesn;
    @XmlElement(name = "License-Utils-Detail")
    protected List<ImportLicenseUtilCreateIOType.LicenseUtilsDetail> licenseUtilsDetail;
    @XmlElement(name = "Summary")
    protected ImportLicenseUtilCreateIOType.Summary summary;

    /**
     * Obtiene el valor de la propiedad utilrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUTILREFNO() {
        return utilrefno;
    }

    /**
     * Define el valor de la propiedad utilrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUTILREFNO(String value) {
        this.utilrefno = value;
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
     * Obtiene el valor de la propiedad importlicenseno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIMPORTLICENSENO() {
        return importlicenseno;
    }

    /**
     * Define el valor de la propiedad importlicenseno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIMPORTLICENSENO(String value) {
        this.importlicenseno = value;
    }

    /**
     * Obtiene el valor de la propiedad utilesn.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUTILESN() {
        return utilesn;
    }

    /**
     * Define el valor de la propiedad utilesn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUTILESN(BigDecimal value) {
        this.utilesn = value;
    }

    /**
     * Gets the value of the licenseUtilsDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the licenseUtilsDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLicenseUtilsDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ImportLicenseUtilCreateIOType.LicenseUtilsDetail }
     * 
     * 
     * @return
     *     The value of the licenseUtilsDetail property.
     */
    public List<ImportLicenseUtilCreateIOType.LicenseUtilsDetail> getLicenseUtilsDetail() {
        if (licenseUtilsDetail == null) {
            licenseUtilsDetail = new ArrayList<>();
        }
        return this.licenseUtilsDetail;
    }

    /**
     * Obtiene el valor de la propiedad summary.
     * 
     * @return
     *     possible object is
     *     {@link ImportLicenseUtilCreateIOType.Summary }
     *     
     */
    public ImportLicenseUtilCreateIOType.Summary getSummary() {
        return summary;
    }

    /**
     * Define el valor de la propiedad summary.
     * 
     * @param value
     *     allowed object is
     *     {@link ImportLicenseUtilCreateIOType.Summary }
     *     
     */
    public void setSummary(ImportLicenseUtilCreateIOType.Summary value) {
        this.summary = value;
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
     *         <element name="QUANTITY_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIC_AMOUNT_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="QUANTITY_REINSTATED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIC_AMOUNT_REINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTREMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIC_QUANTITY_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIC_QUANTITY_REINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "quantityutilized",
        "licamountutilized",
        "quantityreinstated",
        "licamountreins",
        "intremrks",
        "licquantityutilized",
        "licquantityreins"
    })
    public static class LicenseUtilsDetail {

        @XmlElement(name = "QUANTITY_UTILIZED")
        protected BigDecimal quantityutilized;
        @XmlElement(name = "LIC_AMOUNT_UTILIZED")
        protected BigDecimal licamountutilized;
        @XmlElement(name = "QUANTITY_REINSTATED")
        protected BigDecimal quantityreinstated;
        @XmlElement(name = "LIC_AMOUNT_REINS")
        protected BigDecimal licamountreins;
        @XmlElement(name = "INTREMRKS")
        protected String intremrks;
        @XmlElement(name = "LIC_QUANTITY_UTILIZED")
        protected BigDecimal licquantityutilized;
        @XmlElement(name = "LIC_QUANTITY_REINS")
        protected BigDecimal licquantityreins;

        /**
         * Obtiene el valor de la propiedad quantityutilized.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUANTITYUTILIZED() {
            return quantityutilized;
        }

        /**
         * Define el valor de la propiedad quantityutilized.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUANTITYUTILIZED(BigDecimal value) {
            this.quantityutilized = value;
        }

        /**
         * Obtiene el valor de la propiedad licamountutilized.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICAMOUNTUTILIZED() {
            return licamountutilized;
        }

        /**
         * Define el valor de la propiedad licamountutilized.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICAMOUNTUTILIZED(BigDecimal value) {
            this.licamountutilized = value;
        }

        /**
         * Obtiene el valor de la propiedad quantityreinstated.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUANTITYREINSTATED() {
            return quantityreinstated;
        }

        /**
         * Define el valor de la propiedad quantityreinstated.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUANTITYREINSTATED(BigDecimal value) {
            this.quantityreinstated = value;
        }

        /**
         * Obtiene el valor de la propiedad licamountreins.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICAMOUNTREINS() {
            return licamountreins;
        }

        /**
         * Define el valor de la propiedad licamountreins.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICAMOUNTREINS(BigDecimal value) {
            this.licamountreins = value;
        }

        /**
         * Obtiene el valor de la propiedad intremrks.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREMRKS() {
            return intremrks;
        }

        /**
         * Define el valor de la propiedad intremrks.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREMRKS(String value) {
            this.intremrks = value;
        }

        /**
         * Obtiene el valor de la propiedad licquantityutilized.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICQUANTITYUTILIZED() {
            return licquantityutilized;
        }

        /**
         * Define el valor de la propiedad licquantityutilized.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICQUANTITYUTILIZED(BigDecimal value) {
            this.licquantityutilized = value;
        }

        /**
         * Obtiene el valor de la propiedad licquantityreins.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICQUANTITYREINS() {
            return licquantityreins;
        }

        /**
         * Define el valor de la propiedad licquantityreins.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICQUANTITYREINS(BigDecimal value) {
            this.licquantityreins = value;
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
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EXPDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LICENSE_UTIL_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UTIL_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UTIL_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOT_LICENSE_AMNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOT_LIC_AMT_UTIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOT_LIC_AMT_REIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOT_LIC_AMT_AVAIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REINSTATEMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UTIL_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "authstat",
        "customerno",
        "importlicenseno",
        "issuedate",
        "effdate",
        "expdate",
        "licenseutilbasis",
        "utilrefno",
        "utildate",
        "currency",
        "totlicenseamnt",
        "totlicamtutil",
        "totlicamtrein",
        "totlicamtavail",
        "reinstatementdate",
        "utilbrn",
        "eventcode"
    })
    public static class Summary {

        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "CUSTOMER_NO")
        protected String customerno;
        @XmlElement(name = "IMPORT_LICENSE_NO")
        protected String importlicenseno;
        @XmlElement(name = "ISSUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar issuedate;
        @XmlElement(name = "EFFDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdate;
        @XmlElement(name = "EXPDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expdate;
        @XmlElement(name = "LICENSE_UTIL_BASIS")
        protected String licenseutilbasis;
        @XmlElement(name = "UTIL_REF_NO")
        protected String utilrefno;
        @XmlElement(name = "UTIL_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar utildate;
        @XmlElement(name = "CURRENCY")
        protected String currency;
        @XmlElement(name = "TOT_LICENSE_AMNT")
        protected BigDecimal totlicenseamnt;
        @XmlElement(name = "TOT_LIC_AMT_UTIL")
        protected BigDecimal totlicamtutil;
        @XmlElement(name = "TOT_LIC_AMT_REIN")
        protected BigDecimal totlicamtrein;
        @XmlElement(name = "TOT_LIC_AMT_AVAIL")
        protected BigDecimal totlicamtavail;
        @XmlElement(name = "REINSTATEMENT_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar reinstatementdate;
        @XmlElement(name = "UTIL_BRN")
        protected String utilbrn;
        @XmlElement(name = "EVENT_CODE")
        protected String eventcode;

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
         * Obtiene el valor de la propiedad customerno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTOMERNO() {
            return customerno;
        }

        /**
         * Define el valor de la propiedad customerno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTOMERNO(String value) {
            this.customerno = value;
        }

        /**
         * Obtiene el valor de la propiedad importlicenseno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIMPORTLICENSENO() {
            return importlicenseno;
        }

        /**
         * Define el valor de la propiedad importlicenseno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIMPORTLICENSENO(String value) {
            this.importlicenseno = value;
        }

        /**
         * Obtiene el valor de la propiedad issuedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getISSUEDATE() {
            return issuedate;
        }

        /**
         * Define el valor de la propiedad issuedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setISSUEDATE(XMLGregorianCalendar value) {
            this.issuedate = value;
        }

        /**
         * Obtiene el valor de la propiedad effdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDATE() {
            return effdate;
        }

        /**
         * Define el valor de la propiedad effdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDATE(XMLGregorianCalendar value) {
            this.effdate = value;
        }

        /**
         * Obtiene el valor de la propiedad expdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEXPDATE() {
            return expdate;
        }

        /**
         * Define el valor de la propiedad expdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEXPDATE(XMLGregorianCalendar value) {
            this.expdate = value;
        }

        /**
         * Obtiene el valor de la propiedad licenseutilbasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLICENSEUTILBASIS() {
            return licenseutilbasis;
        }

        /**
         * Define el valor de la propiedad licenseutilbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLICENSEUTILBASIS(String value) {
            this.licenseutilbasis = value;
        }

        /**
         * Obtiene el valor de la propiedad utilrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUTILREFNO() {
            return utilrefno;
        }

        /**
         * Define el valor de la propiedad utilrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUTILREFNO(String value) {
            this.utilrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad utildate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getUTILDATE() {
            return utildate;
        }

        /**
         * Define el valor de la propiedad utildate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setUTILDATE(XMLGregorianCalendar value) {
            this.utildate = value;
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
         * Obtiene el valor de la propiedad totlicenseamnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTLICENSEAMNT() {
            return totlicenseamnt;
        }

        /**
         * Define el valor de la propiedad totlicenseamnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTLICENSEAMNT(BigDecimal value) {
            this.totlicenseamnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totlicamtutil.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTLICAMTUTIL() {
            return totlicamtutil;
        }

        /**
         * Define el valor de la propiedad totlicamtutil.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTLICAMTUTIL(BigDecimal value) {
            this.totlicamtutil = value;
        }

        /**
         * Obtiene el valor de la propiedad totlicamtrein.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTLICAMTREIN() {
            return totlicamtrein;
        }

        /**
         * Define el valor de la propiedad totlicamtrein.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTLICAMTREIN(BigDecimal value) {
            this.totlicamtrein = value;
        }

        /**
         * Obtiene el valor de la propiedad totlicamtavail.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTLICAMTAVAIL() {
            return totlicamtavail;
        }

        /**
         * Define el valor de la propiedad totlicamtavail.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTLICAMTAVAIL(BigDecimal value) {
            this.totlicamtavail = value;
        }

        /**
         * Obtiene el valor de la propiedad reinstatementdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREINSTATEMENTDATE() {
            return reinstatementdate;
        }

        /**
         * Define el valor de la propiedad reinstatementdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREINSTATEMENTDATE(XMLGregorianCalendar value) {
            this.reinstatementdate = value;
        }

        /**
         * Obtiene el valor de la propiedad utilbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUTILBRN() {
            return utilbrn;
        }

        /**
         * Define el valor de la propiedad utilbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUTILBRN(String value) {
            this.utilbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad eventcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCODE() {
            return eventcode;
        }

        /**
         * Define el valor de la propiedad eventcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCODE(String value) {
            this.eventcode = value;
        }

    }

}
