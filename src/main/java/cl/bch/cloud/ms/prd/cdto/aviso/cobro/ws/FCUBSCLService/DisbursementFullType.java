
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
 * <p>Clase Java para Disbursement-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Disbursement-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TRN_BRN_CODE1" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXECUTIONDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECHKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMOUNTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTOMERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Dsbr-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLPRODCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRBNKCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_CCY_EQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEGOCOSTRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENFADD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEFNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEFICIARY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Dsbr-Settl-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OUR_CORRES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CVR_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRANS_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REGULATORY_REP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REGULATORY_REP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Dsbr-Charges" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRBNK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMOCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Dsbr-Checklist" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Dsbr-Remarks" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Dsbr-Userdef" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDNUMBER1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDNUMBER20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELDDATE1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELDDATE10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Dsbr-Advices" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Dsbr-Suppress" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Dsbr-Settlement" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INTRIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRMDRY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRRCVRINFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PYMTDTLS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDRINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBENF5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST1CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST2CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST3CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST4CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BNFINST5CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRNSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHRGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OURCORRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGULATORY_REP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGULATORY_REP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGULATORY_REP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udf-Others" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESCCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR37" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR44" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHAR50" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Char" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LBL_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Num" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Dat" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "Disbursement-Full-Type", propOrder = {
    "actno",
    "trnbrncode1",
    "refno",
    "esn",
    "valdt",
    "executiondate",
    "ccy",
    "totamt",
    "remarks",
    "makerid",
    "makerdtstamp",
    "chechkerid",
    "txnstat",
    "checkerstamp",
    "authstat",
    "accnum",
    "brncd",
    "amtfinanced",
    "amountdisbursed",
    "custid",
    "customername",
    "prodcode",
    "proddesc",
    "dsbrDetail",
    "dsbrCharges",
    "dsbrChecklist",
    "dsbrRemarks",
    "dsbrUserdef",
    "dsbrAdvices",
    "dsbrSuppress",
    "dsbrSettlement",
    "udfOthers",
    "clvwsAccountUdfChar",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfDat"
})
public class DisbursementFullType {

