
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
 * <p>Clase Java para TransferSim-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TransferSim-Full-Type">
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
 *         <element name="NEWLATESTSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PERDPRESENTATION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOLCUSERREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURAVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFGOOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNOGOOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="GOODSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GOODSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFSHIP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNOSHIP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARTIALSHIP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSSHIP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SHIPDETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SHIPMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SHIPPERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PORTDISCHG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PORTLOAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFLOG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SNCK_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SNC_CHK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SUBSTITUTION_OF_DOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDIT_AVL_WITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_PLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRNF_REF_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLTRNF_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXT_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGFRMBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONF_INSTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_DET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAY_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Drafts" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SLNODRAFT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PCTAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUCOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUCO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TELEPHNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FAXNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OPNPLCYFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICYUTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CVRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSURANCEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAREHOUSEADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TELEXADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SLNODRFTDET" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Event" type="{http://fcubs.ofss.com/service/OBTFLCService}EvntsDetails-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransferSim-Full-Type", propOrder = {
    "frmref",
    "latevnseqno",
    "latverno",
    "toref",
    "slno",
    "transamt",
    "transdt",
    "newexpdt",
    "newlatestshipdt",
    "perdpresentation",
    "tolcuserref",
    "contrefno",
    "curavl",
    "conrefgood",
    "slnogood",
    "goodscd",
    "goodsdesc",
    "conrefship",
    "slnoship",
    "from",
    "to",
    "partialship",
    "transship",
    "shipdetails",
    "shipmarks",
    "shipperiod",
    "portdischg",
    "portload",
    "conreflog",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "txnstat",
    "authstat",
    "postol",
    "negtol",
    "snckstat",
    "remarks",
    "lastsncchkdate",
    "substitutionofdoc",
    "narrative",
    "creditavlwith",
    "expiryplace",
    "trnfrefnum",
    "sltrnfno",
    "extcharge",
    "chrgfrmben",
    "confinstr",
    "paymentdet",
    "reqconfirmparty",
    "paymode",
    "benacc",
    "partiesDetails",
    "documentDetails",
    "transferLimits",
    "limits1",
    "advices",
    "trfrGoodsMas",
    "splcondBen",
    "splcondRecv",
    "drafts",
    "charges",
    "settlements",
    "txnFldMaster",
    "taxes",
    "remarksMain",
    "comnmsgMaster",
    "event"
})
public class TransferSimFullType {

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
    @XmlElement(name = "NEWLATESTSHIPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar newlatestshipdt;
    @XmlElement(name = "PERDPRESENTATION")
    protected BigDecimal perdpresentation;
    @XmlElement(name = "TOLCUSERREF")
    protected String tolcuserref;
    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "CURAVL")
    protected BigDecimal curavl;
    @XmlElement(name = "CONREFGOOD")
    protected String conrefgood;
    @XmlElement(name = "SLNOGOOD")
    protected BigDecimal slnogood;
    @XmlElement(name = "GOODSCD")
    protected String goodscd;
    @XmlElement(name = "GOODSDESC")
    protected String goodsdesc;
    @XmlElement(name = "CONREFSHIP")
    protected String conrefship;
    @XmlElement(name = "SLNOSHIP")
    protected BigDecimal slnoship;
    @XmlElement(name = "FROM")
    protected String from;
    @XmlElement(name = "TO")
    protected String to;
    @XmlElement(name = "PARTIALSHIP")
    protected String partialship;
    @XmlElement(name = "TRANSSHIP")
    protected String transship;
    @XmlElement(name = "SHIPDETAILS")
    protected String shipdetails;
    @XmlElement(name = "SHIPMARKS")
    protected String shipmarks;
    @XmlElement(name = "SHIPPERIOD")
    protected String shipperiod;
    @XmlElement(name = "PORTDISCHG")
    protected String portdischg;
    @XmlElement(name = "PORTLOAD")
    protected String portload;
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
    @XmlElement(name = "POSTOL")
    protected BigDecimal postol;
    @XmlElement(name = "NEGTOL")
    protected BigDecimal negtol;
    @XmlElement(name = "SNCK_STAT")
    protected String snckstat;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "LAST_SNC_CHK_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastsncchkdate;
    @XmlElement(name = "SUBSTITUTION_OF_DOC")
    protected String substitutionofdoc;
    @XmlElement(name = "NARRATIVE")
    protected String narrative;
    @XmlElement(name = "CREDIT_AVL_WITH")
    protected String creditavlwith;
    @XmlElement(name = "EXPIRY_PLACE")
    protected String expiryplace;
    @XmlElement(name = "TRNF_REF_NUM")
    protected String trnfrefnum;
    @XmlElement(name = "SLTRNF_NO")
    protected BigDecimal sltrnfno;
    @XmlElement(name = "EXT_CHARGE")
    protected String extcharge;
    @XmlElement(name = "CHRGFRMBEN")
    protected String chrgfrmben;
    @XmlElement(name = "CONF_INSTR")
    protected String confinstr;
    @XmlElement(name = "PAYMENT_DET")
    protected String paymentdet;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "PAY_MODE")
    protected String paymode;
    @XmlElement(name = "BENACC")
    protected String benacc;
    @XmlElement(name = "Parties-Details")
    protected List<TransferSimFullType.PartiesDetails> partiesDetails;
    @XmlElement(name = "Document-Details")
    protected List<TransferSimFullType.DocumentDetails> documentDetails;
    @XmlElement(name = "Transfer-Limits")
    protected List<TransferSimFullType.TransferLimits> transferLimits;
    @XmlElement(name = "Limits1")
    protected TransferSimFullType.Limits1 limits1;
    @XmlElement(name = "Advices")
    protected List<TransferSimFullType.Advices> advices;
    @XmlElement(name = "Trfr-Goods-Mas")
    protected TransferSimFullType.TrfrGoodsMas trfrGoodsMas;
    @XmlElement(name = "Splcond-Ben")
    protected TransferSimFullType.SplcondBen splcondBen;
    @XmlElement(name = "Splcond-Recv")
    protected TransferSimFullType.SplcondRecv splcondRecv;
    @XmlElement(name = "Drafts")
    protected List<TransferSimFullType.Drafts> drafts;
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
    @XmlElement(name = "Event")
    protected EvntsDetailsFullType event;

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
     * Obtiene el valor de la propiedad newlatestshipdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEWLATESTSHIPDT() {
        return newlatestshipdt;
    }

    /**
     * Define el valor de la propiedad newlatestshipdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEWLATESTSHIPDT(XMLGregorianCalendar value) {
        this.newlatestshipdt = value;
    }

    /**
     * Obtiene el valor de la propiedad perdpresentation.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPERDPRESENTATION() {
        return perdpresentation;
    }

    /**
     * Define el valor de la propiedad perdpresentation.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPERDPRESENTATION(BigDecimal value) {
        this.perdpresentation = value;
    }

    /**
     * Obtiene el valor de la propiedad tolcuserref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOLCUSERREF() {
        return tolcuserref;
    }

    /**
     * Define el valor de la propiedad tolcuserref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOLCUSERREF(String value) {
        this.tolcuserref = value;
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
     * Obtiene el valor de la propiedad goodscd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGOODSCD() {
        return goodscd;
    }

    /**
     * Define el valor de la propiedad goodscd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGOODSCD(String value) {
        this.goodscd = value;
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
     * Obtiene el valor de la propiedad from.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFROM() {
        return from;
    }

    /**
     * Define el valor de la propiedad from.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFROM(String value) {
        this.from = value;
    }

    /**
     * Obtiene el valor de la propiedad to.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTO() {
        return to;
    }

    /**
     * Define el valor de la propiedad to.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTO(String value) {
        this.to = value;
    }

    /**
     * Obtiene el valor de la propiedad partialship.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTIALSHIP() {
        return partialship;
    }

    /**
     * Define el valor de la propiedad partialship.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTIALSHIP(String value) {
        this.partialship = value;
    }

    /**
     * Obtiene el valor de la propiedad transship.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSSHIP() {
        return transship;
    }

    /**
     * Define el valor de la propiedad transship.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSSHIP(String value) {
        this.transship = value;
    }

    /**
     * Obtiene el valor de la propiedad shipdetails.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSHIPDETAILS() {
        return shipdetails;
    }

    /**
     * Define el valor de la propiedad shipdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSHIPDETAILS(String value) {
        this.shipdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad shipmarks.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSHIPMARKS() {
        return shipmarks;
    }

    /**
     * Define el valor de la propiedad shipmarks.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSHIPMARKS(String value) {
        this.shipmarks = value;
    }

    /**
     * Obtiene el valor de la propiedad shipperiod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSHIPPERIOD() {
        return shipperiod;
    }

    /**
     * Define el valor de la propiedad shipperiod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSHIPPERIOD(String value) {
        this.shipperiod = value;
    }

    /**
     * Obtiene el valor de la propiedad portdischg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPORTDISCHG() {
        return portdischg;
    }

    /**
     * Define el valor de la propiedad portdischg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPORTDISCHG(String value) {
        this.portdischg = value;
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
     * Obtiene el valor de la propiedad substitutionofdoc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSTITUTIONOFDOC() {
        return substitutionofdoc;
    }

    /**
     * Define el valor de la propiedad substitutionofdoc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSTITUTIONOFDOC(String value) {
        this.substitutionofdoc = value;
    }

    /**
     * Obtiene el valor de la propiedad narrative.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNARRATIVE() {
        return narrative;
    }

    /**
     * Define el valor de la propiedad narrative.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNARRATIVE(String value) {
        this.narrative = value;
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
     * Obtiene el valor de la propiedad expiryplace.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPIRYPLACE() {
        return expiryplace;
    }

    /**
     * Define el valor de la propiedad expiryplace.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPIRYPLACE(String value) {
        this.expiryplace = value;
    }

    /**
     * Obtiene el valor de la propiedad trnfrefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRNFREFNUM() {
        return trnfrefnum;
    }

    /**
     * Define el valor de la propiedad trnfrefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRNFREFNUM(String value) {
        this.trnfrefnum = value;
    }

    /**
     * Obtiene el valor de la propiedad sltrnfno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSLTRNFNO() {
        return sltrnfno;
    }

    /**
     * Define el valor de la propiedad sltrnfno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSLTRNFNO(BigDecimal value) {
        this.sltrnfno = value;
    }

    /**
     * Obtiene el valor de la propiedad extcharge.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTCHARGE() {
        return extcharge;
    }

    /**
     * Define el valor de la propiedad extcharge.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTCHARGE(String value) {
        this.extcharge = value;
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
     * Obtiene el valor de la propiedad paymentdet.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMENTDET() {
        return paymentdet;
    }

    /**
     * Define el valor de la propiedad paymentdet.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMENTDET(String value) {
        this.paymentdet = value;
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
     * Obtiene el valor de la propiedad paymode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMODE() {
        return paymode;
    }

    /**
     * Define el valor de la propiedad paymode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMODE(String value) {
        this.paymode = value;
    }

    /**
     * Obtiene el valor de la propiedad benacc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENACC() {
        return benacc;
    }

    /**
     * Define el valor de la propiedad benacc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENACC(String value) {
        this.benacc = value;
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
     * {@link TransferSimFullType.PartiesDetails }
     * 
     * 
     * @return
     *     The value of the partiesDetails property.
     */
    public List<TransferSimFullType.PartiesDetails> getPartiesDetails() {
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
     * {@link TransferSimFullType.DocumentDetails }
     * 
     * 
     * @return
     *     The value of the documentDetails property.
     */
    public List<TransferSimFullType.DocumentDetails> getDocumentDetails() {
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
     * {@link TransferSimFullType.TransferLimits }
     * 
     * 
     * @return
     *     The value of the transferLimits property.
     */
    public List<TransferSimFullType.TransferLimits> getTransferLimits() {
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
     *     {@link TransferSimFullType.Limits1 }
     *     
     */
    public TransferSimFullType.Limits1 getLimits1() {
        return limits1;
    }

    /**
     * Define el valor de la propiedad limits1.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimFullType.Limits1 }
     *     
     */
    public void setLimits1(TransferSimFullType.Limits1 value) {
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
     * {@link TransferSimFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<TransferSimFullType.Advices> getAdvices() {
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
     *     {@link TransferSimFullType.TrfrGoodsMas }
     *     
     */
    public TransferSimFullType.TrfrGoodsMas getTrfrGoodsMas() {
        return trfrGoodsMas;
    }

    /**
     * Define el valor de la propiedad trfrGoodsMas.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimFullType.TrfrGoodsMas }
     *     
     */
    public void setTrfrGoodsMas(TransferSimFullType.TrfrGoodsMas value) {
        this.trfrGoodsMas = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondBen.
     * 
     * @return
     *     possible object is
     *     {@link TransferSimFullType.SplcondBen }
     *     
     */
    public TransferSimFullType.SplcondBen getSplcondBen() {
        return splcondBen;
    }

    /**
     * Define el valor de la propiedad splcondBen.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimFullType.SplcondBen }
     *     
     */
    public void setSplcondBen(TransferSimFullType.SplcondBen value) {
        this.splcondBen = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondRecv.
     * 
     * @return
     *     possible object is
     *     {@link TransferSimFullType.SplcondRecv }
     *     
     */
    public TransferSimFullType.SplcondRecv getSplcondRecv() {
        return splcondRecv;
    }

    /**
     * Define el valor de la propiedad splcondRecv.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferSimFullType.SplcondRecv }
     *     
     */
    public void setSplcondRecv(TransferSimFullType.SplcondRecv value) {
        this.splcondRecv = value;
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
     * {@link TransferSimFullType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<TransferSimFullType.Drafts> getDrafts() {
        if (drafts == null) {
            drafts = new ArrayList<>();
        }
        return this.drafts;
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
     * Obtiene el valor de la propiedad event.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsFullType }
     *     
     */
    public EvntsDetailsFullType getEvent() {
        return event;
    }

    /**
     * Define el valor de la propiedad event.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsFullType }
     *     
     */
    public void setEvent(EvntsDetailsFullType value) {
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
        protected List<TransferSimFullType.Advices.Ffts> ffts;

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
         * {@link TransferSimFullType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<TransferSimFullType.Advices.Ffts> getFfts() {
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
        protected List<TransferSimFullType.DocumentDetails.ClauseDeatils> clauseDeatils;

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
         * {@link TransferSimFullType.DocumentDetails.ClauseDeatils }
         * 
         * 
         * @return
         *     The value of the clauseDeatils property.
         */
        public List<TransferSimFullType.DocumentDetails.ClauseDeatils> getClauseDeatils() {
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
     *       <sequence>
     *         <element name="SLNODRAFT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PCTAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUCOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUCO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TELEPHNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FAXNUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OPNPLCYFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICYUTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CVRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSURANCEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAREHOUSEADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TELEXADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SLNODRFTDET" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "slnodraft",
        "drftslno",
        "drfttnr",
        "pctamt",
        "crdaysfrm",
        "drawee",
        "addrs1",
        "addrs2",
        "addrs3",
        "insucompcd",
        "insuco",
        "insuexpdt",
        "insupolcyno",
        "telephno",
        "faxnumber",
        "opnplcyflg",
        "policyutlamt",
        "cvrdt",
        "insuranceamt",
        "warehouseaddr",
        "telexaddr",
        "draftamt",
        "draftpct",
        "draftDetails"
    })
    public static class Drafts {

        @XmlElement(name = "SLNODRAFT")
        protected BigDecimal slnodraft;
        @XmlElement(name = "DRFTSLNO", required = true)
        protected BigDecimal drftslno;
        @XmlElement(name = "DRFTTNR")
        protected BigDecimal drfttnr;
        @XmlElement(name = "PCTAMT")
        protected String pctamt;
        @XmlElement(name = "CRDAYSFRM")
        protected String crdaysfrm;
        @XmlElement(name = "DRAWEE")
        protected String drawee;
        @XmlElement(name = "ADDRS1")
        protected String addrs1;
        @XmlElement(name = "ADDRS2")
        protected String addrs2;
        @XmlElement(name = "ADDRS3")
        protected String addrs3;
        @XmlElement(name = "INSUCOMPCD")
        protected String insucompcd;
        @XmlElement(name = "INSUCO")
        protected String insuco;
        @XmlElement(name = "INSUEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar insuexpdt;
        @XmlElement(name = "INSUPOLCYNO")
        protected String insupolcyno;
        @XmlElement(name = "TELEPHNO")
        protected String telephno;
        @XmlElement(name = "FAXNUMBER")
        protected String faxnumber;
        @XmlElement(name = "OPNPLCYFLG")
        protected String opnplcyflg;
        @XmlElement(name = "POLICYUTLAMT")
        protected BigDecimal policyutlamt;
        @XmlElement(name = "CVRDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar cvrdt;
        @XmlElement(name = "INSURANCEAMT")
        protected BigDecimal insuranceamt;
        @XmlElement(name = "WAREHOUSEADDR")
        protected String warehouseaddr;
        @XmlElement(name = "TELEXADDR")
        protected String telexaddr;
        @XmlElement(name = "DRAFTAMT")
        protected BigDecimal draftamt;
        @XmlElement(name = "DRAFTPCT")
        protected BigDecimal draftpct;
        @XmlElement(name = "Draft-Details")
        protected List<TransferSimFullType.Drafts.DraftDetails> draftDetails;

        /**
         * Obtiene el valor de la propiedad slnodraft.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNODRAFT() {
            return slnodraft;
        }

        /**
         * Define el valor de la propiedad slnodraft.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNODRAFT(BigDecimal value) {
            this.slnodraft = value;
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
         * Obtiene el valor de la propiedad pctamt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCTAMT() {
            return pctamt;
        }

        /**
         * Define el valor de la propiedad pctamt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCTAMT(String value) {
            this.pctamt = value;
        }

        /**
         * Obtiene el valor de la propiedad crdaysfrm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRDAYSFRM() {
            return crdaysfrm;
        }

        /**
         * Define el valor de la propiedad crdaysfrm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRDAYSFRM(String value) {
            this.crdaysfrm = value;
        }

        /**
         * Obtiene el valor de la propiedad drawee.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRAWEE() {
            return drawee;
        }

        /**
         * Define el valor de la propiedad drawee.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRAWEE(String value) {
            this.drawee = value;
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
         * Obtiene el valor de la propiedad insucompcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUCOMPCD() {
            return insucompcd;
        }

        /**
         * Define el valor de la propiedad insucompcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUCOMPCD(String value) {
            this.insucompcd = value;
        }

        /**
         * Obtiene el valor de la propiedad insuco.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUCO() {
            return insuco;
        }

        /**
         * Define el valor de la propiedad insuco.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUCO(String value) {
            this.insuco = value;
        }

        /**
         * Obtiene el valor de la propiedad insuexpdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSUEXPDT() {
            return insuexpdt;
        }

        /**
         * Define el valor de la propiedad insuexpdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSUEXPDT(XMLGregorianCalendar value) {
            this.insuexpdt = value;
        }

        /**
         * Obtiene el valor de la propiedad insupolcyno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUPOLCYNO() {
            return insupolcyno;
        }

        /**
         * Define el valor de la propiedad insupolcyno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUPOLCYNO(String value) {
            this.insupolcyno = value;
        }

        /**
         * Obtiene el valor de la propiedad telephno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEPHNO() {
            return telephno;
        }

        /**
         * Define el valor de la propiedad telephno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEPHNO(String value) {
            this.telephno = value;
        }

        /**
         * Obtiene el valor de la propiedad faxnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFAXNUMBER() {
            return faxnumber;
        }

        /**
         * Define el valor de la propiedad faxnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFAXNUMBER(String value) {
            this.faxnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad opnplcyflg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOPNPLCYFLG() {
            return opnplcyflg;
        }

        /**
         * Define el valor de la propiedad opnplcyflg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOPNPLCYFLG(String value) {
            this.opnplcyflg = value;
        }

        /**
         * Obtiene el valor de la propiedad policyutlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPOLICYUTLAMT() {
            return policyutlamt;
        }

        /**
         * Define el valor de la propiedad policyutlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPOLICYUTLAMT(BigDecimal value) {
            this.policyutlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad cvrdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCVRDT() {
            return cvrdt;
        }

        /**
         * Define el valor de la propiedad cvrdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCVRDT(XMLGregorianCalendar value) {
            this.cvrdt = value;
        }

        /**
         * Obtiene el valor de la propiedad insuranceamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSURANCEAMT() {
            return insuranceamt;
        }

        /**
         * Define el valor de la propiedad insuranceamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSURANCEAMT(BigDecimal value) {
            this.insuranceamt = value;
        }

        /**
         * Obtiene el valor de la propiedad warehouseaddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAREHOUSEADDR() {
            return warehouseaddr;
        }

        /**
         * Define el valor de la propiedad warehouseaddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAREHOUSEADDR(String value) {
            this.warehouseaddr = value;
        }

        /**
         * Obtiene el valor de la propiedad telexaddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEXADDR() {
            return telexaddr;
        }

        /**
         * Define el valor de la propiedad telexaddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEXADDR(String value) {
            this.telexaddr = value;
        }

        /**
         * Obtiene el valor de la propiedad draftamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRAFTAMT() {
            return draftamt;
        }

        /**
         * Define el valor de la propiedad draftamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRAFTAMT(BigDecimal value) {
            this.draftamt = value;
        }

        /**
         * Obtiene el valor de la propiedad draftpct.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDRAFTPCT() {
            return draftpct;
        }

        /**
         * Define el valor de la propiedad draftpct.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDRAFTPCT(BigDecimal value) {
            this.draftpct = value;
        }

        /**
         * Gets the value of the draftDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the draftDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDraftDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TransferSimFullType.Drafts.DraftDetails }
         * 
         * 
         * @return
         *     The value of the draftDetails property.
         */
        public List<TransferSimFullType.Drafts.DraftDetails> getDraftDetails() {
            if (draftDetails == null) {
                draftDetails = new ArrayList<>();
            }
            return this.draftDetails;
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
         *         <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SLNODRFTDET" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "amtnam",
            "amt",
            "slnodrftdet"
        })
        public static class DraftDetails {

            @XmlElement(name = "AMTNAM", required = true)
            protected String amtnam;
            @XmlElement(name = "AMT")
            protected BigDecimal amt;
            @XmlElement(name = "SLNODRFTDET")
            protected BigDecimal slnodrftdet;

            /**
             * Obtiene el valor de la propiedad amtnam.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMTNAM() {
                return amtnam;
            }

            /**
             * Define el valor de la propiedad amtnam.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMTNAM(String value) {
                this.amtnam = value;
            }

            /**
             * Obtiene el valor de la propiedad amt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMT() {
                return amt;
            }

            /**
             * Define el valor de la propiedad amt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMT(BigDecimal value) {
                this.amt = value;
            }

            /**
             * Obtiene el valor de la propiedad slnodrftdet.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSLNODRFTDET() {
                return slnodrftdet;
            }

            /**
             * Define el valor de la propiedad slnodrftdet.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSLNODRFTDET(BigDecimal value) {
                this.slnodrftdet = value;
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
     *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        protected List<TransferSimFullType.TrfrGoodsMas.TrfrGoodsDet> trfrGoodsDet;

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
         * {@link TransferSimFullType.TrfrGoodsMas.TrfrGoodsDet }
         * 
         * 
         * @return
         *     The value of the trfrGoodsDet property.
         */
        public List<TransferSimFullType.TrfrGoodsMas.TrfrGoodsDet> getTrfrGoodsDet() {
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
         *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "goodscode",
            "goodsdescr",
            "noofunits",
            "priceperunit",
            "orignoofunits",
            "origpriceperunit",
            "avlunits"
        })
        public static class TrfrGoodsDet {

            @XmlElement(name = "GOODS_CODE", required = true)
            protected String goodscode;
            @XmlElement(name = "GOODS_DESCR")
            protected String goodsdescr;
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
