
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CreditScore-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CreditScore-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Credit-Score-Rule" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RULNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="DFLTRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Credit-Score-Rule-Expr" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="RULNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXPLINE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RSLT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "CreditScore-Create-IO-Type", propOrder = {
    "prdcd",
    "creditScoreRule"
})
public class CreditScoreCreateIOType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "Credit-Score-Rule")
    protected List<CreditScoreCreateIOType.CreditScoreRule> creditScoreRule;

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
     * Gets the value of the creditScoreRule property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the creditScoreRule property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCreditScoreRule().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CreditScoreCreateIOType.CreditScoreRule }
     * 
     * 
     * @return
     *     The value of the creditScoreRule property.
     */
    public List<CreditScoreCreateIOType.CreditScoreRule> getCreditScoreRule() {
        if (creditScoreRule == null) {
            creditScoreRule = new ArrayList<>();
        }
        return this.creditScoreRule;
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
     *         <element name="RULNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="DFLTRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Credit-Score-Rule-Expr" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="RULNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXPLINE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RSLT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "rulname",
        "dfltrule",
        "creditScoreRuleExpr"
    })
    public static class CreditScoreRule {

        @XmlElement(name = "RULNAME", required = true)
        protected String rulname;
        @XmlElement(name = "DFLTRULE")
        protected String dfltrule;
        @XmlElement(name = "Credit-Score-Rule-Expr")
        protected List<CreditScoreCreateIOType.CreditScoreRule.CreditScoreRuleExpr> creditScoreRuleExpr;

        /**
         * Obtiene el valor de la propiedad rulname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRULNAME() {
            return rulname;
        }

        /**
         * Define el valor de la propiedad rulname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRULNAME(String value) {
            this.rulname = value;
        }

        /**
         * Obtiene el valor de la propiedad dfltrule.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDFLTRULE() {
            return dfltrule;
        }

        /**
         * Define el valor de la propiedad dfltrule.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDFLTRULE(String value) {
            this.dfltrule = value;
        }

        /**
         * Gets the value of the creditScoreRuleExpr property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the creditScoreRuleExpr property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCreditScoreRuleExpr().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CreditScoreCreateIOType.CreditScoreRule.CreditScoreRuleExpr }
         * 
         * 
         * @return
         *     The value of the creditScoreRuleExpr property.
         */
        public List<CreditScoreCreateIOType.CreditScoreRule.CreditScoreRuleExpr> getCreditScoreRuleExpr() {
            if (creditScoreRuleExpr == null) {
                creditScoreRuleExpr = new ArrayList<>();
            }
            return this.creditScoreRuleExpr;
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
         *         <element name="RULNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXPLINE" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RSLT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "rulname",
            "expline",
            "cond",
            "rslt"
        })
        public static class CreditScoreRuleExpr {

            @XmlElement(name = "RULNAME")
            protected String rulname;
            @XmlElement(name = "EXPLINE", required = true)
            protected String expline;
            @XmlElement(name = "COND")
            protected String cond;
            @XmlElement(name = "RSLT")
            protected String rslt;

            /**
             * Obtiene el valor de la propiedad rulname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRULNAME() {
                return rulname;
            }

            /**
             * Define el valor de la propiedad rulname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRULNAME(String value) {
                this.rulname = value;
            }

            /**
             * Obtiene el valor de la propiedad expline.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXPLINE() {
                return expline;
            }

            /**
             * Define el valor de la propiedad expline.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXPLINE(String value) {
                this.expline = value;
            }

            /**
             * Obtiene el valor de la propiedad cond.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOND() {
                return cond;
            }

            /**
             * Define el valor de la propiedad cond.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOND(String value) {
                this.cond = value;
            }

            /**
             * Obtiene el valor de la propiedad rslt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRSLT() {
                return rslt;
            }

            /**
             * Define el valor de la propiedad rslt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRSLT(String value) {
                this.rslt = value;
            }

        }

    }

}
