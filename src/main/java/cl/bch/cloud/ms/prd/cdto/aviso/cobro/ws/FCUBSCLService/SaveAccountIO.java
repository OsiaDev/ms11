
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
 * <p>Clase Java para SaveAccountIO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SaveAccountIO">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="AUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDERTPLAN" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="LIQUIDATIONORDER" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="COMMPREF" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="PROPERTY" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDFDETAILS" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "SaveAccountIO", propOrder = {
    "scode",
    "xref",
    "accno",
    "brn",
    "prd",
    "custid",
    "ccy",
    "amount",
    "valdt",
    "bookdt",
    "matdt",
    "auto",
    "loantovalue",
    "recalcannuity",
    "mortgageg",
    "udertplan",
    "liquidationorder",
    "commpref",
    "property",
    "udfdetails"
})
public class SaveAccountIO {

    @XmlElement(name = "SCODE")
    protected String scode;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "PRD", required = true)
    protected String prd;
    @XmlElement(name = "CUSTID", required = true)
    protected String custid;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "AMOUNT", required = true)
    protected BigDecimal amount;
    @XmlElement(name = "VALDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "BOOKDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "MATDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "AUTO")
    protected String auto;
    @XmlElement(name = "LOANTOVALUE")
    protected BigInteger loantovalue;
    @XmlElement(name = "RECALCANNUITY")
    protected String recalcannuity;
    @XmlElement(name = "MORTGAGEG")
    protected String mortgageg;
    @XmlElement(name = "UDERTPLAN")
    protected List<SaveAccountIO.UDERTPLAN> udertplan;
    @XmlElement(name = "LIQUIDATIONORDER")
    protected List<SaveAccountIO.LIQUIDATIONORDER> liquidationorder;
    @XmlElement(name = "COMMPREF")
    protected List<SaveAccountIO.COMMPREF> commpref;
    @XmlElement(name = "PROPERTY")
    protected List<SaveAccountIO.PROPERTY> property;
    @XmlElement(name = "UDFDETAILS")
    protected SaveAccountIO.UDFDETAILS udfdetails;

    /**
     * Obtiene el valor de la propiedad scode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCODE() {
        return scode;
    }

    /**
     * Define el valor de la propiedad scode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCODE(String value) {
        this.scode = value;
    }

    /**
     * Obtiene el valor de la propiedad xref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Define el valor de la propiedad xref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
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
     * Obtiene el valor de la propiedad bookdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBOOKDT() {
        return bookdt;
    }

    /**
     * Define el valor de la propiedad bookdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBOOKDT(XMLGregorianCalendar value) {
        this.bookdt = value;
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
     * Obtiene el valor de la propiedad auto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTO() {
        return auto;
    }

    /**
     * Define el valor de la propiedad auto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTO(String value) {
        this.auto = value;
    }

    /**
     * Obtiene el valor de la propiedad loantovalue.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getLOANTOVALUE() {
        return loantovalue;
    }

    /**
     * Define el valor de la propiedad loantovalue.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setLOANTOVALUE(BigInteger value) {
        this.loantovalue = value;
    }

    /**
     * Obtiene el valor de la propiedad recalcannuity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECALCANNUITY() {
        return recalcannuity;
    }

    /**
     * Define el valor de la propiedad recalcannuity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECALCANNUITY(String value) {
        this.recalcannuity = value;
    }

    /**
     * Obtiene el valor de la propiedad mortgageg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMORTGAGEG() {
        return mortgageg;
    }

    /**
     * Define el valor de la propiedad mortgageg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMORTGAGEG(String value) {
        this.mortgageg = value;
    }

    /**
     * Gets the value of the udertplan property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udertplan property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDERTPLAN().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveAccountIO.UDERTPLAN }
     * 
     * 
     * @return
     *     The value of the udertplan property.
     */
    public List<SaveAccountIO.UDERTPLAN> getUDERTPLAN() {
        if (udertplan == null) {
            udertplan = new ArrayList<>();
        }
        return this.udertplan;
    }

    /**
     * Gets the value of the liquidationorder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the liquidationorder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLIQUIDATIONORDER().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveAccountIO.LIQUIDATIONORDER }
     * 
     * 
     * @return
     *     The value of the liquidationorder property.
     */
    public List<SaveAccountIO.LIQUIDATIONORDER> getLIQUIDATIONORDER() {
        if (liquidationorder == null) {
            liquidationorder = new ArrayList<>();
        }
        return this.liquidationorder;
    }

    /**
     * Gets the value of the commpref property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the commpref property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMMPREF().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveAccountIO.COMMPREF }
     * 
     * 
     * @return
     *     The value of the commpref property.
     */
    public List<SaveAccountIO.COMMPREF> getCOMMPREF() {
        if (commpref == null) {
            commpref = new ArrayList<>();
        }
        return this.commpref;
    }

    /**
     * Gets the value of the property property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the property property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPROPERTY().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveAccountIO.PROPERTY }
     * 
     * 
     * @return
     *     The value of the property property.
     */
    public List<SaveAccountIO.PROPERTY> getPROPERTY() {
        if (property == null) {
            property = new ArrayList<>();
        }
        return this.property;
    }

    /**
     * Obtiene el valor de la propiedad udfdetails.
     * 
     * @return
     *     possible object is
     *     {@link SaveAccountIO.UDFDETAILS }
     *     
     */
    public SaveAccountIO.UDFDETAILS getUDFDETAILS() {
        return udfdetails;
    }

    /**
     * Define el valor de la propiedad udfdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveAccountIO.UDFDETAILS }
     *     
     */
    public void setUDFDETAILS(SaveAccountIO.UDFDETAILS value) {
        this.udfdetails = value;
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
     *         <element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "lastdsbrdt",
        "maturitydt"
    })
    public static class COMMPREF {

        @XmlElement(name = "LAST_DSBR_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lastdsbrdt;
        @XmlElement(name = "MATURITY_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar maturitydt;

        /**
         * Obtiene el valor de la propiedad lastdsbrdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLASTDSBRDT() {
            return lastdsbrdt;
        }

        /**
         * Define el valor de la propiedad lastdsbrdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLASTDSBRDT(XMLGregorianCalendar value) {
            this.lastdsbrdt = value;
        }

        /**
         * Obtiene el valor de la propiedad maturitydt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMATURITYDT() {
            return maturitydt;
        }

        /**
         * Define el valor de la propiedad maturitydt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMATURITYDT(XMLGregorianCalendar value) {
            this.maturitydt = value;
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
     *         <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "stat",
        "comp",
        "liqorder"
    })
    public static class LIQUIDATIONORDER {

        @XmlElement(name = "STAT")
        protected String stat;
        @XmlElement(name = "COMP")
        protected String comp;
        @XmlElement(name = "LIQORDER")
        protected BigDecimal liqorder;

        /**
         * Obtiene el valor de la propiedad stat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTAT() {
            return stat;
        }

        /**
         * Define el valor de la propiedad stat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTAT(String value) {
            this.stat = value;
        }

        /**
         * Obtiene el valor de la propiedad comp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMP() {
            return comp;
        }

        /**
         * Define el valor de la propiedad comp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMP(String value) {
            this.comp = value;
        }

        /**
         * Obtiene el valor de la propiedad liqorder.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIQORDER() {
            return liqorder;
        }

        /**
         * Define el valor de la propiedad liqorder.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIQORDER(BigDecimal value) {
            this.liqorder = value;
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
     *         <element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "pname",
        "ptype",
        "paddress1",
        "paddress2",
        "paddress3",
        "paddress4",
        "country",
        "powner",
        "page",
        "pvalue",
        "omargin",
        "lmargin",
        "vccy"
    })
    public static class PROPERTY {

        @XmlElement(name = "PNAME")
        protected String pname;
        @XmlElement(name = "PTYPE")
        protected String ptype;
        @XmlElement(name = "PADDRESS1")
        protected String paddress1;
        @XmlElement(name = "PADDRESS2")
        protected String paddress2;
        @XmlElement(name = "PADDRESS3")
        protected String paddress3;
        @XmlElement(name = "PADDRESS4")
        protected String paddress4;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "POWNER")
        protected String powner;
        @XmlElement(name = "PAGE")
        protected BigDecimal page;
        @XmlElement(name = "PVALUE")
        protected BigDecimal pvalue;
        @XmlElement(name = "OMARGIN")
        protected BigDecimal omargin;
        @XmlElement(name = "LMARGIN")
        protected BigDecimal lmargin;
        @XmlElement(name = "VCCY")
        protected String vccy;

        /**
         * Obtiene el valor de la propiedad pname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPNAME() {
            return pname;
        }

        /**
         * Define el valor de la propiedad pname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPNAME(String value) {
            this.pname = value;
        }

        /**
         * Obtiene el valor de la propiedad ptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPTYPE() {
            return ptype;
        }

        /**
         * Define el valor de la propiedad ptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPTYPE(String value) {
            this.ptype = value;
        }

        /**
         * Obtiene el valor de la propiedad paddress1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS1() {
            return paddress1;
        }

        /**
         * Define el valor de la propiedad paddress1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS1(String value) {
            this.paddress1 = value;
        }

        /**
         * Obtiene el valor de la propiedad paddress2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS2() {
            return paddress2;
        }

        /**
         * Define el valor de la propiedad paddress2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS2(String value) {
            this.paddress2 = value;
        }

        /**
         * Obtiene el valor de la propiedad paddress3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS3() {
            return paddress3;
        }

        /**
         * Define el valor de la propiedad paddress3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS3(String value) {
            this.paddress3 = value;
        }

        /**
         * Obtiene el valor de la propiedad paddress4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPADDRESS4() {
            return paddress4;
        }

        /**
         * Define el valor de la propiedad paddress4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPADDRESS4(String value) {
            this.paddress4 = value;
        }

        /**
         * Obtiene el valor de la propiedad country.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRY() {
            return country;
        }

        /**
         * Define el valor de la propiedad country.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRY(String value) {
            this.country = value;
        }

        /**
         * Obtiene el valor de la propiedad powner.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOWNER() {
            return powner;
        }

        /**
         * Define el valor de la propiedad powner.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOWNER(String value) {
            this.powner = value;
        }

        /**
         * Obtiene el valor de la propiedad page.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPAGE() {
            return page;
        }

        /**
         * Define el valor de la propiedad page.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPAGE(BigDecimal value) {
            this.page = value;
        }

        /**
         * Obtiene el valor de la propiedad pvalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPVALUE() {
            return pvalue;
        }

        /**
         * Define el valor de la propiedad pvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPVALUE(BigDecimal value) {
            this.pvalue = value;
        }

        /**
         * Obtiene el valor de la propiedad omargin.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOMARGIN() {
            return omargin;
        }

        /**
         * Define el valor de la propiedad omargin.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOMARGIN(BigDecimal value) {
            this.omargin = value;
        }

        /**
         * Obtiene el valor de la propiedad lmargin.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLMARGIN() {
            return lmargin;
        }

        /**
         * Define el valor de la propiedad lmargin.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLMARGIN(BigDecimal value) {
            this.lmargin = value;
        }

        /**
         * Obtiene el valor de la propiedad vccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVCCY() {
            return vccy;
        }

        /**
         * Define el valor de la propiedad vccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVCCY(String value) {
            this.vccy = value;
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
     *         <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "periodstdt",
        "periodenddt"
    })
    public static class UDERTPLAN {

        @XmlElement(name = "PERIOD_ST_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodstdt;
        @XmlElement(name = "PERIOD_END_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodenddt;

        /**
         * Obtiene el valor de la propiedad periodstdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODSTDT() {
            return periodstdt;
        }

        /**
         * Define el valor de la propiedad periodstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODSTDT(XMLGregorianCalendar value) {
            this.periodstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad periodenddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODENDDT() {
            return periodenddt;
        }

        /**
         * Define el valor de la propiedad periodenddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODENDDT(XMLGregorianCalendar value) {
            this.periodenddt = value;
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
     *         <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    public static class UDFDETAILS {

        @XmlElement(name = "FIELD_NAME")
        protected String fieldname;
        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;

        /**
         * Obtiene el valor de la propiedad fieldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDNAME() {
            return fieldname;
        }

        /**
         * Define el valor de la propiedad fieldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDNAME(String value) {
            this.fieldname = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDVALUE(String value) {
            this.fieldvalue = value;
        }

    }

}
