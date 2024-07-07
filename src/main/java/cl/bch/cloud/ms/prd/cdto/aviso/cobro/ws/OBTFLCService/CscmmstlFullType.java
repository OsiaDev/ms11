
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
 * <p>Clase Java para Cscmmstl-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Cscmmstl-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCOUNTNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLEMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MULTISETTLEMENTMODEDETAILS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHEQUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLEARING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSTRUMENTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MODE_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENTACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENTCURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENTAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLEMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAWEE_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FCCREFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENTGLOBALACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Accounting-Entries" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AC_ENTRY_SR_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Unprocessed" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENTSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="TRNREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
@XmlType(name = "Cscmmstl-Full-Type", propOrder = {
    "accountnumber",
    "branchcode",
    "modulecode",
    "referenceno",
    "settlementtype",
    "multisettlementmodedetails"
})
public class CscmmstlFullType {

    @XmlElement(name = "ACCOUNTNUMBER")
    protected String accountnumber;
    @XmlElement(name = "BRANCHCODE")
    protected String branchcode;
    @XmlElement(name = "MODULECODE")
    protected String modulecode;
    @XmlElement(name = "REFERENCENO")
    protected String referenceno;
    @XmlElement(name = "SETTLEMENT_TYPE")
    protected String settlementtype;
    @XmlElement(name = "MULTISETTLEMENTMODEDETAILS")
    protected List<CscmmstlFullType.MULTISETTLEMENTMODEDETAILS> multisettlementmodedetails;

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
     * Obtiene el valor de la propiedad modulecode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULECODE() {
        return modulecode;
    }

