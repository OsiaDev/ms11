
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
 * <p>Clase Java para Bcctrprf-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Bcctrprf-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTRERNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CNTRPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOAN_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LINE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REFRATETP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MATACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRIDGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CYSTALTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COLL_TO_BE_LIQD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIQDCHGLCCOM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="BILL_AMT_CRYSTALLIZED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BILLOS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RATECDPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAXRATVAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MINRTVAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PMNTMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANVALDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Bcprefdet" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UDEDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Bcloanlimits" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BCREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKAGE_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKEDREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Bcctrprf-Full-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "contrerno",
    "contractcurrency",
    "esn",
    "cntrparty",
    "prd",
    "loancurrency",
    "tenor",
    "units",
    "line",
    "rtcd",
    "exchrt",
    "refratetp",
    "matacc",
    "bridgl",
    "cystaltyp",
    "colltobeliqd",
    "liqdchglccom",
    "matdt",
    "billamtcrystallized",
    "billos",
    "ratecdpref",
    "maxratvar",
    "minrtvar",
    "pmntmd",
    "draccbrn",
    "drprodac",
    "craccbrn",
    "crprodac",
    "loanvaldate",
    "orgexchrate",
    "bcprefdet",
    "bcloanlimits"
})
public class BcctrprfFullType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "CONTRERNO")
    protected String contrerno;
    @XmlElement(name = "CONTRACT_CURRENCY")
    protected String contractcurrency;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "CNTRPARTY")
    protected String cntrparty;
    @XmlElement(name = "PRD")
    protected String prd;
    @XmlElement(name = "LOAN_CURRENCY")
    protected String loancurrency;
    @XmlElement(name = "TENOR")
    protected BigDecimal tenor;
    @XmlElement(name = "UNITS")
    protected String units;
    @XmlElement(name = "LINE")
    protected String line;
    @XmlElement(name = "RTCD")
    protected String rtcd;
    @XmlElement(name = "EXCHRT")
    protected BigDecimal exchrt;
    @XmlElement(name = "REFRATETP")
    protected String refratetp;
    @XmlElement(name = "MATACC")
    protected String matacc;
    @XmlElement(name = "BRIDGL")
    protected String bridgl;
    @XmlElement(name = "CYSTALTYP")
    protected String cystaltyp;
    @XmlElement(name = "COLL_TO_BE_LIQD")
    protected BigDecimal colltobeliqd;
    @XmlElement(name = "LIQDCHGLCCOM")
    protected String liqdchglccom;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "BILL_AMT_CRYSTALLIZED")
    protected BigDecimal billamtcrystallized;
    @XmlElement(name = "BILLOS")
    protected BigDecimal billos;
    @XmlElement(name = "RATECDPREF")
    protected String ratecdpref;
    @XmlElement(name = "MAXRATVAR")
    protected BigDecimal maxratvar;
    @XmlElement(name = "MINRTVAR")
    protected BigDecimal minrtvar;
    @XmlElement(name = "PMNTMD")
    protected String pmntmd;
    @XmlElement(name = "DRACCBRN")
    protected String draccbrn;
    @XmlElement(name = "DRPRODAC")
    protected String drprodac;
    @XmlElement(name = "CRACCBRN")
    protected String craccbrn;
    @XmlElement(name = "CRPRODAC")
    protected String crprodac;
    @XmlElement(name = "LOANVALDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar loanvaldate;
    @XmlElement(name = "ORGEXCHRATE")
    protected BigDecimal orgexchrate;
    @XmlElement(name = "Bcprefdet")
    protected List<BcctrprfFullType.Bcprefdet> bcprefdet;
    @XmlElement(name = "Bcloanlimits")
    protected List<BcctrprfFullType.Bcloanlimits> bcloanlimits;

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
     * Obtiene el valor de la propiedad latevnseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATEVNSEQNO() {
        return latevnseqno;
    }

    /**
     * Define el valor de la propiedad latevnseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATEVNSEQNO(BigDecimal value) {
        this.latevnseqno = value;
    }

    /**
     * Obtiene el valor de la propiedad contrerno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRERNO() {
        return contrerno;
    }

    /**
     * Define el valor de la propiedad contrerno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRERNO(String value) {
        this.contrerno = value;
    }

    /**
     * Obtiene el valor de la propiedad contractcurrency.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTCURRENCY() {
        return contractcurrency;
    }

    /**
     * Define el valor de la propiedad contractcurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTCURRENCY(String value) {
        this.contractcurrency = value;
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
     * Obtiene el valor de la propiedad cntrparty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCNTRPARTY() {
        return cntrparty;
    }

    /**
     * Define el valor de la propiedad cntrparty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCNTRPARTY(String value) {
        this.cntrparty = value;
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
     * Obtiene el valor de la propiedad loancurrency.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANCURRENCY() {
        return loancurrency;
    }

    /**
     * Define el valor de la propiedad loancurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANCURRENCY(String value) {
        this.loancurrency = value;
    }

    /**
     * Obtiene el valor de la propiedad tenor.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTENOR() {
        return tenor;
    }

    /**
     * Define el valor de la propiedad tenor.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTENOR(BigDecimal value) {
        this.tenor = value;
    }

    /**
     * Obtiene el valor de la propiedad units.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUNITS() {
        return units;
    }

    /**
     * Define el valor de la propiedad units.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUNITS(String value) {
        this.units = value;
    }

    /**
     * Obtiene el valor de la propiedad line.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINE() {
        return line;
    }

    /**
     * Define el valor de la propiedad line.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINE(String value) {
        this.line = value;
    }

    /**
     * Obtiene el valor de la propiedad rtcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRTCD() {
        return rtcd;
    }

    /**
     * Define el valor de la propiedad rtcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRTCD(String value) {
        this.rtcd = value;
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
     * Obtiene el valor de la propiedad refratetp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFRATETP() {
        return refratetp;
    }

    /**
     * Define el valor de la propiedad refratetp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFRATETP(String value) {
        this.refratetp = value;
    }

    /**
     * Obtiene el valor de la propiedad matacc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMATACC() {
        return matacc;
    }

    /**
     * Define el valor de la propiedad matacc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMATACC(String value) {
        this.matacc = value;
    }

    /**
     * Obtiene el valor de la propiedad bridgl.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRIDGL() {
        return bridgl;
    }

    /**
     * Define el valor de la propiedad bridgl.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRIDGL(String value) {
        this.bridgl = value;
    }

    /**
     * Obtiene el valor de la propiedad cystaltyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCYSTALTYP() {
        return cystaltyp;
    }

    /**
     * Define el valor de la propiedad cystaltyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCYSTALTYP(String value) {
        this.cystaltyp = value;
    }

    /**
     * Obtiene el valor de la propiedad colltobeliqd.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCOLLTOBELIQD() {
        return colltobeliqd;
    }

    /**
     * Define el valor de la propiedad colltobeliqd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCOLLTOBELIQD(BigDecimal value) {
        this.colltobeliqd = value;
    }

    /**
     * Obtiene el valor de la propiedad liqdchglccom.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDCHGLCCOM() {
        return liqdchglccom;
    }

    /**
     * Define el valor de la propiedad liqdchglccom.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDCHGLCCOM(String value) {
        this.liqdchglccom = value;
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
     * Obtiene el valor de la propiedad billamtcrystallized.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBILLAMTCRYSTALLIZED() {
        return billamtcrystallized;
    }

    /**
     * Define el valor de la propiedad billamtcrystallized.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBILLAMTCRYSTALLIZED(BigDecimal value) {
        this.billamtcrystallized = value;
    }

    /**
     * Obtiene el valor de la propiedad billos.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBILLOS() {
        return billos;
    }

    /**
     * Define el valor de la propiedad billos.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBILLOS(BigDecimal value) {
        this.billos = value;
    }

    /**
     * Obtiene el valor de la propiedad ratecdpref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECDPREF() {
        return ratecdpref;
    }

    /**
     * Define el valor de la propiedad ratecdpref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECDPREF(String value) {
        this.ratecdpref = value;
    }

    /**
     * Obtiene el valor de la propiedad maxratvar.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXRATVAR() {
        return maxratvar;
    }

    /**
     * Define el valor de la propiedad maxratvar.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXRATVAR(BigDecimal value) {
        this.maxratvar = value;
    }

    /**
     * Obtiene el valor de la propiedad minrtvar.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINRTVAR() {
        return minrtvar;
    }

    /**
     * Define el valor de la propiedad minrtvar.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINRTVAR(BigDecimal value) {
        this.minrtvar = value;
    }

    /**
     * Obtiene el valor de la propiedad pmntmd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPMNTMD() {
        return pmntmd;
    }

    /**
     * Define el valor de la propiedad pmntmd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPMNTMD(String value) {
        this.pmntmd = value;
    }

    /**
     * Obtiene el valor de la propiedad draccbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACCBRN() {
        return draccbrn;
    }

    /**
     * Define el valor de la propiedad draccbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACCBRN(String value) {
        this.draccbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad drprodac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRPRODAC() {
        return drprodac;
    }

    /**
     * Define el valor de la propiedad drprodac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRPRODAC(String value) {
        this.drprodac = value;
    }

    /**
     * Obtiene el valor de la propiedad craccbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRACCBRN() {
        return craccbrn;
    }

    /**
     * Define el valor de la propiedad craccbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRACCBRN(String value) {
        this.craccbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad crprodac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRPRODAC() {
        return crprodac;
    }

    /**
     * Define el valor de la propiedad crprodac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRPRODAC(String value) {
        this.crprodac = value;
    }

    /**
     * Obtiene el valor de la propiedad loanvaldate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLOANVALDATE() {
        return loanvaldate;
    }

    /**
     * Define el valor de la propiedad loanvaldate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLOANVALDATE(XMLGregorianCalendar value) {
        this.loanvaldate = value;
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
     * Gets the value of the bcprefdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the bcprefdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBcprefdet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BcctrprfFullType.Bcprefdet }
     * 
     * 
     * @return
     *     The value of the bcprefdet property.
     */
    public List<BcctrprfFullType.Bcprefdet> getBcprefdet() {
        if (bcprefdet == null) {
            bcprefdet = new ArrayList<>();
        }
        return this.bcprefdet;
    }

    /**
     * Gets the value of the bcloanlimits property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the bcloanlimits property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBcloanlimits().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BcctrprfFullType.Bcloanlimits }
     * 
     * 
     * @return
     *     The value of the bcloanlimits property.
     */
    public List<BcctrprfFullType.Bcloanlimits> getBcloanlimits() {
        if (bcloanlimits == null) {
            bcloanlimits = new ArrayList<>();
        }
        return this.bcloanlimits;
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
     *         <element name="BCREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKAGE_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKEDREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "bcrefno",
        "eventseqno",
        "limitamount",
        "linkagepercentage",
        "linkageseqno",
        "linkagetype",
        "linkedrefnum"
    })
    public static class Bcloanlimits {

        @XmlElement(name = "BCREFNO")
        protected String bcrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "LIMIT_AMOUNT")
        protected BigDecimal limitamount;
        @XmlElement(name = "LINKAGE_PERCENTAGE")
        protected BigDecimal linkagepercentage;
        @XmlElement(name = "LINKAGE_SEQ_NO")
        protected BigDecimal linkageseqno;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKEDREFNUM")
        protected String linkedrefnum;

        /**
         * Obtiene el valor de la propiedad bcrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBCREFNO() {
            return bcrefno;
        }

        /**
         * Define el valor de la propiedad bcrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBCREFNO(String value) {
            this.bcrefno = value;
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
         * Obtiene el valor de la propiedad limitamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIMITAMOUNT() {
            return limitamount;
        }

        /**
         * Define el valor de la propiedad limitamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIMITAMOUNT(BigDecimal value) {
            this.limitamount = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagepercentage.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAGEPERCENTAGE() {
            return linkagepercentage;
        }

        /**
         * Define el valor de la propiedad linkagepercentage.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAGEPERCENTAGE(BigDecimal value) {
            this.linkagepercentage = value;
        }

        /**
         * Obtiene el valor de la propiedad linkageseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAGESEQNO() {
            return linkageseqno;
        }

        /**
         * Define el valor de la propiedad linkageseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAGESEQNO(BigDecimal value) {
            this.linkageseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYPE() {
            return linkagetype;
        }

        /**
         * Define el valor de la propiedad linkagetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYPE(String value) {
            this.linkagetype = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedrefnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFNUM() {
            return linkedrefnum;
        }

        /**
         * Define el valor de la propiedad linkedrefnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFNUM(String value) {
            this.linkedrefnum = value;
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
     *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTBASIS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UDEDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "ratecode",
        "usage",
        "intbasis",
        "splamt",
        "intrt",
        "intsprd",
        "udedescr"
    })
    public static class Bcprefdet {

        @XmlElement(name = "UDEID")
        protected String udeid;
        @XmlElement(name = "RATECODE")
        protected String ratecode;
        @XmlElement(name = "USAGE")
        protected String usage;
        @XmlElement(name = "INTBASIS")
        protected BigDecimal intbasis;
        @XmlElement(name = "SPLAMT")
        protected BigDecimal splamt;
        @XmlElement(name = "INTRT")
        protected BigDecimal intrt;
        @XmlElement(name = "INTSPRD")
        protected BigDecimal intsprd;
        @XmlElement(name = "UDEDESCR")
        protected String udedescr;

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
         * Obtiene el valor de la propiedad usage.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSAGE() {
            return usage;
        }

        /**
         * Define el valor de la propiedad usage.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSAGE(String value) {
            this.usage = value;
        }

        /**
         * Obtiene el valor de la propiedad intbasis.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTBASIS() {
            return intbasis;
        }

        /**
         * Define el valor de la propiedad intbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTBASIS(BigDecimal value) {
            this.intbasis = value;
        }

        /**
         * Obtiene el valor de la propiedad splamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLAMT() {
            return splamt;
        }

        /**
         * Define el valor de la propiedad splamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLAMT(BigDecimal value) {
            this.splamt = value;
        }

        /**
         * Obtiene el valor de la propiedad intrt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTRT() {
            return intrt;
        }

        /**
         * Define el valor de la propiedad intrt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTRT(BigDecimal value) {
            this.intrt = value;
        }

        /**
         * Obtiene el valor de la propiedad intsprd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINTSPRD() {
            return intsprd;
        }

        /**
         * Define el valor de la propiedad intsprd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINTSPRD(BigDecimal value) {
            this.intsprd = value;
        }

        /**
         * Obtiene el valor de la propiedad udedescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEDESCR() {
            return udedescr;
        }

        /**
         * Define el valor de la propiedad udedescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEDESCR(String value) {
            this.udedescr = value;
        }

    }

}
