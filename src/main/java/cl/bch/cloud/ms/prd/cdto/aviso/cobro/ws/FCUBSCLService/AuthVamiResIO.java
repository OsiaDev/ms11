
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
 * <p>Clase Java para AuthVamiResIO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AuthVamiResIO">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="COMMPREF" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AuthVamiResIO", propOrder = {
    "accno",
    "brn",
    "msg",
    "loantovalue",
    "recalcannuity",
    "mortgageg",
    "stopdsbr",
    "udertplan",
    "commpref",
    "property"
})
public class AuthVamiResIO {

    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "MSG")
    protected String msg;
    @XmlElement(name = "LOANTOVALUE")
    protected BigInteger loantovalue;
    @XmlElement(name = "RECALCANNUITY")
    protected String recalcannuity;
    @XmlElement(name = "MORTGAGEG")
    protected String mortgageg;
    @XmlElement(name = "STOPDSBR")
    protected String stopdsbr;
    @XmlElement(name = "UDERTPLAN")
    protected List<AuthVamiResIO.UDERTPLAN> udertplan;
    @XmlElement(name = "COMMPREF")
    protected List<AuthVamiResIO.COMMPREF> commpref;
    @XmlElement(name = "PROPERTY")
    protected List<AuthVamiResIO.PROPERTY> property;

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
     * Obtiene el valor de la propiedad msg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMSG() {
        return msg;
    }

    /**
     * Define el valor de la propiedad msg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMSG(String value) {
        this.msg = value;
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
     * Obtiene el valor de la propiedad stopdsbr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPDSBR() {
        return stopdsbr;
    }

    /**
     * Define el valor de la propiedad stopdsbr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPDSBR(String value) {
        this.stopdsbr = value;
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
     * {@link AuthVamiResIO.UDERTPLAN }
     * 
     * 
     * @return
     *     The value of the udertplan property.
     */
    public List<AuthVamiResIO.UDERTPLAN> getUDERTPLAN() {
        if (udertplan == null) {
            udertplan = new ArrayList<>();
        }
        return this.udertplan;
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
     * {@link AuthVamiResIO.COMMPREF }
     * 
     * 
     * @return
     *     The value of the commpref property.
     */
    public List<AuthVamiResIO.COMMPREF> getCOMMPREF() {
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
     * {@link AuthVamiResIO.PROPERTY }
     * 
     * 
     * @return
     *     The value of the property property.
     */
    public List<AuthVamiResIO.PROPERTY> getPROPERTY() {
        if (property == null) {
            property = new ArrayList<>();
        }
        return this.property;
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
     *         <element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "maturitydt",
        "dsbrflag"
    })
    public static class COMMPREF {

        @XmlElement(name = "LAST_DSBR_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lastdsbrdt;
        @XmlElement(name = "MATURITY_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar maturitydt;
        @XmlElement(name = "DSBR_FLAG")
        protected String dsbrflag;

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

        /**
         * Obtiene el valor de la propiedad dsbrflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDSBRFLAG() {
            return dsbrflag;
        }

        /**
         * Define el valor de la propiedad dsbrflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDSBRFLAG(String value) {
            this.dsbrflag = value;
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

}