    /**
     * Define el valor de la propiedad modulecode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULECODE(String value) {
        this.modulecode = value;
    }

    /**
     * Obtiene el valor de la propiedad referenceno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFERENCENO() {
        return referenceno;
    }

    /**
     * Define el valor de la propiedad referenceno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFERENCENO(String value) {
        this.referenceno = value;
    }

    /**
     * Obtiene el valor de la propiedad settlementtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLEMENTTYPE() {
        return settlementtype;
    }

    /**
     * Define el valor de la propiedad settlementtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLEMENTTYPE(String value) {
        this.settlementtype = value;
    }

    /**
     * Gets the value of the multisettlementmodedetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the multisettlementmodedetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMULTISETTLEMENTMODEDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CscmmstlFullType.MULTISETTLEMENTMODEDETAILS }
     * 
     * 
     * @return
     *     The value of the multisettlementmodedetails property.
     */
    public List<CscmmstlFullType.MULTISETTLEMENTMODEDETAILS> getMULTISETTLEMENTMODEDETAILS() {
        if (multisettlementmodedetails == null) {
            multisettlementmodedetails = new ArrayList<>();
        }
        return this.multisettlementmodedetails;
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
     *         <element name="CHEQUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLEARING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSTRUMENTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MODE_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENTACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENTCURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENTAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLEMENTBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAWEE_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FCCREFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENTGLOBALACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Accounting-Entries" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AC_ENTRY_SR_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Unprocessed" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENTSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="TRNREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "chequedate",
        "clearingbank",
        "clearingbranch",
        "clearingtype",
        "exchrate",
        "instrumentno",
        "issubrn",
        "moderefno",
        "orgexchrate",
        "event",
        "routingno",
        "settlementaccount",
        "settlementcurrency",
        "settlementamount",
        "settlementbranch",
        "settlementmode",
        "draweeaccount",
        "fccreferenceno",
        "settlementglobalacc",
        "accountingEntries",
        "unprocessed"
    })
    public static class MULTISETTLEMENTMODEDETAILS {

        @XmlElement(name = "CHEQUEDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar chequedate;
        @XmlElement(name = "CLEARING_BANK")
        protected String clearingbank;
        @XmlElement(name = "CLEARING_BRANCH")
        protected String clearingbranch;
        @XmlElement(name = "CLEARING_TYPE")
        protected String clearingtype;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "INSTRUMENTNO")
        protected String instrumentno;
        @XmlElement(name = "ISSUBRN")
        protected String issubrn;
        @XmlElement(name = "MODE_REF_NO", required = true)
        protected String moderefno;
        @XmlElement(name = "ORGEXCHRATE")
        protected BigDecimal orgexchrate;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "ROUTINGNO")
        protected String routingno;
        @XmlElement(name = "SETTLEMENTACCOUNT")
        protected String settlementaccount;
        @XmlElement(name = "SETTLEMENTCURRENCY")
        protected String settlementcurrency;
        @XmlElement(name = "SETTLEMENTAMOUNT")
        protected BigDecimal settlementamount;
        @XmlElement(name = "SETTLEMENTBRANCH")
        protected String settlementbranch;
        @XmlElement(name = "SETTLEMENTMODE")
        protected String settlementmode;
        @XmlElement(name = "DRAWEE_ACCOUNT")
        protected String draweeaccount;
        @XmlElement(name = "FCCREFERENCENO")
        protected String fccreferenceno;
        @XmlElement(name = "SETTLEMENTGLOBALACC")
        protected String settlementglobalacc;
        @XmlElement(name = "Accounting-Entries")
        protected List<CscmmstlFullType.MULTISETTLEMENTMODEDETAILS.AccountingEntries> accountingEntries;
        @XmlElement(name = "Unprocessed")
        protected List<CscmmstlFullType.MULTISETTLEMENTMODEDETAILS.Unprocessed> unprocessed;

        /**
         * Obtiene el valor de la propiedad chequedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCHEQUEDATE() {
            return chequedate;
        }

        /**
         * Define el valor de la propiedad chequedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCHEQUEDATE(XMLGregorianCalendar value) {
            this.chequedate = value;
        }

        /**
         * Obtiene el valor de la propiedad clearingbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGBANK() {
            return clearingbank;
        }

        /**
         * Define el valor de la propiedad clearingbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGBANK(String value) {
            this.clearingbank = value;
        }

        /**
         * Obtiene el valor de la propiedad clearingbranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGBRANCH() {
            return clearingbranch;
        }

        /**
         * Define el valor de la propiedad clearingbranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGBRANCH(String value) {
            this.clearingbranch = value;
        }

        /**
         * Obtiene el valor de la propiedad clearingtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGTYPE() {
            return clearingtype;
        }

        /**
         * Define el valor de la propiedad clearingtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGTYPE(String value) {
            this.clearingtype = value;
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
         * Obtiene el valor de la propiedad issubrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSUBRN() {
            return issubrn;
        }

        /**
         * Define el valor de la propiedad issubrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSUBRN(String value) {
            this.issubrn = value;
        }

        /**
         * Obtiene el valor de la propiedad moderefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODEREFNO() {
            return moderefno;
        }

        /**
         * Define el valor de la propiedad moderefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODEREFNO(String value) {
            this.moderefno = value;
        }

        /**
         * Obtiene el valor de la propiedad orgexchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGEXCHRATE() {
            return orgexchrate;
        }

        /**
         * Define el valor de la propiedad orgexchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGEXCHRATE(BigDecimal value) {
            this.orgexchrate = value;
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
         * Obtiene el valor de la propiedad settlementaccount.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTACCOUNT() {
            return settlementaccount;
        }

        /**
         * Define el valor de la propiedad settlementaccount.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTACCOUNT(String value) {
            this.settlementaccount = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementcurrency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTCURRENCY() {
            return settlementcurrency;
        }

        /**
         * Define el valor de la propiedad settlementcurrency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTCURRENCY(String value) {
            this.settlementcurrency = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTAMOUNT() {
            return settlementamount;
        }

        /**
         * Define el valor de la propiedad settlementamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTAMOUNT(BigDecimal value) {
            this.settlementamount = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementbranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTBRANCH() {
            return settlementbranch;
        }

        /**
         * Define el valor de la propiedad settlementbranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTBRANCH(String value) {
            this.settlementbranch = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTMODE() {
            return settlementmode;
        }

        /**
         * Define el valor de la propiedad settlementmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTMODE(String value) {
            this.settlementmode = value;
        }

        /**
         * Obtiene el valor de la propiedad draweeaccount.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRAWEEACCOUNT() {
            return draweeaccount;
        }

        /**
         * Define el valor de la propiedad draweeaccount.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRAWEEACCOUNT(String value) {
            this.draweeaccount = value;
        }

        /**
         * Obtiene el valor de la propiedad fccreferenceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFCCREFERENCENO() {
            return fccreferenceno;
        }

        /**
         * Define el valor de la propiedad fccreferenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFCCREFERENCENO(String value) {
            this.fccreferenceno = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementglobalacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTGLOBALACC() {
            return settlementglobalacc;
        }

        /**
         * Define el valor de la propiedad settlementglobalacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTGLOBALACC(String value) {
            this.settlementglobalacc = value;
        }

        /**
         * Gets the value of the accountingEntries property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accountingEntries property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccountingEntries().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CscmmstlFullType.MULTISETTLEMENTMODEDETAILS.AccountingEntries }
         * 
         * 
         * @return
         *     The value of the accountingEntries property.
         */
        public List<CscmmstlFullType.MULTISETTLEMENTMODEDETAILS.AccountingEntries> getAccountingEntries() {
            if (accountingEntries == null) {
                accountingEntries = new ArrayList<>();
            }
            return this.accountingEntries;
        }

        /**
         * Gets the value of the unprocessed property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the unprocessed property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUnprocessed().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CscmmstlFullType.MULTISETTLEMENTMODEDETAILS.Unprocessed }
         * 
         * 
         * @return
         *     The value of the unprocessed property.
         */
        public List<CscmmstlFullType.MULTISETTLEMENTMODEDETAILS.Unprocessed> getUnprocessed() {
            if (unprocessed == null) {
                unprocessed = new ArrayList<>();
            }
            return this.unprocessed;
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
         *         <element name="AC_ENTRY_SR_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "acentrysrno",
            "acno",
            "amounttag",
            "event",
            "exchrate",
            "fcyamount",
            "lcyamount",
            "trncode",
            "trndt",
            "valuedt",
            "drcrind"
        })
        public static class AccountingEntries {

            @XmlElement(name = "ACCCY")
            protected String acccy;
            @XmlElement(name = "AC_ENTRY_SR_NO")
            protected BigDecimal acentrysrno;
            @XmlElement(name = "ACNO")
            protected String acno;
            @XmlElement(name = "AMOUNTTAG")
            protected String amounttag;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "EXCHRATE")
            protected BigDecimal exchrate;
            @XmlElement(name = "FCYAMOUNT")
            protected BigDecimal fcyamount;
            @XmlElement(name = "LCYAMOUNT")
            protected BigDecimal lcyamount;
            @XmlElement(name = "TRNCODE")
            protected String trncode;
            @XmlElement(name = "TRNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trndt;
            @XmlElement(name = "VALUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valuedt;
            @XmlElement(name = "DRCRIND")
            protected String drcrind;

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
             * Obtiene el valor de la propiedad acentrysrno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACENTRYSRNO() {
                return acentrysrno;
            }

            /**
             * Define el valor de la propiedad acentrysrno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACENTRYSRNO(BigDecimal value) {
                this.acentrysrno = value;
            }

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
             * Obtiene el valor de la propiedad amounttag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMOUNTTAG() {
                return amounttag;
            }

            /**
             * Define el valor de la propiedad amounttag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMOUNTTAG(String value) {
                this.amounttag = value;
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
             * Obtiene el valor de la propiedad fcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFCYAMOUNT() {
                return fcyamount;
            }

            /**
             * Define el valor de la propiedad fcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFCYAMOUNT(BigDecimal value) {
                this.fcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYAMOUNT() {
                return lcyamount;
            }

            /**
             * Define el valor de la propiedad lcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYAMOUNT(BigDecimal value) {
                this.lcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad trncode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNCODE() {
                return trncode;
            }

            /**
             * Define el valor de la propiedad trncode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNCODE(String value) {
                this.trncode = value;
            }

            /**
             * Obtiene el valor de la propiedad trndt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getTRNDT() {
                return trndt;
            }

            /**
             * Define el valor de la propiedad trndt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setTRNDT(XMLGregorianCalendar value) {
                this.trndt = value;
            }

            /**
             * Obtiene el valor de la propiedad valuedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getVALUEDT() {
                return valuedt;
            }

            /**
             * Define el valor de la propiedad valuedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setVALUEDT(XMLGregorianCalendar value) {
                this.valuedt = value;
            }

            /**
             * Obtiene el valor de la propiedad drcrind.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRCRIND() {
                return drcrind;
            }

            /**
             * Define el valor de la propiedad drcrind.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRCRIND(String value) {
                this.drcrind = value;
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
         *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACENTRYSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENTSRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="TRNCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="TRNREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VALUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "acccy",
            "acentrysrno",
            "acno",
            "amounttag",
            "drcrind",
            "event",
            "eventsrno",
            "exchrate",
            "fcyamount",
            "lcyamount",
            "trncode",
            "trndt",
            "trnrefno",
            "valuedt"
        })
        public static class Unprocessed {

            @XmlElement(name = "BRANCH")
            protected String branch;
            @XmlElement(name = "ACCCY")
            protected String acccy;
            @XmlElement(name = "ACENTRYSRNO")
            protected BigDecimal acentrysrno;
            @XmlElement(name = "ACNO")
            protected String acno;
            @XmlElement(name = "AMOUNTTAG")
            protected String amounttag;
            @XmlElement(name = "DRCRIND")
            protected String drcrind;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "EVENTSRNO")
            protected BigDecimal eventsrno;
            @XmlElement(name = "EXCHRATE")
            protected BigDecimal exchrate;
            @XmlElement(name = "FCYAMOUNT")
            protected BigDecimal fcyamount;
            @XmlElement(name = "LCYAMOUNT")
            protected BigDecimal lcyamount;
            @XmlElement(name = "TRNCODE")
            protected String trncode;
            @XmlElement(name = "TRNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trndt;
            @XmlElement(name = "TRNREFNO")
            protected String trnrefno;
            @XmlElement(name = "VALUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valuedt;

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
             * Obtiene el valor de la propiedad acentrysrno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACENTRYSRNO() {
                return acentrysrno;
            }

            /**
             * Define el valor de la propiedad acentrysrno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACENTRYSRNO(BigDecimal value) {
                this.acentrysrno = value;
            }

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
             * Obtiene el valor de la propiedad amounttag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMOUNTTAG() {
                return amounttag;
            }

            /**
             * Define el valor de la propiedad amounttag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMOUNTTAG(String value) {
                this.amounttag = value;
            }

            /**
             * Obtiene el valor de la propiedad drcrind.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRCRIND() {
                return drcrind;
            }

            /**
             * Define el valor de la propiedad drcrind.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRCRIND(String value) {
                this.drcrind = value;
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
             * Obtiene el valor de la propiedad eventsrno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVENTSRNO() {
                return eventsrno;
            }

            /**
             * Define el valor de la propiedad eventsrno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVENTSRNO(BigDecimal value) {
                this.eventsrno = value;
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
             * Obtiene el valor de la propiedad fcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFCYAMOUNT() {
                return fcyamount;
            }

            /**
             * Define el valor de la propiedad fcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFCYAMOUNT(BigDecimal value) {
                this.fcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYAMOUNT() {
                return lcyamount;
            }

            /**
             * Define el valor de la propiedad lcyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYAMOUNT(BigDecimal value) {
                this.lcyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad trncode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNCODE() {
                return trncode;
            }

            /**
             * Define el valor de la propiedad trncode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNCODE(String value) {
                this.trncode = value;
            }

            /**
             * Obtiene el valor de la propiedad trndt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getTRNDT() {
                return trndt;
            }

            /**
             * Define el valor de la propiedad trndt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setTRNDT(XMLGregorianCalendar value) {
                this.trndt = value;
            }

            /**
             * Obtiene el valor de la propiedad trnrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNREFNO() {
                return trnrefno;
            }

            /**
             * Define el valor de la propiedad trnrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNREFNO(String value) {
                this.trnrefno = value;
            }

            /**
             * Obtiene el valor de la propiedad valuedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getVALUEDT() {
                return valuedt;
            }

            /**
             * Define el valor de la propiedad valuedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setVALUEDT(XMLGregorianCalendar value) {
                this.valuedt = value;
            }

        }

    }

}
