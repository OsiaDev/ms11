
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
 * <p>Clase Java para AmendSim-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AmendSim-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CONAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INDECAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ADDAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FROMPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SHIPPER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PORTLOAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PORTDIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SUBSYSSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NO_OF_AMND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="APPRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RULENARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PRESENTATIONNARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INCOTRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGFRMBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNDINITDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="URRPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_CURR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHRGCCYISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGMSTISB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACCFORISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGFRMISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSBDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONFIRM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXTEND_CONFIRMATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Party-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Party-Other-Addrs" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MEDIUM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIUM_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCOUNT_NO_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Advices-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PARTY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Fft-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONREFFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Goods-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Document-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTREFNO11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Clause-Details" maxOccurs="unbounded">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Drafts" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Splcond-Ben" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONDITIONS_FOR_BEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Splcond-Recv" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONDITIONS_FOR_RECVBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Terms-Conds" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMND_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TERMS_CONDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Schedule" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMND_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Lic-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccilutl-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Bcfx" type="{http://fcubs.ofss.com/service/OBTFLCService}BCCTRLNK-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Event" type="{http://fcubs.ofss.com/service/OBTFLCService}EvntsDetails-Modify-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AmendSim-Modify-IO-Type", propOrder = {
    "contrefno",
    "conamt",
    "indecamt",
    "addamt",
    "fromplace",
    "toplace",
    "latshipdt",
    "shipper",
    "portload",
    "portdis",
    "postol",
    "negtol",
    "amdstat",
    "verno",
    "amndseqno",
    "expdt",
    "subsysstat",
    "remarks",
    "noofamnd",
    "apprule",
    "rulenarrative",
    "expplace",
    "creditavlwith",
    "settlmth",
    "paymntdt",
    "partialshpmnt",
    "transshpmnt",
    "days",
    "presentationnarrative",
    "transble",
    "prdcd",
    "incotrm",
    "prdtp",
    "chrgfrmben",
    "amndinitdate",
    "userefno",
    "amndno",
    "reqconfirmparty",
    "urrpref",
    "ancmsg",
    "ancmsgfunction",
    "localcurr",
    "chrgccyisb",
    "chrgmstisb",
    "accforisb",
    "chrgfrmisb",
    "issbdt",
    "confirmexpirydate",
    "extendconfirmation",
    "partyDetails",
    "advicesDetails",
    "goodsDetails",
    "documentDetails",
    "drafts",
    "splcondBen",
    "splcondRecv",
    "termsConds",
    "schedule",
    "collateralDetails",
    "txnFldMaster",
    "licMaster",
    "remarksMain",
    "charges",
    "commission",
    "settlements",
    "taxes",
    "bcfx",
    "master",
    "linkages",
    "instruction",
    "event"
})
public class AmendSimModifyIOType {

    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "CONAMT")
    protected BigDecimal conamt;
    @XmlElement(name = "INDECAMT")
    protected BigDecimal indecamt;
    @XmlElement(name = "ADDAMT")
    protected String addamt;
    @XmlElement(name = "FROMPLACE")
    protected String fromplace;
    @XmlElement(name = "TOPLACE")
    protected String toplace;
    @XmlElement(name = "LATSHIPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar latshipdt;
    @XmlElement(name = "SHIPPER")
    protected String shipper;
    @XmlElement(name = "PORTLOAD")
    protected String portload;
    @XmlElement(name = "PORTDIS")
    protected String portdis;
    @XmlElement(name = "POSTOL")
    protected BigDecimal postol;
    @XmlElement(name = "NEGTOL")
    protected BigDecimal negtol;
    @XmlElement(name = "AMDSTAT")
    protected String amdstat;
    @XmlElement(name = "VERNO")
    protected BigDecimal verno;
    @XmlElement(name = "AMNDSEQNO")
    protected BigDecimal amndseqno;
    @XmlElement(name = "EXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expdt;
    @XmlElement(name = "SUBSYSSTAT")
    protected String subsysstat;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "NO_OF_AMND")
    protected BigDecimal noofamnd;
    @XmlElement(name = "APPRULE")
    protected String apprule;
    @XmlElement(name = "RULENARRATIVE")
    protected String rulenarrative;
    @XmlElement(name = "EXPPLACE")
    protected String expplace;
    @XmlElement(name = "CREDITAVLWITH")
    protected String creditavlwith;
    @XmlElement(name = "SETTLMTH")
    protected String settlmth;
    @XmlElement(name = "PAYMNTDT")
    protected String paymntdt;
    @XmlElement(name = "PARTIALSHPMNT")
    protected String partialshpmnt;
    @XmlElement(name = "TRANSSHPMNT")
    protected String transshpmnt;
    @XmlElement(name = "DAYS")
    protected BigDecimal days;
    @XmlElement(name = "PRESENTATIONNARRATIVE")
    protected String presentationnarrative;
    @XmlElement(name = "TRANSBLE")
    protected String transble;
    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "INCOTRM")
    protected String incotrm;
    @XmlElement(name = "PRDTP")
    protected String prdtp;
    @XmlElement(name = "CHRGFRMBEN")
    protected String chrgfrmben;
    @XmlElement(name = "AMNDINITDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amndinitdate;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "AMNDNO")
    protected BigDecimal amndno;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "URRPREF")
    protected String urrpref;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "LOCAL_CURR")
    protected BigDecimal localcurr;
    @XmlElement(name = "CHRGCCYISB")
    protected String chrgccyisb;
    @XmlElement(name = "CHRGMSTISB")
    protected BigDecimal chrgmstisb;
    @XmlElement(name = "ACCFORISB")
    protected String accforisb;
    @XmlElement(name = "CHRGFRMISB")
    protected String chrgfrmisb;
    @XmlElement(name = "ISSBDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issbdt;
    @XmlElement(name = "CONFIRM_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar confirmexpirydate;
    @XmlElement(name = "EXTEND_CONFIRMATION")
    protected String extendconfirmation;
    @XmlElement(name = "Party-Details")
    protected List<AmendSimModifyIOType.PartyDetails> partyDetails;
    @XmlElement(name = "Advices-Details")
    protected List<AmendSimModifyIOType.AdvicesDetails> advicesDetails;
    @XmlElement(name = "Goods-Details")
    protected List<AmendSimModifyIOType.GoodsDetails> goodsDetails;
    @XmlElement(name = "Document-Details", required = true)
    protected List<AmendSimModifyIOType.DocumentDetails> documentDetails;
    @XmlElement(name = "Drafts", required = true)
    protected List<AmendSimModifyIOType.Drafts> drafts;
    @XmlElement(name = "Splcond-Ben")
    protected AmendSimModifyIOType.SplcondBen splcondBen;
    @XmlElement(name = "Splcond-Recv")
    protected AmendSimModifyIOType.SplcondRecv splcondRecv;
    @XmlElement(name = "Terms-Conds", required = true)
    protected List<AmendSimModifyIOType.TermsConds> termsConds;
    @XmlElement(name = "Schedule", required = true)
    protected List<AmendSimModifyIOType.Schedule> schedule;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlModifyIOType collateralDetails;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFModifyIOType txnFldMaster;
    @XmlElement(name = "Lic-Master")
    protected LccilutlModifyIOType licMaster;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsModifyIOType remarksMain;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsModifyIOType charges;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsModifyIOType commission;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsModifyIOType settlements;
    @XmlElement(name = "Taxes")
    protected TxnTaxModifyIOType taxes;
    @XmlElement(name = "Bcfx")
    protected BCCTRLNKModifyIOType bcfx;
    @XmlElement(name = "Master")
    protected CSCTFDOCModifyIOType master;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsModifyIOType linkages;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsModifyIOType instruction;
    @XmlElement(name = "Event")
    protected EvntsDetailsModifyIOType event;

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
     * Obtiene el valor de la propiedad conamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONAMT() {
        return conamt;
    }

    /**
     * Define el valor de la propiedad conamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONAMT(BigDecimal value) {
        this.conamt = value;
    }

    /**
     * Obtiene el valor de la propiedad indecamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINDECAMT() {
        return indecamt;
    }

    /**
     * Define el valor de la propiedad indecamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINDECAMT(BigDecimal value) {
        this.indecamt = value;
    }

    /**
     * Obtiene el valor de la propiedad addamt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDAMT() {
        return addamt;
    }

    /**
     * Define el valor de la propiedad addamt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDAMT(String value) {
        this.addamt = value;
    }

    /**
     * Obtiene el valor de la propiedad fromplace.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFROMPLACE() {
        return fromplace;
    }

    /**
     * Define el valor de la propiedad fromplace.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFROMPLACE(String value) {
        this.fromplace = value;
    }

    /**
     * Obtiene el valor de la propiedad toplace.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOPLACE() {
        return toplace;
    }

    /**
     * Define el valor de la propiedad toplace.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOPLACE(String value) {
        this.toplace = value;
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
     * Obtiene el valor de la propiedad shipper.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSHIPPER() {
        return shipper;
    }

    /**
     * Define el valor de la propiedad shipper.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSHIPPER(String value) {
        this.shipper = value;
    }

    /**
     * Obtiene el valor de la propiedad portload.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPORTLOAD() {
        return portload;
    }

    /**
     * Define el valor de la propiedad portload.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPORTLOAD(String value) {
        this.portload = value;
    }

    /**
     * Obtiene el valor de la propiedad portdis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPORTDIS() {
        return portdis;
    }

    /**
     * Define el valor de la propiedad portdis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPORTDIS(String value) {
        this.portdis = value;
    }

    /**
     * Obtiene el valor de la propiedad postol.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPOSTOL() {
        return postol;
    }

    /**
     * Define el valor de la propiedad postol.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPOSTOL(BigDecimal value) {
        this.postol = value;
    }

    /**
     * Obtiene el valor de la propiedad negtol.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNEGTOL() {
        return negtol;
    }

    /**
     * Define el valor de la propiedad negtol.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNEGTOL(BigDecimal value) {
        this.negtol = value;
    }

    /**
     * Obtiene el valor de la propiedad amdstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMDSTAT() {
        return amdstat;
    }

    /**
     * Define el valor de la propiedad amdstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMDSTAT(String value) {
        this.amdstat = value;
    }

    /**
     * Obtiene el valor de la propiedad verno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERNO() {
        return verno;
    }

    /**
     * Define el valor de la propiedad verno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERNO(BigDecimal value) {
        this.verno = value;
    }

    /**
     * Obtiene el valor de la propiedad amndseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMNDSEQNO() {
        return amndseqno;
    }

    /**
     * Define el valor de la propiedad amndseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMNDSEQNO(BigDecimal value) {
        this.amndseqno = value;
    }

    /**
     * Obtiene el valor de la propiedad expdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPDT() {
        return expdt;
    }

    /**
     * Define el valor de la propiedad expdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPDT(XMLGregorianCalendar value) {
        this.expdt = value;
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
     * Obtiene el valor de la propiedad noofamnd.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFAMND() {
        return noofamnd;
    }

    /**
     * Define el valor de la propiedad noofamnd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFAMND(BigDecimal value) {
        this.noofamnd = value;
    }

    /**
     * Obtiene el valor de la propiedad apprule.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPRULE() {
        return apprule;
    }

    /**
     * Define el valor de la propiedad apprule.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPRULE(String value) {
        this.apprule = value;
    }

    /**
     * Obtiene el valor de la propiedad rulenarrative.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRULENARRATIVE() {
        return rulenarrative;
    }

    /**
     * Define el valor de la propiedad rulenarrative.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRULENARRATIVE(String value) {
        this.rulenarrative = value;
    }

    /**
     * Obtiene el valor de la propiedad expplace.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPPLACE() {
        return expplace;
    }

    /**
     * Define el valor de la propiedad expplace.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPPLACE(String value) {
        this.expplace = value;
    }

    /**
     * Obtiene el valor de la propiedad creditavlwith.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCREDITAVLWITH() {
        return creditavlwith;
    }

    /**
     * Define el valor de la propiedad creditavlwith.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCREDITAVLWITH(String value) {
        this.creditavlwith = value;
    }

    /**
     * Obtiene el valor de la propiedad settlmth.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLMTH() {
        return settlmth;
    }

    /**
     * Define el valor de la propiedad settlmth.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLMTH(String value) {
        this.settlmth = value;
    }

    /**
     * Obtiene el valor de la propiedad paymntdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMNTDT() {
        return paymntdt;
    }

    /**
     * Define el valor de la propiedad paymntdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMNTDT(String value) {
        this.paymntdt = value;
    }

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
     * Obtiene el valor de la propiedad days.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDAYS() {
        return days;
    }

    /**
     * Define el valor de la propiedad days.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDAYS(BigDecimal value) {
        this.days = value;
    }

    /**
     * Obtiene el valor de la propiedad presentationnarrative.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRESENTATIONNARRATIVE() {
        return presentationnarrative;
    }

    /**
     * Define el valor de la propiedad presentationnarrative.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRESENTATIONNARRATIVE(String value) {
        this.presentationnarrative = value;
    }

    /**
     * Obtiene el valor de la propiedad transble.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSBLE() {
        return transble;
    }

    /**
     * Define el valor de la propiedad transble.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSBLE(String value) {
        this.transble = value;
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
     * Obtiene el valor de la propiedad incotrm.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINCOTRM() {
        return incotrm;
    }

    /**
     * Define el valor de la propiedad incotrm.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINCOTRM(String value) {
        this.incotrm = value;
    }

    /**
     * Obtiene el valor de la propiedad prdtp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDTP() {
        return prdtp;
    }

    /**
     * Define el valor de la propiedad prdtp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDTP(String value) {
        this.prdtp = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgfrmben.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHRGFRMBEN() {
        return chrgfrmben;
    }

    /**
     * Define el valor de la propiedad chrgfrmben.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHRGFRMBEN(String value) {
        this.chrgfrmben = value;
    }

    /**
     * Obtiene el valor de la propiedad amndinitdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAMNDINITDATE() {
        return amndinitdate;
    }

    /**
     * Define el valor de la propiedad amndinitdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAMNDINITDATE(XMLGregorianCalendar value) {
        this.amndinitdate = value;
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
     * Obtiene el valor de la propiedad amndno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMNDNO() {
        return amndno;
    }

    /**
     * Define el valor de la propiedad amndno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMNDNO(BigDecimal value) {
        this.amndno = value;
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
     * Obtiene el valor de la propiedad urrpref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getURRPREF() {
        return urrpref;
    }

    /**
     * Define el valor de la propiedad urrpref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setURRPREF(String value) {
        this.urrpref = value;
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
     * Obtiene el valor de la propiedad localcurr.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOCALCURR() {
        return localcurr;
    }

    /**
     * Define el valor de la propiedad localcurr.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOCALCURR(BigDecimal value) {
        this.localcurr = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgccyisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHRGCCYISB() {
        return chrgccyisb;
    }

    /**
     * Define el valor de la propiedad chrgccyisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHRGCCYISB(String value) {
        this.chrgccyisb = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgmstisb.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCHRGMSTISB() {
        return chrgmstisb;
    }

    /**
     * Define el valor de la propiedad chrgmstisb.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCHRGMSTISB(BigDecimal value) {
        this.chrgmstisb = value;
    }

    /**
     * Obtiene el valor de la propiedad accforisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCFORISB() {
        return accforisb;
    }

    /**
     * Define el valor de la propiedad accforisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCFORISB(String value) {
        this.accforisb = value;
    }

    /**
     * Obtiene el valor de la propiedad chrgfrmisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHRGFRMISB() {
        return chrgfrmisb;
    }

    /**
     * Define el valor de la propiedad chrgfrmisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHRGFRMISB(String value) {
        this.chrgfrmisb = value;
    }

    /**
     * Obtiene el valor de la propiedad issbdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSBDT() {
        return issbdt;
    }

    /**
     * Define el valor de la propiedad issbdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSBDT(XMLGregorianCalendar value) {
        this.issbdt = value;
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
     * Obtiene el valor de la propiedad extendconfirmation.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTENDCONFIRMATION() {
        return extendconfirmation;
    }

    /**
     * Define el valor de la propiedad extendconfirmation.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTENDCONFIRMATION(String value) {
        this.extendconfirmation = value;
    }

    /**
     * Gets the value of the partyDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the partyDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPartyDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendSimModifyIOType.PartyDetails }
     * 
     * 
     * @return
     *     The value of the partyDetails property.
     */
    public List<AmendSimModifyIOType.PartyDetails> getPartyDetails() {
        if (partyDetails == null) {
            partyDetails = new ArrayList<>();
        }
        return this.partyDetails;
    }

    /**
     * Gets the value of the advicesDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the advicesDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvicesDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendSimModifyIOType.AdvicesDetails }
     * 
     * 
     * @return
     *     The value of the advicesDetails property.
     */
    public List<AmendSimModifyIOType.AdvicesDetails> getAdvicesDetails() {
        if (advicesDetails == null) {
            advicesDetails = new ArrayList<>();
        }
        return this.advicesDetails;
    }

    /**
     * Gets the value of the goodsDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the goodsDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGoodsDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendSimModifyIOType.GoodsDetails }
     * 
     * 
     * @return
     *     The value of the goodsDetails property.
     */
    public List<AmendSimModifyIOType.GoodsDetails> getGoodsDetails() {
        if (goodsDetails == null) {
            goodsDetails = new ArrayList<>();
        }
        return this.goodsDetails;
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
     * {@link AmendSimModifyIOType.DocumentDetails }
     * 
     * 
     * @return
     *     The value of the documentDetails property.
     */
    public List<AmendSimModifyIOType.DocumentDetails> getDocumentDetails() {
        if (documentDetails == null) {
            documentDetails = new ArrayList<>();
        }
        return this.documentDetails;
    }

    /**
     * Gets the value of the drafts property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the drafts property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDrafts().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendSimModifyIOType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<AmendSimModifyIOType.Drafts> getDrafts() {
        if (drafts == null) {
            drafts = new ArrayList<>();
        }
        return this.drafts;
    }

    /**
     * Obtiene el valor de la propiedad splcondBen.
     * 
     * @return
     *     possible object is
     *     {@link AmendSimModifyIOType.SplcondBen }
     *     
     */
    public AmendSimModifyIOType.SplcondBen getSplcondBen() {
        return splcondBen;
    }

    /**
     * Define el valor de la propiedad splcondBen.
     * 
     * @param value
     *     allowed object is
     *     {@link AmendSimModifyIOType.SplcondBen }
     *     
     */
    public void setSplcondBen(AmendSimModifyIOType.SplcondBen value) {
        this.splcondBen = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondRecv.
     * 
     * @return
     *     possible object is
     *     {@link AmendSimModifyIOType.SplcondRecv }
     *     
     */
    public AmendSimModifyIOType.SplcondRecv getSplcondRecv() {
        return splcondRecv;
    }

    /**
     * Define el valor de la propiedad splcondRecv.
     * 
     * @param value
     *     allowed object is
     *     {@link AmendSimModifyIOType.SplcondRecv }
     *     
     */
    public void setSplcondRecv(AmendSimModifyIOType.SplcondRecv value) {
        this.splcondRecv = value;
    }

    /**
     * Gets the value of the termsConds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the termsConds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTermsConds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendSimModifyIOType.TermsConds }
     * 
     * 
     * @return
     *     The value of the termsConds property.
     */
    public List<AmendSimModifyIOType.TermsConds> getTermsConds() {
        if (termsConds == null) {
            termsConds = new ArrayList<>();
        }
        return this.termsConds;
    }

    /**
     * Gets the value of the schedule property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the schedule property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSchedule().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendSimModifyIOType.Schedule }
     * 
     * 
     * @return
     *     The value of the schedule property.
     */
    public List<AmendSimModifyIOType.Schedule> getSchedule() {
        if (schedule == null) {
            schedule = new ArrayList<>();
        }
        return this.schedule;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlModifyIOType }
     *     
     */
    public TXnCltrlModifyIOType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlModifyIOType }
     *     
     */
    public void setCollateralDetails(TXnCltrlModifyIOType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFModifyIOType }
     *     
     */
    public CSCTFUDFModifyIOType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFModifyIOType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFModifyIOType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad licMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccilutlModifyIOType }
     *     
     */
    public LccilutlModifyIOType getLicMaster() {
        return licMaster;
    }

    /**
     * Define el valor de la propiedad licMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccilutlModifyIOType }
     *     
     */
    public void setLicMaster(LccilutlModifyIOType value) {
        this.licMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsModifyIOType }
     *     
     */
    public RemarksDtlsModifyIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsModifyIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsModifyIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsModifyIOType }
     *     
     */
    public TFTxnChgDtlsModifyIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsModifyIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsModifyIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsModifyIOType }
     *     
     */
    public TxnCommDtlsModifyIOType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsModifyIOType }
     *     
     */
    public void setCommission(TxnCommDtlsModifyIOType value) {
        this.commission = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsModifyIOType }
     *     
     */
    public TFTxnSetlDtlsModifyIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsModifyIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsModifyIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public TxnTaxModifyIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public void setTaxes(TxnTaxModifyIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad bcfx.
     * 
     * @return
     *     possible object is
     *     {@link BCCTRLNKModifyIOType }
     *     
     */
    public BCCTRLNKModifyIOType getBcfx() {
        return bcfx;
    }

    /**
     * Define el valor de la propiedad bcfx.
     * 
     * @param value
     *     allowed object is
     *     {@link BCCTRLNKModifyIOType }
     *     
     */
    public void setBcfx(BCCTRLNKModifyIOType value) {
        this.bcfx = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCModifyIOType }
     *     
     */
    public CSCTFDOCModifyIOType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCModifyIOType }
     *     
     */
    public void setMaster(CSCTFDOCModifyIOType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsModifyIOType }
     *     
     */
    public TxnLnkDtlsModifyIOType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsModifyIOType }
     *     
     */
    public void setLinkages(TxnLnkDtlsModifyIOType value) {
        this.linkages = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsModifyIOType }
     *     
     */
    public TFContInsDtlsModifyIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsModifyIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsModifyIOType value) {
        this.instruction = value;
    }

    /**
     * Obtiene el valor de la propiedad event.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsModifyIOType }
     *     
     */
    public EvntsDetailsModifyIOType getEvent() {
        return event;
    }

    /**
     * Define el valor de la propiedad event.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsModifyIOType }
     *     
     */
    public void setEvent(EvntsDetailsModifyIOType value) {
        this.event = value;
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
     *         <element name="PARTY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Fft-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONREFFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "partytype",
        "medium",
        "partyid",
        "partyname",
        "chgreqd",
        "fftDetails"
    })
    public static class AdvicesDetails {

        @XmlElement(name = "MSG_TYPE")
        protected String msgtype;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "PARTY_TYPE")
        protected String partytype;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PARTY_ID")
        protected String partyid;
        @XmlElement(name = "PARTY_NAME")
        protected String partyname;
        @XmlElement(name = "CHG_REQD")
        protected String chgreqd;
        @XmlElement(name = "Fft-Details")
        protected List<AmendSimModifyIOType.AdvicesDetails.FftDetails> fftDetails;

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
         * Obtiene el valor de la propiedad partytype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTYPE() {
            return partytype;
        }

        /**
         * Define el valor de la propiedad partytype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTYPE(String value) {
            this.partytype = value;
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
         * {@link AmendSimModifyIOType.AdvicesDetails.FftDetails }
         * 
         * 
         * @return
         *     The value of the fftDetails property.
         */
        public List<AmendSimModifyIOType.AdvicesDetails.FftDetails> getFftDetails() {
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
         *         <element name="CONREFFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "conreffno",
            "verno",
            "amndseqno",
            "code",
            "desc"
        })
        public static class FftDetails {

            @XmlElement(name = "CONREFFNO")
            protected String conreffno;
            @XmlElement(name = "VERNO")
            protected BigDecimal verno;
            @XmlElement(name = "AMNDSEQNO")
            protected BigDecimal amndseqno;
            @XmlElement(name = "CODE")
            protected String code;
            @XmlElement(name = "DESC")
            protected String desc;

            /**
             * Obtiene el valor de la propiedad conreffno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONREFFNO() {
                return conreffno;
            }

            /**
             * Define el valor de la propiedad conreffno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONREFFNO(String value) {
                this.conreffno = value;
            }

            /**
             * Obtiene el valor de la propiedad verno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getVERNO() {
                return verno;
            }

            /**
             * Define el valor de la propiedad verno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setVERNO(BigDecimal value) {
                this.verno = value;
            }

            /**
             * Obtiene el valor de la propiedad amndseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMNDSEQNO() {
                return amndseqno;
            }

            /**
             * Define el valor de la propiedad amndseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMNDSEQNO(BigDecimal value) {
                this.amndseqno = value;
            }

            /**
             * Obtiene el valor de la propiedad code.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODE() {
                return code;
            }

            /**
             * Define el valor de la propiedad code.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODE(String value) {
                this.code = value;
            }

            /**
             * Obtiene el valor de la propiedad desc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDESC() {
                return desc;
            }

            /**
             * Define el valor de la propiedad desc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDESC(String value) {
                this.desc = value;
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
     *         <element name="CONTREFNO11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Clause-Details" maxOccurs="unbounded">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contrefno11",
        "doctyp",
        "docoriginal",
        "reference",
        "docdesc",
        "doccpy",
        "nooforiginals",
        "doccd",
        "clauseDetails"
    })
    public static class DocumentDetails {

        @XmlElement(name = "CONTREFNO11")
        protected String contrefno11;
        @XmlElement(name = "DOCTYP")
        protected String doctyp;
        @XmlElement(name = "DOCORIGINAL")
        protected String docoriginal;
        @XmlElement(name = "REFERENCE")
        protected String reference;
        @XmlElement(name = "DOCDESC")
        protected String docdesc;
        @XmlElement(name = "DOCCPY")
        protected BigDecimal doccpy;
        @XmlElement(name = "NOOFORIGINALS")
        protected String nooforiginals;
        @XmlElement(name = "DOCCD")
        protected String doccd;
        @XmlElement(name = "Clause-Details", required = true)
        protected List<AmendSimModifyIOType.DocumentDetails.ClauseDetails> clauseDetails;

        /**
         * Obtiene el valor de la propiedad contrefno11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTREFNO11() {
            return contrefno11;
        }

        /**
         * Define el valor de la propiedad contrefno11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTREFNO11(String value) {
            this.contrefno11 = value;
        }

        /**
         * Obtiene el valor de la propiedad doctyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCTYP() {
            return doctyp;
        }

        /**
         * Define el valor de la propiedad doctyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCTYP(String value) {
            this.doctyp = value;
        }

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

        /**
         * Obtiene el valor de la propiedad reference.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFERENCE() {
            return reference;
        }

        /**
         * Define el valor de la propiedad reference.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFERENCE(String value) {
            this.reference = value;
        }

        /**
         * Obtiene el valor de la propiedad docdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCDESC() {
            return docdesc;
        }

        /**
         * Define el valor de la propiedad docdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCDESC(String value) {
            this.docdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad doccpy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOCCPY() {
            return doccpy;
        }

        /**
         * Define el valor de la propiedad doccpy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOCCPY(BigDecimal value) {
            this.doccpy = value;
        }

        /**
         * Obtiene el valor de la propiedad nooforiginals.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOOFORIGINALS() {
            return nooforiginals;
        }

        /**
         * Define el valor de la propiedad nooforiginals.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOOFORIGINALS(String value) {
            this.nooforiginals = value;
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
         * Gets the value of the clauseDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clauseDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getClauseDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AmendSimModifyIOType.DocumentDetails.ClauseDetails }
         * 
         * 
         * @return
         *     The value of the clauseDetails property.
         */
        public List<AmendSimModifyIOType.DocumentDetails.ClauseDetails> getClauseDetails() {
            if (clauseDetails == null) {
                clauseDetails = new ArrayList<>();
            }
            return this.clauseDetails;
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
         *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "conrefno",
            "doccd",
            "clausecd",
            "clausedesc"
        })
        public static class ClauseDetails {

            @XmlElement(name = "CONREFNO")
            protected String conrefno;
            @XmlElement(name = "DOCCD")
            protected String doccd;
            @XmlElement(name = "CLAUSECD")
            protected String clausecd;
            @XmlElement(name = "CLAUSEDESC")
            protected String clausedesc;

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
             * Obtiene el valor de la propiedad clausecd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAUSECD() {
                return clausecd;
            }

            /**
             * Define el valor de la propiedad clausecd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAUSECD(String value) {
                this.clausecd = value;
            }

            /**
             * Obtiene el valor de la propiedad clausedesc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLAUSEDESC() {
                return clausedesc;
            }

            /**
             * Define el valor de la propiedad clausedesc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLAUSEDESC(String value) {
                this.clausedesc = value;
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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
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
        "conrefno",
        "drfttnr",
        "drftslno"
    })
    public static class Drafts {

        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "DRFTTNR")
        protected BigDecimal drfttnr;
        @XmlElement(name = "DRFTSLNO", required = true)
        protected BigDecimal drftslno;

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
         * Obtiene el valor de la propiedad drfttnr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRFTTNR() {
            return drfttnr;
        }

        /**
         * Define el valor de la propiedad drfttnr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRFTTNR(BigDecimal value) {
            this.drfttnr = value;
        }

        /**
         * Obtiene el valor de la propiedad drftslno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRFTSLNO() {
            return drftslno;
        }

        /**
         * Define el valor de la propiedad drftslno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRFTSLNO(BigDecimal value) {
            this.drftslno = value;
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
     *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "goodscode",
        "goodsdesc",
        "noofunits",
        "priceperunit"
    })
    public static class GoodsDetails {

        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;
        @XmlElement(name = "GOODS_DESC")
        protected String goodsdesc;
        @XmlElement(name = "NO_OF_UNITS")
        protected BigDecimal noofunits;
        @XmlElement(name = "PRICE_PER_UNIT")
        protected BigDecimal priceperunit;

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
         * Obtiene el valor de la propiedad goodsdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSDESC() {
            return goodsdesc;
        }

        /**
         * Define el valor de la propiedad goodsdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSDESC(String value) {
            this.goodsdesc = value;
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
     *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Party-Other-Addrs" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MEDIUM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIUM_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCOUNT_NO_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "verno",
        "amndseqno",
        "cifid",
        "custrefno",
        "custrefdt",
        "templateid",
        "accno",
        "partyOtherAddrs"
    })
    public static class PartyDetails {

        @XmlElement(name = "VERNO")
        protected BigDecimal verno;
        @XmlElement(name = "AMNDSEQNO")
        protected BigDecimal amndseqno;
        @XmlElement(name = "CIFID")
        protected String cifid;
        @XmlElement(name = "CUSTREFNO")
        protected String custrefno;
        @XmlElement(name = "CUSTREFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdt;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;
        @XmlElement(name = "ACC_NO")
        protected String accno;
        @XmlElement(name = "Party-Other-Addrs")
        protected List<AmendSimModifyIOType.PartyDetails.PartyOtherAddrs> partyOtherAddrs;

        /**
         * Obtiene el valor de la propiedad verno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERNO() {
            return verno;
        }

        /**
         * Define el valor de la propiedad verno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERNO(BigDecimal value) {
            this.verno = value;
        }

        /**
         * Obtiene el valor de la propiedad amndseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMNDSEQNO() {
            return amndseqno;
        }

        /**
         * Define el valor de la propiedad amndseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMNDSEQNO(BigDecimal value) {
            this.amndseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad cifid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCIFID() {
            return cifid;
        }

        /**
         * Define el valor de la propiedad cifid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCIFID(String value) {
            this.cifid = value;
        }

        /**
         * Obtiene el valor de la propiedad custrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTREFNO() {
            return custrefno;
        }

        /**
         * Define el valor de la propiedad custrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTREFNO(String value) {
            this.custrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad custrefdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCUSTREFDT() {
            return custrefdt;
        }

        /**
         * Define el valor de la propiedad custrefdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCUSTREFDT(XMLGregorianCalendar value) {
            this.custrefdt = value;
        }

        /**
         * Obtiene el valor de la propiedad templateid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTEMPLATEID() {
            return templateid;
        }

        /**
         * Define el valor de la propiedad templateid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTEMPLATEID(String value) {
            this.templateid = value;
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
         * Gets the value of the partyOtherAddrs property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the partyOtherAddrs property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPartyOtherAddrs().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AmendSimModifyIOType.PartyDetails.PartyOtherAddrs }
         * 
         * 
         * @return
         *     The value of the partyOtherAddrs property.
         */
        public List<AmendSimModifyIOType.PartyDetails.PartyOtherAddrs> getPartyOtherAddrs() {
            if (partyOtherAddrs == null) {
                partyOtherAddrs = new ArrayList<>();
            }
            return this.partyOtherAddrs;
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
         *         <element name="MEDIUM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIUM_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCOUNT_NO_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "mediumtype",
            "mediumaddress",
            "accountno1"
        })
        public static class PartyOtherAddrs {

            @XmlElement(name = "CONTRACT_REF_NO")
            protected String contractrefno;
            @XmlElement(name = "EVENT_SEQ_NO")
            protected BigDecimal eventseqno;
            @XmlElement(name = "MEDIUM_TYPE")
            protected String mediumtype;
            @XmlElement(name = "MEDIUM_ADDRESS")
            protected String mediumaddress;
            @XmlElement(name = "ACCOUNT_NO_1")
            protected String accountno1;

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
             * Obtiene el valor de la propiedad mediumtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDIUMTYPE() {
                return mediumtype;
            }

            /**
             * Define el valor de la propiedad mediumtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDIUMTYPE(String value) {
                this.mediumtype = value;
            }

            /**
             * Obtiene el valor de la propiedad mediumaddress.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDIUMADDRESS() {
                return mediumaddress;
            }

            /**
             * Define el valor de la propiedad mediumaddress.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDIUMADDRESS(String value) {
                this.mediumaddress = value;
            }

            /**
             * Obtiene el valor de la propiedad accountno1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCOUNTNO1() {
                return accountno1;
            }

            /**
             * Define el valor de la propiedad accountno1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCOUNTNO1(String value) {
                this.accountno1 = value;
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
     *         <element name="AMND_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "amndseqno",
        "amount",
        "contractrefno",
        "liabtyp",
        "percentage",
        "schduedt",
        "sequenceno",
        "status",
        "versionno"
    })
    public static class Schedule {

        @XmlElement(name = "AMND_SEQ_NO")
        protected BigDecimal amndseqno;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "LIABTYP")
        protected String liabtyp;
        @XmlElement(name = "PERCENTAGE")
        protected BigDecimal percentage;
        @XmlElement(name = "SCHDUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "SEQUENCE_NO")
        protected BigDecimal sequenceno;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;

        /**
         * Obtiene el valor de la propiedad amndseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMNDSEQNO() {
            return amndseqno;
        }

        /**
         * Define el valor de la propiedad amndseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMNDSEQNO(BigDecimal value) {
            this.amndseqno = value;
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
         * Obtiene el valor de la propiedad liabtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABTYP() {
            return liabtyp;
        }

        /**
         * Define el valor de la propiedad liabtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABTYP(String value) {
            this.liabtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad percentage.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENTAGE() {
            return percentage;
        }

        /**
         * Define el valor de la propiedad percentage.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENTAGE(BigDecimal value) {
            this.percentage = value;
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
         * Obtiene el valor de la propiedad sequenceno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCENO() {
            return sequenceno;
        }

        /**
         * Define el valor de la propiedad sequenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCENO(BigDecimal value) {
            this.sequenceno = value;
        }

        /**
         * Obtiene el valor de la propiedad status.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUS() {
            return status;
        }

        /**
         * Define el valor de la propiedad status.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUS(String value) {
            this.status = value;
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
     *         <element name="CONDITIONS_FOR_BEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conditionsforben"
    })
    public static class SplcondBen {

        @XmlElement(name = "CONDITIONS_FOR_BEN")
        protected String conditionsforben;

        /**
         * Obtiene el valor de la propiedad conditionsforben.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONDITIONSFORBEN() {
            return conditionsforben;
        }

        /**
         * Define el valor de la propiedad conditionsforben.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONDITIONSFORBEN(String value) {
            this.conditionsforben = value;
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
     *         <element name="CONDITIONS_FOR_RECVBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conditionsforrecvbank"
    })
    public static class SplcondRecv {

        @XmlElement(name = "CONDITIONS_FOR_RECVBANK")
        protected String conditionsforrecvbank;

        /**
         * Obtiene el valor de la propiedad conditionsforrecvbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONDITIONSFORRECVBANK() {
            return conditionsforrecvbank;
        }

        /**
         * Define el valor de la propiedad conditionsforrecvbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONDITIONSFORRECVBANK(String value) {
            this.conditionsforrecvbank = value;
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
     *         <element name="AMND_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TERMS_CONDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "amndseqno",
        "contractrefno",
        "termsconds",
        "lineserial",
        "type",
        "versionno"
    })
    public static class TermsConds {

        @XmlElement(name = "AMND_SEQ_NO")
        protected BigDecimal amndseqno;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "TERMS_CONDS")
        protected String termsconds;
        @XmlElement(name = "LINE_SERIAL")
        protected BigDecimal lineserial;
        @XmlElement(name = "TYPE")
        protected String type;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;

        /**
         * Obtiene el valor de la propiedad amndseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMNDSEQNO() {
            return amndseqno;
        }

        /**
         * Define el valor de la propiedad amndseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMNDSEQNO(BigDecimal value) {
            this.amndseqno = value;
        }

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
         * Obtiene el valor de la propiedad termsconds.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTERMSCONDS() {
            return termsconds;
        }

        /**
         * Define el valor de la propiedad termsconds.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTERMSCONDS(String value) {
            this.termsconds = value;
        }

        /**
         * Obtiene el valor de la propiedad lineserial.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINESERIAL() {
            return lineserial;
        }

        /**
         * Define el valor de la propiedad lineserial.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINESERIAL(BigDecimal value) {
            this.lineserial = value;
        }

        /**
         * Obtiene el valor de la propiedad type.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTYPE() {
            return type;
        }

        /**
         * Define el valor de la propiedad type.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTYPE(String value) {
            this.type = value;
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

    }

}
