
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
 * <p>Clase Java para AmendConfirm-SummaryQuery-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AmendConfirm-SummaryQuery-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FETCH_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="FETCH_SIZE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMND_SERIAL_NO" minOccurs="0">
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
 *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMENDMENT_NO" minOccurs="0">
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
 *                             <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="EXPIRYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CLOSUREDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CUSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MAXCONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MAXLIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMNDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMND_SERIAL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMND_INIT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMENDMENT_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "AmendConfirm-SummaryQuery-Full-Type", propOrder = {
    "fetchpage",
    "fetchsize",
    "authstat",
    "txtstat",
    "contrefno",
    "prdcd",
    "userrefno",
    "extrefno",
    "brn",
    "amndstat",
    "amndserialno",
    "producttype",
    "amendmentno",
    "queryOrderBy",
    "queryResult"
})
public class AmendConfirmSummaryQueryFullType {

    @XmlElement(name = "FETCH_PAGE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchpage;
    @XmlElement(name = "FETCH_SIZE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchsize;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "TXTSTAT")
    protected String txtstat;
    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "USERREFNO")
    protected String userrefno;
    @XmlElement(name = "EXTREFNO")
    protected String extrefno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "AMNDSTAT")
    protected String amndstat;
    @XmlElement(name = "AMND_SERIAL_NO")
    protected AmendConfirmSummaryQueryFullType.AMNDSERIALNO amndserialno;
    @XmlElement(name = "PRODUCT_TYPE")
    protected String producttype;
    @XmlElement(name = "AMENDMENT_NO")
    protected AmendConfirmSummaryQueryFullType.AMENDMENTNO amendmentno;
    @XmlElement(name = "Query-Order-By")
    protected List<AmendConfirmSummaryQueryFullType.QueryOrderBy> queryOrderBy;
    @XmlElement(name = "Query-Result")
    protected AmendConfirmSummaryQueryFullType.QueryResult queryResult;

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
     * Obtiene el valor de la propiedad txtstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXTSTAT() {
        return txtstat;
    }

    /**
     * Define el valor de la propiedad txtstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXTSTAT(String value) {
        this.txtstat = value;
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
     * Obtiene el valor de la propiedad prdcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Define el valor de la propiedad prdcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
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
     * Obtiene el valor de la propiedad extrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNO() {
        return extrefno;
    }

    /**
     * Define el valor de la propiedad extrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNO(String value) {
        this.extrefno = value;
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
     * Obtiene el valor de la propiedad amndstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMNDSTAT() {
        return amndstat;
    }

    /**
     * Define el valor de la propiedad amndstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMNDSTAT(String value) {
        this.amndstat = value;
    }

    /**
     * Obtiene el valor de la propiedad amndserialno.
     * 
     * @return
     *     possible object is
     *     {@link AmendConfirmSummaryQueryFullType.AMNDSERIALNO }
     *     
     */
    public AmendConfirmSummaryQueryFullType.AMNDSERIALNO getAMNDSERIALNO() {
        return amndserialno;
    }

