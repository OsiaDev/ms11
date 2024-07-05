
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
 * <p>Clase Java para IndirectPayment-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="IndirectPayment-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCOUNTNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTREFERENCENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTERESTREFUND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ONCEAUTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROCESS_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REASONCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RECORDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFERENCENUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVCHECKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVCHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVMAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVMAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RECOMP_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLEMENTCURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPECIALCOND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="Indirect-Settlements" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CARD_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLEARING_HOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="END_POINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXTERNAL_ACCOUNT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTERNAL_ACCOUNT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_CCY_EQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATED_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATION_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORG_EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REV_REASON_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REV_REASON_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLE_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAY_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Reverse" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVREASONCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="REVREASONDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "IndirectPayment-Full-Type", propOrder = {
    "accountnumber",
    "amount",
    "authstat",
    "branchcode",
    "checkerdtstamp",
    "checkerid",
    "customerid",
    "esn",
    "extreferenceno",
    "interestrefund",
    "loanstatus",
    "makerdtstamp",
    "makerid",
    "modno",
    "onceauth",
    "pay",
    "paymentstatus",
    "processstatus",
    "productcode",
    "reasoncode",
    "recordstat",
    "referencenumber",
    "revcheckerdtstamp",
    "revcheckerid",
    "revmakerdtstamp",
    "revmakerid",
    "recompbasis",
    "settlementcurrency",
    "sourcecode",
    "specialcond",
    "valuedate",
    "indirectSettlements",
    "reverse"
})
public class IndirectPaymentFullType {

