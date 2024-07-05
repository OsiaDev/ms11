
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
 * <p>Clase Java para CLDPINSM-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLDPINSM-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTIVATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="DUE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CLEARING_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPTY_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CPTY_BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CPTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRDTR_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXN_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SAVINGS_TXN_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCOUNT_NUM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TXTIBANACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUST_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUST_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="END_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FIRST_GEN_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="INSTR_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NEXT_GEN_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSTR_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DEBITOR_IBAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOST_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="DISPATCH_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NETWORK_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Account_Sch" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMT_WAVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCH_DUE_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SCH_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCH_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SCH_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORIG_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "CLDPINSM-Full-Type", propOrder = {
    "activationdate",
    "dueamount",
    "clearingbrn",
    "cptyacno",
    "cptybankcode",
    "cptyname",
    "crdtrid",
    "txnbrn",
    "savingstxnccy",
    "accountnum",
    "txtibanacno",
    "custname",
    "custno",
    "enddate",
    "firstgendt",
    "instrrefno",
    "nextgendt",
    "remarks",
    "sourcecode",
    "bankcode",
    "accbrn",
    "instrdate",
    "debitoriban",
    "hostcode",
    "dispatchdays",
    "networkcode",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "accountSch"
})
public class CLDPINSMFullType {

    @XmlElement(name = "ACTIVATION_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar activationdate;
    @XmlElement(name = "DUE_AMOUNT")
    protected BigDecimal dueamount;
    @XmlElement(name = "CLEARING_BRN")
    protected String clearingbrn;
    @XmlElement(name = "CPTY_AC_NO", required = true)
    protected String cptyacno;
    @XmlElement(name = "CPTY_BANKCODE", required = true)
    protected String cptybankcode;
    @XmlElement(name = "CPTY_NAME")
    protected String cptyname;
    @XmlElement(name = "CRDTR_ID")
    protected String crdtrid;
    @XmlElement(name = "TXN_BRN")
    protected String txnbrn;
    @XmlElement(name = "SAVINGS_TXN_CCY")
    protected String savingstxnccy;
    @XmlElement(name = "ACCOUNT_NUM", required = true)
    protected String accountnum;
    @XmlElement(name = "TXTIBANACNO")
    protected String txtibanacno;
    @XmlElement(name = "CUST_NAME")
    protected String custname;
    @XmlElement(name = "CUST_NO")
    protected String custno;
    @XmlElement(name = "END_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddate;
    @XmlElement(name = "FIRST_GEN_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar firstgendt;
    @XmlElement(name = "INSTR_REF_NO")
    protected String instrrefno;
    @XmlElement(name = "NEXT_GEN_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextgendt;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "SOURCE_CODE", required = true)
    protected String sourcecode;
    @XmlElement(name = "BANKCODE")
    protected String bankcode;
    @XmlElement(name = "ACC_BRN")
    protected String accbrn;
    @XmlElement(name = "INSTR_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar instrdate;
    @XmlElement(name = "DEBITOR_IBAN")
    protected String debitoriban;
    @XmlElement(name = "HOST_CODE", required = true)
    protected String hostcode;
    @XmlElement(name = "DISPATCH_DAYS")
    protected BigDecimal dispatchdays;
    @XmlElement(name = "NETWORK_CODE")
    protected String networkcode;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "MODNO")
    protected BigDecimal modno;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "Account_Sch")
    protected List<CLDPINSMFullType.AccountSch> accountSch;

    /**
     * Obtiene el valor de la propiedad activationdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getACTIVATIONDATE() {
        return activationdate;
    }

    /**
     * Define el valor de la propiedad activationdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setACTIVATIONDATE(XMLGregorianCalendar value) {
        this.activationdate = value;
    }

    /**
     * Obtiene el valor de la propiedad dueamount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDUEAMOUNT() {
        return dueamount;
    }

    /**
     * Define el valor de la propiedad dueamount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDUEAMOUNT(BigDecimal value) {
        this.dueamount = value;
    }

    /**
     * Obtiene el valor de la propiedad clearingbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLEARINGBRN() {
        return clearingbrn;
    }

    /**
     * Define el valor de la propiedad clearingbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLEARINGBRN(String value) {
        this.clearingbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad cptyacno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYACNO() {
        return cptyacno;
    }

    /**
     * Define el valor de la propiedad cptyacno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYACNO(String value) {
        this.cptyacno = value;
    }

    /**
     * Obtiene el valor de la propiedad cptybankcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYBANKCODE() {
        return cptybankcode;
    }

    /**
     * Define el valor de la propiedad cptybankcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYBANKCODE(String value) {
        this.cptybankcode = value;
    }

    /**
     * Obtiene el valor de la propiedad cptyname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTYNAME() {
        return cptyname;
    }

    /**
     * Define el valor de la propiedad cptyname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTYNAME(String value) {
        this.cptyname = value;
    }

    /**
     * Obtiene el valor de la propiedad crdtrid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRDTRID() {
        return crdtrid;
    }

    /**
     * Define el valor de la propiedad crdtrid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRDTRID(String value) {
        this.crdtrid = value;
    }

    /**
     * Obtiene el valor de la propiedad txnbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNBRN() {
        return txnbrn;
    }

    /**
     * Define el valor de la propiedad txnbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNBRN(String value) {
        this.txnbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad savingstxnccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSAVINGSTXNCCY() {
        return savingstxnccy;
    }

    /**
     * Define el valor de la propiedad savingstxnccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSAVINGSTXNCCY(String value) {
        this.savingstxnccy = value;
    }

    /**
     * Obtiene el valor de la propiedad accountnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUM() {
        return accountnum;
    }

    /**
     * Define el valor de la propiedad accountnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUM(String value) {
        this.accountnum = value;
    }

    /**
     * Obtiene el valor de la propiedad txtibanacno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXTIBANACNO() {
        return txtibanacno;
    }

    /**
     * Define el valor de la propiedad txtibanacno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXTIBANACNO(String value) {
        this.txtibanacno = value;
    }

    /**
     * Obtiene el valor de la propiedad custname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTNAME() {
        return custname;
    }

    /**
     * Define el valor de la propiedad custname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTNAME(String value) {
        this.custname = value;
    }

    /**
     * Obtiene el valor de la propiedad custno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTNO() {
        return custno;
    }

    /**
     * Define el valor de la propiedad custno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTNO(String value) {
        this.custno = value;
    }

    /**
     * Obtiene el valor de la propiedad enddate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getENDDATE() {
        return enddate;
    }

    /**
     * Define el valor de la propiedad enddate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setENDDATE(XMLGregorianCalendar value) {
        this.enddate = value;
    }

    /**
     * Obtiene el valor de la propiedad firstgendt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFIRSTGENDT() {
        return firstgendt;
    }

    /**
     * Define el valor de la propiedad firstgendt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFIRSTGENDT(XMLGregorianCalendar value) {
        this.firstgendt = value;
    }

    /**
     * Obtiene el valor de la propiedad instrrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSTRREFNO() {
        return instrrefno;
    }

    /**
     * Define el valor de la propiedad instrrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSTRREFNO(String value) {
        this.instrrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad nextgendt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEXTGENDT() {
        return nextgendt;
    }

    /**
     * Define el valor de la propiedad nextgendt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEXTGENDT(XMLGregorianCalendar value) {
        this.nextgendt = value;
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
     * Obtiene el valor de la propiedad bankcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBANKCODE() {
        return bankcode;
    }

    /**
     * Define el valor de la propiedad bankcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBANKCODE(String value) {
        this.bankcode = value;
    }

    /**
     * Obtiene el valor de la propiedad accbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCBRN() {
        return accbrn;
    }

    /**
     * Define el valor de la propiedad accbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCBRN(String value) {
        this.accbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad instrdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getINSTRDATE() {
        return instrdate;
    }

    /**
     * Define el valor de la propiedad instrdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setINSTRDATE(XMLGregorianCalendar value) {
        this.instrdate = value;
    }

    /**
     * Obtiene el valor de la propiedad debitoriban.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDEBITORIBAN() {
        return debitoriban;
    }

    /**
     * Define el valor de la propiedad debitoriban.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDEBITORIBAN(String value) {
        this.debitoriban = value;
    }

    /**
     * Obtiene el valor de la propiedad hostcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOSTCODE() {
        return hostcode;
    }

    /**
     * Define el valor de la propiedad hostcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOSTCODE(String value) {
        this.hostcode = value;
    }

    /**
     * Obtiene el valor de la propiedad dispatchdays.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDISPATCHDAYS() {
        return dispatchdays;
    }

    /**
     * Define el valor de la propiedad dispatchdays.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDISPATCHDAYS(BigDecimal value) {
        this.dispatchdays = value;
    }

    /**
     * Obtiene el valor de la propiedad networkcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNETWORKCODE() {
        return networkcode;
    }

    /**
     * Define el valor de la propiedad networkcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNETWORKCODE(String value) {
        this.networkcode = value;
    }

    /**
     * Obtiene el valor de la propiedad maker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Define el valor de la propiedad maker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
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
     * Obtiene el valor de la propiedad checker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKER() {
        return checker;
    }

    /**
     * Define el valor de la propiedad checker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKER(String value) {
        this.checker = value;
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
     * Gets the value of the accountSch property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accountSch property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccountSch().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLDPINSMFullType.AccountSch }
     * 
     * 
     * @return
     *     The value of the accountSch property.
     */
    public List<CLDPINSMFullType.AccountSch> getAccountSch() {
        if (accountSch == null) {
            accountSch = new ArrayList<>();
        }
        return this.accountSch;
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
     *         <element name="ACCRUED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMT_WAVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CMP_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EMI_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCH_DUE_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SCH_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCH_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SCH_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORIG_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "accruedamount",
        "amtdue",
        "amtoverdue",
        "amtreadj",
        "amtsettled",
        "amtwavd",
        "cmpname",
        "emiamt",
        "schduedt",
        "schnum",
        "schstdt",
        "schtype",
        "origamtdue",
        "accno",
        "branchcode"
    })
    public static class AccountSch {

        @XmlElement(name = "ACCRUED_AMOUNT")
        protected BigDecimal accruedamount;
        @XmlElement(name = "AMT_DUE")
        protected BigDecimal amtdue;
        @XmlElement(name = "AMT_OVERDUE")
        protected BigDecimal amtoverdue;
        @XmlElement(name = "AMTREADJ")
        protected BigDecimal amtreadj;
        @XmlElement(name = "AMTSETTLED")
        protected BigDecimal amtsettled;
        @XmlElement(name = "AMT_WAVD")
        protected BigDecimal amtwavd;
        @XmlElement(name = "CMP_NAME")
        protected String cmpname;
        @XmlElement(name = "EMI_AMT")
        protected BigDecimal emiamt;
        @XmlElement(name = "SCH_DUE_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "SCH_NUM")
        protected BigDecimal schnum;
        @XmlElement(name = "SCH_ST_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schstdt;
        @XmlElement(name = "SCH_TYPE")
        protected String schtype;
        @XmlElement(name = "ORIG_AMT_DUE")
        protected BigDecimal origamtdue;
        @XmlElement(name = "ACC_NO")
        protected String accno;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;

        /**
         * Obtiene el valor de la propiedad accruedamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRUEDAMOUNT() {
            return accruedamount;
        }

        /**
         * Define el valor de la propiedad accruedamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRUEDAMOUNT(BigDecimal value) {
            this.accruedamount = value;
        }

        /**
         * Obtiene el valor de la propiedad amtdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTDUE() {
            return amtdue;
        }

        /**
         * Define el valor de la propiedad amtdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTDUE(BigDecimal value) {
            this.amtdue = value;
        }

        /**
         * Obtiene el valor de la propiedad amtoverdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTOVERDUE() {
            return amtoverdue;
        }

        /**
         * Define el valor de la propiedad amtoverdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTOVERDUE(BigDecimal value) {
            this.amtoverdue = value;
        }

        /**
         * Obtiene el valor de la propiedad amtreadj.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTREADJ() {
            return amtreadj;
        }

        /**
         * Define el valor de la propiedad amtreadj.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTREADJ(BigDecimal value) {
            this.amtreadj = value;
        }

        /**
         * Obtiene el valor de la propiedad amtsettled.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSETTLED() {
            return amtsettled;
        }

        /**
         * Define el valor de la propiedad amtsettled.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSETTLED(BigDecimal value) {
            this.amtsettled = value;
        }

        /**
         * Obtiene el valor de la propiedad amtwavd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTWAVD() {
            return amtwavd;
        }

        /**
         * Define el valor de la propiedad amtwavd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTWAVD(BigDecimal value) {
            this.amtwavd = value;
        }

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
         * Obtiene el valor de la propiedad emiamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMIAMT() {
            return emiamt;
        }

        /**
         * Define el valor de la propiedad emiamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMIAMT(BigDecimal value) {
            this.emiamt = value;
        }

        /**
         * Obtiene el valor de la propiedad schduedt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHDUEDT() {
            return schduedt;
        }

        /**
         * Define el valor de la propiedad schduedt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHDUEDT(XMLGregorianCalendar value) {
            this.schduedt = value;
        }

        /**
         * Obtiene el valor de la propiedad schnum.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSCHNUM() {
            return schnum;
        }

        /**
         * Define el valor de la propiedad schnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSCHNUM(BigDecimal value) {
            this.schnum = value;
        }

        /**
         * Obtiene el valor de la propiedad schstdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSCHSTDT() {
            return schstdt;
        }

        /**
         * Define el valor de la propiedad schstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSCHSTDT(XMLGregorianCalendar value) {
            this.schstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad schtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHTYPE() {
            return schtype;
        }

        /**
         * Define el valor de la propiedad schtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHTYPE(String value) {
            this.schtype = value;
        }

        /**
         * Obtiene el valor de la propiedad origamtdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORIGAMTDUE() {
            return origamtdue;
        }

        /**
         * Define el valor de la propiedad origamtdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORIGAMTDUE(BigDecimal value) {
            this.origamtdue = value;
        }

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

    }

}
