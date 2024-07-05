
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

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
 * <p>Clase Java para GuaranteeDetail-SummaryQuery-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeDetail-SummaryQuery-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FETCH_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="FETCH_SIZE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTH_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_CCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_AMT_CSC" minOccurs="0">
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
 *         <element name="USER_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUST_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUE_DATE_CSC" minOccurs="0">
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
 *         <element name="EXPIRY_DATE_CSC" minOccurs="0">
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
 *         <element name="BRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OPERATION_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALT_CUSTOMER_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENALTCUSTNO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USER_DEFINED_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="YEAR_OF_ISSUE_CSC" minOccurs="0">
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
 *         <element name="RUT_ID_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EFFECTIVE_DATE_CSC" minOccurs="0">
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
 *         <element name="CONTRACT_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FIELD_VAL_1_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FIELD_VAL_2_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTH_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRODUCT_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTRACT_CCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTRACT_AMT_CSC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="USER_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTERNAL_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUST_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUST_REF_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CUST_TYPE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ISSUE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="EXPIRY_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="BRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OPERATION_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CIF_ID_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ALT_CUSTOMER_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENALTCUSTNO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENNAME_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GUARANTEE_BLOCK_TYPE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAIM_PAID_TO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="USER_DEFINED_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="YEAR_OF_ISSUE_CSC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RUT_ID_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RUT_NAME_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAIMPAYMENTDATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CLAIMPAYMENTCCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAIMPAYMENTBRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EFFECTIVE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CLOSURE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CONTRACT_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIELD_VAL_1_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIELD_VAL_2_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "GuaranteeDetail-SummaryQuery-Full-Type", propOrder = {
    "fetchpage",
    "fetchsize",
    "contrefno",
    "authstatuscsc",
    "productcodecsc",
    "contractccycsc",
    "contractamtcsc",
    "userrefnocsc",
    "custrefnocsc",
    "issuedatecsc",
    "expirydatecsc",
    "branchcsc",
    "operationcodecsc",
    "altcustomernocsc",
    "benaltcustnocsc",
    "userdefinedstatuscsc",
    "yearofissuecsc",
    "rutidcreatecsc",
    "effectivedatecsc",
    "contractstatuscsc",
    "fieldval1CSC",
    "fieldval2CSC",
    "queryOrderBy",
    "queryResult"
})
public class GuaranteeDetailSummaryQueryFullType {

