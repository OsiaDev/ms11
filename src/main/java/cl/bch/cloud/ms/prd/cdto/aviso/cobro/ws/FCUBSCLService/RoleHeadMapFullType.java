
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RoleHeadMap-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="RoleHeadMap-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Rth" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MAPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCROLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HEADDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Rth-Expr" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "RoleHeadMap-Full-Type", propOrder = {
    "prdcd",
    "prddesc",
    "clascd",
    "classdesc",
    "rth",
    "cvsCondition"
})
public class RoleHeadMapFullType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "PRDDESC")
    protected String prddesc;
    @XmlElement(name = "CLASCD")
    protected String clascd;
    @XmlElement(name = "CLASS_DESC")
    protected String classdesc;
    @XmlElement(name = "Rth")
    protected List<RoleHeadMapFullType.Rth> rth;
    @XmlElement(name = "Cvs-Condition")
    protected RoleHeadMapFullType.CvsCondition cvsCondition;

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
     * Obtiene el valor de la propiedad clascd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASCD() {
        return clascd;
    }

    /**
     * Define el valor de la propiedad clascd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASCD(String value) {
        this.clascd = value;
    }

    /**
     * Obtiene el valor de la propiedad classdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASSDESC() {
        return classdesc;
    }

    /**
     * Define el valor de la propiedad classdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASSDESC(String value) {
        this.classdesc = value;
    }

    /**
     * Gets the value of the rth property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rth property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRth().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RoleHeadMapFullType.Rth }
     * 
     * 
     * @return
     *     The value of the rth property.
     */
    public List<RoleHeadMapFullType.Rth> getRth() {
        if (rth == null) {
            rth = new ArrayList<>();
        }
        return this.rth;
    }

    /**
     * Obtiene el valor de la propiedad cvsCondition.
     * 
     * @return
     *     possible object is
     *     {@link RoleHeadMapFullType.CvsCondition }
     *     
     */
    public RoleHeadMapFullType.CvsCondition getCvsCondition() {
        return cvsCondition;
    }

    /**
     * Define el valor de la propiedad cvsCondition.
     * 
     * @param value
     *     allowed object is
     *     {@link RoleHeadMapFullType.CvsCondition }
     *     
     */
    public void setCvsCondition(RoleHeadMapFullType.CvsCondition value) {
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
     *         <element name="MAPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCROLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HEADDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Rth-Expr" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "maptyp",
        "accrole",
        "acchead",
        "roldesc",
        "headdesc",
        "rthExpr"
    })
    public static class Rth {

        @XmlElement(name = "MAPTYP")
        protected String maptyp;
        @XmlElement(name = "ACCROLE")
        protected String accrole;
        @XmlElement(name = "ACCHEAD")
        protected String acchead;
        @XmlElement(name = "ROLDESC")
        protected String roldesc;
        @XmlElement(name = "HEADDESC")
        protected String headdesc;
        @XmlElement(name = "Rth-Expr")
        protected List<RoleHeadMapFullType.Rth.RthExpr> rthExpr;

        /**
         * Obtiene el valor de la propiedad maptyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAPTYP() {
            return maptyp;
        }

        /**
         * Define el valor de la propiedad maptyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAPTYP(String value) {
            this.maptyp = value;
        }

        /**
         * Obtiene el valor de la propiedad accrole.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCROLE() {
            return accrole;
        }

        /**
         * Define el valor de la propiedad accrole.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCROLE(String value) {
            this.accrole = value;
        }

        /**
         * Obtiene el valor de la propiedad acchead.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCHEAD() {
            return acchead;
        }

        /**
         * Define el valor de la propiedad acchead.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCHEAD(String value) {
            this.acchead = value;
        }

        /**
         * Obtiene el valor de la propiedad roldesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLDESC() {
            return roldesc;
        }

        /**
         * Define el valor de la propiedad roldesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLDESC(String value) {
            this.roldesc = value;
        }

        /**
         * Obtiene el valor de la propiedad headdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHEADDESC() {
            return headdesc;
        }

        /**
         * Define el valor de la propiedad headdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHEADDESC(String value) {
            this.headdesc = value;
        }

        /**
         * Gets the value of the rthExpr property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rthExpr property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRthExpr().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RoleHeadMapFullType.Rth.RthExpr }
         * 
         * 
         * @return
         *     The value of the rthExpr property.
         */
        public List<RoleHeadMapFullType.Rth.RthExpr> getRthExpr() {
            if (rthExpr == null) {
                rthExpr = new ArrayList<>();
            }
            return this.rthExpr;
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
         *         <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "exprline",
            "condition",
            "acchead"
        })
        public static class RthExpr {

            @XmlElement(name = "EXPRLINE")
            protected BigDecimal exprline;
            @XmlElement(name = "CONDITION")
            protected String condition;
            @XmlElement(name = "ACCHEAD")
            protected String acchead;

            /**
             * Obtiene el valor de la propiedad exprline.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEXPRLINE() {
                return exprline;
            }

            /**
             * Define el valor de la propiedad exprline.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEXPRLINE(BigDecimal value) {
                this.exprline = value;
            }

            /**
             * Obtiene el valor de la propiedad condition.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONDITION() {
                return condition;
            }

            /**
             * Define el valor de la propiedad condition.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONDITION(String value) {
                this.condition = value;
            }

            /**
             * Obtiene el valor de la propiedad acchead.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCHEAD() {
                return acchead;
            }

            /**
             * Define el valor de la propiedad acchead.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCHEAD(String value) {
                this.acchead = value;
            }

        }

    }

}
