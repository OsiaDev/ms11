
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para AmtCalMethd-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AmtCalMethd-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Min-Amt-Due-Rule" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MADC_RULE_NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="MADC_DEFAULT_RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Min-Amt-Due-Rule-Exp" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MADC_EXPR_LINE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Cvs-Condition" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
@XmlType(name = "AmtCalMethd-Full-Type", propOrder = {
    "prdcd",
    "minAmtDueRule",
    "cvsCondition"
})
public class AmtCalMethdFullType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "Min-Amt-Due-Rule")
    protected List<AmtCalMethdFullType.MinAmtDueRule> minAmtDueRule;
    @XmlElement(name = "Cvs-Condition")
    protected AmtCalMethdFullType.CvsCondition cvsCondition;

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
     * Gets the value of the minAmtDueRule property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the minAmtDueRule property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMinAmtDueRule().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmtCalMethdFullType.MinAmtDueRule }
     * 
     * 
     * @return
     *     The value of the minAmtDueRule property.
     */
    public List<AmtCalMethdFullType.MinAmtDueRule> getMinAmtDueRule() {
        if (minAmtDueRule == null) {
            minAmtDueRule = new ArrayList<>();
        }
        return this.minAmtDueRule;
    }

    /**
     * Obtiene el valor de la propiedad cvsCondition.
     * 
     * @return
     *     possible object is
     *     {@link AmtCalMethdFullType.CvsCondition }
     *     
     */
    public AmtCalMethdFullType.CvsCondition getCvsCondition() {
        return cvsCondition;
    }

    /**
     * Define el valor de la propiedad cvsCondition.
     * 
     * @param value
     *     allowed object is
     *     {@link AmtCalMethdFullType.CvsCondition }
     *     
     */
    public void setCvsCondition(AmtCalMethdFullType.CvsCondition value) {
        this.cvsCondition = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class CvsCondition {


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
     *         <element name="MADC_RULE_NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="MADC_DEFAULT_RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Min-Amt-Due-Rule-Exp" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MADC_EXPR_LINE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "madcrulename",
        "madcdefaultrule",
        "minAmtDueRuleExp"
    })
    public static class MinAmtDueRule {

        @XmlElement(name = "MADC_RULE_NAME", required = true)
        protected String madcrulename;
        @XmlElement(name = "MADC_DEFAULT_RULE")
        protected String madcdefaultrule;
        @XmlElement(name = "Min-Amt-Due-Rule-Exp")
        protected List<AmtCalMethdFullType.MinAmtDueRule.MinAmtDueRuleExp> minAmtDueRuleExp;

        /**
         * Obtiene el valor de la propiedad madcrulename.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMADCRULENAME() {
            return madcrulename;
        }

        /**
         * Define el valor de la propiedad madcrulename.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMADCRULENAME(String value) {
            this.madcrulename = value;
        }

        /**
         * Obtiene el valor de la propiedad madcdefaultrule.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMADCDEFAULTRULE() {
            return madcdefaultrule;
        }

        /**
         * Define el valor de la propiedad madcdefaultrule.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMADCDEFAULTRULE(String value) {
            this.madcdefaultrule = value;
        }

        /**
         * Gets the value of the minAmtDueRuleExp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the minAmtDueRuleExp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMinAmtDueRuleExp().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AmtCalMethdFullType.MinAmtDueRule.MinAmtDueRuleExp }
         * 
         * 
         * @return
         *     The value of the minAmtDueRuleExp property.
         */
        public List<AmtCalMethdFullType.MinAmtDueRule.MinAmtDueRuleExp> getMinAmtDueRuleExp() {
            if (minAmtDueRuleExp == null) {
                minAmtDueRuleExp = new ArrayList<>();
            }
            return this.minAmtDueRuleExp;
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
         *         <element name="MADC_EXPR_LINE" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "madcexprline",
            "drvrule",
            "result"
        })
        public static class MinAmtDueRuleExp {

            @XmlElement(name = "MADC_EXPR_LINE", required = true)
            protected String madcexprline;
            @XmlElement(name = "DRVRULE")
            protected String drvrule;
            @XmlElement(name = "RESULT")
            protected String result;

            /**
             * Obtiene el valor de la propiedad madcexprline.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMADCEXPRLINE() {
                return madcexprline;
            }

            /**
             * Define el valor de la propiedad madcexprline.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMADCEXPRLINE(String value) {
                this.madcexprline = value;
            }

            /**
             * Obtiene el valor de la propiedad drvrule.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRVRULE() {
                return drvrule;
            }

            /**
             * Define el valor de la propiedad drvrule.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRVRULE(String value) {
                this.drvrule = value;
            }

            /**
             * Obtiene el valor de la propiedad result.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRESULT() {
                return result;
            }

            /**
             * Define el valor de la propiedad result.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRESULT(String value) {
                this.result = value;
            }

        }

    }

}
