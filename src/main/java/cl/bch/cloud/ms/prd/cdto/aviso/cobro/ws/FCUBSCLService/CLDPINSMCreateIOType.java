
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CLDPINSM-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLDPINSM-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTIVATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="CPTY_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CPTY_BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CPTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRDTR_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCOUNT_NUM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="END_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="INSTR_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DEBITOR_IBAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Account_Sch" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
@XmlType(name = "CLDPINSM-Create-IO-Type", propOrder = {
    "activationdate",
    "cptyacno",
    "cptybankcode",
    "cptyname",
    "crdtrid",
    "accountnum",
    "enddate",
    "instrrefno",
    "remarks",
    "sourcecode",
    "bankcode",
    "accbrn",
    "debitoriban",
    "accountSch"
})
public class CLDPINSMCreateIOType {

    @XmlElement(name = "ACTIVATION_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar activationdate;
    @XmlElement(name = "CPTY_AC_NO", required = true)
    protected String cptyacno;
    @XmlElement(name = "CPTY_BANKCODE", required = true)
    protected String cptybankcode;
    @XmlElement(name = "CPTY_NAME")
    protected String cptyname;
    @XmlElement(name = "CRDTR_ID")
    protected String crdtrid;
    @XmlElement(name = "ACCOUNT_NUM", required = true)
    protected String accountnum;
    @XmlElement(name = "END_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddate;
    @XmlElement(name = "INSTR_REF_NO")
    protected String instrrefno;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "SOURCE_CODE", required = true)
    protected String sourcecode;
    @XmlElement(name = "BANKCODE")
    protected String bankcode;
    @XmlElement(name = "ACC_BRN")
    protected String accbrn;
    @XmlElement(name = "DEBITOR_IBAN")
    protected String debitoriban;
    @XmlElement(name = "Account_Sch")
    protected List<CLDPINSMCreateIOType.AccountSch> accountSch;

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
     * {@link CLDPINSMCreateIOType.AccountSch }
     * 
     * 
     * @return
     *     The value of the accountSch property.
     */
    public List<CLDPINSMCreateIOType.AccountSch> getAccountSch() {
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class AccountSch {


    }

}