    @XmlElement(name = "ACCOUNTNUMBER")
    protected String accountnumber;
    @XmlElement(name = "AMOUNT")
    protected BigDecimal amount;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "BRANCHCODE")
    protected String branchcode;
    @XmlElement(name = "CHECKERDTSTAMP")
    protected String checkerdtstamp;
    @XmlElement(name = "CHECKERID")
    protected String checkerid;
    @XmlElement(name = "CUSTOMERID")
    protected String customerid;
    @XmlElement(name = "ESN")
    protected String esn;
    @XmlElement(name = "EXTREFERENCENO")
    protected String extreferenceno;
    @XmlElement(name = "INTERESTREFUND")
    protected String interestrefund;
    @XmlElement(name = "LOANSTATUS")
    protected String loanstatus;
    @XmlElement(name = "MAKERDTSTAMP")
    protected String makerdtstamp;
    @XmlElement(name = "MAKERID")
    protected String makerid;
    @XmlElement(name = "MODNO")
    protected BigDecimal modno;
    @XmlElement(name = "ONCEAUTH")
    protected String onceauth;
    @XmlElement(name = "PAY")
    protected String pay;
    @XmlElement(name = "PAYMENT_STATUS")
    protected String paymentstatus;
    @XmlElement(name = "PROCESS_STATUS")
    protected String processstatus;
    @XmlElement(name = "PRODUCTCODE")
    protected String productcode;
    @XmlElement(name = "REASONCODE")
    protected String reasoncode;
    @XmlElement(name = "RECORDSTAT")
    protected String recordstat;
    @XmlElement(name = "REFERENCENUMBER")
    protected String referencenumber;
    @XmlElement(name = "REVCHECKERDTSTAMP")
    protected String revcheckerdtstamp;
    @XmlElement(name = "REVCHECKERID")
    protected String revcheckerid;
    @XmlElement(name = "REVMAKERDTSTAMP")
    protected String revmakerdtstamp;
    @XmlElement(name = "REVMAKERID")
    protected String revmakerid;
    @XmlElement(name = "RECOMP_BASIS")
    protected String recompbasis;
    @XmlElement(name = "SETTLEMENTCURRENCY")
    protected String settlementcurrency;
    @XmlElement(name = "SOURCECODE")
    protected String sourcecode;
    @XmlElement(name = "SPECIALCOND")
    protected String specialcond;
    @XmlElement(name = "VALUEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valuedate;
    @XmlElement(name = "Indirect-Settlements")
    protected List<IndirectPaymentFullType.IndirectSettlements> indirectSettlements;
    @XmlElement(name = "Reverse")
    protected List<IndirectPaymentFullType.Reverse> reverse;

    /**
     * Obtiene el valor de la propiedad accountnumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUMBER() {
        return accountnumber;
    }

    /**
     * Define el valor de la propiedad accountnumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUMBER(String value) {
        this.accountnumber = value;
    }

    /**
     * Obtiene el valor de la propiedad amount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNT() {
        return amount;
    }

    /**
     * Define el valor de la propiedad amount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNT(BigDecimal value) {
        this.amount = value;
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
     * Obtiene el valor de la propiedad branchcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCHCODE() {
        return branchcode;
    }

    /**
     * Define el valor de la propiedad branchcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCHCODE(String value) {
        this.branchcode = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERDTSTAMP() {
        return checkerdtstamp;
    }

    /**
     * Define el valor de la propiedad checkerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERDTSTAMP(String value) {
        this.checkerdtstamp = value;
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
     * Obtiene el valor de la propiedad customerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERID() {
        return customerid;
    }

    /**
     * Define el valor de la propiedad customerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERID(String value) {
        this.customerid = value;
    }

    /**
     * Obtiene el valor de la propiedad esn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getESN() {
        return esn;
    }

    /**
     * Define el valor de la propiedad esn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setESN(String value) {
        this.esn = value;
    }

    /**
     * Obtiene el valor de la propiedad extreferenceno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFERENCENO() {
        return extreferenceno;
    }

    /**
     * Define el valor de la propiedad extreferenceno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFERENCENO(String value) {
        this.extreferenceno = value;
    }

    /**
     * Obtiene el valor de la propiedad interestrefund.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERESTREFUND() {
        return interestrefund;
    }

    /**
     * Define el valor de la propiedad interestrefund.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERESTREFUND(String value) {
        this.interestrefund = value;
    }

    /**
     * Obtiene el valor de la propiedad loanstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTATUS() {
        return loanstatus;
    }

    /**
     * Define el valor de la propiedad loanstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTATUS(String value) {
        this.loanstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad makerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDTSTAMP() {
        return makerdtstamp;
    }

    /**
     * Define el valor de la propiedad makerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDTSTAMP(String value) {
        this.makerdtstamp = value;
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
     * Obtiene el valor de la propiedad modno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMODNO() {
        return modno;
    }

    /**
     * Define el valor de la propiedad modno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMODNO(BigDecimal value) {
        this.modno = value;
    }

    /**
     * Obtiene el valor de la propiedad onceauth.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getONCEAUTH() {
        return onceauth;
    }

    /**
     * Define el valor de la propiedad onceauth.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setONCEAUTH(String value) {
        this.onceauth = value;
    }

    /**
     * Obtiene el valor de la propiedad pay.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAY() {
        return pay;
    }

    /**
     * Define el valor de la propiedad pay.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAY(String value) {
        this.pay = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTSTATUS() {
        return paymentstatus;
    }

    /**
     * Define el valor de la propiedad paymentstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTSTATUS(String value) {
        this.paymentstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad processstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROCESSSTATUS() {
        return processstatus;
    }

    /**
     * Define el valor de la propiedad processstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROCESSSTATUS(String value) {
        this.processstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad productcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTCODE() {
        return productcode;
    }

    /**
     * Define el valor de la propiedad productcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTCODE(String value) {
        this.productcode = value;
    }

    /**
     * Obtiene el valor de la propiedad reasoncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREASONCODE() {
        return reasoncode;
    }

    /**
     * Define el valor de la propiedad reasoncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREASONCODE(String value) {
        this.reasoncode = value;
    }

    /**
     * Obtiene el valor de la propiedad recordstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECORDSTAT() {
        return recordstat;
    }

    /**
     * Define el valor de la propiedad recordstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECORDSTAT(String value) {
        this.recordstat = value;
    }

    /**
     * Obtiene el valor de la propiedad referencenumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFERENCENUMBER() {
        return referencenumber;
    }

    /**
     * Define el valor de la propiedad referencenumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFERENCENUMBER(String value) {
        this.referencenumber = value;
    }

    /**
     * Obtiene el valor de la propiedad revcheckerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVCHECKERDTSTAMP() {
        return revcheckerdtstamp;
    }

    /**
     * Define el valor de la propiedad revcheckerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVCHECKERDTSTAMP(String value) {
        this.revcheckerdtstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad revcheckerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVCHECKERID() {
        return revcheckerid;
    }

    /**
     * Define el valor de la propiedad revcheckerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVCHECKERID(String value) {
        this.revcheckerid = value;
    }

    /**
     * Obtiene el valor de la propiedad revmakerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVMAKERDTSTAMP() {
        return revmakerdtstamp;
    }

    /**
     * Define el valor de la propiedad revmakerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVMAKERDTSTAMP(String value) {
        this.revmakerdtstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad revmakerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVMAKERID() {
        return revmakerid;
    }

    /**
     * Define el valor de la propiedad revmakerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVMAKERID(String value) {
        this.revmakerid = value;
    }

    /**
     * Obtiene el valor de la propiedad recompbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECOMPBASIS() {
        return recompbasis;
    }

    /**
     * Define el valor de la propiedad recompbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECOMPBASIS(String value) {
        this.recompbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad settlementcurrency.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLEMENTCURRENCY() {
        return settlementcurrency;
    }

    /**
     * Define el valor de la propiedad settlementcurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLEMENTCURRENCY(String value) {
        this.settlementcurrency = value;
    }

    /**
     * Obtiene el valor de la propiedad sourcecode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCECODE() {
        return sourcecode;
    }

    /**
     * Define el valor de la propiedad sourcecode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCECODE(String value) {
        this.sourcecode = value;
    }

    /**
     * Obtiene el valor de la propiedad specialcond.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPECIALCOND() {
        return specialcond;
    }

    /**
     * Define el valor de la propiedad specialcond.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPECIALCOND(String value) {
        this.specialcond = value;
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
     * Gets the value of the indirectSettlements property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the indirectSettlements property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getIndirectSettlements().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IndirectPaymentFullType.IndirectSettlements }
     * 
     * 
     * @return
     *     The value of the indirectSettlements property.
     */
    public List<IndirectPaymentFullType.IndirectSettlements> getIndirectSettlements() {
        if (indirectSettlements == null) {
            indirectSettlements = new ArrayList<>();
        }
        return this.indirectSettlements;
    }

    /**
     * Gets the value of the reverse property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the reverse property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getReverse().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IndirectPaymentFullType.Reverse }
     * 
     * 
     * @return
     *     The value of the reverse property.
     */
    public List<IndirectPaymentFullType.Reverse> getReverse() {
        if (reverse == null) {
            reverse = new ArrayList<>();
        }
        return this.reverse;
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
     *         <element name="CARD_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLEARING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLEARING_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLEARING_HOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="END_POINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXTERNAL_ACCOUNT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTERNAL_ACCOUNT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_CCY_EQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATED_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATION_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORG_EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVP_ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REV_REASON_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REV_REASON_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLE_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAY_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "cardno",
        "clearingbank",
        "clearingbranch",
        "clearinghouse",
        "endpoint",
        "exchrate",
        "externalaccountname",
        "externalaccountno",
        "extreferenceno",
        "instrumentno",
        "loanccyequiv",
        "negotiatedrate",
        "negotiationrefno",
        "orgexchrate",
        "reversed",
        "revpesn",
        "revreasoncode",
        "revreasondesc",
        "routingno",
        "sectorcode",
        "settlementrefno",
        "settleacc",
        "settleamount",
        "settlebrn",
        "settleccy",
        "paymode",
        "settleprod",
        "sourcecode"
    })
    public static class IndirectSettlements {

        @XmlElement(name = "CARD_NO")
        protected String cardno;
        @XmlElement(name = "CLEARING_BANK")
        protected String clearingbank;
        @XmlElement(name = "CLEARING_BRANCH")
        protected String clearingbranch;
        @XmlElement(name = "CLEARING_HOUSE")
        protected String clearinghouse;
        @XmlElement(name = "END_POINT")
        protected String endpoint;
        @XmlElement(name = "EXCH_RATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "EXTERNAL_ACCOUNT_NAME")
        protected String externalaccountname;
        @XmlElement(name = "EXTERNAL_ACCOUNT_NO")
        protected String externalaccountno;
        @XmlElement(name = "EXT_REFERENCE_NO")
        protected String extreferenceno;
        @XmlElement(name = "INSTRUMENT_NO")
        protected String instrumentno;
        @XmlElement(name = "LOAN_CCY_EQUIV")
        protected BigDecimal loanccyequiv;
        @XmlElement(name = "NEGOTIATED_RATE")
        protected BigDecimal negotiatedrate;
        @XmlElement(name = "NEGOTIATION_REF_NO")
        protected String negotiationrefno;
        @XmlElement(name = "ORG_EXCH_RATE")
        protected BigDecimal orgexchrate;
        @XmlElement(name = "REVERSED")
        protected String reversed;
        @XmlElement(name = "REVP_ESN")
        protected BigDecimal revpesn;
        @XmlElement(name = "REV_REASON_CODE")
        protected String revreasoncode;
        @XmlElement(name = "REV_REASON_DESC")
        protected String revreasondesc;
        @XmlElement(name = "ROUTING_NO")
        protected String routingno;
        @XmlElement(name = "SECTOR_CODE")
        protected String sectorcode;
        @XmlElement(name = "SETTLEMENT_REF_NO")
        protected String settlementrefno;
        @XmlElement(name = "SETTLE_ACC")
        protected String settleacc;
        @XmlElement(name = "SETTLE_AMOUNT")
        protected BigDecimal settleamount;
        @XmlElement(name = "SETTLE_BRN")
        protected String settlebrn;
        @XmlElement(name = "SETTLE_CCY")
        protected String settleccy;
        @XmlElement(name = "PAY_MODE")
        protected String paymode;
        @XmlElement(name = "SETTLE_PROD")
        protected String settleprod;
        @XmlElement(name = "SOURCE_CODE")
        protected String sourcecode;

        /**
         * Obtiene el valor de la propiedad cardno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Define el valor de la propiedad cardno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Obtiene el valor de la propiedad clearingbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGBANK() {
            return clearingbank;
        }

        /**
         * Define el valor de la propiedad clearingbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGBANK(String value) {
            this.clearingbank = value;
        }

        /**
         * Obtiene el valor de la propiedad clearingbranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGBRANCH() {
            return clearingbranch;
        }

        /**
         * Define el valor de la propiedad clearingbranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGBRANCH(String value) {
            this.clearingbranch = value;
        }

        /**
         * Obtiene el valor de la propiedad clearinghouse.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGHOUSE() {
            return clearinghouse;
        }

        /**
         * Define el valor de la propiedad clearinghouse.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGHOUSE(String value) {
            this.clearinghouse = value;
        }

        /**
         * Obtiene el valor de la propiedad endpoint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPOINT() {
            return endpoint;
        }

        /**
         * Define el valor de la propiedad endpoint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPOINT(String value) {
            this.endpoint = value;
        }

        /**
         * Obtiene el valor de la propiedad exchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATE() {
            return exchrate;
        }

        /**
         * Define el valor de la propiedad exchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATE(BigDecimal value) {
            this.exchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad externalaccountname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTERNALACCOUNTNAME() {
            return externalaccountname;
        }

        /**
         * Define el valor de la propiedad externalaccountname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTERNALACCOUNTNAME(String value) {
            this.externalaccountname = value;
        }

        /**
         * Obtiene el valor de la propiedad externalaccountno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTERNALACCOUNTNO() {
            return externalaccountno;
        }

        /**
         * Define el valor de la propiedad externalaccountno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTERNALACCOUNTNO(String value) {
            this.externalaccountno = value;
        }

        /**
         * Obtiene el valor de la propiedad extreferenceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTREFERENCENO() {
            return extreferenceno;
        }

        /**
         * Define el valor de la propiedad extreferenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTREFERENCENO(String value) {
            this.extreferenceno = value;
        }

        /**
         * Obtiene el valor de la propiedad instrumentno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUMENTNO() {
            return instrumentno;
        }

        /**
         * Define el valor de la propiedad instrumentno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUMENTNO(String value) {
            this.instrumentno = value;
        }

        /**
         * Obtiene el valor de la propiedad loanccyequiv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANCCYEQUIV() {
            return loanccyequiv;
        }

        /**
         * Define el valor de la propiedad loanccyequiv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANCCYEQUIV(BigDecimal value) {
            this.loanccyequiv = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiatedrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGOTIATEDRATE() {
            return negotiatedrate;
        }

        /**
         * Define el valor de la propiedad negotiatedrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGOTIATEDRATE(BigDecimal value) {
            this.negotiatedrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiationrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGOTIATIONREFNO() {
            return negotiationrefno;
        }

        /**
         * Define el valor de la propiedad negotiationrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGOTIATIONREFNO(String value) {
            this.negotiationrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad orgexchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGEXCHRATE() {
            return orgexchrate;
        }

        /**
         * Define el valor de la propiedad orgexchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGEXCHRATE(BigDecimal value) {
            this.orgexchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad reversed.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVERSED() {
            return reversed;
        }

        /**
         * Define el valor de la propiedad reversed.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVERSED(String value) {
            this.reversed = value;
        }

        /**
         * Obtiene el valor de la propiedad revpesn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREVPESN() {
            return revpesn;
        }

        /**
         * Define el valor de la propiedad revpesn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREVPESN(BigDecimal value) {
            this.revpesn = value;
        }

        /**
         * Obtiene el valor de la propiedad revreasoncode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVREASONCODE() {
            return revreasoncode;
        }

        /**
         * Define el valor de la propiedad revreasoncode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVREASONCODE(String value) {
            this.revreasoncode = value;
        }

        /**
         * Obtiene el valor de la propiedad revreasondesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVREASONDESC() {
            return revreasondesc;
        }

        /**
         * Define el valor de la propiedad revreasondesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVREASONDESC(String value) {
            this.revreasondesc = value;
        }

        /**
         * Obtiene el valor de la propiedad routingno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNO() {
            return routingno;
        }

        /**
         * Define el valor de la propiedad routingno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNO(String value) {
            this.routingno = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCODE() {
            return sectorcode;
        }

        /**
         * Define el valor de la propiedad sectorcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCODE(String value) {
            this.sectorcode = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTREFNO() {
            return settlementrefno;
        }

        /**
         * Define el valor de la propiedad settlementrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTREFNO(String value) {
            this.settlementrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad settleacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEACC() {
            return settleacc;
        }

        /**
         * Define el valor de la propiedad settleacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEACC(String value) {
            this.settleacc = value;
        }

        /**
         * Obtiene el valor de la propiedad settleamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEAMOUNT() {
            return settleamount;
        }

        /**
         * Define el valor de la propiedad settleamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEAMOUNT(BigDecimal value) {
            this.settleamount = value;
        }

        /**
         * Obtiene el valor de la propiedad settlebrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEBRN() {
            return settlebrn;
        }

        /**
         * Define el valor de la propiedad settlebrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEBRN(String value) {
            this.settlebrn = value;
        }

        /**
         * Obtiene el valor de la propiedad settleccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLECCY() {
            return settleccy;
        }

        /**
         * Define el valor de la propiedad settleccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLECCY(String value) {
            this.settleccy = value;
        }

        /**
         * Obtiene el valor de la propiedad paymode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMODE() {
            return paymode;
        }

        /**
         * Define el valor de la propiedad paymode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMODE(String value) {
            this.paymode = value;
        }

        /**
         * Obtiene el valor de la propiedad settleprod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEPROD() {
            return settleprod;
        }

        /**
         * Define el valor de la propiedad settleprod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEPROD(String value) {
            this.settleprod = value;
        }

        /**
         * Obtiene el valor de la propiedad sourcecode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSOURCECODE() {
            return sourcecode;
        }

        /**
         * Define el valor de la propiedad sourcecode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSOURCECODE(String value) {
            this.sourcecode = value;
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
     *         <element name="REVERSED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVREASONCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="REVREASONDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEAMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "reversed",
        "revreasoncode",
        "revreasondesc",
        "settleamount",
        "settleccy",
        "settlemode"
    })
    public static class Reverse {

        @XmlElement(name = "REVERSED")
        protected String reversed;
        @XmlElement(name = "REVREASONCODE", required = true)
        protected String revreasoncode;
        @XmlElement(name = "REVREASONDESC")
        protected String revreasondesc;
        @XmlElement(name = "SETTLEAMOUNT")
        protected BigDecimal settleamount;
        @XmlElement(name = "SETTLECCY")
        protected String settleccy;
        @XmlElement(name = "SETTLEMODE")
        protected String settlemode;

        /**
         * Obtiene el valor de la propiedad reversed.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVERSED() {
            return reversed;
        }

        /**
         * Define el valor de la propiedad reversed.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVERSED(String value) {
            this.reversed = value;
        }

        /**
         * Obtiene el valor de la propiedad revreasoncode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVREASONCODE() {
            return revreasoncode;
        }

        /**
         * Define el valor de la propiedad revreasoncode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVREASONCODE(String value) {
            this.revreasoncode = value;
        }

        /**
         * Obtiene el valor de la propiedad revreasondesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVREASONDESC() {
            return revreasondesc;
        }

        /**
         * Define el valor de la propiedad revreasondesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVREASONDESC(String value) {
            this.revreasondesc = value;
        }

        /**
         * Obtiene el valor de la propiedad settleamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEAMOUNT() {
            return settleamount;
        }

        /**
         * Define el valor de la propiedad settleamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEAMOUNT(BigDecimal value) {
            this.settleamount = value;
        }

        /**
         * Obtiene el valor de la propiedad settleccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLECCY() {
            return settleccy;
        }

        /**
         * Define el valor de la propiedad settleccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLECCY(String value) {
            this.settleccy = value;
        }

        /**
         * Obtiene el valor de la propiedad settlemode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMODE() {
            return settlemode;
        }

        /**
         * Define el valor de la propiedad settlemode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMODE(String value) {
            this.settlemode = value;
        }

    }

}
