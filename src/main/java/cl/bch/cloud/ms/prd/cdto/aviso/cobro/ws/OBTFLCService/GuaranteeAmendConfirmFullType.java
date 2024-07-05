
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
 * <p>Clase Java para GuaranteeAmendConfirm-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeAmendConfirm-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INDECCONAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ADDAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMDSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMNDSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLSRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SNCK_STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SNC_CHK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NO_OF_AMND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RULENARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INCOTRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGFRMBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGPAYNAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNDCHP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONFCHP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CANCEL_REQUEST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENCONFREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNDINITDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPIRY_CONDITION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SPAMNDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACCOUNT_FOR_ISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPCONTREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICE_OF_REDUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHARGE_AMT_ISB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHARGE_CCY_ISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMNDNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="CHRGFRMISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISB_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="URRPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FINAL_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LOCAL_GUA_FINAL_EXP_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="SNDR_RCVR_INFO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FILE_IDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXP_COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_EXP_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_GUA_INC_DEC_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_CURR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOCAL_CURR_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYMT_RETN_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PYMT_RETN_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NO_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TYP_ACTIVITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PYMT_RETN_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDDETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Party-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARTYTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LANGUAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Party-Other-Addrs" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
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
 *         <element name="Goods-Master" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="AVL_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Clause-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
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
 *                   <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="PCTAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Terms-Conds" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TERMS_CONDS" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Schedule" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Full-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Full-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Full-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Full-Type" minOccurs="0"/>
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Full-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Full-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Full-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Full-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Full-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Full-Type" minOccurs="0"/>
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
@XmlType(name = "GuaranteeAmendConfirm-Full-Type", propOrder = {
    "contrefno",
    "ccy",
    "conamt",
    "indecconamt",
    "addamt",
    "postol",
    "negtol",
    "amdstat",
    "verno",
    "amndseqno",
    "issdt",
    "expdt",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "txnstat",
    "authstat",
    "clsrdt",
    "remarks",
    "snckstat",
    "lastsncchkdate",
    "noofamnd",
    "ackrefno",
    "apprule",
    "rulenarrative",
    "expplace",
    "creditavlwith",
    "settlmth",
    "paymntdt",
    "transble",
    "incotrm",
    "chrgfrmben",
    "prdtp",
    "chgpaynar",
    "amndchp",
    "confchp",
    "cancelrequest",
    "expirytype",
    "benconfreqd",
    "amndinitdate",
    "expirycondition",
    "expirydate",
    "spamndno",
    "accountforisb",
    "spcontrefnum",
    "adviceofreduction",
    "spverno",
    "ancmsg",
    "ancmsgfunction",
    "chargeamtisb",
    "userefno",
    "chargeccyisb",
    "amndno",
    "chrgfrmisb",
    "isbdate",
    "reqconfirmparty",
    "urrpref",
    "finalexpirydate",
    "localguafinalexpdate",
    "sndrrcvrinfo",
    "fileident",
    "localguaccy",
    "localguacontractamt",
    "localguaexpcond",
    "localguaexptype",
    "localguaincdecamt",
    "localcurr",
    "localcurrcode",
    "liabtyp",
    "pymtretnamount",
    "pymtretnpercentage",
    "noperiod",
    "typactivity",
    "pymtretnunit",
    "adddetails",
    "benacc",
    "issreq",
    "partyDetails",
    "advicesDetails",
    "goodsMaster",
    "goodsDetails",
    "documentDetails",
    "drafts",
    "splcondBen",
    "splcondRecv",
    "termsConds",
    "schedule",
    "collateralDetails",
    "txnFldMaster",
    "remarksMain",
    "charges",
    "commission",
    "settlements",
    "taxes",
    "master",
    "linkages",
    "instruction",
    "event"
})
public class GuaranteeAmendConfirmFullType {

    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "CONAMT")
    protected BigDecimal conamt;
    @XmlElement(name = "INDECCONAMT")
    protected BigDecimal indecconamt;
    @XmlElement(name = "ADDAMT")
    protected String addamt;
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
    @XmlElement(name = "ISSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdt;
    @XmlElement(name = "EXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expdt;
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
    @XmlElement(name = "CLSRDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar clsrdt;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "SNCK_STAT")
    protected String snckstat;
    @XmlElement(name = "LAST_SNC_CHK_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastsncchkdate;
    @XmlElement(name = "NO_OF_AMND")
    protected BigDecimal noofamnd;
    @XmlElement(name = "ACKREFNO")
    protected String ackrefno;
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
    @XmlElement(name = "TRANSBLE")
    protected String transble;
    @XmlElement(name = "INCOTRM")
    protected String incotrm;
    @XmlElement(name = "CHRGFRMBEN")
    protected String chrgfrmben;
    @XmlElement(name = "PRDTP")
    protected String prdtp;
    @XmlElement(name = "CHGPAYNAR")
    protected String chgpaynar;
    @XmlElement(name = "AMNDCHP")
    protected String amndchp;
    @XmlElement(name = "CONFCHP")
    protected String confchp;
    @XmlElement(name = "CANCEL_REQUEST")
    protected String cancelrequest;
    @XmlElement(name = "EXPIRY_TYPE")
    protected String expirytype;
    @XmlElement(name = "BENCONFREQD")
    protected String benconfreqd;
    @XmlElement(name = "AMNDINITDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amndinitdate;
    @XmlElement(name = "EXPIRY_CONDITION")
    protected String expirycondition;
    @XmlElement(name = "EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expirydate;
    @XmlElement(name = "SPAMNDNO")
    protected BigDecimal spamndno;
    @XmlElement(name = "ACCOUNT_FOR_ISB")
    protected String accountforisb;
    @XmlElement(name = "SPCONTREFNUM")
    protected String spcontrefnum;
    @XmlElement(name = "ADVICE_OF_REDUCTION")
    protected String adviceofreduction;
    @XmlElement(name = "SPVERNO")
    protected BigDecimal spverno;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "CHARGE_AMT_ISB")
    protected BigDecimal chargeamtisb;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "CHARGE_CCY_ISB")
    protected String chargeccyisb;
    @XmlElement(name = "AMNDNO", required = true)
    protected BigDecimal amndno;
    @XmlElement(name = "CHRGFRMISB")
    protected String chrgfrmisb;
    @XmlElement(name = "ISB_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar isbdate;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "URRPREF")
    protected String urrpref;
    @XmlElement(name = "FINAL_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar finalexpirydate;
    @XmlElement(name = "LOCAL_GUA_FINAL_EXP_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar localguafinalexpdate;
    @XmlElement(name = "SNDR_RCVR_INFO")
    protected String sndrrcvrinfo;
    @XmlElement(name = "FILE_IDENT")
    protected String fileident;
    @XmlElement(name = "LOCAL_GUA_CCY")
    protected String localguaccy;
    @XmlElement(name = "LOCAL_GUA_CONTRACT_AMT")
    protected BigDecimal localguacontractamt;
    @XmlElement(name = "LOCAL_GUA_EXP_COND")
    protected String localguaexpcond;
    @XmlElement(name = "LOCAL_GUA_EXP_TYPE")
    protected String localguaexptype;
    @XmlElement(name = "LOCAL_GUA_INC_DEC_AMT")
    protected BigDecimal localguaincdecamt;
    @XmlElement(name = "LOCAL_CURR")
    protected BigDecimal localcurr;
    @XmlElement(name = "LOCAL_CURR_CODE")
    protected String localcurrcode;
    @XmlElement(name = "LIABTYP")
    protected String liabtyp;
    @XmlElement(name = "PYMT_RETN_AMOUNT")
    protected BigDecimal pymtretnamount;
    @XmlElement(name = "PYMT_RETN_PERCENTAGE")
    protected BigDecimal pymtretnpercentage;
    @XmlElement(name = "NO_PERIOD")
    protected BigDecimal noperiod;
    @XmlElement(name = "TYP_ACTIVITY")
    protected String typactivity;
    @XmlElement(name = "PYMT_RETN_UNIT")
    protected String pymtretnunit;
    @XmlElement(name = "ADDDETAILS")
    protected String adddetails;
    @XmlElement(name = "BENACC")
    protected String benacc;
    @XmlElement(name = "ISSREQ")
    protected String issreq;
    @XmlElement(name = "Party-Details")
    protected List<GuaranteeAmendConfirmFullType.PartyDetails> partyDetails;
    @XmlElement(name = "Advices-Details")
    protected List<GuaranteeAmendConfirmFullType.AdvicesDetails> advicesDetails;
    @XmlElement(name = "Goods-Master")
    protected GuaranteeAmendConfirmFullType.GoodsMaster goodsMaster;
    @XmlElement(name = "Goods-Details")
    protected List<GuaranteeAmendConfirmFullType.GoodsDetails> goodsDetails;
    @XmlElement(name = "Document-Details")
    protected List<GuaranteeAmendConfirmFullType.DocumentDetails> documentDetails;
    @XmlElement(name = "Drafts")
    protected List<GuaranteeAmendConfirmFullType.Drafts> drafts;
    @XmlElement(name = "Splcond-Ben")
    protected GuaranteeAmendConfirmFullType.SplcondBen splcondBen;
    @XmlElement(name = "Splcond-Recv")
    protected GuaranteeAmendConfirmFullType.SplcondRecv splcondRecv;
    @XmlElement(name = "Terms-Conds")
    protected List<GuaranteeAmendConfirmFullType.TermsConds> termsConds;
    @XmlElement(name = "Schedule")
    protected List<GuaranteeAmendConfirmFullType.Schedule> schedule;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlFullType collateralDetails;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFFullType txnFldMaster;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsFullType remarksMain;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsFullType charges;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsFullType commission;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsFullType settlements;
    @XmlElement(name = "Taxes")
    protected TxnTaxFullType taxes;
    @XmlElement(name = "Master")
    protected CSCTFDOCFullType master;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsFullType linkages;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsFullType instruction;
    @XmlElement(name = "Event")
    protected EvntsDetailsFullType event;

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
     * Obtiene el valor de la propiedad indecconamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINDECCONAMT() {
        return indecconamt;
    }

    /**
     * Define el valor de la propiedad indecconamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINDECCONAMT(BigDecimal value) {
        this.indecconamt = value;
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
     * Obtiene el valor de la propiedad issdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSDT() {
        return issdt;
    }

    /**
     * Define el valor de la propiedad issdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSDT(XMLGregorianCalendar value) {
        this.issdt = value;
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
     * Obtiene el valor de la propiedad clsrdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLSRDT() {
        return clsrdt;
    }

    /**
     * Define el valor de la propiedad clsrdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLSRDT(XMLGregorianCalendar value) {
        this.clsrdt = value;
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
     * Obtiene el valor de la propiedad ackrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACKREFNO() {
        return ackrefno;
    }

    /**
     * Define el valor de la propiedad ackrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACKREFNO(String value) {
        this.ackrefno = value;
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
     * Obtiene el valor de la propiedad chgpaynar.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGPAYNAR() {
        return chgpaynar;
    }

    /**
     * Define el valor de la propiedad chgpaynar.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGPAYNAR(String value) {
        this.chgpaynar = value;
    }

    /**
     * Obtiene el valor de la propiedad amndchp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMNDCHP() {
        return amndchp;
    }

    /**
     * Define el valor de la propiedad amndchp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMNDCHP(String value) {
        this.amndchp = value;
    }

    /**
     * Obtiene el valor de la propiedad confchp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONFCHP() {
        return confchp;
    }

    /**
     * Define el valor de la propiedad confchp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONFCHP(String value) {
        this.confchp = value;
    }

    /**
     * Obtiene el valor de la propiedad cancelrequest.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCANCELREQUEST() {
        return cancelrequest;
    }

    /**
     * Define el valor de la propiedad cancelrequest.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCANCELREQUEST(String value) {
        this.cancelrequest = value;
    }

    /**
     * Obtiene el valor de la propiedad expirytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPIRYTYPE() {
        return expirytype;
    }

    /**
     * Define el valor de la propiedad expirytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPIRYTYPE(String value) {
        this.expirytype = value;
    }

    /**
     * Obtiene el valor de la propiedad benconfreqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENCONFREQD() {
        return benconfreqd;
    }

    /**
     * Define el valor de la propiedad benconfreqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENCONFREQD(String value) {
        this.benconfreqd = value;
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
     * Obtiene el valor de la propiedad expirycondition.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXPIRYCONDITION() {
        return expirycondition;
    }

    /**
     * Define el valor de la propiedad expirycondition.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXPIRYCONDITION(String value) {
        this.expirycondition = value;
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
     * Obtiene el valor de la propiedad spamndno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSPAMNDNO() {
        return spamndno;
    }

    /**
     * Define el valor de la propiedad spamndno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSPAMNDNO(BigDecimal value) {
        this.spamndno = value;
    }

    /**
     * Obtiene el valor de la propiedad accountforisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTFORISB() {
        return accountforisb;
    }

    /**
     * Define el valor de la propiedad accountforisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTFORISB(String value) {
        this.accountforisb = value;
    }

    /**
     * Obtiene el valor de la propiedad spcontrefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPCONTREFNUM() {
        return spcontrefnum;
    }

    /**
     * Define el valor de la propiedad spcontrefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPCONTREFNUM(String value) {
        this.spcontrefnum = value;
    }

    /**
     * Obtiene el valor de la propiedad adviceofreduction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADVICEOFREDUCTION() {
        return adviceofreduction;
    }

    /**
     * Define el valor de la propiedad adviceofreduction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADVICEOFREDUCTION(String value) {
        this.adviceofreduction = value;
    }

    /**
     * Obtiene el valor de la propiedad spverno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSPVERNO() {
        return spverno;
    }

    /**
     * Define el valor de la propiedad spverno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSPVERNO(BigDecimal value) {
        this.spverno = value;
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
     * Obtiene el valor de la propiedad chargeamtisb.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCHARGEAMTISB() {
        return chargeamtisb;
    }

    /**
     * Define el valor de la propiedad chargeamtisb.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCHARGEAMTISB(BigDecimal value) {
        this.chargeamtisb = value;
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
     * Obtiene el valor de la propiedad chargeccyisb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHARGECCYISB() {
        return chargeccyisb;
    }

    /**
     * Define el valor de la propiedad chargeccyisb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHARGECCYISB(String value) {
        this.chargeccyisb = value;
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
     * Obtiene el valor de la propiedad isbdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISBDATE() {
        return isbdate;
    }

    /**
     * Define el valor de la propiedad isbdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISBDATE(XMLGregorianCalendar value) {
        this.isbdate = value;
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
     * Obtiene el valor de la propiedad finalexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFINALEXPIRYDATE() {
        return finalexpirydate;
    }

    /**
     * Define el valor de la propiedad finalexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFINALEXPIRYDATE(XMLGregorianCalendar value) {
        this.finalexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad localguafinalexpdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLOCALGUAFINALEXPDATE() {
        return localguafinalexpdate;
    }

    /**
     * Define el valor de la propiedad localguafinalexpdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLOCALGUAFINALEXPDATE(XMLGregorianCalendar value) {
        this.localguafinalexpdate = value;
    }

    /**
     * Obtiene el valor de la propiedad sndrrcvrinfo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSNDRRCVRINFO() {
        return sndrrcvrinfo;
    }

    /**
     * Define el valor de la propiedad sndrrcvrinfo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSNDRRCVRINFO(String value) {
        this.sndrrcvrinfo = value;
    }

    /**
     * Obtiene el valor de la propiedad fileident.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFILEIDENT() {
        return fileident;
    }

    /**
     * Define el valor de la propiedad fileident.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFILEIDENT(String value) {
        this.fileident = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUACCY() {
        return localguaccy;
    }

    /**
     * Define el valor de la propiedad localguaccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUACCY(String value) {
        this.localguaccy = value;
    }

    /**
     * Obtiene el valor de la propiedad localguacontractamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOCALGUACONTRACTAMT() {
        return localguacontractamt;
    }

    /**
     * Define el valor de la propiedad localguacontractamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOCALGUACONTRACTAMT(BigDecimal value) {
        this.localguacontractamt = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaexpcond.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAEXPCOND() {
        return localguaexpcond;
    }

    /**
     * Define el valor de la propiedad localguaexpcond.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAEXPCOND(String value) {
        this.localguaexpcond = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaexptype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALGUAEXPTYPE() {
        return localguaexptype;
    }

    /**
     * Define el valor de la propiedad localguaexptype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALGUAEXPTYPE(String value) {
        this.localguaexptype = value;
    }

    /**
     * Obtiene el valor de la propiedad localguaincdecamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLOCALGUAINCDECAMT() {
        return localguaincdecamt;
    }

    /**
     * Define el valor de la propiedad localguaincdecamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLOCALGUAINCDECAMT(BigDecimal value) {
        this.localguaincdecamt = value;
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
     * Obtiene el valor de la propiedad localcurrcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCALCURRCODE() {
        return localcurrcode;
    }

    /**
     * Define el valor de la propiedad localcurrcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCALCURRCODE(String value) {
        this.localcurrcode = value;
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
     * Obtiene el valor de la propiedad pymtretnamount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPYMTRETNAMOUNT() {
        return pymtretnamount;
    }

    /**
     * Define el valor de la propiedad pymtretnamount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPYMTRETNAMOUNT(BigDecimal value) {
        this.pymtretnamount = value;
    }

    /**
     * Obtiene el valor de la propiedad pymtretnpercentage.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPYMTRETNPERCENTAGE() {
        return pymtretnpercentage;
    }

    /**
     * Define el valor de la propiedad pymtretnpercentage.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPYMTRETNPERCENTAGE(BigDecimal value) {
        this.pymtretnpercentage = value;
    }

    /**
     * Obtiene el valor de la propiedad noperiod.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOPERIOD() {
        return noperiod;
    }

    /**
     * Define el valor de la propiedad noperiod.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOPERIOD(BigDecimal value) {
        this.noperiod = value;
    }

    /**
     * Obtiene el valor de la propiedad typactivity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTYPACTIVITY() {
        return typactivity;
    }

    /**
     * Define el valor de la propiedad typactivity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTYPACTIVITY(String value) {
        this.typactivity = value;
    }

    /**
     * Obtiene el valor de la propiedad pymtretnunit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPYMTRETNUNIT() {
        return pymtretnunit;
    }

    /**
     * Define el valor de la propiedad pymtretnunit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPYMTRETNUNIT(String value) {
        this.pymtretnunit = value;
    }

    /**
     * Obtiene el valor de la propiedad adddetails.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDDETAILS() {
        return adddetails;
    }

    /**
     * Define el valor de la propiedad adddetails.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDDETAILS(String value) {
        this.adddetails = value;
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
     * Obtiene el valor de la propiedad issreq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISSREQ() {
        return issreq;
    }

    /**
     * Define el valor de la propiedad issreq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISSREQ(String value) {
        this.issreq = value;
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
     * {@link GuaranteeAmendConfirmFullType.PartyDetails }
     * 
     * 
     * @return
     *     The value of the partyDetails property.
     */
    public List<GuaranteeAmendConfirmFullType.PartyDetails> getPartyDetails() {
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
     * {@link GuaranteeAmendConfirmFullType.AdvicesDetails }
     * 
     * 
     * @return
     *     The value of the advicesDetails property.
     */
    public List<GuaranteeAmendConfirmFullType.AdvicesDetails> getAdvicesDetails() {
        if (advicesDetails == null) {
            advicesDetails = new ArrayList<>();
        }
        return this.advicesDetails;
    }

    /**
     * Obtiene el valor de la propiedad goodsMaster.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeAmendConfirmFullType.GoodsMaster }
     *     
     */
    public GuaranteeAmendConfirmFullType.GoodsMaster getGoodsMaster() {
        return goodsMaster;
    }

    /**
     * Define el valor de la propiedad goodsMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeAmendConfirmFullType.GoodsMaster }
     *     
     */
    public void setGoodsMaster(GuaranteeAmendConfirmFullType.GoodsMaster value) {
        this.goodsMaster = value;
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
     * {@link GuaranteeAmendConfirmFullType.GoodsDetails }
     * 
     * 
     * @return
     *     The value of the goodsDetails property.
     */
    public List<GuaranteeAmendConfirmFullType.GoodsDetails> getGoodsDetails() {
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
     * {@link GuaranteeAmendConfirmFullType.DocumentDetails }
     * 
     * 
     * @return
     *     The value of the documentDetails property.
     */
    public List<GuaranteeAmendConfirmFullType.DocumentDetails> getDocumentDetails() {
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
     * {@link GuaranteeAmendConfirmFullType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<GuaranteeAmendConfirmFullType.Drafts> getDrafts() {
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
     *     {@link GuaranteeAmendConfirmFullType.SplcondBen }
     *     
     */
    public GuaranteeAmendConfirmFullType.SplcondBen getSplcondBen() {
        return splcondBen;
    }

    /**
     * Define el valor de la propiedad splcondBen.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeAmendConfirmFullType.SplcondBen }
     *     
     */
    public void setSplcondBen(GuaranteeAmendConfirmFullType.SplcondBen value) {
        this.splcondBen = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondRecv.
     * 
     * @return
     *     possible object is
     *     {@link GuaranteeAmendConfirmFullType.SplcondRecv }
     *     
     */
    public GuaranteeAmendConfirmFullType.SplcondRecv getSplcondRecv() {
        return splcondRecv;
    }

    /**
     * Define el valor de la propiedad splcondRecv.
     * 
     * @param value
     *     allowed object is
     *     {@link GuaranteeAmendConfirmFullType.SplcondRecv }
     *     
     */
    public void setSplcondRecv(GuaranteeAmendConfirmFullType.SplcondRecv value) {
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
     * {@link GuaranteeAmendConfirmFullType.TermsConds }
     * 
     * 
     * @return
     *     The value of the termsConds property.
     */
    public List<GuaranteeAmendConfirmFullType.TermsConds> getTermsConds() {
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
     * {@link GuaranteeAmendConfirmFullType.Schedule }
     * 
     * 
     * @return
     *     The value of the schedule property.
     */
    public List<GuaranteeAmendConfirmFullType.Schedule> getSchedule() {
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
     *     {@link TXnCltrlFullType }
     *     
     */
    public TXnCltrlFullType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlFullType }
     *     
     */
    public void setCollateralDetails(TXnCltrlFullType value) {
        this.collateralDetails = value;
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
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsFullType }
     *     
     */
    public TxnCommDtlsFullType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsFullType }
     *     
     */
    public void setCommission(TxnCommDtlsFullType value) {
        this.commission = value;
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
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCFullType }
     *     
     */
    public CSCTFDOCFullType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCFullType }
     *     
     */
    public void setMaster(CSCTFDOCFullType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsFullType }
     *     
     */
    public TxnLnkDtlsFullType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsFullType }
     *     
     */
    public void setLinkages(TxnLnkDtlsFullType value) {
        this.linkages = value;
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
        protected List<GuaranteeAmendConfirmFullType.AdvicesDetails.FftDetails> fftDetails;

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
         * {@link GuaranteeAmendConfirmFullType.AdvicesDetails.FftDetails }
         * 
         * 
         * @return
         *     The value of the fftDetails property.
         */
        public List<GuaranteeAmendConfirmFullType.AdvicesDetails.FftDetails> getFftDetails() {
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
            "code",
            "desc"
        })
        public static class FftDetails {

            @XmlElement(name = "CODE")
            protected String code;
            @XmlElement(name = "DESC")
            protected String desc;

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
     *         <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Clause-Details" maxOccurs="unbounded" minOccurs="0">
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
    @XmlType(name = "", propOrder = {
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
        @XmlElement(name = "Clause-Details")
        protected List<GuaranteeAmendConfirmFullType.DocumentDetails.ClauseDetails> clauseDetails;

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
         * {@link GuaranteeAmendConfirmFullType.DocumentDetails.ClauseDetails }
         * 
         * 
         * @return
         *     The value of the clauseDetails property.
         */
        public List<GuaranteeAmendConfirmFullType.DocumentDetails.ClauseDetails> getClauseDetails() {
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
         *     </restriction>
         *   </complexContent>
         * </complexType>
         * }</pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class ClauseDetails {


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
     *         <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="PCTAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "drfttnr",
        "drftslno",
        "pctamt",
        "crdaysfrm",
        "drawee",
        "addrs1",
        "addrs2",
        "addrs3",
        "draftamt",
        "draftpct"
    })
    public static class Drafts {

        @XmlElement(name = "DRFTTNR")
        protected BigDecimal drfttnr;
        @XmlElement(name = "DRFTSLNO", required = true)
        protected BigDecimal drftslno;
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
        @XmlElement(name = "DRAFTAMT")
        protected BigDecimal draftamt;
        @XmlElement(name = "DRAFTPCT")
        protected BigDecimal draftpct;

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
        "goodsdesc",
        "noofunits",
        "priceperunit",
        "avlunits"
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
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "totamt"
    })
    public static class GoodsMaster {

        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "TOTAMT")
        protected BigDecimal totamt;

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
         * Obtiene el valor de la propiedad totamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMT() {
            return totamt;
        }

        /**
         * Define el valor de la propiedad totamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMT(BigDecimal value) {
            this.totamt = value;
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
     *         <element name="PARTYTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PARTYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LANGUAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Party-Other-Addrs" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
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
        "partytype",
        "cifid",
        "custname",
        "countrycd",
        "custrefno",
        "custrefdt",
        "partydesc",
        "address1",
        "address2",
        "address3",
        "address4",
        "language",
        "issuer1",
        "templateid",
        "partyOtherAddrs"
    })
    public static class PartyDetails {

        @XmlElement(name = "PARTYTYPE", required = true)
        protected String partytype;
        @XmlElement(name = "CIFID")
        protected String cifid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "COUNTRYCD")
        protected String countrycd;
        @XmlElement(name = "CUSTREFNO")
        protected String custrefno;
        @XmlElement(name = "CUSTREFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdt;
        @XmlElement(name = "PARTYDESC")
        protected String partydesc;
        @XmlElement(name = "ADDRESS_1")
        protected String address1;
        @XmlElement(name = "ADDRESS_2")
        protected String address2;
        @XmlElement(name = "ADDRESS_3")
        protected String address3;
        @XmlElement(name = "ADDRESS_4")
        protected String address4;
        @XmlElement(name = "LANGUAGE")
        protected String language;
        @XmlElement(name = "ISSUER1")
        protected String issuer1;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;
        @XmlElement(name = "Party-Other-Addrs")
        protected List<GuaranteeAmendConfirmFullType.PartyDetails.PartyOtherAddrs> partyOtherAddrs;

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
         * Obtiene el valor de la propiedad countrycd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRYCD() {
            return countrycd;
        }

        /**
         * Define el valor de la propiedad countrycd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRYCD(String value) {
            this.countrycd = value;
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
         * Obtiene el valor de la propiedad partydesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYDESC() {
            return partydesc;
        }

        /**
         * Define el valor de la propiedad partydesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYDESC(String value) {
            this.partydesc = value;
        }

        /**
         * Obtiene el valor de la propiedad address1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS1() {
            return address1;
        }

        /**
         * Define el valor de la propiedad address1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS1(String value) {
            this.address1 = value;
        }

        /**
         * Obtiene el valor de la propiedad address2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS2() {
            return address2;
        }

        /**
         * Define el valor de la propiedad address2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS2(String value) {
            this.address2 = value;
        }

        /**
         * Obtiene el valor de la propiedad address3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS3() {
            return address3;
        }

        /**
         * Define el valor de la propiedad address3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS3(String value) {
            this.address3 = value;
        }

        /**
         * Obtiene el valor de la propiedad address4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESS4() {
            return address4;
        }

        /**
         * Define el valor de la propiedad address4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESS4(String value) {
            this.address4 = value;
        }

        /**
         * Obtiene el valor de la propiedad language.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLANGUAGE() {
            return language;
        }

        /**
         * Define el valor de la propiedad language.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLANGUAGE(String value) {
            this.language = value;
        }

        /**
         * Obtiene el valor de la propiedad issuer1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSUER1() {
            return issuer1;
        }

        /**
         * Define el valor de la propiedad issuer1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSUER1(String value) {
            this.issuer1 = value;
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
         * {@link GuaranteeAmendConfirmFullType.PartyDetails.PartyOtherAddrs }
         * 
         * 
         * @return
         *     The value of the partyOtherAddrs property.
         */
        public List<GuaranteeAmendConfirmFullType.PartyDetails.PartyOtherAddrs> getPartyOtherAddrs() {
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
            "mediumtype",
            "mediumaddress",
            "accountno1"
        })
        public static class PartyOtherAddrs {

            @XmlElement(name = "MEDIUM_TYPE")
            protected String mediumtype;
            @XmlElement(name = "MEDIUM_ADDRESS")
            protected String mediumaddress;
            @XmlElement(name = "ACCOUNT_NO_1")
            protected String accountno1;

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
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SEQUENCE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "amount",
        "contractrefno",
        "liabtyp",
        "percentage",
        "schduedt",
        "sequenceno"
    })
    public static class Schedule {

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
     *         <element name="TERMS_CONDS" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "termsconds",
        "lineserial",
        "type"
    })
    public static class TermsConds {

        @XmlElement(name = "TERMS_CONDS", required = true)
        protected String termsconds;
        @XmlElement(name = "LINE_SERIAL")
        protected BigDecimal lineserial;
        @XmlElement(name = "TYPE", required = true)
        protected String type;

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

    }

}