    /**
     * Define el valor de la propiedad amndserialno.
     * 
     * @param value
     *     allowed object is
     *     {@link AmendConfirmSummaryQueryFullType.AMNDSERIALNO }
     *     
     */
    public void setAMNDSERIALNO(AmendConfirmSummaryQueryFullType.AMNDSERIALNO value) {
        this.amndserialno = value;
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
     * Obtiene el valor de la propiedad amendmentno.
     * 
     * @return
     *     possible object is
     *     {@link AmendConfirmSummaryQueryFullType.AMENDMENTNO }
     *     
     */
    public AmendConfirmSummaryQueryFullType.AMENDMENTNO getAMENDMENTNO() {
        return amendmentno;
    }

    /**
     * Define el valor de la propiedad amendmentno.
     * 
     * @param value
     *     allowed object is
     *     {@link AmendConfirmSummaryQueryFullType.AMENDMENTNO }
     *     
     */
    public void setAMENDMENTNO(AmendConfirmSummaryQueryFullType.AMENDMENTNO value) {
        this.amendmentno = value;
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
     * {@link AmendConfirmSummaryQueryFullType.QueryOrderBy }
     * 
     * 
     * @return
     *     The value of the queryOrderBy property.
     */
    public List<AmendConfirmSummaryQueryFullType.QueryOrderBy> getQueryOrderBy() {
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
     *     {@link AmendConfirmSummaryQueryFullType.QueryResult }
     *     
     */
    public AmendConfirmSummaryQueryFullType.QueryResult getQueryResult() {
        return queryResult;
    }

    /**
     * Define el valor de la propiedad queryResult.
     * 
     * @param value
     *     allowed object is
     *     {@link AmendConfirmSummaryQueryFullType.QueryResult }
     *     
     */
    public void setQueryResult(AmendConfirmSummaryQueryFullType.QueryResult value) {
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
    public static class AMENDMENTNO {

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
    public static class AMNDSERIALNO {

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
     *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TXTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="EXPIRYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CLOSUREDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CUSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MAXCONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MAXLIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMNDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMND_SERIAL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMND_INIT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMENDMENT_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        protected List<AmendConfirmSummaryQueryFullType.QueryResult.RecordDetails> recordDetails;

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
         * {@link AmendConfirmSummaryQueryFullType.QueryResult.RecordDetails }
         * 
         * 
         * @return
         *     The value of the recordDetails property.
         */
        public List<AmendConfirmSummaryQueryFullType.QueryResult.RecordDetails> getRecordDetails() {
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
         *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TXTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="EXPIRYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CLOSUREDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CUSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MAXCONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MAXLIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMNDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMND_SERIAL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMND_INIT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMENDMENT_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "authstat",
            "txtstat",
            "contrefno",
            "prdcd",
            "userrefno",
            "cifid",
            "contccy",
            "contamt",
            "contractamtlcy",
            "issuedt",
            "effectivedt",
            "expirydt",
            "closuredt",
            "custyp",
            "custrefno",
            "custrefdt",
            "maxcontamt",
            "maxliabamt",
            "extrefno",
            "brn",
            "amndstat",
            "amndserialno",
            "amndinitdate",
            "producttype",
            "amendmentno"
        })
        public static class RecordDetails {

            @XmlElement(name = "RECORD_NO")
            @XmlSchemaType(name = "nonNegativeInteger")
            protected BigInteger recordno;
            @XmlElement(name = "AUTHSTAT")
            protected String authstat;
            @XmlElement(name = "TXTSTAT")
            protected String txtstat;
            @XmlElement(name = "CONTREFNO")
            protected String contrefno;
            @XmlElement(name = "PRDCD")
            protected String prdcd;
            @XmlElement(name = "USERREFNO")
            protected String userrefno;
            @XmlElement(name = "CIFID")
            protected String cifid;
            @XmlElement(name = "CONTCCY")
            protected String contccy;
            @XmlElement(name = "CONTAMT")
            protected BigDecimal contamt;
            @XmlElement(name = "CONTRACT_AMT_LCY")
            protected BigDecimal contractamtlcy;
            @XmlElement(name = "ISSUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar issuedt;
            @XmlElement(name = "EFFECTIVEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effectivedt;
            @XmlElement(name = "EXPIRYDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar expirydt;
            @XmlElement(name = "CLOSUREDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar closuredt;
            @XmlElement(name = "CUSTYP")
            protected String custyp;
            @XmlElement(name = "CUSTREFNO")
            protected String custrefno;
            @XmlElement(name = "CUSTREFDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar custrefdt;
            @XmlElement(name = "MAXCONTAMT")
            protected BigDecimal maxcontamt;
            @XmlElement(name = "MAXLIABAMT")
            protected BigDecimal maxliabamt;
            @XmlElement(name = "EXTREFNO")
            protected String extrefno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "AMNDSTAT")
            protected String amndstat;
            @XmlElement(name = "AMND_SERIAL_NO")
            protected BigDecimal amndserialno;
            @XmlElement(name = "AMND_INIT_DATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar amndinitdate;
            @XmlElement(name = "PRODUCT_TYPE")
            protected String producttype;
            @XmlElement(name = "AMENDMENT_NO")
            protected BigDecimal amendmentno;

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
             * Obtiene el valor de la propiedad txtstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTXTSTAT() {
                return txtstat;
            }

            /**
             * Define el valor de la propiedad txtstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTXTSTAT(String value) {
                this.txtstat = value;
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
             * Obtiene el valor de la propiedad prdcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRDCD() {
                return prdcd;
            }

            /**
             * Define el valor de la propiedad prdcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRDCD(String value) {
                this.prdcd = value;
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
             * Obtiene el valor de la propiedad cifid.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCIFID() {
                return cifid;
            }

            /**
             * Define el valor de la propiedad cifid.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCIFID(String value) {
                this.cifid = value;
            }

            /**
             * Obtiene el valor de la propiedad contccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTCCY() {
                return contccy;
            }

            /**
             * Define el valor de la propiedad contccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTCCY(String value) {
                this.contccy = value;
            }

            /**
             * Obtiene el valor de la propiedad contamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCONTAMT() {
                return contamt;
            }

            /**
             * Define el valor de la propiedad contamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCONTAMT(BigDecimal value) {
                this.contamt = value;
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
             * Obtiene el valor de la propiedad issuedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getISSUEDT() {
                return issuedt;
            }

            /**
             * Define el valor de la propiedad issuedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setISSUEDT(XMLGregorianCalendar value) {
                this.issuedt = value;
            }

            /**
             * Obtiene el valor de la propiedad effectivedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEFFECTIVEDT() {
                return effectivedt;
            }

            /**
             * Define el valor de la propiedad effectivedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEFFECTIVEDT(XMLGregorianCalendar value) {
                this.effectivedt = value;
            }

            /**
             * Obtiene el valor de la propiedad expirydt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEXPIRYDT() {
                return expirydt;
            }

            /**
             * Define el valor de la propiedad expirydt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEXPIRYDT(XMLGregorianCalendar value) {
                this.expirydt = value;
            }

            /**
             * Obtiene el valor de la propiedad closuredt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCLOSUREDT() {
                return closuredt;
            }

            /**
             * Define el valor de la propiedad closuredt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCLOSUREDT(XMLGregorianCalendar value) {
                this.closuredt = value;
            }

            /**
             * Obtiene el valor de la propiedad custyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTYP() {
                return custyp;
            }

            /**
             * Define el valor de la propiedad custyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTYP(String value) {
                this.custyp = value;
            }

            /**
             * Obtiene el valor de la propiedad custrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTREFNO() {
                return custrefno;
            }

            /**
             * Define el valor de la propiedad custrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTREFNO(String value) {
                this.custrefno = value;
            }

            /**
             * Obtiene el valor de la propiedad custrefdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCUSTREFDT() {
                return custrefdt;
            }

            /**
             * Define el valor de la propiedad custrefdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCUSTREFDT(XMLGregorianCalendar value) {
                this.custrefdt = value;
            }

            /**
             * Obtiene el valor de la propiedad maxcontamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMAXCONTAMT() {
                return maxcontamt;
            }

            /**
             * Define el valor de la propiedad maxcontamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMAXCONTAMT(BigDecimal value) {
                this.maxcontamt = value;
            }

            /**
             * Obtiene el valor de la propiedad maxliabamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMAXLIABAMT() {
                return maxliabamt;
            }

            /**
             * Define el valor de la propiedad maxliabamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMAXLIABAMT(BigDecimal value) {
                this.maxliabamt = value;
            }

            /**
             * Obtiene el valor de la propiedad extrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTREFNO() {
                return extrefno;
            }

            /**
             * Define el valor de la propiedad extrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTREFNO(String value) {
                this.extrefno = value;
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
             * Obtiene el valor de la propiedad amndstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMNDSTAT() {
                return amndstat;
            }

            /**
             * Define el valor de la propiedad amndstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMNDSTAT(String value) {
                this.amndstat = value;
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
             * Obtiene el valor de la propiedad amndinitdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getAMNDINITDATE() {
                return amndinitdate;
            }

            /**
             * Define el valor de la propiedad amndinitdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setAMNDINITDATE(XMLGregorianCalendar value) {
                this.amndinitdate = value;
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
             * Obtiene el valor de la propiedad amendmentno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMENDMENTNO() {
                return amendmentno;
            }

            /**
             * Define el valor de la propiedad amendmentno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMENDMENTNO(BigDecimal value) {
                this.amendmentno = value;
            }

        }

    }

}
