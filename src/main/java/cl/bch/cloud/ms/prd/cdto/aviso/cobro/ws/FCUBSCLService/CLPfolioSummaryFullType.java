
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
 * <p>Clase Java para CLPfolioSummary-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CLPfolioSummary-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ALT_ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Pfoliosumm" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRINBAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRINBALLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTINSTLCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTPAIDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTUNPDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTNORMINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTOVDUINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTPASTINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BULLEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CURREXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WSTINSTLSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOANSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DSBRDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NXTDUEDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNTDSBRLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NETAMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXN_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DETERIODT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udf" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_DESC_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOV_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NAME_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROD_COMPONENTS_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ubf-Num" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_DESC_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOV_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NAME_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udf-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOV_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NAME_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "CLPfolioSummary-Full-Type", propOrder = {
    "altaccno",
    "xref",
    "pfoliosumm",
    "udf",
    "ubfNum",
    "udfDate",
    "promotions"
})
public class CLPfolioSummaryFullType {

    @XmlElement(name = "ALT_ACC_NO", required = true)
    protected String altaccno;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "Pfoliosumm")
    protected CLPfolioSummaryFullType.Pfoliosumm pfoliosumm;
    @XmlElement(name = "Udf")
    protected List<CLPfolioSummaryFullType.Udf> udf;
    @XmlElement(name = "Ubf-Num")
    protected List<CLPfolioSummaryFullType.UbfNum> ubfNum;
    @XmlElement(name = "Udf-Date")
    protected List<CLPfolioSummaryFullType.UdfDate> udfDate;
    @XmlElement(name = "PROMOTIONS")
    protected List<CLPfolioSummaryFullType.PROMOTIONS> promotions;

    /**
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad xref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Define el valor de la propiedad xref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
    }

    /**
     * Obtiene el valor de la propiedad pfoliosumm.
     * 
     * @return
     *     possible object is
     *     {@link CLPfolioSummaryFullType.Pfoliosumm }
     *     
     */
    public CLPfolioSummaryFullType.Pfoliosumm getPfoliosumm() {
        return pfoliosumm;
    }

    /**
     * Define el valor de la propiedad pfoliosumm.
     * 
     * @param value
     *     allowed object is
     *     {@link CLPfolioSummaryFullType.Pfoliosumm }
     *     
     */
    public void setPfoliosumm(CLPfolioSummaryFullType.Pfoliosumm value) {
        this.pfoliosumm = value;
    }

    /**
     * Gets the value of the udf property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udf property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUdf().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLPfolioSummaryFullType.Udf }
     * 
     * 
     * @return
     *     The value of the udf property.
     */
    public List<CLPfolioSummaryFullType.Udf> getUdf() {
        if (udf == null) {
            udf = new ArrayList<>();
        }
        return this.udf;
    }

    /**
     * Gets the value of the ubfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ubfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUbfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLPfolioSummaryFullType.UbfNum }
     * 
     * 
     * @return
     *     The value of the ubfNum property.
     */
    public List<CLPfolioSummaryFullType.UbfNum> getUbfNum() {
        if (ubfNum == null) {
            ubfNum = new ArrayList<>();
        }
        return this.ubfNum;
    }

    /**
     * Gets the value of the udfDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udfDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUdfDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLPfolioSummaryFullType.UdfDate }
     * 
     * 
     * @return
     *     The value of the udfDate property.
     */
    public List<CLPfolioSummaryFullType.UdfDate> getUdfDate() {
        if (udfDate == null) {
            udfDate = new ArrayList<>();
        }
        return this.udfDate;
    }

    /**
     * Gets the value of the promotions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the promotions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPROMOTIONS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CLPfolioSummaryFullType.PROMOTIONS }
     * 
     * 
     * @return
     *     The value of the promotions property.
     */
    public List<CLPfolioSummaryFullType.PROMOTIONS> getPROMOTIONS() {
        if (promotions == null) {
            promotions = new ArrayList<>();
        }
        return this.promotions;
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
     *         <element name="AMOUNTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRINBAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRINBALLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTINSTLCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTPAIDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTUNPDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTNORMINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTOVDUINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTPASTINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BULLEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CURREXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WSTINSTLSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOANSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DSBRDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NXTDUEDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNTDSBRLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NETAMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXN_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DETERIODT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "amountdsbr",
        "amount",
        "bookdt",
        "brn",
        "ccy",
        "custid",
        "matdt",
        "prdcat",
        "prd",
        "valdt",
        "netamt",
        "altaccno",
        "isavail",
        "prinbal",
        "prinballcy",
        "totinstlcnt",
        "totpaidinstcnt",
        "totunpdinstcnt",
        "totnorminstcnt",
        "totovduinstcnt",
        "totpastinstcnt",
        "intrate",
        "insemiamt",
        "bullemiamt",
        "currexchrt",
        "origstdt",
        "wstinstlstat",
        "loanstat",
        "dsbrdt",
        "nxtduedt",
        "amountlcy",
        "amountdsbrlcy",
        "custname",
        "exchrt",
        "netamtlcy",
        "xref",
        "txnflag",
        "deteriodt"
    })
    public static class Pfoliosumm {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "AMOUNTDSBR")
        protected BigDecimal amountdsbr;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "BOOKDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar bookdt;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "MATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar matdt;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "PRD")
        protected String prd;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "NETAMT")
        protected BigDecimal netamt;
        @XmlElement(name = "ALTACCNO")
        protected String altaccno;
        @XmlElement(name = "ISAVAIL")
        protected String isavail;
        @XmlElement(name = "PRINBAL")
        protected String prinbal;
        @XmlElement(name = "PRINBALLCY")
        protected String prinballcy;
        @XmlElement(name = "TOTINSTLCNT")
        protected BigDecimal totinstlcnt;
        @XmlElement(name = "TOTPAIDINSTCNT")
        protected BigDecimal totpaidinstcnt;
        @XmlElement(name = "TOTUNPDINSTCNT")
        protected BigDecimal totunpdinstcnt;
        @XmlElement(name = "TOTNORMINSTCNT")
        protected BigDecimal totnorminstcnt;
        @XmlElement(name = "TOTOVDUINSTCNT")
        protected BigDecimal totovduinstcnt;
        @XmlElement(name = "TOTPASTINSTCNT")
        protected BigDecimal totpastinstcnt;
        @XmlElement(name = "INTRATE")
        protected String intrate;
        @XmlElement(name = "INSEMIAMT")
        protected BigDecimal insemiamt;
        @XmlElement(name = "BULLEMIAMT")
        protected BigDecimal bullemiamt;
        @XmlElement(name = "CURREXCHRT")
        protected BigDecimal currexchrt;
        @XmlElement(name = "ORIGSTDT")
        protected String origstdt;
        @XmlElement(name = "WSTINSTLSTAT")
        protected String wstinstlstat;
        @XmlElement(name = "LOANSTAT")
        protected String loanstat;
        @XmlElement(name = "DSBRDT")
        protected String dsbrdt;
        @XmlElement(name = "NXTDUEDT")
        protected String nxtduedt;
        @XmlElement(name = "AMOUNTLCY")
        protected String amountlcy;
        @XmlElement(name = "AMOUNTDSBRLCY")
        protected String amountdsbrlcy;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "EXCHRT")
        protected BigDecimal exchrt;
        @XmlElement(name = "NETAMTLCY")
        protected String netamtlcy;
        @XmlElement(name = "XREF")
        protected String xref;
        @XmlElement(name = "TXN_FLAG")
        protected String txnflag;
        @XmlElement(name = "DETERIODT")
        protected String deteriodt;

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
         * Obtiene el valor de la propiedad amountdsbr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNTDSBR() {
            return amountdsbr;
        }

        /**
         * Define el valor de la propiedad amountdsbr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNTDSBR(BigDecimal value) {
            this.amountdsbr = value;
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
         * Obtiene el valor de la propiedad bookdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getBOOKDT() {
            return bookdt;
        }

        /**
         * Define el valor de la propiedad bookdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setBOOKDT(XMLGregorianCalendar value) {
            this.bookdt = value;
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
         * Obtiene el valor de la propiedad custid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTID() {
            return custid;
        }

        /**
         * Define el valor de la propiedad custid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTID(String value) {
            this.custid = value;
        }

        /**
         * Obtiene el valor de la propiedad matdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMATDT() {
            return matdt;
        }

        /**
         * Define el valor de la propiedad matdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMATDT(XMLGregorianCalendar value) {
            this.matdt = value;
        }

        /**
         * Obtiene el valor de la propiedad prdcat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRDCAT() {
            return prdcat;
        }

        /**
         * Define el valor de la propiedad prdcat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRDCAT(String value) {
            this.prdcat = value;
        }

        /**
         * Obtiene el valor de la propiedad prd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRD() {
            return prd;
        }

        /**
         * Define el valor de la propiedad prd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRD(String value) {
            this.prd = value;
        }

        /**
         * Obtiene el valor de la propiedad valdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALDT() {
            return valdt;
        }

        /**
         * Define el valor de la propiedad valdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALDT(XMLGregorianCalendar value) {
            this.valdt = value;
        }

        /**
         * Obtiene el valor de la propiedad netamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNETAMT() {
            return netamt;
        }

        /**
         * Define el valor de la propiedad netamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNETAMT(BigDecimal value) {
            this.netamt = value;
        }

        /**
         * Obtiene el valor de la propiedad altaccno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALTACCNO() {
            return altaccno;
        }

        /**
         * Define el valor de la propiedad altaccno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALTACCNO(String value) {
            this.altaccno = value;
        }

        /**
         * Obtiene el valor de la propiedad isavail.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISAVAIL() {
            return isavail;
        }

        /**
         * Define el valor de la propiedad isavail.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISAVAIL(String value) {
            this.isavail = value;
        }

        /**
         * Obtiene el valor de la propiedad prinbal.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRINBAL() {
            return prinbal;
        }

        /**
         * Define el valor de la propiedad prinbal.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRINBAL(String value) {
            this.prinbal = value;
        }

        /**
         * Obtiene el valor de la propiedad prinballcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRINBALLCY() {
            return prinballcy;
        }

        /**
         * Define el valor de la propiedad prinballcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRINBALLCY(String value) {
            this.prinballcy = value;
        }

        /**
         * Obtiene el valor de la propiedad totinstlcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTINSTLCNT() {
            return totinstlcnt;
        }

        /**
         * Define el valor de la propiedad totinstlcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTINSTLCNT(BigDecimal value) {
            this.totinstlcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totpaidinstcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTPAIDINSTCNT() {
            return totpaidinstcnt;
        }

        /**
         * Define el valor de la propiedad totpaidinstcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTPAIDINSTCNT(BigDecimal value) {
            this.totpaidinstcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totunpdinstcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTUNPDINSTCNT() {
            return totunpdinstcnt;
        }

        /**
         * Define el valor de la propiedad totunpdinstcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTUNPDINSTCNT(BigDecimal value) {
            this.totunpdinstcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totnorminstcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTNORMINSTCNT() {
            return totnorminstcnt;
        }

        /**
         * Define el valor de la propiedad totnorminstcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTNORMINSTCNT(BigDecimal value) {
            this.totnorminstcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totovduinstcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTOVDUINSTCNT() {
            return totovduinstcnt;
        }

        /**
         * Define el valor de la propiedad totovduinstcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTOVDUINSTCNT(BigDecimal value) {
            this.totovduinstcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totpastinstcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTPASTINSTCNT() {
            return totpastinstcnt;
        }

        /**
         * Define el valor de la propiedad totpastinstcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTPASTINSTCNT(BigDecimal value) {
            this.totpastinstcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad intrate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRATE() {
            return intrate;
        }

        /**
         * Define el valor de la propiedad intrate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRATE(String value) {
            this.intrate = value;
        }

        /**
         * Obtiene el valor de la propiedad insemiamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSEMIAMT() {
            return insemiamt;
        }

        /**
         * Define el valor de la propiedad insemiamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSEMIAMT(BigDecimal value) {
            this.insemiamt = value;
        }

        /**
         * Obtiene el valor de la propiedad bullemiamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBULLEMIAMT() {
            return bullemiamt;
        }

        /**
         * Define el valor de la propiedad bullemiamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBULLEMIAMT(BigDecimal value) {
            this.bullemiamt = value;
        }

        /**
         * Obtiene el valor de la propiedad currexchrt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCURREXCHRT() {
            return currexchrt;
        }

        /**
         * Define el valor de la propiedad currexchrt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCURREXCHRT(BigDecimal value) {
            this.currexchrt = value;
        }

        /**
         * Obtiene el valor de la propiedad origstdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORIGSTDT() {
            return origstdt;
        }

        /**
         * Define el valor de la propiedad origstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORIGSTDT(String value) {
            this.origstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad wstinstlstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWSTINSTLSTAT() {
            return wstinstlstat;
        }

        /**
         * Define el valor de la propiedad wstinstlstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWSTINSTLSTAT(String value) {
            this.wstinstlstat = value;
        }

        /**
         * Obtiene el valor de la propiedad loanstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANSTAT() {
            return loanstat;
        }

        /**
         * Define el valor de la propiedad loanstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANSTAT(String value) {
            this.loanstat = value;
        }

        /**
         * Obtiene el valor de la propiedad dsbrdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDSBRDT() {
            return dsbrdt;
        }

        /**
         * Define el valor de la propiedad dsbrdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDSBRDT(String value) {
            this.dsbrdt = value;
        }

        /**
         * Obtiene el valor de la propiedad nxtduedt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNXTDUEDT() {
            return nxtduedt;
        }

        /**
         * Define el valor de la propiedad nxtduedt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNXTDUEDT(String value) {
            this.nxtduedt = value;
        }

        /**
         * Obtiene el valor de la propiedad amountlcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTLCY() {
            return amountlcy;
        }

        /**
         * Define el valor de la propiedad amountlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTLCY(String value) {
            this.amountlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amountdsbrlcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTDSBRLCY() {
            return amountdsbrlcy;
        }

        /**
         * Define el valor de la propiedad amountdsbrlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTDSBRLCY(String value) {
            this.amountdsbrlcy = value;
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
         * Obtiene el valor de la propiedad exchrt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRT() {
            return exchrt;
        }

        /**
         * Define el valor de la propiedad exchrt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRT(BigDecimal value) {
            this.exchrt = value;
        }

        /**
         * Obtiene el valor de la propiedad netamtlcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETAMTLCY() {
            return netamtlcy;
        }

        /**
         * Define el valor de la propiedad netamtlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETAMTLCY(String value) {
            this.netamtlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad xref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getXREF() {
            return xref;
        }

        /**
         * Define el valor de la propiedad xref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setXREF(String value) {
            this.xref = value;
        }

        /**
         * Obtiene el valor de la propiedad txnflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNFLAG() {
            return txnflag;
        }

        /**
         * Define el valor de la propiedad txnflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNFLAG(String value) {
            this.txnflag = value;
        }

        /**
         * Obtiene el valor de la propiedad deteriodt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDETERIODT() {
            return deteriodt;
        }

        /**
         * Define el valor de la propiedad deteriodt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDETERIODT(String value) {
            this.deteriodt = value;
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
     *         <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "prtyp",
        "prid",
        "benefcif",
        "priority"
    })
    public static class PROMOTIONS {

        @XmlElement(name = "PRTYP")
        protected String prtyp;
        @XmlElement(name = "PRID")
        protected String prid;
        @XmlElement(name = "BENEFCIF")
        protected String benefcif;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;

        /**
         * Obtiene el valor de la propiedad prtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYP() {
            return prtyp;
        }

        /**
         * Define el valor de la propiedad prtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYP(String value) {
            this.prtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad prid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRID() {
            return prid;
        }

        /**
         * Define el valor de la propiedad prid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRID(String value) {
            this.prid = value;
        }

        /**
         * Obtiene el valor de la propiedad benefcif.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFCIF() {
            return benefcif;
        }

        /**
         * Define el valor de la propiedad benefcif.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFCIF(String value) {
            this.benefcif = value;
        }

        /**
         * Obtiene el valor de la propiedad priority.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRIORITY() {
            return priority;
        }

        /**
         * Define el valor de la propiedad priority.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRIORITY(BigDecimal value) {
            this.priority = value;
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
     *         <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_DESC_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOV_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NAME_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "datatype",
        "fielddesc",
        "fielddescnum",
        "fieldnumber1",
        "fieldnum",
        "lovfieldnum",
        "namefieldnum"
    })
    public static class UbfNum {

        @XmlElement(name = "DATA_TYPE")
        protected String datatype;
        @XmlElement(name = "FIELD_DESC")
        protected String fielddesc;
        @XmlElement(name = "FIELD_DESC_NUM")
        protected String fielddescnum;
        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "FIELD_NUM")
        protected String fieldnum;
        @XmlElement(name = "LOV_FIELD_NUM")
        protected String lovfieldnum;
        @XmlElement(name = "NAME_FIELD_NUM")
        protected String namefieldnum;

        /**
         * Obtiene el valor de la propiedad datatype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDATATYPE() {
            return datatype;
        }

        /**
         * Define el valor de la propiedad datatype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDATATYPE(String value) {
            this.datatype = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDDESC() {
            return fielddesc;
        }

        /**
         * Define el valor de la propiedad fielddesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDDESC(String value) {
            this.fielddesc = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddescnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDDESCNUM() {
            return fielddescnum;
        }

        /**
         * Define el valor de la propiedad fielddescnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDDESCNUM(String value) {
            this.fielddescnum = value;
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
         * Obtiene el valor de la propiedad fieldnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDNUM() {
            return fieldnum;
        }

        /**
         * Define el valor de la propiedad fieldnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDNUM(String value) {
            this.fieldnum = value;
        }

        /**
         * Obtiene el valor de la propiedad lovfieldnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOVFIELDNUM() {
            return lovfieldnum;
        }

        /**
         * Define el valor de la propiedad lovfieldnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOVFIELDNUM(String value) {
            this.lovfieldnum = value;
        }

        /**
         * Obtiene el valor de la propiedad namefieldnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNAMEFIELDNUM() {
            return namefieldnum;
        }

        /**
         * Define el valor de la propiedad namefieldnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNAMEFIELDNUM(String value) {
            this.namefieldnum = value;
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
     *         <element name="FIELD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_DESC_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOV_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NAME_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROD_COMPONENTS_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fielddesc",
        "fielddescchar",
        "fieldchar",
        "lovfieldchar",
        "namefieldchar",
        "prodcomponentslist"
    })
    public static class Udf {

        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "FIELD_DESC")
        protected String fielddesc;
        @XmlElement(name = "FIELD_DESC_CHAR")
        protected String fielddescchar;
        @XmlElement(name = "FIELD_CHAR")
        protected String fieldchar;
        @XmlElement(name = "LOV_FIELD_CHAR")
        protected String lovfieldchar;
        @XmlElement(name = "NAME_FIELD_CHAR")
        protected String namefieldchar;
        @XmlElement(name = "PROD_COMPONENTS_LIST")
        protected String prodcomponentslist;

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
         * Obtiene el valor de la propiedad fielddesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDDESC() {
            return fielddesc;
        }

        /**
         * Define el valor de la propiedad fielddesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDDESC(String value) {
            this.fielddesc = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddescchar.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDDESCCHAR() {
            return fielddescchar;
        }

        /**
         * Define el valor de la propiedad fielddescchar.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDDESCCHAR(String value) {
            this.fielddescchar = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR() {
            return fieldchar;
        }

        /**
         * Define el valor de la propiedad fieldchar.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR(String value) {
            this.fieldchar = value;
        }

        /**
         * Obtiene el valor de la propiedad lovfieldchar.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOVFIELDCHAR() {
            return lovfieldchar;
        }

        /**
         * Define el valor de la propiedad lovfieldchar.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOVFIELDCHAR(String value) {
            this.lovfieldchar = value;
        }

        /**
         * Obtiene el valor de la propiedad namefieldchar.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNAMEFIELDCHAR() {
            return namefieldchar;
        }

        /**
         * Define el valor de la propiedad namefieldchar.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNAMEFIELDCHAR(String value) {
            this.namefieldchar = value;
        }

        /**
         * Obtiene el valor de la propiedad prodcomponentslist.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODCOMPONENTSLIST() {
            return prodcomponentslist;
        }

        /**
         * Define el valor de la propiedad prodcomponentslist.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODCOMPONENTSLIST(String value) {
            this.prodcomponentslist = value;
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
     *         <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOV_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NAME_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "datatype",
        "fielddate1",
        "fielddate",
        "lovfielddate",
        "namefielddate"
    })
    public static class UdfDate {

        @XmlElement(name = "DATA_TYPE")
        protected String datatype;
        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "FIELD_DATE")
        protected String fielddate;
        @XmlElement(name = "LOV_FIELD_DATE")
        protected String lovfielddate;
        @XmlElement(name = "NAME_FIELD_DATE")
        protected String namefielddate;

        /**
         * Obtiene el valor de la propiedad datatype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDATATYPE() {
            return datatype;
        }

        /**
         * Define el valor de la propiedad datatype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDATATYPE(String value) {
            this.datatype = value;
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
         * Obtiene el valor de la propiedad fielddate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDDATE() {
            return fielddate;
        }

        /**
         * Define el valor de la propiedad fielddate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDDATE(String value) {
            this.fielddate = value;
        }

        /**
         * Obtiene el valor de la propiedad lovfielddate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOVFIELDDATE() {
            return lovfielddate;
        }

        /**
         * Define el valor de la propiedad lovfielddate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOVFIELDDATE(String value) {
            this.lovfielddate = value;
        }

        /**
         * Obtiene el valor de la propiedad namefielddate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNAMEFIELDDATE() {
            return namefielddate;
        }

        /**
         * Define el valor de la propiedad namefielddate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNAMEFIELDDATE(String value) {
            this.namefielddate = value;
        }

    }

}
