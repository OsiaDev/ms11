
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Lccilutl-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Lccilutl-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="License-Utils-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="IMPLICNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="QTYUTIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTUTIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="QTYREIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTREIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UNIT_OF_MEASUREMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LICENSE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="GOODSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTQ_UT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTQ_RE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AVAILQTY_LICAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIC_AMOUNT_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIC_AMOUNT_REINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "Lccilutl-Full-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "licenseUtilsDetail"
})
public class LccilutlFullType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "License-Utils-Detail")
    protected List<LccilutlFullType.LicenseUtilsDetail> licenseUtilsDetail;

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
     * Gets the value of the licenseUtilsDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the licenseUtilsDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLicenseUtilsDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LccilutlFullType.LicenseUtilsDetail }
     * 
     * 
     * @return
     *     The value of the licenseUtilsDetail property.
     */
    public List<LccilutlFullType.LicenseUtilsDetail> getLicenseUtilsDetail() {
        if (licenseUtilsDetail == null) {
            licenseUtilsDetail = new ArrayList<>();
        }
        return this.licenseUtilsDetail;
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
     *         <element name="IMPLICNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="QTYUTIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTUTIL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="QTYREIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTREIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UNIT_OF_MEASUREMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LICENSE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="GOODSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTQ_UT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTQ_RE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AVAILQTY_LICAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIC_AMOUNT_UTILIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIC_AMOUNT_REINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "implicno",
        "goodscd",
        "qtyutil",
        "amtutil",
        "qtyrein",
        "amtrein",
        "remarks",
        "unitofmeasurement",
        "licenseamount",
        "goodsdesc",
        "amtqut",
        "amtqre",
        "availqtylicamt",
        "licamountutilized",
        "licamountreins"
    })
    public static class LicenseUtilsDetail {

        @XmlElement(name = "IMPLICNO")
        protected String implicno;
        @XmlElement(name = "GOODSCD")
        protected String goodscd;
        @XmlElement(name = "QTYUTIL")
        protected BigDecimal qtyutil;
        @XmlElement(name = "AMTUTIL")
        protected BigDecimal amtutil;
        @XmlElement(name = "QTYREIN")
        protected BigDecimal qtyrein;
        @XmlElement(name = "AMTREIN")
        protected BigDecimal amtrein;
        @XmlElement(name = "REMARKS")
        protected String remarks;
        @XmlElement(name = "UNIT_OF_MEASUREMENT")
        protected String unitofmeasurement;
        @XmlElement(name = "LICENSE_AMOUNT")
        protected BigDecimal licenseamount;
        @XmlElement(name = "GOODSDESC")
        protected String goodsdesc;
        @XmlElement(name = "AMTQ_UT")
        protected BigDecimal amtqut;
        @XmlElement(name = "AMTQ_RE")
        protected BigDecimal amtqre;
        @XmlElement(name = "AVAILQTY_LICAMT")
        protected BigDecimal availqtylicamt;
        @XmlElement(name = "LIC_AMOUNT_UTILIZED")
        protected BigDecimal licamountutilized;
        @XmlElement(name = "LIC_AMOUNT_REINS")
        protected BigDecimal licamountreins;

        /**
         * Obtiene el valor de la propiedad implicno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIMPLICNO() {
            return implicno;
        }

        /**
         * Define el valor de la propiedad implicno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIMPLICNO(String value) {
            this.implicno = value;
        }

        /**
         * Obtiene el valor de la propiedad goodscd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSCD() {
            return goodscd;
        }

        /**
         * Define el valor de la propiedad goodscd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSCD(String value) {
            this.goodscd = value;
        }

        /**
         * Obtiene el valor de la propiedad qtyutil.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQTYUTIL() {
            return qtyutil;
        }

        /**
         * Define el valor de la propiedad qtyutil.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQTYUTIL(BigDecimal value) {
            this.qtyutil = value;
        }

        /**
         * Obtiene el valor de la propiedad amtutil.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTUTIL() {
            return amtutil;
        }

        /**
         * Define el valor de la propiedad amtutil.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTUTIL(BigDecimal value) {
            this.amtutil = value;
        }

        /**
         * Obtiene el valor de la propiedad qtyrein.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQTYREIN() {
            return qtyrein;
        }

        /**
         * Define el valor de la propiedad qtyrein.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQTYREIN(BigDecimal value) {
            this.qtyrein = value;
        }

        /**
         * Obtiene el valor de la propiedad amtrein.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTREIN() {
            return amtrein;
        }

        /**
         * Define el valor de la propiedad amtrein.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTREIN(BigDecimal value) {
            this.amtrein = value;
        }

        /**
         * Obtiene el valor de la propiedad remarks.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARKS() {
            return remarks;
        }

        /**
         * Define el valor de la propiedad remarks.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARKS(String value) {
            this.remarks = value;
        }

        /**
         * Obtiene el valor de la propiedad unitofmeasurement.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNITOFMEASUREMENT() {
            return unitofmeasurement;
        }

        /**
         * Define el valor de la propiedad unitofmeasurement.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNITOFMEASUREMENT(String value) {
            this.unitofmeasurement = value;
        }

        /**
         * Obtiene el valor de la propiedad licenseamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICENSEAMOUNT() {
            return licenseamount;
        }

        /**
         * Define el valor de la propiedad licenseamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICENSEAMOUNT(BigDecimal value) {
            this.licenseamount = value;
        }

        /**
         * Obtiene el valor de la propiedad goodsdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSDESC() {
            return goodsdesc;
        }

        /**
         * Define el valor de la propiedad goodsdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSDESC(String value) {
            this.goodsdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad amtqut.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTQUT() {
            return amtqut;
        }

        /**
         * Define el valor de la propiedad amtqut.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTQUT(BigDecimal value) {
            this.amtqut = value;
        }

        /**
         * Obtiene el valor de la propiedad amtqre.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTQRE() {
            return amtqre;
        }

        /**
         * Define el valor de la propiedad amtqre.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTQRE(BigDecimal value) {
            this.amtqre = value;
        }

        /**
         * Obtiene el valor de la propiedad availqtylicamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAVAILQTYLICAMT() {
            return availqtylicamt;
        }

        /**
         * Define el valor de la propiedad availqtylicamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAVAILQTYLICAMT(BigDecimal value) {
            this.availqtylicamt = value;
        }

        /**
         * Obtiene el valor de la propiedad licamountutilized.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICAMOUNTUTILIZED() {
            return licamountutilized;
        }

        /**
         * Define el valor de la propiedad licamountutilized.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICAMOUNTUTILIZED(BigDecimal value) {
            this.licamountutilized = value;
        }

        /**
         * Obtiene el valor de la propiedad licamountreins.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICAMOUNTREINS() {
            return licamountreins;
        }

        /**
         * Define el valor de la propiedad licamountreins.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICAMOUNTREINS(BigDecimal value) {
            this.licamountreins = value;
        }

    }

}
