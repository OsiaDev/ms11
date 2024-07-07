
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
 * <p>Clase Java para ComnGrpMsg-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ComnGrpMsg-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="FLDMEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FLDNODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRNDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FLDFORM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NUMOFCOPIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FLDHOLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FLDINOUT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFERENCE_NO_FOR_QUERY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SWIFTMSGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Msvws-Commsg-Desc" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDIMPORTOPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDIMPORTFILE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAGOP12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG20A" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG32DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDTAG32CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG32AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDTAG32OPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG52PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG52BICORNA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG71BLINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG71BLINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG71BLINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG71BLINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG71BLINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG71BLINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG72LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG72LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG72LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG72LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG72LINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG72LINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG57PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG57BICORLOCORNA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG11MTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDTAG11DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDTAG11SESSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDTAG11ISN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDTAG11OPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG75LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG75LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG75LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG75LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG75LINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG75LINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG77ANARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG79NARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG76LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG76LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG76LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG76LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG76LINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG76LINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG77ETEXT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG77ETEXT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAGCOPY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG12SUBMSGTYPE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDTEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLD_TAG23H_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG79NARRATIVE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG79NARRATIVE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG79NARRATIVE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDTAG79NARRATIVE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commsg-45d-Text1" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLD_TAG45DTEXT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commsg-45d-Text2" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLD_TAG45DTEXT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commsg-45d-Text3" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLD_TAG45DTEXT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDFDETAILS" type="{http://fcubs.ofss.com/service/OBTFLCService}UDFDETAILSType2" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ComnGrpMsg-Full-Type", propOrder = {
    "cust",
    "refno",
    "fldmedia",
    "locn",
    "fldnode",
    "brndate",
    "nam",
    "addr1",
    "addr2",
    "addr3",
    "addr4",
    "fldform",
    "numofcopies",
    "fldhold",
    "fldinout",
    "referencenoforquery",
    "swiftmsgtyp",
    "msvwsCommsgDesc",
    "commsg45DText1",
    "commsg45DText2",
    "commsg45DText3",
    "udfdetails"
})
public class ComnGrpMsgFullType {

