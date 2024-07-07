
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Lccbclnk-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Lccbclnk-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Lctbs-Lccbclnk-Master-Child" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BILLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BILL_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOAN_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOAN_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BILL_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "Lccbclnk-Full-Type", propOrder = {
    "contractrefno",
    "lctbsLccbclnkMasterChild"
})
public class LccbclnkFullType {

    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "Lctbs-Lccbclnk-Master-Child")
    protected List<LccbclnkFullType.LctbsLccbclnkMasterChild> lctbsLccbclnkMasterChild;

    /**
     * Obtiene el valor de la propiedad contractrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTREFNO() {
        return contractrefno;
    }

    /**
     * Define el valor de la propiedad contractrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTREFNO(String value) {
        this.contractrefno = value;
    }

    /**
     * Gets the value of the lctbsLccbclnkMasterChild property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the lctbsLccbclnkMasterChild property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLctbsLccbclnkMasterChild().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LccbclnkFullType.LctbsLccbclnkMasterChild }
     * 
     * 
     * @return
     *     The value of the lctbsLccbclnkMasterChild property.
     */
    public List<LccbclnkFullType.LctbsLccbclnkMasterChild> getLctbsLccbclnkMasterChild() {
        if (lctbsLccbclnkMasterChild == null) {
            lctbsLccbclnkMasterChild = new ArrayList<>();
        }
        return this.lctbsLccbclnkMasterChild;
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
     *         <element name="BILLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BILL_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOAN_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOAN_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BILL_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "billref",
        "bccy",
        "billamt",
        "loanamount",
        "loancurrency",
        "loanacc",
        "billseqno"
    })
    public static class LctbsLccbclnkMasterChild {

        @XmlElement(name = "BILLREF")
        protected String billref;
        @XmlElement(name = "BCCY")
        protected String bccy;
        @XmlElement(name = "BILL_AMT")
        protected BigDecimal billamt;
        @XmlElement(name = "LOAN_AMOUNT")
        protected BigDecimal loanamount;
        @XmlElement(name = "LOAN_CURRENCY")
        protected String loancurrency;
        @XmlElement(name = "LOAN_ACC")
        protected String loanacc;
        @XmlElement(name = "BILL_SEQ_NO")
        protected BigDecimal billseqno;

        /**
         * Obtiene el valor de la propiedad billref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBILLREF() {
            return billref;
        }

        /**
         * Define el valor de la propiedad billref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBILLREF(String value) {
            this.billref = value;
        }

        /**
         * Obtiene el valor de la propiedad bccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBCCY() {
            return bccy;
        }

        /**
         * Define el valor de la propiedad bccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBCCY(String value) {
            this.bccy = value;
        }

        /**
         * Obtiene el valor de la propiedad billamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBILLAMT() {
            return billamt;
        }

        /**
         * Define el valor de la propiedad billamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBILLAMT(BigDecimal value) {
            this.billamt = value;
        }

        /**
         * Obtiene el valor de la propiedad loanamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANAMOUNT() {
            return loanamount;
        }

        /**
         * Define el valor de la propiedad loanamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANAMOUNT(BigDecimal value) {
            this.loanamount = value;
        }

        /**
         * Obtiene el valor de la propiedad loancurrency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANCURRENCY() {
            return loancurrency;
        }

        /**
         * Define el valor de la propiedad loancurrency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANCURRENCY(String value) {
            this.loancurrency = value;
        }

        /**
         * Obtiene el valor de la propiedad loanacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANACC() {
            return loanacc;
        }

        /**
         * Define el valor de la propiedad loanacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANACC(String value) {
            this.loanacc = value;
        }

        /**
         * Obtiene el valor de la propiedad billseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBILLSEQNO() {
            return billseqno;
        }

        /**
         * Define el valor de la propiedad billseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBILLSEQNO(BigDecimal value) {
            this.billseqno = value;
        }

    }

}
