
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
 * <p>Clase Java para GuaranteesTransfer-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteesTransfer-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TRANSAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TRANSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NEWEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TOGUUSERREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFGOOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNOGOOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFSHIP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNOSHIP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFLOG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SNCK_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SNC_CHK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Parties-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SLNOPARTY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PARTYTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CNTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYDESCM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Document-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFDOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SLNODOC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORIGINALRQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOCOPIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NOORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Clause-Deatils" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONREFCLAUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SLNOCLAUSE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CLAUSECOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Transfer-Limits" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABILITY_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Limits1" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Advices" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Ffts" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SINGLEFFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Trfr-Goods-Mas" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NUM_FIELD9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRE_ADVICE_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Trfr-Goods-Det" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ORIG_NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ORIG_PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Full-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Full-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Full-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Full-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Full-Type" minOccurs="0"/>
 *         <element name="ComnmsgMaster" type="{http://fcubs.ofss.com/service/OBTFLCService}ComnGrpMsg-Full-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteesTransfer-Full-Type", propOrder = {
    "frmref",
    "latevnseqno",
    "latverno",
    "toref",
    "slno",
    "transamt",
    "transdt",
    "newexpdt",
    "toguuserref",
    "contrefno",
    "curavl",
    "conrefgood",
    "slnogood",
    "conrefship",
    "slnoship",
    "conreflog",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "txnstat",
    "authstat",
    "snckstat",
    "lastsncchkdate",
    "remarks",
    "ancmsg",
    "ancmsgfunction",
    "partiesDetails",
    "documentDetails",
    "transferLimits",
    "limits1",
    "advices",
    "trfrGoodsMas",
    "charges",
    "settlements",
    "txnFldMaster",
    "taxes",
    "remarksMain",
    "comnmsgMaster",
    "instruction"
})
public class GuaranteesTransferFullType {