    @XmlElement(name = "FETCH_PAGE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchpage;
    @XmlElement(name = "FETCH_SIZE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchsize;
    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "AUTH_STATUS_CSC")
    protected String authstatuscsc;
    @XmlElement(name = "PRODUCT_CODE_CSC")
    protected String productcodecsc;
    @XmlElement(name = "CONTRACT_CCY_CSC")
    protected String contractccycsc;
    @XmlElement(name = "CONTRACT_AMT_CSC")
    protected GuaranteeDetailSummaryQueryFullType.CONTRACTAMTCSC contractamtcsc;
    @XmlElement(name = "USER_REF_NO_CSC")
    protected String userrefnocsc;
    @XmlElement(name = "CUST_REF_NO_CSC")
    protected String custrefnocsc;
    @XmlElement(name = "ISSUE_DATE_CSC")
    protected GuaranteeDetailSummaryQueryFullType.ISSUEDATECSC issuedatecsc;
    @XmlElement(name = "EXPIRY_DATE_CSC")
    protected GuaranteeDetailSummaryQueryFullType.EXPIRYDATECSC expirydatecsc;
    @XmlElement(name = "BRANCH_CSC")
    protected String branchcsc;
    @XmlElement(name = "OPERATION_CODE_CSC")
    protected String operationcodecsc;
    @XmlElement(name = "ALT_CUSTOMER_NO_CSC")
    protected String altcustomernocsc;
    @XmlElement(name = "BENALTCUSTNO_CSC")
    protected String benaltcustnocsc;
    @XmlElement(name = "USER_DEFINED_STATUS_CSC")
    protected String userdefinedstatuscsc;
    @XmlElement(name = "YEAR_OF_ISSUE_CSC")
    protected GuaranteeDetailSummaryQueryFullType.YEAROFISSUECSC yearofissuecsc;
    @XmlElement(name = "RUT_ID_CREATE_CSC")
    protected String rutidcreatecsc;
    @XmlElement(name = "EFFECTIVE_DATE_CSC")
    protected GuaranteeDetailSummaryQueryFullType.EFFECTIVEDATECSC effectivedatecsc;
    @XmlElement(name = "CONTRACT_STATUS_CSC")
    protected String contractstatuscsc;
    @XmlElement(name = "FIELD_VAL_1_CSC")
    protected String fieldval1CSC;
    @XmlElement(name = "FIELD_VAL_2_CSC")
    protected String fieldval2CSC;
    @XmlElement(name = "Query-Order-By")
    protected List<GuaranteeDetailSummaryQueryFullType.QueryOrderBy> queryOrderBy;
    @XmlElement(name = "Query-Result")
    protected GuaranteeDetailSummaryQueryFullType.QueryResult queryResult;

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
     * Obtiene el valor de la propiedad contrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFNO() {
        return contrefno;
    }

    /**
     * Define el valor de la propiedad contrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFNO(String value) {
        this.contrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad authstatuscsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTATUSCSC() {
        return authstatuscsc;
    }

    /**
     * Define el valor de la propiedad authstatuscsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTATUSCSC(String value) {
        this.authstatuscsc = value;
    }

    /**
     * Obtiene el valor de la propiedad productcodecsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTCODECSC() {
        return productcodecsc;
    }

    /**
     * Define el valor de la propiedad productcodecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTCODECSC(String value) {
        this.productcodecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad contractccycsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTCCYCSC() {
        return contractccycsc;
    }

    /**
     * Define el valor de la propiedad contractccycsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTCCYCSC(String value) {
        this.contractccycsc = value;
    }

    /**
     * Obtiene el valor de la propiedad contractamtcsc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailSummaryQueryFullType.CONTRACTAMTCSC }
     *     
     */
    public GuaranteeDetailSummaryQueryFullType.CONTRACTAMTCSC getCONTRACTAMTCSC() {
        return contractamtcsc;
    }

    /**
     * Define el valor de la propiedad contractamtcsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryFullType.CONTRACTAMTCSC }
     *     
     */
    public void setCONTRACTAMTCSC(GuaranteeDetailSummaryQueryFullType.CONTRACTAMTCSC value) {
        this.contractamtcsc = value;
    }

    /**
     * Obtiene el valor de la propiedad userrefnocsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNOCSC() {
        return userrefnocsc;
    }

    /**
     * Define el valor de la propiedad userrefnocsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNOCSC(String value) {
        this.userrefnocsc = value;
    }

    /**
     * Obtiene el valor de la propiedad custrefnocsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTREFNOCSC() {
        return custrefnocsc;
    }

    /**
     * Define el valor de la propiedad custrefnocsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTREFNOCSC(String value) {
        this.custrefnocsc = value;
    }

    /**
     * Obtiene el valor de la propiedad issuedatecsc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailSummaryQueryFullType.ISSUEDATECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryFullType.ISSUEDATECSC getISSUEDATECSC() {
        return issuedatecsc;
    }

    /**
     * Define el valor de la propiedad issuedatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryFullType.ISSUEDATECSC }
     *     
     */
    public void setISSUEDATECSC(GuaranteeDetailSummaryQueryFullType.ISSUEDATECSC value) {
        this.issuedatecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad expirydatecsc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailSummaryQueryFullType.EXPIRYDATECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryFullType.EXPIRYDATECSC getEXPIRYDATECSC() {
        return expirydatecsc;
    }

    /**
     * Define el valor de la propiedad expirydatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryFullType.EXPIRYDATECSC }
     *     
     */
    public void setEXPIRYDATECSC(GuaranteeDetailSummaryQueryFullType.EXPIRYDATECSC value) {
        this.expirydatecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad branchcsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCHCSC() {
        return branchcsc;
    }

    /**
     * Define el valor de la propiedad branchcsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCHCSC(String value) {
        this.branchcsc = value;
    }

    /**
     * Obtiene el valor de la propiedad operationcodecsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPERATIONCODECSC() {
        return operationcodecsc;
    }

    /**
     * Define el valor de la propiedad operationcodecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPERATIONCODECSC(String value) {
        this.operationcodecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad altcustomernocsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTCUSTOMERNOCSC() {
        return altcustomernocsc;
    }

    /**
     * Define el valor de la propiedad altcustomernocsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTCUSTOMERNOCSC(String value) {
        this.altcustomernocsc = value;
    }

    /**
     * Obtiene el valor de la propiedad benaltcustnocsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENALTCUSTNOCSC() {
        return benaltcustnocsc;
    }

    /**
     * Define el valor de la propiedad benaltcustnocsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENALTCUSTNOCSC(String value) {
        this.benaltcustnocsc = value;
    }

    /**
     * Obtiene el valor de la propiedad userdefinedstatuscsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFINEDSTATUSCSC() {
        return userdefinedstatuscsc;
    }

    /**
     * Define el valor de la propiedad userdefinedstatuscsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFINEDSTATUSCSC(String value) {
        this.userdefinedstatuscsc = value;
    }

    /**
     * Obtiene el valor de la propiedad yearofissuecsc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailSummaryQueryFullType.YEAROFISSUECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryFullType.YEAROFISSUECSC getYEAROFISSUECSC() {
        return yearofissuecsc;
    }

    /**
     * Define el valor de la propiedad yearofissuecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryFullType.YEAROFISSUECSC }
     *     
     */
    public void setYEAROFISSUECSC(GuaranteeDetailSummaryQueryFullType.YEAROFISSUECSC value) {
        this.yearofissuecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad rutidcreatecsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTIDCREATECSC() {
        return rutidcreatecsc;
    }

    /**
     * Define el valor de la propiedad rutidcreatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTIDCREATECSC(String value) {
        this.rutidcreatecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad effectivedatecsc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailSummaryQueryFullType.EFFECTIVEDATECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryFullType.EFFECTIVEDATECSC getEFFECTIVEDATECSC() {
        return effectivedatecsc;
    }

    /**
     * Define el valor de la propiedad effectivedatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryFullType.EFFECTIVEDATECSC }
     *     
     */
    public void setEFFECTIVEDATECSC(GuaranteeDetailSummaryQueryFullType.EFFECTIVEDATECSC value) {
        this.effectivedatecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad contractstatuscsc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTSTATUSCSC() {
        return contractstatuscsc;
    }

    /**
     * Define el valor de la propiedad contractstatuscsc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTSTATUSCSC(String value) {
        this.contractstatuscsc = value;
    }

    /**
     * Obtiene el valor de la propiedad fieldval1CSC.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFIELDVAL1CSC() {
        return fieldval1CSC;
    }

    /**
     * Define el valor de la propiedad fieldval1CSC.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFIELDVAL1CSC(String value) {
        this.fieldval1CSC = value;
    }

    /**
     * Obtiene el valor de la propiedad fieldval2CSC.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFIELDVAL2CSC() {
        return fieldval2CSC;
    }

    /**
     * Define el valor de la propiedad fieldval2CSC.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFIELDVAL2CSC(String value) {
        this.fieldval2CSC = value;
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
     * {@link GuaranteeDetailSummaryQueryFullType.QueryOrderBy }
     * 
     * 
     * @return
     *     The value of the queryOrderBy property.
     */
    public List<GuaranteeDetailSummaryQueryFullType.QueryOrderBy> getQueryOrderBy() {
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
     *     {@link GuaranteeDetailSummaryQueryFullType.QueryResult }
     *     
     */
    public GuaranteeDetailSummaryQueryFullType.QueryResult getQueryResult() {
        return queryResult;
    }

    /**
     * Define el valor de la propiedad queryResult.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryFullType.QueryResult }
     *     
     */
    public void setQueryResult(GuaranteeDetailSummaryQueryFullType.QueryResult value) {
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
    public static class CONTRACTAMTCSC {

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
    public static class EFFECTIVEDATECSC {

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
    public static class EXPIRYDATECSC {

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
    public static class ISSUEDATECSC {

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
     *                   <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTH_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRODUCT_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTRACT_CCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTRACT_AMT_CSC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="USER_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTERNAL_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUST_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUST_REF_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CUST_TYPE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ISSUE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="EXPIRY_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="BRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OPERATION_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CIF_ID_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ALT_CUSTOMER_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENALTCUSTNO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENNAME_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GUARANTEE_BLOCK_TYPE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAIM_PAID_TO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="USER_DEFINED_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="YEAR_OF_ISSUE_CSC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RUT_ID_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RUT_NAME_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAIMPAYMENTDATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CLAIMPAYMENTCCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAIMPAYMENTBRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EFFECTIVE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CLOSURE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CONTRACT_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIELD_VAL_1_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIELD_VAL_2_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        protected List<GuaranteeDetailSummaryQueryFullType.QueryResult.RecordDetails> recordDetails;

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
         * {@link GuaranteeDetailSummaryQueryFullType.QueryResult.RecordDetails }
         * 
         * 
         * @return
         *     The value of the recordDetails property.
         */
        public List<GuaranteeDetailSummaryQueryFullType.QueryResult.RecordDetails> getRecordDetails() {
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
         *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTH_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRODUCT_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTRACT_CCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTRACT_AMT_CSC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="USER_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTERNAL_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUST_REF_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUST_REF_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CUST_TYPE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ISSUE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="EXPIRY_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="BRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OPERATION_CODE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CIF_ID_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ALT_CUSTOMER_NO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENALTCUSTNO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENNAME_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GUARANTEE_BLOCK_TYPE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAIM_PAID_TO_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="USER_DEFINED_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="YEAR_OF_ISSUE_CSC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RUT_ID_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RUT_NAME_CREATE_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAIMPAYMENTDATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CLAIMPAYMENTCCY_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAIMPAYMENTBRANCH_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EFFECTIVE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CLOSURE_DATE_CSC" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CONTRACT_STATUS_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIELD_VAL_1_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIELD_VAL_2_CSC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "contrefno",
            "authstatuscsc",
            "productcodecsc",
            "contractccycsc",
            "contractamtcsc",
            "userrefnocsc",
            "externalrefnocsc",
            "custrefnocsc",
            "custrefdatecsc",
            "custtypecsc",
            "issuedatecsc",
            "expirydatecsc",
            "branchcsc",
            "operationcodecsc",
            "cifidcsc",
            "altcustomernocsc",
            "benaltcustnocsc",
            "bennamecsc",
            "guaranteeblocktypecsc",
            "claimpaidtocsc",
            "userdefinedstatuscsc",
            "yearofissuecsc",
            "rutidcreatecsc",
            "rutnamecreatecsc",
            "claimpaymentdatecsc",
            "claimpaymentccycsc",
            "claimpaymentbranchcsc",
            "effectivedatecsc",
            "closuredatecsc",
            "contractstatuscsc",
            "fieldval1CSC",
            "fieldval2CSC"
        })
        public static class RecordDetails {

            @XmlElement(name = "RECORD_NO")
            @XmlSchemaType(name = "nonNegativeInteger")
            protected BigInteger recordno;
            @XmlElement(name = "CONTREFNO")
            protected String contrefno;
            @XmlElement(name = "AUTH_STATUS_CSC")
            protected String authstatuscsc;
            @XmlElement(name = "PRODUCT_CODE_CSC")
            protected String productcodecsc;
            @XmlElement(name = "CONTRACT_CCY_CSC")
            protected String contractccycsc;
            @XmlElement(name = "CONTRACT_AMT_CSC")
            protected BigDecimal contractamtcsc;
            @XmlElement(name = "USER_REF_NO_CSC")
            protected String userrefnocsc;
            @XmlElement(name = "EXTERNAL_REF_NO_CSC")
            protected String externalrefnocsc;
            @XmlElement(name = "CUST_REF_NO_CSC")
            protected String custrefnocsc;
            @XmlElement(name = "CUST_REF_DATE_CSC")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar custrefdatecsc;
            @XmlElement(name = "CUST_TYPE_CSC")
            protected String custtypecsc;
            @XmlElement(name = "ISSUE_DATE_CSC")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar issuedatecsc;
            @XmlElement(name = "EXPIRY_DATE_CSC")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar expirydatecsc;
            @XmlElement(name = "BRANCH_CSC")
            protected String branchcsc;
            @XmlElement(name = "OPERATION_CODE_CSC")
            protected String operationcodecsc;
            @XmlElement(name = "CIF_ID_CSC")
            protected String cifidcsc;
            @XmlElement(name = "ALT_CUSTOMER_NO_CSC")
            protected String altcustomernocsc;
            @XmlElement(name = "BENALTCUSTNO_CSC")
            protected String benaltcustnocsc;
            @XmlElement(name = "BENNAME_CSC")
            protected String bennamecsc;
            @XmlElement(name = "GUARANTEE_BLOCK_TYPE_CSC")
            protected String guaranteeblocktypecsc;
            @XmlElement(name = "CLAIM_PAID_TO_CSC")
            protected String claimpaidtocsc;
            @XmlElement(name = "USER_DEFINED_STATUS_CSC")
            protected String userdefinedstatuscsc;
            @XmlElement(name = "YEAR_OF_ISSUE_CSC")
            protected BigDecimal yearofissuecsc;
            @XmlElement(name = "RUT_ID_CREATE_CSC")
            protected String rutidcreatecsc;
            @XmlElement(name = "RUT_NAME_CREATE_CSC")
            protected String rutnamecreatecsc;
            @XmlElement(name = "CLAIMPAYMENTDATE_CSC")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar claimpaymentdatecsc;
            @XmlElement(name = "CLAIMPAYMENTCCY_CSC")
            protected String claimpaymentccycsc;
            @XmlElement(name = "CLAIMPAYMENTBRANCH_CSC")
            protected String claimpaymentbranchcsc;
            @XmlElement(name = "EFFECTIVE_DATE_CSC")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effectivedatecsc;
            @XmlElement(name = "CLOSURE_DATE_CSC")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar closuredatecsc;
            @XmlElement(name = "CONTRACT_STATUS_CSC")
            protected String contractstatuscsc;
            @XmlElement(name = "FIELD_VAL_1_CSC")
            protected String fieldval1CSC;
            @XmlElement(name = "FIELD_VAL_2_CSC")
            protected String fieldval2CSC;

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
             * Obtiene el valor de la propiedad contrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTREFNO() {
                return contrefno;
            }

            /**
             * Define el valor de la propiedad contrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTREFNO(String value) {
                this.contrefno = value;
            }

            /**
             * Obtiene el valor de la propiedad authstatuscsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHSTATUSCSC() {
                return authstatuscsc;
            }

            /**
             * Define el valor de la propiedad authstatuscsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHSTATUSCSC(String value) {
                this.authstatuscsc = value;
            }

            /**
             * Obtiene el valor de la propiedad productcodecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRODUCTCODECSC() {
                return productcodecsc;
            }

            /**
             * Define el valor de la propiedad productcodecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRODUCTCODECSC(String value) {
                this.productcodecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad contractccycsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTRACTCCYCSC() {
                return contractccycsc;
            }

            /**
             * Define el valor de la propiedad contractccycsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTRACTCCYCSC(String value) {
                this.contractccycsc = value;
            }

            /**
             * Obtiene el valor de la propiedad contractamtcsc.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCONTRACTAMTCSC() {
                return contractamtcsc;
            }

            /**
             * Define el valor de la propiedad contractamtcsc.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCONTRACTAMTCSC(BigDecimal value) {
                this.contractamtcsc = value;
            }

            /**
             * Obtiene el valor de la propiedad userrefnocsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUSERREFNOCSC() {
                return userrefnocsc;
            }

            /**
             * Define el valor de la propiedad userrefnocsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUSERREFNOCSC(String value) {
                this.userrefnocsc = value;
            }

            /**
             * Obtiene el valor de la propiedad externalrefnocsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTERNALREFNOCSC() {
                return externalrefnocsc;
            }

            /**
             * Define el valor de la propiedad externalrefnocsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTERNALREFNOCSC(String value) {
                this.externalrefnocsc = value;
            }

            /**
             * Obtiene el valor de la propiedad custrefnocsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTREFNOCSC() {
                return custrefnocsc;
            }

            /**
             * Define el valor de la propiedad custrefnocsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTREFNOCSC(String value) {
                this.custrefnocsc = value;
            }

            /**
             * Obtiene el valor de la propiedad custrefdatecsc.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCUSTREFDATECSC() {
                return custrefdatecsc;
            }

            /**
             * Define el valor de la propiedad custrefdatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCUSTREFDATECSC(XMLGregorianCalendar value) {
                this.custrefdatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad custtypecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTTYPECSC() {
                return custtypecsc;
            }

            /**
             * Define el valor de la propiedad custtypecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTTYPECSC(String value) {
                this.custtypecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad issuedatecsc.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getISSUEDATECSC() {
                return issuedatecsc;
            }

            /**
             * Define el valor de la propiedad issuedatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setISSUEDATECSC(XMLGregorianCalendar value) {
                this.issuedatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad expirydatecsc.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEXPIRYDATECSC() {
                return expirydatecsc;
            }

            /**
             * Define el valor de la propiedad expirydatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEXPIRYDATECSC(XMLGregorianCalendar value) {
                this.expirydatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad branchcsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRANCHCSC() {
                return branchcsc;
            }

            /**
             * Define el valor de la propiedad branchcsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRANCHCSC(String value) {
                this.branchcsc = value;
            }

            /**
             * Obtiene el valor de la propiedad operationcodecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOPERATIONCODECSC() {
                return operationcodecsc;
            }

            /**
             * Define el valor de la propiedad operationcodecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOPERATIONCODECSC(String value) {
                this.operationcodecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad cifidcsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCIFIDCSC() {
                return cifidcsc;
            }

            /**
             * Define el valor de la propiedad cifidcsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCIFIDCSC(String value) {
                this.cifidcsc = value;
            }

            /**
             * Obtiene el valor de la propiedad altcustomernocsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getALTCUSTOMERNOCSC() {
                return altcustomernocsc;
            }

            /**
             * Define el valor de la propiedad altcustomernocsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setALTCUSTOMERNOCSC(String value) {
                this.altcustomernocsc = value;
            }

            /**
             * Obtiene el valor de la propiedad benaltcustnocsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENALTCUSTNOCSC() {
                return benaltcustnocsc;
            }

            /**
             * Define el valor de la propiedad benaltcustnocsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENALTCUSTNOCSC(String value) {
                this.benaltcustnocsc = value;
            }

            /**
             * Obtiene el valor de la propiedad bennamecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENNAMECSC() {
                return bennamecsc;
            }

            /**
             * Define el valor de la propiedad bennamecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENNAMECSC(String value) {
                this.bennamecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad guaranteeblocktypecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGUARANTEEBLOCKTYPECSC() {
                return guaranteeblocktypecsc;
            }

            /**
             * Define el valor de la propiedad guaranteeblocktypecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGUARANTEEBLOCKTYPECSC(String value) {
                this.guaranteeblocktypecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad claimpaidtocsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAIMPAIDTOCSC() {
                return claimpaidtocsc;
            }

            /**
             * Define el valor de la propiedad claimpaidtocsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAIMPAIDTOCSC(String value) {
                this.claimpaidtocsc = value;
            }

            /**
             * Obtiene el valor de la propiedad userdefinedstatuscsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUSERDEFINEDSTATUSCSC() {
                return userdefinedstatuscsc;
            }

            /**
             * Define el valor de la propiedad userdefinedstatuscsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUSERDEFINEDSTATUSCSC(String value) {
                this.userdefinedstatuscsc = value;
            }

            /**
             * Obtiene el valor de la propiedad yearofissuecsc.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getYEAROFISSUECSC() {
                return yearofissuecsc;
            }

            /**
             * Define el valor de la propiedad yearofissuecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setYEAROFISSUECSC(BigDecimal value) {
                this.yearofissuecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad rutidcreatecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRUTIDCREATECSC() {
                return rutidcreatecsc;
            }

            /**
             * Define el valor de la propiedad rutidcreatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRUTIDCREATECSC(String value) {
                this.rutidcreatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad rutnamecreatecsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRUTNAMECREATECSC() {
                return rutnamecreatecsc;
            }

            /**
             * Define el valor de la propiedad rutnamecreatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRUTNAMECREATECSC(String value) {
                this.rutnamecreatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad claimpaymentdatecsc.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCLAIMPAYMENTDATECSC() {
                return claimpaymentdatecsc;
            }

            /**
             * Define el valor de la propiedad claimpaymentdatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCLAIMPAYMENTDATECSC(XMLGregorianCalendar value) {
                this.claimpaymentdatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad claimpaymentccycsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAIMPAYMENTCCYCSC() {
                return claimpaymentccycsc;
            }

            /**
             * Define el valor de la propiedad claimpaymentccycsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAIMPAYMENTCCYCSC(String value) {
                this.claimpaymentccycsc = value;
            }

            /**
             * Obtiene el valor de la propiedad claimpaymentbranchcsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAIMPAYMENTBRANCHCSC() {
                return claimpaymentbranchcsc;
            }

            /**
             * Define el valor de la propiedad claimpaymentbranchcsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAIMPAYMENTBRANCHCSC(String value) {
                this.claimpaymentbranchcsc = value;
            }

            /**
             * Obtiene el valor de la propiedad effectivedatecsc.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEFFECTIVEDATECSC() {
                return effectivedatecsc;
            }

            /**
             * Define el valor de la propiedad effectivedatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEFFECTIVEDATECSC(XMLGregorianCalendar value) {
                this.effectivedatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad closuredatecsc.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCLOSUREDATECSC() {
                return closuredatecsc;
            }

            /**
             * Define el valor de la propiedad closuredatecsc.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCLOSUREDATECSC(XMLGregorianCalendar value) {
                this.closuredatecsc = value;
            }

            /**
             * Obtiene el valor de la propiedad contractstatuscsc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTRACTSTATUSCSC() {
                return contractstatuscsc;
            }

            /**
             * Define el valor de la propiedad contractstatuscsc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTRACTSTATUSCSC(String value) {
                this.contractstatuscsc = value;
            }

            /**
             * Obtiene el valor de la propiedad fieldval1CSC.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFIELDVAL1CSC() {
                return fieldval1CSC;
            }

            /**
             * Define el valor de la propiedad fieldval1CSC.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFIELDVAL1CSC(String value) {
                this.fieldval1CSC = value;
            }

            /**
             * Obtiene el valor de la propiedad fieldval2CSC.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFIELDVAL2CSC() {
                return fieldval2CSC;
            }

            /**
             * Define el valor de la propiedad fieldval2CSC.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFIELDVAL2CSC(String value) {
                this.fieldval2CSC = value;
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
    public static class YEAROFISSUECSC {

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

}
