
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFTxnChgDtls-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFTxnChgDtls-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Charge-Association" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Application" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charge-Liquidation" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cftbs-External-Pricing" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="VARIANCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="External-Charge" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHG_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "TFTxnChgDtls-Create-IO-Type", propOrder = {
    "latevnseqno",
    "conrefno",
    "chargeAssociation",
    "chargeApplication",
    "chargeLiquidation",
    "cftbsExternalPricing",
    "externalCharge"
})
public class TFTxnChgDtlsCreateIOType {

    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "Charge-Association")
    protected List<TFTxnChgDtlsCreateIOType.ChargeAssociation> chargeAssociation;
    @XmlElement(name = "Charge-Application")
    protected List<TFTxnChgDtlsCreateIOType.ChargeApplication> chargeApplication;
    @XmlElement(name = "Charge-Liquidation")
    protected List<TFTxnChgDtlsCreateIOType.ChargeLiquidation> chargeLiquidation;
    @XmlElement(name = "Cftbs-External-Pricing")
    protected List<TFTxnChgDtlsCreateIOType.CftbsExternalPricing> cftbsExternalPricing;
    @XmlElement(name = "External-Charge")
    protected List<TFTxnChgDtlsCreateIOType.ExternalCharge> externalCharge;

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
     * Gets the value of the chargeAssociation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeAssociation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeAssociation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsCreateIOType.ChargeAssociation }
     * 
     * 
     * @return
     *     The value of the chargeAssociation property.
     */
    public List<TFTxnChgDtlsCreateIOType.ChargeAssociation> getChargeAssociation() {
        if (chargeAssociation == null) {
            chargeAssociation = new ArrayList<>();
        }
        return this.chargeAssociation;
    }

    /**
     * Gets the value of the chargeApplication property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeApplication property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeApplication().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsCreateIOType.ChargeApplication }
     * 
     * 
     * @return
     *     The value of the chargeApplication property.
     */
    public List<TFTxnChgDtlsCreateIOType.ChargeApplication> getChargeApplication() {
        if (chargeApplication == null) {
            chargeApplication = new ArrayList<>();
        }
        return this.chargeApplication;
    }

    /**
     * Gets the value of the chargeLiquidation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chargeLiquidation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChargeLiquidation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsCreateIOType.ChargeLiquidation }
     * 
     * 
     * @return
     *     The value of the chargeLiquidation property.
     */
    public List<TFTxnChgDtlsCreateIOType.ChargeLiquidation> getChargeLiquidation() {
        if (chargeLiquidation == null) {
            chargeLiquidation = new ArrayList<>();
        }
        return this.chargeLiquidation;
    }

    /**
     * Gets the value of the cftbsExternalPricing property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cftbsExternalPricing property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCftbsExternalPricing().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsCreateIOType.CftbsExternalPricing }
     * 
     * 
     * @return
     *     The value of the cftbsExternalPricing property.
     */
    public List<TFTxnChgDtlsCreateIOType.CftbsExternalPricing> getCftbsExternalPricing() {
        if (cftbsExternalPricing == null) {
            cftbsExternalPricing = new ArrayList<>();
        }
        return this.cftbsExternalPricing;
    }

    /**
     * Gets the value of the externalCharge property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the externalCharge property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getExternalCharge().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnChgDtlsCreateIOType.ExternalCharge }
     * 
     * 
     * @return
     *     The value of the externalCharge property.
     */
    public List<TFTxnChgDtlsCreateIOType.ExternalCharge> getExternalCharge() {
        if (externalCharge == null) {
            externalCharge = new ArrayList<>();
        }
        return this.externalCharge;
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
     *         <element name="VARIANCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "variancetype"
    })
    public static class CftbsExternalPricing {

        @XmlElement(name = "VARIANCE_TYPE")
        protected String variancetype;

        /**
         * Obtiene el valor de la propiedad variancetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVARIANCETYPE() {
            return variancetype;
        }

        /**
         * Define el valor de la propiedad variancetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVARIANCETYPE(String value) {
            this.variancetype = value;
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
     *         <element name="CHRGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ARAPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "chrgamt",
        "disaccrappl",
        "waiver",
        "arapflag"
    })
    public static class ChargeApplication {

        @XmlElement(name = "CHRGAMT")
        protected BigDecimal chrgamt;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "ARAPFLAG")
        protected String arapflag;

        /**
         * Obtiene el valor de la propiedad chrgamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHRGAMT() {
            return chrgamt;
        }

        /**
         * Define el valor de la propiedad chrgamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHRGAMT(BigDecimal value) {
            this.chrgamt = value;
        }

        /**
         * Obtiene el valor de la propiedad disaccrappl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISACCRAPPL() {
            return disaccrappl;
        }

        /**
         * Define el valor de la propiedad disaccrappl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISACCRAPPL(String value) {
            this.disaccrappl = value;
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
         * Obtiene el valor de la propiedad arapflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARAPFLAG() {
            return arapflag;
        }

        /**
         * Define el valor de la propiedad arapflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARAPFLAG(String value) {
            this.arapflag = value;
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
     *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISACCRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "waiver",
        "disaccrappl",
        "accrreqd",
        "desc"
    })
    public static class ChargeAssociation {

        @XmlElement(name = "WAIVER")
        protected String waiver;
        @XmlElement(name = "DISACCRAPPL")
        protected String disaccrappl;
        @XmlElement(name = "ACCRREQD")
        protected String accrreqd;
        @XmlElement(name = "DESC")
        protected String desc;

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
         * Obtiene el valor de la propiedad disaccrappl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISACCRAPPL() {
            return disaccrappl;
        }

        /**
         * Define el valor de la propiedad disaccrappl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISACCRAPPL(String value) {
            this.disaccrappl = value;
        }

        /**
         * Obtiene el valor de la propiedad accrreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRREQD() {
            return accrreqd;
        }

        /**
         * Define el valor de la propiedad accrreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRREQD(String value) {
            this.accrreqd = value;
        }

        /**
         * Obtiene el valor de la propiedad desc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESC() {
            return desc;
        }

        /**
         * Define el valor de la propiedad desc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESC(String value) {
            this.desc = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class ChargeLiquidation {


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
     *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHARGE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHG_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHG_SL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PICKUP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "branch",
        "chargeamount",
        "chargeccy",
        "chargecode",
        "chgdesc",
        "chgsl",
        "contractrefno",
        "pickupesn"
    })
    public static class ExternalCharge {

        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "CHARGE_AMOUNT")
        protected BigDecimal chargeamount;
        @XmlElement(name = "CHARGE_CCY")
        protected String chargeccy;
        @XmlElement(name = "CHARGE_CODE")
        protected String chargecode;
        @XmlElement(name = "CHG_DESC")
        protected String chgdesc;
        @XmlElement(name = "CHG_SL")
        protected String chgsl;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "PICKUP_ESN")
        protected BigDecimal pickupesn;

        /**
         * Obtiene el valor de la propiedad branch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANCH() {
            return branch;
        }

        /**
         * Define el valor de la propiedad branch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANCH(String value) {
            this.branch = value;
        }

        /**
         * Obtiene el valor de la propiedad chargeamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHARGEAMOUNT() {
            return chargeamount;
        }

        /**
         * Define el valor de la propiedad chargeamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHARGEAMOUNT(BigDecimal value) {
            this.chargeamount = value;
        }

        /**
         * Obtiene el valor de la propiedad chargeccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECCY() {
            return chargeccy;
        }

        /**
         * Define el valor de la propiedad chargeccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECCY(String value) {
            this.chargeccy = value;
        }

        /**
         * Obtiene el valor de la propiedad chargecode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECODE() {
            return chargecode;
        }

        /**
         * Define el valor de la propiedad chargecode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECODE(String value) {
            this.chargecode = value;
        }

        /**
         * Obtiene el valor de la propiedad chgdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGDESC() {
            return chgdesc;
        }

        /**
         * Define el valor de la propiedad chgdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGDESC(String value) {
            this.chgdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad chgsl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGSL() {
            return chgsl;
        }

        /**
         * Define el valor de la propiedad chgsl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGSL(String value) {
            this.chgsl = value;
        }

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
         * Obtiene el valor de la propiedad pickupesn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPICKUPESN() {
            return pickupesn;
        }

        /**
         * Define el valor de la propiedad pickupesn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPICKUPESN(BigDecimal value) {
            this.pickupesn = value;
        }

    }

}
