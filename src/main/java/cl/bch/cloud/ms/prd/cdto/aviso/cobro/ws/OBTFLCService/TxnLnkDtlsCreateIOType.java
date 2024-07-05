
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TxnLnkDtls-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnLnkDtls-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Linkage-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDTOREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINKAGETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ui-Fields" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DEPOSIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UNCOVAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Linkage-Dep" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDTOREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKED_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Linkage-Loan" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDTOREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINKAGETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TxnLnkDtls-Create-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "linkageDetails",
    "uiFields",
    "linkageDep",
    "linkageLoan"
})
public class TxnLnkDtlsCreateIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Linkage-Details")
    protected List<TxnLnkDtlsCreateIOType.LinkageDetails> linkageDetails;
    @XmlElement(name = "Ui-Fields")
    protected TxnLnkDtlsCreateIOType.UiFields uiFields;
    @XmlElement(name = "Linkage-Dep")
    protected List<TxnLnkDtlsCreateIOType.LinkageDep> linkageDep;
    @XmlElement(name = "Linkage-Loan")
    protected List<TxnLnkDtlsCreateIOType.LinkageLoan> linkageLoan;

    /**
     * Obtiene el valor de la propiedad conrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNO() {
        return conrefno;
    }

    /**
     * Define el valor de la propiedad conrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNO(String value) {
        this.conrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad latevnseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATEVNSEQNO() {
        return latevnseqno;
    }

    /**
     * Define el valor de la propiedad latevnseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATEVNSEQNO(BigDecimal value) {
        this.latevnseqno = value;
    }

    /**
     * Gets the value of the linkageDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the linkageDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLinkageDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnLnkDtlsCreateIOType.LinkageDetails }
     * 
     * 
     * @return
     *     The value of the linkageDetails property.
     */
    public List<TxnLnkDtlsCreateIOType.LinkageDetails> getLinkageDetails() {
        if (linkageDetails == null) {
            linkageDetails = new ArrayList<>();
        }
        return this.linkageDetails;
    }

    /**
     * Obtiene el valor de la propiedad uiFields.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsCreateIOType.UiFields }
     *     
     */
    public TxnLnkDtlsCreateIOType.UiFields getUiFields() {
        return uiFields;
    }

    /**
     * Define el valor de la propiedad uiFields.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsCreateIOType.UiFields }
     *     
     */
    public void setUiFields(TxnLnkDtlsCreateIOType.UiFields value) {
        this.uiFields = value;
    }

    /**
     * Gets the value of the linkageDep property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the linkageDep property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLinkageDep().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnLnkDtlsCreateIOType.LinkageDep }
     * 
     * 
     * @return
     *     The value of the linkageDep property.
     */
    public List<TxnLnkDtlsCreateIOType.LinkageDep> getLinkageDep() {
        if (linkageDep == null) {
            linkageDep = new ArrayList<>();
        }
        return this.linkageDep;
    }

    /**
     * Gets the value of the linkageLoan property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the linkageLoan property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLinkageLoan().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnLnkDtlsCreateIOType.LinkageLoan }
     * 
     * 
     * @return
     *     The value of the linkageLoan property.
     */
    public List<TxnLnkDtlsCreateIOType.LinkageLoan> getLinkageLoan() {
        if (linkageLoan == null) {
            linkageLoan = new ArrayList<>();
        }
        return this.linkageLoan;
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
     *         <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDTOREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKED_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "linkedamt",
        "linkedtoref",
        "linkagetype",
        "linkedfrom"
    })
    public static class LinkageDep {

        @XmlElement(name = "LINKEDAMT")
        protected BigDecimal linkedamt;
        @XmlElement(name = "LINKEDTOREF", required = true)
        protected String linkedtoref;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKED_FROM")
        protected String linkedfrom;

        /**
         * Obtiene el valor de la propiedad linkedamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMT() {
            return linkedamt;
        }

        /**
         * Define el valor de la propiedad linkedamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMT(BigDecimal value) {
            this.linkedamt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedtoref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDTOREF() {
            return linkedtoref;
        }

        /**
         * Define el valor de la propiedad linkedtoref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDTOREF(String value) {
            this.linkedtoref = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYPE() {
            return linkagetype;
        }

        /**
         * Define el valor de la propiedad linkagetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYPE(String value) {
            this.linkagetype = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedfrom.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDFROM() {
            return linkedfrom;
        }

        /**
         * Define el valor de la propiedad linkedfrom.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDFROM(String value) {
            this.linkedfrom = value;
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
     *         <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDTOREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINKAGETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "linkedamt",
        "linkedtoref",
        "linkagetyp"
    })
    public static class LinkageDetails {

        @XmlElement(name = "LINKEDAMT")
        protected BigDecimal linkedamt;
        @XmlElement(name = "LINKEDTOREF", required = true)
        protected String linkedtoref;
        @XmlElement(name = "LINKAGETYP")
        protected String linkagetyp;

        /**
         * Obtiene el valor de la propiedad linkedamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMT() {
            return linkedamt;
        }

        /**
         * Define el valor de la propiedad linkedamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMT(BigDecimal value) {
            this.linkedamt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedtoref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDTOREF() {
            return linkedtoref;
        }

        /**
         * Define el valor de la propiedad linkedtoref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDTOREF(String value) {
            this.linkedtoref = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagetyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYP() {
            return linkagetyp;
        }

        /**
         * Define el valor de la propiedad linkagetyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYP(String value) {
            this.linkagetyp = value;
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
     *         <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDTOREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINKAGETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "linkedamt",
        "linkedtoref",
        "linkagetyp"
    })
    public static class LinkageLoan {

        @XmlElement(name = "LINKEDAMT")
        protected BigDecimal linkedamt;
        @XmlElement(name = "LINKEDTOREF", required = true)
        protected String linkedtoref;
        @XmlElement(name = "LINKAGETYP")
        protected String linkagetyp;

        /**
         * Obtiene el valor de la propiedad linkedamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMT() {
            return linkedamt;
        }

        /**
         * Define el valor de la propiedad linkedamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMT(BigDecimal value) {
            this.linkedamt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedtoref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDTOREF() {
            return linkedtoref;
        }

        /**
         * Define el valor de la propiedad linkedtoref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDTOREF(String value) {
            this.linkedtoref = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagetyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYP() {
            return linkagetyp;
        }

        /**
         * Define el valor de la propiedad linkagetyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYP(String value) {
            this.linkagetyp = value;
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
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DEPOSIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UNCOVAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "account",
        "deposit",
        "uncovamt"
    })
    public static class UiFields {

        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "DEPOSIT")
        protected String deposit;
        @XmlElement(name = "UNCOVAMT")
        protected String uncovamt;

        /**
         * Obtiene el valor de la propiedad account.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNT() {
            return account;
        }

        /**
         * Define el valor de la propiedad account.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNT(String value) {
            this.account = value;
        }

        /**
         * Obtiene el valor de la propiedad deposit.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEPOSIT() {
            return deposit;
        }

        /**
         * Define el valor de la propiedad deposit.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEPOSIT(String value) {
            this.deposit = value;
        }

        /**
         * Obtiene el valor de la propiedad uncovamt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNCOVAMT() {
            return uncovamt;
        }

        /**
         * Define el valor de la propiedad uncovamt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNCOVAMT(String value) {
            this.uncovamt = value;
        }

    }

}
