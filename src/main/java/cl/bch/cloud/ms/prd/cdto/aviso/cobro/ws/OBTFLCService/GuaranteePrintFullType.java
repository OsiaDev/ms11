
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para GuaranteePrint-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteePrint-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLAIMEXPIRYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="FUNDID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEETYPEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OPERATIONNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRNPICKUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTIDPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTNAMEPRINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NATIONALVALSEQNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OPERATION" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLEARINGHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BANKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCHCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRINTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SECTORCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTNAMEBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTIDBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTIDCUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDORSABILITYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TENORCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEBYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUERSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTIDCREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTNAMECREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteePrint-Full-Type", propOrder = {
    "contractrefno",
    "eventseqno",
    "userefno",
    "claimexpirydate",
    "contamt",
    "contccy",
    "issuedate",
    "fundid",
    "guaranteetypedesc",
    "operationnum",
    "productcode",
    "settltyp",
    "brnpickup",
    "rutidprint",
    "rutnameprint",
    "nationalvalseqno",
    "operation",
    "clearinghouse",
    "bankcode",
    "branchcode",
    "printdate",
    "sectorcode",
    "rutnameben",
    "rutidben",
    "custname",
    "rutidcust",
    "endorsabilitytype",
    "tenorcode",
    "guaranteebyloan",
    "expirydate",
    "remarks",
    "reissue",
    "reissuersn",
    "rutidcreate",
    "rutnamecreate"
})
public class GuaranteePrintFullType {

