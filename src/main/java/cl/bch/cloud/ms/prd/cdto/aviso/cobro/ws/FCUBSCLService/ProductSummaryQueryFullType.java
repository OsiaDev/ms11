
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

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
 * <p>Clase Java para Product-SummaryQuery-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Product-SummaryQuery-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FETCH_PAGE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="FETCH_SIZE" type="{http://www.w3.org/2001/XMLSchema}nonNegativeInteger" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Product-SummaryQuery-Full-Type", propOrder = {
    "fetchpage",
    "fetchsize",
    "authstat",
    "txnstat",
    "prdcat",
    "prdcd",
    "prdtyp",
    "rollalwd",
    "queryOrderBy",
    "queryResult"
})
public class ProductSummaryQueryFullType {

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
    @XmlElement(name = "PRDCAT")
    protected String prdcat;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "PRDTYP")
    protected String prdtyp;
    @XmlElement(name = "ROLLALWD")
    protected String rollalwd;
    @XmlElement(name = "Query-Order-By")
    protected List<ProductSummaryQueryFullType.QueryOrderBy> queryOrderBy;
    @XmlElement(name = "Query-Result")
    protected ProductSummaryQueryFullType.QueryResult queryResult;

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
     * Obtiene el valor de la propiedad prdcat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCAT() {
        return prdcat;
    }

    /**
     * Define el valor de la propiedad prdcat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCAT(String value) {
        this.prdcat = value;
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
     * Obtiene el valor de la propiedad prdtyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDTYP() {
        return prdtyp;
    }

    /**
     * Define el valor de la propiedad prdtyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDTYP(String value) {
        this.prdtyp = value;
    }

    /**
     * Obtiene el valor de la propiedad rollalwd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLALWD() {
        return rollalwd;
    }

    /**
     * Define el valor de la propiedad rollalwd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLALWD(String value) {
        this.rollalwd = value;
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
     * {@link ProductSummaryQueryFullType.QueryOrderBy }
     * 
     * 
     * @return
     *     The value of the queryOrderBy property.
     */
    public List<ProductSummaryQueryFullType.QueryOrderBy> getQueryOrderBy() {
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
     *     {@link ProductSummaryQueryFullType.QueryResult }
     *     
     */
    public ProductSummaryQueryFullType.QueryResult getQueryResult() {
        return queryResult;
    }

    /**
     * Define el valor de la propiedad queryResult.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductSummaryQueryFullType.QueryResult }
     *     
     */
    public void setQueryResult(ProductSummaryQueryFullType.QueryResult value) {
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
     *                   <element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        protected List<ProductSummaryQueryFullType.QueryResult.RecordDetails> recordDetails;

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
         * {@link ProductSummaryQueryFullType.QueryResult.RecordDetails }
         * 
         * 
         * @return
         *     The value of the recordDetails property.
         */
        public List<ProductSummaryQueryFullType.QueryResult.RecordDetails> getRecordDetails() {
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
         *         <element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "modulecd",
            "prdcat",
            "prdcd",
            "prddesc",
            "enddt",
            "prdtyp",
            "rollalwd"
        })
        public static class RecordDetails {

            @XmlElement(name = "RECORD_NO")
            @XmlSchemaType(name = "nonNegativeInteger")
            protected BigInteger recordno;
            @XmlElement(name = "AUTHSTAT")
            protected String authstat;
            @XmlElement(name = "TXNSTAT")
            protected String txnstat;
            @XmlElement(name = "MODULECD")
            protected String modulecd;
            @XmlElement(name = "PRDCAT")
            protected String prdcat;
            @XmlElement(name = "PRDCD")
            protected String prdcd;
            @XmlElement(name = "PRDDESC")
            protected String prddesc;
            @XmlElement(name = "ENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar enddt;
            @XmlElement(name = "PRDTYP")
            protected String prdtyp;
            @XmlElement(name = "ROLLALWD")
            protected String rollalwd;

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
             * Obtiene el valor de la propiedad modulecd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMODULECD() {
                return modulecd;
            }

            /**
             * Define el valor de la propiedad modulecd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMODULECD(String value) {
                this.modulecd = value;
            }

            /**
             * Obtiene el valor de la propiedad prdcat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRDCAT() {
                return prdcat;
            }

            /**
             * Define el valor de la propiedad prdcat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRDCAT(String value) {
                this.prdcat = value;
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
             * Obtiene el valor de la propiedad prddesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRDDESC() {
                return prddesc;
            }

            /**
             * Define el valor de la propiedad prddesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRDDESC(String value) {
                this.prddesc = value;
            }

            /**
             * Obtiene el valor de la propiedad enddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getENDDT() {
                return enddt;
            }

            /**
             * Define el valor de la propiedad enddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setENDDT(XMLGregorianCalendar value) {
                this.enddt = value;
            }

            /**
             * Obtiene el valor de la propiedad prdtyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRDTYP() {
                return prdtyp;
            }

            /**
             * Define el valor de la propiedad prdtyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRDTYP(String value) {
                this.prdtyp = value;
            }

            /**
             * Obtiene el valor de la propiedad rollalwd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getROLLALWD() {
                return rollalwd;
            }

            /**
             * Define el valor de la propiedad rollalwd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setROLLALWD(String value) {
                this.rollalwd = value;
            }

        }

    }

}
