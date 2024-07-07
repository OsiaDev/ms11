
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Account-SummaryQuery-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Account-SummaryQuery-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FETCH_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="FETCH_SIZE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALDT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="MATDT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTFINANCED" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="CONTSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USRDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USER_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BOOK_DATE" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="DETERIODT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Query-Order-By" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ORDER_BY_FIELD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDER_BY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Query-Result" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TOTAL_RECORDS" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *                   <element name="TOTAL_PAGES" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *                   <element name="CURRENT_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *                   <element name="Record-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="RECORD_NO" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CONTSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="USRDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="USER_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BOOK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="OUTSTANDING_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DETERIODT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
@XmlType(name = "Account-SummaryQuery-Full-Type", propOrder = {
    "fetchpage",
    "fetchsize",
    "brn",
    "prd",
    "accno",
    "altaccno",
    "custid",
    "primaryapplicantname",
    "valdt",
    "matdt",
    "ccy",
    "amtfinanced",
    "contstats",
    "usrdefstat",
    "authstats",
    "userrefno",
    "bookdate",
    "deteriodt",
    "queryOrderBy",
    "queryResult"
})
public class AccountSummaryQueryFullType {

    @XmlElement(name = "FETCH_PAGE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchpage;
    @XmlElement(name = "FETCH_SIZE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchsize;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "PRD")
    protected String prd;
    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "PRIMARY_APPLICANT_NAME")
    protected String primaryapplicantname;
    @XmlElement(name = "VALDT")
    protected AccountSummaryQueryFullType.VALDT valdt;
    @XmlElement(name = "MATDT")
    protected AccountSummaryQueryFullType.MATDT matdt;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "AMTFINANCED")
    protected AccountSummaryQueryFullType.AMTFINANCED amtfinanced;
    @XmlElement(name = "CONTSTATS")
    protected String contstats;
    @XmlElement(name = "USRDEFSTAT")
    protected String usrdefstat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "USER_REF_NO")
    protected String userrefno;
    @XmlElement(name = "BOOK_DATE")
    protected AccountSummaryQueryFullType.BOOKDATE bookdate;
    @XmlElement(name = "DETERIODT")
    protected AccountSummaryQueryFullType.DETERIODT deteriodt;
    @XmlElement(name = "Query-Order-By")
    protected List<AccountSummaryQueryFullType.QueryOrderBy> queryOrderBy;
    @XmlElement(name = "Query-Result")
    protected AccountSummaryQueryFullType.QueryResult queryResult;

    /**
     * Obtiene el valor de la propiedad fetchpage.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getFETCHPAGE() {
        return fetchpage;
    }

    /**
     * Define el valor de la propiedad fetchpage.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setFETCHPAGE(BigInteger value) {
        this.fetchpage = value;
    }

    /**
     * Obtiene el valor de la propiedad fetchsize.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getFETCHSIZE() {
        return fetchsize;
    }

    /**
     * Define el valor de la propiedad fetchsize.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setFETCHSIZE(BigInteger value) {
        this.fetchsize = value;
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
     * Obtiene el valor de la propiedad prd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRD() {
        return prd;
    }

    /**
     * Define el valor de la propiedad prd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRD(String value) {
        this.prd = value;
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
     * Obtiene el valor de la propiedad primaryapplicantname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMARYAPPLICANTNAME() {
        return primaryapplicantname;
    }

    /**
     * Define el valor de la propiedad primaryapplicantname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMARYAPPLICANTNAME(String value) {
        this.primaryapplicantname = value;
    }

    /**
     * Obtiene el valor de la propiedad valdt.
     * 
     * @return
     *     possible object is
     *     {@link AccountSummaryQueryFullType.VALDT }
     *     
     */
    public AccountSummaryQueryFullType.VALDT getVALDT() {
        return valdt;
    }

    /**
     * Define el valor de la propiedad valdt.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountSummaryQueryFullType.VALDT }
     *     
     */
    public void setVALDT(AccountSummaryQueryFullType.VALDT value) {
        this.valdt = value;
    }

    /**
     * Obtiene el valor de la propiedad matdt.
     * 
     * @return
     *     possible object is
     *     {@link AccountSummaryQueryFullType.MATDT }
     *     
     */
    public AccountSummaryQueryFullType.MATDT getMATDT() {
        return matdt;
    }

    /**
     * Define el valor de la propiedad matdt.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountSummaryQueryFullType.MATDT }
     *     
     */
    public void setMATDT(AccountSummaryQueryFullType.MATDT value) {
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
     *     {@link AccountSummaryQueryFullType.AMTFINANCED }
     *     
     */
    public AccountSummaryQueryFullType.AMTFINANCED getAMTFINANCED() {
        return amtfinanced;
    }

    /**
     * Define el valor de la propiedad amtfinanced.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountSummaryQueryFullType.AMTFINANCED }
     *     
     */
    public void setAMTFINANCED(AccountSummaryQueryFullType.AMTFINANCED value) {
        this.amtfinanced = value;
    }

    /**
     * Obtiene el valor de la propiedad contstats.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTSTATS() {
        return contstats;
    }

    /**
     * Define el valor de la propiedad contstats.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTSTATS(String value) {
        this.contstats = value;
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
     * Obtiene el valor de la propiedad authstats.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTATS() {
        return authstats;
    }

    /**
     * Define el valor de la propiedad authstats.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTATS(String value) {
        this.authstats = value;
    }

    /**
     * Obtiene el valor de la propiedad userrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNO() {
        return userrefno;
    }

    /**
     * Define el valor de la propiedad userrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNO(String value) {
        this.userrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad bookdate.
     * 
     * @return
     *     possible object is
     *     {@link AccountSummaryQueryFullType.BOOKDATE }
     *     
     */
    public AccountSummaryQueryFullType.BOOKDATE getBOOKDATE() {
        return bookdate;
    }

    /**
     * Define el valor de la propiedad bookdate.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountSummaryQueryFullType.BOOKDATE }
     *     
     */
    public void setBOOKDATE(AccountSummaryQueryFullType.BOOKDATE value) {
        this.bookdate = value;
    }

    /**
     * Obtiene el valor de la propiedad deteriodt.
     * 
     * @return
     *     possible object is
     *     {@link AccountSummaryQueryFullType.DETERIODT }
     *     
     */
    public AccountSummaryQueryFullType.DETERIODT getDETERIODT() {
        return deteriodt;
    }

    /**
     * Define el valor de la propiedad deteriodt.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountSummaryQueryFullType.DETERIODT }
     *     
     */
    public void setDETERIODT(AccountSummaryQueryFullType.DETERIODT value) {
        this.deteriodt = value;
    }

    /**
     * Gets the value of the queryOrderBy property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the queryOrderBy property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getQueryOrderBy().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AccountSummaryQueryFullType.QueryOrderBy }
     * 
     * 
     * @return
     *     The value of the queryOrderBy property.
     */
    public List<AccountSummaryQueryFullType.QueryOrderBy> getQueryOrderBy() {
        if (queryOrderBy == null) {
            queryOrderBy = new ArrayList<>();
        }
        return this.queryOrderBy;
    }

    /**
     * Obtiene el valor de la propiedad queryResult.
     * 
     * @return
     *     possible object is
     *     {@link AccountSummaryQueryFullType.QueryResult }
     *     
     */
    public AccountSummaryQueryFullType.QueryResult getQueryResult() {
        return queryResult;
    }

    /**
     * Define el valor de la propiedad queryResult.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountSummaryQueryFullType.QueryResult }
     *     
     */
    public void setQueryResult(AccountSummaryQueryFullType.QueryResult value) {
        this.queryResult = value;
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
     *         <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "lowerbound",
        "upperbound",
        "equals"
    })
    public static class AMTFINANCED {

        @XmlElement(name = "LOWER_BOUND")
        protected BigDecimal lowerbound;
        @XmlElement(name = "UPPER_BOUND")
        protected BigDecimal upperbound;
        @XmlElement(name = "EQUALS")
        protected BigDecimal equals;

        /**
         * Obtiene el valor de la propiedad lowerbound.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOWERBOUND() {
            return lowerbound;
        }

        /**
         * Define el valor de la propiedad lowerbound.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOWERBOUND(BigDecimal value) {
            this.lowerbound = value;
        }

        /**
         * Obtiene el valor de la propiedad upperbound.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUPPERBOUND() {
            return upperbound;
        }

        /**
         * Define el valor de la propiedad upperbound.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUPPERBOUND(BigDecimal value) {
            this.upperbound = value;
        }

        /**
         * Obtiene el valor de la propiedad equals.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEQUALS() {
            return equals;
        }

        /**
         * Define el valor de la propiedad equals.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEQUALS(BigDecimal value) {
            this.equals = value;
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
     *         <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "lowerbound",
        "upperbound",
        "equals"
    })
    public static class BOOKDATE {

        @XmlElement(name = "LOWER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lowerbound;
        @XmlElement(name = "UPPER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar upperbound;
        @XmlElement(name = "EQUALS")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar equals;

        /**
         * Obtiene el valor de la propiedad lowerbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLOWERBOUND() {
            return lowerbound;
        }

        /**
         * Define el valor de la propiedad lowerbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLOWERBOUND(XMLGregorianCalendar value) {
            this.lowerbound = value;
        }

        /**
         * Obtiene el valor de la propiedad upperbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getUPPERBOUND() {
            return upperbound;
        }

        /**
         * Define el valor de la propiedad upperbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setUPPERBOUND(XMLGregorianCalendar value) {
            this.upperbound = value;
        }

        /**
         * Obtiene el valor de la propiedad equals.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEQUALS() {
            return equals;
        }

        /**
         * Define el valor de la propiedad equals.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEQUALS(XMLGregorianCalendar value) {
            this.equals = value;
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
     *         <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "lowerbound",
        "upperbound",
        "equals"
    })
    public static class DETERIODT {

        @XmlElement(name = "LOWER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lowerbound;
        @XmlElement(name = "UPPER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar upperbound;
        @XmlElement(name = "EQUALS")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar equals;

        /**
         * Obtiene el valor de la propiedad lowerbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLOWERBOUND() {
            return lowerbound;
        }

        /**
         * Define el valor de la propiedad lowerbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLOWERBOUND(XMLGregorianCalendar value) {
            this.lowerbound = value;
        }

        /**
         * Obtiene el valor de la propiedad upperbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getUPPERBOUND() {
            return upperbound;
        }

        /**
         * Define el valor de la propiedad upperbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setUPPERBOUND(XMLGregorianCalendar value) {
            this.upperbound = value;
        }

        /**
         * Obtiene el valor de la propiedad equals.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEQUALS() {
            return equals;
        }

        /**
         * Define el valor de la propiedad equals.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEQUALS(XMLGregorianCalendar value) {
            this.equals = value;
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
     *         <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "lowerbound",
        "upperbound",
        "equals"
    })
    public static class MATDT {

        @XmlElement(name = "LOWER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lowerbound;
        @XmlElement(name = "UPPER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar upperbound;
        @XmlElement(name = "EQUALS")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar equals;

        /**
         * Obtiene el valor de la propiedad lowerbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLOWERBOUND() {
            return lowerbound;
        }

        /**
         * Define el valor de la propiedad lowerbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLOWERBOUND(XMLGregorianCalendar value) {
            this.lowerbound = value;
        }

        /**
         * Obtiene el valor de la propiedad upperbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getUPPERBOUND() {
            return upperbound;
        }

        /**
         * Define el valor de la propiedad upperbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setUPPERBOUND(XMLGregorianCalendar value) {
            this.upperbound = value;
        }

        /**
         * Obtiene el valor de la propiedad equals.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEQUALS() {
            return equals;
        }

        /**
         * Define el valor de la propiedad equals.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEQUALS(XMLGregorianCalendar value) {
            this.equals = value;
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
     *         <element name="ORDER_BY_FIELD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDER_BY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "orderbyfield",
        "orderbytype"
    })
    public static class QueryOrderBy {

        @XmlElement(name = "ORDER_BY_FIELD")
        protected String orderbyfield;
        @XmlElement(name = "ORDER_BY_TYPE")
        protected String orderbytype;

        /**
         * Obtiene el valor de la propiedad orderbyfield.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERBYFIELD() {
            return orderbyfield;
        }

        /**
         * Define el valor de la propiedad orderbyfield.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERBYFIELD(String value) {
            this.orderbyfield = value;
        }

        /**
         * Obtiene el valor de la propiedad orderbytype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERBYTYPE() {
            return orderbytype;
        }

        /**
         * Define el valor de la propiedad orderbytype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERBYTYPE(String value) {
            this.orderbytype = value;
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
     *         <element name="TOTAL_RECORDS" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
     *         <element name="TOTAL_PAGES" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
     *         <element name="CURRENT_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
     *         <element name="Record-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="RECORD_NO" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CONTSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="USRDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="USER_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BOOK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="OUTSTANDING_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DETERIODT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "totalrecords",
        "totalpages",
        "currentpage",
        "recordDetails"
    })
    public static class QueryResult {

        @XmlElement(name = "TOTAL_RECORDS")
        @XmlSchemaType(name = "nonNegativeInteger")
        protected BigInteger totalrecords;
        @XmlElement(name = "TOTAL_PAGES")
        @XmlSchemaType(name = "nonNegativeInteger")
        protected BigInteger totalpages;
        @XmlElement(name = "CURRENT_PAGE")
        @XmlSchemaType(name = "nonNegativeInteger")
        protected BigInteger currentpage;
        @XmlElement(name = "Record-Details")
        protected List<AccountSummaryQueryFullType.QueryResult.RecordDetails> recordDetails;

        /**
         * Obtiene el valor de la propiedad totalrecords.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getTOTALRECORDS() {
            return totalrecords;
        }

        /**
         * Define el valor de la propiedad totalrecords.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setTOTALRECORDS(BigInteger value) {
            this.totalrecords = value;
        }

        /**
         * Obtiene el valor de la propiedad totalpages.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getTOTALPAGES() {
            return totalpages;
        }

        /**
         * Define el valor de la propiedad totalpages.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setTOTALPAGES(BigInteger value) {
            this.totalpages = value;
        }

        /**
         * Obtiene el valor de la propiedad currentpage.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getCURRENTPAGE() {
            return currentpage;
        }

        /**
         * Define el valor de la propiedad currentpage.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setCURRENTPAGE(BigInteger value) {
            this.currentpage = value;
        }

        /**
         * Gets the value of the recordDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the recordDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRecordDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AccountSummaryQueryFullType.QueryResult.RecordDetails }
         * 
         * 
         * @return
         *     The value of the recordDetails property.
         */
        public List<AccountSummaryQueryFullType.QueryResult.RecordDetails> getRecordDetails() {
            if (recordDetails == null) {
                recordDetails = new ArrayList<>();
            }
            return this.recordDetails;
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
         *         <element name="RECORD_NO" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CONTSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="USRDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="USER_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BOOK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="OUTSTANDING_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DETERIODT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "recordno",
            "brn",
            "prd",
            "accno",
            "altaccno",
            "custid",
            "primaryapplicantname",
            "valdt",
            "matdt",
            "ccy",
            "amtfinanced",
            "contstats",
            "usrdefstat",
            "authstats",
            "userrefno",
            "bookdate",
            "outstandingbal",
            "deteriodt"
        })
        public static class RecordDetails {

            @XmlElement(name = "RECORD_NO")
            @XmlSchemaType(name = "nonNegativeInteger")
            protected BigInteger recordno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "PRD")
            protected String prd;
            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "ALTACCNO")
            protected String altaccno;
            @XmlElement(name = "CUSTID")
            protected String custid;
            @XmlElement(name = "PRIMARY_APPLICANT_NAME")
            protected String primaryapplicantname;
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
            @XmlElement(name = "CONTSTATS")
            protected String contstats;
            @XmlElement(name = "USRDEFSTAT")
            protected String usrdefstat;
            @XmlElement(name = "AUTHSTATS")
            protected String authstats;
            @XmlElement(name = "USER_REF_NO")
            protected String userrefno;
            @XmlElement(name = "BOOK_DATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar bookdate;
            @XmlElement(name = "OUTSTANDING_BAL")
            protected BigDecimal outstandingbal;
            @XmlElement(name = "DETERIODT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar deteriodt;

            /**
             * Obtiene el valor de la propiedad recordno.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getRECORDNO() {
                return recordno;
            }

            /**
             * Define el valor de la propiedad recordno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setRECORDNO(BigInteger value) {
                this.recordno = value;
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
             * Obtiene el valor de la propiedad prd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRD() {
                return prd;
            }

            /**
             * Define el valor de la propiedad prd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRD(String value) {
                this.prd = value;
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
             * Obtiene el valor de la propiedad primaryapplicantname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRIMARYAPPLICANTNAME() {
                return primaryapplicantname;
            }

            /**
             * Define el valor de la propiedad primaryapplicantname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRIMARYAPPLICANTNAME(String value) {
                this.primaryapplicantname = value;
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
             * Obtiene el valor de la propiedad contstats.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTSTATS() {
                return contstats;
            }

            /**
             * Define el valor de la propiedad contstats.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTSTATS(String value) {
                this.contstats = value;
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
             * Obtiene el valor de la propiedad authstats.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHSTATS() {
                return authstats;
            }

            /**
             * Define el valor de la propiedad authstats.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHSTATS(String value) {
                this.authstats = value;
            }

            /**
             * Obtiene el valor de la propiedad userrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUSERREFNO() {
                return userrefno;
            }

            /**
             * Define el valor de la propiedad userrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUSERREFNO(String value) {
                this.userrefno = value;
            }

            /**
             * Obtiene el valor de la propiedad bookdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getBOOKDATE() {
                return bookdate;
            }

            /**
             * Define el valor de la propiedad bookdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setBOOKDATE(XMLGregorianCalendar value) {
                this.bookdate = value;
            }

            /**
             * Obtiene el valor de la propiedad outstandingbal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getOUTSTANDINGBAL() {
                return outstandingbal;
            }

            /**
             * Define el valor de la propiedad outstandingbal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setOUTSTANDINGBAL(BigDecimal value) {
                this.outstandingbal = value;
            }

            /**
             * Obtiene el valor de la propiedad deteriodt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDETERIODT() {
                return deteriodt;
            }

            /**
             * Define el valor de la propiedad deteriodt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDETERIODT(XMLGregorianCalendar value) {
                this.deteriodt = value;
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
     *         <element name="LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "lowerbound",
        "upperbound",
        "equals"
    })
    public static class VALDT {

        @XmlElement(name = "LOWER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lowerbound;
        @XmlElement(name = "UPPER_BOUND")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar upperbound;
        @XmlElement(name = "EQUALS")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar equals;

        /**
         * Obtiene el valor de la propiedad lowerbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLOWERBOUND() {
            return lowerbound;
        }

        /**
         * Define el valor de la propiedad lowerbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLOWERBOUND(XMLGregorianCalendar value) {
            this.lowerbound = value;
        }

        /**
         * Obtiene el valor de la propiedad upperbound.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getUPPERBOUND() {
            return upperbound;
        }

        /**
         * Define el valor de la propiedad upperbound.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setUPPERBOUND(XMLGregorianCalendar value) {
            this.upperbound = value;
        }

        /**
         * Obtiene el valor de la propiedad equals.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEQUALS() {
            return equals;
        }

        /**
         * Define el valor de la propiedad equals.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEQUALS(XMLGregorianCalendar value) {
            this.equals = value;
        }

    }

}
