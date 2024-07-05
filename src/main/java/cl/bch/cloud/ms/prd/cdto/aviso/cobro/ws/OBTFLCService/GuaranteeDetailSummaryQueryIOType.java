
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
 * <p>Clase Java para GuaranteeDetail-SummaryQuery-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeDetail-SummaryQuery-IO-Type">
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
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteeDetail-SummaryQuery-IO-Type", propOrder = {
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
    "queryOrderBy"
})
public class GuaranteeDetailSummaryQueryIOType {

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
    protected GuaranteeDetailSummaryQueryIOType.CONTRACTAMTCSC contractamtcsc;
    @XmlElement(name = "USER_REF_NO_CSC")
    protected String userrefnocsc;
    @XmlElement(name = "CUST_REF_NO_CSC")
    protected String custrefnocsc;
    @XmlElement(name = "ISSUE_DATE_CSC")
    protected GuaranteeDetailSummaryQueryIOType.ISSUEDATECSC issuedatecsc;
    @XmlElement(name = "EXPIRY_DATE_CSC")
    protected GuaranteeDetailSummaryQueryIOType.EXPIRYDATECSC expirydatecsc;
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
    protected GuaranteeDetailSummaryQueryIOType.YEAROFISSUECSC yearofissuecsc;
    @XmlElement(name = "RUT_ID_CREATE_CSC")
    protected String rutidcreatecsc;
    @XmlElement(name = "EFFECTIVE_DATE_CSC")
    protected GuaranteeDetailSummaryQueryIOType.EFFECTIVEDATECSC effectivedatecsc;
    @XmlElement(name = "CONTRACT_STATUS_CSC")
    protected String contractstatuscsc;
    @XmlElement(name = "FIELD_VAL_1_CSC")
    protected String fieldval1CSC;
    @XmlElement(name = "FIELD_VAL_2_CSC")
    protected String fieldval2CSC;
    @XmlElement(name = "Query-Order-By")
    protected List<GuaranteeDetailSummaryQueryIOType.QueryOrderBy> queryOrderBy;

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
     *     {@link GuaranteeDetailSummaryQueryIOType.CONTRACTAMTCSC }
     *     
     */
    public GuaranteeDetailSummaryQueryIOType.CONTRACTAMTCSC getCONTRACTAMTCSC() {
        return contractamtcsc;
    }

    /**
     * Define el valor de la propiedad contractamtcsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryIOType.CONTRACTAMTCSC }
     *     
     */
    public void setCONTRACTAMTCSC(GuaranteeDetailSummaryQueryIOType.CONTRACTAMTCSC value) {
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
     *     {@link GuaranteeDetailSummaryQueryIOType.ISSUEDATECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryIOType.ISSUEDATECSC getISSUEDATECSC() {
        return issuedatecsc;
    }

    /**
     * Define el valor de la propiedad issuedatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryIOType.ISSUEDATECSC }
     *     
     */
    public void setISSUEDATECSC(GuaranteeDetailSummaryQueryIOType.ISSUEDATECSC value) {
        this.issuedatecsc = value;
    }

    /**
     * Obtiene el valor de la propiedad expirydatecsc.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeDetailSummaryQueryIOType.EXPIRYDATECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryIOType.EXPIRYDATECSC getEXPIRYDATECSC() {
        return expirydatecsc;
    }

    /**
     * Define el valor de la propiedad expirydatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryIOType.EXPIRYDATECSC }
     *     
     */
    public void setEXPIRYDATECSC(GuaranteeDetailSummaryQueryIOType.EXPIRYDATECSC value) {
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
     *     {@link GuaranteeDetailSummaryQueryIOType.YEAROFISSUECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryIOType.YEAROFISSUECSC getYEAROFISSUECSC() {
        return yearofissuecsc;
    }

    /**
     * Define el valor de la propiedad yearofissuecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryIOType.YEAROFISSUECSC }
     *     
     */
    public void setYEAROFISSUECSC(GuaranteeDetailSummaryQueryIOType.YEAROFISSUECSC value) {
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
     *     {@link GuaranteeDetailSummaryQueryIOType.EFFECTIVEDATECSC }
     *     
     */
    public GuaranteeDetailSummaryQueryIOType.EFFECTIVEDATECSC getEFFECTIVEDATECSC() {
        return effectivedatecsc;
    }

    /**
     * Define el valor de la propiedad effectivedatecsc.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeDetailSummaryQueryIOType.EFFECTIVEDATECSC }
     *     
     */
    public void setEFFECTIVEDATECSC(GuaranteeDetailSummaryQueryIOType.EFFECTIVEDATECSC value) {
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
     * {@link GuaranteeDetailSummaryQueryIOType.QueryOrderBy }
     * 
     * 
     * @return
     *     The value of the queryOrderBy property.
     */
    public List<GuaranteeDetailSummaryQueryIOType.QueryOrderBy> getQueryOrderBy() {
        if (queryOrderBy == null) {
            queryOrderBy = new ArrayList<>();
        }
        return this.queryOrderBy;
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