    @XmlElement(name = "CONTRACTREFNO")
    protected String contractrefno;
    @XmlElement(name = "EVENTSEQNO")
    protected BigDecimal eventseqno;
    @XmlElement(name = "USEREFNO", required = true)
    protected String userefno;
    @XmlElement(name = "CLAIMEXPIRYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimexpirydate;
    @XmlElement(name = "CONTAMT")
    protected BigDecimal contamt;
    @XmlElement(name = "CONTCCY")
    protected String contccy;
    @XmlElement(name = "ISSUEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issuedate;
    @XmlElement(name = "FUNDID")
    protected String fundid;
    @XmlElement(name = "GUARANTEETYPEDESC")
    protected String guaranteetypedesc;
    @XmlElement(name = "OPERATIONNUM")
    protected String operationnum;
    @XmlElement(name = "PRODUCTCODE")
    protected String productcode;
    @XmlElement(name = "SETTLTYP")
    protected String settltyp;
    @XmlElement(name = "BRNPICKUP")
    protected String brnpickup;
    @XmlElement(name = "RUTIDPRINT")
    protected String rutidprint;
    @XmlElement(name = "RUTNAMEPRINT")
    protected String rutnameprint;
    @XmlElement(name = "NATIONALVALSEQNO")
    protected String nationalvalseqno;
    @XmlElement(name = "OPERATION", required = true)
    protected String operation;
    @XmlElement(name = "CLEARINGHOUSE")
    protected String clearinghouse;
    @XmlElement(name = "BANKCODE")
    protected String bankcode;
    @XmlElement(name = "BRANCHCODE")
    protected String branchcode;
    @XmlElement(name = "PRINTDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar printdate;
    @XmlElement(name = "SECTORCODE")
    protected String sectorcode;
    @XmlElement(name = "RUTNAMEBEN")
    protected String rutnameben;
    @XmlElement(name = "RUTIDBEN")
    protected String rutidben;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "RUTIDCUST")
    protected String rutidcust;
    @XmlElement(name = "ENDORSABILITYTYPE")
    protected String endorsabilitytype;
    @XmlElement(name = "TENORCODE")
    protected String tenorcode;
    @XmlElement(name = "GUARANTEEBYLOAN")
    protected String guaranteebyloan;
    @XmlElement(name = "EXPIRYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expirydate;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "REISSUE")
    protected String reissue;
    @XmlElement(name = "REISSUERSN")
    protected String reissuersn;
    @XmlElement(name = "RUTIDCREATE")
    protected String rutidcreate;
    @XmlElement(name = "RUTNAMECREATE")
    protected String rutnamecreate;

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
     * Obtiene el valor de la propiedad eventseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEVENTSEQNO() {
        return eventseqno;
    }

    /**
     * Define el valor de la propiedad eventseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEVENTSEQNO(BigDecimal value) {
        this.eventseqno = value;
    }

    /**
     * Obtiene el valor de la propiedad userefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSEREFNO() {
        return userefno;
    }

    /**
     * Define el valor de la propiedad userefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSEREFNO(String value) {
        this.userefno = value;
    }

    /**
     * Obtiene el valor de la propiedad claimexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMEXPIRYDATE() {
        return claimexpirydate;
    }

    /**
     * Define el valor de la propiedad claimexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMEXPIRYDATE(XMLGregorianCalendar value) {
        this.claimexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad contamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONTAMT() {
        return contamt;
    }

    /**
     * Define el valor de la propiedad contamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONTAMT(BigDecimal value) {
        this.contamt = value;
    }

    /**
     * Obtiene el valor de la propiedad contccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTCCY() {
        return contccy;
    }

    /**
     * Define el valor de la propiedad contccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTCCY(String value) {
        this.contccy = value;
    }

    /**
     * Obtiene el valor de la propiedad issuedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSUEDATE() {
        return issuedate;
    }

    /**
     * Define el valor de la propiedad issuedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSUEDATE(XMLGregorianCalendar value) {
        this.issuedate = value;
    }

    /**
     * Obtiene el valor de la propiedad fundid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNDID() {
        return fundid;
    }

    /**
     * Define el valor de la propiedad fundid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNDID(String value) {
        this.fundid = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteetypedesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEETYPEDESC() {
        return guaranteetypedesc;
    }

    /**
     * Define el valor de la propiedad guaranteetypedesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEETYPEDESC(String value) {
        this.guaranteetypedesc = value;
    }

    /**
     * Obtiene el valor de la propiedad operationnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPERATIONNUM() {
        return operationnum;
    }

    /**
     * Define el valor de la propiedad operationnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPERATIONNUM(String value) {
        this.operationnum = value;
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
     * Obtiene el valor de la propiedad settltyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLTYP() {
        return settltyp;
    }

    /**
     * Define el valor de la propiedad settltyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLTYP(String value) {
        this.settltyp = value;
    }

    /**
     * Obtiene el valor de la propiedad brnpickup.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNPICKUP() {
        return brnpickup;
    }

    /**
     * Define el valor de la propiedad brnpickup.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNPICKUP(String value) {
        this.brnpickup = value;
    }

    /**
     * Obtiene el valor de la propiedad rutidprint.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTIDPRINT() {
        return rutidprint;
    }

    /**
     * Define el valor de la propiedad rutidprint.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTIDPRINT(String value) {
        this.rutidprint = value;
    }

    /**
     * Obtiene el valor de la propiedad rutnameprint.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTNAMEPRINT() {
        return rutnameprint;
    }

    /**
     * Define el valor de la propiedad rutnameprint.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTNAMEPRINT(String value) {
        this.rutnameprint = value;
    }

    /**
     * Obtiene el valor de la propiedad nationalvalseqno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNATIONALVALSEQNO() {
        return nationalvalseqno;
    }

    /**
     * Define el valor de la propiedad nationalvalseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNATIONALVALSEQNO(String value) {
        this.nationalvalseqno = value;
    }

    /**
     * Obtiene el valor de la propiedad operation.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPERATION() {
        return operation;
    }

    /**
     * Define el valor de la propiedad operation.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPERATION(String value) {
        this.operation = value;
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
     * Obtiene el valor de la propiedad printdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPRINTDATE() {
        return printdate;
    }

    /**
     * Define el valor de la propiedad printdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPRINTDATE(XMLGregorianCalendar value) {
        this.printdate = value;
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
     * Obtiene el valor de la propiedad rutnameben.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTNAMEBEN() {
        return rutnameben;
    }

    /**
     * Define el valor de la propiedad rutnameben.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTNAMEBEN(String value) {
        this.rutnameben = value;
    }

    /**
     * Obtiene el valor de la propiedad rutidben.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTIDBEN() {
        return rutidben;
    }

    /**
     * Define el valor de la propiedad rutidben.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTIDBEN(String value) {
        this.rutidben = value;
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
     * Obtiene el valor de la propiedad rutidcust.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTIDCUST() {
        return rutidcust;
    }

    /**
     * Define el valor de la propiedad rutidcust.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTIDCUST(String value) {
        this.rutidcust = value;
    }

    /**
     * Obtiene el valor de la propiedad endorsabilitytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getENDORSABILITYTYPE() {
        return endorsabilitytype;
    }

    /**
     * Define el valor de la propiedad endorsabilitytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setENDORSABILITYTYPE(String value) {
        this.endorsabilitytype = value;
    }

    /**
     * Obtiene el valor de la propiedad tenorcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENORCODE() {
        return tenorcode;
    }

    /**
     * Define el valor de la propiedad tenorcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENORCODE(String value) {
        this.tenorcode = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteebyloan.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEEBYLOAN() {
        return guaranteebyloan;
    }

    /**
     * Define el valor de la propiedad guaranteebyloan.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEEBYLOAN(String value) {
        this.guaranteebyloan = value;
    }

    /**
     * Obtiene el valor de la propiedad expirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPIRYDATE() {
        return expirydate;
    }

    /**
     * Define el valor de la propiedad expirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPIRYDATE(XMLGregorianCalendar value) {
        this.expirydate = value;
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
     * Obtiene el valor de la propiedad reissue.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREISSUE() {
        return reissue;
    }

    /**
     * Define el valor de la propiedad reissue.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREISSUE(String value) {
        this.reissue = value;
    }

    /**
     * Obtiene el valor de la propiedad reissuersn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREISSUERSN() {
        return reissuersn;
    }

    /**
     * Define el valor de la propiedad reissuersn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREISSUERSN(String value) {
        this.reissuersn = value;
    }

    /**
     * Obtiene el valor de la propiedad rutidcreate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTIDCREATE() {
        return rutidcreate;
    }

    /**
     * Define el valor de la propiedad rutidcreate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTIDCREATE(String value) {
        this.rutidcreate = value;
    }

    /**
     * Obtiene el valor de la propiedad rutnamecreate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRUTNAMECREATE() {
        return rutnamecreate;
    }

    /**
     * Define el valor de la propiedad rutnamecreate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRUTNAMECREATE(String value) {
        this.rutnamecreate = value;
    }

}
