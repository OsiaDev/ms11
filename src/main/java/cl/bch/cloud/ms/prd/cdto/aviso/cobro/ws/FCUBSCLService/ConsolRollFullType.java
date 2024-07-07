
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
 * <p>Clase Java para ConsolRoll-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ConsolRoll-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONSOL_TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ROLLOVER_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ROLL_ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MIS_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDF_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SCHEDULE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="HOLIDAY_PREF_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Clvws-Roll-Ude-Eff-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Roll-Ude-Values" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="UDE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDE_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Roll-Consol-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVER_AMT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRIVER_CONTRACT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Clvws-Roll-Consol-Sttl-Dtl" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Sch-Basis" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NO_OF_INSTALLMENTS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INST_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EMI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnMIS-Full-Type" minOccurs="0"/>
 *         <element name="Clvws-Account-Udf-Char" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LBL_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ConsolRoll-Full-Type", propOrder = {
    "consoltxnrefno",
    "branchcode",
    "customerid",
    "currency",
    "productcode",
    "rolloveramt",
    "valuedate",
    "rollaccno",
    "udebasis",
    "misbasis",
    "udfbasis",
    "settlebasis",
    "schedulebasis",
    "maturitydate",
    "settlementseqnum",
    "holidayprefbasis",
    "clvwsRollUdeEffDate",
    "clvwsRollUdeValues",
    "clvwsRollConsolDetail",
    "clvwsAccountUdfDat",
    "clvwsAccountUdfNum",
    "clvwsRollConsolSttlDtl",
    "auditLog",
    "schBasis",
    "misdetails",
    "clvwsAccountUdfChar"
})
public class ConsolRollFullType {