    @XmlElement(name = "FRMREF", required = true)
    protected String frmref;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "TOREF")
    protected String toref;
    @XmlElement(name = "SLNO")
    protected BigDecimal slno;
    @XmlElement(name = "TRANSAMT")
    protected BigDecimal transamt;
    @XmlElement(name = "TRANSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar transdt;
    @XmlElement(name = "NEWEXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar newexpdt;
    @XmlElement(name = "TOGUUSERREF")
    protected String toguuserref;
    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "CURAVL")
    protected BigDecimal curavl;
    @XmlElement(name = "CONREFGOOD")
    protected String conrefgood;
    @XmlElement(name = "SLNOGOOD")
    protected BigDecimal slnogood;
    @XmlElement(name = "CONREFSHIP")
    protected String conrefship;
    @XmlElement(name = "SLNOSHIP")
    protected BigDecimal slnoship;
    @XmlElement(name = "CONREFLOG")
    protected String conreflog;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "SNCK_STAT")
    protected String snckstat;
    @XmlElement(name = "LAST_SNC_CHK_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastsncchkdate;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "Parties-Details")
    protected List<GuaranteesTransferFullType.PartiesDetails> partiesDetails;
    @XmlElement(name = "Document-Details")
    protected List<GuaranteesTransferFullType.DocumentDetails> documentDetails;
    @XmlElement(name = "Transfer-Limits")
    protected List<GuaranteesTransferFullType.TransferLimits> transferLimits;
    @XmlElement(name = "Limits1")
    protected GuaranteesTransferFullType.Limits1 limits1;
    @XmlElement(name = "Advices")
    protected List<GuaranteesTransferFullType.Advices> advices;
    @XmlElement(name = "Trfr-Goods-Mas")
    protected GuaranteesTransferFullType.TrfrGoodsMas trfrGoodsMas;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsFullType charges;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsFullType settlements;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFFullType txnFldMaster;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsFullType remarksMain;
    @XmlElement(name = "ComnmsgMaster")
    protected ComnGrpMsgFullType comnmsgMaster;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsFullType instruction;

    /**
     * Obtiene el valor de la propiedad frmref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFRMREF() {
        return frmref;
    }

    /**
     * Define el valor de la propiedad frmref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFRMREF(String value) {
        this.frmref = value;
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
     * Obtiene el valor de la propiedad latverno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATVERNO() {
        return latverno;
    }

    /**
     * Define el valor de la propiedad latverno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATVERNO(BigDecimal value) {
        this.latverno = value;
    }

    /**
     * Obtiene el valor de la propiedad toref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOREF() {
        return toref;
    }

    /**
     * Define el valor de la propiedad toref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOREF(String value) {
        this.toref = value;
    }

    /**
     * Obtiene el valor de la propiedad slno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSLNO() {
        return slno;
    }

    /**
     * Define el valor de la propiedad slno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSLNO(BigDecimal value) {
        this.slno = value;
    }

    /**
     * Obtiene el valor de la propiedad transamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTRANSAMT() {
        return transamt;
    }

    /**
     * Define el valor de la propiedad transamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTRANSAMT(BigDecimal value) {
        this.transamt = value;
    }

    /**
     * Obtiene el valor de la propiedad transdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTRANSDT() {
        return transdt;
    }

    /**
     * Define el valor de la propiedad transdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTRANSDT(XMLGregorianCalendar value) {
        this.transdt = value;
    }

    /**
     * Obtiene el valor de la propiedad newexpdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEWEXPDT() {
        return newexpdt;
    }

    /**
     * Define el valor de la propiedad newexpdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEWEXPDT(XMLGregorianCalendar value) {
        this.newexpdt = value;
    }

    /**
     * Obtiene el valor de la propiedad toguuserref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOGUUSERREF() {
        return toguuserref;
    }

    /**
     * Define el valor de la propiedad toguuserref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOGUUSERREF(String value) {
        this.toguuserref = value;
    }

    /**
     * Obtiene el valor de la propiedad contrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFNO() {
        return contrefno;
    }

    /**
     * Define el valor de la propiedad contrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFNO(String value) {
        this.contrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad curavl.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCURAVL() {
        return curavl;
    }

    /**
     * Define el valor de la propiedad curavl.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCURAVL(BigDecimal value) {
        this.curavl = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefgood.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFGOOD() {
        return conrefgood;
    }

    /**
     * Define el valor de la propiedad conrefgood.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFGOOD(String value) {
        this.conrefgood = value;
    }

    /**
     * Obtiene el valor de la propiedad slnogood.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSLNOGOOD() {
        return slnogood;
    }

    /**
     * Define el valor de la propiedad slnogood.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSLNOGOOD(BigDecimal value) {
        this.slnogood = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefship.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFSHIP() {
        return conrefship;
    }

    /**
     * Define el valor de la propiedad conrefship.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFSHIP(String value) {
        this.conrefship = value;
    }

    /**
     * Obtiene el valor de la propiedad slnoship.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSLNOSHIP() {
        return slnoship;
    }

    /**
     * Define el valor de la propiedad slnoship.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSLNOSHIP(BigDecimal value) {
        this.slnoship = value;
    }

    /**
     * Obtiene el valor de la propiedad conreflog.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFLOG() {
        return conreflog;
    }

    /**
     * Define el valor de la propiedad conreflog.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFLOG(String value) {
        this.conreflog = value;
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
     * Obtiene el valor de la propiedad snckstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSNCKSTAT() {
        return snckstat;
    }

    /**
     * Define el valor de la propiedad snckstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSNCKSTAT(String value) {
        this.snckstat = value;
    }

    /**
     * Obtiene el valor de la propiedad lastsncchkdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTSNCCHKDATE() {
        return lastsncchkdate;
    }

    /**
     * Define el valor de la propiedad lastsncchkdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTSNCCHKDATE(XMLGregorianCalendar value) {
        this.lastsncchkdate = value;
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
     * Obtiene el valor de la propiedad ancmsg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANCMSG() {
        return ancmsg;
    }

    /**
     * Define el valor de la propiedad ancmsg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANCMSG(String value) {
        this.ancmsg = value;
    }

    /**
     * Obtiene el valor de la propiedad ancmsgfunction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANCMSGFUNCTION() {
        return ancmsgfunction;
    }

    /**
     * Define el valor de la propiedad ancmsgfunction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANCMSGFUNCTION(String value) {
        this.ancmsgfunction = value;
    }

    /**
     * Gets the value of the partiesDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the partiesDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPartiesDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferFullType.PartiesDetails }
     * 
     * 
     * @return
     *     The value of the partiesDetails property.
     */
    public List<GuaranteesTransferFullType.PartiesDetails> getPartiesDetails() {
        if (partiesDetails == null) {
            partiesDetails = new ArrayList<>();
        }
        return this.partiesDetails;
    }

    /**
     * Gets the value of the documentDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the documentDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocumentDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferFullType.DocumentDetails }
     * 
     * 
     * @return
     *     The value of the documentDetails property.
     */
    public List<GuaranteesTransferFullType.DocumentDetails> getDocumentDetails() {
        if (documentDetails == null) {
            documentDetails = new ArrayList<>();
        }
        return this.documentDetails;
    }

    /**
     * Gets the value of the transferLimits property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the transferLimits property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransferLimits().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferFullType.TransferLimits }
     * 
     * 
     * @return
     *     The value of the transferLimits property.
     */
    public List<GuaranteesTransferFullType.TransferLimits> getTransferLimits() {
        if (transferLimits == null) {
            transferLimits = new ArrayList<>();
        }
        return this.transferLimits;
    }

    /**
     * Obtiene el valor de la propiedad limits1.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteesTransferFullType.Limits1 }
     *     
     */
    public GuaranteesTransferFullType.Limits1 getLimits1() {
        return limits1;
    }

    /**
     * Define el valor de la propiedad limits1.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteesTransferFullType.Limits1 }
     *     
     */
    public void setLimits1(GuaranteesTransferFullType.Limits1 value) {
        this.limits1 = value;
    }

    /**
     * Gets the value of the advices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the advices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<GuaranteesTransferFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Obtiene el valor de la propiedad trfrGoodsMas.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteesTransferFullType.TrfrGoodsMas }
     *     
     */
    public GuaranteesTransferFullType.TrfrGoodsMas getTrfrGoodsMas() {
        return trfrGoodsMas;
    }

    /**
     * Define el valor de la propiedad trfrGoodsMas.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteesTransferFullType.TrfrGoodsMas }
     *     
     */
    public void setTrfrGoodsMas(GuaranteesTransferFullType.TrfrGoodsMas value) {
        this.trfrGoodsMas = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsFullType }
     *     
     */
    public TFTxnChgDtlsFullType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsFullType }
     *     
     */
    public void setCharges(TFTxnChgDtlsFullType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsFullType }
     *     
     */
    public TFTxnSetlDtlsFullType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsFullType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsFullType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFFullType }
     *     
     */
    public CSCTFUDFFullType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFFullType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFFullType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxFullType }
     *     
     */
    public TxnTaxFullType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxFullType }
     *     
     */
    public void setTaxes(TxnTaxFullType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsFullType }
     *     
     */
    public RemarksDtlsFullType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsFullType }
     *     
     */
    public void setRemarksMain(RemarksDtlsFullType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad comnmsgMaster.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgFullType }
     *     
     */
    public ComnGrpMsgFullType getComnmsgMaster() {
        return comnmsgMaster;
    }

    /**
     * Define el valor de la propiedad comnmsgMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgFullType }
     *     
     */
    public void setComnmsgMaster(ComnGrpMsgFullType value) {
        this.comnmsgMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsFullType }
     *     
     */
    public TFContInsDtlsFullType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsFullType }
     *     
     */
    public void setInstruction(TFContInsDtlsFullType value) {
        this.instruction = value;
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
     *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Ffts" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SINGLEFFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "msgtype",
        "supress",
        "priority",
        "module",
        "prty",
        "medium",
        "prtyid",
        "prtyname",
        "chgreqd",
        "ffts"
    })
    public static class Advices {

        @XmlElement(name = "MSG_TYPE")
        protected String msgtype;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "MODULE")
        protected String module;
        @XmlElement(name = "PRTY")
        protected String prty;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PRTYID")
        protected String prtyid;
        @XmlElement(name = "PRTYNAME")
        protected String prtyname;
        @XmlElement(name = "CHG_REQD")
        protected String chgreqd;
        @XmlElement(name = "Ffts")
        protected List<GuaranteesTransferFullType.Advices.Ffts> ffts;

        /**
         * Obtiene el valor de la propiedad msgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYPE() {
            return msgtype;
        }

        /**
         * Define el valor de la propiedad msgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYPE(String value) {
            this.msgtype = value;
        }

        /**
         * Obtiene el valor de la propiedad supress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUPRESS() {
            return supress;
        }

        /**
         * Define el valor de la propiedad supress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUPRESS(String value) {
            this.supress = value;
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

        /**
         * Obtiene el valor de la propiedad module.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODULE() {
            return module;
        }

        /**
         * Define el valor de la propiedad module.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODULE(String value) {
            this.module = value;
        }

        /**
         * Obtiene el valor de la propiedad prty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTY() {
            return prty;
        }

        /**
         * Define el valor de la propiedad prty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTY(String value) {
            this.prty = value;
        }

        /**
         * Obtiene el valor de la propiedad medium.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDIUM() {
            return medium;
        }

        /**
         * Define el valor de la propiedad medium.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDIUM(String value) {
            this.medium = value;
        }

        /**
         * Obtiene el valor de la propiedad prtyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYID() {
            return prtyid;
        }

        /**
         * Define el valor de la propiedad prtyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYID(String value) {
            this.prtyid = value;
        }

        /**
         * Obtiene el valor de la propiedad prtyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYNAME() {
            return prtyname;
        }

        /**
         * Define el valor de la propiedad prtyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYNAME(String value) {
            this.prtyname = value;
        }

        /**
         * Obtiene el valor de la propiedad chgreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGREQD() {
            return chgreqd;
        }

        /**
         * Define el valor de la propiedad chgreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGREQD(String value) {
            this.chgreqd = value;
        }

        /**
         * Gets the value of the ffts property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the ffts property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFfts().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteesTransferFullType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<GuaranteesTransferFullType.Advices.Ffts> getFfts() {
            if (ffts == null) {
                ffts = new ArrayList<>();
            }
            return this.ffts;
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
         *         <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SINGLEFFT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "fftinscd",
            "fftinsdesc",
            "singlefft"
        })
        public static class Ffts {

            @XmlElement(name = "FFTINSCD")
            protected String fftinscd;
            @XmlElement(name = "FFTINSDESC")
            protected String fftinsdesc;
            @XmlElement(name = "SINGLEFFT")
            protected String singlefft;

            /**
             * Obtiene el valor de la propiedad fftinscd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFFTINSCD() {
                return fftinscd;
            }

            /**
             * Define el valor de la propiedad fftinscd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFFTINSCD(String value) {
                this.fftinscd = value;
            }

            /**
             * Obtiene el valor de la propiedad fftinsdesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFFTINSDESC() {
                return fftinsdesc;
            }

            /**
             * Define el valor de la propiedad fftinsdesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFFTINSDESC(String value) {
                this.fftinsdesc = value;
            }

            /**
             * Obtiene el valor de la propiedad singlefft.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSINGLEFFT() {
                return singlefft;
            }

            /**
             * Define el valor de la propiedad singlefft.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSINGLEFFT(String value) {
                this.singlefft = value;
            }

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
     *         <element name="CONREFDOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SLNODOC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORIGINALRQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOCOPIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NOORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Clause-Deatils" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONREFCLAUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SLNOCLAUSE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CLAUSECOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "conrefdoc",
        "slnodoc",
        "doccd",
        "doctp",
        "docdescr",
        "originalrqd",
        "nocopies",
        "nooriginal",
        "clauseDeatils"
    })
    public static class DocumentDetails {

        @XmlElement(name = "CONREFDOC")
        protected String conrefdoc;
        @XmlElement(name = "SLNODOC")
        protected BigDecimal slnodoc;
        @XmlElement(name = "DOCCD")
        protected String doccd;
        @XmlElement(name = "DOCTP")
        protected String doctp;
        @XmlElement(name = "DOCDESCR")
        protected String docdescr;
        @XmlElement(name = "ORIGINALRQD")
        protected String originalrqd;
        @XmlElement(name = "NOCOPIES")
        protected BigDecimal nocopies;
        @XmlElement(name = "NOORIGINAL")
        protected String nooriginal;
        @XmlElement(name = "Clause-Deatils")
        protected List<GuaranteesTransferFullType.DocumentDetails.ClauseDeatils> clauseDeatils;

        /**
         * Obtiene el valor de la propiedad conrefdoc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONREFDOC() {
            return conrefdoc;
        }

        /**
         * Define el valor de la propiedad conrefdoc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONREFDOC(String value) {
            this.conrefdoc = value;
        }

        /**
         * Obtiene el valor de la propiedad slnodoc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNODOC() {
            return slnodoc;
        }

        /**
         * Define el valor de la propiedad slnodoc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNODOC(BigDecimal value) {
            this.slnodoc = value;
        }

        /**
         * Obtiene el valor de la propiedad doccd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCCD() {
            return doccd;
        }

        /**
         * Define el valor de la propiedad doccd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCCD(String value) {
            this.doccd = value;
        }

        /**
         * Obtiene el valor de la propiedad doctp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCTP() {
            return doctp;
        }

        /**
         * Define el valor de la propiedad doctp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCTP(String value) {
            this.doctp = value;
        }

        /**
         * Obtiene el valor de la propiedad docdescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCDESCR() {
            return docdescr;
        }

        /**
         * Define el valor de la propiedad docdescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCDESCR(String value) {
            this.docdescr = value;
        }

        /**
         * Obtiene el valor de la propiedad originalrqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORIGINALRQD() {
            return originalrqd;
        }

        /**
         * Define el valor de la propiedad originalrqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORIGINALRQD(String value) {
            this.originalrqd = value;
        }

        /**
         * Obtiene el valor de la propiedad nocopies.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOCOPIES() {
            return nocopies;
        }

        /**
         * Define el valor de la propiedad nocopies.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOCOPIES(BigDecimal value) {
            this.nocopies = value;
        }

        /**
         * Obtiene el valor de la propiedad nooriginal.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOORIGINAL() {
            return nooriginal;
        }

        /**
         * Define el valor de la propiedad nooriginal.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOORIGINAL(String value) {
            this.nooriginal = value;
        }

        /**
         * Gets the value of the clauseDeatils property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clauseDeatils property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getClauseDeatils().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteesTransferFullType.DocumentDetails.ClauseDeatils }
         * 
         * 
         * @return
         *     The value of the clauseDeatils property.
         */
        public List<GuaranteesTransferFullType.DocumentDetails.ClauseDeatils> getClauseDeatils() {
            if (clauseDeatils == null) {
                clauseDeatils = new ArrayList<>();
            }
            return this.clauseDeatils;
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
         *         <element name="CONREFCLAUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SLNOCLAUSE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CLAUSECOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAUSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "conrefclause",
            "slnoclause",
            "clausecod",
            "clausdesc"
        })
        public static class ClauseDeatils {

            @XmlElement(name = "CONREFCLAUSE")
            protected String conrefclause;
            @XmlElement(name = "SLNOCLAUSE")
            protected BigDecimal slnoclause;
            @XmlElement(name = "CLAUSECOD")
            protected String clausecod;
            @XmlElement(name = "CLAUSDESC")
            protected String clausdesc;

            /**
             * Obtiene el valor de la propiedad conrefclause.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONREFCLAUSE() {
                return conrefclause;
            }

            /**
             * Define el valor de la propiedad conrefclause.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONREFCLAUSE(String value) {
                this.conrefclause = value;
            }

            /**
             * Obtiene el valor de la propiedad slnoclause.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSLNOCLAUSE() {
                return slnoclause;
            }

            /**
             * Define el valor de la propiedad slnoclause.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSLNOCLAUSE(BigDecimal value) {
                this.slnoclause = value;
            }

            /**
             * Obtiene el valor de la propiedad clausecod.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAUSECOD() {
                return clausecod;
            }

            /**
             * Define el valor de la propiedad clausecod.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAUSECOD(String value) {
                this.clausecod = value;
            }

            /**
             * Obtiene el valor de la propiedad clausdesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAUSDESC() {
                return clausdesc;
            }

            /**
             * Define el valor de la propiedad clausdesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAUSDESC(String value) {
                this.clausdesc = value;
            }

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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class Limits1 {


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
     *         <element name="CONREFPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SLNOPARTY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PARTYTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CNTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYDESCM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conrefparty",
        "slnoparty",
        "partytp",
        "partyid",
        "partyname",
        "addrs1",
        "addrs2",
        "addrs3",
        "addrs4",
        "lang",
        "cnty",
        "partydescm"
    })
    public static class PartiesDetails {

        @XmlElement(name = "CONREFPARTY")
        protected String conrefparty;
        @XmlElement(name = "SLNOPARTY")
        protected BigDecimal slnoparty;
        @XmlElement(name = "PARTYTP")
        protected String partytp;
        @XmlElement(name = "PARTYID")
        protected String partyid;
        @XmlElement(name = "PARTYNAME")
        protected String partyname;
        @XmlElement(name = "ADDRS1")
        protected String addrs1;
        @XmlElement(name = "ADDRS2")
        protected String addrs2;
        @XmlElement(name = "ADDRS3")
        protected String addrs3;
        @XmlElement(name = "ADDRS4")
        protected String addrs4;
        @XmlElement(name = "LANG")
        protected String lang;
        @XmlElement(name = "CNTY")
        protected String cnty;
        @XmlElement(name = "PARTYDESCM")
        protected String partydescm;

        /**
         * Obtiene el valor de la propiedad conrefparty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONREFPARTY() {
            return conrefparty;
        }

        /**
         * Define el valor de la propiedad conrefparty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONREFPARTY(String value) {
            this.conrefparty = value;
        }

        /**
         * Obtiene el valor de la propiedad slnoparty.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNOPARTY() {
            return slnoparty;
        }

        /**
         * Define el valor de la propiedad slnoparty.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNOPARTY(BigDecimal value) {
            this.slnoparty = value;
        }

        /**
         * Obtiene el valor de la propiedad partytp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTP() {
            return partytp;
        }

        /**
         * Define el valor de la propiedad partytp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTP(String value) {
            this.partytp = value;
        }

        /**
         * Obtiene el valor de la propiedad partyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYID() {
            return partyid;
        }

        /**
         * Define el valor de la propiedad partyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYID(String value) {
            this.partyid = value;
        }

        /**
         * Obtiene el valor de la propiedad partyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYNAME() {
            return partyname;
        }

        /**
         * Define el valor de la propiedad partyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYNAME(String value) {
            this.partyname = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS1() {
            return addrs1;
        }

        /**
         * Define el valor de la propiedad addrs1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS1(String value) {
            this.addrs1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS2() {
            return addrs2;
        }

        /**
         * Define el valor de la propiedad addrs2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS2(String value) {
            this.addrs2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS3() {
            return addrs3;
        }

        /**
         * Define el valor de la propiedad addrs3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS3(String value) {
            this.addrs3 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS4() {
            return addrs4;
        }

        /**
         * Define el valor de la propiedad addrs4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS4(String value) {
            this.addrs4 = value;
        }

        /**
         * Obtiene el valor de la propiedad lang.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLANG() {
            return lang;
        }

        /**
         * Define el valor de la propiedad lang.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLANG(String value) {
            this.lang = value;
        }

        /**
         * Obtiene el valor de la propiedad cnty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCNTY() {
            return cnty;
        }

        /**
         * Define el valor de la propiedad cnty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCNTY(String value) {
            this.cnty = value;
        }

        /**
         * Obtiene el valor de la propiedad partydescm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYDESCM() {
            return partydescm;
        }

        /**
         * Define el valor de la propiedad partydescm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYDESCM(String value) {
            this.partydescm = value;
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
     *         <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABILITY_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "partytyp",
        "limitamt",
        "amounttag",
        "custno",
        "linkagetype",
        "linkageperc",
        "linkedrefno",
        "liabilitynumber",
        "slno"
    })
    public static class TransferLimits {

        @XmlElement(name = "PARTYTYP")
        protected String partytyp;
        @XmlElement(name = "LIMITAMT")
        protected BigDecimal limitamt;
        @XmlElement(name = "AMOUNTTAG")
        protected String amounttag;
        @XmlElement(name = "CUSTNO")
        protected String custno;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKAGEPERC")
        protected BigDecimal linkageperc;
        @XmlElement(name = "LINKEDREFNO")
        protected String linkedrefno;
        @XmlElement(name = "LIABILITY_NUMBER")
        protected String liabilitynumber;
        @XmlElement(name = "SLNO")
        protected BigDecimal slno;

        /**
         * Obtiene el valor de la propiedad partytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTYP() {
            return partytyp;
        }

        /**
         * Define el valor de la propiedad partytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTYP(String value) {
            this.partytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad limitamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIMITAMT() {
            return limitamt;
        }

        /**
         * Define el valor de la propiedad limitamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIMITAMT(BigDecimal value) {
            this.limitamt = value;
        }

        /**
         * Obtiene el valor de la propiedad amounttag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTTAG() {
            return amounttag;
        }

        /**
         * Define el valor de la propiedad amounttag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTTAG(String value) {
            this.amounttag = value;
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
         * Obtiene el valor de la propiedad linkageperc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAGEPERC() {
            return linkageperc;
        }

        /**
         * Define el valor de la propiedad linkageperc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAGEPERC(BigDecimal value) {
            this.linkageperc = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFNO() {
            return linkedrefno;
        }

        /**
         * Define el valor de la propiedad linkedrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFNO(String value) {
            this.linkedrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad liabilitynumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABILITYNUMBER() {
            return liabilitynumber;
        }

        /**
         * Define el valor de la propiedad liabilitynumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABILITYNUMBER(String value) {
            this.liabilitynumber = value;
        }

        /**
         * Obtiene el valor de la propiedad slno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNO() {
            return slno;
        }

        /**
         * Define el valor de la propiedad slno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNO(BigDecimal value) {
            this.slno = value;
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
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NUM_FIELD9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRE_ADVICE_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Trfr-Goods-Det" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ORIG_NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ORIG_PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "ccy",
        "numfield9",
        "preadvicedescr",
        "trfrGoodsDet"
    })
    public static class TrfrGoodsMas {

        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "NUM_FIELD9")
        protected BigDecimal numfield9;
        @XmlElement(name = "PRE_ADVICE_DESCR")
        protected String preadvicedescr;
        @XmlElement(name = "Trfr-Goods-Det")
        protected List<GuaranteesTransferFullType.TrfrGoodsMas.TrfrGoodsDet> trfrGoodsDet;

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
         * Obtiene el valor de la propiedad numfield9.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMFIELD9() {
            return numfield9;
        }

        /**
         * Define el valor de la propiedad numfield9.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMFIELD9(BigDecimal value) {
            this.numfield9 = value;
        }

        /**
         * Obtiene el valor de la propiedad preadvicedescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPREADVICEDESCR() {
            return preadvicedescr;
        }

        /**
         * Define el valor de la propiedad preadvicedescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPREADVICEDESCR(String value) {
            this.preadvicedescr = value;
        }

        /**
         * Gets the value of the trfrGoodsDet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the trfrGoodsDet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getTrfrGoodsDet().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link GuaranteesTransferFullType.TrfrGoodsMas.TrfrGoodsDet }
         * 
         * 
         * @return
         *     The value of the trfrGoodsDet property.
         */
        public List<GuaranteesTransferFullType.TrfrGoodsMas.TrfrGoodsDet> getTrfrGoodsDet() {
            if (trfrGoodsDet == null) {
                trfrGoodsDet = new ArrayList<>();
            }
            return this.trfrGoodsDet;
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
         *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ORIG_NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ORIG_PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "noofunits",
            "priceperunit",
            "orignoofunits",
            "origpriceperunit",
            "avlunits"
        })
        public static class TrfrGoodsDet {

            @XmlElement(name = "NO_OF_UNITS")
            protected BigDecimal noofunits;
            @XmlElement(name = "PRICE_PER_UNIT")
            protected BigDecimal priceperunit;
            @XmlElement(name = "ORIG_NO_OF_UNITS")
            protected BigDecimal orignoofunits;
            @XmlElement(name = "ORIG_PRICE_PER_UNIT")
            protected BigDecimal origpriceperunit;
            @XmlElement(name = "AVL_UNITS")
            protected BigDecimal avlunits;

            /**
             * Obtiene el valor de la propiedad noofunits.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFUNITS() {
                return noofunits;
            }

            /**
             * Define el valor de la propiedad noofunits.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFUNITS(BigDecimal value) {
                this.noofunits = value;
            }

            /**
             * Obtiene el valor de la propiedad priceperunit.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPRICEPERUNIT() {
                return priceperunit;
            }

            /**
             * Define el valor de la propiedad priceperunit.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPRICEPERUNIT(BigDecimal value) {
                this.priceperunit = value;
            }

            /**
             * Obtiene el valor de la propiedad orignoofunits.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORIGNOOFUNITS() {
                return orignoofunits;
            }

            /**
             * Define el valor de la propiedad orignoofunits.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORIGNOOFUNITS(BigDecimal value) {
                this.orignoofunits = value;
            }

            /**
             * Obtiene el valor de la propiedad origpriceperunit.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORIGPRICEPERUNIT() {
                return origpriceperunit;
            }

            /**
             * Define el valor de la propiedad origpriceperunit.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORIGPRICEPERUNIT(BigDecimal value) {
                this.origpriceperunit = value;
            }

            /**
             * Obtiene el valor de la propiedad avlunits.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAVLUNITS() {
                return avlunits;
            }

            /**
             * Define el valor de la propiedad avlunits.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAVLUNITS(BigDecimal value) {
                this.avlunits = value;
            }

        }

    }

}