    @XmlElement(name = "ACTNO", required = true)
    protected String actno;
    @XmlElement(name = "TRN_BRN_CODE1", required = true)
    protected String trnbrncode1;
    @XmlElement(name = "REFNO")
    protected String refno;
    @XmlElement(name = "ESN", required = true)
    protected BigDecimal esn;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "EXECUTIONDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar executiondate;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "TOTAMT")
    protected BigDecimal totamt;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "MAKERID")
    protected String makerid;
    @XmlElement(name = "MAKERDTSTAMP")
    protected String makerdtstamp;
    @XmlElement(name = "CHECHKERID")
    protected String chechkerid;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "ACCNUM")
    protected String accnum;
    @XmlElement(name = "BRNCD")
    protected String brncd;
    @XmlElement(name = "AMTFINANCED")
    protected BigDecimal amtfinanced;
    @XmlElement(name = "AMOUNTDISBURSED")
    protected BigDecimal amountdisbursed;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "CUSTOMERNAME")
    protected String customername;
    @XmlElement(name = "PROD_CODE")
    protected String prodcode;
    @XmlElement(name = "PROD_DESC")
    protected String proddesc;
    @XmlElement(name = "Dsbr-Detail")
    protected List<DisbursementFullType.DsbrDetail> dsbrDetail;
    @XmlElement(name = "Dsbr-Charges")
    protected List<DisbursementFullType.DsbrCharges> dsbrCharges;
    @XmlElement(name = "Dsbr-Checklist")
    protected List<DisbursementFullType.DsbrChecklist> dsbrChecklist;
    @XmlElement(name = "Dsbr-Remarks")
    protected DisbursementFullType.DsbrRemarks dsbrRemarks;
    @XmlElement(name = "Dsbr-Userdef")
    protected DisbursementFullType.DsbrUserdef dsbrUserdef;
    @XmlElement(name = "Dsbr-Advices")
    protected List<DisbursementFullType.DsbrAdvices> dsbrAdvices;
    @XmlElement(name = "Dsbr-Suppress")
    protected List<DisbursementFullType.DsbrSuppress> dsbrSuppress;
    @XmlElement(name = "Dsbr-Settlement")
    protected DisbursementFullType.DsbrSettlement dsbrSettlement;
    @XmlElement(name = "Udf-Others")
    protected DisbursementFullType.UdfOthers udfOthers;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<DisbursementFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<DisbursementFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Dat")
    protected List<DisbursementFullType.ClvwsAccountUdfDat> clvwsAccountUdfDat;

    /**
     * Obtiene el valor de la propiedad actno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACTNO() {
        return actno;
    }

    /**
     * Define el valor de la propiedad actno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACTNO(String value) {
        this.actno = value;
    }

    /**
     * Obtiene el valor de la propiedad trnbrncode1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRNBRNCODE1() {
        return trnbrncode1;
    }

    /**
     * Define el valor de la propiedad trnbrncode1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRNBRNCODE1(String value) {
        this.trnbrncode1 = value;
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
     * Obtiene el valor de la propiedad executiondate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXECUTIONDATE() {
        return executiondate;
    }

    /**
     * Define el valor de la propiedad executiondate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXECUTIONDATE(XMLGregorianCalendar value) {
        this.executiondate = value;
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
     * Obtiene el valor de la propiedad makerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERID() {
        return makerid;
    }

    /**
     * Define el valor de la propiedad makerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERID(String value) {
        this.makerid = value;
    }

    /**
     * Obtiene el valor de la propiedad makerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDTSTAMP() {
        return makerdtstamp;
    }

    /**
     * Define el valor de la propiedad makerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDTSTAMP(String value) {
        this.makerdtstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad chechkerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECHKERID() {
        return chechkerid;
    }

    /**
     * Define el valor de la propiedad chechkerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECHKERID(String value) {
        this.chechkerid = value;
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
     * Obtiene el valor de la propiedad accnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNUM() {
        return accnum;
    }

    /**
     * Define el valor de la propiedad accnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNUM(String value) {
        this.accnum = value;
    }

    /**
     * Obtiene el valor de la propiedad brncd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNCD() {
        return brncd;
    }

    /**
     * Define el valor de la propiedad brncd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNCD(String value) {
        this.brncd = value;
    }

    /**
     * Obtiene el valor de la propiedad amtfinanced.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTFINANCED() {
        return amtfinanced;
    }

    /**
     * Define el valor de la propiedad amtfinanced.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTFINANCED(BigDecimal value) {
        this.amtfinanced = value;
    }

    /**
     * Obtiene el valor de la propiedad amountdisbursed.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMOUNTDISBURSED() {
        return amountdisbursed;
    }

    /**
     * Define el valor de la propiedad amountdisbursed.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMOUNTDISBURSED(BigDecimal value) {
        this.amountdisbursed = value;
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
     * Obtiene el valor de la propiedad customername.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERNAME() {
        return customername;
    }

    /**
     * Define el valor de la propiedad customername.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERNAME(String value) {
        this.customername = value;
    }

    /**
     * Obtiene el valor de la propiedad prodcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODCODE() {
        return prodcode;
    }

    /**
     * Define el valor de la propiedad prodcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODCODE(String value) {
        this.prodcode = value;
    }

    /**
     * Obtiene el valor de la propiedad proddesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODDESC() {
        return proddesc;
    }

    /**
     * Define el valor de la propiedad proddesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODDESC(String value) {
        this.proddesc = value;
    }

    /**
     * Gets the value of the dsbrDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the dsbrDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDsbrDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.DsbrDetail }
     * 
     * 
     * @return
     *     The value of the dsbrDetail property.
     */
    public List<DisbursementFullType.DsbrDetail> getDsbrDetail() {
        if (dsbrDetail == null) {
            dsbrDetail = new ArrayList<>();
        }
        return this.dsbrDetail;
    }

    /**
     * Gets the value of the dsbrCharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the dsbrCharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDsbrCharges().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.DsbrCharges }
     * 
     * 
     * @return
     *     The value of the dsbrCharges property.
     */
    public List<DisbursementFullType.DsbrCharges> getDsbrCharges() {
        if (dsbrCharges == null) {
            dsbrCharges = new ArrayList<>();
        }
        return this.dsbrCharges;
    }

    /**
     * Gets the value of the dsbrChecklist property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the dsbrChecklist property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDsbrChecklist().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.DsbrChecklist }
     * 
     * 
     * @return
     *     The value of the dsbrChecklist property.
     */
    public List<DisbursementFullType.DsbrChecklist> getDsbrChecklist() {
        if (dsbrChecklist == null) {
            dsbrChecklist = new ArrayList<>();
        }
        return this.dsbrChecklist;
    }

    /**
     * Obtiene el valor de la propiedad dsbrRemarks.
     * 
     * @return
     *     possible object is
     *     {@link DisbursementFullType.DsbrRemarks }
     *     
     */
    public DisbursementFullType.DsbrRemarks getDsbrRemarks() {
        return dsbrRemarks;
    }

    /**
     * Define el valor de la propiedad dsbrRemarks.
     * 
     * @param value
     *     allowed object is
     *     {@link DisbursementFullType.DsbrRemarks }
     *     
     */
    public void setDsbrRemarks(DisbursementFullType.DsbrRemarks value) {
        this.dsbrRemarks = value;
    }

    /**
     * Obtiene el valor de la propiedad dsbrUserdef.
     * 
     * @return
     *     possible object is
     *     {@link DisbursementFullType.DsbrUserdef }
     *     
     */
    public DisbursementFullType.DsbrUserdef getDsbrUserdef() {
        return dsbrUserdef;
    }

    /**
     * Define el valor de la propiedad dsbrUserdef.
     * 
     * @param value
     *     allowed object is
     *     {@link DisbursementFullType.DsbrUserdef }
     *     
     */
    public void setDsbrUserdef(DisbursementFullType.DsbrUserdef value) {
        this.dsbrUserdef = value;
    }

    /**
     * Gets the value of the dsbrAdvices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the dsbrAdvices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDsbrAdvices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.DsbrAdvices }
     * 
     * 
     * @return
     *     The value of the dsbrAdvices property.
     */
    public List<DisbursementFullType.DsbrAdvices> getDsbrAdvices() {
        if (dsbrAdvices == null) {
            dsbrAdvices = new ArrayList<>();
        }
        return this.dsbrAdvices;
    }

    /**
     * Gets the value of the dsbrSuppress property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the dsbrSuppress property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDsbrSuppress().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.DsbrSuppress }
     * 
     * 
     * @return
     *     The value of the dsbrSuppress property.
     */
    public List<DisbursementFullType.DsbrSuppress> getDsbrSuppress() {
        if (dsbrSuppress == null) {
            dsbrSuppress = new ArrayList<>();
        }
        return this.dsbrSuppress;
    }

    /**
     * Obtiene el valor de la propiedad dsbrSettlement.
     * 
     * @return
     *     possible object is
     *     {@link DisbursementFullType.DsbrSettlement }
     *     
     */
    public DisbursementFullType.DsbrSettlement getDsbrSettlement() {
        return dsbrSettlement;
    }

    /**
     * Define el valor de la propiedad dsbrSettlement.
     * 
     * @param value
     *     allowed object is
     *     {@link DisbursementFullType.DsbrSettlement }
     *     
     */
    public void setDsbrSettlement(DisbursementFullType.DsbrSettlement value) {
        this.dsbrSettlement = value;
    }

    /**
     * Obtiene el valor de la propiedad udfOthers.
     * 
     * @return
     *     possible object is
     *     {@link DisbursementFullType.UdfOthers }
     *     
     */
    public DisbursementFullType.UdfOthers getUdfOthers() {
        return udfOthers;
    }

    /**
     * Define el valor de la propiedad udfOthers.
     * 
     * @param value
     *     allowed object is
     *     {@link DisbursementFullType.UdfOthers }
     *     
     */
    public void setUdfOthers(DisbursementFullType.UdfOthers value) {
        this.udfOthers = value;
    }

    /**
     * Gets the value of the clvwsAccountUdfChar property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfChar property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfChar().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<DisbursementFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<>();
        }
        return this.clvwsAccountUdfChar;
    }

    /**
     * Gets the value of the clvwsAccountUdfNum property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfNum property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfNum().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<DisbursementFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Gets the value of the clvwsAccountUdfDat property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfDat property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfDat().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisbursementFullType.ClvwsAccountUdfDat }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDat property.
     */
    public List<DisbursementFullType.ClvwsAccountUdfDat> getClvwsAccountUdfDat() {
        if (clvwsAccountUdfDat == null) {
            clvwsAccountUdfDat = new ArrayList<>();
        }
        return this.clvwsAccountUdfDat;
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
     *         <element name="ACDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LBL_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "acdescr",
        "lblfieldchar"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "ACDESCR")
        protected String acdescr;
        @XmlElement(name = "LBL_FIELD_CHAR")
        protected String lblfieldchar;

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
         * Obtiene el valor de la propiedad acdescr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACDESCR() {
            return acdescr;
        }

        /**
         * Define el valor de la propiedad acdescr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACDESCR(String value) {
            this.acdescr = value;
        }

        /**
         * Obtiene el valor de la propiedad lblfieldchar.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDCHAR() {
            return lblfieldchar;
        }

        /**
         * Define el valor de la propiedad lblfieldchar.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDCHAR(String value) {
            this.lblfieldchar = value;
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
     *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LBL_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fielddate1",
        "lblfielddate"
    })
    public static class ClvwsAccountUdfDat {

        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "LBL_FIELD_DATE")
        protected String lblfielddate;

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
         * Obtiene el valor de la propiedad lblfielddate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDDATE() {
            return lblfielddate;
        }

        /**
         * Define el valor de la propiedad lblfielddate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDDATE(String value) {
            this.lblfielddate = value;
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
     *         <element name="FIELD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fielddesc",
        "fieldnumber1",
        "lblfieldnum"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_DESC")
        protected String fielddesc;
        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "LBL_FIELD_NUM")
        protected String lblfieldnum;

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
         * Obtiene el valor de la propiedad lblfieldnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLBLFIELDNUM() {
            return lblfieldnum;
        }

        /**
         * Define el valor de la propiedad lblfieldnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLBLFIELDNUM(String value) {
            this.lblfieldnum = value;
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
     *         <element name="EVNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "evnt",
        "msgtype",
        "suppress",
        "priority"
    })
    public static class DsbrAdvices {

        @XmlElement(name = "EVNT", required = true)
        protected String evnt;
        @XmlElement(name = "MSGTYPE", required = true)
        protected String msgtype;
        @XmlElement(name = "SUPPRESS")
        protected String suppress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;

        /**
         * Obtiene el valor de la propiedad evnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVNT() {
            return evnt;
        }

        /**
         * Define el valor de la propiedad evnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVNT(String value) {
            this.evnt = value;
        }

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
         * Obtiene el valor de la propiedad suppress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUPPRESS() {
            return suppress;
        }

        /**
         * Define el valor de la propiedad suppress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUPPRESS(String value) {
            this.suppress = value;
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
     *         <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRBNK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMOCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "sttlmode",
        "sttlccy",
        "settlebranch",
        "sttlprod",
        "extacnm",
        "extacno",
        "clrbnk",
        "clrbrn",
        "prdcat",
        "clgproddr",
        "endpnt",
        "rtngno",
        "sctrcd",
        "cardno",
        "sttlamt",
        "instrno",
        "comoccyeqv",
        "exchrt",
        "compname",
        "settlementseqnum",
        "sttlacc"
    })
    public static class DsbrCharges {

        @XmlElement(name = "STTLMODE")
        protected String sttlmode;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "SETTLEBRANCH")
        protected String settlebranch;
        @XmlElement(name = "STTLPROD")
        protected String sttlprod;
        @XmlElement(name = "EXTACNM")
        protected String extacnm;
        @XmlElement(name = "EXTACNO")
        protected String extacno;
        @XmlElement(name = "CLRBNK")
        protected String clrbnk;
        @XmlElement(name = "CLRBRN")
        protected String clrbrn;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "CLGPRODDR")
        protected String clgproddr;
        @XmlElement(name = "ENDPNT")
        protected String endpnt;
        @XmlElement(name = "RTNGNO")
        protected String rtngno;
        @XmlElement(name = "SCTRCD")
        protected String sctrcd;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "STTLAMT")
        protected BigDecimal sttlamt;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "COMOCCYEQV")
        protected BigDecimal comoccyeqv;
        @XmlElement(name = "EXCHRT")
        protected BigDecimal exchrt;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;

        /**
         * Obtiene el valor de la propiedad sttlmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMODE() {
            return sttlmode;
        }

        /**
         * Define el valor de la propiedad sttlmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMODE(String value) {
            this.sttlmode = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLCCY() {
            return sttlccy;
        }

        /**
         * Define el valor de la propiedad sttlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLCCY(String value) {
            this.sttlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad settlebranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEBRANCH() {
            return settlebranch;
        }

        /**
         * Define el valor de la propiedad settlebranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEBRANCH(String value) {
            this.settlebranch = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlprod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLPROD() {
            return sttlprod;
        }

        /**
         * Define el valor de la propiedad sttlprod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLPROD(String value) {
            this.sttlprod = value;
        }

        /**
         * Obtiene el valor de la propiedad extacnm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNM() {
            return extacnm;
        }

        /**
         * Define el valor de la propiedad extacnm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNM(String value) {
            this.extacnm = value;
        }

        /**
         * Obtiene el valor de la propiedad extacno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNO() {
            return extacno;
        }

        /**
         * Define el valor de la propiedad extacno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNO(String value) {
            this.extacno = value;
        }

        /**
         * Obtiene el valor de la propiedad clrbnk.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRBNK() {
            return clrbnk;
        }

        /**
         * Define el valor de la propiedad clrbnk.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRBNK(String value) {
            this.clrbnk = value;
        }

        /**
         * Obtiene el valor de la propiedad clrbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRBRN() {
            return clrbrn;
        }

        /**
         * Define el valor de la propiedad clrbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRBRN(String value) {
            this.clrbrn = value;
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
         * Obtiene el valor de la propiedad clgproddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODDR() {
            return clgproddr;
        }

        /**
         * Define el valor de la propiedad clgproddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODDR(String value) {
            this.clgproddr = value;
        }

        /**
         * Obtiene el valor de la propiedad endpnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPNT() {
            return endpnt;
        }

        /**
         * Define el valor de la propiedad endpnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPNT(String value) {
            this.endpnt = value;
        }

        /**
         * Obtiene el valor de la propiedad rtngno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTNGNO() {
            return rtngno;
        }

        /**
         * Define el valor de la propiedad rtngno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTNGNO(String value) {
            this.rtngno = value;
        }

        /**
         * Obtiene el valor de la propiedad sctrcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCTRCD() {
            return sctrcd;
        }

        /**
         * Define el valor de la propiedad sctrcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCTRCD(String value) {
            this.sctrcd = value;
        }

        /**
         * Obtiene el valor de la propiedad cardno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCARDNO() {
            return cardno;
        }

        /**
         * Define el valor de la propiedad cardno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCARDNO(String value) {
            this.cardno = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTTLAMT() {
            return sttlamt;
        }

        /**
         * Define el valor de la propiedad sttlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTTLAMT(BigDecimal value) {
            this.sttlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad instrno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRNO() {
            return instrno;
        }

        /**
         * Define el valor de la propiedad instrno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRNO(String value) {
            this.instrno = value;
        }

        /**
         * Obtiene el valor de la propiedad comoccyeqv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOMOCCYEQV() {
            return comoccyeqv;
        }

        /**
         * Define el valor de la propiedad comoccyeqv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOMOCCYEQV(BigDecimal value) {
            this.comoccyeqv = value;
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
         * Obtiene el valor de la propiedad compname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNAME() {
            return compname;
        }

        /**
         * Define el valor de la propiedad compname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNAME(String value) {
            this.compname = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigDecimal value) {
            this.settlementseqnum = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLACC() {
            return sttlacc;
        }

        /**
         * Define el valor de la propiedad sttlacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLACC(String value) {
            this.sttlacc = value;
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
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "desc",
        "checked"
    })
    public static class DsbrChecklist {

        @XmlElement(name = "DESC", required = true)
        protected String desc;
        @XmlElement(name = "CHECKED")
        protected String checked;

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

        /**
         * Obtiene el valor de la propiedad checked.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKED() {
            return checked;
        }

        /**
         * Define el valor de la propiedad checked.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKED(String value) {
            this.checked = value;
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
     *         <element name="STTLMODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLPRODCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRBNKCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTNGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_CCY_EQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEGOCOSTRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENFADD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEFNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEFICIARY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Dsbr-Settl-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OUR_CORRES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CVR_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRANS_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REGULATORY_REP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REGULATORY_REP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "sttlmode",
        "sttlccy",
        "settlebranch",
        "sttlprodcode",
        "extacnm",
        "extacno",
        "clrbnkcd",
        "clrbrn",
        "prdcat",
        "clgproddr",
        "endpnt",
        "rtngno",
        "sctrcd",
        "sttlamt",
        "instrno",
        "loanccyequiv",
        "exchrt",
        "upldsrc",
        "orgexchrate",
        "negorefno",
        "negocostrate",
        "acdesc",
        "settlementseqnum",
        "netdebits",
        "suppressmsg",
        "issbrn",
        "paymentdetails1",
        "paymentdetails4",
        "paymentdetails2",
        "paymentdetails3",
        "sttlacc",
        "benfadd1",
        "benefname",
        "beneficiaryid",
        "dsbrSettlDetails"
    })
    public static class DsbrDetail {

        @XmlElement(name = "STTLMODE", required = true)
        protected String sttlmode;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "SETTLEBRANCH")
        protected String settlebranch;
        @XmlElement(name = "STTLPRODCODE")
        protected String sttlprodcode;
        @XmlElement(name = "EXTACNM")
        protected String extacnm;
        @XmlElement(name = "EXTACNO")
        protected String extacno;
        @XmlElement(name = "CLRBNKCD")
        protected String clrbnkcd;
        @XmlElement(name = "CLRBRN")
        protected String clrbrn;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "CLGPRODDR")
        protected String clgproddr;
        @XmlElement(name = "ENDPNT")
        protected String endpnt;
        @XmlElement(name = "RTNGNO")
        protected String rtngno;
        @XmlElement(name = "SCTRCD")
        protected String sctrcd;
        @XmlElement(name = "STTLAMT")
        protected BigDecimal sttlamt;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "LOAN_CCY_EQUIV")
        protected BigDecimal loanccyequiv;
        @XmlElement(name = "EXCHRT")
        protected BigDecimal exchrt;
        @XmlElement(name = "UPLDSRC")
        protected String upldsrc;
        @XmlElement(name = "ORGEXCHRATE")
        protected BigDecimal orgexchrate;
        @XmlElement(name = "NEGOREFNO")
        protected String negorefno;
        @XmlElement(name = "NEGOCOSTRATE")
        protected BigDecimal negocostrate;
        @XmlElement(name = "AC_DESC")
        protected String acdesc;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "NET_DEBITS")
        protected String netdebits;
        @XmlElement(name = "SUPPRESS_MSG")
        protected String suppressmsg;
        @XmlElement(name = "ISSBRN")
        protected String issbrn;
        @XmlElement(name = "PAYMENT_DETAILS_1")
        protected String paymentdetails1;
        @XmlElement(name = "PAYMENT_DETAILS_4")
        protected String paymentdetails4;
        @XmlElement(name = "PAYMENT_DETAILS_2")
        protected String paymentdetails2;
        @XmlElement(name = "PAYMENT_DETAILS_3")
        protected String paymentdetails3;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "BENFADD1")
        protected String benfadd1;
        @XmlElement(name = "BENEFNAME")
        protected String benefname;
        @XmlElement(name = "BENEFICIARY_ID")
        protected String beneficiaryid;
        @XmlElement(name = "Dsbr-Settl-Details")
        protected List<DisbursementFullType.DsbrDetail.DsbrSettlDetails> dsbrSettlDetails;

        /**
         * Obtiene el valor de la propiedad sttlmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMODE() {
            return sttlmode;
        }

        /**
         * Define el valor de la propiedad sttlmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMODE(String value) {
            this.sttlmode = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLCCY() {
            return sttlccy;
        }

        /**
         * Define el valor de la propiedad sttlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLCCY(String value) {
            this.sttlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad settlebranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEBRANCH() {
            return settlebranch;
        }

        /**
         * Define el valor de la propiedad settlebranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEBRANCH(String value) {
            this.settlebranch = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlprodcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLPRODCODE() {
            return sttlprodcode;
        }

        /**
         * Define el valor de la propiedad sttlprodcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLPRODCODE(String value) {
            this.sttlprodcode = value;
        }

        /**
         * Obtiene el valor de la propiedad extacnm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNM() {
            return extacnm;
        }

        /**
         * Define el valor de la propiedad extacnm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNM(String value) {
            this.extacnm = value;
        }

        /**
         * Obtiene el valor de la propiedad extacno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNO() {
            return extacno;
        }

        /**
         * Define el valor de la propiedad extacno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNO(String value) {
            this.extacno = value;
        }

        /**
         * Obtiene el valor de la propiedad clrbnkcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRBNKCD() {
            return clrbnkcd;
        }

        /**
         * Define el valor de la propiedad clrbnkcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRBNKCD(String value) {
            this.clrbnkcd = value;
        }

        /**
         * Obtiene el valor de la propiedad clrbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRBRN() {
            return clrbrn;
        }

        /**
         * Define el valor de la propiedad clrbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRBRN(String value) {
            this.clrbrn = value;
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
         * Obtiene el valor de la propiedad clgproddr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODDR() {
            return clgproddr;
        }

        /**
         * Define el valor de la propiedad clgproddr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODDR(String value) {
            this.clgproddr = value;
        }

        /**
         * Obtiene el valor de la propiedad endpnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPNT() {
            return endpnt;
        }

        /**
         * Define el valor de la propiedad endpnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPNT(String value) {
            this.endpnt = value;
        }

        /**
         * Obtiene el valor de la propiedad rtngno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTNGNO() {
            return rtngno;
        }

        /**
         * Define el valor de la propiedad rtngno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTNGNO(String value) {
            this.rtngno = value;
        }

        /**
         * Obtiene el valor de la propiedad sctrcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCTRCD() {
            return sctrcd;
        }

        /**
         * Define el valor de la propiedad sctrcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCTRCD(String value) {
            this.sctrcd = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTTLAMT() {
            return sttlamt;
        }

        /**
         * Define el valor de la propiedad sttlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTTLAMT(BigDecimal value) {
            this.sttlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad instrno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRNO() {
            return instrno;
        }

        /**
         * Define el valor de la propiedad instrno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRNO(String value) {
            this.instrno = value;
        }

        /**
         * Obtiene el valor de la propiedad loanccyequiv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANCCYEQUIV() {
            return loanccyequiv;
        }

        /**
         * Define el valor de la propiedad loanccyequiv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANCCYEQUIV(BigDecimal value) {
            this.loanccyequiv = value;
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
         * Obtiene el valor de la propiedad upldsrc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPLDSRC() {
            return upldsrc;
        }

        /**
         * Define el valor de la propiedad upldsrc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPLDSRC(String value) {
            this.upldsrc = value;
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
         * Obtiene el valor de la propiedad negorefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGOREFNO() {
            return negorefno;
        }

        /**
         * Define el valor de la propiedad negorefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGOREFNO(String value) {
            this.negorefno = value;
        }

        /**
         * Obtiene el valor de la propiedad negocostrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGOCOSTRATE() {
            return negocostrate;
        }

        /**
         * Define el valor de la propiedad negocostrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGOCOSTRATE(BigDecimal value) {
            this.negocostrate = value;
        }

        /**
         * Obtiene el valor de la propiedad acdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACDESC() {
            return acdesc;
        }

        /**
         * Define el valor de la propiedad acdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACDESC(String value) {
            this.acdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigDecimal value) {
            this.settlementseqnum = value;
        }

        /**
         * Obtiene el valor de la propiedad netdebits.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETDEBITS() {
            return netdebits;
        }

        /**
         * Define el valor de la propiedad netdebits.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETDEBITS(String value) {
            this.netdebits = value;
        }

        /**
         * Obtiene el valor de la propiedad suppressmsg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUPPRESSMSG() {
            return suppressmsg;
        }

        /**
         * Define el valor de la propiedad suppressmsg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUPPRESSMSG(String value) {
            this.suppressmsg = value;
        }

        /**
         * Obtiene el valor de la propiedad issbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSBRN() {
            return issbrn;
        }

        /**
         * Define el valor de la propiedad issbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSBRN(String value) {
            this.issbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS1() {
            return paymentdetails1;
        }

        /**
         * Define el valor de la propiedad paymentdetails1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS1(String value) {
            this.paymentdetails1 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS4() {
            return paymentdetails4;
        }

        /**
         * Define el valor de la propiedad paymentdetails4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS4(String value) {
            this.paymentdetails4 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS2() {
            return paymentdetails2;
        }

        /**
         * Define el valor de la propiedad paymentdetails2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS2(String value) {
            this.paymentdetails2 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentdetails3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTDETAILS3() {
            return paymentdetails3;
        }

        /**
         * Define el valor de la propiedad paymentdetails3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTDETAILS3(String value) {
            this.paymentdetails3 = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLACC() {
            return sttlacc;
        }

        /**
         * Define el valor de la propiedad sttlacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLACC(String value) {
            this.sttlacc = value;
        }

        /**
         * Obtiene el valor de la propiedad benfadd1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENFADD1() {
            return benfadd1;
        }

        /**
         * Define el valor de la propiedad benfadd1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENFADD1(String value) {
            this.benfadd1 = value;
        }

        /**
         * Obtiene el valor de la propiedad benefname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFNAME() {
            return benefname;
        }

        /**
         * Define el valor de la propiedad benefname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFNAME(String value) {
            this.benefname = value;
        }

        /**
         * Obtiene el valor de la propiedad beneficiaryid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFICIARYID() {
            return beneficiaryid;
        }

        /**
         * Define el valor de la propiedad beneficiaryid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFICIARYID(String value) {
            this.beneficiaryid = value;
        }

        /**
         * Gets the value of the dsbrSettlDetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the dsbrSettlDetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDsbrSettlDetails().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DisbursementFullType.DsbrDetail.DsbrSettlDetails }
         * 
         * 
         * @return
         *     The value of the dsbrSettlDetails property.
         */
        public List<DisbursementFullType.DsbrDetail.DsbrSettlDetails> getDsbrSettlDetails() {
            if (dsbrSettlDetails == null) {
                dsbrSettlDetails = new ArrayList<>();
            }
            return this.dsbrSettlDetails;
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
         *         <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OUR_CORRES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CVR_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRANS_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REGULATORY_REP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REGULATORY_REP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "splitseqno",
            "receiver",
            "ourcorres",
            "chargesdetails",
            "cvrreqd",
            "transtype",
            "intreiminst5",
            "intreiminst4",
            "intreiminst3",
            "intreiminst2",
            "intreiminst1",
            "rcvrcorresp5",
            "rcvrcorresp4",
            "rcvrcorresp3",
            "rcvrcorresp2",
            "rcvrcorresp1",
            "intermediary5",
            "intermediary4",
            "intermediary3",
            "intermediary2",
            "intermediary1",
            "accwithinstn5",
            "accwithinstn4",
            "accwithinstn3",
            "accwithinstn2",
            "accwithinstn1",
            "paymentdetails4",
            "paymentdetails3",
            "paymentdetails2",
            "paymentdetails1",
            "sndrtorcvrinfo6",
            "sndrtorcvrinfo5",
            "sndrtorcvrinfo4",
            "sndrtorcvrinfo3",
            "sndrtorcvrinfo2",
            "sndrtorcvrinfo1",
            "orderinginstitution4",
            "orderinginstitution3",
            "orderinginstitution2",
            "orderinginstitution1",
            "orderinginstitution5",
            "orderingcustomer5",
            "orderingcustomer4",
            "orderingcustomer3",
            "orderingcustomer2",
            "orderingcustomer1",
            "benefinstitution5",
            "benefinstitution4",
            "benefinstitution3",
            "benefinstitution2",
            "benefinstitution1",
            "ultbeneficiary5",
            "ultbeneficiary4",
            "ultbeneficiary3",
            "ultbeneficiary2",
            "ultbeneficiary1",
            "benefinst5FORCOVER",
            "benefinst4FORCOVER",
            "benefinst3FORCOVER",
            "benefinst2FORCOVER",
            "benefinst1FORCOVER",
            "rtgsnetwork",
            "rtgspayment",
            "regrep1",
            "regulatoryrep2",
            "regulatoryrep3"
        })
        public static class DsbrSettlDetails {

            @XmlElement(name = "SPLIT_SEQ_NO")
            protected BigDecimal splitseqno;
            @XmlElement(name = "RECEIVER")
            protected String receiver;
            @XmlElement(name = "OUR_CORRES")
            protected String ourcorres;
            @XmlElement(name = "CHARGES_DETAILS")
            protected String chargesdetails;
            @XmlElement(name = "CVR_REQD")
            protected String cvrreqd;
            @XmlElement(name = "TRANS_TYPE")
            protected String transtype;
            @XmlElement(name = "INT_REIM_INST5")
            protected String intreiminst5;
            @XmlElement(name = "INT_REIM_INST4")
            protected String intreiminst4;
            @XmlElement(name = "INT_REIM_INST3")
            protected String intreiminst3;
            @XmlElement(name = "INT_REIM_INST2")
            protected String intreiminst2;
            @XmlElement(name = "INT_REIM_INST1")
            protected String intreiminst1;
            @XmlElement(name = "RCVR_CORRESP5")
            protected String rcvrcorresp5;
            @XmlElement(name = "RCVR_CORRESP4")
            protected String rcvrcorresp4;
            @XmlElement(name = "RCVR_CORRESP3")
            protected String rcvrcorresp3;
            @XmlElement(name = "RCVR_CORRESP2")
            protected String rcvrcorresp2;
            @XmlElement(name = "RCVR_CORRESP1")
            protected String rcvrcorresp1;
            @XmlElement(name = "INTERMEDIARY5")
            protected String intermediary5;
            @XmlElement(name = "INTERMEDIARY4")
            protected String intermediary4;
            @XmlElement(name = "INTERMEDIARY3")
            protected String intermediary3;
            @XmlElement(name = "INTERMEDIARY2")
            protected String intermediary2;
            @XmlElement(name = "INTERMEDIARY1")
            protected String intermediary1;
            @XmlElement(name = "ACC_WITH_INSTN5")
            protected String accwithinstn5;
            @XmlElement(name = "ACC_WITH_INSTN4")
            protected String accwithinstn4;
            @XmlElement(name = "ACC_WITH_INSTN3")
            protected String accwithinstn3;
            @XmlElement(name = "ACC_WITH_INSTN2")
            protected String accwithinstn2;
            @XmlElement(name = "ACC_WITH_INSTN1")
            protected String accwithinstn1;
            @XmlElement(name = "PAYMENT_DETAILS4")
            protected String paymentdetails4;
            @XmlElement(name = "PAYMENT_DETAILS3")
            protected String paymentdetails3;
            @XmlElement(name = "PAYMENT_DETAILS2")
            protected String paymentdetails2;
            @XmlElement(name = "PAYMENT_DETAILS1")
            protected String paymentdetails1;
            @XmlElement(name = "SNDR_TO_RCVR_INFO6")
            protected String sndrtorcvrinfo6;
            @XmlElement(name = "SNDR_TO_RCVR_INFO5")
            protected String sndrtorcvrinfo5;
            @XmlElement(name = "SNDR_TO_RCVR_INFO4")
            protected String sndrtorcvrinfo4;
            @XmlElement(name = "SNDR_TO_RCVR_INFO3")
            protected String sndrtorcvrinfo3;
            @XmlElement(name = "SNDR_TO_RCVR_INFO2")
            protected String sndrtorcvrinfo2;
            @XmlElement(name = "SNDR_TO_RCVR_INFO1")
            protected String sndrtorcvrinfo1;
            @XmlElement(name = "ORDERING_INSTITUTION4")
            protected String orderinginstitution4;
            @XmlElement(name = "ORDERING_INSTITUTION3")
            protected String orderinginstitution3;
            @XmlElement(name = "ORDERING_INSTITUTION2")
            protected String orderinginstitution2;
            @XmlElement(name = "ORDERING_INSTITUTION1")
            protected String orderinginstitution1;
            @XmlElement(name = "ORDERING_INSTITUTION5")
            protected String orderinginstitution5;
            @XmlElement(name = "ORDERING_CUSTOMER5")
            protected String orderingcustomer5;
            @XmlElement(name = "ORDERING_CUSTOMER4")
            protected String orderingcustomer4;
            @XmlElement(name = "ORDERING_CUSTOMER3")
            protected String orderingcustomer3;
            @XmlElement(name = "ORDERING_CUSTOMER2")
            protected String orderingcustomer2;
            @XmlElement(name = "ORDERING_CUSTOMER1")
            protected String orderingcustomer1;
            @XmlElement(name = "BENEF_INSTITUTION5")
            protected String benefinstitution5;
            @XmlElement(name = "BENEF_INSTITUTION4")
            protected String benefinstitution4;
            @XmlElement(name = "BENEF_INSTITUTION3")
            protected String benefinstitution3;
            @XmlElement(name = "BENEF_INSTITUTION2")
            protected String benefinstitution2;
            @XmlElement(name = "BENEF_INSTITUTION1")
            protected String benefinstitution1;
            @XmlElement(name = "ULT_BENEFICIARY5")
            protected String ultbeneficiary5;
            @XmlElement(name = "ULT_BENEFICIARY4")
            protected String ultbeneficiary4;
            @XmlElement(name = "ULT_BENEFICIARY3")
            protected String ultbeneficiary3;
            @XmlElement(name = "ULT_BENEFICIARY2")
            protected String ultbeneficiary2;
            @XmlElement(name = "ULT_BENEFICIARY1")
            protected String ultbeneficiary1;
            @XmlElement(name = "BENEF_INST5_FOR_COVER")
            protected String benefinst5FORCOVER;
            @XmlElement(name = "BENEF_INST4_FOR_COVER")
            protected String benefinst4FORCOVER;
            @XmlElement(name = "BENEF_INST3_FOR_COVER")
            protected String benefinst3FORCOVER;
            @XmlElement(name = "BENEF_INST2_FOR_COVER")
            protected String benefinst2FORCOVER;
            @XmlElement(name = "BENEF_INST1_FOR_COVER")
            protected String benefinst1FORCOVER;
            @XmlElement(name = "RTGS_NETWORK")
            protected String rtgsnetwork;
            @XmlElement(name = "RTGS_PAYMENT")
            protected String rtgspayment;
            @XmlElement(name = "REGREP1")
            protected String regrep1;
            @XmlElement(name = "REGULATORY_REP2")
            protected String regulatoryrep2;
            @XmlElement(name = "REGULATORY_REP3")
            protected String regulatoryrep3;

            /**
             * Obtiene el valor de la propiedad splitseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSPLITSEQNO() {
                return splitseqno;
            }

            /**
             * Define el valor de la propiedad splitseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSPLITSEQNO(BigDecimal value) {
                this.splitseqno = value;
            }

            /**
             * Obtiene el valor de la propiedad receiver.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRECEIVER() {
                return receiver;
            }

            /**
             * Define el valor de la propiedad receiver.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRECEIVER(String value) {
                this.receiver = value;
            }

            /**
             * Obtiene el valor de la propiedad ourcorres.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOURCORRES() {
                return ourcorres;
            }

            /**
             * Define el valor de la propiedad ourcorres.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOURCORRES(String value) {
                this.ourcorres = value;
            }

            /**
             * Obtiene el valor de la propiedad chargesdetails.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARGESDETAILS() {
                return chargesdetails;
            }

            /**
             * Define el valor de la propiedad chargesdetails.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARGESDETAILS(String value) {
                this.chargesdetails = value;
            }

            /**
             * Obtiene el valor de la propiedad cvrreqd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCVRREQD() {
                return cvrreqd;
            }

            /**
             * Define el valor de la propiedad cvrreqd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCVRREQD(String value) {
                this.cvrreqd = value;
            }

            /**
             * Obtiene el valor de la propiedad transtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRANSTYPE() {
                return transtype;
            }

            /**
             * Define el valor de la propiedad transtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRANSTYPE(String value) {
                this.transtype = value;
            }

            /**
             * Obtiene el valor de la propiedad intreiminst5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTREIMINST5() {
                return intreiminst5;
            }

            /**
             * Define el valor de la propiedad intreiminst5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTREIMINST5(String value) {
                this.intreiminst5 = value;
            }

            /**
             * Obtiene el valor de la propiedad intreiminst4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTREIMINST4() {
                return intreiminst4;
            }

            /**
             * Define el valor de la propiedad intreiminst4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTREIMINST4(String value) {
                this.intreiminst4 = value;
            }

            /**
             * Obtiene el valor de la propiedad intreiminst3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTREIMINST3() {
                return intreiminst3;
            }

            /**
             * Define el valor de la propiedad intreiminst3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTREIMINST3(String value) {
                this.intreiminst3 = value;
            }

            /**
             * Obtiene el valor de la propiedad intreiminst2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTREIMINST2() {
                return intreiminst2;
            }

            /**
             * Define el valor de la propiedad intreiminst2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTREIMINST2(String value) {
                this.intreiminst2 = value;
            }

            /**
             * Obtiene el valor de la propiedad intreiminst1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTREIMINST1() {
                return intreiminst1;
            }

            /**
             * Define el valor de la propiedad intreiminst1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTREIMINST1(String value) {
                this.intreiminst1 = value;
            }

            /**
             * Obtiene el valor de la propiedad rcvrcorresp5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRCVRCORRESP5() {
                return rcvrcorresp5;
            }

            /**
             * Define el valor de la propiedad rcvrcorresp5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRCVRCORRESP5(String value) {
                this.rcvrcorresp5 = value;
            }

            /**
             * Obtiene el valor de la propiedad rcvrcorresp4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRCVRCORRESP4() {
                return rcvrcorresp4;
            }

            /**
             * Define el valor de la propiedad rcvrcorresp4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRCVRCORRESP4(String value) {
                this.rcvrcorresp4 = value;
            }

            /**
             * Obtiene el valor de la propiedad rcvrcorresp3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRCVRCORRESP3() {
                return rcvrcorresp3;
            }

            /**
             * Define el valor de la propiedad rcvrcorresp3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRCVRCORRESP3(String value) {
                this.rcvrcorresp3 = value;
            }

            /**
             * Obtiene el valor de la propiedad rcvrcorresp2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRCVRCORRESP2() {
                return rcvrcorresp2;
            }

            /**
             * Define el valor de la propiedad rcvrcorresp2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRCVRCORRESP2(String value) {
                this.rcvrcorresp2 = value;
            }

            /**
             * Obtiene el valor de la propiedad rcvrcorresp1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRCVRCORRESP1() {
                return rcvrcorresp1;
            }

            /**
             * Define el valor de la propiedad rcvrcorresp1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRCVRCORRESP1(String value) {
                this.rcvrcorresp1 = value;
            }

            /**
             * Obtiene el valor de la propiedad intermediary5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMEDIARY5() {
                return intermediary5;
            }

            /**
             * Define el valor de la propiedad intermediary5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMEDIARY5(String value) {
                this.intermediary5 = value;
            }

            /**
             * Obtiene el valor de la propiedad intermediary4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMEDIARY4() {
                return intermediary4;
            }

            /**
             * Define el valor de la propiedad intermediary4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMEDIARY4(String value) {
                this.intermediary4 = value;
            }

            /**
             * Obtiene el valor de la propiedad intermediary3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMEDIARY3() {
                return intermediary3;
            }

            /**
             * Define el valor de la propiedad intermediary3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMEDIARY3(String value) {
                this.intermediary3 = value;
            }

            /**
             * Obtiene el valor de la propiedad intermediary2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMEDIARY2() {
                return intermediary2;
            }

            /**
             * Define el valor de la propiedad intermediary2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMEDIARY2(String value) {
                this.intermediary2 = value;
            }

            /**
             * Obtiene el valor de la propiedad intermediary1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMEDIARY1() {
                return intermediary1;
            }

            /**
             * Define el valor de la propiedad intermediary1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMEDIARY1(String value) {
                this.intermediary1 = value;
            }

            /**
             * Obtiene el valor de la propiedad accwithinstn5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCWITHINSTN5() {
                return accwithinstn5;
            }

            /**
             * Define el valor de la propiedad accwithinstn5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCWITHINSTN5(String value) {
                this.accwithinstn5 = value;
            }

            /**
             * Obtiene el valor de la propiedad accwithinstn4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCWITHINSTN4() {
                return accwithinstn4;
            }

            /**
             * Define el valor de la propiedad accwithinstn4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCWITHINSTN4(String value) {
                this.accwithinstn4 = value;
            }

            /**
             * Obtiene el valor de la propiedad accwithinstn3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCWITHINSTN3() {
                return accwithinstn3;
            }

            /**
             * Define el valor de la propiedad accwithinstn3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCWITHINSTN3(String value) {
                this.accwithinstn3 = value;
            }

            /**
             * Obtiene el valor de la propiedad accwithinstn2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCWITHINSTN2() {
                return accwithinstn2;
            }

            /**
             * Define el valor de la propiedad accwithinstn2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCWITHINSTN2(String value) {
                this.accwithinstn2 = value;
            }

            /**
             * Obtiene el valor de la propiedad accwithinstn1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCWITHINSTN1() {
                return accwithinstn1;
            }

            /**
             * Define el valor de la propiedad accwithinstn1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCWITHINSTN1(String value) {
                this.accwithinstn1 = value;
            }

            /**
             * Obtiene el valor de la propiedad paymentdetails4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYMENTDETAILS4() {
                return paymentdetails4;
            }

            /**
             * Define el valor de la propiedad paymentdetails4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYMENTDETAILS4(String value) {
                this.paymentdetails4 = value;
            }

            /**
             * Obtiene el valor de la propiedad paymentdetails3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYMENTDETAILS3() {
                return paymentdetails3;
            }

            /**
             * Define el valor de la propiedad paymentdetails3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYMENTDETAILS3(String value) {
                this.paymentdetails3 = value;
            }

            /**
             * Obtiene el valor de la propiedad paymentdetails2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYMENTDETAILS2() {
                return paymentdetails2;
            }

            /**
             * Define el valor de la propiedad paymentdetails2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYMENTDETAILS2(String value) {
                this.paymentdetails2 = value;
            }

            /**
             * Obtiene el valor de la propiedad paymentdetails1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYMENTDETAILS1() {
                return paymentdetails1;
            }

            /**
             * Define el valor de la propiedad paymentdetails1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYMENTDETAILS1(String value) {
                this.paymentdetails1 = value;
            }

            /**
             * Obtiene el valor de la propiedad sndrtorcvrinfo6.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSNDRTORCVRINFO6() {
                return sndrtorcvrinfo6;
            }

            /**
             * Define el valor de la propiedad sndrtorcvrinfo6.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSNDRTORCVRINFO6(String value) {
                this.sndrtorcvrinfo6 = value;
            }

            /**
             * Obtiene el valor de la propiedad sndrtorcvrinfo5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSNDRTORCVRINFO5() {
                return sndrtorcvrinfo5;
            }

            /**
             * Define el valor de la propiedad sndrtorcvrinfo5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSNDRTORCVRINFO5(String value) {
                this.sndrtorcvrinfo5 = value;
            }

            /**
             * Obtiene el valor de la propiedad sndrtorcvrinfo4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSNDRTORCVRINFO4() {
                return sndrtorcvrinfo4;
            }

            /**
             * Define el valor de la propiedad sndrtorcvrinfo4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSNDRTORCVRINFO4(String value) {
                this.sndrtorcvrinfo4 = value;
            }

            /**
             * Obtiene el valor de la propiedad sndrtorcvrinfo3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSNDRTORCVRINFO3() {
                return sndrtorcvrinfo3;
            }

            /**
             * Define el valor de la propiedad sndrtorcvrinfo3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSNDRTORCVRINFO3(String value) {
                this.sndrtorcvrinfo3 = value;
            }

            /**
             * Obtiene el valor de la propiedad sndrtorcvrinfo2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSNDRTORCVRINFO2() {
                return sndrtorcvrinfo2;
            }

            /**
             * Define el valor de la propiedad sndrtorcvrinfo2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSNDRTORCVRINFO2(String value) {
                this.sndrtorcvrinfo2 = value;
            }

            /**
             * Obtiene el valor de la propiedad sndrtorcvrinfo1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSNDRTORCVRINFO1() {
                return sndrtorcvrinfo1;
            }

            /**
             * Define el valor de la propiedad sndrtorcvrinfo1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSNDRTORCVRINFO1(String value) {
                this.sndrtorcvrinfo1 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderinginstitution4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGINSTITUTION4() {
                return orderinginstitution4;
            }

            /**
             * Define el valor de la propiedad orderinginstitution4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGINSTITUTION4(String value) {
                this.orderinginstitution4 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderinginstitution3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGINSTITUTION3() {
                return orderinginstitution3;
            }

            /**
             * Define el valor de la propiedad orderinginstitution3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGINSTITUTION3(String value) {
                this.orderinginstitution3 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderinginstitution2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGINSTITUTION2() {
                return orderinginstitution2;
            }

            /**
             * Define el valor de la propiedad orderinginstitution2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGINSTITUTION2(String value) {
                this.orderinginstitution2 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderinginstitution1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGINSTITUTION1() {
                return orderinginstitution1;
            }

            /**
             * Define el valor de la propiedad orderinginstitution1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGINSTITUTION1(String value) {
                this.orderinginstitution1 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderinginstitution5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGINSTITUTION5() {
                return orderinginstitution5;
            }

            /**
             * Define el valor de la propiedad orderinginstitution5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGINSTITUTION5(String value) {
                this.orderinginstitution5 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderingcustomer5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGCUSTOMER5() {
                return orderingcustomer5;
            }

            /**
             * Define el valor de la propiedad orderingcustomer5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGCUSTOMER5(String value) {
                this.orderingcustomer5 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderingcustomer4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGCUSTOMER4() {
                return orderingcustomer4;
            }

            /**
             * Define el valor de la propiedad orderingcustomer4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGCUSTOMER4(String value) {
                this.orderingcustomer4 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderingcustomer3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGCUSTOMER3() {
                return orderingcustomer3;
            }

            /**
             * Define el valor de la propiedad orderingcustomer3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGCUSTOMER3(String value) {
                this.orderingcustomer3 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderingcustomer2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGCUSTOMER2() {
                return orderingcustomer2;
            }

            /**
             * Define el valor de la propiedad orderingcustomer2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGCUSTOMER2(String value) {
                this.orderingcustomer2 = value;
            }

            /**
             * Obtiene el valor de la propiedad orderingcustomer1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getORDERINGCUSTOMER1() {
                return orderingcustomer1;
            }

            /**
             * Define el valor de la propiedad orderingcustomer1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setORDERINGCUSTOMER1(String value) {
                this.orderingcustomer1 = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinstitution5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINSTITUTION5() {
                return benefinstitution5;
            }

            /**
             * Define el valor de la propiedad benefinstitution5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINSTITUTION5(String value) {
                this.benefinstitution5 = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinstitution4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINSTITUTION4() {
                return benefinstitution4;
            }

            /**
             * Define el valor de la propiedad benefinstitution4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINSTITUTION4(String value) {
                this.benefinstitution4 = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinstitution3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINSTITUTION3() {
                return benefinstitution3;
            }

            /**
             * Define el valor de la propiedad benefinstitution3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINSTITUTION3(String value) {
                this.benefinstitution3 = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinstitution2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINSTITUTION2() {
                return benefinstitution2;
            }

            /**
             * Define el valor de la propiedad benefinstitution2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINSTITUTION2(String value) {
                this.benefinstitution2 = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinstitution1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINSTITUTION1() {
                return benefinstitution1;
            }

            /**
             * Define el valor de la propiedad benefinstitution1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINSTITUTION1(String value) {
                this.benefinstitution1 = value;
            }

            /**
             * Obtiene el valor de la propiedad ultbeneficiary5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getULTBENEFICIARY5() {
                return ultbeneficiary5;
            }

            /**
             * Define el valor de la propiedad ultbeneficiary5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setULTBENEFICIARY5(String value) {
                this.ultbeneficiary5 = value;
            }

            /**
             * Obtiene el valor de la propiedad ultbeneficiary4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getULTBENEFICIARY4() {
                return ultbeneficiary4;
            }

            /**
             * Define el valor de la propiedad ultbeneficiary4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setULTBENEFICIARY4(String value) {
                this.ultbeneficiary4 = value;
            }

            /**
             * Obtiene el valor de la propiedad ultbeneficiary3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getULTBENEFICIARY3() {
                return ultbeneficiary3;
            }

            /**
             * Define el valor de la propiedad ultbeneficiary3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setULTBENEFICIARY3(String value) {
                this.ultbeneficiary3 = value;
            }

            /**
             * Obtiene el valor de la propiedad ultbeneficiary2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getULTBENEFICIARY2() {
                return ultbeneficiary2;
            }

            /**
             * Define el valor de la propiedad ultbeneficiary2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setULTBENEFICIARY2(String value) {
                this.ultbeneficiary2 = value;
            }

            /**
             * Obtiene el valor de la propiedad ultbeneficiary1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getULTBENEFICIARY1() {
                return ultbeneficiary1;
            }

            /**
             * Define el valor de la propiedad ultbeneficiary1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setULTBENEFICIARY1(String value) {
                this.ultbeneficiary1 = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinst5FORCOVER.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINST5FORCOVER() {
                return benefinst5FORCOVER;
            }

            /**
             * Define el valor de la propiedad benefinst5FORCOVER.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINST5FORCOVER(String value) {
                this.benefinst5FORCOVER = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinst4FORCOVER.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINST4FORCOVER() {
                return benefinst4FORCOVER;
            }

            /**
             * Define el valor de la propiedad benefinst4FORCOVER.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINST4FORCOVER(String value) {
                this.benefinst4FORCOVER = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinst3FORCOVER.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINST3FORCOVER() {
                return benefinst3FORCOVER;
            }

            /**
             * Define el valor de la propiedad benefinst3FORCOVER.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINST3FORCOVER(String value) {
                this.benefinst3FORCOVER = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinst2FORCOVER.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINST2FORCOVER() {
                return benefinst2FORCOVER;
            }

            /**
             * Define el valor de la propiedad benefinst2FORCOVER.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINST2FORCOVER(String value) {
                this.benefinst2FORCOVER = value;
            }

            /**
             * Obtiene el valor de la propiedad benefinst1FORCOVER.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENEFINST1FORCOVER() {
                return benefinst1FORCOVER;
            }

            /**
             * Define el valor de la propiedad benefinst1FORCOVER.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENEFINST1FORCOVER(String value) {
                this.benefinst1FORCOVER = value;
            }

            /**
             * Obtiene el valor de la propiedad rtgsnetwork.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRTGSNETWORK() {
                return rtgsnetwork;
            }

            /**
             * Define el valor de la propiedad rtgsnetwork.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRTGSNETWORK(String value) {
                this.rtgsnetwork = value;
            }

            /**
             * Obtiene el valor de la propiedad rtgspayment.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRTGSPAYMENT() {
                return rtgspayment;
            }

            /**
             * Define el valor de la propiedad rtgspayment.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRTGSPAYMENT(String value) {
                this.rtgspayment = value;
            }

            /**
             * Obtiene el valor de la propiedad regrep1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREGREP1() {
                return regrep1;
            }

            /**
             * Define el valor de la propiedad regrep1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREGREP1(String value) {
                this.regrep1 = value;
            }

            /**
             * Obtiene el valor de la propiedad regulatoryrep2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREGULATORYREP2() {
                return regulatoryrep2;
            }

            /**
             * Define el valor de la propiedad regulatoryrep2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREGULATORYREP2(String value) {
                this.regulatoryrep2 = value;
            }

            /**
             * Obtiene el valor de la propiedad regulatoryrep3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREGULATORYREP3() {
                return regulatoryrep3;
            }

            /**
             * Define el valor de la propiedad regulatoryrep3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREGULATORYREP3(String value) {
                this.regulatoryrep3 = value;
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
     *         <element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "remark1",
        "remark2",
        "remark3",
        "remark4",
        "remark5",
        "remark6",
        "remark7",
        "remark8",
        "remark9",
        "remark10"
    })
    public static class DsbrRemarks {

        @XmlElement(name = "REMARK1")
        protected String remark1;
        @XmlElement(name = "REMARK2")
        protected String remark2;
        @XmlElement(name = "REMARK3")
        protected String remark3;
        @XmlElement(name = "REMARK4")
        protected String remark4;
        @XmlElement(name = "REMARK5")
        protected String remark5;
        @XmlElement(name = "REMARK6")
        protected String remark6;
        @XmlElement(name = "REMARK7")
        protected String remark7;
        @XmlElement(name = "REMARK8")
        protected String remark8;
        @XmlElement(name = "REMARK9")
        protected String remark9;
        @XmlElement(name = "REMARK10")
        protected String remark10;

        /**
         * Obtiene el valor de la propiedad remark1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK1() {
            return remark1;
        }

        /**
         * Define el valor de la propiedad remark1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK1(String value) {
            this.remark1 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK2() {
            return remark2;
        }

        /**
         * Define el valor de la propiedad remark2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK2(String value) {
            this.remark2 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK3() {
            return remark3;
        }

        /**
         * Define el valor de la propiedad remark3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK3(String value) {
            this.remark3 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK4() {
            return remark4;
        }

        /**
         * Define el valor de la propiedad remark4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK4(String value) {
            this.remark4 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK5() {
            return remark5;
        }

        /**
         * Define el valor de la propiedad remark5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK5(String value) {
            this.remark5 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK6() {
            return remark6;
        }

        /**
         * Define el valor de la propiedad remark6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK6(String value) {
            this.remark6 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK7() {
            return remark7;
        }

        /**
         * Define el valor de la propiedad remark7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK7(String value) {
            this.remark7 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK8() {
            return remark8;
        }

        /**
         * Define el valor de la propiedad remark8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK8(String value) {
            this.remark8 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK9() {
            return remark9;
        }

        /**
         * Define el valor de la propiedad remark9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK9(String value) {
            this.remark9 = value;
        }

        /**
         * Obtiene el valor de la propiedad remark10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARK10() {
            return remark10;
        }

        /**
         * Define el valor de la propiedad remark10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARK10(String value) {
            this.remark10 = value;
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
     *         <element name="INTRIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRMDRY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRRCVRINFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PYMTDTLS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDRINSTUTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBENF5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST1CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST2CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST3CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST4CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BNFINST5CVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRNSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHRGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OURCORRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGULATORY_REP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGULATORY_REP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGULATORY_REP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "intriminst1",
        "intriminst2",
        "intriminst3",
        "intriminst4",
        "intriminst5",
        "intrmdry1",
        "intrmdry2",
        "intrmdry3",
        "intrmdry4",
        "intrmdry5",
        "sndrrcvrinfo1",
        "sndrrcvrinfo2",
        "sndrrcvrinfo3",
        "sndrrcvrinfo4",
        "sndrrcvrinfo5",
        "sndrrcvrinfo6",
        "pymtdtls1",
        "pymtdtls2",
        "pymtdtls3",
        "pymtdtls4",
        "ordrinstutn1",
        "ordrinstutn2",
        "ordrinstutn3",
        "ordrinstutn4",
        "ordrcust1",
        "ordrcust2",
        "ordrcust3",
        "ordrcust4",
        "bnfinstutn1",
        "bnfinstutn2",
        "bnfinstutn3",
        "bnfinstutn4",
        "bnfinstutn5",
        "ordrcust5",
        "ordrinstutn5",
        "ultbenf1",
        "ultbenf2",
        "ultbenf3",
        "ultbenf4",
        "ultbenf5",
        "bnfinst1CVR",
        "bnfinst2CVR",
        "bnfinst3CVR",
        "bnfinst4CVR",
        "bnfinst5CVR",
        "trnstyp",
        "covrreq",
        "chrgdet",
        "ourcorresp",
        "recvr",
        "rcvrcorresp1",
        "rcvrcorresp2",
        "rcvrcorresp3",
        "rcvrcorresp4",
        "accinst1",
        "accinst2",
        "accinst3",
        "accinst4",
        "accinst5",
        "rcvrcorresp5",
        "regulatoryrep1",
        "regulatoryrep2",
        "regulatoryrep3"
    })
    public static class DsbrSettlement {

        @XmlElement(name = "INTRIMINST1")
        protected String intriminst1;
        @XmlElement(name = "INTRIMINST2")
        protected String intriminst2;
        @XmlElement(name = "INTRIMINST3")
        protected String intriminst3;
        @XmlElement(name = "INTRIMINST4")
        protected String intriminst4;
        @XmlElement(name = "INTRIMINST5")
        protected String intriminst5;
        @XmlElement(name = "INTRMDRY1")
        protected String intrmdry1;
        @XmlElement(name = "INTRMDRY2")
        protected String intrmdry2;
        @XmlElement(name = "INTRMDRY3")
        protected String intrmdry3;
        @XmlElement(name = "INTRMDRY4")
        protected String intrmdry4;
        @XmlElement(name = "INTRMDRY5")
        protected String intrmdry5;
        @XmlElement(name = "SNDRRCVRINFO1")
        protected String sndrrcvrinfo1;
        @XmlElement(name = "SNDRRCVRINFO2")
        protected String sndrrcvrinfo2;
        @XmlElement(name = "SNDRRCVRINFO3")
        protected String sndrrcvrinfo3;
        @XmlElement(name = "SNDRRCVRINFO4")
        protected String sndrrcvrinfo4;
        @XmlElement(name = "SNDRRCVRINFO5")
        protected String sndrrcvrinfo5;
        @XmlElement(name = "SNDRRCVRINFO6")
        protected String sndrrcvrinfo6;
        @XmlElement(name = "PYMTDTLS1")
        protected String pymtdtls1;
        @XmlElement(name = "PYMTDTLS2")
        protected String pymtdtls2;
        @XmlElement(name = "PYMTDTLS3")
        protected String pymtdtls3;
        @XmlElement(name = "PYMTDTLS4")
        protected String pymtdtls4;
        @XmlElement(name = "ORDRINSTUTN1")
        protected String ordrinstutn1;
        @XmlElement(name = "ORDRINSTUTN2")
        protected String ordrinstutn2;
        @XmlElement(name = "ORDRINSTUTN3")
        protected String ordrinstutn3;
        @XmlElement(name = "ORDRINSTUTN4")
        protected String ordrinstutn4;
        @XmlElement(name = "ORDRCUST1")
        protected String ordrcust1;
        @XmlElement(name = "ORDRCUST2")
        protected String ordrcust2;
        @XmlElement(name = "ORDRCUST3")
        protected String ordrcust3;
        @XmlElement(name = "ORDRCUST4")
        protected String ordrcust4;
        @XmlElement(name = "BNFINSTUTN1")
        protected String bnfinstutn1;
        @XmlElement(name = "BNFINSTUTN2")
        protected String bnfinstutn2;
        @XmlElement(name = "BNFINSTUTN3")
        protected String bnfinstutn3;
        @XmlElement(name = "BNFINSTUTN4")
        protected String bnfinstutn4;
        @XmlElement(name = "BNFINSTUTN5")
        protected String bnfinstutn5;
        @XmlElement(name = "ORDRCUST5")
        protected String ordrcust5;
        @XmlElement(name = "ORDRINSTUTN5")
        protected String ordrinstutn5;
        @XmlElement(name = "ULTBENF1")
        protected String ultbenf1;
        @XmlElement(name = "ULTBENF2")
        protected String ultbenf2;
        @XmlElement(name = "ULTBENF3")
        protected String ultbenf3;
        @XmlElement(name = "ULTBENF4")
        protected String ultbenf4;
        @XmlElement(name = "ULTBENF5")
        protected String ultbenf5;
        @XmlElement(name = "BNFINST1CVR")
        protected String bnfinst1CVR;
        @XmlElement(name = "BNFINST2CVR")
        protected String bnfinst2CVR;
        @XmlElement(name = "BNFINST3CVR")
        protected String bnfinst3CVR;
        @XmlElement(name = "BNFINST4CVR")
        protected String bnfinst4CVR;
        @XmlElement(name = "BNFINST5CVR")
        protected String bnfinst5CVR;
        @XmlElement(name = "TRNSTYP")
        protected String trnstyp;
        @XmlElement(name = "COVRREQ")
        protected String covrreq;
        @XmlElement(name = "CHRGDET")
        protected String chrgdet;
        @XmlElement(name = "OURCORRESP")
        protected String ourcorresp;
        @XmlElement(name = "RECVR")
        protected String recvr;
        @XmlElement(name = "RCVRCORRESP1")
        protected String rcvrcorresp1;
        @XmlElement(name = "RCVRCORRESP2")
        protected String rcvrcorresp2;
        @XmlElement(name = "RCVRCORRESP3")
        protected String rcvrcorresp3;
        @XmlElement(name = "RCVRCORRESP4")
        protected String rcvrcorresp4;
        @XmlElement(name = "ACCINST1")
        protected String accinst1;
        @XmlElement(name = "ACCINST2")
        protected String accinst2;
        @XmlElement(name = "ACCINST3")
        protected String accinst3;
        @XmlElement(name = "ACCINST4")
        protected String accinst4;
        @XmlElement(name = "ACCINST5")
        protected String accinst5;
        @XmlElement(name = "RCVRCORRESP5")
        protected String rcvrcorresp5;
        @XmlElement(name = "REGULATORY_REP1")
        protected String regulatoryrep1;
        @XmlElement(name = "REGULATORY_REP2")
        protected String regulatoryrep2;
        @XmlElement(name = "REGULATORY_REP3")
        protected String regulatoryrep3;

        /**
         * Obtiene el valor de la propiedad intriminst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST1() {
            return intriminst1;
        }

        /**
         * Define el valor de la propiedad intriminst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST1(String value) {
            this.intriminst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST2() {
            return intriminst2;
        }

        /**
         * Define el valor de la propiedad intriminst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST2(String value) {
            this.intriminst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST3() {
            return intriminst3;
        }

        /**
         * Define el valor de la propiedad intriminst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST3(String value) {
            this.intriminst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST4() {
            return intriminst4;
        }

        /**
         * Define el valor de la propiedad intriminst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST4(String value) {
            this.intriminst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad intriminst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRIMINST5() {
            return intriminst5;
        }

        /**
         * Define el valor de la propiedad intriminst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRIMINST5(String value) {
            this.intriminst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY1() {
            return intrmdry1;
        }

        /**
         * Define el valor de la propiedad intrmdry1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY1(String value) {
            this.intrmdry1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY2() {
            return intrmdry2;
        }

        /**
         * Define el valor de la propiedad intrmdry2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY2(String value) {
            this.intrmdry2 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY3() {
            return intrmdry3;
        }

        /**
         * Define el valor de la propiedad intrmdry3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY3(String value) {
            this.intrmdry3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY4() {
            return intrmdry4;
        }

        /**
         * Define el valor de la propiedad intrmdry4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY4(String value) {
            this.intrmdry4 = value;
        }

        /**
         * Obtiene el valor de la propiedad intrmdry5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTRMDRY5() {
            return intrmdry5;
        }

        /**
         * Define el valor de la propiedad intrmdry5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTRMDRY5(String value) {
            this.intrmdry5 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO1() {
            return sndrrcvrinfo1;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO1(String value) {
            this.sndrrcvrinfo1 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO2() {
            return sndrrcvrinfo2;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO2(String value) {
            this.sndrrcvrinfo2 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO3() {
            return sndrrcvrinfo3;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO3(String value) {
            this.sndrrcvrinfo3 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO4() {
            return sndrrcvrinfo4;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO4(String value) {
            this.sndrrcvrinfo4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO5() {
            return sndrrcvrinfo5;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO5(String value) {
            this.sndrrcvrinfo5 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrrcvrinfo6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRRCVRINFO6() {
            return sndrrcvrinfo6;
        }

        /**
         * Define el valor de la propiedad sndrrcvrinfo6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRRCVRINFO6(String value) {
            this.sndrrcvrinfo6 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS1() {
            return pymtdtls1;
        }

        /**
         * Define el valor de la propiedad pymtdtls1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS1(String value) {
            this.pymtdtls1 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS2() {
            return pymtdtls2;
        }

        /**
         * Define el valor de la propiedad pymtdtls2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS2(String value) {
            this.pymtdtls2 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS3() {
            return pymtdtls3;
        }

        /**
         * Define el valor de la propiedad pymtdtls3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS3(String value) {
            this.pymtdtls3 = value;
        }

        /**
         * Obtiene el valor de la propiedad pymtdtls4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPYMTDTLS4() {
            return pymtdtls4;
        }

        /**
         * Define el valor de la propiedad pymtdtls4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPYMTDTLS4(String value) {
            this.pymtdtls4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN1() {
            return ordrinstutn1;
        }

        /**
         * Define el valor de la propiedad ordrinstutn1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN1(String value) {
            this.ordrinstutn1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN2() {
            return ordrinstutn2;
        }

        /**
         * Define el valor de la propiedad ordrinstutn2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN2(String value) {
            this.ordrinstutn2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN3() {
            return ordrinstutn3;
        }

        /**
         * Define el valor de la propiedad ordrinstutn3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN3(String value) {
            this.ordrinstutn3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN4() {
            return ordrinstutn4;
        }

        /**
         * Define el valor de la propiedad ordrinstutn4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN4(String value) {
            this.ordrinstutn4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST1() {
            return ordrcust1;
        }

        /**
         * Define el valor de la propiedad ordrcust1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST1(String value) {
            this.ordrcust1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST2() {
            return ordrcust2;
        }

        /**
         * Define el valor de la propiedad ordrcust2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST2(String value) {
            this.ordrcust2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST3() {
            return ordrcust3;
        }

        /**
         * Define el valor de la propiedad ordrcust3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST3(String value) {
            this.ordrcust3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST4() {
            return ordrcust4;
        }

        /**
         * Define el valor de la propiedad ordrcust4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST4(String value) {
            this.ordrcust4 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN1() {
            return bnfinstutn1;
        }

        /**
         * Define el valor de la propiedad bnfinstutn1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN1(String value) {
            this.bnfinstutn1 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN2() {
            return bnfinstutn2;
        }

        /**
         * Define el valor de la propiedad bnfinstutn2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN2(String value) {
            this.bnfinstutn2 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN3() {
            return bnfinstutn3;
        }

        /**
         * Define el valor de la propiedad bnfinstutn3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN3(String value) {
            this.bnfinstutn3 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN4() {
            return bnfinstutn4;
        }

        /**
         * Define el valor de la propiedad bnfinstutn4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN4(String value) {
            this.bnfinstutn4 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinstutn5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINSTUTN5() {
            return bnfinstutn5;
        }

        /**
         * Define el valor de la propiedad bnfinstutn5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINSTUTN5(String value) {
            this.bnfinstutn5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrcust5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRCUST5() {
            return ordrcust5;
        }

        /**
         * Define el valor de la propiedad ordrcust5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRCUST5(String value) {
            this.ordrcust5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordrinstutn5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDRINSTUTN5() {
            return ordrinstutn5;
        }

        /**
         * Define el valor de la propiedad ordrinstutn5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDRINSTUTN5(String value) {
            this.ordrinstutn5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF1() {
            return ultbenf1;
        }

        /**
         * Define el valor de la propiedad ultbenf1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF1(String value) {
            this.ultbenf1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF2() {
            return ultbenf2;
        }

        /**
         * Define el valor de la propiedad ultbenf2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF2(String value) {
            this.ultbenf2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF3() {
            return ultbenf3;
        }

        /**
         * Define el valor de la propiedad ultbenf3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF3(String value) {
            this.ultbenf3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF4() {
            return ultbenf4;
        }

        /**
         * Define el valor de la propiedad ultbenf4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF4(String value) {
            this.ultbenf4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultbenf5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBENF5() {
            return ultbenf5;
        }

        /**
         * Define el valor de la propiedad ultbenf5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBENF5(String value) {
            this.ultbenf5 = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst1CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST1CVR() {
            return bnfinst1CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst1CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST1CVR(String value) {
            this.bnfinst1CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst2CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST2CVR() {
            return bnfinst2CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst2CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST2CVR(String value) {
            this.bnfinst2CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst3CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST3CVR() {
            return bnfinst3CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst3CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST3CVR(String value) {
            this.bnfinst3CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst4CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST4CVR() {
            return bnfinst4CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst4CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST4CVR(String value) {
            this.bnfinst4CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad bnfinst5CVR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBNFINST5CVR() {
            return bnfinst5CVR;
        }

        /**
         * Define el valor de la propiedad bnfinst5CVR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBNFINST5CVR(String value) {
            this.bnfinst5CVR = value;
        }

        /**
         * Obtiene el valor de la propiedad trnstyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRNSTYP() {
            return trnstyp;
        }

        /**
         * Define el valor de la propiedad trnstyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRNSTYP(String value) {
            this.trnstyp = value;
        }

        /**
         * Obtiene el valor de la propiedad covrreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVRREQ() {
            return covrreq;
        }

        /**
         * Define el valor de la propiedad covrreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVRREQ(String value) {
            this.covrreq = value;
        }

        /**
         * Obtiene el valor de la propiedad chrgdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHRGDET() {
            return chrgdet;
        }

        /**
         * Define el valor de la propiedad chrgdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHRGDET(String value) {
            this.chrgdet = value;
        }

        /**
         * Obtiene el valor de la propiedad ourcorresp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOURCORRESP() {
            return ourcorresp;
        }

        /**
         * Define el valor de la propiedad ourcorresp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOURCORRESP(String value) {
            this.ourcorresp = value;
        }

        /**
         * Obtiene el valor de la propiedad recvr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECVR() {
            return recvr;
        }

        /**
         * Define el valor de la propiedad recvr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECVR(String value) {
            this.recvr = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP1() {
            return rcvrcorresp1;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP1(String value) {
            this.rcvrcorresp1 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP2() {
            return rcvrcorresp2;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP2(String value) {
            this.rcvrcorresp2 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP3() {
            return rcvrcorresp3;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP3(String value) {
            this.rcvrcorresp3 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP4() {
            return rcvrcorresp4;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP4(String value) {
            this.rcvrcorresp4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST1() {
            return accinst1;
        }

        /**
         * Define el valor de la propiedad accinst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST1(String value) {
            this.accinst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST2() {
            return accinst2;
        }

        /**
         * Define el valor de la propiedad accinst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST2(String value) {
            this.accinst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST3() {
            return accinst3;
        }

        /**
         * Define el valor de la propiedad accinst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST3(String value) {
            this.accinst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST4() {
            return accinst4;
        }

        /**
         * Define el valor de la propiedad accinst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST4(String value) {
            this.accinst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accinst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINST5() {
            return accinst5;
        }

        /**
         * Define el valor de la propiedad accinst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINST5(String value) {
            this.accinst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorresp5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRESP5() {
            return rcvrcorresp5;
        }

        /**
         * Define el valor de la propiedad rcvrcorresp5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRESP5(String value) {
            this.rcvrcorresp5 = value;
        }

        /**
         * Obtiene el valor de la propiedad regulatoryrep1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGULATORYREP1() {
            return regulatoryrep1;
        }

        /**
         * Define el valor de la propiedad regulatoryrep1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGULATORYREP1(String value) {
            this.regulatoryrep1 = value;
        }

        /**
         * Obtiene el valor de la propiedad regulatoryrep2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGULATORYREP2() {
            return regulatoryrep2;
        }

        /**
         * Define el valor de la propiedad regulatoryrep2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGULATORYREP2(String value) {
            this.regulatoryrep2 = value;
        }

        /**
         * Obtiene el valor de la propiedad regulatoryrep3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGULATORYREP3() {
            return regulatoryrep3;
        }

        /**
         * Define el valor de la propiedad regulatoryrep3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGULATORYREP3(String value) {
            this.regulatoryrep3 = value;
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
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "msgtype"
    })
    public static class DsbrSuppress {

        @XmlElement(name = "MSGTYPE", required = true)
        protected String msgtype;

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
     *         <element name="FIELDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDNUMBER1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDNUMBER20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELDDATE1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELDDATE10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "fieldchar2",
        "fieldchar3",
        "fieldchar4",
        "fieldchar5",
        "fieldchar6",
        "fieldchar7",
        "fieldchar8",
        "fieldchar9",
        "fieldchar10",
        "fieldchar11",
        "fieldchar12",
        "fieldchar13",
        "fieldchar14",
        "fieldchar15",
        "fieldchar16",
        "fieldchar17",
        "fieldchar18",
        "fieldchar19",
        "fieldchar20",
        "fieldnumber1",
        "fieldnumber2",
        "fieldnumber3",
        "fieldnumber4",
        "fieldnumber5",
        "fieldnumber6",
        "fieldnumber7",
        "fieldnumber8",
        "fieldnumber9",
        "fieldnumber10",
        "fieldnumber11",
        "fieldnumber12",
        "fieldnumber13",
        "fieldnumber14",
        "fieldnumber15",
        "fieldnumber16",
        "fieldnumber17",
        "fieldnumber18",
        "fieldnumber19",
        "fieldnumber20",
        "fielddate1",
        "fielddate2",
        "fielddate3",
        "fielddate5",
        "fielddate6",
        "fielddate7",
        "fielddate8",
        "fielddate9",
        "fielddate10"
    })
    public static class DsbrUserdef {

        @XmlElement(name = "FIELDCHAR1")
        protected String fieldchar1;
        @XmlElement(name = "FIELDCHAR2")
        protected String fieldchar2;
        @XmlElement(name = "FIELDCHAR3")
        protected String fieldchar3;
        @XmlElement(name = "FIELDCHAR4")
        protected String fieldchar4;
        @XmlElement(name = "FIELDCHAR5")
        protected String fieldchar5;
        @XmlElement(name = "FIELDCHAR6")
        protected String fieldchar6;
        @XmlElement(name = "FIELDCHAR7")
        protected String fieldchar7;
        @XmlElement(name = "FIELDCHAR8")
        protected String fieldchar8;
        @XmlElement(name = "FIELDCHAR9")
        protected String fieldchar9;
        @XmlElement(name = "FIELDCHAR10")
        protected String fieldchar10;
        @XmlElement(name = "FIELDCHAR11")
        protected String fieldchar11;
        @XmlElement(name = "FIELDCHAR12")
        protected String fieldchar12;
        @XmlElement(name = "FIELDCHAR13")
        protected String fieldchar13;
        @XmlElement(name = "FIELDCHAR14")
        protected String fieldchar14;
        @XmlElement(name = "FIELDCHAR15")
        protected String fieldchar15;
        @XmlElement(name = "FIELDCHAR16")
        protected String fieldchar16;
        @XmlElement(name = "FIELDCHAR17")
        protected String fieldchar17;
        @XmlElement(name = "FIELDCHAR18")
        protected String fieldchar18;
        @XmlElement(name = "FIELDCHAR19")
        protected String fieldchar19;
        @XmlElement(name = "FIELDCHAR20")
        protected String fieldchar20;
        @XmlElement(name = "FIELDNUMBER1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "FIELDNUMBER2")
        protected BigDecimal fieldnumber2;
        @XmlElement(name = "FIELDNUMBER3")
        protected BigDecimal fieldnumber3;
        @XmlElement(name = "FIELDNUMBER4")
        protected BigDecimal fieldnumber4;
        @XmlElement(name = "FIELDNUMBER5")
        protected BigDecimal fieldnumber5;
        @XmlElement(name = "FIELDNUMBER6")
        protected BigDecimal fieldnumber6;
        @XmlElement(name = "FIELDNUMBER7")
        protected BigDecimal fieldnumber7;
        @XmlElement(name = "FIELDNUMBER8")
        protected BigDecimal fieldnumber8;
        @XmlElement(name = "FIELDNUMBER9")
        protected BigDecimal fieldnumber9;
        @XmlElement(name = "FIELDNUMBER10")
        protected BigDecimal fieldnumber10;
        @XmlElement(name = "FIELDNUMBER11")
        protected BigDecimal fieldnumber11;
        @XmlElement(name = "FIELDNUMBER12")
        protected BigDecimal fieldnumber12;
        @XmlElement(name = "FIELDNUMBER13")
        protected BigDecimal fieldnumber13;
        @XmlElement(name = "FIELDNUMBER14")
        protected BigDecimal fieldnumber14;
        @XmlElement(name = "FIELDNUMBER15")
        protected BigDecimal fieldnumber15;
        @XmlElement(name = "FIELDNUMBER16")
        protected BigDecimal fieldnumber16;
        @XmlElement(name = "FIELDNUMBER17")
        protected BigDecimal fieldnumber17;
        @XmlElement(name = "FIELDNUMBER18")
        protected BigDecimal fieldnumber18;
        @XmlElement(name = "FIELDNUMBER19")
        protected BigDecimal fieldnumber19;
        @XmlElement(name = "FIELDNUMBER20")
        protected BigDecimal fieldnumber20;
        @XmlElement(name = "FIELDDATE1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "FIELDDATE2")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate2;
        @XmlElement(name = "FIELDDATE3")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate3;
        @XmlElement(name = "FIELDDATE5")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate5;
        @XmlElement(name = "FIELDDATE6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate6;
        @XmlElement(name = "FIELDDATE7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate7;
        @XmlElement(name = "FIELDDATE8")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate8;
        @XmlElement(name = "FIELDDATE9")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate9;
        @XmlElement(name = "FIELDDATE10")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate10;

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
         * Obtiene el valor de la propiedad fieldchar2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR2() {
            return fieldchar2;
        }

        /**
         * Define el valor de la propiedad fieldchar2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR2(String value) {
            this.fieldchar2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR3() {
            return fieldchar3;
        }

        /**
         * Define el valor de la propiedad fieldchar3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR3(String value) {
            this.fieldchar3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR4() {
            return fieldchar4;
        }

        /**
         * Define el valor de la propiedad fieldchar4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR4(String value) {
            this.fieldchar4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR5() {
            return fieldchar5;
        }

        /**
         * Define el valor de la propiedad fieldchar5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR5(String value) {
            this.fieldchar5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR6() {
            return fieldchar6;
        }

        /**
         * Define el valor de la propiedad fieldchar6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR6(String value) {
            this.fieldchar6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR7() {
            return fieldchar7;
        }

        /**
         * Define el valor de la propiedad fieldchar7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR7(String value) {
            this.fieldchar7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR8() {
            return fieldchar8;
        }

        /**
         * Define el valor de la propiedad fieldchar8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR8(String value) {
            this.fieldchar8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR9() {
            return fieldchar9;
        }

        /**
         * Define el valor de la propiedad fieldchar9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR9(String value) {
            this.fieldchar9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR10() {
            return fieldchar10;
        }

        /**
         * Define el valor de la propiedad fieldchar10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR10(String value) {
            this.fieldchar10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR11() {
            return fieldchar11;
        }

        /**
         * Define el valor de la propiedad fieldchar11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR11(String value) {
            this.fieldchar11 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR12() {
            return fieldchar12;
        }

        /**
         * Define el valor de la propiedad fieldchar12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR12(String value) {
            this.fieldchar12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar13.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR13() {
            return fieldchar13;
        }

        /**
         * Define el valor de la propiedad fieldchar13.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR13(String value) {
            this.fieldchar13 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar14.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR14() {
            return fieldchar14;
        }

        /**
         * Define el valor de la propiedad fieldchar14.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR14(String value) {
            this.fieldchar14 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar15.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR15() {
            return fieldchar15;
        }

        /**
         * Define el valor de la propiedad fieldchar15.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR15(String value) {
            this.fieldchar15 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar16.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR16() {
            return fieldchar16;
        }

        /**
         * Define el valor de la propiedad fieldchar16.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR16(String value) {
            this.fieldchar16 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar17.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR17() {
            return fieldchar17;
        }

        /**
         * Define el valor de la propiedad fieldchar17.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR17(String value) {
            this.fieldchar17 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar18.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR18() {
            return fieldchar18;
        }

        /**
         * Define el valor de la propiedad fieldchar18.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR18(String value) {
            this.fieldchar18 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar19.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR19() {
            return fieldchar19;
        }

        /**
         * Define el valor de la propiedad fieldchar19.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR19(String value) {
            this.fieldchar19 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldchar20.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDCHAR20() {
            return fieldchar20;
        }

        /**
         * Define el valor de la propiedad fieldchar20.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDCHAR20(String value) {
            this.fieldchar20 = value;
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
         * Obtiene el valor de la propiedad fieldnumber2.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER2() {
            return fieldnumber2;
        }

        /**
         * Define el valor de la propiedad fieldnumber2.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER2(BigDecimal value) {
            this.fieldnumber2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber3.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER3() {
            return fieldnumber3;
        }

        /**
         * Define el valor de la propiedad fieldnumber3.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER3(BigDecimal value) {
            this.fieldnumber3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber4.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER4() {
            return fieldnumber4;
        }

        /**
         * Define el valor de la propiedad fieldnumber4.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER4(BigDecimal value) {
            this.fieldnumber4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber5.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER5() {
            return fieldnumber5;
        }

        /**
         * Define el valor de la propiedad fieldnumber5.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER5(BigDecimal value) {
            this.fieldnumber5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber6.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER6() {
            return fieldnumber6;
        }

        /**
         * Define el valor de la propiedad fieldnumber6.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER6(BigDecimal value) {
            this.fieldnumber6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber7.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER7() {
            return fieldnumber7;
        }

        /**
         * Define el valor de la propiedad fieldnumber7.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER7(BigDecimal value) {
            this.fieldnumber7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber8.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER8() {
            return fieldnumber8;
        }

        /**
         * Define el valor de la propiedad fieldnumber8.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER8(BigDecimal value) {
            this.fieldnumber8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber9.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER9() {
            return fieldnumber9;
        }

        /**
         * Define el valor de la propiedad fieldnumber9.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER9(BigDecimal value) {
            this.fieldnumber9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber10.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER10() {
            return fieldnumber10;
        }

        /**
         * Define el valor de la propiedad fieldnumber10.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER10(BigDecimal value) {
            this.fieldnumber10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber11.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER11() {
            return fieldnumber11;
        }

        /**
         * Define el valor de la propiedad fieldnumber11.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER11(BigDecimal value) {
            this.fieldnumber11 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber12.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER12() {
            return fieldnumber12;
        }

        /**
         * Define el valor de la propiedad fieldnumber12.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER12(BigDecimal value) {
            this.fieldnumber12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber13.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER13() {
            return fieldnumber13;
        }

        /**
         * Define el valor de la propiedad fieldnumber13.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER13(BigDecimal value) {
            this.fieldnumber13 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber14.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER14() {
            return fieldnumber14;
        }

        /**
         * Define el valor de la propiedad fieldnumber14.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER14(BigDecimal value) {
            this.fieldnumber14 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber15.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER15() {
            return fieldnumber15;
        }

        /**
         * Define el valor de la propiedad fieldnumber15.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER15(BigDecimal value) {
            this.fieldnumber15 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber16.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER16() {
            return fieldnumber16;
        }

        /**
         * Define el valor de la propiedad fieldnumber16.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER16(BigDecimal value) {
            this.fieldnumber16 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber17.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER17() {
            return fieldnumber17;
        }

        /**
         * Define el valor de la propiedad fieldnumber17.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER17(BigDecimal value) {
            this.fieldnumber17 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber18.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER18() {
            return fieldnumber18;
        }

        /**
         * Define el valor de la propiedad fieldnumber18.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER18(BigDecimal value) {
            this.fieldnumber18 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber19.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER19() {
            return fieldnumber19;
        }

        /**
         * Define el valor de la propiedad fieldnumber19.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER19(BigDecimal value) {
            this.fieldnumber19 = value;
        }

        /**
         * Obtiene el valor de la propiedad fieldnumber20.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDNUMBER20() {
            return fieldnumber20;
        }

        /**
         * Define el valor de la propiedad fieldnumber20.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDNUMBER20(BigDecimal value) {
            this.fieldnumber20 = value;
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
         * Obtiene el valor de la propiedad fielddate2.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE2() {
            return fielddate2;
        }

        /**
         * Define el valor de la propiedad fielddate2.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE2(XMLGregorianCalendar value) {
            this.fielddate2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate3.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE3() {
            return fielddate3;
        }

        /**
         * Define el valor de la propiedad fielddate3.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE3(XMLGregorianCalendar value) {
            this.fielddate3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate5.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE5() {
            return fielddate5;
        }

        /**
         * Define el valor de la propiedad fielddate5.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE5(XMLGregorianCalendar value) {
            this.fielddate5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate6.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE6() {
            return fielddate6;
        }

        /**
         * Define el valor de la propiedad fielddate6.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE6(XMLGregorianCalendar value) {
            this.fielddate6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate7.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE7() {
            return fielddate7;
        }

        /**
         * Define el valor de la propiedad fielddate7.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE7(XMLGregorianCalendar value) {
            this.fielddate7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate8.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE8() {
            return fielddate8;
        }

        /**
         * Define el valor de la propiedad fielddate8.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE8(XMLGregorianCalendar value) {
            this.fielddate8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate9.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE9() {
            return fielddate9;
        }

        /**
         * Define el valor de la propiedad fielddate9.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE9(XMLGregorianCalendar value) {
            this.fielddate9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fielddate10.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE10() {
            return fielddate10;
        }

        /**
         * Define el valor de la propiedad fielddate10.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE10(XMLGregorianCalendar value) {
            this.fielddate10 = value;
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
     *         <element name="DESCCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR25" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR26" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR37" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR44" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHAR50" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "descchar1",
        "descchar2",
        "descchar3",
        "descchar4",
        "descchar5",
        "descchar6",
        "descchar7",
        "descchar8",
        "descchar9",
        "descchar10",
        "descchar11",
        "descchar12",
        "descchar13",
        "descchar14",
        "descchar15",
        "descchar16",
        "descchar17",
        "descchar18",
        "descchar19",
        "descchar20",
        "descchar21",
        "descchar22",
        "descchar23",
        "descchar24",
        "descchar25",
        "descchar26",
        "descchar27",
        "descchar28",
        "descchar29",
        "descchar30",
        "descchar31",
        "descchar32",
        "descchar33",
        "descchar34",
        "descchar35",
        "descchar36",
        "descchar37",
        "descchar38",
        "descchar39",
        "descchar40",
        "descchar41",
        "descchar42",
        "descchar43",
        "descchar44",
        "descchar45",
        "descchar46",
        "descchar47",
        "descchar48",
        "descchar49",
        "descchar50"
    })
    public static class UdfOthers {

        @XmlElement(name = "DESCCHAR1")
        protected String descchar1;
        @XmlElement(name = "DESCCHAR2")
        protected String descchar2;
        @XmlElement(name = "DESCCHAR3")
        protected String descchar3;
        @XmlElement(name = "DESCCHAR4")
        protected String descchar4;
        @XmlElement(name = "DESCCHAR5")
        protected String descchar5;
        @XmlElement(name = "DESCCHAR6")
        protected String descchar6;
        @XmlElement(name = "DESCCHAR7")
        protected String descchar7;
        @XmlElement(name = "DESCCHAR8")
        protected String descchar8;
        @XmlElement(name = "DESCCHAR9")
        protected String descchar9;
        @XmlElement(name = "DESCCHAR10")
        protected String descchar10;
        @XmlElement(name = "DESCCHAR11")
        protected String descchar11;
        @XmlElement(name = "DESCCHAR12")
        protected String descchar12;
        @XmlElement(name = "DESCCHAR13")
        protected String descchar13;
        @XmlElement(name = "DESCCHAR14")
        protected String descchar14;
        @XmlElement(name = "DESCCHAR15")
        protected String descchar15;
        @XmlElement(name = "DESCCHAR16")
        protected String descchar16;
        @XmlElement(name = "DESCCHAR17")
        protected String descchar17;
        @XmlElement(name = "DESCCHAR18")
        protected String descchar18;
        @XmlElement(name = "DESCCHAR19")
        protected String descchar19;
        @XmlElement(name = "DESCCHAR20")
        protected String descchar20;
        @XmlElement(name = "DESCCHAR21")
        protected String descchar21;
        @XmlElement(name = "DESCCHAR22")
        protected String descchar22;
        @XmlElement(name = "DESCCHAR23")
        protected String descchar23;
        @XmlElement(name = "DESCCHAR24")
        protected String descchar24;
        @XmlElement(name = "DESCCHAR25")
        protected String descchar25;
        @XmlElement(name = "DESCCHAR26")
        protected String descchar26;
        @XmlElement(name = "DESCCHAR27")
        protected String descchar27;
        @XmlElement(name = "DESCCHAR28")
        protected String descchar28;
        @XmlElement(name = "DESCCHAR29")
        protected String descchar29;
        @XmlElement(name = "DESCCHAR30")
        protected String descchar30;
        @XmlElement(name = "DESCCHAR31")
        protected String descchar31;
        @XmlElement(name = "DESCCHAR32")
        protected String descchar32;
        @XmlElement(name = "DESCCHAR33")
        protected String descchar33;
        @XmlElement(name = "DESCCHAR34")
        protected String descchar34;
        @XmlElement(name = "DESCCHAR35")
        protected String descchar35;
        @XmlElement(name = "DESCCHAR36")
        protected String descchar36;
        @XmlElement(name = "DESCCHAR37")
        protected String descchar37;
        @XmlElement(name = "DESCCHAR38")
        protected String descchar38;
        @XmlElement(name = "DESCCHAR39")
        protected String descchar39;
        @XmlElement(name = "DESCCHAR40")
        protected String descchar40;
        @XmlElement(name = "DESCCHAR41")
        protected String descchar41;
        @XmlElement(name = "DESCCHAR42")
        protected String descchar42;
        @XmlElement(name = "DESCCHAR43")
        protected String descchar43;
        @XmlElement(name = "DESCCHAR44")
        protected String descchar44;
        @XmlElement(name = "DESCCHAR45")
        protected String descchar45;
        @XmlElement(name = "DESCCHAR46")
        protected String descchar46;
        @XmlElement(name = "DESCCHAR47")
        protected String descchar47;
        @XmlElement(name = "DESCCHAR48")
        protected String descchar48;
        @XmlElement(name = "DESCCHAR49")
        protected String descchar49;
        @XmlElement(name = "DESCCHAR50")
        protected String descchar50;

        /**
         * Obtiene el valor de la propiedad descchar1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR1() {
            return descchar1;
        }

        /**
         * Define el valor de la propiedad descchar1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR1(String value) {
            this.descchar1 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR2() {
            return descchar2;
        }

        /**
         * Define el valor de la propiedad descchar2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR2(String value) {
            this.descchar2 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR3() {
            return descchar3;
        }

        /**
         * Define el valor de la propiedad descchar3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR3(String value) {
            this.descchar3 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR4() {
            return descchar4;
        }

        /**
         * Define el valor de la propiedad descchar4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR4(String value) {
            this.descchar4 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR5() {
            return descchar5;
        }

        /**
         * Define el valor de la propiedad descchar5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR5(String value) {
            this.descchar5 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR6() {
            return descchar6;
        }

        /**
         * Define el valor de la propiedad descchar6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR6(String value) {
            this.descchar6 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR7() {
            return descchar7;
        }

        /**
         * Define el valor de la propiedad descchar7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR7(String value) {
            this.descchar7 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR8() {
            return descchar8;
        }

        /**
         * Define el valor de la propiedad descchar8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR8(String value) {
            this.descchar8 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR9() {
            return descchar9;
        }

        /**
         * Define el valor de la propiedad descchar9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR9(String value) {
            this.descchar9 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR10() {
            return descchar10;
        }

        /**
         * Define el valor de la propiedad descchar10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR10(String value) {
            this.descchar10 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR11() {
            return descchar11;
        }

        /**
         * Define el valor de la propiedad descchar11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR11(String value) {
            this.descchar11 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR12() {
            return descchar12;
        }

        /**
         * Define el valor de la propiedad descchar12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR12(String value) {
            this.descchar12 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar13.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR13() {
            return descchar13;
        }

        /**
         * Define el valor de la propiedad descchar13.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR13(String value) {
            this.descchar13 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar14.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR14() {
            return descchar14;
        }

        /**
         * Define el valor de la propiedad descchar14.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR14(String value) {
            this.descchar14 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar15.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR15() {
            return descchar15;
        }

        /**
         * Define el valor de la propiedad descchar15.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR15(String value) {
            this.descchar15 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar16.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR16() {
            return descchar16;
        }

        /**
         * Define el valor de la propiedad descchar16.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR16(String value) {
            this.descchar16 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar17.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR17() {
            return descchar17;
        }

        /**
         * Define el valor de la propiedad descchar17.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR17(String value) {
            this.descchar17 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar18.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR18() {
            return descchar18;
        }

        /**
         * Define el valor de la propiedad descchar18.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR18(String value) {
            this.descchar18 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar19.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR19() {
            return descchar19;
        }

        /**
         * Define el valor de la propiedad descchar19.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR19(String value) {
            this.descchar19 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar20.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR20() {
            return descchar20;
        }

        /**
         * Define el valor de la propiedad descchar20.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR20(String value) {
            this.descchar20 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar21.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR21() {
            return descchar21;
        }

        /**
         * Define el valor de la propiedad descchar21.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR21(String value) {
            this.descchar21 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar22.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR22() {
            return descchar22;
        }

        /**
         * Define el valor de la propiedad descchar22.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR22(String value) {
            this.descchar22 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar23.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR23() {
            return descchar23;
        }

        /**
         * Define el valor de la propiedad descchar23.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR23(String value) {
            this.descchar23 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar24.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR24() {
            return descchar24;
        }

        /**
         * Define el valor de la propiedad descchar24.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR24(String value) {
            this.descchar24 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar25.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR25() {
            return descchar25;
        }

        /**
         * Define el valor de la propiedad descchar25.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR25(String value) {
            this.descchar25 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar26.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR26() {
            return descchar26;
        }

        /**
         * Define el valor de la propiedad descchar26.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR26(String value) {
            this.descchar26 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar27.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR27() {
            return descchar27;
        }

        /**
         * Define el valor de la propiedad descchar27.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR27(String value) {
            this.descchar27 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar28.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR28() {
            return descchar28;
        }

        /**
         * Define el valor de la propiedad descchar28.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR28(String value) {
            this.descchar28 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar29.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR29() {
            return descchar29;
        }

        /**
         * Define el valor de la propiedad descchar29.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR29(String value) {
            this.descchar29 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar30.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR30() {
            return descchar30;
        }

        /**
         * Define el valor de la propiedad descchar30.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR30(String value) {
            this.descchar30 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar31.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR31() {
            return descchar31;
        }

        /**
         * Define el valor de la propiedad descchar31.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR31(String value) {
            this.descchar31 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar32.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR32() {
            return descchar32;
        }

        /**
         * Define el valor de la propiedad descchar32.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR32(String value) {
            this.descchar32 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar33.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR33() {
            return descchar33;
        }

        /**
         * Define el valor de la propiedad descchar33.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR33(String value) {
            this.descchar33 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar34.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR34() {
            return descchar34;
        }

        /**
         * Define el valor de la propiedad descchar34.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR34(String value) {
            this.descchar34 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar35.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR35() {
            return descchar35;
        }

        /**
         * Define el valor de la propiedad descchar35.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR35(String value) {
            this.descchar35 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar36.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR36() {
            return descchar36;
        }

        /**
         * Define el valor de la propiedad descchar36.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR36(String value) {
            this.descchar36 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar37.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR37() {
            return descchar37;
        }

        /**
         * Define el valor de la propiedad descchar37.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR37(String value) {
            this.descchar37 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar38.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR38() {
            return descchar38;
        }

        /**
         * Define el valor de la propiedad descchar38.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR38(String value) {
            this.descchar38 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar39.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR39() {
            return descchar39;
        }

        /**
         * Define el valor de la propiedad descchar39.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR39(String value) {
            this.descchar39 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar40.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR40() {
            return descchar40;
        }

        /**
         * Define el valor de la propiedad descchar40.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR40(String value) {
            this.descchar40 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar41.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR41() {
            return descchar41;
        }

        /**
         * Define el valor de la propiedad descchar41.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR41(String value) {
            this.descchar41 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar42.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR42() {
            return descchar42;
        }

        /**
         * Define el valor de la propiedad descchar42.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR42(String value) {
            this.descchar42 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar43.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR43() {
            return descchar43;
        }

        /**
         * Define el valor de la propiedad descchar43.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR43(String value) {
            this.descchar43 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar44.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR44() {
            return descchar44;
        }

        /**
         * Define el valor de la propiedad descchar44.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR44(String value) {
            this.descchar44 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar45.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR45() {
            return descchar45;
        }

        /**
         * Define el valor de la propiedad descchar45.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR45(String value) {
            this.descchar45 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar46.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR46() {
            return descchar46;
        }

        /**
         * Define el valor de la propiedad descchar46.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR46(String value) {
            this.descchar46 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar47.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR47() {
            return descchar47;
        }

        /**
         * Define el valor de la propiedad descchar47.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR47(String value) {
            this.descchar47 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar48.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR48() {
            return descchar48;
        }

        /**
         * Define el valor de la propiedad descchar48.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR48(String value) {
            this.descchar48 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar49.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR49() {
            return descchar49;
        }

        /**
         * Define el valor de la propiedad descchar49.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR49(String value) {
            this.descchar49 = value;
        }

        /**
         * Obtiene el valor de la propiedad descchar50.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHAR50() {
            return descchar50;
        }

        /**
         * Define el valor de la propiedad descchar50.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHAR50(String value) {
            this.descchar50 = value;
        }

    }

}