    @XmlElement(name = "CUST")
    protected String cust;
    @XmlElement(name = "REFNO", required = true)
    protected String refno;
    @XmlElement(name = "FLDMEDIA")
    protected String fldmedia;
    @XmlElement(name = "LOCN")
    protected String locn;
    @XmlElement(name = "FLDNODE")
    protected String fldnode;
    @XmlElement(name = "BRNDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar brndate;
    @XmlElement(name = "NAM")
    protected String nam;
    @XmlElement(name = "ADDR1")
    protected String addr1;
    @XmlElement(name = "ADDR2")
    protected String addr2;
    @XmlElement(name = "ADDR3")
    protected String addr3;
    @XmlElement(name = "ADDR4")
    protected String addr4;
    @XmlElement(name = "FLDFORM")
    protected String fldform;
    @XmlElement(name = "NUMOFCOPIES")
    protected BigDecimal numofcopies;
    @XmlElement(name = "FLDHOLD")
    protected String fldhold;
    @XmlElement(name = "FLDINOUT")
    protected String fldinout;
    @XmlElement(name = "REFERENCE_NO_FOR_QUERY")
    protected String referencenoforquery;
    @XmlElement(name = "SWIFTMSGTYP")
    protected String swiftmsgtyp;
    @XmlElement(name = "Msvws-Commsg-Desc")
    protected ComnGrpMsgFullType.MsvwsCommsgDesc msvwsCommsgDesc;
    @XmlElement(name = "Commsg-45d-Text1")
    protected ComnGrpMsgFullType.Commsg45DText1 commsg45DText1;
    @XmlElement(name = "Commsg-45d-Text2")
    protected ComnGrpMsgFullType.Commsg45DText2 commsg45DText2;
    @XmlElement(name = "Commsg-45d-Text3")
    protected ComnGrpMsgFullType.Commsg45DText3 commsg45DText3;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Obtiene el valor de la propiedad cust.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUST() {
        return cust;
    }

    /**
     * Define el valor de la propiedad cust.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUST(String value) {
        this.cust = value;
    }

    /**
     * Obtiene el valor de la propiedad refno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFNO() {
        return refno;
    }

    /**
     * Define el valor de la propiedad refno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFNO(String value) {
        this.refno = value;
    }

    /**
     * Obtiene el valor de la propiedad fldmedia.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDMEDIA() {
        return fldmedia;
    }

    /**
     * Define el valor de la propiedad fldmedia.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDMEDIA(String value) {
        this.fldmedia = value;
    }

    /**
     * Obtiene el valor de la propiedad locn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCN() {
        return locn;
    }

    /**
     * Define el valor de la propiedad locn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCN(String value) {
        this.locn = value;
    }

    /**
     * Obtiene el valor de la propiedad fldnode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDNODE() {
        return fldnode;
    }

    /**
     * Define el valor de la propiedad fldnode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDNODE(String value) {
        this.fldnode = value;
    }

    /**
     * Obtiene el valor de la propiedad brndate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBRNDATE() {
        return brndate;
    }

    /**
     * Define el valor de la propiedad brndate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBRNDATE(XMLGregorianCalendar value) {
        this.brndate = value;
    }

    /**
     * Obtiene el valor de la propiedad nam.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNAM() {
        return nam;
    }

    /**
     * Define el valor de la propiedad nam.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNAM(String value) {
        this.nam = value;
    }

    /**
     * Obtiene el valor de la propiedad addr1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDR1() {
        return addr1;
    }

    /**
     * Define el valor de la propiedad addr1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDR1(String value) {
        this.addr1 = value;
    }

    /**
     * Obtiene el valor de la propiedad addr2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDR2() {
        return addr2;
    }

    /**
     * Define el valor de la propiedad addr2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDR2(String value) {
        this.addr2 = value;
    }

    /**
     * Obtiene el valor de la propiedad addr3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDR3() {
        return addr3;
    }

    /**
     * Define el valor de la propiedad addr3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDR3(String value) {
        this.addr3 = value;
    }

    /**
     * Obtiene el valor de la propiedad addr4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDR4() {
        return addr4;
    }

    /**
     * Define el valor de la propiedad addr4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDR4(String value) {
        this.addr4 = value;
    }

    /**
     * Obtiene el valor de la propiedad fldform.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDFORM() {
        return fldform;
    }

    /**
     * Define el valor de la propiedad fldform.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDFORM(String value) {
        this.fldform = value;
    }

    /**
     * Obtiene el valor de la propiedad numofcopies.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNUMOFCOPIES() {
        return numofcopies;
    }

    /**
     * Define el valor de la propiedad numofcopies.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNUMOFCOPIES(BigDecimal value) {
        this.numofcopies = value;
    }

    /**
     * Obtiene el valor de la propiedad fldhold.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDHOLD() {
        return fldhold;
    }

    /**
     * Define el valor de la propiedad fldhold.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDHOLD(String value) {
        this.fldhold = value;
    }

    /**
     * Obtiene el valor de la propiedad fldinout.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFLDINOUT() {
        return fldinout;
    }

    /**
     * Define el valor de la propiedad fldinout.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFLDINOUT(String value) {
        this.fldinout = value;
    }

    /**
     * Obtiene el valor de la propiedad referencenoforquery.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFERENCENOFORQUERY() {
        return referencenoforquery;
    }

    /**
     * Define el valor de la propiedad referencenoforquery.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFERENCENOFORQUERY(String value) {
        this.referencenoforquery = value;
    }

    /**
     * Obtiene el valor de la propiedad swiftmsgtyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSWIFTMSGTYP() {
        return swiftmsgtyp;
    }

    /**
     * Define el valor de la propiedad swiftmsgtyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSWIFTMSGTYP(String value) {
        this.swiftmsgtyp = value;
    }

    /**
     * Obtiene el valor de la propiedad msvwsCommsgDesc.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgFullType.MsvwsCommsgDesc }
     *     
     */
    public ComnGrpMsgFullType.MsvwsCommsgDesc getMsvwsCommsgDesc() {
        return msvwsCommsgDesc;
    }

    /**
     * Define el valor de la propiedad msvwsCommsgDesc.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgFullType.MsvwsCommsgDesc }
     *     
     */
    public void setMsvwsCommsgDesc(ComnGrpMsgFullType.MsvwsCommsgDesc value) {
        this.msvwsCommsgDesc = value;
    }

    /**
     * Obtiene el valor de la propiedad commsg45DText1.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgFullType.Commsg45DText1 }
     *     
     */
    public ComnGrpMsgFullType.Commsg45DText1 getCommsg45DText1() {
        return commsg45DText1;
    }

    /**
     * Define el valor de la propiedad commsg45DText1.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgFullType.Commsg45DText1 }
     *     
     */
    public void setCommsg45DText1(ComnGrpMsgFullType.Commsg45DText1 value) {
        this.commsg45DText1 = value;
    }

    /**
     * Obtiene el valor de la propiedad commsg45DText2.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgFullType.Commsg45DText2 }
     *     
     */
    public ComnGrpMsgFullType.Commsg45DText2 getCommsg45DText2() {
        return commsg45DText2;
    }

    /**
     * Define el valor de la propiedad commsg45DText2.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgFullType.Commsg45DText2 }
     *     
     */
    public void setCommsg45DText2(ComnGrpMsgFullType.Commsg45DText2 value) {
        this.commsg45DText2 = value;
    }

    /**
     * Obtiene el valor de la propiedad commsg45DText3.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgFullType.Commsg45DText3 }
     *     
     */
    public ComnGrpMsgFullType.Commsg45DText3 getCommsg45DText3() {
        return commsg45DText3;
    }

    /**
     * Define el valor de la propiedad commsg45DText3.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgFullType.Commsg45DText3 }
     *     
     */
    public void setCommsg45DText3(ComnGrpMsgFullType.Commsg45DText3 value) {
        this.commsg45DText3 = value;
    }

    /**
     * Gets the value of the udfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UDFDETAILSType2 }
     * 
     * 
     * @return
     *     The value of the udfdetails property.
     */
    public List<UDFDETAILSType2> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<>();
        }
        return this.udfdetails;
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
     *         <element name="FLD_TAG45DTEXT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldtag45DTEXT1"
    })
    public static class Commsg45DText1 {

        @XmlElement(name = "FLD_TAG45DTEXT1")
        protected String fldtag45DTEXT1;

        /**
         * Obtiene el valor de la propiedad fldtag45DTEXT1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG45DTEXT1() {
            return fldtag45DTEXT1;
        }

        /**
         * Define el valor de la propiedad fldtag45DTEXT1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG45DTEXT1(String value) {
            this.fldtag45DTEXT1 = value;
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
     *         <element name="FLD_TAG45DTEXT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldtag45DTEXT2"
    })
    public static class Commsg45DText2 {

        @XmlElement(name = "FLD_TAG45DTEXT2")
        protected String fldtag45DTEXT2;

        /**
         * Obtiene el valor de la propiedad fldtag45DTEXT2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG45DTEXT2() {
            return fldtag45DTEXT2;
        }

        /**
         * Define el valor de la propiedad fldtag45DTEXT2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG45DTEXT2(String value) {
            this.fldtag45DTEXT2 = value;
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
     *         <element name="FLD_TAG45DTEXT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldtag45DTEXT3"
    })
    public static class Commsg45DText3 {

        @XmlElement(name = "FLD_TAG45DTEXT3")
        protected String fldtag45DTEXT3;

        /**
         * Obtiene el valor de la propiedad fldtag45DTEXT3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG45DTEXT3() {
            return fldtag45DTEXT3;
        }

        /**
         * Define el valor de la propiedad fldtag45DTEXT3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG45DTEXT3(String value) {
            this.fldtag45DTEXT3 = value;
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
     *         <element name="FLDIMPORTOPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDIMPORTFILE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAGOP12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG20A" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG32DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDTAG32CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG32AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDTAG32OPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG52PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG52BICORNA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG71BLINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG71BLINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG71BLINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG71BLINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG71BLINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG71BLINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG72LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG72LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG72LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG72LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG72LINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG72LINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG57PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG57BICORLOCORNA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG11MTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDTAG11DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDTAG11SESSIONNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDTAG11ISN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDTAG11OPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG75LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG75LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG75LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG75LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG75LINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG75LINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG77ANARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG79NARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG76LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG76LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG76LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG76LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG76LINE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG76LINE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG77ETEXT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG77ETEXT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAGCOPY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG12SUBMSGTYPE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDTEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLD_TAG23H_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG79NARRATIVE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG79NARRATIVE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG79NARRATIVE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDTAG79NARRATIVE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldimportopt",
        "fldimportfile",
        "fldtag12",
        "fldtagop12",
        "fldtag21",
        "fldtag25",
        "fldtag20A",
        "fldtag32DATE",
        "fldtag32CCY",
        "fldtag32AMOUNT",
        "fldtag32OPT",
        "fldtag52PARTYID",
        "fldtag52BICORNA",
        "fldtag71BLINE1",
        "fldtag71BLINE2",
        "fldtag71BLINE3",
        "fldtag71BLINE4",
        "fldtag71BLINE5",
        "fldtag71BLINE6",
        "fldtag72LINE1",
        "fldtag72LINE2",
        "fldtag72LINE3",
        "fldtag72LINE4",
        "fldtag72LINE5",
        "fldtag72LINE6",
        "fldtag57PARTYID",
        "fldtag57BICORLOCORNA",
        "fldtag11MTNO",
        "fldtag11DATE",
        "fldtag11SESSIONNO",
        "fldtag11ISN",
        "fldtag11OPT",
        "fldtag75LINE1",
        "fldtag75LINE2",
        "fldtag75LINE3",
        "fldtag75LINE4",
        "fldtag75LINE5",
        "fldtag75LINE6",
        "fldtag77ANARRATIVE",
        "fldtag79NARRATIVE",
        "fldtag76LINE1",
        "fldtag76LINE2",
        "fldtag76LINE3",
        "fldtag76LINE4",
        "fldtag76LINE5",
        "fldtag76LINE6",
        "fldtag77ETEXT1",
        "fldtag77ETEXT2",
        "fldtagcopy",
        "fldtag12SUBMSGTYPE",
        "fldtemplateid",
        "fldtag23HVALUE",
        "fldtag79NARRATIVE2",
        "fldtag79NARRATIVE3",
        "fldtag79NARRATIVE4",
        "fldtag79NARRATIVE5"
    })
    public static class MsvwsCommsgDesc {

        @XmlElement(name = "FLDIMPORTOPT")
        protected String fldimportopt;
        @XmlElement(name = "FLDIMPORTFILE")
        protected String fldimportfile;
        @XmlElement(name = "FLDTAG12")
        protected String fldtag12;
        @XmlElement(name = "FLDTAGOP12")
        protected String fldtagop12;
        @XmlElement(name = "FLDTAG21")
        protected String fldtag21;
        @XmlElement(name = "FLDTAG25")
        protected String fldtag25;
        @XmlElement(name = "FLDTAG20A")
        protected String fldtag20A;
        @XmlElement(name = "FLDTAG32DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fldtag32DATE;
        @XmlElement(name = "FLDTAG32CCY")
        protected String fldtag32CCY;
        @XmlElement(name = "FLDTAG32AMOUNT")
        protected BigDecimal fldtag32AMOUNT;
        @XmlElement(name = "FLDTAG32OPT")
        protected String fldtag32OPT;
        @XmlElement(name = "FLDTAG52PARTYID")
        protected String fldtag52PARTYID;
        @XmlElement(name = "FLDTAG52BICORNA")
        protected String fldtag52BICORNA;
        @XmlElement(name = "FLDTAG71BLINE1")
        protected String fldtag71BLINE1;
        @XmlElement(name = "FLDTAG71BLINE2")
        protected String fldtag71BLINE2;
        @XmlElement(name = "FLDTAG71BLINE3")
        protected String fldtag71BLINE3;
        @XmlElement(name = "FLDTAG71BLINE4")
        protected String fldtag71BLINE4;
        @XmlElement(name = "FLDTAG71BLINE5")
        protected String fldtag71BLINE5;
        @XmlElement(name = "FLDTAG71BLINE6")
        protected String fldtag71BLINE6;
        @XmlElement(name = "FLDTAG72LINE1")
        protected String fldtag72LINE1;
        @XmlElement(name = "FLDTAG72LINE2")
        protected String fldtag72LINE2;
        @XmlElement(name = "FLDTAG72LINE3")
        protected String fldtag72LINE3;
        @XmlElement(name = "FLDTAG72LINE4")
        protected String fldtag72LINE4;
        @XmlElement(name = "FLDTAG72LINE5")
        protected String fldtag72LINE5;
        @XmlElement(name = "FLDTAG72LINE6")
        protected String fldtag72LINE6;
        @XmlElement(name = "FLDTAG57PARTYID")
        protected String fldtag57PARTYID;
        @XmlElement(name = "FLDTAG57BICORLOCORNA")
        protected String fldtag57BICORLOCORNA;
        @XmlElement(name = "FLDTAG11MTNO")
        protected BigDecimal fldtag11MTNO;
        @XmlElement(name = "FLDTAG11DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fldtag11DATE;
        @XmlElement(name = "FLDTAG11SESSIONNO")
        protected BigDecimal fldtag11SESSIONNO;
        @XmlElement(name = "FLDTAG11ISN")
        protected BigDecimal fldtag11ISN;
        @XmlElement(name = "FLDTAG11OPT")
        protected String fldtag11OPT;
        @XmlElement(name = "FLDTAG75LINE1")
        protected String fldtag75LINE1;
        @XmlElement(name = "FLDTAG75LINE2")
        protected String fldtag75LINE2;
        @XmlElement(name = "FLDTAG75LINE3")
        protected String fldtag75LINE3;
        @XmlElement(name = "FLDTAG75LINE4")
        protected String fldtag75LINE4;
        @XmlElement(name = "FLDTAG75LINE5")
        protected String fldtag75LINE5;
        @XmlElement(name = "FLDTAG75LINE6")
        protected String fldtag75LINE6;
        @XmlElement(name = "FLDTAG77ANARRATIVE")
        protected String fldtag77ANARRATIVE;
        @XmlElement(name = "FLDTAG79NARRATIVE")
        protected String fldtag79NARRATIVE;
        @XmlElement(name = "FLDTAG76LINE1")
        protected String fldtag76LINE1;
        @XmlElement(name = "FLDTAG76LINE2")
        protected String fldtag76LINE2;
        @XmlElement(name = "FLDTAG76LINE3")
        protected String fldtag76LINE3;
        @XmlElement(name = "FLDTAG76LINE4")
        protected String fldtag76LINE4;
        @XmlElement(name = "FLDTAG76LINE5")
        protected String fldtag76LINE5;
        @XmlElement(name = "FLDTAG76LINE6")
        protected String fldtag76LINE6;
        @XmlElement(name = "FLDTAG77ETEXT1")
        protected String fldtag77ETEXT1;
        @XmlElement(name = "FLDTAG77ETEXT2")
        protected String fldtag77ETEXT2;
        @XmlElement(name = "FLDTAGCOPY")
        protected String fldtagcopy;
        @XmlElement(name = "FLDTAG12SUBMSGTYPE")
        protected BigDecimal fldtag12SUBMSGTYPE;
        @XmlElement(name = "FLDTEMPLATEID")
        protected String fldtemplateid;
        @XmlElement(name = "FLD_TAG23H_VALUE")
        protected String fldtag23HVALUE;
        @XmlElement(name = "FLDTAG79NARRATIVE2")
        protected String fldtag79NARRATIVE2;
        @XmlElement(name = "FLDTAG79NARRATIVE3")
        protected String fldtag79NARRATIVE3;
        @XmlElement(name = "FLDTAG79NARRATIVE4")
        protected String fldtag79NARRATIVE4;
        @XmlElement(name = "FLDTAG79NARRATIVE5")
        protected String fldtag79NARRATIVE5;

        /**
         * Obtiene el valor de la propiedad fldimportopt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDIMPORTOPT() {
            return fldimportopt;
        }

        /**
         * Define el valor de la propiedad fldimportopt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDIMPORTOPT(String value) {
            this.fldimportopt = value;
        }

        /**
         * Obtiene el valor de la propiedad fldimportfile.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDIMPORTFILE() {
            return fldimportfile;
        }

        /**
         * Define el valor de la propiedad fldimportfile.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDIMPORTFILE(String value) {
            this.fldimportfile = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG12() {
            return fldtag12;
        }

        /**
         * Define el valor de la propiedad fldtag12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG12(String value) {
            this.fldtag12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtagop12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAGOP12() {
            return fldtagop12;
        }

        /**
         * Define el valor de la propiedad fldtagop12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAGOP12(String value) {
            this.fldtagop12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag21.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG21() {
            return fldtag21;
        }

        /**
         * Define el valor de la propiedad fldtag21.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG21(String value) {
            this.fldtag21 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag25.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG25() {
            return fldtag25;
        }

        /**
         * Define el valor de la propiedad fldtag25.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG25(String value) {
            this.fldtag25 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag20A.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG20A() {
            return fldtag20A;
        }

        /**
         * Define el valor de la propiedad fldtag20A.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG20A(String value) {
            this.fldtag20A = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag32DATE.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDTAG32DATE() {
            return fldtag32DATE;
        }

        /**
         * Define el valor de la propiedad fldtag32DATE.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDTAG32DATE(XMLGregorianCalendar value) {
            this.fldtag32DATE = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag32CCY.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG32CCY() {
            return fldtag32CCY;
        }

        /**
         * Define el valor de la propiedad fldtag32CCY.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG32CCY(String value) {
            this.fldtag32CCY = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag32AMOUNT.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDTAG32AMOUNT() {
            return fldtag32AMOUNT;
        }

        /**
         * Define el valor de la propiedad fldtag32AMOUNT.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDTAG32AMOUNT(BigDecimal value) {
            this.fldtag32AMOUNT = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag32OPT.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG32OPT() {
            return fldtag32OPT;
        }

        /**
         * Define el valor de la propiedad fldtag32OPT.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG32OPT(String value) {
            this.fldtag32OPT = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag52PARTYID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG52PARTYID() {
            return fldtag52PARTYID;
        }

        /**
         * Define el valor de la propiedad fldtag52PARTYID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG52PARTYID(String value) {
            this.fldtag52PARTYID = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag52BICORNA.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG52BICORNA() {
            return fldtag52BICORNA;
        }

        /**
         * Define el valor de la propiedad fldtag52BICORNA.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG52BICORNA(String value) {
            this.fldtag52BICORNA = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag71BLINE1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG71BLINE1() {
            return fldtag71BLINE1;
        }

        /**
         * Define el valor de la propiedad fldtag71BLINE1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG71BLINE1(String value) {
            this.fldtag71BLINE1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag71BLINE2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG71BLINE2() {
            return fldtag71BLINE2;
        }

        /**
         * Define el valor de la propiedad fldtag71BLINE2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG71BLINE2(String value) {
            this.fldtag71BLINE2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag71BLINE3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG71BLINE3() {
            return fldtag71BLINE3;
        }

        /**
         * Define el valor de la propiedad fldtag71BLINE3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG71BLINE3(String value) {
            this.fldtag71BLINE3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag71BLINE4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG71BLINE4() {
            return fldtag71BLINE4;
        }

        /**
         * Define el valor de la propiedad fldtag71BLINE4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG71BLINE4(String value) {
            this.fldtag71BLINE4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag71BLINE5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG71BLINE5() {
            return fldtag71BLINE5;
        }

        /**
         * Define el valor de la propiedad fldtag71BLINE5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG71BLINE5(String value) {
            this.fldtag71BLINE5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag71BLINE6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG71BLINE6() {
            return fldtag71BLINE6;
        }

        /**
         * Define el valor de la propiedad fldtag71BLINE6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG71BLINE6(String value) {
            this.fldtag71BLINE6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag72LINE1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG72LINE1() {
            return fldtag72LINE1;
        }

        /**
         * Define el valor de la propiedad fldtag72LINE1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG72LINE1(String value) {
            this.fldtag72LINE1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag72LINE2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG72LINE2() {
            return fldtag72LINE2;
        }

        /**
         * Define el valor de la propiedad fldtag72LINE2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG72LINE2(String value) {
            this.fldtag72LINE2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag72LINE3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG72LINE3() {
            return fldtag72LINE3;
        }

        /**
         * Define el valor de la propiedad fldtag72LINE3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG72LINE3(String value) {
            this.fldtag72LINE3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag72LINE4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG72LINE4() {
            return fldtag72LINE4;
        }

        /**
         * Define el valor de la propiedad fldtag72LINE4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG72LINE4(String value) {
            this.fldtag72LINE4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag72LINE5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG72LINE5() {
            return fldtag72LINE5;
        }

        /**
         * Define el valor de la propiedad fldtag72LINE5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG72LINE5(String value) {
            this.fldtag72LINE5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag72LINE6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG72LINE6() {
            return fldtag72LINE6;
        }

        /**
         * Define el valor de la propiedad fldtag72LINE6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG72LINE6(String value) {
            this.fldtag72LINE6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag57PARTYID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG57PARTYID() {
            return fldtag57PARTYID;
        }

        /**
         * Define el valor de la propiedad fldtag57PARTYID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG57PARTYID(String value) {
            this.fldtag57PARTYID = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag57BICORLOCORNA.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG57BICORLOCORNA() {
            return fldtag57BICORLOCORNA;
        }

        /**
         * Define el valor de la propiedad fldtag57BICORLOCORNA.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG57BICORLOCORNA(String value) {
            this.fldtag57BICORLOCORNA = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag11MTNO.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDTAG11MTNO() {
            return fldtag11MTNO;
        }

        /**
         * Define el valor de la propiedad fldtag11MTNO.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDTAG11MTNO(BigDecimal value) {
            this.fldtag11MTNO = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag11DATE.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDTAG11DATE() {
            return fldtag11DATE;
        }

        /**
         * Define el valor de la propiedad fldtag11DATE.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDTAG11DATE(XMLGregorianCalendar value) {
            this.fldtag11DATE = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag11SESSIONNO.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDTAG11SESSIONNO() {
            return fldtag11SESSIONNO;
        }

        /**
         * Define el valor de la propiedad fldtag11SESSIONNO.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDTAG11SESSIONNO(BigDecimal value) {
            this.fldtag11SESSIONNO = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag11ISN.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDTAG11ISN() {
            return fldtag11ISN;
        }

        /**
         * Define el valor de la propiedad fldtag11ISN.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDTAG11ISN(BigDecimal value) {
            this.fldtag11ISN = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag11OPT.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG11OPT() {
            return fldtag11OPT;
        }

        /**
         * Define el valor de la propiedad fldtag11OPT.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG11OPT(String value) {
            this.fldtag11OPT = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag75LINE1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG75LINE1() {
            return fldtag75LINE1;
        }

        /**
         * Define el valor de la propiedad fldtag75LINE1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG75LINE1(String value) {
            this.fldtag75LINE1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag75LINE2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG75LINE2() {
            return fldtag75LINE2;
        }

        /**
         * Define el valor de la propiedad fldtag75LINE2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG75LINE2(String value) {
            this.fldtag75LINE2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag75LINE3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG75LINE3() {
            return fldtag75LINE3;
        }

        /**
         * Define el valor de la propiedad fldtag75LINE3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG75LINE3(String value) {
            this.fldtag75LINE3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag75LINE4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG75LINE4() {
            return fldtag75LINE4;
        }

        /**
         * Define el valor de la propiedad fldtag75LINE4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG75LINE4(String value) {
            this.fldtag75LINE4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag75LINE5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG75LINE5() {
            return fldtag75LINE5;
        }

        /**
         * Define el valor de la propiedad fldtag75LINE5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG75LINE5(String value) {
            this.fldtag75LINE5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag75LINE6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG75LINE6() {
            return fldtag75LINE6;
        }

        /**
         * Define el valor de la propiedad fldtag75LINE6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG75LINE6(String value) {
            this.fldtag75LINE6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag77ANARRATIVE.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG77ANARRATIVE() {
            return fldtag77ANARRATIVE;
        }

        /**
         * Define el valor de la propiedad fldtag77ANARRATIVE.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG77ANARRATIVE(String value) {
            this.fldtag77ANARRATIVE = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag79NARRATIVE.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG79NARRATIVE() {
            return fldtag79NARRATIVE;
        }

        /**
         * Define el valor de la propiedad fldtag79NARRATIVE.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG79NARRATIVE(String value) {
            this.fldtag79NARRATIVE = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag76LINE1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG76LINE1() {
            return fldtag76LINE1;
        }

        /**
         * Define el valor de la propiedad fldtag76LINE1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG76LINE1(String value) {
            this.fldtag76LINE1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag76LINE2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG76LINE2() {
            return fldtag76LINE2;
        }

        /**
         * Define el valor de la propiedad fldtag76LINE2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG76LINE2(String value) {
            this.fldtag76LINE2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag76LINE3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG76LINE3() {
            return fldtag76LINE3;
        }

        /**
         * Define el valor de la propiedad fldtag76LINE3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG76LINE3(String value) {
            this.fldtag76LINE3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag76LINE4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG76LINE4() {
            return fldtag76LINE4;
        }

        /**
         * Define el valor de la propiedad fldtag76LINE4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG76LINE4(String value) {
            this.fldtag76LINE4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag76LINE5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG76LINE5() {
            return fldtag76LINE5;
        }

        /**
         * Define el valor de la propiedad fldtag76LINE5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG76LINE5(String value) {
            this.fldtag76LINE5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag76LINE6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG76LINE6() {
            return fldtag76LINE6;
        }

        /**
         * Define el valor de la propiedad fldtag76LINE6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG76LINE6(String value) {
            this.fldtag76LINE6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag77ETEXT1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG77ETEXT1() {
            return fldtag77ETEXT1;
        }

        /**
         * Define el valor de la propiedad fldtag77ETEXT1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG77ETEXT1(String value) {
            this.fldtag77ETEXT1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag77ETEXT2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG77ETEXT2() {
            return fldtag77ETEXT2;
        }

        /**
         * Define el valor de la propiedad fldtag77ETEXT2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG77ETEXT2(String value) {
            this.fldtag77ETEXT2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtagcopy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAGCOPY() {
            return fldtagcopy;
        }

        /**
         * Define el valor de la propiedad fldtagcopy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAGCOPY(String value) {
            this.fldtagcopy = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag12SUBMSGTYPE.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDTAG12SUBMSGTYPE() {
            return fldtag12SUBMSGTYPE;
        }

        /**
         * Define el valor de la propiedad fldtag12SUBMSGTYPE.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDTAG12SUBMSGTYPE(BigDecimal value) {
            this.fldtag12SUBMSGTYPE = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtemplateid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTEMPLATEID() {
            return fldtemplateid;
        }

        /**
         * Define el valor de la propiedad fldtemplateid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTEMPLATEID(String value) {
            this.fldtemplateid = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag23HVALUE.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG23HVALUE() {
            return fldtag23HVALUE;
        }

        /**
         * Define el valor de la propiedad fldtag23HVALUE.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG23HVALUE(String value) {
            this.fldtag23HVALUE = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag79NARRATIVE2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG79NARRATIVE2() {
            return fldtag79NARRATIVE2;
        }

        /**
         * Define el valor de la propiedad fldtag79NARRATIVE2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG79NARRATIVE2(String value) {
            this.fldtag79NARRATIVE2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag79NARRATIVE3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG79NARRATIVE3() {
            return fldtag79NARRATIVE3;
        }

        /**
         * Define el valor de la propiedad fldtag79NARRATIVE3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG79NARRATIVE3(String value) {
            this.fldtag79NARRATIVE3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag79NARRATIVE4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG79NARRATIVE4() {
            return fldtag79NARRATIVE4;
        }

        /**
         * Define el valor de la propiedad fldtag79NARRATIVE4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG79NARRATIVE4(String value) {
            this.fldtag79NARRATIVE4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldtag79NARRATIVE5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG79NARRATIVE5() {
            return fldtag79NARRATIVE5;
        }

        /**
         * Define el valor de la propiedad fldtag79NARRATIVE5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG79NARRATIVE5(String value) {
            this.fldtag79NARRATIVE5 = value;
        }

    }

}
