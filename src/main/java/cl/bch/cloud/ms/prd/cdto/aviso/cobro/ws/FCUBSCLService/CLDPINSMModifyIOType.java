
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CLDPINSM-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLDPINSM-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTIVATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="DUE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CPTY_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPTY_BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRDTR_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCOUNT_NUM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TXTIBANACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUST_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUST_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="END_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FIRST_GEN_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NEXT_GEN_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DEBITOR_IBAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CLDPINSM-Modify-IO-Type", propOrder = {
    "activationdate",
    "dueamount",
    "cptyacno",
    "cptybankcode",
    "cptyname",
    "crdtrid",
    "accountnum",
    "txtibanacno",
    "custname",
    "custno",
    "enddate",
    "firstgendt",
    "nextgendt",
    "remarks",
    "sourcecode",
    "accbrn",
    "debitoriban",
    "maker",
    "makerstamp"
})
public class CLDPINSMModifyIOType {

    @XmlElement(name = "ACTIVATION_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar activationdate;
    @XmlElement(name = "DUE_AMOUNT")
    protected BigDecimal dueamount;
    @XmlElement(name = "CPTY_AC_NO")
    protected String cptyacno;
    @XmlElement(name = "CPTY_BANKCODE")
    protected String cptybankcode;
    @XmlElement(name = "CPTY_NAME")
    protected String cptyname;
    @XmlElement(name = "CRDTR_ID")
    protected String crdtrid;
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
    @XmlElement(name = "NEXT_GEN_DT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextgendt;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "SOURCE_CODE")
    protected String sourcecode;
    @XmlElement(name = "ACC_BRN")
    protected String accbrn;
    @XmlElement(name = "DEBITOR_IBAN")
    protected String debitoriban;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;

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

}
