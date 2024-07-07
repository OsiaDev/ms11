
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
 * <p>Clase Java para TransferSim-SummaryQuery-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TransferSim-SummaryQuery-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FETCH_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="FETCH_SIZE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRFDT" minOccurs="0">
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
 *         <element name="TRNAMT" minOccurs="0">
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
 *                             <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TOREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="USREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CURAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="NEEXDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="SHPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="PERPRS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TransferSim-SummaryQuery-Full-Type", propOrder = {
    "fetchpage",
    "fetchsize",
    "authstat",
    "txnstat",
    "frmref",
    "toref",
    "trfdt",
    "trnamt",
    "producttype",
    "queryOrderBy",
    "queryResult"
})
public class TransferSimSummaryQueryFullType {

    @XmlElement(name = "FETCH_PAGE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchpage;
    @XmlElement(name = "FETCH_SIZE")
    @XmlSchemaType(name = "nonNegativeInteger")
    protected BigInteger fetchsize;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "FRMREF")
    protected String frmref;
    @XmlElement(name = "TOREF")
    protected String toref;
    @XmlElement(name = "TRFDT")
    protected TransferSimSummaryQueryFullType.TRFDT trfdt;
    @XmlElement(name = "TRNAMT")
    protected TransferSimSummaryQueryFullType.TRNAMT trnamt;
    @XmlElement(name = "PRODUCT_TYPE")
    protected String producttype;
    @XmlElement(name = "Query-Order-By")
    protected List<TransferSimSummaryQueryFullType.QueryOrderBy> queryOrderBy;
    @XmlElement(name = "Query-Result")
    protected TransferSimSummaryQueryFullType.QueryResult queryResult;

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
     * Obtiene el valor de la propiedad txnstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Define el valor de la propiedad txnstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Obtiene el valor de la propiedad frmref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFRMREF() {
        return frmref;
    }

    /**
     * Define el valor de la propiedad frmref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFRMREF(String value) {
        this.frmref = value;
    }

    /**
     * Obtiene el valor de la propiedad toref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOREF() {
        return toref;
    }

    /**
     * Define el valor de la propiedad toref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOREF(String value) {
        this.toref = value;
    }

    /**
     * Obtiene el valor de la propiedad trfdt.
     * 
     * @return
     *     possible object is
     *     {@link TransferSimSummaryQueryFullType.TRFDT }
     *     
     */
    public TransferSimSummaryQueryFullType.TRFDT getTRFDT() {
        return trfdt;
    }

    /**
     * Define el valor de la propiedad trfdt.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimSummaryQueryFullType.TRFDT }
     *     
     */
    public void setTRFDT(TransferSimSummaryQueryFullType.TRFDT value) {
        this.trfdt = value;
    }

    /**
     * Obtiene el valor de la propiedad trnamt.
     * 
     * @return
     *     possible object is
     *     {@link TransferSimSummaryQueryFullType.TRNAMT }
     *     
     */
    public TransferSimSummaryQueryFullType.TRNAMT getTRNAMT() {
        return trnamt;
    }

