
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para SaveUdeventRequestIO complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SaveUdeventRequestIO">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EVNTCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="VALUEDATE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Clevent-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="SETTLACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clevent-Charges" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "SaveUdeventRequestIO", propOrder = {
    "accno",
    "brn",
    "evntcode",
    "valuedate",
    "cleventDetail",
    "cleventCharges"
})
public class SaveUdeventRequestIO {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "EVNTCODE", required = true)
    protected String evntcode;
    @XmlElement(name = "VALUEDATE", required = true)
    protected String valuedate;
    @XmlElement(name = "Clevent-Detail")
    protected List<SaveUdeventRequestIO.CleventDetail> cleventDetail;
    @XmlElement(name = "Clevent-Charges")
    protected List<SaveUdeventRequestIO.CleventCharges> cleventCharges;

    /**
     * Obtiene el valor de la propiedad accno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNO() {
        return accno;
    }

    /**
     * Define el valor de la propiedad accno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNO(String value) {
        this.accno = value;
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
     * Obtiene el valor de la propiedad evntcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEVNTCODE() {
        return evntcode;
    }

    /**
     * Define el valor de la propiedad evntcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEVNTCODE(String value) {
        this.evntcode = value;
    }

    /**
     * Obtiene el valor de la propiedad valuedate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVALUEDATE() {
        return valuedate;
    }

    /**
     * Define el valor de la propiedad valuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVALUEDATE(String value) {
        this.valuedate = value;
    }

    /**
     * Gets the value of the cleventDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cleventDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCleventDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveUdeventRequestIO.CleventDetail }
     * 
     * 
     * @return
     *     The value of the cleventDetail property.
     */
    public List<SaveUdeventRequestIO.CleventDetail> getCleventDetail() {
        if (cleventDetail == null) {
            cleventDetail = new ArrayList<>();
        }
        return this.cleventDetail;
    }

    /**
     * Gets the value of the cleventCharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cleventCharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCleventCharges().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveUdeventRequestIO.CleventCharges }
     * 
     * 
     * @return
     *     The value of the cleventCharges property.
     */
    public List<SaveUdeventRequestIO.CleventCharges> getCleventCharges() {
        if (cleventCharges == null) {
            cleventCharges = new ArrayList<>();
        }
        return this.cleventCharges;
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
     *         <element name="COMPNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compnm",
        "stlccy",
        "stlbrn",
        "stlacc"
    })
    public static class CleventCharges {

        @XmlElement(name = "COMPNM")
        protected String compnm;
        @XmlElement(name = "STLCCY")
        protected String stlccy;
        @XmlElement(name = "STLBRN")
        protected String stlbrn;
        @XmlElement(name = "STLACC")
        protected String stlacc;

        /**
         * Obtiene el valor de la propiedad compnm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNM() {
            return compnm;
        }

        /**
         * Define el valor de la propiedad compnm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNM(String value) {
            this.compnm = value;
        }

        /**
         * Obtiene el valor de la propiedad stlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLCCY() {
            return stlccy;
        }

        /**
         * Define el valor de la propiedad stlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLCCY(String value) {
            this.stlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad stlbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLBRN() {
            return stlbrn;
        }

        /**
         * Define el valor de la propiedad stlbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLBRN(String value) {
            this.stlbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad stlacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLACC() {
            return stlacc;
        }

        /**
         * Define el valor de la propiedad stlacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLACC(String value) {
            this.stlacc = value;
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
     *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="SETTLACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "amounttag",
        "ccy",
        "amtpaid",
        "settlaccount",
        "settlbrn"
    })
    public static class CleventDetail {

        @XmlElement(name = "AMOUNTTAG")
        protected String amounttag;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMTPAID")
        protected BigInteger amtpaid;
        @XmlElement(name = "SETTLACCOUNT")
        protected String settlaccount;
        @XmlElement(name = "SETTLBRN")
        protected String settlbrn;

        /**
         * Obtiene el valor de la propiedad amounttag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTTAG() {
            return amounttag;
        }

        /**
         * Define el valor de la propiedad amounttag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTTAG(String value) {
            this.amounttag = value;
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
         * Obtiene el valor de la propiedad amtpaid.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getAMTPAID() {
            return amtpaid;
        }

        /**
         * Define el valor de la propiedad amtpaid.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setAMTPAID(BigInteger value) {
            this.amtpaid = value;
        }

        /**
         * Obtiene el valor de la propiedad settlaccount.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLACCOUNT() {
            return settlaccount;
        }

        /**
         * Define el valor de la propiedad settlaccount.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLACCOUNT(String value) {
            this.settlaccount = value;
        }

        /**
         * Obtiene el valor de la propiedad settlbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLBRN() {
            return settlbrn;
        }

        /**
         * Define el valor de la propiedad settlbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLBRN(String value) {
            this.settlbrn = value;
        }

    }

}
