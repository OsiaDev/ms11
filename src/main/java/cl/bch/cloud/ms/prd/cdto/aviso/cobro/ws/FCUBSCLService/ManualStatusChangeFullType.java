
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
 * <p>Clase Java para ManualStatusChange-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ManualStatusChange-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CURRSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="NEWSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AUTH_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER_DTE_STAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER_DT_STAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Clvws-Account-Stch-Charges" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CLG_PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="END_POINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARD_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGE_COMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOAN_CCY_EQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLE_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLE_PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_ACC_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_ACC_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLG_BANK_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLG_BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PC_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Event-Userdef" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_NUMBER_19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Dat" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ManualStatusChange-Full-Type", propOrder = {
    "accountnumber",
    "brn",
    "esn",
    "effdt",
    "currstat",
    "newstat",
    "authstat",
    "makerid",
    "makerdtestamp",
    "checkerid",
    "checkerdtstamp",
    "txnstat",
    "clvwsAccountStchCharges",
    "clvwsAccountEventUserdef",
    "clvwsAccountUdfChar",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfDat"
})
public class ManualStatusChangeFullType {

    @XmlElement(name = "ACCOUNT_NUMBER", required = true)
    protected String accountnumber;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "EFFDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdt;
    @XmlElement(name = "CURRSTAT", required = true)
    protected String currstat;
    @XmlElement(name = "NEWSTAT", required = true)
    protected String newstat;
    @XmlElement(name = "AUTH_STAT")
    protected String authstat;
    @XmlElement(name = "MAKER_ID")
    protected String makerid;
    @XmlElement(name = "MAKER_DTE_STAMP")
    protected String makerdtestamp;
    @XmlElement(name = "CHECKER_ID")
    protected String checkerid;
    @XmlElement(name = "CHECKER_DT_STAMP")
    protected String checkerdtstamp;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "Clvws-Account-Stch-Charges")
    protected List<ManualStatusChangeFullType.ClvwsAccountStchCharges> clvwsAccountStchCharges;
    @XmlElement(name = "Clvws-Account-Event-Userdef")
    protected ManualStatusChangeFullType.ClvwsAccountEventUserdef clvwsAccountEventUserdef;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<ManualStatusChangeFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<ManualStatusChangeFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Dat")
    protected List<ManualStatusChangeFullType.ClvwsAccountUdfDat> clvwsAccountUdfDat;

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
     * Obtiene el valor de la propiedad effdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDT() {
        return effdt;
    }

    /**
     * Define el valor de la propiedad effdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDT(XMLGregorianCalendar value) {
        this.effdt = value;
    }

    /**
     * Obtiene el valor de la propiedad currstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRSTAT() {
        return currstat;
    }

    /**
     * Define el valor de la propiedad currstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRSTAT(String value) {
        this.currstat = value;
    }

    /**
     * Obtiene el valor de la propiedad newstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNEWSTAT() {
        return newstat;
    }

    /**
     * Define el valor de la propiedad newstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNEWSTAT(String value) {
        this.newstat = value;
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
     * Obtiene el valor de la propiedad makerdtestamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDTESTAMP() {
        return makerdtestamp;
    }

    /**
     * Define el valor de la propiedad makerdtestamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDTESTAMP(String value) {
        this.makerdtestamp = value;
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
     * Gets the value of the clvwsAccountStchCharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountStchCharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountStchCharges().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ManualStatusChangeFullType.ClvwsAccountStchCharges }
     * 
     * 
     * @return
     *     The value of the clvwsAccountStchCharges property.
     */
    public List<ManualStatusChangeFullType.ClvwsAccountStchCharges> getClvwsAccountStchCharges() {
        if (clvwsAccountStchCharges == null) {
            clvwsAccountStchCharges = new ArrayList<>();
        }
        return this.clvwsAccountStchCharges;
    }

    /**
     * Obtiene el valor de la propiedad clvwsAccountEventUserdef.
     * 
     * @return
     *     possible object is
     *     {@link ManualStatusChangeFullType.ClvwsAccountEventUserdef }
     *     
     */
    public ManualStatusChangeFullType.ClvwsAccountEventUserdef getClvwsAccountEventUserdef() {
        return clvwsAccountEventUserdef;
    }

    /**
     * Define el valor de la propiedad clvwsAccountEventUserdef.
     * 
     * @param value
     *     allowed object is
     *     {@link ManualStatusChangeFullType.ClvwsAccountEventUserdef }
     *     
     */
    public void setClvwsAccountEventUserdef(ManualStatusChangeFullType.ClvwsAccountEventUserdef value) {
        this.clvwsAccountEventUserdef = value;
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
     * {@link ManualStatusChangeFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<ManualStatusChangeFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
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
     * {@link ManualStatusChangeFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<ManualStatusChangeFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Gets the value of the clvwsAccountUdfDat property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfDat property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfDat().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ManualStatusChangeFullType.ClvwsAccountUdfDat }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDat property.
     */
    public List<ManualStatusChangeFullType.ClvwsAccountUdfDat> getClvwsAccountUdfDat() {
        if (clvwsAccountUdfDat == null) {
            clvwsAccountUdfDat = new ArrayList<>();
        }
        return this.clvwsAccountUdfDat;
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
     *         <element name="FIELD_NUMBER_19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "fieldnumber19",
        "fieldnumber20",
        "fielddate1",
        "fielddate2",
        "fielddate3",
        "fielddate4",
        "fielddate5",
        "fielddate6",
        "fielddate7",
        "fielddate8",
        "fielddate9",
        "fielddate10",
        "fieldchar1",
        "fieldchar2",
        "fieldchar3",
        "fieldchar4",
        "fieldchar5",
        "fieldchar6",
        "fieldchar7",
        "fieldchar8",
        "fieldchar9",
        "fieldchar10",
        "fieldchar11",
        "fieldchar12",
        "fieldchar13",
        "fieldchar14",
        "fieldchar15",
        "fieldchar16",
        "fieldchar17",
        "fieldchar18",
        "fieldchar19",
        "fieldchar20",
        "fieldnumber1",
        "fieldnumber2",
        "fieldnumber3",
        "fieldnumber4",
        "fieldnumber5",
        "fieldnumber6",
        "fieldnumber7",
        "fieldnumber8",
        "fieldnumber9",
        "fieldnumber10",
        "fieldnumber11",
        "fieldnumber12",
        "fieldnumber13",
        "fieldnumber14",
        "fieldnumber15",
        "fieldnumber16",
        "fieldnumber17",
        "fieldnumber18"
    })
    public static class ClvwsAccountEventUserdef {

        @XmlElement(name = "FIELD_NUMBER_19")
        protected BigDecimal fieldnumber19;
        @XmlElement(name = "FIELD_NUMBER_20")
        protected BigDecimal fieldnumber20;
        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "FIELD_DATE_2")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate2;
        @XmlElement(name = "FIELD_DATE_3")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate3;
        @XmlElement(name = "FIELD_DATE_4")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate4;
        @XmlElement(name = "FIELD_DATE_5")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate5;
        @XmlElement(name = "FIELD_DATE_6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate6;
        @XmlElement(name = "FIELD_DATE_7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate7;
        @XmlElement(name = "FIELD_DATE_8")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate8;
        @XmlElement(name = "FIELD_DATE_9")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate9;
        @XmlElement(name = "FIELD_DATE_10")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate10;
        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "FIELD_CHAR_2")
        protected String fieldchar2;
        @XmlElement(name = "FIELD_CHAR_3")
        protected String fieldchar3;
        @XmlElement(name = "FIELD_CHAR_4")
        protected String fieldchar4;
        @XmlElement(name = "FIELD_CHAR_5")
        protected String fieldchar5;
        @XmlElement(name = "FIELD_CHAR_6")
        protected String fieldchar6;
        @XmlElement(name = "FIELD_CHAR_7")
        protected String fieldchar7;
        @XmlElement(name = "FIELD_CHAR_8")
        protected String fieldchar8;
        @XmlElement(name = "FIELD_CHAR_9")
        protected String fieldchar9;
        @XmlElement(name = "FIELD_CHAR_10")
        protected String fieldchar10;
        @XmlElement(name = "FIELD_CHAR_11")
        protected String fieldchar11;
        @XmlElement(name = "FIELD_CHAR_12")
        protected String fieldchar12;
        @XmlElement(name = "FIELD_CHAR_13")
        protected String fieldchar13;
        @XmlElement(name = "FIELD_CHAR_14")
        protected String fieldchar14;
        @XmlElement(name = "FIELD_CHAR_15")
        protected String fieldchar15;
        @XmlElement(name = "FIELD_CHAR_16")
        protected String fieldchar16;
        @XmlElement(name = "FIELD_CHAR_17")
        protected String fieldchar17;
        @XmlElement(name = "FIELD_CHAR_18")
        protected String fieldchar18;
        @XmlElement(name = "FIELD_CHAR_19")
        protected String fieldchar19;
        @XmlElement(name = "FIELD_CHAR_20")
        protected String fieldchar20;
        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "FIELD_NUMBER_2")
        protected BigDecimal fieldnumber2;
        @XmlElement(name = "FIELD_NUMBER_3")
        protected BigDecimal fieldnumber3;
        @XmlElement(name = "FIELD_NUMBER_4")
        protected BigDecimal fieldnumber4;
        @XmlElement(name = "FIELD_NUMBER_5")
        protected BigDecimal fieldnumber5;
        @XmlElement(name = "FIELD_NUMBER_6")
        protected BigDecimal fieldnumber6;
        @XmlElement(name = "FIELD_NUMBER_7")
        protected BigDecimal fieldnumber7;
        @XmlElement(name = "FIELD_NUMBER_8")
        protected BigDecimal fieldnumber8;
        @XmlElement(name = "FIELD_NUMBER_9")
        protected BigDecimal fieldnumber9;
        @XmlElement(name = "FIELD_NUMBER_10")
        protected BigDecimal fieldnumber10;
        @XmlElement(name = "FIELD_NUMBER_11")
        protected BigDecimal fieldnumber11;
        @XmlElement(name = "FIELD_NUMBER_12")
        protected BigDecimal fieldnumber12;
        @XmlElement(name = "FIELD_NUMBER_13")
        protected BigDecimal fieldnumber13;
        @XmlElement(name = "FIELD_NUMBER_14")
        protected BigDecimal fieldnumber14;
        @XmlElement(name = "FIELD_NUMBER_15")
        protected BigDecimal fieldnumber15;
        @XmlElement(name = "FIELD_NUMBER_16")
        protected BigDecimal fieldnumber16;
        @XmlElement(name = "FIELD_NUMBER_17")
        protected BigDecimal fieldnumber17;
        @XmlElement(name = "FIELD_NUMBER_18")
        protected BigDecimal fieldnumber18;

        /**
         * Obtiene el valor de la propiedad fieldnumber19.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER19() {
            return fieldnumber19;
        }

        /**
         * Define el valor de la propiedad fieldnumber19.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER19(BigDecimal value) {
            this.fieldnumber19 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber20.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER20() {
            return fieldnumber20;
        }

        /**
         * Define el valor de la propiedad fieldnumber20.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER20(BigDecimal value) {
            this.fieldnumber20 = value;
        }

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
         * Obtiene el valor de la propiedad fielddate2.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE2() {
            return fielddate2;
        }

        /**
         * Define el valor de la propiedad fielddate2.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE2(XMLGregorianCalendar value) {
            this.fielddate2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate3.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE3() {
            return fielddate3;
        }

        /**
         * Define el valor de la propiedad fielddate3.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE3(XMLGregorianCalendar value) {
            this.fielddate3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate4.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE4() {
            return fielddate4;
        }

        /**
         * Define el valor de la propiedad fielddate4.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE4(XMLGregorianCalendar value) {
            this.fielddate4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate5.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE5() {
            return fielddate5;
        }

        /**
         * Define el valor de la propiedad fielddate5.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE5(XMLGregorianCalendar value) {
            this.fielddate5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate6.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE6() {
            return fielddate6;
        }

        /**
         * Define el valor de la propiedad fielddate6.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE6(XMLGregorianCalendar value) {
            this.fielddate6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate7.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE7() {
            return fielddate7;
        }

        /**
         * Define el valor de la propiedad fielddate7.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE7(XMLGregorianCalendar value) {
            this.fielddate7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate8.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE8() {
            return fielddate8;
        }

        /**
         * Define el valor de la propiedad fielddate8.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE8(XMLGregorianCalendar value) {
            this.fielddate8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate9.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE9() {
            return fielddate9;
        }

        /**
         * Define el valor de la propiedad fielddate9.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE9(XMLGregorianCalendar value) {
            this.fielddate9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate10.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE10() {
            return fielddate10;
        }

        /**
         * Define el valor de la propiedad fielddate10.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE10(XMLGregorianCalendar value) {
            this.fielddate10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR1() {
            return fieldchar1;
        }

        /**
         * Define el valor de la propiedad fieldchar1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR1(String value) {
            this.fieldchar1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR2() {
            return fieldchar2;
        }

        /**
         * Define el valor de la propiedad fieldchar2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR2(String value) {
            this.fieldchar2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR3() {
            return fieldchar3;
        }

        /**
         * Define el valor de la propiedad fieldchar3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR3(String value) {
            this.fieldchar3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR4() {
            return fieldchar4;
        }

        /**
         * Define el valor de la propiedad fieldchar4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR4(String value) {
            this.fieldchar4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR5() {
            return fieldchar5;
        }

        /**
         * Define el valor de la propiedad fieldchar5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR5(String value) {
            this.fieldchar5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR6() {
            return fieldchar6;
        }

        /**
         * Define el valor de la propiedad fieldchar6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR6(String value) {
            this.fieldchar6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR7() {
            return fieldchar7;
        }

        /**
         * Define el valor de la propiedad fieldchar7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR7(String value) {
            this.fieldchar7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR8() {
            return fieldchar8;
        }

        /**
         * Define el valor de la propiedad fieldchar8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR8(String value) {
            this.fieldchar8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR9() {
            return fieldchar9;
        }

        /**
         * Define el valor de la propiedad fieldchar9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR9(String value) {
            this.fieldchar9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR10() {
            return fieldchar10;
        }

        /**
         * Define el valor de la propiedad fieldchar10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR10(String value) {
            this.fieldchar10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR11() {
            return fieldchar11;
        }

        /**
         * Define el valor de la propiedad fieldchar11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR11(String value) {
            this.fieldchar11 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR12() {
            return fieldchar12;
        }

        /**
         * Define el valor de la propiedad fieldchar12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR12(String value) {
            this.fieldchar12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar13.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR13() {
            return fieldchar13;
        }

        /**
         * Define el valor de la propiedad fieldchar13.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR13(String value) {
            this.fieldchar13 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar14.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR14() {
            return fieldchar14;
        }

        /**
         * Define el valor de la propiedad fieldchar14.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR14(String value) {
            this.fieldchar14 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar15.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR15() {
            return fieldchar15;
        }

        /**
         * Define el valor de la propiedad fieldchar15.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR15(String value) {
            this.fieldchar15 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar16.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR16() {
            return fieldchar16;
        }

        /**
         * Define el valor de la propiedad fieldchar16.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR16(String value) {
            this.fieldchar16 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar17.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR17() {
            return fieldchar17;
        }

        /**
         * Define el valor de la propiedad fieldchar17.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR17(String value) {
            this.fieldchar17 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar18.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR18() {
            return fieldchar18;
        }

        /**
         * Define el valor de la propiedad fieldchar18.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR18(String value) {
            this.fieldchar18 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar19.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR19() {
            return fieldchar19;
        }

        /**
         * Define el valor de la propiedad fieldchar19.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR19(String value) {
            this.fieldchar19 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar20.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR20() {
            return fieldchar20;
        }

        /**
         * Define el valor de la propiedad fieldchar20.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR20(String value) {
            this.fieldchar20 = value;
        }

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
         * Obtiene el valor de la propiedad fieldnumber2.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER2() {
            return fieldnumber2;
        }

        /**
         * Define el valor de la propiedad fieldnumber2.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER2(BigDecimal value) {
            this.fieldnumber2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber3.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER3() {
            return fieldnumber3;
        }

        /**
         * Define el valor de la propiedad fieldnumber3.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER3(BigDecimal value) {
            this.fieldnumber3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber4.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER4() {
            return fieldnumber4;
        }

        /**
         * Define el valor de la propiedad fieldnumber4.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER4(BigDecimal value) {
            this.fieldnumber4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber5.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER5() {
            return fieldnumber5;
        }

        /**
         * Define el valor de la propiedad fieldnumber5.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER5(BigDecimal value) {
            this.fieldnumber5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber6.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER6() {
            return fieldnumber6;
        }

        /**
         * Define el valor de la propiedad fieldnumber6.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER6(BigDecimal value) {
            this.fieldnumber6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber7.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER7() {
            return fieldnumber7;
        }

        /**
         * Define el valor de la propiedad fieldnumber7.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER7(BigDecimal value) {
            this.fieldnumber7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber8.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER8() {
            return fieldnumber8;
        }

        /**
         * Define el valor de la propiedad fieldnumber8.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER8(BigDecimal value) {
            this.fieldnumber8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber9.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER9() {
            return fieldnumber9;
        }

        /**
         * Define el valor de la propiedad fieldnumber9.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER9(BigDecimal value) {
            this.fieldnumber9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber10.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER10() {
            return fieldnumber10;
        }

        /**
         * Define el valor de la propiedad fieldnumber10.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER10(BigDecimal value) {
            this.fieldnumber10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber11.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER11() {
            return fieldnumber11;
        }

        /**
         * Define el valor de la propiedad fieldnumber11.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER11(BigDecimal value) {
            this.fieldnumber11 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber12.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER12() {
            return fieldnumber12;
        }

        /**
         * Define el valor de la propiedad fieldnumber12.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER12(BigDecimal value) {
            this.fieldnumber12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber13.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER13() {
            return fieldnumber13;
        }

        /**
         * Define el valor de la propiedad fieldnumber13.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER13(BigDecimal value) {
            this.fieldnumber13 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber14.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER14() {
            return fieldnumber14;
        }

        /**
         * Define el valor de la propiedad fieldnumber14.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER14(BigDecimal value) {
            this.fieldnumber14 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber15.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER15() {
            return fieldnumber15;
        }

        /**
         * Define el valor de la propiedad fieldnumber15.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER15(BigDecimal value) {
            this.fieldnumber15 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber16.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER16() {
            return fieldnumber16;
        }

        /**
         * Define el valor de la propiedad fieldnumber16.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER16(BigDecimal value) {
            this.fieldnumber16 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber17.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER17() {
            return fieldnumber17;
        }

        /**
         * Define el valor de la propiedad fieldnumber17.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER17(BigDecimal value) {
            this.fieldnumber17 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber18.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER18() {
            return fieldnumber18;
        }

        /**
         * Define el valor de la propiedad fieldnumber18.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER18(BigDecimal value) {
            this.fieldnumber18 = value;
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
     *         <element name="CLG_PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="END_POINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARD_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGE_COMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCH_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOAN_CCY_EQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLE_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLE_PROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_ACC_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_ACC_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLG_BANK_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLG_BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PC_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "clgprodcode",
        "endpoint",
        "routingno",
        "cardno",
        "sectorcode",
        "chargecompname",
        "settlemode",
        "settleccy",
        "settleamount",
        "exchrate",
        "loanccyequiv",
        "settlebrn",
        "settleacc",
        "settleprod",
        "instrumentno",
        "extaccname",
        "extaccnumber",
        "clgbankcode",
        "clgbranchcode",
        "pccategory",
        "settlementseqnum"
    })
    public static class ClvwsAccountStchCharges {

        @XmlElement(name = "CLG_PROD_CODE")
        protected String clgprodcode;
        @XmlElement(name = "END_POINT")
        protected String endpoint;
        @XmlElement(name = "ROUTING_NO")
        protected String routingno;
        @XmlElement(name = "CARD_NO")
        protected String cardno;
        @XmlElement(name = "SECTOR_CODE")
        protected String sectorcode;
        @XmlElement(name = "CHARGE_COMP_NAME")
        protected String chargecompname;
        @XmlElement(name = "SETTLE_MODE")
        protected String settlemode;
        @XmlElement(name = "SETTLE_CCY")
        protected String settleccy;
        @XmlElement(name = "SETTLE_AMOUNT")
        protected BigDecimal settleamount;
        @XmlElement(name = "EXCH_RATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "LOAN_CCY_EQUIV")
        protected BigDecimal loanccyequiv;
        @XmlElement(name = "SETTLE_BRN")
        protected String settlebrn;
        @XmlElement(name = "SETTLE_ACC")
        protected String settleacc;
        @XmlElement(name = "SETTLE_PROD")
        protected String settleprod;
        @XmlElement(name = "INSTRUMENT_NO")
        protected String instrumentno;
        @XmlElement(name = "EXT_ACC_NAME")
        protected String extaccname;
        @XmlElement(name = "EXT_ACC_NUMBER")
        protected String extaccnumber;
        @XmlElement(name = "CLG_BANK_CODE")
        protected String clgbankcode;
        @XmlElement(name = "CLG_BRANCH_CODE")
        protected String clgbranchcode;
        @XmlElement(name = "PC_CATEGORY")
        protected String pccategory;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;

        /**
         * Obtiene el valor de la propiedad clgprodcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCODE() {
            return clgprodcode;
        }

        /**
         * Define el valor de la propiedad clgprodcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCODE(String value) {
            this.clgprodcode = value;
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
         * Obtiene el valor de la propiedad chargecompname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGECOMPNAME() {
            return chargecompname;
        }

        /**
         * Define el valor de la propiedad chargecompname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGECOMPNAME(String value) {
            this.chargecompname = value;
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
         * Obtiene el valor de la propiedad extaccname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNAME() {
            return extaccname;
        }

        /**
         * Define el valor de la propiedad extaccname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNAME(String value) {
            this.extaccname = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNUMBER() {
            return extaccnumber;
        }

        /**
         * Define el valor de la propiedad extaccnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNUMBER(String value) {
            this.extaccnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbankcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBANKCODE() {
            return clgbankcode;
        }

        /**
         * Define el valor de la propiedad clgbankcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBANKCODE(String value) {
            this.clgbankcode = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbranchcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRANCHCODE() {
            return clgbranchcode;
        }

        /**
         * Define el valor de la propiedad clgbranchcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRANCHCODE(String value) {
            this.clgbranchcode = value;
        }

        /**
         * Obtiene el valor de la propiedad pccategory.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATEGORY() {
            return pccategory;
        }

        /**
         * Define el valor de la propiedad pccategory.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATEGORY(String value) {
            this.pccategory = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigDecimal value) {
            this.settlementseqnum = value;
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
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;
        @XmlElement(name = "FLDNAME")
        protected String fldname;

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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname"
    })
    public static class ClvwsAccountUdfDat {

        @XmlElement(name = "FIELD_VALUE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fieldvalue;
        @XmlElement(name = "FLDNAME")
        protected String fldname;

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDVALUE(XMLGregorianCalendar value) {
            this.fieldvalue = value;
        }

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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_VALUE")
        protected BigDecimal fieldvalue;
        @XmlElement(name = "FLDNAME")
        protected String fldname;

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDVALUE(BigDecimal value) {
            this.fieldvalue = value;
        }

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

    }

}
