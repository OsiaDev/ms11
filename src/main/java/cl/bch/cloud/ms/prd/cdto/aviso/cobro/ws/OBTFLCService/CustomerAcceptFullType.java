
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
 * <p>Clase Java para CustomerAccept-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CustomerAccept-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEF_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRCT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMEND_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Customer-Acceptance" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ADDAMTCOVERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMEND_SEQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMND_SERIAL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLOSURE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIN_AMND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FROM_PLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IN_DEC_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LATEST_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="AMT_NEG_TOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PORT_DISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORT_LOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT_POS_TOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SHIPPERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TO_PLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFERABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFERRED_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RELATED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CANCEL_REQUEST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOCAL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "CustomerAccept-Full-Type", propOrder = {
    "applicantname",
    "applicantid",
    "benefid",
    "benefname",
    "contrctrefno",
    "producttype",
    "transferable",
    "transferred",
    "transferredamt",
    "branchcode",
    "amendtype",
    "modulecode",
    "customerAcceptance"
})
public class CustomerAcceptFullType {

    @XmlElement(name = "APPLICANT_NAME")
    protected String applicantname;
    @XmlElement(name = "APPLICANT_ID")
    protected String applicantid;
    @XmlElement(name = "BENEF_ID")
    protected String benefid;
    @XmlElement(name = "BENEF_NAME")
    protected String benefname;
    @XmlElement(name = "CONTRCT_REF_NO")
    protected String contrctrefno;
    @XmlElement(name = "PRODUCT_TYPE")
    protected String producttype;
    @XmlElement(name = "TRANSFERABLE")
    protected String transferable;
    @XmlElement(name = "TRANSFERRED")
    protected String transferred;
    @XmlElement(name = "TRANSFERRED_AMT")
    protected BigDecimal transferredamt;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "AMEND_TYPE")
    protected String amendtype;
    @XmlElement(name = "MODULE_CODE")
    protected String modulecode;
    @XmlElement(name = "Customer-Acceptance")
    protected List<CustomerAcceptFullType.CustomerAcceptance> customerAcceptance;

    /**
     * Obtiene el valor de la propiedad applicantname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLICANTNAME() {
        return applicantname;
    }

    /**
     * Define el valor de la propiedad applicantname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLICANTNAME(String value) {
        this.applicantname = value;
    }

    /**
     * Obtiene el valor de la propiedad applicantid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLICANTID() {
        return applicantid;
    }

    /**
     * Define el valor de la propiedad applicantid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLICANTID(String value) {
        this.applicantid = value;
    }

    /**
     * Obtiene el valor de la propiedad benefid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENEFID() {
        return benefid;
    }

    /**
     * Define el valor de la propiedad benefid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENEFID(String value) {
        this.benefid = value;
    }

    /**
     * Obtiene el valor de la propiedad benefname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENEFNAME() {
        return benefname;
    }

    /**
     * Define el valor de la propiedad benefname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENEFNAME(String value) {
        this.benefname = value;
    }

    /**
     * Obtiene el valor de la propiedad contrctrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRCTREFNO() {
        return contrctrefno;
    }

    /**
     * Define el valor de la propiedad contrctrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRCTREFNO(String value) {
        this.contrctrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad producttype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTTYPE() {
        return producttype;
    }

    /**
     * Define el valor de la propiedad producttype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTTYPE(String value) {
        this.producttype = value;
    }

    /**
     * Obtiene el valor de la propiedad transferable.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERABLE() {
        return transferable;
    }

    /**
     * Define el valor de la propiedad transferable.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERABLE(String value) {
        this.transferable = value;
    }

    /**
     * Obtiene el valor de la propiedad transferred.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERRED() {
        return transferred;
    }

    /**
     * Define el valor de la propiedad transferred.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERRED(String value) {
        this.transferred = value;
    }

    /**
     * Obtiene el valor de la propiedad transferredamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTRANSFERREDAMT() {
        return transferredamt;
    }

    /**
     * Define el valor de la propiedad transferredamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTRANSFERREDAMT(BigDecimal value) {
        this.transferredamt = value;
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
     * Obtiene el valor de la propiedad amendtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDTYPE() {
        return amendtype;
    }

    /**
     * Define el valor de la propiedad amendtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDTYPE(String value) {
        this.amendtype = value;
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
     * Gets the value of the customerAcceptance property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the customerAcceptance property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCustomerAcceptance().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CustomerAcceptFullType.CustomerAcceptance }
     * 
     * 
     * @return
     *     The value of the customerAcceptance property.
     */
    public List<CustomerAcceptFullType.CustomerAcceptance> getCustomerAcceptance() {
        if (customerAcceptance == null) {
            customerAcceptance = new ArrayList<>();
        }
        return this.customerAcceptance;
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
     *         <element name="ADDAMTCOVERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMEND_SEQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMND_SERIAL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLOSURE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIN_AMND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FROM_PLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IN_DEC_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LATEST_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="AMT_NEG_TOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PORT_DISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORT_LOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT_POS_TOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SHIPPERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TO_PLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFERABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFERRED_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RELATED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CANCEL_REQUEST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOCAL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "addamtcoverd",
        "amendseq",
        "amndserialno",
        "status",
        "applicantid",
        "applicantname",
        "benefid",
        "benefname",
        "branch",
        "ccy",
        "closuredate",
        "contractamt",
        "contractrefno",
        "expirydate",
        "finamndno",
        "fromplace",
        "indecamt",
        "issuedate",
        "latestshipmentdate",
        "amtnegtol",
        "portdischarge",
        "portloading",
        "amtpostol",
        "shipperiod",
        "toplace",
        "versionno",
        "producttype",
        "transferable",
        "transferredamt",
        "transferredlc",
        "relatedreference",
        "cancelrequest",
        "contractamtlcy",
        "localccy"
    })
    public static class CustomerAcceptance {

        @XmlElement(name = "ADDAMTCOVERD")
        protected String addamtcoverd;
        @XmlElement(name = "AMEND_SEQ")
        protected BigDecimal amendseq;
        @XmlElement(name = "AMND_SERIAL_NO")
        protected BigDecimal amndserialno;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "APPLICANT_ID")
        protected String applicantid;
        @XmlElement(name = "APPLICANT_NAME")
        protected String applicantname;
        @XmlElement(name = "BENEF_ID")
        protected String benefid;
        @XmlElement(name = "BENEF_NAME")
        protected String benefname;
        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "CLOSURE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar closuredate;
        @XmlElement(name = "CONTRACT_AMT")
        protected BigDecimal contractamt;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expirydate;
        @XmlElement(name = "FIN_AMND_NO")
        protected BigDecimal finamndno;
        @XmlElement(name = "FROM_PLACE")
        protected String fromplace;
        @XmlElement(name = "IN_DEC_AMT")
        protected BigDecimal indecamt;
        @XmlElement(name = "ISSUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar issuedate;
        @XmlElement(name = "LATEST_SHIPMENT_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latestshipmentdate;
        @XmlElement(name = "AMT_NEG_TOL")
        protected BigDecimal amtnegtol;
        @XmlElement(name = "PORT_DISCHARGE")
        protected String portdischarge;
        @XmlElement(name = "PORT_LOADING")
        protected String portloading;
        @XmlElement(name = "AMT_POS_TOL")
        protected BigDecimal amtpostol;
        @XmlElement(name = "SHIPPERIOD")
        protected String shipperiod;
        @XmlElement(name = "TO_PLACE")
        protected String toplace;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;
        @XmlElement(name = "PRODUCT_TYPE")
        protected String producttype;
        @XmlElement(name = "TRANSFERABLE")
        protected String transferable;
        @XmlElement(name = "TRANSFERRED_AMT")
        protected BigDecimal transferredamt;
        @XmlElement(name = "TRANSFERRED_LC")
        protected String transferredlc;
        @XmlElement(name = "RELATED_REFERENCE")
        protected String relatedreference;
        @XmlElement(name = "CANCEL_REQUEST")
        protected String cancelrequest;
        @XmlElement(name = "CONTRACT_AMT_LCY")
        protected BigDecimal contractamtlcy;
        @XmlElement(name = "LOCAL_CCY")
        protected String localccy;

        /**
         * Obtiene el valor de la propiedad addamtcoverd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDAMTCOVERD() {
            return addamtcoverd;
        }

        /**
         * Define el valor de la propiedad addamtcoverd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDAMTCOVERD(String value) {
            this.addamtcoverd = value;
        }

        /**
         * Obtiene el valor de la propiedad amendseq.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMENDSEQ() {
            return amendseq;
        }

        /**
         * Define el valor de la propiedad amendseq.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMENDSEQ(BigDecimal value) {
            this.amendseq = value;
        }

        /**
         * Obtiene el valor de la propiedad amndserialno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMNDSERIALNO() {
            return amndserialno;
        }

        /**
         * Define el valor de la propiedad amndserialno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMNDSERIALNO(BigDecimal value) {
            this.amndserialno = value;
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

        /**
         * Obtiene el valor de la propiedad applicantid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLICANTID() {
            return applicantid;
        }

        /**
         * Define el valor de la propiedad applicantid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLICANTID(String value) {
            this.applicantid = value;
        }

        /**
         * Obtiene el valor de la propiedad applicantname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLICANTNAME() {
            return applicantname;
        }

        /**
         * Define el valor de la propiedad applicantname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLICANTNAME(String value) {
            this.applicantname = value;
        }

        /**
         * Obtiene el valor de la propiedad benefid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFID() {
            return benefid;
        }

        /**
         * Define el valor de la propiedad benefid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFID(String value) {
            this.benefid = value;
        }

        /**
         * Obtiene el valor de la propiedad benefname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFNAME() {
            return benefname;
        }

        /**
         * Define el valor de la propiedad benefname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFNAME(String value) {
            this.benefname = value;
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
         * Obtiene el valor de la propiedad closuredate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCLOSUREDATE() {
            return closuredate;
        }

        /**
         * Define el valor de la propiedad closuredate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCLOSUREDATE(XMLGregorianCalendar value) {
            this.closuredate = value;
        }

        /**
         * Obtiene el valor de la propiedad contractamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMT() {
            return contractamt;
        }

        /**
         * Define el valor de la propiedad contractamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMT(BigDecimal value) {
            this.contractamt = value;
        }

        /**
         * Obtiene el valor de la propiedad contractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Define el valor de la propiedad contractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad expirydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEXPIRYDATE() {
            return expirydate;
        }

        /**
         * Define el valor de la propiedad expirydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEXPIRYDATE(XMLGregorianCalendar value) {
            this.expirydate = value;
        }

        /**
         * Obtiene el valor de la propiedad finamndno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFINAMNDNO() {
            return finamndno;
        }

        /**
         * Define el valor de la propiedad finamndno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFINAMNDNO(BigDecimal value) {
            this.finamndno = value;
        }

        /**
         * Obtiene el valor de la propiedad fromplace.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFROMPLACE() {
            return fromplace;
        }

        /**
         * Define el valor de la propiedad fromplace.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFROMPLACE(String value) {
            this.fromplace = value;
        }

        /**
         * Obtiene el valor de la propiedad indecamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINDECAMT() {
            return indecamt;
        }

        /**
         * Define el valor de la propiedad indecamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINDECAMT(BigDecimal value) {
            this.indecamt = value;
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
         * Obtiene el valor de la propiedad latestshipmentdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLATESTSHIPMENTDATE() {
            return latestshipmentdate;
        }

        /**
         * Define el valor de la propiedad latestshipmentdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLATESTSHIPMENTDATE(XMLGregorianCalendar value) {
            this.latestshipmentdate = value;
        }

        /**
         * Obtiene el valor de la propiedad amtnegtol.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTNEGTOL() {
            return amtnegtol;
        }

        /**
         * Define el valor de la propiedad amtnegtol.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTNEGTOL(BigDecimal value) {
            this.amtnegtol = value;
        }

        /**
         * Obtiene el valor de la propiedad portdischarge.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPORTDISCHARGE() {
            return portdischarge;
        }

        /**
         * Define el valor de la propiedad portdischarge.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPORTDISCHARGE(String value) {
            this.portdischarge = value;
        }

        /**
         * Obtiene el valor de la propiedad portloading.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPORTLOADING() {
            return portloading;
        }

        /**
         * Define el valor de la propiedad portloading.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPORTLOADING(String value) {
            this.portloading = value;
        }

        /**
         * Obtiene el valor de la propiedad amtpostol.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTPOSTOL() {
            return amtpostol;
        }

        /**
         * Define el valor de la propiedad amtpostol.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTPOSTOL(BigDecimal value) {
            this.amtpostol = value;
        }

        /**
         * Obtiene el valor de la propiedad shipperiod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHIPPERIOD() {
            return shipperiod;
        }

        /**
         * Define el valor de la propiedad shipperiod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHIPPERIOD(String value) {
            this.shipperiod = value;
        }

        /**
         * Obtiene el valor de la propiedad toplace.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOPLACE() {
            return toplace;
        }

        /**
         * Define el valor de la propiedad toplace.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOPLACE(String value) {
            this.toplace = value;
        }

        /**
         * Obtiene el valor de la propiedad versionno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERSIONNO() {
            return versionno;
        }

        /**
         * Define el valor de la propiedad versionno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERSIONNO(BigDecimal value) {
            this.versionno = value;
        }

        /**
         * Obtiene el valor de la propiedad producttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTTYPE() {
            return producttype;
        }

        /**
         * Define el valor de la propiedad producttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTTYPE(String value) {
            this.producttype = value;
        }

        /**
         * Obtiene el valor de la propiedad transferable.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERABLE() {
            return transferable;
        }

        /**
         * Define el valor de la propiedad transferable.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERABLE(String value) {
            this.transferable = value;
        }

        /**
         * Obtiene el valor de la propiedad transferredamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTRANSFERREDAMT() {
            return transferredamt;
        }

        /**
         * Define el valor de la propiedad transferredamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTRANSFERREDAMT(BigDecimal value) {
            this.transferredamt = value;
        }

        /**
         * Obtiene el valor de la propiedad transferredlc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERREDLC() {
            return transferredlc;
        }

        /**
         * Define el valor de la propiedad transferredlc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERREDLC(String value) {
            this.transferredlc = value;
        }

        /**
         * Obtiene el valor de la propiedad relatedreference.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELATEDREFERENCE() {
            return relatedreference;
        }

        /**
         * Define el valor de la propiedad relatedreference.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELATEDREFERENCE(String value) {
            this.relatedreference = value;
        }

        /**
         * Obtiene el valor de la propiedad cancelrequest.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCANCELREQUEST() {
            return cancelrequest;
        }

        /**
         * Define el valor de la propiedad cancelrequest.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCANCELREQUEST(String value) {
            this.cancelrequest = value;
        }

        /**
         * Obtiene el valor de la propiedad contractamtlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMTLCY() {
            return contractamtlcy;
        }

        /**
         * Define el valor de la propiedad contractamtlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMTLCY(BigDecimal value) {
            this.contractamtlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad localccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOCALCCY() {
            return localccy;
        }

        /**
         * Define el valor de la propiedad localccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOCALCCY(String value) {
            this.localccy = value;
        }

    }

}
