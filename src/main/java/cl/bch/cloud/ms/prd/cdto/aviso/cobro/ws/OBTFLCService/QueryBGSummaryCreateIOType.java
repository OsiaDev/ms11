
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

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
 * <p>Clase Java para QueryBGSummary-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="QueryBGSummary-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="OPCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTCUSTOMERNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENALTCUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RUTIDCREATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEEXECUTIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEEXECUTIVEBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ARCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EFFDT_EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFDT_LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFDT_UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ISSDT_EQUALS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ISSDT_LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ISSDT_UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTAMT_EQUALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTAMT_LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTAMT_UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="YEAR_EQUALS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="YEAR_LOWER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="YEAR_UPPER_BOUND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ORDER_BY_FIELD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ORDER_BY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FETCH_PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FETCH_SIZE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CURRENT_PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOTAL_PAGES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOTAL_RECORDS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Guarantee-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RECORD_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CLOSEBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLOSEON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLOSESRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryBGSummary-Create-IO-Type", propOrder = {
    "authstat",
    "constat",
    "conrefno",
    "userefno",
    "prdcd",
    "contccy",
    "opcode",
    "altcustomerno",
    "benaltcustno",
    "branch",
    "rutidcreate",
    "userdefstatus",
    "guaranteeexecutive",
    "guaranteeexecutivebrn",
    "archtype",
    "effdtequals",
    "effdtlowerbound",
    "effdtupperbound",
    "issdtequals",
    "issdtlowerbound",
    "issdtupperbound",
    "contamtequals",
    "contamtlowerbound",
    "contamtupperbound",
    "yearequals",
    "yearlowerbound",
    "yearupperbound",
    "orderbyfield",
    "orderbytype",
    "fetchpage",
    "fetchsize",
    "currentpage",
    "totalpages",
    "totalrecords",
    "guaranteeDetails"
})
public class QueryBGSummaryCreateIOType {

    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "CONSTAT")
    protected String constat;
    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "CONTCCY")
    protected String contccy;
    @XmlElement(name = "OPCODE")
    protected String opcode;
    @XmlElement(name = "ALTCUSTOMERNO")
    protected String altcustomerno;
    @XmlElement(name = "BENALTCUSTNO")
    protected String benaltcustno;
    @XmlElement(name = "BRANCH")
    protected String branch;
    @XmlElement(name = "RUTIDCREATE")
    protected String rutidcreate;
    @XmlElement(name = "USERDEFSTATUS")
    protected String userdefstatus;
    @XmlElement(name = "GUARANTEEEXECUTIVE")
    protected String guaranteeexecutive;
    @XmlElement(name = "GUARANTEEEXECUTIVEBRN")
    protected String guaranteeexecutivebrn;
    @XmlElement(name = "ARCHTYPE")
    protected String archtype;
    @XmlElement(name = "EFFDT_EQUALS")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdtequals;
    @XmlElement(name = "EFFDT_LOWER_BOUND")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdtlowerbound;
    @XmlElement(name = "EFFDT_UPPER_BOUND")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdtupperbound;
    @XmlElement(name = "ISSDT_EQUALS")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdtequals;
    @XmlElement(name = "ISSDT_LOWER_BOUND")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdtlowerbound;
    @XmlElement(name = "ISSDT_UPPER_BOUND")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdtupperbound;
    @XmlElement(name = "CONTAMT_EQUALS")
    protected BigDecimal contamtequals;
    @XmlElement(name = "CONTAMT_LOWER_BOUND")
    protected BigDecimal contamtlowerbound;
    @XmlElement(name = "CONTAMT_UPPER_BOUND")
    protected BigDecimal contamtupperbound;
    @XmlElement(name = "YEAR_EQUALS")
    protected BigDecimal yearequals;
    @XmlElement(name = "YEAR_LOWER_BOUND")
    protected BigDecimal yearlowerbound;
    @XmlElement(name = "YEAR_UPPER_BOUND")
    protected BigDecimal yearupperbound;
    @XmlElement(name = "ORDER_BY_FIELD")
    protected String orderbyfield;
    @XmlElement(name = "ORDER_BY_TYPE")
    protected String orderbytype;
    @XmlElement(name = "FETCH_PAGE")
    protected BigDecimal fetchpage;
    @XmlElement(name = "FETCH_SIZE")
    protected BigDecimal fetchsize;
    @XmlElement(name = "CURRENT_PAGE")
    protected BigDecimal currentpage;
    @XmlElement(name = "TOTAL_PAGES")
    protected BigDecimal totalpages;
    @XmlElement(name = "TOTAL_RECORDS")
    protected BigDecimal totalrecords;
    @XmlElement(name = "Guarantee-Details")
    protected List<QueryBGSummaryCreateIOType.GuaranteeDetails> guaranteeDetails;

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
     * Obtiene el valor de la propiedad constat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONSTAT() {
        return constat;
    }

    /**
     * Define el valor de la propiedad constat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONSTAT(String value) {
        this.constat = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNO() {
        return conrefno;
    }

    /**
     * Define el valor de la propiedad conrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNO(String value) {
        this.conrefno = value;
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
     * Obtiene el valor de la propiedad prdcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Define el valor de la propiedad prdcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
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
     * Obtiene el valor de la propiedad opcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPCODE() {
        return opcode;
    }

    /**
     * Define el valor de la propiedad opcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPCODE(String value) {
        this.opcode = value;
    }

    /**
     * Obtiene el valor de la propiedad altcustomerno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTCUSTOMERNO() {
        return altcustomerno;
    }

    /**
     * Define el valor de la propiedad altcustomerno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTCUSTOMERNO(String value) {
        this.altcustomerno = value;
    }

    /**
     * Obtiene el valor de la propiedad benaltcustno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENALTCUSTNO() {
        return benaltcustno;
    }

    /**
     * Define el valor de la propiedad benaltcustno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENALTCUSTNO(String value) {
        this.benaltcustno = value;
    }

    /**
     * Obtiene el valor de la propiedad branch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCH() {
        return branch;
    }

    /**
     * Define el valor de la propiedad branch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCH(String value) {
        this.branch = value;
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
     * Obtiene el valor de la propiedad userdefstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFSTATUS() {
        return userdefstatus;
    }

    /**
     * Define el valor de la propiedad userdefstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFSTATUS(String value) {
        this.userdefstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteeexecutive.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEEEXECUTIVE() {
        return guaranteeexecutive;
    }

    /**
     * Define el valor de la propiedad guaranteeexecutive.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEEEXECUTIVE(String value) {
        this.guaranteeexecutive = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteeexecutivebrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEEEXECUTIVEBRN() {
        return guaranteeexecutivebrn;
    }

    /**
     * Define el valor de la propiedad guaranteeexecutivebrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEEEXECUTIVEBRN(String value) {
        this.guaranteeexecutivebrn = value;
    }

    /**
     * Obtiene el valor de la propiedad archtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getARCHTYPE() {
        return archtype;
    }

    /**
     * Define el valor de la propiedad archtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setARCHTYPE(String value) {
        this.archtype = value;
    }

    /**
     * Obtiene el valor de la propiedad effdtequals.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDTEQUALS() {
        return effdtequals;
    }

    /**
     * Define el valor de la propiedad effdtequals.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDTEQUALS(XMLGregorianCalendar value) {
        this.effdtequals = value;
    }

    /**
     * Obtiene el valor de la propiedad effdtlowerbound.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDTLOWERBOUND() {
        return effdtlowerbound;
    }

    /**
     * Define el valor de la propiedad effdtlowerbound.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDTLOWERBOUND(XMLGregorianCalendar value) {
        this.effdtlowerbound = value;
    }

    /**
     * Obtiene el valor de la propiedad effdtupperbound.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFDTUPPERBOUND() {
        return effdtupperbound;
    }

    /**
     * Define el valor de la propiedad effdtupperbound.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFDTUPPERBOUND(XMLGregorianCalendar value) {
        this.effdtupperbound = value;
    }

    /**
     * Obtiene el valor de la propiedad issdtequals.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSDTEQUALS() {
        return issdtequals;
    }

    /**
     * Define el valor de la propiedad issdtequals.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSDTEQUALS(XMLGregorianCalendar value) {
        this.issdtequals = value;
    }

    /**
     * Obtiene el valor de la propiedad issdtlowerbound.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSDTLOWERBOUND() {
        return issdtlowerbound;
    }

    /**
     * Define el valor de la propiedad issdtlowerbound.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSDTLOWERBOUND(XMLGregorianCalendar value) {
        this.issdtlowerbound = value;
    }

    /**
     * Obtiene el valor de la propiedad issdtupperbound.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSDTUPPERBOUND() {
        return issdtupperbound;
    }

    /**
     * Define el valor de la propiedad issdtupperbound.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSDTUPPERBOUND(XMLGregorianCalendar value) {
        this.issdtupperbound = value;
    }

    /**
     * Obtiene el valor de la propiedad contamtequals.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONTAMTEQUALS() {
        return contamtequals;
    }

    /**
     * Define el valor de la propiedad contamtequals.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONTAMTEQUALS(BigDecimal value) {
        this.contamtequals = value;
    }

    /**
     * Obtiene el valor de la propiedad contamtlowerbound.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONTAMTLOWERBOUND() {
        return contamtlowerbound;
    }

    /**
     * Define el valor de la propiedad contamtlowerbound.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONTAMTLOWERBOUND(BigDecimal value) {
        this.contamtlowerbound = value;
    }

    /**
     * Obtiene el valor de la propiedad contamtupperbound.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONTAMTUPPERBOUND() {
        return contamtupperbound;
    }

    /**
     * Define el valor de la propiedad contamtupperbound.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONTAMTUPPERBOUND(BigDecimal value) {
        this.contamtupperbound = value;
    }

    /**
     * Obtiene el valor de la propiedad yearequals.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getYEAREQUALS() {
        return yearequals;
    }

    /**
     * Define el valor de la propiedad yearequals.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setYEAREQUALS(BigDecimal value) {
        this.yearequals = value;
    }

    /**
     * Obtiene el valor de la propiedad yearlowerbound.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getYEARLOWERBOUND() {
        return yearlowerbound;
    }

    /**
     * Define el valor de la propiedad yearlowerbound.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setYEARLOWERBOUND(BigDecimal value) {
        this.yearlowerbound = value;
    }

    /**
     * Obtiene el valor de la propiedad yearupperbound.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getYEARUPPERBOUND() {
        return yearupperbound;
    }

    /**
     * Define el valor de la propiedad yearupperbound.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setYEARUPPERBOUND(BigDecimal value) {
        this.yearupperbound = value;
    }

    /**
     * Obtiene el valor de la propiedad orderbyfield.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getORDERBYFIELD() {
        return orderbyfield;
    }

    /**
     * Define el valor de la propiedad orderbyfield.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setORDERBYFIELD(String value) {
        this.orderbyfield = value;
    }

    /**
     * Obtiene el valor de la propiedad orderbytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getORDERBYTYPE() {
        return orderbytype;
    }

    /**
     * Define el valor de la propiedad orderbytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setORDERBYTYPE(String value) {
        this.orderbytype = value;
    }

    /**
     * Obtiene el valor de la propiedad fetchpage.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFETCHPAGE() {
        return fetchpage;
    }

    /**
     * Define el valor de la propiedad fetchpage.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFETCHPAGE(BigDecimal value) {
        this.fetchpage = value;
    }

    /**
     * Obtiene el valor de la propiedad fetchsize.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFETCHSIZE() {
        return fetchsize;
    }

    /**
     * Define el valor de la propiedad fetchsize.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFETCHSIZE(BigDecimal value) {
        this.fetchsize = value;
    }

    /**
     * Obtiene el valor de la propiedad currentpage.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCURRENTPAGE() {
        return currentpage;
    }

    /**
     * Define el valor de la propiedad currentpage.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCURRENTPAGE(BigDecimal value) {
        this.currentpage = value;
    }

    /**
     * Obtiene el valor de la propiedad totalpages.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALPAGES() {
        return totalpages;
    }

    /**
     * Define el valor de la propiedad totalpages.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALPAGES(BigDecimal value) {
        this.totalpages = value;
    }

    /**
     * Obtiene el valor de la propiedad totalrecords.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALRECORDS() {
        return totalrecords;
    }

    /**
     * Define el valor de la propiedad totalrecords.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALRECORDS(BigDecimal value) {
        this.totalrecords = value;
    }

    /**
     * Gets the value of the guaranteeDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the guaranteeDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGuaranteeDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryBGSummaryCreateIOType.GuaranteeDetails }
     * 
     * 
     * @return
     *     The value of the guaranteeDetails property.
     */
    public List<QueryBGSummaryCreateIOType.GuaranteeDetails> getGuaranteeDetails() {
        if (guaranteeDetails == null) {
            guaranteeDetails = new ArrayList<>();
        }
        return this.guaranteeDetails;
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
     *         <element name="RECORD_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CLOSEBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLOSEON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLOSESRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "recordno",
        "closebrn",
        "closeon",
        "closesrc"
    })
    public static class GuaranteeDetails {

        @XmlElement(name = "RECORD_NO")
        protected BigDecimal recordno;
        @XmlElement(name = "CLOSEBRN")
        protected String closebrn;
        @XmlElement(name = "CLOSEON")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar closeon;
        @XmlElement(name = "CLOSESRC")
        protected String closesrc;

        /**
         * Obtiene el valor de la propiedad recordno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRECORDNO() {
            return recordno;
        }

        /**
         * Define el valor de la propiedad recordno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRECORDNO(BigDecimal value) {
            this.recordno = value;
        }

        /**
         * Obtiene el valor de la propiedad closebrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLOSEBRN() {
            return closebrn;
        }

        /**
         * Define el valor de la propiedad closebrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLOSEBRN(String value) {
            this.closebrn = value;
        }

        /**
         * Obtiene el valor de la propiedad closeon.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCLOSEON() {
            return closeon;
        }

        /**
         * Define el valor de la propiedad closeon.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCLOSEON(XMLGregorianCalendar value) {
            this.closeon = value;
        }

        /**
         * Obtiene el valor de la propiedad closesrc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLOSESRC() {
            return closesrc;
        }

        /**
         * Define el valor de la propiedad closesrc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLOSESRC(String value) {
            this.closesrc = value;
        }

    }

}
