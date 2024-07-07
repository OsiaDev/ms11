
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
 * <p>Clase Java para Contract-Close-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Contract-Close-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRAKLMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LMTTRTENOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SUBSYSSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDT1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REINTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUMMULATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NEXTREINDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONF_INSTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERID1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHKDTTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BACKTOBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKNREVCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMNDCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CALLINGFNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOAN_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMT_TAG_FILTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONFIRM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="Advice-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Fft-Details" maxOccurs="unbounded" minOccurs="0">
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
 *         <element name="Documents-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Shipment-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARSHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRASHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARRIERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHIPMENTCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Control-Lc" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Goods-Details-Detail" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHAR_FIELD35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHAR_FIELD8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Reverse" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVENTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Close-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Close-IO-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Close-IO-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnMIS-Close-IO-Type" minOccurs="0"/>
 *         <element name="Lctbs-Lccbclnk-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccbclnk-Close-IO-Type" minOccurs="0"/>
 *         <element name="Split" type="{http://fcubs.ofss.com/service/OBTFLCService}TFSplitDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Bcpref" type="{http://fcubs.ofss.com/service/OBTFLCService}Bcctrprf-Close-IO-Type" minOccurs="0"/>
 *         <element name="Brok-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Bccbrdet-Close-IO-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Close-IO-Type" minOccurs="0"/>
 *         <element name="Lic-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccilutl-Close-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="ComnmsgMaster" type="{http://fcubs.ofss.com/service/OBTFLCService}ComnGrpMsg-Close-IO-Type" minOccurs="0"/>
 *         <element name="Bcfx" type="{http://fcubs.ofss.com/service/OBTFLCService}BCCTRLNK-Close-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Close-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Contract-Close-IO-Type", propOrder = {
    "conrefno",
    "userefno",
    "extrefno",
    "traklmt",
    "lmttrtenotyp",
    "subsysstat",
    "eventcd",
    "stopdt1",
    "tenor",
    "closdt",
    "reintyp",
    "cummulative",
    "nextreindt",
    "confinstr",
    "remark",
    "makerid1",
    "makdttime",
    "chkr",
    "chkdttime",
    "txnstat",
    "constat",
    "authstats",
    "backtoback",
    "acknrevcd",
    "amddt",
    "amndchk",
    "callingfnid",
    "userdefstat",
    "loanstatus",
    "ancmsg",
    "ancmsgfunction",
    "reqconfirmparty",
    "amttagfilter",
    "confirmexpirydate",
    "adviceDetails",
    "documentsDetails",
    "shipmentDetails",
    "controlLc",
    "goodsDetailsDetail",
    "reverse",
    "commission",
    "charges",
    "settlements",
    "collateralDetails",
    "taxes",
    "linkages",
    "txnFldMaster",
    "misdetails",
    "lctbsLccbclnkMaster",
    "split",
    "bcpref",
    "brokMaster",
    "master",
    "licMaster",
    "remarksMain",
    "comnmsgMaster",
    "bcfx",
    "instruction"
})
public class ContractCloseIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "EXTREFNO")
    protected String extrefno;
    @XmlElement(name = "TRAKLMT")
    protected String traklmt;
    @XmlElement(name = "LMTTRTENOTYP")
    protected String lmttrtenotyp;
    @XmlElement(name = "SUBSYSSTAT")
    protected String subsysstat;
    @XmlElement(name = "EVENTCD")
    protected String eventcd;
    @XmlElement(name = "STOPDT1")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stopdt1;
    @XmlElement(name = "TENOR")
    protected String tenor;
    @XmlElement(name = "CLOSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar closdt;
    @XmlElement(name = "REINTYP")
    protected String reintyp;
    @XmlElement(name = "CUMMULATIVE")
    protected String cummulative;
    @XmlElement(name = "NEXTREINDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar nextreindt;
    @XmlElement(name = "CONF_INSTR")
    protected String confinstr;
    @XmlElement(name = "REMARK")
    protected String remark;
    @XmlElement(name = "MAKERID1")
    protected String makerid1;
    @XmlElement(name = "MAKDTTIME")
    protected String makdttime;
    @XmlElement(name = "CHKR")
    protected String chkr;
    @XmlElement(name = "CHKDTTIME")
    protected String chkdttime;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "CONSTAT")
    protected String constat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "BACKTOBACK")
    protected String backtoback;
    @XmlElement(name = "ACKNREVCD")
    protected String acknrevcd;
    @XmlElement(name = "AMDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amddt;
    @XmlElement(name = "AMNDCHK")
    protected String amndchk;
    @XmlElement(name = "CALLINGFNID")
    protected String callingfnid;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "LOAN_STATUS")
    protected String loanstatus;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "AMT_TAG_FILTER")
    protected String amttagfilter;
    @XmlElement(name = "CONFIRM_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar confirmexpirydate;
    @XmlElement(name = "Advice-Details", required = true)
    protected List<ContractCloseIOType.AdviceDetails> adviceDetails;
    @XmlElement(name = "Documents-Details")
    protected List<ContractCloseIOType.DocumentsDetails> documentsDetails;
    @XmlElement(name = "Shipment-Details")
    protected ContractCloseIOType.ShipmentDetails shipmentDetails;
    @XmlElement(name = "Control-Lc")
    protected ContractCloseIOType.ControlLc controlLc;
    @XmlElement(name = "Goods-Details-Detail", required = true)
    protected List<ContractCloseIOType.GoodsDetailsDetail> goodsDetailsDetail;
    @XmlElement(name = "Reverse")
    protected ContractCloseIOType.Reverse reverse;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsCloseIOType commission;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsCloseIOType charges;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsCloseIOType settlements;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlCloseIOType collateralDetails;
    @XmlElement(name = "Taxes")
    protected TxnTaxCloseIOType taxes;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsCloseIOType linkages;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFCloseIOType txnFldMaster;
    @XmlElement(name = "Misdetails")
    protected TxnMISCloseIOType misdetails;
    @XmlElement(name = "Lctbs-Lccbclnk-Master")
    protected LccbclnkCloseIOType lctbsLccbclnkMaster;
    @XmlElement(name = "Split")
    protected TFSplitDtlsCloseIOType split;
    @XmlElement(name = "Bcpref")
    protected BcctrprfCloseIOType bcpref;
    @XmlElement(name = "Brok-Master")
    protected BccbrdetCloseIOType brokMaster;
    @XmlElement(name = "Master")
    protected CSCTFDOCCloseIOType master;
    @XmlElement(name = "Lic-Master")
    protected LccilutlCloseIOType licMaster;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsCloseIOType remarksMain;
    @XmlElement(name = "ComnmsgMaster")
    protected ComnGrpMsgCloseIOType comnmsgMaster;
    @XmlElement(name = "Bcfx")
    protected BCCTRLNKCloseIOType bcfx;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsCloseIOType instruction;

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
     * Obtiene el valor de la propiedad extrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNO() {
        return extrefno;
    }

    /**
     * Define el valor de la propiedad extrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNO(String value) {
        this.extrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad traklmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRAKLMT() {
        return traklmt;
    }

    /**
     * Define el valor de la propiedad traklmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRAKLMT(String value) {
        this.traklmt = value;
    }

    /**
     * Obtiene el valor de la propiedad lmttrtenotyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLMTTRTENOTYP() {
        return lmttrtenotyp;
    }

    /**
     * Define el valor de la propiedad lmttrtenotyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLMTTRTENOTYP(String value) {
        this.lmttrtenotyp = value;
    }

    /**
     * Obtiene el valor de la propiedad subsysstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSYSSTAT() {
        return subsysstat;
    }

    /**
     * Define el valor de la propiedad subsysstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSYSSTAT(String value) {
        this.subsysstat = value;
    }

    /**
     * Obtiene el valor de la propiedad eventcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEVENTCD() {
        return eventcd;
    }

    /**
     * Define el valor de la propiedad eventcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEVENTCD(String value) {
        this.eventcd = value;
    }

    /**
     * Obtiene el valor de la propiedad stopdt1.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSTOPDT1() {
        return stopdt1;
    }

    /**
     * Define el valor de la propiedad stopdt1.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSTOPDT1(XMLGregorianCalendar value) {
        this.stopdt1 = value;
    }

    /**
     * Obtiene el valor de la propiedad tenor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENOR() {
        return tenor;
    }

    /**
     * Define el valor de la propiedad tenor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENOR(String value) {
        this.tenor = value;
    }

    /**
     * Obtiene el valor de la propiedad closdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLOSDT() {
        return closdt;
    }

    /**
     * Define el valor de la propiedad closdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLOSDT(XMLGregorianCalendar value) {
        this.closdt = value;
    }

    /**
     * Obtiene el valor de la propiedad reintyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREINTYP() {
        return reintyp;
    }

    /**
     * Define el valor de la propiedad reintyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREINTYP(String value) {
        this.reintyp = value;
    }

    /**
     * Obtiene el valor de la propiedad cummulative.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUMMULATIVE() {
        return cummulative;
    }

    /**
     * Define el valor de la propiedad cummulative.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUMMULATIVE(String value) {
        this.cummulative = value;
    }

    /**
     * Obtiene el valor de la propiedad nextreindt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEXTREINDT() {
        return nextreindt;
    }

    /**
     * Define el valor de la propiedad nextreindt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEXTREINDT(XMLGregorianCalendar value) {
        this.nextreindt = value;
    }

    /**
     * Obtiene el valor de la propiedad confinstr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONFINSTR() {
        return confinstr;
    }

    /**
     * Define el valor de la propiedad confinstr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONFINSTR(String value) {
        this.confinstr = value;
    }

    /**
     * Obtiene el valor de la propiedad remark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMARK() {
        return remark;
    }

    /**
     * Define el valor de la propiedad remark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMARK(String value) {
        this.remark = value;
    }

    /**
     * Obtiene el valor de la propiedad makerid1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID1() {
        return makerid1;
    }

    /**
     * Define el valor de la propiedad makerid1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID1(String value) {
        this.makerid1 = value;
    }

    /**
     * Obtiene el valor de la propiedad makdttime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKDTTIME() {
        return makdttime;
    }

    /**
     * Define el valor de la propiedad makdttime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKDTTIME(String value) {
        this.makdttime = value;
    }

    /**
     * Obtiene el valor de la propiedad chkr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKR() {
        return chkr;
    }

    /**
     * Define el valor de la propiedad chkr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKR(String value) {
        this.chkr = value;
    }

    /**
     * Obtiene el valor de la propiedad chkdttime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKDTTIME() {
        return chkdttime;
    }

    /**
     * Define el valor de la propiedad chkdttime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKDTTIME(String value) {
        this.chkdttime = value;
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
     * Obtiene el valor de la propiedad authstats.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTATS() {
        return authstats;
    }

    /**
     * Define el valor de la propiedad authstats.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTATS(String value) {
        this.authstats = value;
    }

    /**
     * Obtiene el valor de la propiedad backtoback.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBACKTOBACK() {
        return backtoback;
    }

    /**
     * Define el valor de la propiedad backtoback.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBACKTOBACK(String value) {
        this.backtoback = value;
    }

    /**
     * Obtiene el valor de la propiedad acknrevcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACKNREVCD() {
        return acknrevcd;
    }

    /**
     * Define el valor de la propiedad acknrevcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACKNREVCD(String value) {
        this.acknrevcd = value;
    }

    /**
     * Obtiene el valor de la propiedad amddt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAMDDT() {
        return amddt;
    }

    /**
     * Define el valor de la propiedad amddt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAMDDT(XMLGregorianCalendar value) {
        this.amddt = value;
    }

    /**
     * Obtiene el valor de la propiedad amndchk.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMNDCHK() {
        return amndchk;
    }

    /**
     * Define el valor de la propiedad amndchk.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMNDCHK(String value) {
        this.amndchk = value;
    }

    /**
     * Obtiene el valor de la propiedad callingfnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALLINGFNID() {
        return callingfnid;
    }

    /**
     * Define el valor de la propiedad callingfnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALLINGFNID(String value) {
        this.callingfnid = value;
    }

    /**
     * Obtiene el valor de la propiedad userdefstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERDEFSTAT() {
        return userdefstat;
    }

    /**
     * Define el valor de la propiedad userdefstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERDEFSTAT(String value) {
        this.userdefstat = value;
    }

    /**
     * Obtiene el valor de la propiedad loanstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTATUS() {
        return loanstatus;
    }

    /**
     * Define el valor de la propiedad loanstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTATUS(String value) {
        this.loanstatus = value;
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
     * Obtiene el valor de la propiedad reqconfirmparty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREQCONFIRMPARTY() {
        return reqconfirmparty;
    }

    /**
     * Define el valor de la propiedad reqconfirmparty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREQCONFIRMPARTY(String value) {
        this.reqconfirmparty = value;
    }

    /**
     * Obtiene el valor de la propiedad amttagfilter.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMTTAGFILTER() {
        return amttagfilter;
    }

    /**
     * Define el valor de la propiedad amttagfilter.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMTTAGFILTER(String value) {
        this.amttagfilter = value;
    }

    /**
     * Obtiene el valor de la propiedad confirmexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCONFIRMEXPIRYDATE() {
        return confirmexpirydate;
    }

    /**
     * Define el valor de la propiedad confirmexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCONFIRMEXPIRYDATE(XMLGregorianCalendar value) {
        this.confirmexpirydate = value;
    }

    /**
     * Gets the value of the adviceDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the adviceDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdviceDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractCloseIOType.AdviceDetails }
     * 
     * 
     * @return
     *     The value of the adviceDetails property.
     */
    public List<ContractCloseIOType.AdviceDetails> getAdviceDetails() {
        if (adviceDetails == null) {
            adviceDetails = new ArrayList<>();
        }
        return this.adviceDetails;
    }

    /**
     * Gets the value of the documentsDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the documentsDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocumentsDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractCloseIOType.DocumentsDetails }
     * 
     * 
     * @return
     *     The value of the documentsDetails property.
     */
    public List<ContractCloseIOType.DocumentsDetails> getDocumentsDetails() {
        if (documentsDetails == null) {
            documentsDetails = new ArrayList<>();
        }
        return this.documentsDetails;
    }

    /**
     * Obtiene el valor de la propiedad shipmentDetails.
     * 
     * @return
     *     possible object is
     *     {@link ContractCloseIOType.ShipmentDetails }
     *     
     */
    public ContractCloseIOType.ShipmentDetails getShipmentDetails() {
        return shipmentDetails;
    }

    /**
     * Define el valor de la propiedad shipmentDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractCloseIOType.ShipmentDetails }
     *     
     */
    public void setShipmentDetails(ContractCloseIOType.ShipmentDetails value) {
        this.shipmentDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad controlLc.
     * 
     * @return
     *     possible object is
     *     {@link ContractCloseIOType.ControlLc }
     *     
     */
    public ContractCloseIOType.ControlLc getControlLc() {
        return controlLc;
    }

    /**
     * Define el valor de la propiedad controlLc.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractCloseIOType.ControlLc }
     *     
     */
    public void setControlLc(ContractCloseIOType.ControlLc value) {
        this.controlLc = value;
    }

    /**
     * Gets the value of the goodsDetailsDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the goodsDetailsDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGoodsDetailsDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractCloseIOType.GoodsDetailsDetail }
     * 
     * 
     * @return
     *     The value of the goodsDetailsDetail property.
     */
    public List<ContractCloseIOType.GoodsDetailsDetail> getGoodsDetailsDetail() {
        if (goodsDetailsDetail == null) {
            goodsDetailsDetail = new ArrayList<>();
        }
        return this.goodsDetailsDetail;
    }

    /**
     * Obtiene el valor de la propiedad reverse.
     * 
     * @return
     *     possible object is
     *     {@link ContractCloseIOType.Reverse }
     *     
     */
    public ContractCloseIOType.Reverse getReverse() {
        return reverse;
    }

    /**
     * Define el valor de la propiedad reverse.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractCloseIOType.Reverse }
     *     
     */
    public void setReverse(ContractCloseIOType.Reverse value) {
        this.reverse = value;
    }

    /**
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsCloseIOType }
     *     
     */
    public TxnCommDtlsCloseIOType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsCloseIOType }
     *     
     */
    public void setCommission(TxnCommDtlsCloseIOType value) {
        this.commission = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsCloseIOType }
     *     
     */
    public TFTxnChgDtlsCloseIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsCloseIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsCloseIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsCloseIOType }
     *     
     */
    public TFTxnSetlDtlsCloseIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsCloseIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsCloseIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlCloseIOType }
     *     
     */
    public TXnCltrlCloseIOType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlCloseIOType }
     *     
     */
    public void setCollateralDetails(TXnCltrlCloseIOType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxCloseIOType }
     *     
     */
    public TxnTaxCloseIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxCloseIOType }
     *     
     */
    public void setTaxes(TxnTaxCloseIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsCloseIOType }
     *     
     */
    public TxnLnkDtlsCloseIOType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsCloseIOType }
     *     
     */
    public void setLinkages(TxnLnkDtlsCloseIOType value) {
        this.linkages = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFCloseIOType }
     *     
     */
    public CSCTFUDFCloseIOType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFCloseIOType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFCloseIOType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad misdetails.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISCloseIOType }
     *     
     */
    public TxnMISCloseIOType getMisdetails() {
        return misdetails;
    }

    /**
     * Define el valor de la propiedad misdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISCloseIOType }
     *     
     */
    public void setMisdetails(TxnMISCloseIOType value) {
        this.misdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccbclnkCloseIOType }
     *     
     */
    public LccbclnkCloseIOType getLctbsLccbclnkMaster() {
        return lctbsLccbclnkMaster;
    }

    /**
     * Define el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccbclnkCloseIOType }
     *     
     */
    public void setLctbsLccbclnkMaster(LccbclnkCloseIOType value) {
        this.lctbsLccbclnkMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad split.
     * 
     * @return
     *     possible object is
     *     {@link TFSplitDtlsCloseIOType }
     *     
     */
    public TFSplitDtlsCloseIOType getSplit() {
        return split;
    }

    /**
     * Define el valor de la propiedad split.
     * 
     * @param value
     *     allowed object is
     *     {@link TFSplitDtlsCloseIOType }
     *     
     */
    public void setSplit(TFSplitDtlsCloseIOType value) {
        this.split = value;
    }

    /**
     * Obtiene el valor de la propiedad bcpref.
     * 
     * @return
     *     possible object is
     *     {@link BcctrprfCloseIOType }
     *     
     */
    public BcctrprfCloseIOType getBcpref() {
        return bcpref;
    }

    /**
     * Define el valor de la propiedad bcpref.
     * 
     * @param value
     *     allowed object is
     *     {@link BcctrprfCloseIOType }
     *     
     */
    public void setBcpref(BcctrprfCloseIOType value) {
        this.bcpref = value;
    }

    /**
     * Obtiene el valor de la propiedad brokMaster.
     * 
     * @return
     *     possible object is
     *     {@link BccbrdetCloseIOType }
     *     
     */
    public BccbrdetCloseIOType getBrokMaster() {
        return brokMaster;
    }

    /**
     * Define el valor de la propiedad brokMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link BccbrdetCloseIOType }
     *     
     */
    public void setBrokMaster(BccbrdetCloseIOType value) {
        this.brokMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCCloseIOType }
     *     
     */
    public CSCTFDOCCloseIOType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCCloseIOType }
     *     
     */
    public void setMaster(CSCTFDOCCloseIOType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad licMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccilutlCloseIOType }
     *     
     */
    public LccilutlCloseIOType getLicMaster() {
        return licMaster;
    }

    /**
     * Define el valor de la propiedad licMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccilutlCloseIOType }
     *     
     */
    public void setLicMaster(LccilutlCloseIOType value) {
        this.licMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsCloseIOType }
     *     
     */
    public RemarksDtlsCloseIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsCloseIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsCloseIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad comnmsgMaster.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgCloseIOType }
     *     
     */
    public ComnGrpMsgCloseIOType getComnmsgMaster() {
        return comnmsgMaster;
    }

    /**
     * Define el valor de la propiedad comnmsgMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgCloseIOType }
     *     
     */
    public void setComnmsgMaster(ComnGrpMsgCloseIOType value) {
        this.comnmsgMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad bcfx.
     * 
     * @return
     *     possible object is
     *     {@link BCCTRLNKCloseIOType }
     *     
     */
    public BCCTRLNKCloseIOType getBcfx() {
        return bcfx;
    }

    /**
     * Define el valor de la propiedad bcfx.
     * 
     * @param value
     *     allowed object is
     *     {@link BCCTRLNKCloseIOType }
     *     
     */
    public void setBcfx(BCCTRLNKCloseIOType value) {
        this.bcfx = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsCloseIOType }
     *     
     */
    public TFContInsDtlsCloseIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsCloseIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsCloseIOType value) {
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
     *         <element name="MSGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Fft-Details" maxOccurs="unbounded" minOccurs="0">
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
        "msgtyp",
        "prty",
        "prtyid",
        "medium",
        "priority",
        "supress",
        "fftDetails"
    })
    public static class AdviceDetails {

        @XmlElement(name = "MSGTYP")
        protected String msgtyp;
        @XmlElement(name = "PRTY")
        protected String prty;
        @XmlElement(name = "PRTYID")
        protected String prtyid;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "Fft-Details")
        protected List<ContractCloseIOType.AdviceDetails.FftDetails> fftDetails;

        /**
         * Obtiene el valor de la propiedad msgtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYP() {
            return msgtyp;
        }

        /**
         * Define el valor de la propiedad msgtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYP(String value) {
            this.msgtyp = value;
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
         * Gets the value of the fftDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fftDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFftDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractCloseIOType.AdviceDetails.FftDetails }
         * 
         * 
         * @return
         *     The value of the fftDetails property.
         */
        public List<ContractCloseIOType.AdviceDetails.FftDetails> getFftDetails() {
            if (fftDetails == null) {
                fftDetails = new ArrayList<>();
            }
            return this.fftDetails;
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
        public static class FftDetails {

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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class ControlLc {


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
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "docoriginal"
    })
    public static class DocumentsDetails {

        @XmlElement(name = "DOCORIGINAL")
        protected String docoriginal;

        /**
         * Obtiene el valor de la propiedad docoriginal.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCORIGINAL() {
            return docoriginal;
        }

        /**
         * Define el valor de la propiedad docoriginal.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCORIGINAL(String value) {
            this.docoriginal = value;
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
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHAR_FIELD35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHAR_FIELD8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contractrefno",
        "eventseqno",
        "goodscode",
        "goodsdescr",
        "noofunits",
        "ccy",
        "priceperunit",
        "versionno",
        "charfield35",
        "charfield8",
        "avlunits"
    })
    public static class GoodsDetailsDetail {

        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;
        @XmlElement(name = "GOODS_DESCR")
        protected String goodsdescr;
        @XmlElement(name = "NO_OF_UNITS")
        protected BigDecimal noofunits;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "PRICE_PER_UNIT")
        protected BigDecimal priceperunit;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;
        @XmlElement(name = "CHAR_FIELD35")
        protected String charfield35;
        @XmlElement(name = "CHAR_FIELD8")
        protected String charfield8;
        @XmlElement(name = "AVL_UNITS")
        protected BigDecimal avlunits;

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
         * Obtiene el valor de la propiedad goodscode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSCODE() {
            return goodscode;
        }

        /**
         * Define el valor de la propiedad goodscode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSCODE(String value) {
            this.goodscode = value;
        }

        /**
         * Obtiene el valor de la propiedad goodsdescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSDESCR() {
            return goodsdescr;
        }

        /**
         * Define el valor de la propiedad goodsdescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSDESCR(String value) {
            this.goodsdescr = value;
        }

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
         * Obtiene el valor de la propiedad versionno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERSIONNO() {
            return versionno;
        }

        /**
         * Define el valor de la propiedad versionno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERSIONNO(BigDecimal value) {
            this.versionno = value;
        }

        /**
         * Obtiene el valor de la propiedad charfield35.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD35() {
            return charfield35;
        }

        /**
         * Define el valor de la propiedad charfield35.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD35(String value) {
            this.charfield35 = value;
        }

        /**
         * Obtiene el valor de la propiedad charfield8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD8() {
            return charfield8;
        }

        /**
         * Define el valor de la propiedad charfield8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD8(String value) {
            this.charfield8 = value;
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
     *         <element name="EVENTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "eventcode"
    })
    public static class Reverse {

        @XmlElement(name = "EVENTCODE")
        protected String eventcode;

        /**
         * Obtiene el valor de la propiedad eventcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCODE() {
            return eventcode;
        }

        /**
         * Define el valor de la propiedad eventcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCODE(String value) {
            this.eventcode = value;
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
     *         <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARSHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRASHIPDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARRIERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHIPMENTCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "partialshpmnt",
        "transshpmnt",
        "latshipdt",
        "shpperd",
        "parshipdet",
        "trashipdet",
        "carriername",
        "shipmentcompname"
    })
    public static class ShipmentDetails {

        @XmlElement(name = "PARTIALSHPMNT")
        protected String partialshpmnt;
        @XmlElement(name = "TRANSSHPMNT")
        protected String transshpmnt;
        @XmlElement(name = "LATSHIPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latshipdt;
        @XmlElement(name = "SHPPERD")
        protected String shpperd;
        @XmlElement(name = "PARSHIPDET")
        protected String parshipdet;
        @XmlElement(name = "TRASHIPDET")
        protected String trashipdet;
        @XmlElement(name = "CARRIERNAME")
        protected String carriername;
        @XmlElement(name = "SHIPMENTCOMPNAME")
        protected String shipmentcompname;

        /**
         * Obtiene el valor de la propiedad partialshpmnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTIALSHPMNT() {
            return partialshpmnt;
        }

        /**
         * Define el valor de la propiedad partialshpmnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTIALSHPMNT(String value) {
            this.partialshpmnt = value;
        }

        /**
         * Obtiene el valor de la propiedad transshpmnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSSHPMNT() {
            return transshpmnt;
        }

        /**
         * Define el valor de la propiedad transshpmnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSSHPMNT(String value) {
            this.transshpmnt = value;
        }

        /**
         * Obtiene el valor de la propiedad latshipdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLATSHIPDT() {
            return latshipdt;
        }

        /**
         * Define el valor de la propiedad latshipdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLATSHIPDT(XMLGregorianCalendar value) {
            this.latshipdt = value;
        }

        /**
         * Obtiene el valor de la propiedad shpperd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHPPERD() {
            return shpperd;
        }

        /**
         * Define el valor de la propiedad shpperd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHPPERD(String value) {
            this.shpperd = value;
        }

        /**
         * Obtiene el valor de la propiedad parshipdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARSHIPDET() {
            return parshipdet;
        }

        /**
         * Define el valor de la propiedad parshipdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARSHIPDET(String value) {
            this.parshipdet = value;
        }

        /**
         * Obtiene el valor de la propiedad trashipdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRASHIPDET() {
            return trashipdet;
        }

        /**
         * Define el valor de la propiedad trashipdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRASHIPDET(String value) {
            this.trashipdet = value;
        }

        /**
         * Obtiene el valor de la propiedad carriername.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARRIERNAME() {
            return carriername;
        }

        /**
         * Define el valor de la propiedad carriername.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARRIERNAME(String value) {
            this.carriername = value;
        }

        /**
         * Obtiene el valor de la propiedad shipmentcompname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHIPMENTCOMPNAME() {
            return shipmentcompname;
        }

        /**
         * Define el valor de la propiedad shipmentcompname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHIPMENTCOMPNAME(String value) {
            this.shipmentcompname = value;
        }

    }

}
