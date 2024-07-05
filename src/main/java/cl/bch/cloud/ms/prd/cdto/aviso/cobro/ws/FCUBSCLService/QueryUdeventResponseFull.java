
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryUdeventResponseFull complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="QueryUdeventResponseFull">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="TOTVERNO" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="VALUEDATE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EVNTCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PAYREMARK" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PAYSTATUS" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CNTRPRTY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REVR_MAKERID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REVR_MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REVR_CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REVR_CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="UDVWS_CLEVENT_DETAIL" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="SETTLACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDVWS_CLEVENT_CHARGES" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLAMT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
@XmlType(name = "QueryUdeventResponseFull", propOrder = {
    "accno",
    "brn",
    "esn",
    "verno",
    "totverno",
    "valuedate",
    "evntcode",
    "payremark",
    "evntdesc",
    "paystatus",
    "cntrprty",
    "ccy",
    "makerid",
    "makerstamp",
    "checkerid",
    "checkerstamp",
    "revrmakerid",
    "revrmakerstamp",
    "revrcheckerid",
    "revrcheckerstamp",
    "authstat",
    "contstat",
    "udvwscleventdetail",
    "udvwscleventcharges"
})
public class QueryUdeventResponseFull {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ESN", required = true)
    protected BigInteger esn;
    @XmlElement(name = "VERNO", required = true)
    protected BigInteger verno;
    @XmlElement(name = "TOTVERNO", required = true)
    protected BigInteger totverno;
    @XmlElement(name = "VALUEDATE", required = true)
    protected String valuedate;
    @XmlElement(name = "EVNTCODE", required = true)
    protected String evntcode;
    @XmlElement(name = "PAYREMARK", required = true)
    protected String payremark;
    @XmlElement(name = "EVNTDESC", required = true)
    protected String evntdesc;
    @XmlElement(name = "PAYSTATUS", required = true)
    protected String paystatus;
    @XmlElement(name = "CNTRPRTY", required = true)
    protected String cntrprty;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "MAKERID", required = true)
    protected String makerid;
    @XmlElement(name = "MAKERSTAMP", required = true)
    protected String makerstamp;
    @XmlElement(name = "CHECKERID", required = true)
    protected String checkerid;
    @XmlElement(name = "CHECKERSTAMP", required = true)
    protected String checkerstamp;
    @XmlElement(name = "REVR_MAKERID", required = true)
    protected String revrmakerid;
    @XmlElement(name = "REVR_MAKERSTAMP", required = true)
    protected String revrmakerstamp;
    @XmlElement(name = "REVR_CHECKERID", required = true)
    protected String revrcheckerid;
    @XmlElement(name = "REVR_CHECKERSTAMP", required = true)
    protected String revrcheckerstamp;
    @XmlElement(name = "AUTHSTAT", required = true)
    protected String authstat;
    @XmlElement(name = "CONTSTAT", required = true)
    protected String contstat;
    @XmlElement(name = "UDVWS_CLEVENT_DETAIL")
    protected List<QueryUdeventResponseFull.UDVWSCLEVENTDETAIL> udvwscleventdetail;
    @XmlElement(name = "UDVWS_CLEVENT_CHARGES")
    protected List<QueryUdeventResponseFull.UDVWSCLEVENTCHARGES> udvwscleventcharges;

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
     * Obtiene el valor de la propiedad esn.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getESN() {
        return esn;
    }

    /**
     * Define el valor de la propiedad esn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setESN(BigInteger value) {
        this.esn = value;
    }

    /**
     * Obtiene el valor de la propiedad verno.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getVERNO() {
        return verno;
    }

    /**
     * Define el valor de la propiedad verno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setVERNO(BigInteger value) {
        this.verno = value;
    }

    /**
     * Obtiene el valor de la propiedad totverno.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getTOTVERNO() {
        return totverno;
    }

    /**
     * Define el valor de la propiedad totverno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setTOTVERNO(BigInteger value) {
        this.totverno = value;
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
     * Obtiene el valor de la propiedad payremark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYREMARK() {
        return payremark;
    }

    /**
     * Define el valor de la propiedad payremark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYREMARK(String value) {
        this.payremark = value;
    }

    /**
     * Obtiene el valor de la propiedad evntdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEVNTDESC() {
        return evntdesc;
    }

    /**
     * Define el valor de la propiedad evntdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEVNTDESC(String value) {
        this.evntdesc = value;
    }

    /**
     * Obtiene el valor de la propiedad paystatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYSTATUS() {
        return paystatus;
    }

    /**
     * Define el valor de la propiedad paystatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYSTATUS(String value) {
        this.paystatus = value;
    }

    /**
     * Obtiene el valor de la propiedad cntrprty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCNTRPRTY() {
        return cntrprty;
    }

    /**
     * Define el valor de la propiedad cntrprty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCNTRPRTY(String value) {
        this.cntrprty = value;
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
     * Obtiene el valor de la propiedad makerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID() {
        return makerid;
    }

    /**
     * Define el valor de la propiedad makerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID(String value) {
        this.makerid = value;
    }

    /**
     * Obtiene el valor de la propiedad makerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Define el valor de la propiedad makerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERID() {
        return checkerid;
    }

    /**
     * Define el valor de la propiedad checkerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERID(String value) {
        this.checkerid = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERSTAMP() {
        return checkerstamp;
    }

    /**
     * Define el valor de la propiedad checkerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERSTAMP(String value) {
        this.checkerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad revrmakerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVRMAKERID() {
        return revrmakerid;
    }

    /**
     * Define el valor de la propiedad revrmakerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVRMAKERID(String value) {
        this.revrmakerid = value;
    }

    /**
     * Obtiene el valor de la propiedad revrmakerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVRMAKERSTAMP() {
        return revrmakerstamp;
    }

    /**
     * Define el valor de la propiedad revrmakerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVRMAKERSTAMP(String value) {
        this.revrmakerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad revrcheckerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVRCHECKERID() {
        return revrcheckerid;
    }

    /**
     * Define el valor de la propiedad revrcheckerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVRCHECKERID(String value) {
        this.revrcheckerid = value;
    }

    /**
     * Obtiene el valor de la propiedad revrcheckerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVRCHECKERSTAMP() {
        return revrcheckerstamp;
    }

    /**
     * Define el valor de la propiedad revrcheckerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVRCHECKERSTAMP(String value) {
        this.revrcheckerstamp = value;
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
     * Obtiene el valor de la propiedad contstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTSTAT() {
        return contstat;
    }

    /**
     * Define el valor de la propiedad contstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTSTAT(String value) {
        this.contstat = value;
    }

    /**
     * Gets the value of the udvwscleventdetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udvwscleventdetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDVWSCLEVENTDETAIL().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryUdeventResponseFull.UDVWSCLEVENTDETAIL }
     * 
     * 
     * @return
     *     The value of the udvwscleventdetail property.
     */
    public List<QueryUdeventResponseFull.UDVWSCLEVENTDETAIL> getUDVWSCLEVENTDETAIL() {
        if (udvwscleventdetail == null) {
            udvwscleventdetail = new ArrayList<>();
        }
        return this.udvwscleventdetail;
    }

    /**
     * Gets the value of the udvwscleventcharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udvwscleventcharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDVWSCLEVENTCHARGES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryUdeventResponseFull.UDVWSCLEVENTCHARGES }
     * 
     * 
     * @return
     *     The value of the udvwscleventcharges property.
     */
    public List<QueryUdeventResponseFull.UDVWSCLEVENTCHARGES> getUDVWSCLEVENTCHARGES() {
        if (udvwscleventcharges == null) {
            udvwscleventcharges = new ArrayList<>();
        }
        return this.udvwscleventcharges;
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
     *         <element name="STLAMT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
        "stlacc",
        "stlamt"
    })
    public static class UDVWSCLEVENTCHARGES {

        @XmlElement(name = "COMPNM")
        protected String compnm;
        @XmlElement(name = "STLCCY")
        protected String stlccy;
        @XmlElement(name = "STLBRN")
        protected String stlbrn;
        @XmlElement(name = "STLACC")
        protected String stlacc;
        @XmlElement(name = "STLAMT")
        protected BigInteger stlamt;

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

        /**
         * Obtiene el valor de la propiedad stlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSTLAMT() {
            return stlamt;
        }

        /**
         * Define el valor de la propiedad stlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSTLAMT(BigInteger value) {
            this.stlamt = value;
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
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "description",
        "ccy",
        "amtpaid",
        "settlaccount",
        "settlbrn"
    })
    public static class UDVWSCLEVENTDETAIL {

        @XmlElement(name = "AMOUNTTAG")
        protected String amounttag;
        @XmlElement(name = "DESCRIPTION")
        protected String description;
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
         * Obtiene el valor de la propiedad description.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCRIPTION() {
            return description;
        }

        /**
         * Define el valor de la propiedad description.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCRIPTION(String value) {
            this.description = value;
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