    /**
     * Define el valor de la propiedad trnamt.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimSummaryQueryFullType.TRNAMT }
     *     
     */
    public void setTRNAMT(TransferSimSummaryQueryFullType.TRNAMT value) {
        this.trnamt = value;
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
     * {@link TransferSimSummaryQueryFullType.QueryOrderBy }
     * 
     * 
     * @return
     *     The value of the queryOrderBy property.
     */
    public List<TransferSimSummaryQueryFullType.QueryOrderBy> getQueryOrderBy() {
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
     *     {@link TransferSimSummaryQueryFullType.QueryResult }
     *     
     */
    public TransferSimSummaryQueryFullType.QueryResult getQueryResult() {
        return queryResult;
    }

    /**
     * Define el valor de la propiedad queryResult.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimSummaryQueryFullType.QueryResult }
     *     
     */
    public void setQueryResult(TransferSimSummaryQueryFullType.QueryResult value) {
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
     *                   <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TOREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="USREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CURAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="NEEXDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="SHPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="PERPRS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        protected List<TransferSimSummaryQueryFullType.QueryResult.RecordDetails> recordDetails;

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
         * {@link TransferSimSummaryQueryFullType.QueryResult.RecordDetails }
         * 
         * 
         * @return
         *     The value of the recordDetails property.
         */
        public List<TransferSimSummaryQueryFullType.QueryResult.RecordDetails> getRecordDetails() {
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
         *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TOREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="USREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CURAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="NEEXDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="SHPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="PERPRS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "txnstat",
            "frmref",
            "toref",
            "trfdt",
            "usref",
            "trnamt",
            "curavl",
            "neexdt",
            "shpdt",
            "perprs",
            "esn",
            "producttype"
        })
        public static class RecordDetails {

            @XmlElement(name = "RECORD_NO")
            @XmlSchemaType(name = "nonNegativeInteger")
            protected BigInteger recordno;
            @XmlElement(name = "AUTHSTAT")
            protected String authstat;
            @XmlElement(name = "TXNSTAT")
            protected String txnstat;
            @XmlElement(name = "FRMREF")
            protected String frmref;
            @XmlElement(name = "TOREF")
            protected String toref;
            @XmlElement(name = "TRFDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trfdt;
            @XmlElement(name = "USREF")
            protected String usref;
            @XmlElement(name = "TRNAMT")
            protected BigDecimal trnamt;
            @XmlElement(name = "CURAVL")
            protected BigDecimal curavl;
            @XmlElement(name = "NEEXDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar neexdt;
            @XmlElement(name = "SHPDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar shpdt;
            @XmlElement(name = "PERPRS")
            protected String perprs;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "PRODUCT_TYPE")
            protected String producttype;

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
             * Obtiene el valor de la propiedad txnstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTXNSTAT() {
                return txnstat;
            }

            /**
             * Define el valor de la propiedad txnstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTXNSTAT(String value) {
                this.txnstat = value;
            }

            /**
             * Obtiene el valor de la propiedad frmref.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFRMREF() {
                return frmref;
            }

            /**
             * Define el valor de la propiedad frmref.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFRMREF(String value) {
                this.frmref = value;
            }

            /**
             * Obtiene el valor de la propiedad toref.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTOREF() {
                return toref;
            }

            /**
             * Define el valor de la propiedad toref.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTOREF(String value) {
                this.toref = value;
            }

            /**
             * Obtiene el valor de la propiedad trfdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getTRFDT() {
                return trfdt;
            }

            /**
             * Define el valor de la propiedad trfdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setTRFDT(XMLGregorianCalendar value) {
                this.trfdt = value;
            }

            /**
             * Obtiene el valor de la propiedad usref.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUSREF() {
                return usref;
            }

            /**
             * Define el valor de la propiedad usref.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUSREF(String value) {
                this.usref = value;
            }

            /**
             * Obtiene el valor de la propiedad trnamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getTRNAMT() {
                return trnamt;
            }

            /**
             * Define el valor de la propiedad trnamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setTRNAMT(BigDecimal value) {
                this.trnamt = value;
            }

            /**
             * Obtiene el valor de la propiedad curavl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCURAVL() {
                return curavl;
            }

            /**
             * Define el valor de la propiedad curavl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCURAVL(BigDecimal value) {
                this.curavl = value;
            }

            /**
             * Obtiene el valor de la propiedad neexdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getNEEXDT() {
                return neexdt;
            }

            /**
             * Define el valor de la propiedad neexdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setNEEXDT(XMLGregorianCalendar value) {
                this.neexdt = value;
            }

            /**
             * Obtiene el valor de la propiedad shpdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSHPDT() {
                return shpdt;
            }

            /**
             * Define el valor de la propiedad shpdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSHPDT(XMLGregorianCalendar value) {
                this.shpdt = value;
            }

            /**
             * Obtiene el valor de la propiedad perprs.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPERPRS() {
                return perprs;
            }

            /**
             * Define el valor de la propiedad perprs.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPERPRS(String value) {
                this.perprs = value;
            }

            /**
             * Obtiene el valor de la propiedad esn.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getESN() {
                return esn;
            }

            /**
             * Define el valor de la propiedad esn.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setESN(BigDecimal value) {
                this.esn = value;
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
    public static class TRFDT {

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
    public static class TRNAMT {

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