    @XmlElement(name = "CONSOL_TXN_REF_NO")
    protected String consoltxnrefno;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "CUSTOMER_ID", required = true)
    protected String customerid;
    @XmlElement(name = "CURRENCY", required = true)
    protected String currency;
    @XmlElement(name = "PRODUCT_CODE", required = true)
    protected String productcode;
    @XmlElement(name = "ROLLOVER_AMT")
    protected BigDecimal rolloveramt;
    @XmlElement(name = "VALUE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valuedate;
    @XmlElement(name = "ROLL_ACC_NO")
    protected String rollaccno;
    @XmlElement(name = "UDE_BASIS")
    protected String udebasis;
    @XmlElement(name = "MIS_BASIS")
    protected String misbasis;
    @XmlElement(name = "UDF_BASIS")
    protected String udfbasis;
    @XmlElement(name = "SETTLE_BASIS")
    protected String settlebasis;
    @XmlElement(name = "SCHEDULE_BASIS")
    protected String schedulebasis;
    @XmlElement(name = "MATURITY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar maturitydate;
    @XmlElement(name = "SETTLEMENT_SEQ_NUM")
    protected BigDecimal settlementseqnum;
    @XmlElement(name = "HOLIDAY_PREF_BASIS")
    protected String holidayprefbasis;
    @XmlElement(name = "Clvws-Roll-Ude-Eff-Date")
    protected List<ConsolRollFullType.ClvwsRollUdeEffDate> clvwsRollUdeEffDate;
    @XmlElement(name = "Clvws-Roll-Ude-Values")
    protected List<ConsolRollFullType.ClvwsRollUdeValues> clvwsRollUdeValues;
    @XmlElement(name = "Clvws-Roll-Consol-Detail")
    protected List<ConsolRollFullType.ClvwsRollConsolDetail> clvwsRollConsolDetail;
    @XmlElement(name = "Clvws-Account-Udf-Dat")
    protected List<ConsolRollFullType.ClvwsAccountUdfDat> clvwsAccountUdfDat;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<ConsolRollFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Roll-Consol-Sttl-Dtl")
    protected ConsolRollFullType.ClvwsRollConsolSttlDtl clvwsRollConsolSttlDtl;
    @XmlElement(name = "Audit-Log")
    protected ConsolRollFullType.AuditLog auditLog;
    @XmlElement(name = "Sch-Basis")
    protected ConsolRollFullType.SchBasis schBasis;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<ConsolRollFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;

    /**
     * Obtiene el valor de la propiedad consoltxnrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONSOLTXNREFNO() {
        return consoltxnrefno;
    }

    /**
     * Define el valor de la propiedad consoltxnrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONSOLTXNREFNO(String value) {
        this.consoltxnrefno = value;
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
     * Obtiene el valor de la propiedad currency.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRENCY() {
        return currency;
    }

    /**
     * Define el valor de la propiedad currency.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRENCY(String value) {
        this.currency = value;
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
     * Obtiene el valor de la propiedad rolloveramt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getROLLOVERAMT() {
        return rolloveramt;
    }

    /**
     * Define el valor de la propiedad rolloveramt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setROLLOVERAMT(BigDecimal value) {
        this.rolloveramt = value;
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
     * Obtiene el valor de la propiedad rollaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLACCNO() {
        return rollaccno;
    }

    /**
     * Define el valor de la propiedad rollaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLACCNO(String value) {
        this.rollaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad udebasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEBASIS() {
        return udebasis;
    }

    /**
     * Define el valor de la propiedad udebasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEBASIS(String value) {
        this.udebasis = value;
    }

    /**
     * Obtiene el valor de la propiedad misbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMISBASIS() {
        return misbasis;
    }

    /**
     * Define el valor de la propiedad misbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMISBASIS(String value) {
        this.misbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad udfbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDFBASIS() {
        return udfbasis;
    }

    /**
     * Define el valor de la propiedad udfbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDFBASIS(String value) {
        this.udfbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad settlebasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLEBASIS() {
        return settlebasis;
    }

    /**
     * Define el valor de la propiedad settlebasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLEBASIS(String value) {
        this.settlebasis = value;
    }

    /**
     * Obtiene el valor de la propiedad schedulebasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHEDULEBASIS() {
        return schedulebasis;
    }

    /**
     * Define el valor de la propiedad schedulebasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHEDULEBASIS(String value) {
        this.schedulebasis = value;
    }

    /**
     * Obtiene el valor de la propiedad maturitydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMATURITYDATE() {
        return maturitydate;
    }

    /**
     * Define el valor de la propiedad maturitydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMATURITYDATE(XMLGregorianCalendar value) {
        this.maturitydate = value;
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

    /**
     * Obtiene el valor de la propiedad holidayprefbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLIDAYPREFBASIS() {
        return holidayprefbasis;
    }

    /**
     * Define el valor de la propiedad holidayprefbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLIDAYPREFBASIS(String value) {
        this.holidayprefbasis = value;
    }

    /**
     * Gets the value of the clvwsRollUdeEffDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsRollUdeEffDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollUdeEffDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsRollUdeEffDate }
     * 
     * 
     * @return
     *     The value of the clvwsRollUdeEffDate property.
     */
    public List<ConsolRollFullType.ClvwsRollUdeEffDate> getClvwsRollUdeEffDate() {
        if (clvwsRollUdeEffDate == null) {
            clvwsRollUdeEffDate = new ArrayList<>();
        }
        return this.clvwsRollUdeEffDate;
    }

    /**
     * Gets the value of the clvwsRollUdeValues property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsRollUdeValues property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollUdeValues().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsRollUdeValues }
     * 
     * 
     * @return
     *     The value of the clvwsRollUdeValues property.
     */
    public List<ConsolRollFullType.ClvwsRollUdeValues> getClvwsRollUdeValues() {
        if (clvwsRollUdeValues == null) {
            clvwsRollUdeValues = new ArrayList<>();
        }
        return this.clvwsRollUdeValues;
    }

    /**
     * Gets the value of the clvwsRollConsolDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsRollConsolDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsRollConsolDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConsolRollFullType.ClvwsRollConsolDetail }
     * 
     * 
     * @return
     *     The value of the clvwsRollConsolDetail property.
     */
    public List<ConsolRollFullType.ClvwsRollConsolDetail> getClvwsRollConsolDetail() {
        if (clvwsRollConsolDetail == null) {
            clvwsRollConsolDetail = new ArrayList<>();
        }
        return this.clvwsRollConsolDetail;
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
     * {@link ConsolRollFullType.ClvwsAccountUdfDat }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDat property.
     */
    public List<ConsolRollFullType.ClvwsAccountUdfDat> getClvwsAccountUdfDat() {
        if (clvwsAccountUdfDat == null) {
            clvwsAccountUdfDat = new ArrayList<>();
        }
        return this.clvwsAccountUdfDat;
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
     * {@link ConsolRollFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<ConsolRollFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Obtiene el valor de la propiedad clvwsRollConsolSttlDtl.
     * 
     * @return
     *     possible object is
     *     {@link ConsolRollFullType.ClvwsRollConsolSttlDtl }
     *     
     */
    public ConsolRollFullType.ClvwsRollConsolSttlDtl getClvwsRollConsolSttlDtl() {
        return clvwsRollConsolSttlDtl;
    }

    /**
     * Define el valor de la propiedad clvwsRollConsolSttlDtl.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolRollFullType.ClvwsRollConsolSttlDtl }
     *     
     */
    public void setClvwsRollConsolSttlDtl(ConsolRollFullType.ClvwsRollConsolSttlDtl value) {
        this.clvwsRollConsolSttlDtl = value;
    }

    /**
     * Obtiene el valor de la propiedad auditLog.
     * 
     * @return
     *     possible object is
     *     {@link ConsolRollFullType.AuditLog }
     *     
     */
    public ConsolRollFullType.AuditLog getAuditLog() {
        return auditLog;
    }

    /**
     * Define el valor de la propiedad auditLog.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolRollFullType.AuditLog }
     *     
     */
    public void setAuditLog(ConsolRollFullType.AuditLog value) {
        this.auditLog = value;
    }

    /**
     * Obtiene el valor de la propiedad schBasis.
     * 
     * @return
     *     possible object is
     *     {@link ConsolRollFullType.SchBasis }
     *     
     */
    public ConsolRollFullType.SchBasis getSchBasis() {
        return schBasis;
    }

    /**
     * Define el valor de la propiedad schBasis.
     * 
     * @param value
     *     allowed object is
     *     {@link ConsolRollFullType.SchBasis }
     *     
     */
    public void setSchBasis(ConsolRollFullType.SchBasis value) {
        this.schBasis = value;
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
     * {@link ConsolRollFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<ConsolRollFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<>();
        }
        return this.clvwsAccountUdfChar;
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
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "authstat",
        "txnstat"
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
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "TXNSTAT")
        protected String txnstat;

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
     *         <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LBL_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fieldchar1",
        "lblfieldchar"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "LBL_FIELD_CHAR")
        protected String lblfieldchar;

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
         * Obtiene el valor de la propiedad lblfieldchar.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDCHAR() {
            return lblfieldchar;
        }

        /**
         * Define el valor de la propiedad lblfieldchar.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDCHAR(String value) {
            this.lblfieldchar = value;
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
    public static class ClvwsAccountUdfDat {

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
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVER_AMT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRIVER_CONTRACT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "accountnumber",
        "rolloveramttype",
        "drivercontract",
        "prodcode"
    })
    public static class ClvwsRollConsolDetail {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "ROLLOVER_AMT_TYPE")
        protected String rolloveramttype;
        @XmlElement(name = "DRIVER_CONTRACT")
        protected String drivercontract;
        @XmlElement(name = "PROD_CODE")
        protected String prodcode;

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
         * Obtiene el valor de la propiedad rolloveramttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVERAMTTYPE() {
            return rolloveramttype;
        }

        /**
         * Define el valor de la propiedad rolloveramttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVERAMTTYPE(String value) {
            this.rolloveramttype = value;
        }

        /**
         * Obtiene el valor de la propiedad drivercontract.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRIVERCONTRACT() {
            return drivercontract;
        }

        /**
         * Define el valor de la propiedad drivercontract.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRIVERCONTRACT(String value) {
            this.drivercontract = value;
        }

        /**
         * Obtiene el valor de la propiedad prodcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODCODE() {
            return prodcode;
        }

        /**
         * Define el valor de la propiedad prodcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODCODE(String value) {
            this.prodcode = value;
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
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "account",
        "transfertype",
        "coverrequired",
        "ourcorrespondent",
        "receiver",
        "intreiminst1",
        "intreiminst2",
        "intreiminst3",
        "intreiminst4",
        "rcvrcorresp1",
        "rcvrcorresp2",
        "rcvrcorresp3",
        "rcvrcorresp4",
        "accwithinstn1",
        "accwithinstn2",
        "accwithinstn3",
        "accwithinstn4",
        "paymentdetails1",
        "paymentdetails2",
        "paymentdetails3",
        "paymentdetails4",
        "sndrtorcvrinfo1",
        "sndrtorcvrinfo2",
        "sndrtorcvrinfo3",
        "sndrtorcvrinfo4",
        "sndrtorcvrinfo5",
        "sndrtorcvrinfo6",
        "orderinginstitution1",
        "orderinginstitution2",
        "orderinginstitution3",
        "orderinginstitution4",
        "orderingcustomer1",
        "orderingcustomer2",
        "orderingcustomer3",
        "orderingcustomer4",
        "benefinstitution1",
        "benefinstitution2",
        "benefinstitution3",
        "benefinstitution4",
        "ultbeneficiary1",
        "ultbeneficiary2",
        "ultbeneficiary3",
        "ultbeneficiary4",
        "accwithinstn5",
        "benefinstitution5",
        "intermediary5",
        "intreiminst5",
        "orderingcustomer5",
        "orderinginstitution5",
        "rcvrcorresp5",
        "ultbeneficiary5",
        "benefinst1FORCOVER",
        "benefinst2FORCOVER",
        "benefinst3FORCOVER",
        "benefinst4FORCOVER",
        "benefinst5FORCOVER",
        "chargesdetails",
        "intermediary4",
        "intermediary1",
        "intermediary3",
        "intermediary2",
        "regrep1",
        "regrep2",
        "regrep3"
    })
    public static class ClvwsRollConsolSttlDtl {

        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "TRANSFER_TYPE")
        protected String transfertype;
        @XmlElement(name = "COVER_REQUIRED")
        protected String coverrequired;
        @XmlElement(name = "OUR_CORRESPONDENT")
        protected String ourcorrespondent;
        @XmlElement(name = "RECEIVER")
        protected String receiver;
        @XmlElement(name = "INT_REIM_INST1")
        protected String intreiminst1;
        @XmlElement(name = "INT_REIM_INST2")
        protected String intreiminst2;
        @XmlElement(name = "INT_REIM_INST3")
        protected String intreiminst3;
        @XmlElement(name = "INT_REIM_INST4")
        protected String intreiminst4;
        @XmlElement(name = "RCVR_CORRESP1")
        protected String rcvrcorresp1;
        @XmlElement(name = "RCVR_CORRESP2")
        protected String rcvrcorresp2;
        @XmlElement(name = "RCVR_CORRESP3")
        protected String rcvrcorresp3;
        @XmlElement(name = "RCVR_CORRESP4")
        protected String rcvrcorresp4;
        @XmlElement(name = "ACC_WITH_INSTN1")
        protected String accwithinstn1;
        @XmlElement(name = "ACC_WITH_INSTN2")
        protected String accwithinstn2;
        @XmlElement(name = "ACC_WITH_INSTN3")
        protected String accwithinstn3;
        @XmlElement(name = "ACC_WITH_INSTN4")
        protected String accwithinstn4;
        @XmlElement(name = "PAYMENT_DETAILS1")
        protected String paymentdetails1;
        @XmlElement(name = "PAYMENT_DETAILS2")
        protected String paymentdetails2;
        @XmlElement(name = "PAYMENT_DETAILS3")
        protected String paymentdetails3;
        @XmlElement(name = "PAYMENT_DETAILS4")
        protected String paymentdetails4;
        @XmlElement(name = "SNDR_TO_RCVR_INFO1")
        protected String sndrtorcvrinfo1;
        @XmlElement(name = "SNDR_TO_RCVR_INFO2")
        protected String sndrtorcvrinfo2;
        @XmlElement(name = "SNDR_TO_RCVR_INFO3")
        protected String sndrtorcvrinfo3;
        @XmlElement(name = "SNDR_TO_RCVR_INFO4")
        protected String sndrtorcvrinfo4;
        @XmlElement(name = "SNDR_TO_RCVR_INFO5")
        protected String sndrtorcvrinfo5;
        @XmlElement(name = "SNDR_TO_RCVR_INFO6")
        protected String sndrtorcvrinfo6;
        @XmlElement(name = "ORDERING_INSTITUTION1")
        protected String orderinginstitution1;
        @XmlElement(name = "ORDERING_INSTITUTION2")
        protected String orderinginstitution2;
        @XmlElement(name = "ORDERING_INSTITUTION3")
        protected String orderinginstitution3;
        @XmlElement(name = "ORDERING_INSTITUTION4")
        protected String orderinginstitution4;
        @XmlElement(name = "ORDERING_CUSTOMER1")
        protected String orderingcustomer1;
        @XmlElement(name = "ORDERING_CUSTOMER2")
        protected String orderingcustomer2;
        @XmlElement(name = "ORDERING_CUSTOMER3")
        protected String orderingcustomer3;
        @XmlElement(name = "ORDERING_CUSTOMER4")
        protected String orderingcustomer4;
        @XmlElement(name = "BENEF_INSTITUTION1")
        protected String benefinstitution1;
        @XmlElement(name = "BENEF_INSTITUTION2")
        protected String benefinstitution2;
        @XmlElement(name = "BENEF_INSTITUTION3")
        protected String benefinstitution3;
        @XmlElement(name = "BENEF_INSTITUTION4")
        protected String benefinstitution4;
        @XmlElement(name = "ULT_BENEFICIARY1")
        protected String ultbeneficiary1;
        @XmlElement(name = "ULT_BENEFICIARY2")
        protected String ultbeneficiary2;
        @XmlElement(name = "ULT_BENEFICIARY3")
        protected String ultbeneficiary3;
        @XmlElement(name = "ULT_BENEFICIARY4")
        protected String ultbeneficiary4;
        @XmlElement(name = "ACC_WITH_INSTN5")
        protected String accwithinstn5;
        @XmlElement(name = "BENEF_INSTITUTION5")
        protected String benefinstitution5;
        @XmlElement(name = "INTERMEDIARY5")
        protected String intermediary5;
        @XmlElement(name = "INT_REIM_INST5")
        protected String intreiminst5;
        @XmlElement(name = "ORDERING_CUSTOMER5")
        protected String orderingcustomer5;
        @XmlElement(name = "ORDERING_INSTITUTION5")
        protected String orderinginstitution5;
        @XmlElement(name = "RCVR_CORRESP5")
        protected String rcvrcorresp5;
        @XmlElement(name = "ULT_BENEFICIARY5")
        protected String ultbeneficiary5;
        @XmlElement(name = "BENEF_INST1_FOR_COVER")
        protected String benefinst1FORCOVER;
        @XmlElement(name = "BENEF_INST2_FOR_COVER")
        protected String benefinst2FORCOVER;
        @XmlElement(name = "BENEF_INST3_FOR_COVER")
        protected String benefinst3FORCOVER;
        @XmlElement(name = "BENEF_INST4_FOR_COVER")
        protected String benefinst4FORCOVER;
        @XmlElement(name = "BENEF_INST5_FOR_COVER")
        protected String benefinst5FORCOVER;
        @XmlElement(name = "CHARGES_DETAILS")
        protected String chargesdetails;
        @XmlElement(name = "INTERMEDIARY4")
        protected String intermediary4;
        @XmlElement(name = "INTERMEDIARY1")
        protected String intermediary1;
        @XmlElement(name = "INTERMEDIARY3")
        protected String intermediary3;
        @XmlElement(name = "INTERMEDIARY2")
        protected String intermediary2;
        @XmlElement(name = "REGREP1")
        protected String regrep1;
        @XmlElement(name = "REGREP2")
        protected String regrep2;
        @XmlElement(name = "REGREP3")
        protected String regrep3;

        /**
         * Obtiene el valor de la propiedad account.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNT() {
            return account;
        }

        /**
         * Define el valor de la propiedad account.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNT(String value) {
            this.account = value;
        }

        /**
         * Obtiene el valor de la propiedad transfertype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERTYPE() {
            return transfertype;
        }

        /**
         * Define el valor de la propiedad transfertype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERTYPE(String value) {
            this.transfertype = value;
        }

        /**
         * Obtiene el valor de la propiedad coverrequired.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERREQUIRED() {
            return coverrequired;
        }

        /**
         * Define el valor de la propiedad coverrequired.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERREQUIRED(String value) {
            this.coverrequired = value;
        }

        /**
         * Obtiene el valor de la propiedad ourcorrespondent.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOURCORRESPONDENT() {
            return ourcorrespondent;
        }

        /**
         * Define el valor de la propiedad ourcorrespondent.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOURCORRESPONDENT(String value) {
            this.ourcorrespondent = value;
        }

        /**
         * Obtiene el valor de la propiedad receiver.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECEIVER() {
            return receiver;
        }

        /**
         * Define el valor de la propiedad receiver.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECEIVER(String value) {
            this.receiver = value;
        }

        /**
         * Obtiene el valor de la propiedad intreiminst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST1() {
            return intreiminst1;
        }

        /**
         * Define el valor de la propiedad intreiminst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST1(String value) {
            this.intreiminst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intreiminst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST2() {
            return intreiminst2;
        }

        /**
         * Define el valor de la propiedad intreiminst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST2(String value) {
            this.intreiminst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad intreiminst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST3() {
            return intreiminst3;
        }

        /**
         * Define el valor de la propiedad intreiminst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST3(String value) {
            this.intreiminst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intreiminst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST4() {
            return intreiminst4;
        }

        /**
         * Define el valor de la propiedad intreiminst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST4(String value) {
            this.intreiminst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP1() {
            return rcvrcorresp1;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP1(String value) {
            this.rcvrcorresp1 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP2() {
            return rcvrcorresp2;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP2(String value) {
            this.rcvrcorresp2 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP3() {
            return rcvrcorresp3;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP3(String value) {
            this.rcvrcorresp3 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP4() {
            return rcvrcorresp4;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP4(String value) {
            this.rcvrcorresp4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinstn1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN1() {
            return accwithinstn1;
        }

        /**
         * Define el valor de la propiedad accwithinstn1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN1(String value) {
            this.accwithinstn1 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinstn2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN2() {
            return accwithinstn2;
        }

        /**
         * Define el valor de la propiedad accwithinstn2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN2(String value) {
            this.accwithinstn2 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinstn3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN3() {
            return accwithinstn3;
        }

        /**
         * Define el valor de la propiedad accwithinstn3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN3(String value) {
            this.accwithinstn3 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinstn4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN4() {
            return accwithinstn4;
        }

        /**
         * Define el valor de la propiedad accwithinstn4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN4(String value) {
            this.accwithinstn4 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS1() {
            return paymentdetails1;
        }

        /**
         * Define el valor de la propiedad paymentdetails1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS1(String value) {
            this.paymentdetails1 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS2() {
            return paymentdetails2;
        }

        /**
         * Define el valor de la propiedad paymentdetails2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS2(String value) {
            this.paymentdetails2 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS3() {
            return paymentdetails3;
        }

        /**
         * Define el valor de la propiedad paymentdetails3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS3(String value) {
            this.paymentdetails3 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS4() {
            return paymentdetails4;
        }

        /**
         * Define el valor de la propiedad paymentdetails4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS4(String value) {
            this.paymentdetails4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO1() {
            return sndrtorcvrinfo1;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO1(String value) {
            this.sndrtorcvrinfo1 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO2() {
            return sndrtorcvrinfo2;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO2(String value) {
            this.sndrtorcvrinfo2 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO3() {
            return sndrtorcvrinfo3;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO3(String value) {
            this.sndrtorcvrinfo3 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO4() {
            return sndrtorcvrinfo4;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO4(String value) {
            this.sndrtorcvrinfo4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO5() {
            return sndrtorcvrinfo5;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO5(String value) {
            this.sndrtorcvrinfo5 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO6() {
            return sndrtorcvrinfo6;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO6(String value) {
            this.sndrtorcvrinfo6 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderinginstitution1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION1() {
            return orderinginstitution1;
        }

        /**
         * Define el valor de la propiedad orderinginstitution1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION1(String value) {
            this.orderinginstitution1 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderinginstitution2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION2() {
            return orderinginstitution2;
        }

        /**
         * Define el valor de la propiedad orderinginstitution2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION2(String value) {
            this.orderinginstitution2 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderinginstitution3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION3() {
            return orderinginstitution3;
        }

        /**
         * Define el valor de la propiedad orderinginstitution3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION3(String value) {
            this.orderinginstitution3 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderinginstitution4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION4() {
            return orderinginstitution4;
        }

        /**
         * Define el valor de la propiedad orderinginstitution4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION4(String value) {
            this.orderinginstitution4 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderingcustomer1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER1() {
            return orderingcustomer1;
        }

        /**
         * Define el valor de la propiedad orderingcustomer1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER1(String value) {
            this.orderingcustomer1 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderingcustomer2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER2() {
            return orderingcustomer2;
        }

        /**
         * Define el valor de la propiedad orderingcustomer2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER2(String value) {
            this.orderingcustomer2 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderingcustomer3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER3() {
            return orderingcustomer3;
        }

        /**
         * Define el valor de la propiedad orderingcustomer3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER3(String value) {
            this.orderingcustomer3 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderingcustomer4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER4() {
            return orderingcustomer4;
        }

        /**
         * Define el valor de la propiedad orderingcustomer4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER4(String value) {
            this.orderingcustomer4 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinstitution1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION1() {
            return benefinstitution1;
        }

        /**
         * Define el valor de la propiedad benefinstitution1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION1(String value) {
            this.benefinstitution1 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinstitution2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION2() {
            return benefinstitution2;
        }

        /**
         * Define el valor de la propiedad benefinstitution2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION2(String value) {
            this.benefinstitution2 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinstitution3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION3() {
            return benefinstitution3;
        }

        /**
         * Define el valor de la propiedad benefinstitution3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION3(String value) {
            this.benefinstitution3 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinstitution4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION4() {
            return benefinstitution4;
        }

        /**
         * Define el valor de la propiedad benefinstitution4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION4(String value) {
            this.benefinstitution4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbeneficiary1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY1() {
            return ultbeneficiary1;
        }

        /**
         * Define el valor de la propiedad ultbeneficiary1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY1(String value) {
            this.ultbeneficiary1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbeneficiary2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY2() {
            return ultbeneficiary2;
        }

        /**
         * Define el valor de la propiedad ultbeneficiary2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY2(String value) {
            this.ultbeneficiary2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbeneficiary3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY3() {
            return ultbeneficiary3;
        }

        /**
         * Define el valor de la propiedad ultbeneficiary3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY3(String value) {
            this.ultbeneficiary3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbeneficiary4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY4() {
            return ultbeneficiary4;
        }

        /**
         * Define el valor de la propiedad ultbeneficiary4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY4(String value) {
            this.ultbeneficiary4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinstn5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINSTN5() {
            return accwithinstn5;
        }

        /**
         * Define el valor de la propiedad accwithinstn5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINSTN5(String value) {
            this.accwithinstn5 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinstitution5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINSTITUTION5() {
            return benefinstitution5;
        }

        /**
         * Define el valor de la propiedad benefinstitution5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINSTITUTION5(String value) {
            this.benefinstitution5 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY5() {
            return intermediary5;
        }

        /**
         * Define el valor de la propiedad intermediary5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY5(String value) {
            this.intermediary5 = value;
        }

        /**
         * Obtiene el valor de la propiedad intreiminst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTREIMINST5() {
            return intreiminst5;
        }

        /**
         * Define el valor de la propiedad intreiminst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTREIMINST5(String value) {
            this.intreiminst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderingcustomer5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGCUSTOMER5() {
            return orderingcustomer5;
        }

        /**
         * Define el valor de la propiedad orderingcustomer5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGCUSTOMER5(String value) {
            this.orderingcustomer5 = value;
        }

        /**
         * Obtiene el valor de la propiedad orderinginstitution5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDERINGINSTITUTION5() {
            return orderinginstitution5;
        }

        /**
         * Define el valor de la propiedad orderinginstitution5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDERINGINSTITUTION5(String value) {
            this.orderinginstitution5 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP5() {
            return rcvrcorresp5;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP5(String value) {
            this.rcvrcorresp5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbeneficiary5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENEFICIARY5() {
            return ultbeneficiary5;
        }

        /**
         * Define el valor de la propiedad ultbeneficiary5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENEFICIARY5(String value) {
            this.ultbeneficiary5 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinst1FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST1FORCOVER() {
            return benefinst1FORCOVER;
        }

        /**
         * Define el valor de la propiedad benefinst1FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST1FORCOVER(String value) {
            this.benefinst1FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinst2FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST2FORCOVER() {
            return benefinst2FORCOVER;
        }

        /**
         * Define el valor de la propiedad benefinst2FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST2FORCOVER(String value) {
            this.benefinst2FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinst3FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST3FORCOVER() {
            return benefinst3FORCOVER;
        }

        /**
         * Define el valor de la propiedad benefinst3FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST3FORCOVER(String value) {
            this.benefinst3FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinst4FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST4FORCOVER() {
            return benefinst4FORCOVER;
        }

        /**
         * Define el valor de la propiedad benefinst4FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST4FORCOVER(String value) {
            this.benefinst4FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad benefinst5FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFINST5FORCOVER() {
            return benefinst5FORCOVER;
        }

        /**
         * Define el valor de la propiedad benefinst5FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFINST5FORCOVER(String value) {
            this.benefinst5FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad chargesdetails.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARGESDETAILS() {
            return chargesdetails;
        }

        /**
         * Define el valor de la propiedad chargesdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARGESDETAILS(String value) {
            this.chargesdetails = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY4() {
            return intermediary4;
        }

        /**
         * Define el valor de la propiedad intermediary4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY4(String value) {
            this.intermediary4 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY1() {
            return intermediary1;
        }

        /**
         * Define el valor de la propiedad intermediary1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY1(String value) {
            this.intermediary1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY3() {
            return intermediary3;
        }

        /**
         * Define el valor de la propiedad intermediary3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY3(String value) {
            this.intermediary3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY2() {
            return intermediary2;
        }

        /**
         * Define el valor de la propiedad intermediary2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY2(String value) {
            this.intermediary2 = value;
        }

        /**
         * Obtiene el valor de la propiedad regrep1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP1() {
            return regrep1;
        }

        /**
         * Define el valor de la propiedad regrep1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP1(String value) {
            this.regrep1 = value;
        }

        /**
         * Obtiene el valor de la propiedad regrep2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP2() {
            return regrep2;
        }

        /**
         * Define el valor de la propiedad regrep2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP2(String value) {
            this.regrep2 = value;
        }

        /**
         * Obtiene el valor de la propiedad regrep3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP3() {
            return regrep3;
        }

        /**
         * Define el valor de la propiedad regrep3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP3(String value) {
            this.regrep3 = value;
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
     *         <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "effectivedate"
    })
    public static class ClvwsRollUdeEffDate {

        @XmlElement(name = "EFFECTIVE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effectivedate;

        /**
         * Obtiene el valor de la propiedad effectivedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFECTIVEDATE() {
            return effectivedate;
        }

        /**
         * Define el valor de la propiedad effectivedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFECTIVEDATE(XMLGregorianCalendar value) {
            this.effectivedate = value;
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
     *         <element name="UDE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDE_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE_USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "udeid",
        "udevalue",
        "ratecode",
        "rateusage",
        "tdbranch",
        "ratebasis"
    })
    public static class ClvwsRollUdeValues {

        @XmlElement(name = "UDE_ID")
        protected String udeid;
        @XmlElement(name = "UDE_VALUE")
        protected BigDecimal udevalue;
        @XmlElement(name = "RATE_CODE")
        protected String ratecode;
        @XmlElement(name = "RATE_USAGE")
        protected String rateusage;
        @XmlElement(name = "TD_BRANCH")
        protected String tdbranch;
        @XmlElement(name = "RATE_BASIS")
        protected String ratebasis;

        /**
         * Obtiene el valor de la propiedad udeid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEID() {
            return udeid;
        }

        /**
         * Define el valor de la propiedad udeid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEID(String value) {
            this.udeid = value;
        }

        /**
         * Obtiene el valor de la propiedad udevalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUDEVALUE() {
            return udevalue;
        }

        /**
         * Define el valor de la propiedad udevalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUDEVALUE(BigDecimal value) {
            this.udevalue = value;
        }

        /**
         * Obtiene el valor de la propiedad ratecode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODE() {
            return ratecode;
        }

        /**
         * Define el valor de la propiedad ratecode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODE(String value) {
            this.ratecode = value;
        }

        /**
         * Obtiene el valor de la propiedad rateusage.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEUSAGE() {
            return rateusage;
        }

        /**
         * Define el valor de la propiedad rateusage.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEUSAGE(String value) {
            this.rateusage = value;
        }

        /**
         * Obtiene el valor de la propiedad tdbranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTDBRANCH() {
            return tdbranch;
        }

        /**
         * Define el valor de la propiedad tdbranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTDBRANCH(String value) {
            this.tdbranch = value;
        }

        /**
         * Obtiene el valor de la propiedad ratebasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEBASIS() {
            return ratebasis;
        }

        /**
         * Define el valor de la propiedad ratebasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEBASIS(String value) {
            this.ratebasis = value;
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
     *         <element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NO_OF_INSTALLMENTS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INST_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EMI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "frqunit",
        "frequency",
        "noofinstallments",
        "inststartdate",
        "emiamount",
        "duedateson"
    })
    public static class SchBasis {

        @XmlElement(name = "FRQUNIT")
        protected String frqunit;
        @XmlElement(name = "FREQUENCY")
        protected BigDecimal frequency;
        @XmlElement(name = "NO_OF_INSTALLMENTS")
        protected BigDecimal noofinstallments;
        @XmlElement(name = "INST_START_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar inststartdate;
        @XmlElement(name = "EMI_AMOUNT")
        protected BigDecimal emiamount;
        @XmlElement(name = "DUE_DATES_ON")
        protected BigDecimal duedateson;

        /**
         * Obtiene el valor de la propiedad frqunit.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRQUNIT() {
            return frqunit;
        }

        /**
         * Define el valor de la propiedad frqunit.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRQUNIT(String value) {
            this.frqunit = value;
        }

        /**
         * Obtiene el valor de la propiedad frequency.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQUENCY() {
            return frequency;
        }

        /**
         * Define el valor de la propiedad frequency.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQUENCY(BigDecimal value) {
            this.frequency = value;
        }

        /**
         * Obtiene el valor de la propiedad noofinstallments.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFINSTALLMENTS() {
            return noofinstallments;
        }

        /**
         * Define el valor de la propiedad noofinstallments.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFINSTALLMENTS(BigDecimal value) {
            this.noofinstallments = value;
        }

        /**
         * Obtiene el valor de la propiedad inststartdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSTSTARTDATE() {
            return inststartdate;
        }

        /**
         * Define el valor de la propiedad inststartdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSTSTARTDATE(XMLGregorianCalendar value) {
            this.inststartdate = value;
        }

        /**
         * Obtiene el valor de la propiedad emiamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMIAMOUNT() {
            return emiamount;
        }

        /**
         * Define el valor de la propiedad emiamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMIAMOUNT(BigDecimal value) {
            this.emiamount = value;
        }

        /**
         * Obtiene el valor de la propiedad duedateson.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDUEDATESON() {
            return duedateson;
        }

        /**
         * Define el valor de la propiedad duedateson.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDUEDATESON(BigDecimal value) {
            this.duedateson = value;
        }

    }

}
