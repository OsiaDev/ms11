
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
 * <p>Clase Java para TxnTax-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnTax-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Tax" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SCHEME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Tax-Details" maxOccurs="unbounded">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="BASISAMNTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPUEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                             <element name="Rule-Details" maxOccurs="unbounded">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="COMPUTATIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                                       <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="BASISAMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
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
@XmlType(name = "TxnTax-Modify-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "tax"
})
public class TxnTaxModifyIOType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Tax")
    protected TxnTaxModifyIOType.Tax tax;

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
     * Obtiene el valor de la propiedad tax.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxModifyIOType.Tax }
     *     
     */
    public TxnTaxModifyIOType.Tax getTax() {
        return tax;
    }

    /**
     * Define el valor de la propiedad tax.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxModifyIOType.Tax }
     *     
     */
    public void setTax(TxnTaxModifyIOType.Tax value) {
        this.tax = value;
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
     *         <element name="SCHEME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Tax-Details" maxOccurs="unbounded">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="BASISAMNTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPUEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *                   <element name="Rule-Details" maxOccurs="unbounded">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="COMPUTATIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *                             <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="BASISAMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "scheme",
        "waiver",
        "taxDetails"
    })
    public static class Tax {

        @XmlElement(name = "SCHEME")
        protected String scheme;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "Tax-Details", required = true)
        protected List<TxnTaxModifyIOType.Tax.TaxDetails> taxDetails;

        /**
         * Obtiene el valor de la propiedad scheme.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEME() {
            return scheme;
        }

        /**
         * Define el valor de la propiedad scheme.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEME(String value) {
            this.scheme = value;
        }

        /**
         * Obtiene el valor de la propiedad waiver.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVER() {
            return waiver;
        }

        /**
         * Define el valor de la propiedad waiver.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVER(String value) {
            this.waiver = value;
        }

        /**
         * Gets the value of the taxDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the taxDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getTaxDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TxnTaxModifyIOType.Tax.TaxDetails }
         * 
         * 
         * @return
         *     The value of the taxDetails property.
         */
        public List<TxnTaxModifyIOType.Tax.TaxDetails> getTaxDetails() {
            if (taxDetails == null) {
                taxDetails = new ArrayList<>();
            }
            return this.taxDetails;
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
         *         <element name="BASISAMNTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPUEVNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
         *         <element name="Rule-Details" maxOccurs="unbounded">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="COMPUTATIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
         *                   <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="BASISAMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "basisamntag",
            "compuevnt",
            "waiver",
            "esn",
            "ruleDetails"
        })
        public static class TaxDetails {

            @XmlElement(name = "BASISAMNTAG")
            protected String basisamntag;
            @XmlElement(name = "COMPUEVNT")
            protected String compuevnt;
            @XmlElement(name = "WAIVER")
            protected String waiver;
            @XmlElement(name = "ESN", required = true)
            protected BigDecimal esn;
            @XmlElement(name = "Rule-Details", required = true)
            protected List<TxnTaxModifyIOType.Tax.TaxDetails.RuleDetails> ruleDetails;

            /**
             * Obtiene el valor de la propiedad basisamntag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBASISAMNTAG() {
                return basisamntag;
            }

            /**
             * Define el valor de la propiedad basisamntag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBASISAMNTAG(String value) {
                this.basisamntag = value;
            }

            /**
             * Obtiene el valor de la propiedad compuevnt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPUEVNT() {
                return compuevnt;
            }

            /**
             * Define el valor de la propiedad compuevnt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPUEVNT(String value) {
                this.compuevnt = value;
            }

            /**
             * Obtiene el valor de la propiedad waiver.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVER() {
                return waiver;
            }

            /**
             * Define el valor de la propiedad waiver.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVER(String value) {
                this.waiver = value;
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
             * Gets the value of the ruleDetails property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the ruleDetails property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getRuleDetails().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link TxnTaxModifyIOType.Tax.TaxDetails.RuleDetails }
             * 
             * 
             * @return
             *     The value of the ruleDetails property.
             */
            public List<TxnTaxModifyIOType.Tax.TaxDetails.RuleDetails> getRuleDetails() {
                if (ruleDetails == null) {
                    ruleDetails = new ArrayList<>();
                }
                return this.ruleDetails;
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
             *         <element name="COMPUTATIONDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
             *         <element name="EFFECTIVEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="BASISAMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "computationdt",
                "ccy",
                "amt",
                "esn",
                "effectivedt",
                "stat",
                "basisamt",
                "basisamtccy"
            })
            public static class RuleDetails {

                @XmlElement(name = "COMPUTATIONDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar computationdt;
                @XmlElement(name = "CCY")
                protected String ccy;
                @XmlElement(name = "AMT")
                protected BigDecimal amt;
                @XmlElement(name = "ESN", required = true)
                protected BigDecimal esn;
                @XmlElement(name = "EFFECTIVEDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar effectivedt;
                @XmlElement(name = "STAT")
                protected String stat;
                @XmlElement(name = "BASISAMT")
                protected BigDecimal basisamt;
                @XmlElement(name = "BASISAMTCCY")
                protected String basisamtccy;

                /**
                 * Obtiene el valor de la propiedad computationdt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getCOMPUTATIONDT() {
                    return computationdt;
                }

                /**
                 * Define el valor de la propiedad computationdt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setCOMPUTATIONDT(XMLGregorianCalendar value) {
                    this.computationdt = value;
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
                 * Obtiene el valor de la propiedad amt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMT() {
                    return amt;
                }

                /**
                 * Define el valor de la propiedad amt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMT(BigDecimal value) {
                    this.amt = value;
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
                 * Obtiene el valor de la propiedad basisamt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getBASISAMT() {
                    return basisamt;
                }

                /**
                 * Define el valor de la propiedad basisamt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setBASISAMT(BigDecimal value) {
                    this.basisamt = value;
                }

                /**
                 * Obtiene el valor de la propiedad basisamtccy.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBASISAMTCCY() {
                    return basisamtccy;
                }

                /**
                 * Define el valor de la propiedad basisamtccy.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBASISAMTCCY(String value) {
                    this.basisamtccy = value;
                }

            }

        }

    }

}
