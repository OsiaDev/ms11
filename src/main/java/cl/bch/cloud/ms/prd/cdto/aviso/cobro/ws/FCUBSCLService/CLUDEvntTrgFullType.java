
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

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
 * <p>Clase Java para CLUDEvntTrg-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLUDEvntTrg-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ENTCDE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="VALUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PAYREMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVNTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CNTRPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Udvws-Clevent-Charges" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT_SETTLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udvws-Clevent-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CURNCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STL_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Char" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Num" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Audit-Log" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVR_MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVR_MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVR_CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVR_CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clevent-Master-Smmry" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnMIS-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CLUDEvntTrg-Full-Type", propOrder = {
    "accno",
    "esn",
    "brn",
    "entcde",
    "valuedate",
    "payremark",
    "status",
    "evntdesc",
    "cntrprty",
    "ccy",
    "udvwsCleventCharges",
    "udvwsCleventDetail",
    "clvwsAccountUdfChar",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfDate",
    "auditLog",
    "cleventMasterSmmry",
    "misdetails"
})
public class CLUDEvntTrgFullType {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "ESN", required = true)
    protected BigDecimal esn;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ENTCDE", required = true)
    protected String entcde;
    @XmlElement(name = "VALUEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valuedate;
    @XmlElement(name = "PAYREMARK")
    protected String payremark;
    @XmlElement(name = "STATUS")
    protected String status;
    @XmlElement(name = "EVNTDESC")
    protected String evntdesc;
    @XmlElement(name = "CNTRPRTY")
    protected String cntrprty;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "Udvws-Clevent-Charges")
    protected List<CLUDEvntTrgFullType.UdvwsCleventCharges> udvwsCleventCharges;
    @XmlElement(name = "Udvws-Clevent-Detail")
    protected List<CLUDEvntTrgFullType.UdvwsCleventDetail> udvwsCleventDetail;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<CLUDEvntTrgFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<CLUDEvntTrgFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Date")
    protected List<CLUDEvntTrgFullType.ClvwsAccountUdfDate> clvwsAccountUdfDate;
    @XmlElement(name = "Audit-Log")
    protected CLUDEvntTrgFullType.AuditLog auditLog;
    @XmlElement(name = "Clevent-Master-Smmry")
    protected CLUDEvntTrgFullType.CleventMasterSmmry cleventMasterSmmry;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;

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
     * Obtiene el valor de la propiedad entcde.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getENTCDE() {
        return entcde;
    }

    /**
     * Define el valor de la propiedad entcde.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setENTCDE(String value) {
        this.entcde = value;
    }

    /**
     * Obtiene el valor de la propiedad valuedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALUEDATE() {
        return valuedate;
    }

    /**
     * Define el valor de la propiedad valuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALUEDATE(XMLGregorianCalendar value) {
        this.valuedate = value;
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
     * Obtiene el valor de la propiedad status.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUS() {
        return status;
    }

    /**
     * Define el valor de la propiedad status.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUS(String value) {
        this.status = value;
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
     * Gets the value of the udvwsCleventCharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udvwsCleventCharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUdvwsCleventCharges().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLUDEvntTrgFullType.UdvwsCleventCharges }
     * 
     * 
     * @return
     *     The value of the udvwsCleventCharges property.
     */
    public List<CLUDEvntTrgFullType.UdvwsCleventCharges> getUdvwsCleventCharges() {
        if (udvwsCleventCharges == null) {
            udvwsCleventCharges = new ArrayList<>();
        }
        return this.udvwsCleventCharges;
    }

    /**
     * Gets the value of the udvwsCleventDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udvwsCleventDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUdvwsCleventDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLUDEvntTrgFullType.UdvwsCleventDetail }
     * 
     * 
     * @return
     *     The value of the udvwsCleventDetail property.
     */
    public List<CLUDEvntTrgFullType.UdvwsCleventDetail> getUdvwsCleventDetail() {
        if (udvwsCleventDetail == null) {
            udvwsCleventDetail = new ArrayList<>();
        }
        return this.udvwsCleventDetail;
    }

    /**
     * Gets the value of the clvwsAccountUdfChar property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfChar property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfChar().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLUDEvntTrgFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<CLUDEvntTrgFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<>();
        }
        return this.clvwsAccountUdfChar;
    }

    /**
     * Gets the value of the clvwsAccountUdfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLUDEvntTrgFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<CLUDEvntTrgFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Gets the value of the clvwsAccountUdfDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLUDEvntTrgFullType.ClvwsAccountUdfDate }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDate property.
     */
    public List<CLUDEvntTrgFullType.ClvwsAccountUdfDate> getClvwsAccountUdfDate() {
        if (clvwsAccountUdfDate == null) {
            clvwsAccountUdfDate = new ArrayList<>();
        }
        return this.clvwsAccountUdfDate;
    }

    /**
     * Obtiene el valor de la propiedad auditLog.
     * 
     * @return
     *     possible object is
     *     {@link CLUDEvntTrgFullType.AuditLog }
     *     
     */
    public CLUDEvntTrgFullType.AuditLog getAuditLog() {
        return auditLog;
    }

    /**
     * Define el valor de la propiedad auditLog.
     * 
     * @param value
     *     allowed object is
     *     {@link CLUDEvntTrgFullType.AuditLog }
     *     
     */
    public void setAuditLog(CLUDEvntTrgFullType.AuditLog value) {
        this.auditLog = value;
    }

    /**
     * Obtiene el valor de la propiedad cleventMasterSmmry.
     * 
     * @return
     *     possible object is
     *     {@link CLUDEvntTrgFullType.CleventMasterSmmry }
     *     
     */
    public CLUDEvntTrgFullType.CleventMasterSmmry getCleventMasterSmmry() {
        return cleventMasterSmmry;
    }

    /**
     * Define el valor de la propiedad cleventMasterSmmry.
     * 
     * @param value
     *     allowed object is
     *     {@link CLUDEvntTrgFullType.CleventMasterSmmry }
     *     
     */
    public void setCleventMasterSmmry(CLUDEvntTrgFullType.CleventMasterSmmry value) {
        this.cleventMasterSmmry = value;
    }

    /**
     * Obtiene el valor de la propiedad misdetails.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISFullType }
     *     
     */
    public TxnMISFullType getMisdetails() {
        return misdetails;
    }

    /**
     * Define el valor de la propiedad misdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISFullType }
     *     
     */
    public void setMisdetails(TxnMISFullType value) {
        this.misdetails = value;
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
     *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVR_MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVR_MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVR_CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVR_CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "makerid",
        "makerdt",
        "checkid",
        "checkerdt",
        "txnstat",
        "authstat",
        "revrmakerid",
        "revrmakerstamp",
        "revrcheckerid",
        "revrcheckerstamp"
    })
    public static class AuditLog {

        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "MAKERDT")
        protected String makerdt;
        @XmlElement(name = "CHECKID")
        protected String checkid;
        @XmlElement(name = "CHECKERDT")
        protected String checkerdt;
        @XmlElement(name = "TXNSTAT")
        protected String txnstat;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "REVR_MAKERID")
        protected String revrmakerid;
        @XmlElement(name = "REVR_MAKERSTAMP")
        protected String revrmakerstamp;
        @XmlElement(name = "REVR_CHECKERID")
        protected String revrcheckerid;
        @XmlElement(name = "REVR_CHECKERSTAMP")
        protected String revrcheckerstamp;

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
         * Obtiene el valor de la propiedad makerdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAKERDT() {
            return makerdt;
        }

        /**
         * Define el valor de la propiedad makerdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAKERDT(String value) {
            this.makerdt = value;
        }

        /**
         * Obtiene el valor de la propiedad checkid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKID() {
            return checkid;
        }

        /**
         * Define el valor de la propiedad checkid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKID(String value) {
            this.checkid = value;
        }

        /**
         * Obtiene el valor de la propiedad checkerdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKERDT() {
            return checkerdt;
        }

        /**
         * Define el valor de la propiedad checkerdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKERDT(String value) {
            this.checkerdt = value;
        }

        /**
         * Obtiene el valor de la propiedad txnstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNSTAT() {
            return txnstat;
        }

        /**
         * Define el valor de la propiedad txnstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNSTAT(String value) {
            this.txnstat = value;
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
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "accno",
        "brn",
        "esn",
        "authstat"
    })
    public static class CleventMasterSmmry {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;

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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fieldvalue",
        "fieldname"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;
        @XmlElement(name = "FIELD_NAME")
        protected String fieldname;

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDVALUE(String value) {
            this.fieldvalue = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDNAME() {
            return fieldname;
        }

        /**
         * Define el valor de la propiedad fieldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDNAME(String value) {
            this.fieldname = value;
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
     *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fielddate1",
        "lblfielddate"
    })
    public static class ClvwsAccountUdfDate {

        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "LBL_FIELD_DATE")
        protected String lblfielddate;

        /**
         * Obtiene el valor de la propiedad fielddate1.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE1() {
            return fielddate1;
        }

        /**
         * Define el valor de la propiedad fielddate1.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE1(XMLGregorianCalendar value) {
            this.fielddate1 = value;
        }

        /**
         * Obtiene el valor de la propiedad lblfielddate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDDATE() {
            return lblfielddate;
        }

        /**
         * Define el valor de la propiedad lblfielddate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDDATE(String value) {
            this.lblfielddate = value;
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
     *         <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fieldnumber1",
        "lblfieldnum"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "LBL_FIELD_NUM")
        protected String lblfieldnum;

        /**
         * Obtiene el valor de la propiedad fieldnumber1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER1() {
            return fieldnumber1;
        }

        /**
         * Define el valor de la propiedad fieldnumber1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER1(BigDecimal value) {
            this.fieldnumber1 = value;
        }

        /**
         * Obtiene el valor de la propiedad lblfieldnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDNUM() {
            return lblfieldnum;
        }

        /**
         * Define el valor de la propiedad lblfieldnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDNUM(String value) {
            this.lblfieldnum = value;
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
     *         <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT_SETTLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "cmpname",
        "stlccy",
        "stlbrn",
        "stlacc",
        "amtsettle"
    })
    public static class UdvwsCleventCharges {

        @XmlElement(name = "CMPNAME", required = true)
        protected String cmpname;
        @XmlElement(name = "STLCCY")
        protected String stlccy;
        @XmlElement(name = "STLBRN")
        protected String stlbrn;
        @XmlElement(name = "STLACC")
        protected String stlacc;
        @XmlElement(name = "AMT_SETTLE")
        protected BigDecimal amtsettle;

        /**
         * Obtiene el valor de la propiedad cmpname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPNAME() {
            return cmpname;
        }

        /**
         * Define el valor de la propiedad cmpname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPNAME(String value) {
            this.cmpname = value;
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
         * Obtiene el valor de la propiedad amtsettle.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSETTLE() {
            return amtsettle;
        }

        /**
         * Define el valor de la propiedad amtsettle.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSETTLE(BigDecimal value) {
            this.amtsettle = value;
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
     *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CURNCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STL_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "curncy",
        "amtpaid",
        "stlacc",
        "settlbrn",
        "description"
    })
    public static class UdvwsCleventDetail {

        @XmlElement(name = "AMOUNTTAG", required = true)
        protected String amounttag;
        @XmlElement(name = "CURNCY")
        protected String curncy;
        @XmlElement(name = "AMTPAID")
        protected BigDecimal amtpaid;
        @XmlElement(name = "STL_ACC")
        protected String stlacc;
        @XmlElement(name = "SETTLBRN")
        protected String settlbrn;
        @XmlElement(name = "DESCRIPTION")
        protected String description;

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
         * Obtiene el valor de la propiedad curncy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCURNCY() {
            return curncy;
        }

        /**
         * Define el valor de la propiedad curncy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCURNCY(String value) {
            this.curncy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtpaid.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTPAID() {
            return amtpaid;
        }

        /**
         * Define el valor de la propiedad amtpaid.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTPAID(BigDecimal value) {
            this.amtpaid = value;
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

    }

}
