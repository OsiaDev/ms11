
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
 * <p>Clase Java para FIAccount-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="FIAccount-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRODCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMTFINANCED" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQDBACKVALUESCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRIMAPPLID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOOFINS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INSSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECHKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERSION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PRIMAPPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOTAL_PRIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LOAN_STLMNT_NOTICEFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTICE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPECTED_CLOSURE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRODUCT_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUS_CHANGE_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Hol-Periods" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="HOLPERDS" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Effec-Date" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="Ude-Vals" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DATE_FIELD1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Checklist" maxOccurs="unbounded" minOccurs="0">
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
 *         <element name="Remarks" minOccurs="0">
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
 *         <element name="Components" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXCHANGERATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Comp-Sch" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Acc-Sch-Cmp" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Disbursals" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="TOT_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CUR_DISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="Cltbs-Split-Sttl-Detail" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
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
 *         <element name="Chg-Comp" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Chg-Sch" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Chg-Dtls" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Advices" maxOccurs="unbounded" minOccurs="0">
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
 *         <element name="Adv-Suppress" maxOccurs="unbounded" minOccurs="0">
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
 *         <element name="Udf" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cltbs-Account-Statement" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Clvws-Account-Udf-Date" maxOccurs="unbounded" minOccurs="0">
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
 *         <element name="Acc-Liq-Order" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Liq-Order1" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Hol-Pref" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONSIDER_BRANCH_HOLIDAY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MMDAMMATVLDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MDMMATVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/FCUBSCLService}TxnMIS-Full-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/FCUBSCLService}Cscdoctr-Full-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FIAccount-Full-Type", propOrder = {
    "accno",
    "brn",
    "prod",
    "prodcat",
    "userdefstat",
    "altaccno",
    "userrefno",
    "custid",
    "bookdt",
    "valdt",
    "matdt",
    "ccy",
    "amtfinanced",
    "liquidationmode",
    "liqdbackvaluesch",
    "custname",
    "primapplid",
    "noofins",
    "emiamt",
    "duedateson",
    "freq",
    "frequnit",
    "insstdt",
    "drpaymode",
    "crpaymode",
    "craccbrn",
    "draccbrn",
    "txnstat",
    "authstats",
    "makerid",
    "makerdt",
    "chechkerid",
    "checkerstamp",
    "version",
    "verno",
    "primappname",
    "streqd",
    "totalprin",
    "loanstlmntnoticeflg",
    "noticedate",
    "expectedclosuredate",
    "productdesc",
    "statuschangemode",
    "crprodac",
    "drprodac",
    "holPeriods",
    "effecDate",
    "checklist",
    "remarks",
    "components",
    "chgComp",
    "advices",
    "advSuppress",
    "udf",
    "cltbsAccountStatement",
    "clvwsAccountUdfChar",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfDate",
    "accLiqOrder",
    "holPref",
    "misdetails",
    "master"
})
public class FIAccountFullType {

    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "PROD", required = true)
    protected String prod;
    @XmlElement(name = "PRODCAT")
    protected String prodcat;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "USERREFNO")
    protected String userrefno;
    @XmlElement(name = "CUSTID", required = true)
    protected String custid;
    @XmlElement(name = "BOOKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "CCY", required = true)
    protected String ccy;
    @XmlElement(name = "AMTFINANCED", required = true)
    protected BigDecimal amtfinanced;
    @XmlElement(name = "LIQUIDATION_MODE")
    protected String liquidationmode;
    @XmlElement(name = "LIQDBACKVALUESCH")
    protected String liqdbackvaluesch;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "PRIMAPPLID")
    protected String primapplid;
    @XmlElement(name = "NOOFINS")
    protected BigDecimal noofins;
    @XmlElement(name = "EMIAMT")
    protected BigDecimal emiamt;
    @XmlElement(name = "DUEDATESON")
    protected BigDecimal duedateson;
    @XmlElement(name = "FREQ")
    protected BigDecimal freq;
    @XmlElement(name = "FREQUNIT")
    protected String frequnit;
    @XmlElement(name = "INSSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar insstdt;
    @XmlElement(name = "DRPAYMODE")
    protected String drpaymode;
    @XmlElement(name = "CRPAYMODE")
    protected String crpaymode;
    @XmlElement(name = "CRACCBRN")
    protected String craccbrn;
    @XmlElement(name = "DRACCBRN")
    protected String draccbrn;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "MAKERID")
    protected String makerid;
    @XmlElement(name = "MAKERDT")
    protected String makerdt;
    @XmlElement(name = "CHECHKERID")
    protected String chechkerid;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "VERSION")
    protected BigDecimal version;
    @XmlElement(name = "VERNO")
    protected BigDecimal verno;
    @XmlElement(name = "PRIMAPPNAME")
    protected String primappname;
    @XmlElement(name = "STREQD")
    protected String streqd;
    @XmlElement(name = "TOTAL_PRIN")
    protected BigDecimal totalprin;
    @XmlElement(name = "LOAN_STLMNT_NOTICEFLG")
    protected String loanstlmntnoticeflg;
    @XmlElement(name = "NOTICE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar noticedate;
    @XmlElement(name = "EXPECTED_CLOSURE_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expectedclosuredate;
    @XmlElement(name = "PRODUCT_DESC")
    protected String productdesc;
    @XmlElement(name = "STATUS_CHANGE_MODE")
    protected String statuschangemode;
    @XmlElement(name = "CRPRODAC")
    protected String crprodac;
    @XmlElement(name = "DRPRODAC")
    protected String drprodac;
    @XmlElement(name = "Hol-Periods")
    protected List<FIAccountFullType.HolPeriods> holPeriods;
    @XmlElement(name = "Effec-Date")
    protected List<FIAccountFullType.EffecDate> effecDate;
    @XmlElement(name = "Checklist")
    protected List<FIAccountFullType.Checklist> checklist;
    @XmlElement(name = "Remarks")
    protected FIAccountFullType.Remarks remarks;
    @XmlElement(name = "Components")
    protected List<FIAccountFullType.Components> components;
    @XmlElement(name = "Chg-Comp")
    protected List<FIAccountFullType.ChgComp> chgComp;
    @XmlElement(name = "Advices")
    protected List<FIAccountFullType.Advices> advices;
    @XmlElement(name = "Adv-Suppress")
    protected List<FIAccountFullType.AdvSuppress> advSuppress;
    @XmlElement(name = "Udf")
    protected FIAccountFullType.Udf udf;
    @XmlElement(name = "Cltbs-Account-Statement")
    protected FIAccountFullType.CltbsAccountStatement cltbsAccountStatement;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<FIAccountFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<FIAccountFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Date")
    protected List<FIAccountFullType.ClvwsAccountUdfDate> clvwsAccountUdfDate;
    @XmlElement(name = "Acc-Liq-Order")
    protected List<FIAccountFullType.AccLiqOrder> accLiqOrder;
    @XmlElement(name = "Hol-Pref")
    protected FIAccountFullType.HolPref holPref;
    @XmlElement(name = "Misdetails")
    protected TxnMISFullType misdetails;
    @XmlElement(name = "Master")
    protected CscdoctrFullType master;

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
     * Obtiene el valor de la propiedad brn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRN() {
        return brn;
    }

    /**
     * Define el valor de la propiedad brn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRN(String value) {
        this.brn = value;
    }

    /**
     * Obtiene el valor de la propiedad prod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROD() {
        return prod;
    }

    /**
     * Define el valor de la propiedad prod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROD(String value) {
        this.prod = value;
    }

    /**
     * Obtiene el valor de la propiedad prodcat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODCAT() {
        return prodcat;
    }

    /**
     * Define el valor de la propiedad prodcat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODCAT(String value) {
        this.prodcat = value;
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
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad userrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNO() {
        return userrefno;
    }

    /**
     * Define el valor de la propiedad userrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNO(String value) {
        this.userrefno = value;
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
     * Obtiene el valor de la propiedad bookdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getBOOKDT() {
        return bookdt;
    }

    /**
     * Define el valor de la propiedad bookdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setBOOKDT(XMLGregorianCalendar value) {
        this.bookdt = value;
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
     * Obtiene el valor de la propiedad liquidationmode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQUIDATIONMODE() {
        return liquidationmode;
    }

    /**
     * Define el valor de la propiedad liquidationmode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQUIDATIONMODE(String value) {
        this.liquidationmode = value;
    }

    /**
     * Obtiene el valor de la propiedad liqdbackvaluesch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDBACKVALUESCH() {
        return liqdbackvaluesch;
    }

    /**
     * Define el valor de la propiedad liqdbackvaluesch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDBACKVALUESCH(String value) {
        this.liqdbackvaluesch = value;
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
     * Obtiene el valor de la propiedad primapplid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMAPPLID() {
        return primapplid;
    }

    /**
     * Define el valor de la propiedad primapplid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMAPPLID(String value) {
        this.primapplid = value;
    }

    /**
     * Obtiene el valor de la propiedad noofins.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFINS() {
        return noofins;
    }

    /**
     * Define el valor de la propiedad noofins.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFINS(BigDecimal value) {
        this.noofins = value;
    }

    /**
     * Obtiene el valor de la propiedad emiamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getEMIAMT() {
        return emiamt;
    }

    /**
     * Define el valor de la propiedad emiamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setEMIAMT(BigDecimal value) {
        this.emiamt = value;
    }

    /**
     * Obtiene el valor de la propiedad duedateson.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDUEDATESON() {
        return duedateson;
    }

    /**
     * Define el valor de la propiedad duedateson.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDUEDATESON(BigDecimal value) {
        this.duedateson = value;
    }

    /**
     * Obtiene el valor de la propiedad freq.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFREQ() {
        return freq;
    }

    /**
     * Define el valor de la propiedad freq.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFREQ(BigDecimal value) {
        this.freq = value;
    }

    /**
     * Obtiene el valor de la propiedad frequnit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFREQUNIT() {
        return frequnit;
    }

    /**
     * Define el valor de la propiedad frequnit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFREQUNIT(String value) {
        this.frequnit = value;
    }

    /**
     * Obtiene el valor de la propiedad insstdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getINSSTDT() {
        return insstdt;
    }

    /**
     * Define el valor de la propiedad insstdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setINSSTDT(XMLGregorianCalendar value) {
        this.insstdt = value;
    }

    /**
     * Obtiene el valor de la propiedad drpaymode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRPAYMODE() {
        return drpaymode;
    }

    /**
     * Define el valor de la propiedad drpaymode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRPAYMODE(String value) {
        this.drpaymode = value;
    }

    /**
     * Obtiene el valor de la propiedad crpaymode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRPAYMODE() {
        return crpaymode;
    }

    /**
     * Define el valor de la propiedad crpaymode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRPAYMODE(String value) {
        this.crpaymode = value;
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
     * Obtiene el valor de la propiedad makerdt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERDT() {
        return makerdt;
    }

    /**
     * Define el valor de la propiedad makerdt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERDT(String value) {
        this.makerdt = value;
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
     * Obtiene el valor de la propiedad version.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVERSION() {
        return version;
    }

    /**
     * Define el valor de la propiedad version.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVERSION(BigDecimal value) {
        this.version = value;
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
     * Obtiene el valor de la propiedad primappname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRIMAPPNAME() {
        return primappname;
    }

    /**
     * Define el valor de la propiedad primappname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRIMAPPNAME(String value) {
        this.primappname = value;
    }

    /**
     * Obtiene el valor de la propiedad streqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTREQD() {
        return streqd;
    }

    /**
     * Define el valor de la propiedad streqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTREQD(String value) {
        this.streqd = value;
    }

    /**
     * Obtiene el valor de la propiedad totalprin.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALPRIN() {
        return totalprin;
    }

    /**
     * Define el valor de la propiedad totalprin.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALPRIN(BigDecimal value) {
        this.totalprin = value;
    }

    /**
     * Obtiene el valor de la propiedad loanstlmntnoticeflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANSTLMNTNOTICEFLG() {
        return loanstlmntnoticeflg;
    }

    /**
     * Define el valor de la propiedad loanstlmntnoticeflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANSTLMNTNOTICEFLG(String value) {
        this.loanstlmntnoticeflg = value;
    }

    /**
     * Obtiene el valor de la propiedad noticedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNOTICEDATE() {
        return noticedate;
    }

    /**
     * Define el valor de la propiedad noticedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNOTICEDATE(XMLGregorianCalendar value) {
        this.noticedate = value;
    }

    /**
     * Obtiene el valor de la propiedad expectedclosuredate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPECTEDCLOSUREDATE() {
        return expectedclosuredate;
    }

    /**
     * Define el valor de la propiedad expectedclosuredate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPECTEDCLOSUREDATE(XMLGregorianCalendar value) {
        this.expectedclosuredate = value;
    }

    /**
     * Obtiene el valor de la propiedad productdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTDESC() {
        return productdesc;
    }

    /**
     * Define el valor de la propiedad productdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTDESC(String value) {
        this.productdesc = value;
    }

    /**
     * Obtiene el valor de la propiedad statuschangemode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSCHANGEMODE() {
        return statuschangemode;
    }

    /**
     * Define el valor de la propiedad statuschangemode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSCHANGEMODE(String value) {
        this.statuschangemode = value;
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
     * Gets the value of the holPeriods property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the holPeriods property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHolPeriods().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.HolPeriods }
     * 
     * 
     * @return
     *     The value of the holPeriods property.
     */
    public List<FIAccountFullType.HolPeriods> getHolPeriods() {
        if (holPeriods == null) {
            holPeriods = new ArrayList<>();
        }
        return this.holPeriods;
    }

    /**
     * Gets the value of the effecDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the effecDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEffecDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.EffecDate }
     * 
     * 
     * @return
     *     The value of the effecDate property.
     */
    public List<FIAccountFullType.EffecDate> getEffecDate() {
        if (effecDate == null) {
            effecDate = new ArrayList<>();
        }
        return this.effecDate;
    }

    /**
     * Gets the value of the checklist property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the checklist property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChecklist().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.Checklist }
     * 
     * 
     * @return
     *     The value of the checklist property.
     */
    public List<FIAccountFullType.Checklist> getChecklist() {
        if (checklist == null) {
            checklist = new ArrayList<>();
        }
        return this.checklist;
    }

    /**
     * Obtiene el valor de la propiedad remarks.
     * 
     * @return
     *     possible object is
     *     {@link FIAccountFullType.Remarks }
     *     
     */
    public FIAccountFullType.Remarks getRemarks() {
        return remarks;
    }

    /**
     * Define el valor de la propiedad remarks.
     * 
     * @param value
     *     allowed object is
     *     {@link FIAccountFullType.Remarks }
     *     
     */
    public void setRemarks(FIAccountFullType.Remarks value) {
        this.remarks = value;
    }

    /**
     * Gets the value of the components property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the components property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.Components }
     * 
     * 
     * @return
     *     The value of the components property.
     */
    public List<FIAccountFullType.Components> getComponents() {
        if (components == null) {
            components = new ArrayList<>();
        }
        return this.components;
    }

    /**
     * Gets the value of the chgComp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chgComp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChgComp().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.ChgComp }
     * 
     * 
     * @return
     *     The value of the chgComp property.
     */
    public List<FIAccountFullType.ChgComp> getChgComp() {
        if (chgComp == null) {
            chgComp = new ArrayList<>();
        }
        return this.chgComp;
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
     * {@link FIAccountFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<FIAccountFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Gets the value of the advSuppress property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the advSuppress property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvSuppress().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.AdvSuppress }
     * 
     * 
     * @return
     *     The value of the advSuppress property.
     */
    public List<FIAccountFullType.AdvSuppress> getAdvSuppress() {
        if (advSuppress == null) {
            advSuppress = new ArrayList<>();
        }
        return this.advSuppress;
    }

    /**
     * Obtiene el valor de la propiedad udf.
     * 
     * @return
     *     possible object is
     *     {@link FIAccountFullType.Udf }
     *     
     */
    public FIAccountFullType.Udf getUdf() {
        return udf;
    }

    /**
     * Define el valor de la propiedad udf.
     * 
     * @param value
     *     allowed object is
     *     {@link FIAccountFullType.Udf }
     *     
     */
    public void setUdf(FIAccountFullType.Udf value) {
        this.udf = value;
    }

    /**
     * Obtiene el valor de la propiedad cltbsAccountStatement.
     * 
     * @return
     *     possible object is
     *     {@link FIAccountFullType.CltbsAccountStatement }
     *     
     */
    public FIAccountFullType.CltbsAccountStatement getCltbsAccountStatement() {
        return cltbsAccountStatement;
    }

    /**
     * Define el valor de la propiedad cltbsAccountStatement.
     * 
     * @param value
     *     allowed object is
     *     {@link FIAccountFullType.CltbsAccountStatement }
     *     
     */
    public void setCltbsAccountStatement(FIAccountFullType.CltbsAccountStatement value) {
        this.cltbsAccountStatement = value;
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
     * {@link FIAccountFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<FIAccountFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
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
     * {@link FIAccountFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<FIAccountFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
    }

    /**
     * Gets the value of the clvwsAccountUdfDate property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clvwsAccountUdfDate property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClvwsAccountUdfDate().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.ClvwsAccountUdfDate }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDate property.
     */
    public List<FIAccountFullType.ClvwsAccountUdfDate> getClvwsAccountUdfDate() {
        if (clvwsAccountUdfDate == null) {
            clvwsAccountUdfDate = new ArrayList<>();
        }
        return this.clvwsAccountUdfDate;
    }

    /**
     * Gets the value of the accLiqOrder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accLiqOrder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccLiqOrder().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FIAccountFullType.AccLiqOrder }
     * 
     * 
     * @return
     *     The value of the accLiqOrder property.
     */
    public List<FIAccountFullType.AccLiqOrder> getAccLiqOrder() {
        if (accLiqOrder == null) {
            accLiqOrder = new ArrayList<>();
        }
        return this.accLiqOrder;
    }

    /**
     * Obtiene el valor de la propiedad holPref.
     * 
     * @return
     *     possible object is
     *     {@link FIAccountFullType.HolPref }
     *     
     */
    public FIAccountFullType.HolPref getHolPref() {
        return holPref;
    }

    /**
     * Define el valor de la propiedad holPref.
     * 
     * @param value
     *     allowed object is
     *     {@link FIAccountFullType.HolPref }
     *     
     */
    public void setHolPref(FIAccountFullType.HolPref value) {
        this.holPref = value;
    }

    /**
     * Obtiene el valor de la propiedad misdetails.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISFullType }
     *     
     */
    public TxnMISFullType getMisdetails() {
        return misdetails;
    }

    /**
     * Define el valor de la propiedad misdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISFullType }
     *     
     */
    public void setMisdetails(TxnMISFullType value) {
        this.misdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CscdoctrFullType }
     *     
     */
    public CscdoctrFullType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CscdoctrFullType }
     *     
     */
    public void setMaster(CscdoctrFullType value) {
        this.master = value;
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
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Liq-Order1" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "status",
        "liqOrder1"
    })
    public static class AccLiqOrder {

        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "Liq-Order1")
        protected List<FIAccountFullType.AccLiqOrder.LiqOrder1> liqOrder1;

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
         * Gets the value of the liqOrder1 property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the liqOrder1 property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getLiqOrder1().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.AccLiqOrder.LiqOrder1 }
         * 
         * 
         * @return
         *     The value of the liqOrder1 property.
         */
        public List<FIAccountFullType.AccLiqOrder.LiqOrder1> getLiqOrder1() {
            if (liqOrder1 == null) {
                liqOrder1 = new ArrayList<>();
            }
            return this.liqOrder1;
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
         *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LIQ_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "componentname",
            "liqorder"
        })
        public static class LiqOrder1 {

            @XmlElement(name = "COMPONENT_NAME")
            protected String componentname;
            @XmlElement(name = "LIQ_ORDER")
            protected BigDecimal liqorder;

            /**
             * Obtiene el valor de la propiedad componentname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPONENTNAME() {
                return componentname;
            }

            /**
             * Define el valor de la propiedad componentname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPONENTNAME(String value) {
                this.componentname = value;
            }

            /**
             * Obtiene el valor de la propiedad liqorder.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLIQORDER() {
                return liqorder;
            }

            /**
             * Define el valor de la propiedad liqorder.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLIQORDER(BigDecimal value) {
                this.liqorder = value;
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
    public static class Advices {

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
    public static class AdvSuppress {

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
    public static class Checklist {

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
     *         <element name="COMPCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLCHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Chg-Sch" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Chg-Dtls" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compchgccy",
        "compname",
        "draccbrn",
        "craccbrn",
        "settlchgccy",
        "cmptype",
        "maincomp",
        "splint",
        "splintamt",
        "penalbasiscomp",
        "capitalized",
        "drpaymode",
        "crpaymode",
        "effdt",
        "settlementseqnum",
        "crprodac",
        "drprodac",
        "chgSch",
        "chgDtls"
    })
    public static class ChgComp {

        @XmlElement(name = "COMPCHGCCY")
        protected String compchgccy;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "SETTLCHGCCY")
        protected String settlchgccy;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCOMP")
        protected String maincomp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "DRPAYMODE")
        protected String drpaymode;
        @XmlElement(name = "CRPAYMODE")
        protected String crpaymode;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "CRPRODAC")
        protected String crprodac;
        @XmlElement(name = "DRPRODAC")
        protected String drprodac;
        @XmlElement(name = "Chg-Sch")
        protected List<FIAccountFullType.ChgComp.ChgSch> chgSch;
        @XmlElement(name = "Chg-Dtls")
        protected List<FIAccountFullType.ChgComp.ChgDtls> chgDtls;

        /**
         * Obtiene el valor de la propiedad compchgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCHGCCY() {
            return compchgccy;
        }

        /**
         * Define el valor de la propiedad compchgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCHGCCY(String value) {
            this.compchgccy = value;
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
         * Obtiene el valor de la propiedad settlchgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLCHGCCY() {
            return settlchgccy;
        }

        /**
         * Define el valor de la propiedad settlchgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLCHGCCY(String value) {
            this.settlchgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad cmptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPTYPE() {
            return cmptype;
        }

        /**
         * Define el valor de la propiedad cmptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPTYPE(String value) {
            this.cmptype = value;
        }

        /**
         * Obtiene el valor de la propiedad maincomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMP() {
            return maincomp;
        }

        /**
         * Define el valor de la propiedad maincomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMP(String value) {
            this.maincomp = value;
        }

        /**
         * Obtiene el valor de la propiedad splint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINT() {
            return splint;
        }

        /**
         * Define el valor de la propiedad splint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINT(String value) {
            this.splint = value;
        }

        /**
         * Obtiene el valor de la propiedad splintamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLINTAMT() {
            return splintamt;
        }

        /**
         * Define el valor de la propiedad splintamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLINTAMT(BigDecimal value) {
            this.splintamt = value;
        }

        /**
         * Obtiene el valor de la propiedad penalbasiscomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALBASISCOMP() {
            return penalbasiscomp;
        }

        /**
         * Define el valor de la propiedad penalbasiscomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALBASISCOMP(String value) {
            this.penalbasiscomp = value;
        }

        /**
         * Obtiene el valor de la propiedad capitalized.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCAPITALIZED() {
            return capitalized;
        }

        /**
         * Define el valor de la propiedad capitalized.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCAPITALIZED(String value) {
            this.capitalized = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMODE() {
            return drpaymode;
        }

        /**
         * Define el valor de la propiedad drpaymode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMODE(String value) {
            this.drpaymode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMODE() {
            return crpaymode;
        }

        /**
         * Define el valor de la propiedad crpaymode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMODE(String value) {
            this.crpaymode = value;
        }

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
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
         * Gets the value of the chgSch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the chgSch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChgSch().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.ChgComp.ChgSch }
         * 
         * 
         * @return
         *     The value of the chgSch property.
         */
        public List<FIAccountFullType.ChgComp.ChgSch> getChgSch() {
            if (chgSch == null) {
                chgSch = new ArrayList<>();
            }
            return this.chgSch;
        }

        /**
         * Gets the value of the chgDtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the chgDtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getChgDtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.ChgComp.ChgDtls }
         * 
         * 
         * @return
         *     The value of the chgDtls property.
         */
        public List<FIAccountFullType.ChgComp.ChgDtls> getChgDtls() {
            if (chgDtls == null) {
                chgDtls = new ArrayList<>();
            }
            return this.chgDtls;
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="RECORDROWID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "compname",
            "schduedt",
            "amtdue",
            "amtsettl",
            "waiverflg",
            "eventcd",
            "recordrowid"
        })
        public static class ChgDtls {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHDUEDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "EVENTCD", required = true)
            protected String eventcd;
            @XmlElement(name = "RECORDROWID")
            protected String recordrowid;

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
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Define el valor de la propiedad amtsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Define el valor de la propiedad waiverflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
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
             * Obtiene el valor de la propiedad recordrowid.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRECORDROWID() {
                return recordrowid;
            }

            /**
             * Define el valor de la propiedad recordrowid.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRECORDROWID(String value) {
                this.recordrowid = value;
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
         *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ORGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYEQUI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHLINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJUST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LASTPMTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="READJSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTREADJRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADSETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="IRRAPPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "duedate",
            "amtdue",
            "amtwaived",
            "formulaname",
            "schtype",
            "schstdate",
            "gracedays",
            "orgamt",
            "adjamt",
            "amtsettled",
            "amtoverdue",
            "accramt",
            "lcyequi",
            "dlyavgamt",
            "emiamt",
            "schflag",
            "waiver",
            "schlinkage",
            "capitalized",
            "processno",
            "amtreadjust",
            "adjsettled",
            "schstat",
            "accgl",
            "lastpmtvaldt",
            "retrystdt",
            "moraint",
            "schno",
            "writeoffamt",
            "readjsettled",
            "lastreadjrate",
            "suspamtdue",
            "suspamtsettled",
            "suspamtccy",
            "suspreadamt",
            "suspreadsettled",
            "lastsuspxrate",
            "irrapplicable",
            "listdays",
            "listavgamt"
        })
        public static class ChgSch {

            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "FORMULANAME")
            protected String formulaname;
            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "SCHSTDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdate;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "ORGAMT")
            protected BigDecimal orgamt;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "AMTSETTLED")
            protected BigDecimal amtsettled;
            @XmlElement(name = "AMTOVERDUE")
            protected BigDecimal amtoverdue;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "LCYEQUI")
            protected BigDecimal lcyequi;
            @XmlElement(name = "DLYAVGAMT")
            protected BigDecimal dlyavgamt;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "WAIVER")
            protected String waiver;
            @XmlElement(name = "SCHLINKAGE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlinkage;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PROCESSNO")
            protected BigDecimal processno;
            @XmlElement(name = "AMTREADJUST")
            protected BigDecimal amtreadjust;
            @XmlElement(name = "ADJSETTLED")
            protected BigDecimal adjsettled;
            @XmlElement(name = "SCHSTAT")
            protected String schstat;
            @XmlElement(name = "ACCGL")
            protected String accgl;
            @XmlElement(name = "LASTPMTVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastpmtvaldt;
            @XmlElement(name = "RETRYSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar retrystdt;
            @XmlElement(name = "MORAINT")
            protected BigDecimal moraint;
            @XmlElement(name = "SCHNO")
            protected BigDecimal schno;
            @XmlElement(name = "WRITEOFFAMT")
            protected BigDecimal writeoffamt;
            @XmlElement(name = "READJSETTLED")
            protected BigDecimal readjsettled;
            @XmlElement(name = "LASTREADJRATE")
            protected BigDecimal lastreadjrate;
            @XmlElement(name = "SUSPAMTDUE")
            protected BigDecimal suspamtdue;
            @XmlElement(name = "SUSPAMTSETTLED")
            protected BigDecimal suspamtsettled;
            @XmlElement(name = "SUSPAMTCCY")
            protected BigDecimal suspamtccy;
            @XmlElement(name = "SUSPREADAMT")
            protected BigDecimal suspreadamt;
            @XmlElement(name = "SUSPREADSETTLED")
            protected BigDecimal suspreadsettled;
            @XmlElement(name = "LASTSUSPXRATE")
            protected BigDecimal lastsuspxrate;
            @XmlElement(name = "IRRAPPLICABLE")
            protected String irrapplicable;
            @XmlElement(name = "LISTDAYS")
            protected String listdays;
            @XmlElement(name = "LISTAVGAMT")
            protected String listavgamt;

            /**
             * Obtiene el valor de la propiedad duedate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDATE() {
                return duedate;
            }

            /**
             * Define el valor de la propiedad duedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDATE(XMLGregorianCalendar value) {
                this.duedate = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtwaived.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTWAIVED() {
                return amtwaived;
            }

            /**
             * Define el valor de la propiedad amtwaived.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTWAIVED(BigDecimal value) {
                this.amtwaived = value;
            }

            /**
             * Obtiene el valor de la propiedad formulaname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULANAME() {
                return formulaname;
            }

            /**
             * Define el valor de la propiedad formulaname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULANAME(String value) {
                this.formulaname = value;
            }

            /**
             * Obtiene el valor de la propiedad schtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHTYPE() {
                return schtype;
            }

            /**
             * Define el valor de la propiedad schtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHTYPE(String value) {
                this.schtype = value;
            }

            /**
             * Obtiene el valor de la propiedad schstdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDATE() {
                return schstdate;
            }

            /**
             * Define el valor de la propiedad schstdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDATE(XMLGregorianCalendar value) {
                this.schstdate = value;
            }

            /**
             * Obtiene el valor de la propiedad gracedays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Define el valor de la propiedad gracedays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
            }

            /**
             * Obtiene el valor de la propiedad orgamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORGAMT() {
                return orgamt;
            }

            /**
             * Define el valor de la propiedad orgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORGAMT(BigDecimal value) {
                this.orgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad adjamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Define el valor de la propiedad adjamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTLED() {
                return amtsettled;
            }

            /**
             * Define el valor de la propiedad amtsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTLED(BigDecimal value) {
                this.amtsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad amtoverdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVERDUE() {
                return amtoverdue;
            }

            /**
             * Define el valor de la propiedad amtoverdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVERDUE(BigDecimal value) {
                this.amtoverdue = value;
            }

            /**
             * Obtiene el valor de la propiedad accramt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRAMT() {
                return accramt;
            }

            /**
             * Define el valor de la propiedad accramt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRAMT(BigDecimal value) {
                this.accramt = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyequi.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUI() {
                return lcyequi;
            }

            /**
             * Define el valor de la propiedad lcyequi.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUI(BigDecimal value) {
                this.lcyequi = value;
            }

            /**
             * Obtiene el valor de la propiedad dlyavgamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDLYAVGAMT() {
                return dlyavgamt;
            }

            /**
             * Define el valor de la propiedad dlyavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDLYAVGAMT(BigDecimal value) {
                this.dlyavgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
            }

            /**
             * Obtiene el valor de la propiedad schflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLAG() {
                return schflag;
            }

            /**
             * Define el valor de la propiedad schflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLAG(String value) {
                this.schflag = value;
            }

            /**
             * Obtiene el valor de la propiedad waiver.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVER() {
                return waiver;
            }

            /**
             * Define el valor de la propiedad waiver.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVER(String value) {
                this.waiver = value;
            }

            /**
             * Obtiene el valor de la propiedad schlinkage.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINKAGE() {
                return schlinkage;
            }

            /**
             * Define el valor de la propiedad schlinkage.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINKAGE(XMLGregorianCalendar value) {
                this.schlinkage = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad processno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPROCESSNO() {
                return processno;
            }

            /**
             * Define el valor de la propiedad processno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPROCESSNO(BigDecimal value) {
                this.processno = value;
            }

            /**
             * Obtiene el valor de la propiedad amtreadjust.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJUST() {
                return amtreadjust;
            }

            /**
             * Define el valor de la propiedad amtreadjust.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJUST(BigDecimal value) {
                this.amtreadjust = value;
            }

            /**
             * Obtiene el valor de la propiedad adjsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJSETTLED() {
                return adjsettled;
            }

            /**
             * Define el valor de la propiedad adjsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJSETTLED(BigDecimal value) {
                this.adjsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad schstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTAT() {
                return schstat;
            }

            /**
             * Define el valor de la propiedad schstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTAT(String value) {
                this.schstat = value;
            }

            /**
             * Obtiene el valor de la propiedad accgl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCGL() {
                return accgl;
            }

            /**
             * Define el valor de la propiedad accgl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCGL(String value) {
                this.accgl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastpmtvaldt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTPMTVALDT() {
                return lastpmtvaldt;
            }

            /**
             * Define el valor de la propiedad lastpmtvaldt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTPMTVALDT(XMLGregorianCalendar value) {
                this.lastpmtvaldt = value;
            }

            /**
             * Obtiene el valor de la propiedad retrystdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getRETRYSTDT() {
                return retrystdt;
            }

            /**
             * Define el valor de la propiedad retrystdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setRETRYSTDT(XMLGregorianCalendar value) {
                this.retrystdt = value;
            }

            /**
             * Obtiene el valor de la propiedad moraint.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMORAINT() {
                return moraint;
            }

            /**
             * Define el valor de la propiedad moraint.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMORAINT(BigDecimal value) {
                this.moraint = value;
            }

            /**
             * Obtiene el valor de la propiedad schno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Define el valor de la propiedad schno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
            }

            /**
             * Obtiene el valor de la propiedad writeoffamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getWRITEOFFAMT() {
                return writeoffamt;
            }

            /**
             * Define el valor de la propiedad writeoffamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setWRITEOFFAMT(BigDecimal value) {
                this.writeoffamt = value;
            }

            /**
             * Obtiene el valor de la propiedad readjsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREADJSETTLED() {
                return readjsettled;
            }

            /**
             * Define el valor de la propiedad readjsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREADJSETTLED(BigDecimal value) {
                this.readjsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad lastreadjrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTREADJRATE() {
                return lastreadjrate;
            }

            /**
             * Define el valor de la propiedad lastreadjrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTREADJRATE(BigDecimal value) {
                this.lastreadjrate = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTDUE() {
                return suspamtdue;
            }

            /**
             * Define el valor de la propiedad suspamtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTDUE(BigDecimal value) {
                this.suspamtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTSETTLED() {
                return suspamtsettled;
            }

            /**
             * Define el valor de la propiedad suspamtsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTSETTLED(BigDecimal value) {
                this.suspamtsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtccy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTCCY() {
                return suspamtccy;
            }

            /**
             * Define el valor de la propiedad suspamtccy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTCCY(BigDecimal value) {
                this.suspamtccy = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADAMT() {
                return suspreadamt;
            }

            /**
             * Define el valor de la propiedad suspreadamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADAMT(BigDecimal value) {
                this.suspreadamt = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadsettled.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADSETTLED() {
                return suspreadsettled;
            }

            /**
             * Define el valor de la propiedad suspreadsettled.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADSETTLED(BigDecimal value) {
                this.suspreadsettled = value;
            }

            /**
             * Obtiene el valor de la propiedad lastsuspxrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTSUSPXRATE() {
                return lastsuspxrate;
            }

            /**
             * Define el valor de la propiedad lastsuspxrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTSUSPXRATE(BigDecimal value) {
                this.lastsuspxrate = value;
            }

            /**
             * Obtiene el valor de la propiedad irrapplicable.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getIRRAPPLICABLE() {
                return irrapplicable;
            }

            /**
             * Define el valor de la propiedad irrapplicable.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setIRRAPPLICABLE(String value) {
                this.irrapplicable = value;
            }

            /**
             * Obtiene el valor de la propiedad listdays.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTDAYS() {
                return listdays;
            }

            /**
             * Define el valor de la propiedad listdays.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTDAYS(String value) {
                this.listdays = value;
            }

            /**
             * Obtiene el valor de la propiedad listavgamt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTAVGAMT() {
                return listavgamt;
            }

            /**
             * Define el valor de la propiedad listavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTAVGAMT(String value) {
                this.listavgamt = value;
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
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "accountnumber",
        "branchcode",
        "frequency",
        "startdate",
        "frequencyunit"
    })
    public static class CltbsAccountStatement {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "FREQUENCY")
        protected String frequency;
        @XmlElement(name = "START_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar startdate;
        @XmlElement(name = "FREQUENCYUNIT")
        protected BigDecimal frequencyunit;

        /**
         * Obtiene el valor de la propiedad accountnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNTNUMBER() {
            return accountnumber;
        }

        /**
         * Define el valor de la propiedad accountnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNTNUMBER(String value) {
            this.accountnumber = value;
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
         * Obtiene el valor de la propiedad frequency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQUENCY() {
            return frequency;
        }

        /**
         * Define el valor de la propiedad frequency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQUENCY(String value) {
            this.frequency = value;
        }

        /**
         * Obtiene el valor de la propiedad startdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTARTDATE() {
            return startdate;
        }

        /**
         * Define el valor de la propiedad startdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTARTDATE(XMLGregorianCalendar value) {
            this.startdate = value;
        }

        /**
         * Obtiene el valor de la propiedad frequencyunit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQUENCYUNIT() {
            return frequencyunit;
        }

        /**
         * Define el valor de la propiedad frequencyunit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQUENCYUNIT(BigDecimal value) {
            this.frequencyunit = value;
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
     *         <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fieldname",
        "description"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "FIELD_NAME")
        protected String fieldname;
        @XmlElement(name = "DESCRIPTION")
        protected String description;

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
         * Obtiene el valor de la propiedad fieldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDNAME() {
            return fieldname;
        }

        /**
         * Define el valor de la propiedad fieldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDNAME(String value) {
            this.fieldname = value;
        }

        /**
         * Obtiene el valor de la propiedad description.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCRIPTION() {
            return description;
        }

        /**
         * Define el valor de la propiedad description.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCRIPTION(String value) {
            this.description = value;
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
    public static class ClvwsAccountUdfDate {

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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LBL_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fieldvalue",
        "lblfieldnum",
        "description"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_VALUE")
        protected BigDecimal fieldvalue;
        @XmlElement(name = "LBL_FIELD_NUM")
        protected String lblfieldnum;
        @XmlElement(name = "DESCRIPTION")
        protected String description;

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFIELDVALUE(BigDecimal value) {
            this.fieldvalue = value;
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

        /**
         * Obtiene el valor de la propiedad description.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCRIPTION() {
            return description;
        }

        /**
         * Define el valor de la propiedad description.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCRIPTION(String value) {
            this.description = value;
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
     *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXCHANGERATEDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Comp-Sch" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Acc-Sch-Cmp" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Disbursals" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="TOT_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CUR_DISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="Cltbs-Split-Sttl-Detail" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compccy",
        "compname",
        "draccbrn",
        "craccbrn",
        "waive",
        "settlccy",
        "cmptype",
        "maincomp",
        "penalbasiscomp",
        "exchangeratedr",
        "settlementseqnum1",
        "crprodac",
        "drprodac",
        "compSch",
        "accSchCmp",
        "disbursals"
    })
    public static class Components {

        @XmlElement(name = "COMPCCY")
        protected String compccy;
        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "WAIVE")
        protected String waive;
        @XmlElement(name = "SETTLCCY")
        protected String settlccy;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCOMP")
        protected String maincomp;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "EXCHANGERATEDR")
        protected BigDecimal exchangeratedr;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM1")
        protected BigDecimal settlementseqnum1;
        @XmlElement(name = "CRPRODAC")
        protected String crprodac;
        @XmlElement(name = "DRPRODAC")
        protected String drprodac;
        @XmlElement(name = "Comp-Sch")
        protected List<FIAccountFullType.Components.CompSch> compSch;
        @XmlElement(name = "Acc-Sch-Cmp")
        protected List<FIAccountFullType.Components.AccSchCmp> accSchCmp;
        @XmlElement(name = "Disbursals")
        protected List<FIAccountFullType.Components.Disbursals> disbursals;

        /**
         * Obtiene el valor de la propiedad compccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPCCY() {
            return compccy;
        }

        /**
         * Define el valor de la propiedad compccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPCCY(String value) {
            this.compccy = value;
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
         * Obtiene el valor de la propiedad waive.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVE() {
            return waive;
        }

        /**
         * Define el valor de la propiedad waive.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVE(String value) {
            this.waive = value;
        }

        /**
         * Obtiene el valor de la propiedad settlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLCCY() {
            return settlccy;
        }

        /**
         * Define el valor de la propiedad settlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLCCY(String value) {
            this.settlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad cmptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPTYPE() {
            return cmptype;
        }

        /**
         * Define el valor de la propiedad cmptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPTYPE(String value) {
            this.cmptype = value;
        }

        /**
         * Obtiene el valor de la propiedad maincomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMP() {
            return maincomp;
        }

        /**
         * Define el valor de la propiedad maincomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMP(String value) {
            this.maincomp = value;
        }

        /**
         * Obtiene el valor de la propiedad penalbasiscomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALBASISCOMP() {
            return penalbasiscomp;
        }

        /**
         * Define el valor de la propiedad penalbasiscomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALBASISCOMP(String value) {
            this.penalbasiscomp = value;
        }

        /**
         * Obtiene el valor de la propiedad exchangeratedr.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHANGERATEDR() {
            return exchangeratedr;
        }

        /**
         * Define el valor de la propiedad exchangeratedr.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHANGERATEDR(BigDecimal value) {
            this.exchangeratedr = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTSEQNUM1() {
            return settlementseqnum1;
        }

        /**
         * Define el valor de la propiedad settlementseqnum1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTSEQNUM1(BigDecimal value) {
            this.settlementseqnum1 = value;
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
         * Gets the value of the compSch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compSch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompSch().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.Components.CompSch }
         * 
         * 
         * @return
         *     The value of the compSch property.
         */
        public List<FIAccountFullType.Components.CompSch> getCompSch() {
            if (compSch == null) {
                compSch = new ArrayList<>();
            }
            return this.compSch;
        }

        /**
         * Gets the value of the accSchCmp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accSchCmp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccSchCmp().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.Components.AccSchCmp }
         * 
         * 
         * @return
         *     The value of the accSchCmp property.
         */
        public List<FIAccountFullType.Components.AccSchCmp> getAccSchCmp() {
            if (accSchCmp == null) {
                accSchCmp = new ArrayList<>();
            }
            return this.accSchCmp;
        }

        /**
         * Gets the value of the disbursals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the disbursals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDisbursals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.Components.Disbursals }
         * 
         * 
         * @return
         *     The value of the disbursals property.
         */
        public List<FIAccountFullType.Components.Disbursals> getDisbursals() {
            if (disbursals == null) {
                disbursals = new ArrayList<>();
            }
            return this.disbursals;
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
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ORIGAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYEQUIV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DLYAVGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PROCESSNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LASTPMNTVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="RETRYSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MORAINT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="WRITEOFFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="READJSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTREADJXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SUSPREADSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LASTSUSPXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTWAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LISTAVGAMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMORTPRINC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYBYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "schstdt",
            "schduedt",
            "gracedays",
            "origamtdue",
            "amtdue",
            "adjamt",
            "amtsettl",
            "amtoverdue",
            "accramt",
            "lcyequiv",
            "dlyavgamt",
            "emamt",
            "schflg",
            "waiverflg",
            "schlink",
            "capitalized",
            "processno",
            "amtreadj",
            "adjsettl",
            "schstatus",
            "accgl",
            "lastpmntvaldt",
            "retrystdt",
            "moraint",
            "schno",
            "writeoffamt",
            "readjsettl",
            "lastreadjxrate",
            "suspamtdue",
            "suspamtsettl",
            "suspamtlcy",
            "suspreadamt",
            "suspreadsettl",
            "lastsuspxrate",
            "amtwaived",
            "irrappl",
            "listdays",
            "listavgamt",
            "amortprinc",
            "paybydate"
        })
        public static class AccSchCmp {

            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "ORIGAMTDUE")
            protected BigDecimal origamtdue;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "ADJAMT")
            protected BigDecimal adjamt;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "AMTOVERDUE")
            protected BigDecimal amtoverdue;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "LCYEQUIV")
            protected BigDecimal lcyequiv;
            @XmlElement(name = "DLYAVGAMT")
            protected BigDecimal dlyavgamt;
            @XmlElement(name = "EMAMT")
            protected BigDecimal emamt;
            @XmlElement(name = "SCHFLG")
            protected String schflg;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PROCESSNO")
            protected BigDecimal processno;
            @XmlElement(name = "AMTREADJ")
            protected BigDecimal amtreadj;
            @XmlElement(name = "ADJSETTL")
            protected BigDecimal adjsettl;
            @XmlElement(name = "SCHSTATUS")
            protected String schstatus;
            @XmlElement(name = "ACCGL")
            protected String accgl;
            @XmlElement(name = "LASTPMNTVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastpmntvaldt;
            @XmlElement(name = "RETRYSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar retrystdt;
            @XmlElement(name = "MORAINT")
            protected BigDecimal moraint;
            @XmlElement(name = "SCHNO")
            protected BigDecimal schno;
            @XmlElement(name = "WRITEOFFAMT")
            protected BigDecimal writeoffamt;
            @XmlElement(name = "READJSETTL")
            protected BigDecimal readjsettl;
            @XmlElement(name = "LASTREADJXRATE")
            protected BigDecimal lastreadjxrate;
            @XmlElement(name = "SUSPAMTDUE")
            protected BigDecimal suspamtdue;
            @XmlElement(name = "SUSPAMTSETTL")
            protected BigDecimal suspamtsettl;
            @XmlElement(name = "SUSPAMTLCY")
            protected BigDecimal suspamtlcy;
            @XmlElement(name = "SUSPREADAMT")
            protected BigDecimal suspreadamt;
            @XmlElement(name = "SUSPREADSETTL")
            protected BigDecimal suspreadsettl;
            @XmlElement(name = "LASTSUSPXRATE")
            protected BigDecimal lastsuspxrate;
            @XmlElement(name = "AMTWAIVED")
            protected BigDecimal amtwaived;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "LISTDAYS")
            protected String listdays;
            @XmlElement(name = "LISTAVGAMT")
            protected String listavgamt;
            @XmlElement(name = "AMORTPRINC")
            protected String amortprinc;
            @XmlElement(name = "PAYBYDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar paybydate;

            /**
             * Obtiene el valor de la propiedad schstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDT() {
                return schstdt;
            }

            /**
             * Define el valor de la propiedad schstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDT(XMLGregorianCalendar value) {
                this.schstdt = value;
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
             * Obtiene el valor de la propiedad gracedays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Define el valor de la propiedad gracedays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
            }

            /**
             * Obtiene el valor de la propiedad origamtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORIGAMTDUE() {
                return origamtdue;
            }

            /**
             * Define el valor de la propiedad origamtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORIGAMTDUE(BigDecimal value) {
                this.origamtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad adjamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJAMT() {
                return adjamt;
            }

            /**
             * Define el valor de la propiedad adjamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJAMT(BigDecimal value) {
                this.adjamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETTL() {
                return amtsettl;
            }

            /**
             * Define el valor de la propiedad amtsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETTL(BigDecimal value) {
                this.amtsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad amtoverdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVERDUE() {
                return amtoverdue;
            }

            /**
             * Define el valor de la propiedad amtoverdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVERDUE(BigDecimal value) {
                this.amtoverdue = value;
            }

            /**
             * Obtiene el valor de la propiedad accramt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRAMT() {
                return accramt;
            }

            /**
             * Define el valor de la propiedad accramt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRAMT(BigDecimal value) {
                this.accramt = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyequiv.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYEQUIV() {
                return lcyequiv;
            }

            /**
             * Define el valor de la propiedad lcyequiv.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYEQUIV(BigDecimal value) {
                this.lcyequiv = value;
            }

            /**
             * Obtiene el valor de la propiedad dlyavgamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDLYAVGAMT() {
                return dlyavgamt;
            }

            /**
             * Define el valor de la propiedad dlyavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDLYAVGAMT(BigDecimal value) {
                this.dlyavgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad emamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMAMT() {
                return emamt;
            }

            /**
             * Define el valor de la propiedad emamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMAMT(BigDecimal value) {
                this.emamt = value;
            }

            /**
             * Obtiene el valor de la propiedad schflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLG() {
                return schflg;
            }

            /**
             * Define el valor de la propiedad schflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLG(String value) {
                this.schflg = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Define el valor de la propiedad waiverflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Obtiene el valor de la propiedad schlink.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Define el valor de la propiedad schlink.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad processno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPROCESSNO() {
                return processno;
            }

            /**
             * Define el valor de la propiedad processno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPROCESSNO(BigDecimal value) {
                this.processno = value;
            }

            /**
             * Obtiene el valor de la propiedad amtreadj.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJ() {
                return amtreadj;
            }

            /**
             * Define el valor de la propiedad amtreadj.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJ(BigDecimal value) {
                this.amtreadj = value;
            }

            /**
             * Obtiene el valor de la propiedad adjsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJSETTL() {
                return adjsettl;
            }

            /**
             * Define el valor de la propiedad adjsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJSETTL(BigDecimal value) {
                this.adjsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad schstatus.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTATUS() {
                return schstatus;
            }

            /**
             * Define el valor de la propiedad schstatus.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTATUS(String value) {
                this.schstatus = value;
            }

            /**
             * Obtiene el valor de la propiedad accgl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACCGL() {
                return accgl;
            }

            /**
             * Define el valor de la propiedad accgl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACCGL(String value) {
                this.accgl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastpmntvaldt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTPMNTVALDT() {
                return lastpmntvaldt;
            }

            /**
             * Define el valor de la propiedad lastpmntvaldt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTPMNTVALDT(XMLGregorianCalendar value) {
                this.lastpmntvaldt = value;
            }

            /**
             * Obtiene el valor de la propiedad retrystdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getRETRYSTDT() {
                return retrystdt;
            }

            /**
             * Define el valor de la propiedad retrystdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setRETRYSTDT(XMLGregorianCalendar value) {
                this.retrystdt = value;
            }

            /**
             * Obtiene el valor de la propiedad moraint.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMORAINT() {
                return moraint;
            }

            /**
             * Define el valor de la propiedad moraint.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMORAINT(BigDecimal value) {
                this.moraint = value;
            }

            /**
             * Obtiene el valor de la propiedad schno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSCHNO() {
                return schno;
            }

            /**
             * Define el valor de la propiedad schno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSCHNO(BigDecimal value) {
                this.schno = value;
            }

            /**
             * Obtiene el valor de la propiedad writeoffamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getWRITEOFFAMT() {
                return writeoffamt;
            }

            /**
             * Define el valor de la propiedad writeoffamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setWRITEOFFAMT(BigDecimal value) {
                this.writeoffamt = value;
            }

            /**
             * Obtiene el valor de la propiedad readjsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREADJSETTL() {
                return readjsettl;
            }

            /**
             * Define el valor de la propiedad readjsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREADJSETTL(BigDecimal value) {
                this.readjsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastreadjxrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTREADJXRATE() {
                return lastreadjxrate;
            }

            /**
             * Define el valor de la propiedad lastreadjxrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTREADJXRATE(BigDecimal value) {
                this.lastreadjxrate = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTDUE() {
                return suspamtdue;
            }

            /**
             * Define el valor de la propiedad suspamtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTDUE(BigDecimal value) {
                this.suspamtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTSETTL() {
                return suspamtsettl;
            }

            /**
             * Define el valor de la propiedad suspamtsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTSETTL(BigDecimal value) {
                this.suspamtsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad suspamtlcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPAMTLCY() {
                return suspamtlcy;
            }

            /**
             * Define el valor de la propiedad suspamtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPAMTLCY(BigDecimal value) {
                this.suspamtlcy = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADAMT() {
                return suspreadamt;
            }

            /**
             * Define el valor de la propiedad suspreadamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADAMT(BigDecimal value) {
                this.suspreadamt = value;
            }

            /**
             * Obtiene el valor de la propiedad suspreadsettl.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSUSPREADSETTL() {
                return suspreadsettl;
            }

            /**
             * Define el valor de la propiedad suspreadsettl.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSUSPREADSETTL(BigDecimal value) {
                this.suspreadsettl = value;
            }

            /**
             * Obtiene el valor de la propiedad lastsuspxrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLASTSUSPXRATE() {
                return lastsuspxrate;
            }

            /**
             * Define el valor de la propiedad lastsuspxrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLASTSUSPXRATE(BigDecimal value) {
                this.lastsuspxrate = value;
            }

            /**
             * Obtiene el valor de la propiedad amtwaived.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTWAIVED() {
                return amtwaived;
            }

            /**
             * Define el valor de la propiedad amtwaived.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTWAIVED(BigDecimal value) {
                this.amtwaived = value;
            }

            /**
             * Obtiene el valor de la propiedad irrappl.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getIRRAPPL() {
                return irrappl;
            }

            /**
             * Define el valor de la propiedad irrappl.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setIRRAPPL(String value) {
                this.irrappl = value;
            }

            /**
             * Obtiene el valor de la propiedad listdays.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTDAYS() {
                return listdays;
            }

            /**
             * Define el valor de la propiedad listdays.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTDAYS(String value) {
                this.listdays = value;
            }

            /**
             * Obtiene el valor de la propiedad listavgamt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLISTAVGAMT() {
                return listavgamt;
            }

            /**
             * Define el valor de la propiedad listavgamt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLISTAVGAMT(String value) {
                this.listavgamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amortprinc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMORTPRINC() {
                return amortprinc;
            }

            /**
             * Define el valor de la propiedad amortprinc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORTPRINC(String value) {
                this.amortprinc = value;
            }

            /**
             * Obtiene el valor de la propiedad paybydate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getPAYBYDATE() {
                return paybydate;
            }

            /**
             * Define el valor de la propiedad paybydate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setPAYBYDATE(XMLGregorianCalendar value) {
                this.paybydate = value;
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
         *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PAYMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PMNTPRODAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYDTLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BENNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="WAIVERFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPOUNDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDYEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DUEDATESON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FORMULANAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "unit",
            "schenddt",
            "amt",
            "paymode",
            "pmntprodac",
            "paydtls",
            "benacc",
            "benbank",
            "benname",
            "capitalized",
            "firstduedt",
            "waiverflg",
            "compounddays",
            "compoundmonths",
            "compoundyears",
            "emiamt",
            "duedateson",
            "daysmth",
            "daysyear",
            "freq",
            "formulaname",
            "schstartdt",
            "noofsch",
            "schtyp",
            "schflg"
        })
        public static class CompSch {

            @XmlElement(name = "UNIT")
            protected String unit;
            @XmlElement(name = "SCHENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schenddt;
            @XmlElement(name = "AMT")
            protected BigDecimal amt;
            @XmlElement(name = "PAYMODE")
            protected String paymode;
            @XmlElement(name = "PMNTPRODAC")
            protected String pmntprodac;
            @XmlElement(name = "PAYDTLS")
            protected String paydtls;
            @XmlElement(name = "BENACC")
            protected String benacc;
            @XmlElement(name = "BENBANK")
            protected String benbank;
            @XmlElement(name = "BENNAME")
            protected String benname;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "FIRSTDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar firstduedt;
            @XmlElement(name = "WAIVERFLG")
            protected String waiverflg;
            @XmlElement(name = "COMPOUNDDAYS")
            protected BigDecimal compounddays;
            @XmlElement(name = "COMPOUNDMONTHS")
            protected BigDecimal compoundmonths;
            @XmlElement(name = "COMPOUNDYEARS")
            protected BigDecimal compoundyears;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "DUEDATESON")
            protected BigDecimal duedateson;
            @XmlElement(name = "DAYSMTH")
            protected String daysmth;
            @XmlElement(name = "DAYSYEAR")
            protected String daysyear;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "FORMULANAME")
            protected String formulaname;
            @XmlElement(name = "SCHSTARTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstartdt;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "SCHTYP")
            protected String schtyp;
            @XmlElement(name = "SCHFLG")
            protected String schflg;

            /**
             * Obtiene el valor de la propiedad unit.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUNIT() {
                return unit;
            }

            /**
             * Define el valor de la propiedad unit.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUNIT(String value) {
                this.unit = value;
            }

            /**
             * Obtiene el valor de la propiedad schenddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHENDDT() {
                return schenddt;
            }

            /**
             * Define el valor de la propiedad schenddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHENDDT(XMLGregorianCalendar value) {
                this.schenddt = value;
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
             * Obtiene el valor de la propiedad pmntprodac.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPMNTPRODAC() {
                return pmntprodac;
            }

            /**
             * Define el valor de la propiedad pmntprodac.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPMNTPRODAC(String value) {
                this.pmntprodac = value;
            }

            /**
             * Obtiene el valor de la propiedad paydtls.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYDTLS() {
                return paydtls;
            }

            /**
             * Define el valor de la propiedad paydtls.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYDTLS(String value) {
                this.paydtls = value;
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
             * Obtiene el valor de la propiedad benbank.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENBANK() {
                return benbank;
            }

            /**
             * Define el valor de la propiedad benbank.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENBANK(String value) {
                this.benbank = value;
            }

            /**
             * Obtiene el valor de la propiedad benname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBENNAME() {
                return benname;
            }

            /**
             * Define el valor de la propiedad benname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBENNAME(String value) {
                this.benname = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad firstduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getFIRSTDUEDT() {
                return firstduedt;
            }

            /**
             * Define el valor de la propiedad firstduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setFIRSTDUEDT(XMLGregorianCalendar value) {
                this.firstduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLG() {
                return waiverflg;
            }

            /**
             * Define el valor de la propiedad waiverflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLG(String value) {
                this.waiverflg = value;
            }

            /**
             * Obtiene el valor de la propiedad compounddays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDDAYS() {
                return compounddays;
            }

            /**
             * Define el valor de la propiedad compounddays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDDAYS(BigDecimal value) {
                this.compounddays = value;
            }

            /**
             * Obtiene el valor de la propiedad compoundmonths.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDMONTHS() {
                return compoundmonths;
            }

            /**
             * Define el valor de la propiedad compoundmonths.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDMONTHS(BigDecimal value) {
                this.compoundmonths = value;
            }

            /**
             * Obtiene el valor de la propiedad compoundyears.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDYEARS() {
                return compoundyears;
            }

            /**
             * Define el valor de la propiedad compoundyears.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDYEARS(BigDecimal value) {
                this.compoundyears = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
            }

            /**
             * Obtiene el valor de la propiedad duedateson.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDUEDATESON() {
                return duedateson;
            }

            /**
             * Define el valor de la propiedad duedateson.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDUEDATESON(BigDecimal value) {
                this.duedateson = value;
            }

            /**
             * Obtiene el valor de la propiedad daysmth.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDAYSMTH() {
                return daysmth;
            }

            /**
             * Define el valor de la propiedad daysmth.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDAYSMTH(String value) {
                this.daysmth = value;
            }

            /**
             * Obtiene el valor de la propiedad daysyear.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDAYSYEAR() {
                return daysyear;
            }

            /**
             * Define el valor de la propiedad daysyear.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDAYSYEAR(String value) {
                this.daysyear = value;
            }

            /**
             * Obtiene el valor de la propiedad freq.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFREQ() {
                return freq;
            }

            /**
             * Define el valor de la propiedad freq.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFREQ(BigDecimal value) {
                this.freq = value;
            }

            /**
             * Obtiene el valor de la propiedad formulaname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULANAME() {
                return formulaname;
            }

            /**
             * Define el valor de la propiedad formulaname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULANAME(String value) {
                this.formulaname = value;
            }

            /**
             * Obtiene el valor de la propiedad schstartdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTARTDT() {
                return schstartdt;
            }

            /**
             * Define el valor de la propiedad schstartdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTARTDT(XMLGregorianCalendar value) {
                this.schstartdt = value;
            }

            /**
             * Obtiene el valor de la propiedad noofsch.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFSCH() {
                return noofsch;
            }

            /**
             * Define el valor de la propiedad noofsch.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFSCH(BigDecimal value) {
                this.noofsch = value;
            }

            /**
             * Obtiene el valor de la propiedad schtyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHTYP() {
                return schtyp;
            }

            /**
             * Define el valor de la propiedad schtyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHTYP(String value) {
                this.schtyp = value;
            }

            /**
             * Obtiene el valor de la propiedad schflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLG() {
                return schflg;
            }

            /**
             * Define el valor de la propiedad schflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLG(String value) {
                this.schflg = value;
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
         *         <element name="DTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MANUALAMTDSBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="TOT_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHLINK" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CUR_DISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTDISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="Cltbs-Split-Sttl-Detail" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "dtype",
            "manualamtdsbr",
            "accno",
            "brn",
            "compname",
            "schstdt",
            "schduedt",
            "totdisbr",
            "schlink",
            "curdisamt",
            "amtdisbursed",
            "cltbsSplitSttlDetail"
        })
        public static class Disbursals {

            @XmlElement(name = "DTYPE")
            protected String dtype;
            @XmlElement(name = "MANUALAMTDSBR")
            protected BigDecimal manualamtdsbr;
            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "SCHSTDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "TOT_DISBR")
            protected BigDecimal totdisbr;
            @XmlElement(name = "SCHLINK")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schlink;
            @XmlElement(name = "CUR_DISAMT")
            protected BigDecimal curdisamt;
            @XmlElement(name = "AMTDISBURSED")
            protected BigDecimal amtdisbursed;
            @XmlElement(name = "Cltbs-Split-Sttl-Detail")
            protected List<FIAccountFullType.Components.Disbursals.CltbsSplitSttlDetail> cltbsSplitSttlDetail;

            /**
             * Obtiene el valor de la propiedad dtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDTYPE() {
                return dtype;
            }

            /**
             * Define el valor de la propiedad dtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDTYPE(String value) {
                this.dtype = value;
            }

            /**
             * Obtiene el valor de la propiedad manualamtdsbr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMANUALAMTDSBR() {
                return manualamtdsbr;
            }

            /**
             * Define el valor de la propiedad manualamtdsbr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMANUALAMTDSBR(BigDecimal value) {
                this.manualamtdsbr = value;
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
             * Obtiene el valor de la propiedad brn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBRN() {
                return brn;
            }

            /**
             * Define el valor de la propiedad brn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBRN(String value) {
                this.brn = value;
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
             * Obtiene el valor de la propiedad schstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHSTDT() {
                return schstdt;
            }

            /**
             * Define el valor de la propiedad schstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHSTDT(XMLGregorianCalendar value) {
                this.schstdt = value;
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
             * Obtiene el valor de la propiedad totdisbr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getTOTDISBR() {
                return totdisbr;
            }

            /**
             * Define el valor de la propiedad totdisbr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setTOTDISBR(BigDecimal value) {
                this.totdisbr = value;
            }

            /**
             * Obtiene el valor de la propiedad schlink.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getSCHLINK() {
                return schlink;
            }

            /**
             * Define el valor de la propiedad schlink.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setSCHLINK(XMLGregorianCalendar value) {
                this.schlink = value;
            }

            /**
             * Obtiene el valor de la propiedad curdisamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCURDISAMT() {
                return curdisamt;
            }

            /**
             * Define el valor de la propiedad curdisamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCURDISAMT(BigDecimal value) {
                this.curdisamt = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdisbursed.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDISBURSED() {
                return amtdisbursed;
            }

            /**
             * Define el valor de la propiedad amtdisbursed.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDISBURSED(BigDecimal value) {
                this.amtdisbursed = value;
            }

            /**
             * Gets the value of the cltbsSplitSttlDetail property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the cltbsSplitSttlDetail property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getCltbsSplitSttlDetail().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link FIAccountFullType.Components.Disbursals.CltbsSplitSttlDetail }
             * 
             * 
             * @return
             *     The value of the cltbsSplitSttlDetail property.
             */
            public List<FIAccountFullType.Components.Disbursals.CltbsSplitSttlDetail> getCltbsSplitSttlDetail() {
                if (cltbsSplitSttlDetail == null) {
                    cltbsSplitSttlDetail = new ArrayList<>();
                }
                return this.cltbsSplitSttlDetail;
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
             *         <element name="SPLSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SPLCUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SPLIT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SPLPAYMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SETTLEMENT_SEQ_NUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SUPPRESS_MSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SPLACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "splseqno",
                "splcustomer",
                "splaccccy",
                "splpercentage",
                "splitamt",
                "splpaymd",
                "splaccbrn",
                "acdesc",
                "settlementseqnum2",
                "netdebits",
                "suppressmsg",
                "splaccno"
            })
            public static class CltbsSplitSttlDetail {

                @XmlElement(name = "SPLSEQNO")
                protected BigDecimal splseqno;
                @XmlElement(name = "SPLCUSTOMER")
                protected String splcustomer;
                @XmlElement(name = "SPLACCCCY")
                protected String splaccccy;
                @XmlElement(name = "SPLPERCENTAGE")
                protected BigDecimal splpercentage;
                @XmlElement(name = "SPLIT_AMT")
                protected BigDecimal splitamt;
                @XmlElement(name = "SPLPAYMD")
                protected String splpaymd;
                @XmlElement(name = "SPLACCBRN")
                protected String splaccbrn;
                @XmlElement(name = "AC_DESC")
                protected String acdesc;
                @XmlElement(name = "SETTLEMENT_SEQ_NUM2")
                protected BigDecimal settlementseqnum2;
                @XmlElement(name = "NET_DEBITS")
                protected String netdebits;
                @XmlElement(name = "SUPPRESS_MSG")
                protected String suppressmsg;
                @XmlElement(name = "SPLACCNO")
                protected String splaccno;

                /**
                 * Obtiene el valor de la propiedad splseqno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSPLSEQNO() {
                    return splseqno;
                }

                /**
                 * Define el valor de la propiedad splseqno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSPLSEQNO(BigDecimal value) {
                    this.splseqno = value;
                }

                /**
                 * Obtiene el valor de la propiedad splcustomer.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLCUSTOMER() {
                    return splcustomer;
                }

                /**
                 * Define el valor de la propiedad splcustomer.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLCUSTOMER(String value) {
                    this.splcustomer = value;
                }

                /**
                 * Obtiene el valor de la propiedad splaccccy.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLACCCCY() {
                    return splaccccy;
                }

                /**
                 * Define el valor de la propiedad splaccccy.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLACCCCY(String value) {
                    this.splaccccy = value;
                }

                /**
                 * Obtiene el valor de la propiedad splpercentage.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSPLPERCENTAGE() {
                    return splpercentage;
                }

                /**
                 * Define el valor de la propiedad splpercentage.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSPLPERCENTAGE(BigDecimal value) {
                    this.splpercentage = value;
                }

                /**
                 * Obtiene el valor de la propiedad splitamt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSPLITAMT() {
                    return splitamt;
                }

                /**
                 * Define el valor de la propiedad splitamt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSPLITAMT(BigDecimal value) {
                    this.splitamt = value;
                }

                /**
                 * Obtiene el valor de la propiedad splpaymd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLPAYMD() {
                    return splpaymd;
                }

                /**
                 * Define el valor de la propiedad splpaymd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLPAYMD(String value) {
                    this.splpaymd = value;
                }

                /**
                 * Obtiene el valor de la propiedad splaccbrn.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLACCBRN() {
                    return splaccbrn;
                }

                /**
                 * Define el valor de la propiedad splaccbrn.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLACCBRN(String value) {
                    this.splaccbrn = value;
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
                 * Obtiene el valor de la propiedad settlementseqnum2.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSETTLEMENTSEQNUM2() {
                    return settlementseqnum2;
                }

                /**
                 * Define el valor de la propiedad settlementseqnum2.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSETTLEMENTSEQNUM2(BigDecimal value) {
                    this.settlementseqnum2 = value;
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
                 * Obtiene el valor de la propiedad splaccno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSPLACCNO() {
                    return splaccno;
                }

                /**
                 * Define el valor de la propiedad splaccno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSPLACCNO(String value) {
                    this.splaccno = value;
                }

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
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="Ude-Vals" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DATE_FIELD1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "effdt",
        "udeVals"
    })
    public static class EffecDate {

        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "Ude-Vals")
        protected List<FIAccountFullType.EffecDate.UdeVals> udeVals;

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

        /**
         * Gets the value of the udeVals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udeVals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUdeVals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FIAccountFullType.EffecDate.UdeVals }
         * 
         * 
         * @return
         *     The value of the udeVals property.
         */
        public List<FIAccountFullType.EffecDate.UdeVals> getUdeVals() {
            if (udeVals == null) {
                udeVals = new ArrayList<>();
            }
            return this.udeVals;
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
         *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RATECODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CODEUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RESOLVEDVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DATE_FIELD1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "udeval",
            "ratecode",
            "codeusage",
            "resolvedval",
            "charfield2",
            "charfield1",
            "datefield1",
            "ratebasis"
        })
        public static class UdeVals {

            @XmlElement(name = "UDEID", required = true)
            protected String udeid;
            @XmlElement(name = "UDEVAL")
            protected BigDecimal udeval;
            @XmlElement(name = "RATECODE")
            protected String ratecode;
            @XmlElement(name = "CODEUSAGE")
            protected String codeusage;
            @XmlElement(name = "RESOLVEDVAL")
            protected BigDecimal resolvedval;
            @XmlElement(name = "CHAR_FIELD2")
            protected String charfield2;
            @XmlElement(name = "CHAR_FIELD1")
            protected String charfield1;
            @XmlElement(name = "DATE_FIELD1")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar datefield1;
            @XmlElement(name = "RATE_BASIS")
            protected String ratebasis;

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
             * Obtiene el valor de la propiedad udeval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getUDEVAL() {
                return udeval;
            }

            /**
             * Define el valor de la propiedad udeval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setUDEVAL(BigDecimal value) {
                this.udeval = value;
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
             * Obtiene el valor de la propiedad codeusage.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODEUSAGE() {
                return codeusage;
            }

            /**
             * Define el valor de la propiedad codeusage.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODEUSAGE(String value) {
                this.codeusage = value;
            }

            /**
             * Obtiene el valor de la propiedad resolvedval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRESOLVEDVAL() {
                return resolvedval;
            }

            /**
             * Define el valor de la propiedad resolvedval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRESOLVEDVAL(BigDecimal value) {
                this.resolvedval = value;
            }

            /**
             * Obtiene el valor de la propiedad charfield2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARFIELD2() {
                return charfield2;
            }

            /**
             * Define el valor de la propiedad charfield2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARFIELD2(String value) {
                this.charfield2 = value;
            }

            /**
             * Obtiene el valor de la propiedad charfield1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHARFIELD1() {
                return charfield1;
            }

            /**
             * Define el valor de la propiedad charfield1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHARFIELD1(String value) {
                this.charfield1 = value;
            }

            /**
             * Obtiene el valor de la propiedad datefield1.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDATEFIELD1() {
                return datefield1;
            }

            /**
             * Define el valor de la propiedad datefield1.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDATEFIELD1(XMLGregorianCalendar value) {
                this.datefield1 = value;
            }

            /**
             * Obtiene el valor de la propiedad ratebasis.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATEBASIS() {
                return ratebasis;
            }

            /**
             * Define el valor de la propiedad ratebasis.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATEBASIS(String value) {
                this.ratebasis = value;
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
     *         <element name="HOLPERDS" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "holperds"
    })
    public static class HolPeriods {

        @XmlElement(name = "HOLPERDS", required = true)
        protected String holperds;

        /**
         * Obtiene el valor de la propiedad holperds.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLPERDS() {
            return holperds;
        }

        /**
         * Define el valor de la propiedad holperds.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLPERDS(String value) {
            this.holperds = value;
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
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONSIDER_BRANCH_HOLIDAY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MMDAMMATVLDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MDMMATVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "branchcode",
        "ignoreholidays",
        "moveacrossmonth",
        "schedulemovement",
        "cascadeschedules",
        "adhocholtreatmentreqd",
        "holidaydefaultbasis",
        "considerbranchholidaysch",
        "considerbranchholidaymat",
        "ignoreholidaysmatvaldt",
        "mmdammatvldt",
        "applyfacilityholccy",
        "applycontractholccy",
        "applylocalholccy",
        "mdmmatval",
        "applyfacilityholccymat",
        "applycontractholccymat",
        "applylocalholccymat",
        "modulecode",
        "accountnumber"
    })
    public static class HolPref {

        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "IGNORE_HOLIDAYS")
        protected String ignoreholidays;
        @XmlElement(name = "MOVE_ACROSS_MONTH")
        protected String moveacrossmonth;
        @XmlElement(name = "SCHEDULE_MOVEMENT")
        protected String schedulemovement;
        @XmlElement(name = "CASCADE_SCHEDULES")
        protected String cascadeschedules;
        @XmlElement(name = "ADHOC_HOL_TREATMENT_REQD")
        protected String adhocholtreatmentreqd;
        @XmlElement(name = "HOLIDAY_DEFAULT_BASIS")
        protected String holidaydefaultbasis;
        @XmlElement(name = "CONSIDER_BRANCH_HOLIDAY_SCH")
        protected String considerbranchholidaysch;
        @XmlElement(name = "CONSIDER_BRANCH_HOLIDAY_MAT")
        protected String considerbranchholidaymat;
        @XmlElement(name = "IGNORE_HOLIDAYS_MAT_VAL_DT")
        protected String ignoreholidaysmatvaldt;
        @XmlElement(name = "MMDAMMATVLDT")
        protected String mmdammatvldt;
        @XmlElement(name = "APPLY_FACILITY_HOL_CCY")
        protected String applyfacilityholccy;
        @XmlElement(name = "APPLY_CONTRACT_HOL_CCY")
        protected String applycontractholccy;
        @XmlElement(name = "APPLY_LOCAL_HOL_CCY")
        protected String applylocalholccy;
        @XmlElement(name = "MDMMATVAL")
        protected String mdmmatval;
        @XmlElement(name = "APPLY_FACILITY_HOL_CCY_MAT")
        protected String applyfacilityholccymat;
        @XmlElement(name = "APPLY_CONTRACT_HOL_CCY_MAT")
        protected String applycontractholccymat;
        @XmlElement(name = "APPLY_LOCAL_HOL_CCY_MAT")
        protected String applylocalholccymat;
        @XmlElement(name = "MODULE_CODE")
        protected String modulecode;
        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;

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
         * Obtiene el valor de la propiedad ignoreholidays.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYS() {
            return ignoreholidays;
        }

        /**
         * Define el valor de la propiedad ignoreholidays.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYS(String value) {
            this.ignoreholidays = value;
        }

        /**
         * Obtiene el valor de la propiedad moveacrossmonth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTH() {
            return moveacrossmonth;
        }

        /**
         * Define el valor de la propiedad moveacrossmonth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTH(String value) {
            this.moveacrossmonth = value;
        }

        /**
         * Obtiene el valor de la propiedad schedulemovement.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENT() {
            return schedulemovement;
        }

        /**
         * Define el valor de la propiedad schedulemovement.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENT(String value) {
            this.schedulemovement = value;
        }

        /**
         * Obtiene el valor de la propiedad cascadeschedules.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCASCADESCHEDULES() {
            return cascadeschedules;
        }

        /**
         * Define el valor de la propiedad cascadeschedules.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCASCADESCHEDULES(String value) {
            this.cascadeschedules = value;
        }

        /**
         * Obtiene el valor de la propiedad adhocholtreatmentreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADHOCHOLTREATMENTREQD() {
            return adhocholtreatmentreqd;
        }

        /**
         * Define el valor de la propiedad adhocholtreatmentreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADHOCHOLTREATMENTREQD(String value) {
            this.adhocholtreatmentreqd = value;
        }

        /**
         * Obtiene el valor de la propiedad holidaydefaultbasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYDEFAULTBASIS() {
            return holidaydefaultbasis;
        }

        /**
         * Define el valor de la propiedad holidaydefaultbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYDEFAULTBASIS(String value) {
            this.holidaydefaultbasis = value;
        }

        /**
         * Obtiene el valor de la propiedad considerbranchholidaysch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONSIDERBRANCHHOLIDAYSCH() {
            return considerbranchholidaysch;
        }

        /**
         * Define el valor de la propiedad considerbranchholidaysch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONSIDERBRANCHHOLIDAYSCH(String value) {
            this.considerbranchholidaysch = value;
        }

        /**
         * Obtiene el valor de la propiedad considerbranchholidaymat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONSIDERBRANCHHOLIDAYMAT() {
            return considerbranchholidaymat;
        }

        /**
         * Define el valor de la propiedad considerbranchholidaymat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONSIDERBRANCHHOLIDAYMAT(String value) {
            this.considerbranchholidaymat = value;
        }

        /**
         * Obtiene el valor de la propiedad ignoreholidaysmatvaldt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYSMATVALDT() {
            return ignoreholidaysmatvaldt;
        }

        /**
         * Define el valor de la propiedad ignoreholidaysmatvaldt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYSMATVALDT(String value) {
            this.ignoreholidaysmatvaldt = value;
        }

        /**
         * Obtiene el valor de la propiedad mmdammatvldt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMMDAMMATVLDT() {
            return mmdammatvldt;
        }

        /**
         * Define el valor de la propiedad mmdammatvldt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMMDAMMATVLDT(String value) {
            this.mmdammatvldt = value;
        }

        /**
         * Obtiene el valor de la propiedad applyfacilityholccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYFACILITYHOLCCY() {
            return applyfacilityholccy;
        }

        /**
         * Define el valor de la propiedad applyfacilityholccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYFACILITYHOLCCY(String value) {
            this.applyfacilityholccy = value;
        }

        /**
         * Obtiene el valor de la propiedad applycontractholccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYCONTRACTHOLCCY() {
            return applycontractholccy;
        }

        /**
         * Define el valor de la propiedad applycontractholccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYCONTRACTHOLCCY(String value) {
            this.applycontractholccy = value;
        }

        /**
         * Obtiene el valor de la propiedad applylocalholccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYLOCALHOLCCY() {
            return applylocalholccy;
        }

        /**
         * Define el valor de la propiedad applylocalholccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYLOCALHOLCCY(String value) {
            this.applylocalholccy = value;
        }

        /**
         * Obtiene el valor de la propiedad mdmmatval.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMDMMATVAL() {
            return mdmmatval;
        }

        /**
         * Define el valor de la propiedad mdmmatval.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMDMMATVAL(String value) {
            this.mdmmatval = value;
        }

        /**
         * Obtiene el valor de la propiedad applyfacilityholccymat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYFACILITYHOLCCYMAT() {
            return applyfacilityholccymat;
        }

        /**
         * Define el valor de la propiedad applyfacilityholccymat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYFACILITYHOLCCYMAT(String value) {
            this.applyfacilityholccymat = value;
        }

        /**
         * Obtiene el valor de la propiedad applycontractholccymat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYCONTRACTHOLCCYMAT() {
            return applycontractholccymat;
        }

        /**
         * Define el valor de la propiedad applycontractholccymat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYCONTRACTHOLCCYMAT(String value) {
            this.applycontractholccymat = value;
        }

        /**
         * Obtiene el valor de la propiedad applylocalholccymat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLYLOCALHOLCCYMAT() {
            return applylocalholccymat;
        }

        /**
         * Define el valor de la propiedad applylocalholccymat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLYLOCALHOLCCYMAT(String value) {
            this.applylocalholccymat = value;
        }

        /**
         * Obtiene el valor de la propiedad modulecode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODULECODE() {
            return modulecode;
        }

        /**
         * Define el valor de la propiedad modulecode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODULECODE(String value) {
            this.modulecode = value;
        }

        /**
         * Obtiene el valor de la propiedad accountnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNTNUMBER() {
            return accountnumber;
        }

        /**
         * Define el valor de la propiedad accountnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNTNUMBER(String value) {
            this.accountnumber = value;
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
    public static class Remarks {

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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class Udf {


    }

}
