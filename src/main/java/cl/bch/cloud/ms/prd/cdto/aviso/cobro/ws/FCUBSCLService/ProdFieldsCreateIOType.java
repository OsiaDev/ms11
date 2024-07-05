
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ProdFields-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ProdFields-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Product-Udf-Char" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Product-Udf-Num" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Product-Udf-Dt" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ProdFields-Create-IO-Type", propOrder = {
    "prdcd",
    "productUdfChar",
    "productUdfNum",
    "productUdfDt"
})
public class ProdFieldsCreateIOType {

    @XmlElement(name = "PRDCD", required = true)
    protected String prdcd;
    @XmlElement(name = "Product-Udf-Char")
    protected List<ProdFieldsCreateIOType.ProductUdfChar> productUdfChar;
    @XmlElement(name = "Product-Udf-Num")
    protected List<ProdFieldsCreateIOType.ProductUdfNum> productUdfNum;
    @XmlElement(name = "Product-Udf-Dt")
    protected List<ProdFieldsCreateIOType.ProductUdfDt> productUdfDt;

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
     * Gets the value of the productUdfChar property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the productUdfChar property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductUdfChar().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdFieldsCreateIOType.ProductUdfChar }
     * 
     * 
     * @return
     *     The value of the productUdfChar property.
     */
    public List<ProdFieldsCreateIOType.ProductUdfChar> getProductUdfChar() {
        if (productUdfChar == null) {
            productUdfChar = new ArrayList<>();
        }
        return this.productUdfChar;
    }

    /**
     * Gets the value of the productUdfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the productUdfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductUdfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdFieldsCreateIOType.ProductUdfNum }
     * 
     * 
     * @return
     *     The value of the productUdfNum property.
     */
    public List<ProdFieldsCreateIOType.ProductUdfNum> getProductUdfNum() {
        if (productUdfNum == null) {
            productUdfNum = new ArrayList<>();
        }
        return this.productUdfNum;
    }

    /**
     * Gets the value of the productUdfDt property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the productUdfDt property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductUdfDt().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdFieldsCreateIOType.ProductUdfDt }
     * 
     * 
     * @return
     *     The value of the productUdfDt property.
     */
    public List<ProdFieldsCreateIOType.ProductUdfDt> getProductUdfDt() {
        if (productUdfDt == null) {
            productUdfDt = new ArrayList<>();
        }
        return this.productUdfDt;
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
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname",
        "fldno",
        "flddesc"
    })
    public static class ProductUdfChar {

        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "FLDNO", required = true)
        protected BigDecimal fldno;
        @XmlElement(name = "FLDDESC")
        protected String flddesc;

        /**
         * Obtiene el valor de la propiedad fldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Define el valor de la propiedad fldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
        }

        /**
         * Obtiene el valor de la propiedad fldno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Define el valor de la propiedad fldno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
        }

        /**
         * Obtiene el valor de la propiedad flddesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Define el valor de la propiedad flddesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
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
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname",
        "fldno",
        "flddesc"
    })
    public static class ProductUdfDt {

        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "FLDNO", required = true)
        protected BigDecimal fldno;
        @XmlElement(name = "FLDDESC")
        protected String flddesc;

        /**
         * Obtiene el valor de la propiedad fldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Define el valor de la propiedad fldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
        }

        /**
         * Obtiene el valor de la propiedad fldno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Define el valor de la propiedad fldno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
        }

        /**
         * Obtiene el valor de la propiedad flddesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Define el valor de la propiedad flddesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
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
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="FLDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname",
        "fldno",
        "flddesc"
    })
    public static class ProductUdfNum {

        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "FLDNO", required = true)
        protected BigDecimal fldno;
        @XmlElement(name = "FLDDESC")
        protected String flddesc;

        /**
         * Obtiene el valor de la propiedad fldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Define el valor de la propiedad fldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
        }

        /**
         * Obtiene el valor de la propiedad fldno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Define el valor de la propiedad fldno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
        }

        /**
         * Obtiene el valor de la propiedad flddesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDDESC() {
            return flddesc;
        }

        /**
         * Define el valor de la propiedad flddesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDDESC(String value) {
            this.flddesc = value;
        }

    }

}
