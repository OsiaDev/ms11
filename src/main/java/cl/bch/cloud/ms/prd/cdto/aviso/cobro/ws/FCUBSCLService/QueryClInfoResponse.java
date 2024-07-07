
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryClInfoResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="QueryClInfoResponse">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TXNFLG" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTARYAUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALLOW_BULK_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTOLIQRVPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TAXMAXMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="FULLYPAIDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MINUNPAIDDUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TOTCONDONEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MATNOTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LINE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DISBAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACCSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SUBCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         <element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DETERIODT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="OTHAPPLCNT" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="CLCOMPDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FORMULATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRUPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRUPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPACCDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDDAY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPOUNDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXPECTEDBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="INSTLDETS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSTLSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAMTSETT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="HOLIDAYPRD" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="COMPBAL" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPBALBRKUP" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTGLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="CLCHARGES" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHDETAILS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="CLTAXES" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALIDTILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TAXAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TAXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATECUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATECUFLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOANAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOANTAXBASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHGCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="LINKAGES" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="EVENTS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDEDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MAINT_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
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
 *         <element name="Refinance" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNTS_OF_OLD_CREDITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INITIAL_DAYS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="VALIDITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MONTHS_CHARGED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CUMULATIVE_TAX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TAXAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDFDETAILS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UNTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="REMARK" maxOccurs="unbounded" minOccurs="0">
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
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="SETTLDETAILS" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSION_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TAG_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY_RESTRICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHANGE_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHANGE_RATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_INFO_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NETTING_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EX_RATE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ERI_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ERI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_CODE_PREFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEND_MESG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MIN_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INTERPAY_GENERATED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLEARING_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GENERATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="IBAN_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYABLE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRINTED_STATIONARY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS_TYPE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS_TYPE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS_TYPE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS_TYPE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS_TYPE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS_TYPE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NETTING_ACROSS_MODULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NETTING_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVER_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PROD_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_STATION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_CPTY_AC_PREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PARTY_BIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PARTY_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REQD_103" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REQD_103P" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AGREEMENT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POST_ACCOUNTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="XREF_PC_CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_PARTY_CLG_NTWK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUST_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXTERNAL_EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPREAD_DEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BANKING_PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DSBR_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAIN_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVER_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="ACCOUNTSTAT" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OVDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OUTSTDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ADVAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="ACCOUNT-EMI-CHG" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="ACCOUNTHOLIDAY" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_CHECK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_CHECK_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_CCY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVE_ACROSS_MONTH_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULE_MOVEMENT_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryClInfoResponse", propOrder = {
    "xref",
    "txnflg",
    "accno",
    "brn",
    "altaccno",
    "prd",
    "isavail",
    "prdcat",
    "verno",
    "status",
    "esn",
    "cpty",
    "custname",
    "ccy",
    "amount",
    "netamt",
    "exchrt",
    "valdt",
    "matdt",
    "bookdt",
    "downpayamt",
    "origstdt",
    "cheqbook",
    "amendpast",
    "atmfacility",
    "notaryauto",
    "passbook",
    "liqdback",
    "allowbulkpayment",
    "autoliq",
    "autoliqrvpmnt",
    "partliq",
    "retries",
    "trkrecialiq",
    "trkrecimliq",
    "uderollbasis",
    "splamt",
    "schbasis",
    "authstat",
    "taxmaxmonths",
    "rollovercount",
    "fullypaidinstcnt",
    "minunpaidduedate",
    "totcondoneamt",
    "rollovrmode",
    "rollovrtype",
    "matnotind",
    "remarks",
    "lineid",
    "disbamt",
    "accstat",
    "constat",
    "subcustid",
    "interinit",
    "intercode",
    "mortgageg",
    "loantovalue",
    "stopdsbr",
    "emifreq",
    "minemi",
    "maxemi",
    "emifrequnit",
    "enddate",
    "ratechgaction",
    "leadid",
    "lcrefno",
    "purchaseordrefno",
    "settlementseqnum",
    "sanctioncheckstatus",
    "lastsanctioncheckdate",
    "cutofftrn",
    "deteriodt",
    "rollcomp",
    "promotions",
    "othapplcnt",
    "clcompdet",
    "instldets",
    "holidayprd",
    "compbal",
    "clcharges",
    "cltaxes",
    "linkages",
    "events",
    "udedet",
    "refinance",
    "udfdetails",
    "misdetails",
    "remark",
    "settldetails",
    "accountstat",
    "accountemichg",
    "accountholiday"
})
public class QueryClInfoResponse {

    @XmlElement(name = "XREF", required = true)
    protected String xref;
    @XmlElement(name = "TXNFLG", required = true)
    protected String txnflg;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "PRD")
    protected String prd;
    @XmlElement(name = "ISAVAIL", required = true)
    protected String isavail;
    @XmlElement(name = "PRDCAT")
    protected String prdcat;
    @XmlElement(name = "VERNO")
    protected BigDecimal verno;
    @XmlElement(name = "STATUS")
    protected String status;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "CPTY")
    protected String cpty;
    @XmlElement(name = "CUSTNAME")
    protected String custname;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "AMOUNT")
    protected BigDecimal amount;
    @XmlElement(name = "NETAMT")
    protected BigDecimal netamt;
    @XmlElement(name = "EXCHRT")
    protected BigDecimal exchrt;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "BOOKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar bookdt;
    @XmlElement(name = "DOWNPAYAMT")
    protected BigDecimal downpayamt;
    @XmlElement(name = "ORIGSTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar origstdt;
    @XmlElement(name = "CHEQBOOK")
    protected String cheqbook;
    @XmlElement(name = "AMENDPAST")
    protected String amendpast;
    @XmlElement(name = "ATMFACILITY")
    protected String atmfacility;
    @XmlElement(name = "NOTARYAUTO")
    protected String notaryauto;
    @XmlElement(name = "PASSBOOK")
    protected String passbook;
    @XmlElement(name = "LIQDBACK")
    protected String liqdback;
    @XmlElement(name = "ALLOW_BULK_PAYMENT")
    protected String allowbulkpayment;
    @XmlElement(name = "AUTOLIQ")
    protected String autoliq;
    @XmlElement(name = "AUTOLIQRVPMNT")
    protected String autoliqrvpmnt;
    @XmlElement(name = "PARTLIQ")
    protected String partliq;
    @XmlElement(name = "RETRIES")
    protected String retries;
    @XmlElement(name = "TRKRECIALIQ")
    protected String trkrecialiq;
    @XmlElement(name = "TRKRECIMLIQ")
    protected String trkrecimliq;
    @XmlElement(name = "UDEROLLBASIS")
    protected String uderollbasis;
    @XmlElement(name = "SPLAMT")
    protected BigDecimal splamt;
    @XmlElement(name = "SCHBASIS")
    protected String schbasis;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "TAXMAXMONTHS")
    protected BigDecimal taxmaxmonths;
    @XmlElement(name = "ROLLOVERCOUNT")
    protected BigDecimal rollovercount;
    @XmlElement(name = "FULLYPAIDINSTCNT")
    protected BigDecimal fullypaidinstcnt;
    @XmlElement(name = "MINUNPAIDDUEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar minunpaidduedate;
    @XmlElement(name = "TOTCONDONEAMT")
    protected BigDecimal totcondoneamt;
    @XmlElement(name = "ROLLOVRMODE")
    protected String rollovrmode;
    @XmlElement(name = "ROLLOVRTYPE")
    protected String rollovrtype;
    @XmlElement(name = "MATNOTIND")
    protected String matnotind;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "LINE_ID")
    protected String lineid;
    @XmlElement(name = "DISBAMT")
    protected BigDecimal disbamt;
    @XmlElement(name = "ACCSTAT")
    protected String accstat;
    @XmlElement(name = "CONSTAT")
    protected String constat;
    @XmlElement(name = "SUBCUSTID")
    protected String subcustid;
    @XmlElement(name = "INTERINIT")
    protected String interinit;
    @XmlElement(name = "INTERCODE")
    protected String intercode;
    @XmlElement(name = "MORTGAGEG")
    protected String mortgageg;
    @XmlElement(name = "LOANTOVALUE")
    protected BigInteger loantovalue;
    @XmlElement(name = "STOPDSBR")
    protected String stopdsbr;
    @XmlElement(name = "EMIFREQ")
    protected BigInteger emifreq;
    @XmlElement(name = "MINEMI")
    protected BigDecimal minemi;
    @XmlElement(name = "MAXEMI")
    protected BigDecimal maxemi;
    @XmlElement(name = "EMIFREQUNIT")
    protected String emifrequnit;
    @XmlElement(name = "ENDDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddate;
    @XmlElement(name = "RATE_CHG_ACTION")
    protected String ratechgaction;
    @XmlElement(name = "LEAD_ID")
    protected String leadid;
    @XmlElement(name = "LC_REF_NO")
    protected String lcrefno;
    @XmlElement(name = "PURCHASE_ORD_REF_NO")
    protected String purchaseordrefno;
    @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
    protected BigInteger settlementseqnum;
    @XmlElement(name = "SANCTION_CHECK_STATUS")
    protected String sanctioncheckstatus;
    @XmlElement(name = "LAST_SANCTION_CHECK_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lastsanctioncheckdate;
    @XmlElement(name = "CUTOFFTRN")
    protected String cutofftrn;
    @XmlElement(name = "DETERIODT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar deteriodt;
    @XmlElement(name = "ROLLCOMP")
    protected List<QueryClInfoResponse.ROLLCOMP> rollcomp;
    @XmlElement(name = "PROMOTIONS")
    protected List<QueryClInfoResponse.PROMOTIONS> promotions;
    @XmlElement(name = "OTHAPPLCNT")
    protected List<QueryClInfoResponse.OTHAPPLCNT> othapplcnt;
    @XmlElement(name = "CLCOMPDET")
    protected List<QueryClInfoResponse.CLCOMPDET> clcompdet;
    @XmlElement(name = "INSTLDETS")
    protected List<QueryClInfoResponse.INSTLDETS> instldets;
    @XmlElement(name = "HOLIDAYPRD")
    protected List<QueryClInfoResponse.HOLIDAYPRD> holidayprd;
    @XmlElement(name = "COMPBAL")
    protected List<QueryClInfoResponse.COMPBAL> compbal;
    @XmlElement(name = "CLCHARGES")
    protected List<QueryClInfoResponse.CLCHARGES> clcharges;
    @XmlElement(name = "CLTAXES")
    protected List<QueryClInfoResponse.CLTAXES> cltaxes;
    @XmlElement(name = "LINKAGES")
    protected List<QueryClInfoResponse.LINKAGES> linkages;
    @XmlElement(name = "EVENTS")
    protected List<QueryClInfoResponse.EVENTS> events;
    @XmlElement(name = "UDEDET")
    protected List<QueryClInfoResponse.UDEDET> udedet;
    @XmlElement(name = "Refinance")
    protected List<QueryClInfoResponse.Refinance> refinance;
    @XmlElement(name = "UDFDETAILS")
    protected List<QueryClInfoResponse.UDFDETAILS> udfdetails;
    @XmlElement(name = "MISDETAILS")
    protected List<QueryClInfoResponse.MISDETAILS> misdetails;
    @XmlElement(name = "REMARK")
    protected List<QueryClInfoResponse.REMARK> remark;
    @XmlElement(name = "SETTLDETAILS")
    protected List<QueryClInfoResponse.SETTLDETAILS> settldetails;
    @XmlElement(name = "ACCOUNTSTAT")
    protected List<QueryClInfoResponse.ACCOUNTSTAT> accountstat;
    @XmlElement(name = "ACCOUNT-EMI-CHG")
    protected QueryClInfoResponse.ACCOUNTEMICHG accountemichg;
    @XmlElement(name = "ACCOUNTHOLIDAY")
    protected QueryClInfoResponse.ACCOUNTHOLIDAY accountholiday;

    /**
     * Obtiene el valor de la propiedad xref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Define el valor de la propiedad xref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
    }

    /**
     * Obtiene el valor de la propiedad txnflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNFLG() {
        return txnflg;
    }

    /**
     * Define el valor de la propiedad txnflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNFLG(String value) {
        this.txnflg = value;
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
     * Obtiene el valor de la propiedad isavail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISAVAIL() {
        return isavail;
    }

    /**
     * Define el valor de la propiedad isavail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISAVAIL(String value) {
        this.isavail = value;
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
     * Obtiene el valor de la propiedad cpty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTY() {
        return cpty;
    }

    /**
     * Define el valor de la propiedad cpty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTY(String value) {
        this.cpty = value;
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
     * Obtiene el valor de la propiedad netamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNETAMT() {
        return netamt;
    }

    /**
     * Define el valor de la propiedad netamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNETAMT(BigDecimal value) {
        this.netamt = value;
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
     * Obtiene el valor de la propiedad downpayamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDOWNPAYAMT() {
        return downpayamt;
    }

    /**
     * Define el valor de la propiedad downpayamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDOWNPAYAMT(BigDecimal value) {
        this.downpayamt = value;
    }

    /**
     * Obtiene el valor de la propiedad origstdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getORIGSTDT() {
        return origstdt;
    }

    /**
     * Define el valor de la propiedad origstdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setORIGSTDT(XMLGregorianCalendar value) {
        this.origstdt = value;
    }

    /**
     * Obtiene el valor de la propiedad cheqbook.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHEQBOOK() {
        return cheqbook;
    }

    /**
     * Define el valor de la propiedad cheqbook.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHEQBOOK(String value) {
        this.cheqbook = value;
    }

    /**
     * Obtiene el valor de la propiedad amendpast.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDPAST() {
        return amendpast;
    }

    /**
     * Define el valor de la propiedad amendpast.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDPAST(String value) {
        this.amendpast = value;
    }

    /**
     * Obtiene el valor de la propiedad atmfacility.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getATMFACILITY() {
        return atmfacility;
    }

    /**
     * Define el valor de la propiedad atmfacility.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setATMFACILITY(String value) {
        this.atmfacility = value;
    }

    /**
     * Obtiene el valor de la propiedad notaryauto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTARYAUTO() {
        return notaryauto;
    }

    /**
     * Define el valor de la propiedad notaryauto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTARYAUTO(String value) {
        this.notaryauto = value;
    }

    /**
     * Obtiene el valor de la propiedad passbook.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSBOOK() {
        return passbook;
    }

    /**
     * Define el valor de la propiedad passbook.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSBOOK(String value) {
        this.passbook = value;
    }

    /**
     * Obtiene el valor de la propiedad liqdback.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDBACK() {
        return liqdback;
    }

    /**
     * Define el valor de la propiedad liqdback.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDBACK(String value) {
        this.liqdback = value;
    }

    /**
     * Obtiene el valor de la propiedad allowbulkpayment.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWBULKPAYMENT() {
        return allowbulkpayment;
    }

    /**
     * Define el valor de la propiedad allowbulkpayment.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWBULKPAYMENT(String value) {
        this.allowbulkpayment = value;
    }

    /**
     * Obtiene el valor de la propiedad autoliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQ() {
        return autoliq;
    }

    /**
     * Define el valor de la propiedad autoliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQ(String value) {
        this.autoliq = value;
    }

    /**
     * Obtiene el valor de la propiedad autoliqrvpmnt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQRVPMNT() {
        return autoliqrvpmnt;
    }

    /**
     * Define el valor de la propiedad autoliqrvpmnt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQRVPMNT(String value) {
        this.autoliqrvpmnt = value;
    }

    /**
     * Obtiene el valor de la propiedad partliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTLIQ() {
        return partliq;
    }

    /**
     * Define el valor de la propiedad partliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTLIQ(String value) {
        this.partliq = value;
    }

    /**
     * Obtiene el valor de la propiedad retries.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRETRIES() {
        return retries;
    }

    /**
     * Define el valor de la propiedad retries.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRETRIES(String value) {
        this.retries = value;
    }

    /**
     * Obtiene el valor de la propiedad trkrecialiq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRKRECIALIQ() {
        return trkrecialiq;
    }

    /**
     * Define el valor de la propiedad trkrecialiq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRKRECIALIQ(String value) {
        this.trkrecialiq = value;
    }

    /**
     * Obtiene el valor de la propiedad trkrecimliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRKRECIMLIQ() {
        return trkrecimliq;
    }

    /**
     * Define el valor de la propiedad trkrecimliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRKRECIMLIQ(String value) {
        this.trkrecimliq = value;
    }

    /**
     * Obtiene el valor de la propiedad uderollbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEROLLBASIS() {
        return uderollbasis;
    }

    /**
     * Define el valor de la propiedad uderollbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEROLLBASIS(String value) {
        this.uderollbasis = value;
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
     * Obtiene el valor de la propiedad schbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHBASIS() {
        return schbasis;
    }

    /**
     * Define el valor de la propiedad schbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHBASIS(String value) {
        this.schbasis = value;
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
     * Obtiene el valor de la propiedad taxmaxmonths.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTAXMAXMONTHS() {
        return taxmaxmonths;
    }

    /**
     * Define el valor de la propiedad taxmaxmonths.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTAXMAXMONTHS(BigDecimal value) {
        this.taxmaxmonths = value;
    }

    /**
     * Obtiene el valor de la propiedad rollovercount.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getROLLOVERCOUNT() {
        return rollovercount;
    }

    /**
     * Define el valor de la propiedad rollovercount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setROLLOVERCOUNT(BigDecimal value) {
        this.rollovercount = value;
    }

    /**
     * Obtiene el valor de la propiedad fullypaidinstcnt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFULLYPAIDINSTCNT() {
        return fullypaidinstcnt;
    }

    /**
     * Define el valor de la propiedad fullypaidinstcnt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFULLYPAIDINSTCNT(BigDecimal value) {
        this.fullypaidinstcnt = value;
    }

    /**
     * Obtiene el valor de la propiedad minunpaidduedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getMINUNPAIDDUEDATE() {
        return minunpaidduedate;
    }

    /**
     * Define el valor de la propiedad minunpaidduedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setMINUNPAIDDUEDATE(XMLGregorianCalendar value) {
        this.minunpaidduedate = value;
    }

    /**
     * Obtiene el valor de la propiedad totcondoneamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTCONDONEAMT() {
        return totcondoneamt;
    }

    /**
     * Define el valor de la propiedad totcondoneamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTCONDONEAMT(BigDecimal value) {
        this.totcondoneamt = value;
    }

    /**
     * Obtiene el valor de la propiedad rollovrmode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVRMODE() {
        return rollovrmode;
    }

    /**
     * Define el valor de la propiedad rollovrmode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVRMODE(String value) {
        this.rollovrmode = value;
    }

    /**
     * Obtiene el valor de la propiedad rollovrtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLOVRTYPE() {
        return rollovrtype;
    }

    /**
     * Define el valor de la propiedad rollovrtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLOVRTYPE(String value) {
        this.rollovrtype = value;
    }

    /**
     * Obtiene el valor de la propiedad matnotind.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMATNOTIND() {
        return matnotind;
    }

    /**
     * Define el valor de la propiedad matnotind.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMATNOTIND(String value) {
        this.matnotind = value;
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
     * Obtiene el valor de la propiedad lineid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLINEID() {
        return lineid;
    }

    /**
     * Define el valor de la propiedad lineid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLINEID(String value) {
        this.lineid = value;
    }

    /**
     * Obtiene el valor de la propiedad disbamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDISBAMT() {
        return disbamt;
    }

    /**
     * Define el valor de la propiedad disbamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDISBAMT(BigDecimal value) {
        this.disbamt = value;
    }

    /**
     * Obtiene el valor de la propiedad accstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCSTAT() {
        return accstat;
    }

    /**
     * Define el valor de la propiedad accstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCSTAT(String value) {
        this.accstat = value;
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
     * Obtiene el valor de la propiedad subcustid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBCUSTID() {
        return subcustid;
    }

    /**
     * Define el valor de la propiedad subcustid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBCUSTID(String value) {
        this.subcustid = value;
    }

    /**
     * Obtiene el valor de la propiedad interinit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERINIT() {
        return interinit;
    }

    /**
     * Define el valor de la propiedad interinit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERINIT(String value) {
        this.interinit = value;
    }

    /**
     * Obtiene el valor de la propiedad intercode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERCODE() {
        return intercode;
    }

    /**
     * Define el valor de la propiedad intercode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERCODE(String value) {
        this.intercode = value;
    }

    /**
     * Obtiene el valor de la propiedad mortgageg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMORTGAGEG() {
        return mortgageg;
    }

    /**
     * Define el valor de la propiedad mortgageg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMORTGAGEG(String value) {
        this.mortgageg = value;
    }

    /**
     * Obtiene el valor de la propiedad loantovalue.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getLOANTOVALUE() {
        return loantovalue;
    }

    /**
     * Define el valor de la propiedad loantovalue.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setLOANTOVALUE(BigInteger value) {
        this.loantovalue = value;
    }

    /**
     * Obtiene el valor de la propiedad stopdsbr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTOPDSBR() {
        return stopdsbr;
    }

    /**
     * Define el valor de la propiedad stopdsbr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTOPDSBR(String value) {
        this.stopdsbr = value;
    }

    /**
     * Obtiene el valor de la propiedad emifreq.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getEMIFREQ() {
        return emifreq;
    }

    /**
     * Define el valor de la propiedad emifreq.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setEMIFREQ(BigInteger value) {
        this.emifreq = value;
    }

    /**
     * Obtiene el valor de la propiedad minemi.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINEMI() {
        return minemi;
    }

    /**
     * Define el valor de la propiedad minemi.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINEMI(BigDecimal value) {
        this.minemi = value;
    }

    /**
     * Obtiene el valor de la propiedad maxemi.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXEMI() {
        return maxemi;
    }

    /**
     * Define el valor de la propiedad maxemi.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXEMI(BigDecimal value) {
        this.maxemi = value;
    }

    /**
     * Obtiene el valor de la propiedad emifrequnit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMIFREQUNIT() {
        return emifrequnit;
    }

    /**
     * Define el valor de la propiedad emifrequnit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMIFREQUNIT(String value) {
        this.emifrequnit = value;
    }

    /**
     * Obtiene el valor de la propiedad enddate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getENDDATE() {
        return enddate;
    }

    /**
     * Define el valor de la propiedad enddate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setENDDATE(XMLGregorianCalendar value) {
        this.enddate = value;
    }

    /**
     * Obtiene el valor de la propiedad ratechgaction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECHGACTION() {
        return ratechgaction;
    }

    /**
     * Define el valor de la propiedad ratechgaction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECHGACTION(String value) {
        this.ratechgaction = value;
    }

    /**
     * Obtiene el valor de la propiedad leadid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEADID() {
        return leadid;
    }

    /**
     * Define el valor de la propiedad leadid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEADID(String value) {
        this.leadid = value;
    }

    /**
     * Obtiene el valor de la propiedad lcrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLCREFNO() {
        return lcrefno;
    }

    /**
     * Define el valor de la propiedad lcrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLCREFNO(String value) {
        this.lcrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad purchaseordrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPURCHASEORDREFNO() {
        return purchaseordrefno;
    }

    /**
     * Define el valor de la propiedad purchaseordrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPURCHASEORDREFNO(String value) {
        this.purchaseordrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad settlementseqnum.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSETTLEMENTSEQNUM() {
        return settlementseqnum;
    }

    /**
     * Define el valor de la propiedad settlementseqnum.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSETTLEMENTSEQNUM(BigInteger value) {
        this.settlementseqnum = value;
    }

    /**
     * Obtiene el valor de la propiedad sanctioncheckstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSANCTIONCHECKSTATUS() {
        return sanctioncheckstatus;
    }

    /**
     * Define el valor de la propiedad sanctioncheckstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSANCTIONCHECKSTATUS(String value) {
        this.sanctioncheckstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad lastsanctioncheckdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLASTSANCTIONCHECKDATE() {
        return lastsanctioncheckdate;
    }

    /**
     * Define el valor de la propiedad lastsanctioncheckdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLASTSANCTIONCHECKDATE(XMLGregorianCalendar value) {
        this.lastsanctioncheckdate = value;
    }

    /**
     * Obtiene el valor de la propiedad cutofftrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUTOFFTRN() {
        return cutofftrn;
    }

    /**
     * Define el valor de la propiedad cutofftrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUTOFFTRN(String value) {
        this.cutofftrn = value;
    }

    /**
     * Obtiene el valor de la propiedad deteriodt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDETERIODT() {
        return deteriodt;
    }

    /**
     * Define el valor de la propiedad deteriodt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDETERIODT(XMLGregorianCalendar value) {
        this.deteriodt = value;
    }

    /**
     * Gets the value of the rollcomp property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rollcomp property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLCOMP().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.ROLLCOMP }
     * 
     * 
     * @return
     *     The value of the rollcomp property.
     */
    public List<QueryClInfoResponse.ROLLCOMP> getROLLCOMP() {
        if (rollcomp == null) {
            rollcomp = new ArrayList<>();
        }
        return this.rollcomp;
    }

    /**
     * Gets the value of the promotions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the promotions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPROMOTIONS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.PROMOTIONS }
     * 
     * 
     * @return
     *     The value of the promotions property.
     */
    public List<QueryClInfoResponse.PROMOTIONS> getPROMOTIONS() {
        if (promotions == null) {
            promotions = new ArrayList<>();
        }
        return this.promotions;
    }

    /**
     * Gets the value of the othapplcnt property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the othapplcnt property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOTHAPPLCNT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.OTHAPPLCNT }
     * 
     * 
     * @return
     *     The value of the othapplcnt property.
     */
    public List<QueryClInfoResponse.OTHAPPLCNT> getOTHAPPLCNT() {
        if (othapplcnt == null) {
            othapplcnt = new ArrayList<>();
        }
        return this.othapplcnt;
    }

    /**
     * Gets the value of the clcompdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clcompdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLCOMPDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.CLCOMPDET }
     * 
     * 
     * @return
     *     The value of the clcompdet property.
     */
    public List<QueryClInfoResponse.CLCOMPDET> getCLCOMPDET() {
        if (clcompdet == null) {
            clcompdet = new ArrayList<>();
        }
        return this.clcompdet;
    }

    /**
     * Gets the value of the instldets property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the instldets property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getINSTLDETS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.INSTLDETS }
     * 
     * 
     * @return
     *     The value of the instldets property.
     */
    public List<QueryClInfoResponse.INSTLDETS> getINSTLDETS() {
        if (instldets == null) {
            instldets = new ArrayList<>();
        }
        return this.instldets;
    }

    /**
     * Gets the value of the holidayprd property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the holidayprd property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHOLIDAYPRD().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.HOLIDAYPRD }
     * 
     * 
     * @return
     *     The value of the holidayprd property.
     */
    public List<QueryClInfoResponse.HOLIDAYPRD> getHOLIDAYPRD() {
        if (holidayprd == null) {
            holidayprd = new ArrayList<>();
        }
        return this.holidayprd;
    }

    /**
     * Gets the value of the compbal property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the compbal property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMPBAL().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.COMPBAL }
     * 
     * 
     * @return
     *     The value of the compbal property.
     */
    public List<QueryClInfoResponse.COMPBAL> getCOMPBAL() {
        if (compbal == null) {
            compbal = new ArrayList<>();
        }
        return this.compbal;
    }

    /**
     * Gets the value of the clcharges property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clcharges property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLCHARGES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.CLCHARGES }
     * 
     * 
     * @return
     *     The value of the clcharges property.
     */
    public List<QueryClInfoResponse.CLCHARGES> getCLCHARGES() {
        if (clcharges == null) {
            clcharges = new ArrayList<>();
        }
        return this.clcharges;
    }

    /**
     * Gets the value of the cltaxes property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cltaxes property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLTAXES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.CLTAXES }
     * 
     * 
     * @return
     *     The value of the cltaxes property.
     */
    public List<QueryClInfoResponse.CLTAXES> getCLTAXES() {
        if (cltaxes == null) {
            cltaxes = new ArrayList<>();
        }
        return this.cltaxes;
    }

    /**
     * Gets the value of the linkages property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the linkages property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLINKAGES().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.LINKAGES }
     * 
     * 
     * @return
     *     The value of the linkages property.
     */
    public List<QueryClInfoResponse.LINKAGES> getLINKAGES() {
        if (linkages == null) {
            linkages = new ArrayList<>();
        }
        return this.linkages;
    }

    /**
     * Gets the value of the events property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the events property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEVENTS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.EVENTS }
     * 
     * 
     * @return
     *     The value of the events property.
     */
    public List<QueryClInfoResponse.EVENTS> getEVENTS() {
        if (events == null) {
            events = new ArrayList<>();
        }
        return this.events;
    }

    /**
     * Gets the value of the udedet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udedet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDEDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.UDEDET }
     * 
     * 
     * @return
     *     The value of the udedet property.
     */
    public List<QueryClInfoResponse.UDEDET> getUDEDET() {
        if (udedet == null) {
            udedet = new ArrayList<>();
        }
        return this.udedet;
    }

    /**
     * Gets the value of the refinance property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the refinance property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRefinance().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.Refinance }
     * 
     * 
     * @return
     *     The value of the refinance property.
     */
    public List<QueryClInfoResponse.Refinance> getRefinance() {
        if (refinance == null) {
            refinance = new ArrayList<>();
        }
        return this.refinance;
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
     * {@link QueryClInfoResponse.UDFDETAILS }
     * 
     * 
     * @return
     *     The value of the udfdetails property.
     */
    public List<QueryClInfoResponse.UDFDETAILS> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<>();
        }
        return this.udfdetails;
    }

    /**
     * Gets the value of the misdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the misdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMISDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.MISDETAILS }
     * 
     * 
     * @return
     *     The value of the misdetails property.
     */
    public List<QueryClInfoResponse.MISDETAILS> getMISDETAILS() {
        if (misdetails == null) {
            misdetails = new ArrayList<>();
        }
        return this.misdetails;
    }

    /**
     * Gets the value of the remark property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the remark property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getREMARK().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.REMARK }
     * 
     * 
     * @return
     *     The value of the remark property.
     */
    public List<QueryClInfoResponse.REMARK> getREMARK() {
        if (remark == null) {
            remark = new ArrayList<>();
        }
        return this.remark;
    }

    /**
     * Gets the value of the settldetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the settldetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSETTLDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.SETTLDETAILS }
     * 
     * 
     * @return
     *     The value of the settldetails property.
     */
    public List<QueryClInfoResponse.SETTLDETAILS> getSETTLDETAILS() {
        if (settldetails == null) {
            settldetails = new ArrayList<>();
        }
        return this.settldetails;
    }

    /**
     * Gets the value of the accountstat property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the accountstat property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getACCOUNTSTAT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryClInfoResponse.ACCOUNTSTAT }
     * 
     * 
     * @return
     *     The value of the accountstat property.
     */
    public List<QueryClInfoResponse.ACCOUNTSTAT> getACCOUNTSTAT() {
        if (accountstat == null) {
            accountstat = new ArrayList<>();
        }
        return this.accountstat;
    }

    /**
     * Obtiene el valor de la propiedad accountemichg.
     * 
     * @return
     *     possible object is
     *     {@link QueryClInfoResponse.ACCOUNTEMICHG }
     *     
     */
    public QueryClInfoResponse.ACCOUNTEMICHG getACCOUNTEMICHG() {
        return accountemichg;
    }

    /**
     * Define el valor de la propiedad accountemichg.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryClInfoResponse.ACCOUNTEMICHG }
     *     
     */
    public void setACCOUNTEMICHG(QueryClInfoResponse.ACCOUNTEMICHG value) {
        this.accountemichg = value;
    }

    /**
     * Obtiene el valor de la propiedad accountholiday.
     * 
     * @return
     *     possible object is
     *     {@link QueryClInfoResponse.ACCOUNTHOLIDAY }
     *     
     */
    public QueryClInfoResponse.ACCOUNTHOLIDAY getACCOUNTHOLIDAY() {
        return accountholiday;
    }

    /**
     * Define el valor de la propiedad accountholiday.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryClInfoResponse.ACCOUNTHOLIDAY }
     *     
     */
    public void setACCOUNTHOLIDAY(QueryClInfoResponse.ACCOUNTHOLIDAY value) {
        this.accountholiday = value;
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
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "accno",
        "brn",
        "chgemiamt",
        "chgemipcnt",
        "effdt"
    })
    public static class ACCOUNTEMICHG {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "CHGEMIAMT")
        protected BigDecimal chgemiamt;
        @XmlElement(name = "CHGEMIPCNT")
        protected BigInteger chgemipcnt;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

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
         * Obtiene el valor de la propiedad chgemiamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCHGEMIAMT() {
            return chgemiamt;
        }

        /**
         * Define el valor de la propiedad chgemiamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCHGEMIAMT(BigDecimal value) {
            this.chgemiamt = value;
        }

        /**
         * Obtiene el valor de la propiedad chgemipcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getCHGEMIPCNT() {
            return chgemipcnt;
        }

        /**
         * Define el valor de la propiedad chgemipcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setCHGEMIPCNT(BigInteger value) {
            this.chgemipcnt = value;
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
     *         <element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_CHECK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_CHECK_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_CCY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVE_ACROSS_MONTH_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULE_MOVEMENT_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "ignoreholidays",
        "moveacrossmonth",
        "schedulemovement",
        "cascadeschedules",
        "adhocholtreatmentreqd",
        "holidaycheck",
        "holidaycheckmat",
        "holidaydefaultbasis",
        "considerbranchholidaysch",
        "holidayccysch",
        "ignoreholidaysmatvaldt",
        "moveacrossmonthmatvaldt",
        "applyfacilityholccy",
        "applycontractholccy",
        "applylocalholccy",
        "schedulemovementmatvaldt",
        "applyfacilityholccymat",
        "applycontractholccymat",
        "applylocalholccymat",
        "holidayccymat",
        "modulecode",
        "paymentsch",
        "holidaychkrev",
        "ignoreholidaysrev",
        "moveacrossmonthrev",
        "cascadescedulesrev",
        "holidayccyrev",
        "schedulemovementrev"
    })
    public static class ACCOUNTHOLIDAY {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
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
        @XmlElement(name = "HOLIDAY_CHECK")
        protected String holidaycheck;
        @XmlElement(name = "HOLIDAY_CHECK_MAT")
        protected String holidaycheckmat;
        @XmlElement(name = "HOLIDAY_DEFAULT_BASIS")
        protected String holidaydefaultbasis;
        @XmlElement(name = "CONSIDER_BRANCH_HOLIDAY_SCH")
        protected String considerbranchholidaysch;
        @XmlElement(name = "HOLIDAY_CCY_SCH")
        protected String holidayccysch;
        @XmlElement(name = "IGNORE_HOLIDAYS_MAT_VAL_DT")
        protected String ignoreholidaysmatvaldt;
        @XmlElement(name = "MOVE_ACROSS_MONTH_MAT_VAL_DT")
        protected String moveacrossmonthmatvaldt;
        @XmlElement(name = "APPLY_FACILITY_HOL_CCY")
        protected String applyfacilityholccy;
        @XmlElement(name = "APPLY_CONTRACT_HOL_CCY")
        protected String applycontractholccy;
        @XmlElement(name = "APPLY_LOCAL_HOL_CCY")
        protected String applylocalholccy;
        @XmlElement(name = "SCHEDULE_MOVEMENT_MAT_VAL_DT")
        protected String schedulemovementmatvaldt;
        @XmlElement(name = "APPLY_FACILITY_HOL_CCY_MAT")
        protected String applyfacilityholccymat;
        @XmlElement(name = "APPLY_CONTRACT_HOL_CCY_MAT")
        protected String applycontractholccymat;
        @XmlElement(name = "APPLY_LOCAL_HOL_CCY_MAT")
        protected String applylocalholccymat;
        @XmlElement(name = "HOLIDAY_CCY_MAT")
        protected String holidayccymat;
        @XmlElement(name = "MODULE_CODE")
        protected String modulecode;
        @XmlElement(name = "PAYMENT_SCH")
        protected String paymentsch;
        @XmlElement(name = "HOLIDAY_CHK_REV")
        protected String holidaychkrev;
        @XmlElement(name = "IGNORE_HOLIDAYS_REV")
        protected String ignoreholidaysrev;
        @XmlElement(name = "MOVE_ACROSS_MONTH_REV")
        protected String moveacrossmonthrev;
        @XmlElement(name = "CASCADE_SCEDULES_REV")
        protected String cascadescedulesrev;
        @XmlElement(name = "HOLIDAY_CCY_REV")
        protected String holidayccyrev;
        @XmlElement(name = "SCHEDULE_MOVEMENT_REV")
        protected String schedulemovementrev;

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
         * Obtiene el valor de la propiedad holidaycheck.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCHECK() {
            return holidaycheck;
        }

        /**
         * Define el valor de la propiedad holidaycheck.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCHECK(String value) {
            this.holidaycheck = value;
        }

        /**
         * Obtiene el valor de la propiedad holidaycheckmat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCHECKMAT() {
            return holidaycheckmat;
        }

        /**
         * Define el valor de la propiedad holidaycheckmat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCHECKMAT(String value) {
            this.holidaycheckmat = value;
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
         * Obtiene el valor de la propiedad holidayccysch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCYSCH() {
            return holidayccysch;
        }

        /**
         * Define el valor de la propiedad holidayccysch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCYSCH(String value) {
            this.holidayccysch = value;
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
         * Obtiene el valor de la propiedad moveacrossmonthmatvaldt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTHMATVALDT() {
            return moveacrossmonthmatvaldt;
        }

        /**
         * Define el valor de la propiedad moveacrossmonthmatvaldt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTHMATVALDT(String value) {
            this.moveacrossmonthmatvaldt = value;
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
         * Obtiene el valor de la propiedad schedulemovementmatvaldt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENTMATVALDT() {
            return schedulemovementmatvaldt;
        }

        /**
         * Define el valor de la propiedad schedulemovementmatvaldt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENTMATVALDT(String value) {
            this.schedulemovementmatvaldt = value;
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
         * Obtiene el valor de la propiedad holidayccymat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCYMAT() {
            return holidayccymat;
        }

        /**
         * Define el valor de la propiedad holidayccymat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCYMAT(String value) {
            this.holidayccymat = value;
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
         * Obtiene el valor de la propiedad paymentsch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTSCH() {
            return paymentsch;
        }

        /**
         * Define el valor de la propiedad paymentsch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTSCH(String value) {
            this.paymentsch = value;
        }

        /**
         * Obtiene el valor de la propiedad holidaychkrev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCHKREV() {
            return holidaychkrev;
        }

        /**
         * Define el valor de la propiedad holidaychkrev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCHKREV(String value) {
            this.holidaychkrev = value;
        }

        /**
         * Obtiene el valor de la propiedad ignoreholidaysrev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIGNOREHOLIDAYSREV() {
            return ignoreholidaysrev;
        }

        /**
         * Define el valor de la propiedad ignoreholidaysrev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIGNOREHOLIDAYSREV(String value) {
            this.ignoreholidaysrev = value;
        }

        /**
         * Obtiene el valor de la propiedad moveacrossmonthrev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMOVEACROSSMONTHREV() {
            return moveacrossmonthrev;
        }

        /**
         * Define el valor de la propiedad moveacrossmonthrev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMOVEACROSSMONTHREV(String value) {
            this.moveacrossmonthrev = value;
        }

        /**
         * Obtiene el valor de la propiedad cascadescedulesrev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCASCADESCEDULESREV() {
            return cascadescedulesrev;
        }

        /**
         * Define el valor de la propiedad cascadescedulesrev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCASCADESCEDULESREV(String value) {
            this.cascadescedulesrev = value;
        }

        /**
         * Obtiene el valor de la propiedad holidayccyrev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLIDAYCCYREV() {
            return holidayccyrev;
        }

        /**
         * Define el valor de la propiedad holidayccyrev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLIDAYCCYREV(String value) {
            this.holidayccyrev = value;
        }

        /**
         * Obtiene el valor de la propiedad schedulemovementrev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHEDULEMOVEMENTREV() {
            return schedulemovementrev;
        }

        /**
         * Define el valor de la propiedad schedulemovementrev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHEDULEMOVEMENTREV(String value) {
            this.schedulemovementrev = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OVDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OUTSTDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ADVAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "expamt",
        "ovdamt",
        "outstdamt",
        "advamt",
        "compccy",
        "intrt"
    })
    public static class ACCOUNTSTAT {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "EXPAMT")
        protected BigDecimal expamt;
        @XmlElement(name = "OVDAMT")
        protected BigDecimal ovdamt;
        @XmlElement(name = "OUTSTDAMT")
        protected BigDecimal outstdamt;
        @XmlElement(name = "ADVAMT")
        protected BigDecimal advamt;
        @XmlElement(name = "COMPCCY")
        protected String compccy;
        @XmlElement(name = "INTRT")
        protected BigDecimal intrt;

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
         * Obtiene el valor de la propiedad expamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXPAMT() {
            return expamt;
        }

        /**
         * Define el valor de la propiedad expamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXPAMT(BigDecimal value) {
            this.expamt = value;
        }

        /**
         * Obtiene el valor de la propiedad ovdamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVDAMT() {
            return ovdamt;
        }

        /**
         * Define el valor de la propiedad ovdamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVDAMT(BigDecimal value) {
            this.ovdamt = value;
        }

        /**
         * Obtiene el valor de la propiedad outstdamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOUTSTDAMT() {
            return outstdamt;
        }

        /**
         * Define el valor de la propiedad outstdamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOUTSTDAMT(BigDecimal value) {
            this.outstdamt = value;
        }

        /**
         * Obtiene el valor de la propiedad advamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADVAMT() {
            return advamt;
        }

        /**
         * Define el valor de la propiedad advamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADVAMT(BigDecimal value) {
            this.advamt = value;
        }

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
     *         <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHDETAILS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compname",
        "chgccy",
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "crprdacc",
        "settlementseqnum",
        "exponentialflag",
        "chdetails"
    })
    public static class CLCHARGES {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "CHGCCY")
        protected String chgccy;
        @XmlElement(name = "DRPAYMTMODE")
        protected String drpaymtmode;
        @XmlElement(name = "CRPAYMTMODE")
        protected String crpaymtmode;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "DRPRDACC")
        protected String drprdacc;
        @XmlElement(name = "CRPRDACC")
        protected String crprdacc;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "EXPONENTIAL_FLAG")
        protected String exponentialflag;
        @XmlElement(name = "CHDETAILS")
        protected List<QueryClInfoResponse.CLCHARGES.CHDETAILS> chdetails;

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
         * Obtiene el valor de la propiedad chgccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGCCY() {
            return chgccy;
        }

        /**
         * Define el valor de la propiedad chgccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGCCY(String value) {
            this.chgccy = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMTMODE() {
            return drpaymtmode;
        }

        /**
         * Define el valor de la propiedad drpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMTMODE(String value) {
            this.drpaymtmode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMTMODE() {
            return crpaymtmode;
        }

        /**
         * Define el valor de la propiedad crpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMTMODE(String value) {
            this.crpaymtmode = value;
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
         * Obtiene el valor de la propiedad drprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRDACC() {
            return drprdacc;
        }

        /**
         * Define el valor de la propiedad drprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRDACC(String value) {
            this.drprdacc = value;
        }

        /**
         * Obtiene el valor de la propiedad crprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRDACC() {
            return crprdacc;
        }

        /**
         * Define el valor de la propiedad crprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRDACC(String value) {
            this.crprdacc = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigInteger value) {
            this.settlementseqnum = value;
        }

        /**
         * Obtiene el valor de la propiedad exponentialflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPONENTIALFLAG() {
            return exponentialflag;
        }

        /**
         * Define el valor de la propiedad exponentialflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPONENTIALFLAG(String value) {
            this.exponentialflag = value;
        }

        /**
         * Gets the value of the chdetails property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the chdetails property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCHDETAILS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryClInfoResponse.CLCHARGES.CHDETAILS }
         * 
         * 
         * @return
         *     The value of the chdetails property.
         */
        public List<QueryClInfoResponse.CLCHARGES.CHDETAILS> getCHDETAILS() {
            if (chdetails == null) {
                chdetails = new ArrayList<>();
            }
            return this.chdetails;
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
         *         <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "evtcd",
            "compname",
            "chgccy",
            "amtdue",
            "amtsett",
            "duedate",
            "iswaive"
        })
        public static class CHDETAILS {

            @XmlElement(name = "EVTCD")
            protected String evtcd;
            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "CHGCCY")
            protected String chgccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTSETT")
            protected BigDecimal amtsett;
            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "ISWAIVE")
            protected String iswaive;

            /**
             * Obtiene el valor de la propiedad evtcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVTCD() {
                return evtcd;
            }

            /**
             * Define el valor de la propiedad evtcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVTCD(String value) {
                this.evtcd = value;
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
             * Obtiene el valor de la propiedad chgccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHGCCY() {
                return chgccy;
            }

            /**
             * Define el valor de la propiedad chgccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHGCCY(String value) {
                this.chgccy = value;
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
             * Obtiene el valor de la propiedad amtsett.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETT() {
                return amtsett;
            }

            /**
             * Define el valor de la propiedad amtsett.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETT(BigDecimal value) {
                this.amtsett = value;
            }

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
             * Obtiene el valor de la propiedad iswaive.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISWAIVE() {
                return iswaive;
            }

            /**
             * Define el valor de la propiedad iswaive.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISWAIVE(String value) {
                this.iswaive = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FORMULATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRUPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRUPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPACCDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDDAY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPOUNDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EXPECTEDBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "compname",
        "compdesc",
        "comptype",
        "formulatyp",
        "daysmth",
        "daysyear",
        "maincompflag",
        "capitalized",
        "penalbasiscomp",
        "splintflag",
        "splintamt",
        "waiverflag",
        "sttlmtccy",
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "crprdacc",
        "drupldsrc",
        "crupldsrc",
        "settlementseqnum",
        "exponentialflag",
        "compaccdet",
        "compsch",
        "schedule"
    })
    public static class CLCOMPDET {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "COMPDESC")
        protected String compdesc;
        @XmlElement(name = "COMPTYPE")
        protected String comptype;
        @XmlElement(name = "FORMULATYP")
        protected String formulatyp;
        @XmlElement(name = "DAYSMTH")
        protected String daysmth;
        @XmlElement(name = "DAYSYEAR")
        protected String daysyear;
        @XmlElement(name = "MAINCOMPFLAG")
        protected String maincompflag;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "SPLINTFLAG")
        protected String splintflag;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "WAIVERFLAG")
        protected String waiverflag;
        @XmlElement(name = "STTLMTCCY")
        protected String sttlmtccy;
        @XmlElement(name = "DRPAYMTMODE")
        protected String drpaymtmode;
        @XmlElement(name = "CRPAYMTMODE")
        protected String crpaymtmode;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "DRPRDACC")
        protected String drprdacc;
        @XmlElement(name = "CRPRDACC")
        protected String crprdacc;
        @XmlElement(name = "DRUPLDSRC")
        protected String drupldsrc;
        @XmlElement(name = "CRUPLDSRC")
        protected String crupldsrc;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "EXPONENTIAL_FLAG")
        protected String exponentialflag;
        @XmlElement(name = "COMPACCDET")
        protected List<QueryClInfoResponse.CLCOMPDET.COMPACCDET> compaccdet;
        @XmlElement(name = "COMPSCH")
        protected List<QueryClInfoResponse.CLCOMPDET.COMPSCH> compsch;
        @XmlElement(name = "SCHEDULE")
        protected List<QueryClInfoResponse.CLCOMPDET.SCHEDULE> schedule;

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
         * Obtiene el valor de la propiedad compdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPDESC() {
            return compdesc;
        }

        /**
         * Define el valor de la propiedad compdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPDESC(String value) {
            this.compdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad comptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPTYPE() {
            return comptype;
        }

        /**
         * Define el valor de la propiedad comptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPTYPE(String value) {
            this.comptype = value;
        }

        /**
         * Obtiene el valor de la propiedad formulatyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFORMULATYP() {
            return formulatyp;
        }

        /**
         * Define el valor de la propiedad formulatyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFORMULATYP(String value) {
            this.formulatyp = value;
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
         * Obtiene el valor de la propiedad maincompflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMPFLAG() {
            return maincompflag;
        }

        /**
         * Define el valor de la propiedad maincompflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMPFLAG(String value) {
            this.maincompflag = value;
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
         * Obtiene el valor de la propiedad splintflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINTFLAG() {
            return splintflag;
        }

        /**
         * Define el valor de la propiedad splintflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINTFLAG(String value) {
            this.splintflag = value;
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
         * Obtiene el valor de la propiedad waiverflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVERFLAG() {
            return waiverflag;
        }

        /**
         * Define el valor de la propiedad waiverflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVERFLAG(String value) {
            this.waiverflag = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlmtccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMTCCY() {
            return sttlmtccy;
        }

        /**
         * Define el valor de la propiedad sttlmtccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMTCCY(String value) {
            this.sttlmtccy = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMTMODE() {
            return drpaymtmode;
        }

        /**
         * Define el valor de la propiedad drpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMTMODE(String value) {
            this.drpaymtmode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMTMODE() {
            return crpaymtmode;
        }

        /**
         * Define el valor de la propiedad crpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMTMODE(String value) {
            this.crpaymtmode = value;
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
         * Obtiene el valor de la propiedad drprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRDACC() {
            return drprdacc;
        }

        /**
         * Define el valor de la propiedad drprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRDACC(String value) {
            this.drprdacc = value;
        }

        /**
         * Obtiene el valor de la propiedad crprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRDACC() {
            return crprdacc;
        }

        /**
         * Define el valor de la propiedad crprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRDACC(String value) {
            this.crprdacc = value;
        }

        /**
         * Obtiene el valor de la propiedad drupldsrc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRUPLDSRC() {
            return drupldsrc;
        }

        /**
         * Define el valor de la propiedad drupldsrc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRUPLDSRC(String value) {
            this.drupldsrc = value;
        }

        /**
         * Obtiene el valor de la propiedad crupldsrc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRUPLDSRC() {
            return crupldsrc;
        }

        /**
         * Define el valor de la propiedad crupldsrc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRUPLDSRC(String value) {
            this.crupldsrc = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementseqnum.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSETTLEMENTSEQNUM() {
            return settlementseqnum;
        }

        /**
         * Define el valor de la propiedad settlementseqnum.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSETTLEMENTSEQNUM(BigInteger value) {
            this.settlementseqnum = value;
        }

        /**
         * Obtiene el valor de la propiedad exponentialflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPONENTIALFLAG() {
            return exponentialflag;
        }

        /**
         * Define el valor de la propiedad exponentialflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPONENTIALFLAG(String value) {
            this.exponentialflag = value;
        }

        /**
         * Gets the value of the compaccdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compaccdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPACCDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryClInfoResponse.CLCOMPDET.COMPACCDET }
         * 
         * 
         * @return
         *     The value of the compaccdet property.
         */
        public List<QueryClInfoResponse.CLCOMPDET.COMPACCDET> getCOMPACCDET() {
            if (compaccdet == null) {
                compaccdet = new ArrayList<>();
            }
            return this.compaccdet;
        }

        /**
         * Gets the value of the compsch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compsch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPSCH().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryClInfoResponse.CLCOMPDET.COMPSCH }
         * 
         * 
         * @return
         *     The value of the compsch property.
         */
        public List<QueryClInfoResponse.CLCOMPDET.COMPSCH> getCOMPSCH() {
            if (compsch == null) {
                compsch = new ArrayList<>();
            }
            return this.compsch;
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
         *    getSCHEDULE().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryClInfoResponse.CLCOMPDET.SCHEDULE }
         * 
         * 
         * @return
         *     The value of the schedule property.
         */
        public List<QueryClInfoResponse.CLCOMPDET.SCHEDULE> getSCHEDULE() {
            if (schedule == null) {
                schedule = new ArrayList<>();
            }
            return this.schedule;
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
         *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "schduedt",
            "gracedays"
        })
        public static class COMPACCDET {

            @XmlElement(name = "SCHDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schduedt;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;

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
         *         <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDDAY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPOUNDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "schtype",
            "schflag",
            "formula",
            "firstduedt",
            "noofsch",
            "freq",
            "unit",
            "enddt",
            "amount",
            "capitalized",
            "waiverflag",
            "schstdt",
            "duedton",
            "emiamt",
            "compoundday",
            "compoundmon",
            "compoundyr"
        })
        public static class COMPSCH {

            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "FIRSTDUEDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar firstduedt;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "UNIT")
            protected String unit;
            @XmlElement(name = "ENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar enddt;
            @XmlElement(name = "AMOUNT")
            protected BigDecimal amount;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;
            @XmlElement(name = "SCHSTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar schstdt;
            @XmlElement(name = "DUEDTON")
            protected BigDecimal duedton;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "COMPOUNDDAY")
            protected BigDecimal compoundday;
            @XmlElement(name = "COMPOUNDMON")
            protected BigDecimal compoundmon;
            @XmlElement(name = "COMPOUNDYR")
            protected BigDecimal compoundyr;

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
             * Obtiene el valor de la propiedad formula.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULA() {
                return formula;
            }

            /**
             * Define el valor de la propiedad formula.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULA(String value) {
                this.formula = value;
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
             * Obtiene el valor de la propiedad enddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getENDDT() {
                return enddt;
            }

            /**
             * Define el valor de la propiedad enddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setENDDT(XMLGregorianCalendar value) {
                this.enddt = value;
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
             * Obtiene el valor de la propiedad waiverflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLAG() {
                return waiverflag;
            }

            /**
             * Define el valor de la propiedad waiverflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLAG(String value) {
                this.waiverflag = value;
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
             * Obtiene el valor de la propiedad duedton.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDUEDTON() {
                return duedton;
            }

            /**
             * Define el valor de la propiedad duedton.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDUEDTON(BigDecimal value) {
                this.duedton = value;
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
             * Obtiene el valor de la propiedad compoundday.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDDAY() {
                return compoundday;
            }

            /**
             * Define el valor de la propiedad compoundday.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDDAY(BigDecimal value) {
                this.compoundday = value;
            }

            /**
             * Obtiene el valor de la propiedad compoundmon.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDMON() {
                return compoundmon;
            }

            /**
             * Define el valor de la propiedad compoundmon.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDMON(BigDecimal value) {
                this.compoundmon = value;
            }

            /**
             * Obtiene el valor de la propiedad compoundyr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMPOUNDYR() {
                return compoundyr;
            }

            /**
             * Define el valor de la propiedad compoundyr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMPOUNDYR(BigDecimal value) {
                this.compoundyr = value;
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
         *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EXPECTEDBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "amtlcy",
            "amtsett",
            "emiamt",
            "emiamtlcy",
            "accramt",
            "amtreadjusted",
            "iscap",
            "iswaive",
            "gracedays",
            "schstatus",
            "overduedays",
            "expectedbal"
        })
        public static class SCHEDULE {

            @XmlElement(name = "DUEDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTLCY")
            protected BigDecimal amtlcy;
            @XmlElement(name = "AMTSETT")
            protected BigDecimal amtsett;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "EMIAMTLCY")
            protected BigDecimal emiamtlcy;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "AMTREADJUSTED")
            protected BigDecimal amtreadjusted;
            @XmlElement(name = "ISCAP")
            protected String iscap;
            @XmlElement(name = "ISWAIVE")
            protected String iswaive;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "SCHSTATUS")
            protected String schstatus;
            @XmlElement(name = "OVERDUEDAYS")
            protected BigDecimal overduedays;
            @XmlElement(name = "EXPECTEDBAL")
            protected BigDecimal expectedbal;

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
             * Obtiene el valor de la propiedad amtlcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTLCY() {
                return amtlcy;
            }

            /**
             * Define el valor de la propiedad amtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTLCY(BigDecimal value) {
                this.amtlcy = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsett.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETT() {
                return amtsett;
            }

            /**
             * Define el valor de la propiedad amtsett.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETT(BigDecimal value) {
                this.amtsett = value;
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
             * Obtiene el valor de la propiedad emiamtlcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMTLCY() {
                return emiamtlcy;
            }

            /**
             * Define el valor de la propiedad emiamtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMTLCY(BigDecimal value) {
                this.emiamtlcy = value;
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
             * Obtiene el valor de la propiedad amtreadjusted.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJUSTED() {
                return amtreadjusted;
            }

            /**
             * Define el valor de la propiedad amtreadjusted.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJUSTED(BigDecimal value) {
                this.amtreadjusted = value;
            }

            /**
             * Obtiene el valor de la propiedad iscap.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISCAP() {
                return iscap;
            }

            /**
             * Define el valor de la propiedad iscap.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISCAP(String value) {
                this.iscap = value;
            }

            /**
             * Obtiene el valor de la propiedad iswaive.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISWAIVE() {
                return iswaive;
            }

            /**
             * Define el valor de la propiedad iswaive.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISWAIVE(String value) {
                this.iswaive = value;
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
             * Obtiene el valor de la propiedad overduedays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getOVERDUEDAYS() {
                return overduedays;
            }

            /**
             * Define el valor de la propiedad overduedays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setOVERDUEDAYS(BigDecimal value) {
                this.overduedays = value;
            }

            /**
             * Obtiene el valor de la propiedad expectedbal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEXPECTEDBAL() {
                return expectedbal;
            }

            /**
             * Define el valor de la propiedad expectedbal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEXPECTEDBAL(BigDecimal value) {
                this.expectedbal = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALIDTILL" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TAXAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TAXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATECUF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATECUFLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOANAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOANTAXBASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CHGCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "validtill",
        "basisamt",
        "taxamt",
        "taxrate",
        "exchratecuf",
        "exchratecuflcy",
        "evtcd",
        "esn",
        "months",
        "capitalized",
        "amtlcy",
        "amount",
        "loanamt",
        "loantaxbasisamt",
        "chgcomp"
    })
    public static class CLTAXES {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "VALIDTILL")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar validtill;
        @XmlElement(name = "BASISAMT")
        protected BigDecimal basisamt;
        @XmlElement(name = "TAXAMT")
        protected BigDecimal taxamt;
        @XmlElement(name = "TAXRATE")
        protected BigDecimal taxrate;
        @XmlElement(name = "EXCHRATECUF")
        protected BigDecimal exchratecuf;
        @XmlElement(name = "EXCHRATECUFLCY")
        protected BigDecimal exchratecuflcy;
        @XmlElement(name = "EVTCD")
        protected String evtcd;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "MONTHS")
        protected BigDecimal months;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "AMTLCY")
        protected BigDecimal amtlcy;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "LOANAMT")
        protected BigDecimal loanamt;
        @XmlElement(name = "LOANTAXBASISAMT")
        protected BigDecimal loantaxbasisamt;
        @XmlElement(name = "CHGCOMP")
        protected String chgcomp;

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
         * Obtiene el valor de la propiedad validtill.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALIDTILL() {
            return validtill;
        }

        /**
         * Define el valor de la propiedad validtill.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALIDTILL(XMLGregorianCalendar value) {
            this.validtill = value;
        }

        /**
         * Obtiene el valor de la propiedad basisamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBASISAMT() {
            return basisamt;
        }

        /**
         * Define el valor de la propiedad basisamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBASISAMT(BigDecimal value) {
            this.basisamt = value;
        }

        /**
         * Obtiene el valor de la propiedad taxamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXAMT() {
            return taxamt;
        }

        /**
         * Define el valor de la propiedad taxamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXAMT(BigDecimal value) {
            this.taxamt = value;
        }

        /**
         * Obtiene el valor de la propiedad taxrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXRATE() {
            return taxrate;
        }

        /**
         * Define el valor de la propiedad taxrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXRATE(BigDecimal value) {
            this.taxrate = value;
        }

        /**
         * Obtiene el valor de la propiedad exchratecuf.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATECUF() {
            return exchratecuf;
        }

        /**
         * Define el valor de la propiedad exchratecuf.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATECUF(BigDecimal value) {
            this.exchratecuf = value;
        }

        /**
         * Obtiene el valor de la propiedad exchratecuflcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATECUFLCY() {
            return exchratecuflcy;
        }

        /**
         * Define el valor de la propiedad exchratecuflcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATECUFLCY(BigDecimal value) {
            this.exchratecuflcy = value;
        }

        /**
         * Obtiene el valor de la propiedad evtcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVTCD() {
            return evtcd;
        }

        /**
         * Define el valor de la propiedad evtcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVTCD(String value) {
            this.evtcd = value;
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
         * Obtiene el valor de la propiedad months.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMONTHS() {
            return months;
        }

        /**
         * Define el valor de la propiedad months.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMONTHS(BigDecimal value) {
            this.months = value;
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
         * Obtiene el valor de la propiedad amtlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTLCY() {
            return amtlcy;
        }

        /**
         * Define el valor de la propiedad amtlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTLCY(BigDecimal value) {
            this.amtlcy = value;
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
         * Obtiene el valor de la propiedad loanamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANAMT() {
            return loanamt;
        }

        /**
         * Define el valor de la propiedad loanamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANAMT(BigDecimal value) {
            this.loanamt = value;
        }

        /**
         * Obtiene el valor de la propiedad loantaxbasisamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOANTAXBASISAMT() {
            return loantaxbasisamt;
        }

        /**
         * Define el valor de la propiedad loantaxbasisamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOANTAXBASISAMT(BigDecimal value) {
            this.loantaxbasisamt = value;
        }

        /**
         * Obtiene el valor de la propiedad chgcomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGCOMP() {
            return chgcomp;
        }

        /**
         * Define el valor de la propiedad chgcomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGCOMP(String value) {
            this.chgcomp = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPBALBRKUP" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTGLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compname",
        "balance",
        "valdt",
        "lcybal",
        "compbalbrkup"
    })
    public static class COMPBAL {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "BALANCE")
        protected BigDecimal balance;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "LCY_BAL")
        protected BigDecimal lcybal;
        @XmlElement(name = "COMPBALBRKUP")
        protected List<QueryClInfoResponse.COMPBAL.COMPBALBRKUP> compbalbrkup;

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
         * Obtiene el valor de la propiedad balance.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBALANCE() {
            return balance;
        }

        /**
         * Define el valor de la propiedad balance.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBALANCE(BigDecimal value) {
            this.balance = value;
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
         * Obtiene el valor de la propiedad lcybal.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLCYBAL() {
            return lcybal;
        }

        /**
         * Define el valor de la propiedad lcybal.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLCYBAL(BigDecimal value) {
            this.lcybal = value;
        }

        /**
         * Gets the value of the compbalbrkup property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compbalbrkup property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPBALBRKUP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryClInfoResponse.COMPBAL.COMPBALBRKUP }
         * 
         * 
         * @return
         *     The value of the compbalbrkup property.
         */
        public List<QueryClInfoResponse.COMPBAL.COMPBALBRKUP> getCOMPBALBRKUP() {
            if (compbalbrkup == null) {
                compbalbrkup = new ArrayList<>();
            }
            return this.compbalbrkup;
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
         *         <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTGLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "glcode",
            "gltype",
            "balance",
            "lcybal",
            "status",
            "contglcode"
        })
        public static class COMPBALBRKUP {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "GLCODE")
            protected String glcode;
            @XmlElement(name = "GLTYPE")
            protected String gltype;
            @XmlElement(name = "BALANCE")
            protected BigDecimal balance;
            @XmlElement(name = "LCYBAL")
            protected BigDecimal lcybal;
            @XmlElement(name = "STATUS")
            protected String status;
            @XmlElement(name = "CONTGLCODE")
            protected String contglcode;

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
             * Obtiene el valor de la propiedad glcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLCODE() {
                return glcode;
            }

            /**
             * Define el valor de la propiedad glcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLCODE(String value) {
                this.glcode = value;
            }

            /**
             * Obtiene el valor de la propiedad gltype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLTYPE() {
                return gltype;
            }

            /**
             * Define el valor de la propiedad gltype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLTYPE(String value) {
                this.gltype = value;
            }

            /**
             * Obtiene el valor de la propiedad balance.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getBALANCE() {
                return balance;
            }

            /**
             * Define el valor de la propiedad balance.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setBALANCE(BigDecimal value) {
                this.balance = value;
            }

            /**
             * Obtiene el valor de la propiedad lcybal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYBAL() {
                return lcybal;
            }

            /**
             * Define el valor de la propiedad lcybal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYBAL(BigDecimal value) {
                this.lcybal = value;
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
             * Obtiene el valor de la propiedad contglcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTGLCODE() {
                return contglcode;
            }

            /**
             * Define el valor de la propiedad contglcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTGLCODE(String value) {
                this.contglcode = value;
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
     *         <element name="EVTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EVTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "evtno",
        "evtdt",
        "evtcd"
    })
    public static class EVENTS {

        @XmlElement(name = "EVTNO")
        protected BigDecimal evtno;
        @XmlElement(name = "EVTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar evtdt;
        @XmlElement(name = "EVTCD")
        protected String evtcd;

        /**
         * Obtiene el valor de la propiedad evtno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVTNO() {
            return evtno;
        }

        /**
         * Define el valor de la propiedad evtno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVTNO(BigDecimal value) {
            this.evtno = value;
        }

        /**
         * Obtiene el valor de la propiedad evtdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEVTDT() {
            return evtdt;
        }

        /**
         * Define el valor de la propiedad evtdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEVTDT(XMLGregorianCalendar value) {
            this.evtdt = value;
        }

        /**
         * Obtiene el valor de la propiedad evtcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVTCD() {
            return evtcd;
        }

        /**
         * Define el valor de la propiedad evtcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVTCD(String value) {
            this.evtcd = value;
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
     *         <element name="SCHDUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "schduedt",
        "period"
    })
    public static class HOLIDAYPRD {

        @XmlElement(name = "SCHDUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar schduedt;
        @XmlElement(name = "PERIOD")
        protected String period;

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
         * Obtiene el valor de la propiedad period.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPERIOD() {
            return period;
        }

        /**
         * Define el valor de la propiedad period.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPERIOD(String value) {
            this.period = value;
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
     *         <element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSTLSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTAMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAMTSETT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "instlno",
        "instlstatus",
        "paiddt",
        "paidstatus",
        "totamtsett",
        "totamtsettlcy",
        "emiamt"
    })
    public static class INSTLDETS {

        @XmlElement(name = "DUEDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar duedate;
        @XmlElement(name = "INSTLNO")
        protected BigDecimal instlno;
        @XmlElement(name = "INSTLSTATUS")
        protected String instlstatus;
        @XmlElement(name = "PAIDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar paiddt;
        @XmlElement(name = "PAIDSTATUS")
        protected String paidstatus;
        @XmlElement(name = "TOTAMTSETT")
        protected BigDecimal totamtsett;
        @XmlElement(name = "TOTAMTSETT_LCY")
        protected BigDecimal totamtsettlcy;
        @XmlElement(name = "EMIAMT")
        protected BigDecimal emiamt;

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
         * Obtiene el valor de la propiedad instlno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSTLNO() {
            return instlno;
        }

        /**
         * Define el valor de la propiedad instlno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSTLNO(BigDecimal value) {
            this.instlno = value;
        }

        /**
         * Obtiene el valor de la propiedad instlstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTLSTATUS() {
            return instlstatus;
        }

        /**
         * Define el valor de la propiedad instlstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTLSTATUS(String value) {
            this.instlstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad paiddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPAIDDT() {
            return paiddt;
        }

        /**
         * Define el valor de la propiedad paiddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPAIDDT(XMLGregorianCalendar value) {
            this.paiddt = value;
        }

        /**
         * Obtiene el valor de la propiedad paidstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAIDSTATUS() {
            return paidstatus;
        }

        /**
         * Define el valor de la propiedad paidstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAIDSTATUS(String value) {
            this.paidstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad totamtsett.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETT() {
            return totamtsett;
        }

        /**
         * Define el valor de la propiedad totamtsett.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETT(BigDecimal value) {
            this.totamtsett = value;
        }

        /**
         * Obtiene el valor de la propiedad totamtsettlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETTLCY() {
            return totamtsettlcy;
        }

        /**
         * Define el valor de la propiedad totamtsettlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETTLCY(BigDecimal value) {
            this.totamtsettlcy = value;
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
     *         <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "linktype",
        "linkrefno",
        "linkamt",
        "custid",
        "secportion"
    })
    public static class LINKAGES {

        @XmlElement(name = "LINKTYPE")
        protected String linktype;
        @XmlElement(name = "LINKREFNO")
        protected String linkrefno;
        @XmlElement(name = "LINKAMT")
        protected BigDecimal linkamt;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "SECPORTION")
        protected BigDecimal secportion;

        /**
         * Obtiene el valor de la propiedad linktype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKTYPE() {
            return linktype;
        }

        /**
         * Define el valor de la propiedad linktype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKTYPE(String value) {
            this.linktype = value;
        }

        /**
         * Obtiene el valor de la propiedad linkrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKREFNO() {
            return linkrefno;
        }

        /**
         * Define el valor de la propiedad linkrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKREFNO(String value) {
            this.linkrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAMT() {
            return linkamt;
        }

        /**
         * Define el valor de la propiedad linkamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAMT(BigDecimal value) {
            this.linkamt = value;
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
         * Obtiene el valor de la propiedad secportion.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSECPORTION() {
            return secportion;
        }

        /**
         * Define el valor de la propiedad secportion.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSECPORTION(BigDecimal value) {
            this.secportion = value;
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
     *         <element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UNTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "rtflag",
        "poolcd",
        "procflg",
        "refrt",
        "refrttype",
        "calcmeth",
        "ccy",
        "refrtcd",
        "refrtsprd",
        "relacc",
        "relref",
        "misgrp",
        "misgrptxn",
        "mishd",
        "misgrpcomp",
        "txnmis1",
        "txnmis2",
        "txnmis3",
        "txnmis4",
        "txnmis5",
        "txnmis6",
        "txnmis7",
        "txnmis8",
        "txnmis9",
        "txnmis10",
        "untype",
        "compmis1",
        "compmis2",
        "compmis3",
        "compmis4",
        "compmis5",
        "compmis6",
        "compmis7",
        "compmis8",
        "compmis9",
        "compmis10",
        "costcod1",
        "costcod2",
        "costcod3",
        "costcod4",
        "costcod5",
        "cust",
        "fundmis1",
        "fundmis2",
        "fundmis3",
        "fundmis4",
        "fundmis5",
        "fundmis6",
        "fundmis7",
        "fundmis8",
        "fundmis9",
        "fundmis10"
    })
    public static class MISDETAILS {

        @XmlElement(name = "RTFLAG")
        protected String rtflag;
        @XmlElement(name = "POOLCD")
        protected String poolcd;
        @XmlElement(name = "PROCFLG")
        protected String procflg;
        @XmlElement(name = "REFRT")
        protected BigDecimal refrt;
        @XmlElement(name = "REFRTTYPE")
        protected String refrttype;
        @XmlElement(name = "CALCMETH")
        protected String calcmeth;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "REFRTCD")
        protected String refrtcd;
        @XmlElement(name = "REFRTSPRD")
        protected BigDecimal refrtsprd;
        @XmlElement(name = "RELACC")
        protected String relacc;
        @XmlElement(name = "RELREF")
        protected String relref;
        @XmlElement(name = "MISGRP")
        protected String misgrp;
        @XmlElement(name = "MISGRPTXN")
        protected String misgrptxn;
        @XmlElement(name = "MISHD")
        protected String mishd;
        @XmlElement(name = "MISGRPCOMP")
        protected String misgrpcomp;
        @XmlElement(name = "TXNMIS1")
        protected String txnmis1;
        @XmlElement(name = "TXNMIS2")
        protected String txnmis2;
        @XmlElement(name = "TXNMIS3")
        protected String txnmis3;
        @XmlElement(name = "TXNMIS4")
        protected String txnmis4;
        @XmlElement(name = "TXNMIS5")
        protected String txnmis5;
        @XmlElement(name = "TXNMIS6")
        protected String txnmis6;
        @XmlElement(name = "TXNMIS7")
        protected String txnmis7;
        @XmlElement(name = "TXNMIS8")
        protected String txnmis8;
        @XmlElement(name = "TXNMIS9")
        protected String txnmis9;
        @XmlElement(name = "TXNMIS10")
        protected String txnmis10;
        @XmlElement(name = "UNTYPE")
        protected String untype;
        @XmlElement(name = "COMPMIS1")
        protected String compmis1;
        @XmlElement(name = "COMPMIS2")
        protected String compmis2;
        @XmlElement(name = "COMPMIS3")
        protected String compmis3;
        @XmlElement(name = "COMPMIS4")
        protected String compmis4;
        @XmlElement(name = "COMPMIS5")
        protected String compmis5;
        @XmlElement(name = "COMPMIS6")
        protected String compmis6;
        @XmlElement(name = "COMPMIS7")
        protected String compmis7;
        @XmlElement(name = "COMPMIS8")
        protected String compmis8;
        @XmlElement(name = "COMPMIS9")
        protected String compmis9;
        @XmlElement(name = "COMPMIS10")
        protected String compmis10;
        @XmlElement(name = "COSTCOD1")
        protected String costcod1;
        @XmlElement(name = "COSTCOD2")
        protected String costcod2;
        @XmlElement(name = "COSTCOD3")
        protected String costcod3;
        @XmlElement(name = "COSTCOD4")
        protected String costcod4;
        @XmlElement(name = "COSTCOD5")
        protected String costcod5;
        @XmlElement(name = "CUST")
        protected String cust;
        @XmlElement(name = "FUNDMIS1")
        protected String fundmis1;
        @XmlElement(name = "FUNDMIS2")
        protected String fundmis2;
        @XmlElement(name = "FUNDMIS3")
        protected String fundmis3;
        @XmlElement(name = "FUNDMIS4")
        protected String fundmis4;
        @XmlElement(name = "FUNDMIS5")
        protected String fundmis5;
        @XmlElement(name = "FUNDMIS6")
        protected String fundmis6;
        @XmlElement(name = "FUNDMIS7")
        protected String fundmis7;
        @XmlElement(name = "FUNDMIS8")
        protected String fundmis8;
        @XmlElement(name = "FUNDMIS9")
        protected String fundmis9;
        @XmlElement(name = "FUNDMIS10")
        protected String fundmis10;

        /**
         * Obtiene el valor de la propiedad rtflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTFLAG() {
            return rtflag;
        }

        /**
         * Define el valor de la propiedad rtflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTFLAG(String value) {
            this.rtflag = value;
        }

        /**
         * Obtiene el valor de la propiedad poolcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOOLCD() {
            return poolcd;
        }

        /**
         * Define el valor de la propiedad poolcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOOLCD(String value) {
            this.poolcd = value;
        }

        /**
         * Obtiene el valor de la propiedad procflg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROCFLG() {
            return procflg;
        }

        /**
         * Define el valor de la propiedad procflg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROCFLG(String value) {
            this.procflg = value;
        }

        /**
         * Obtiene el valor de la propiedad refrt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREFRT() {
            return refrt;
        }

        /**
         * Define el valor de la propiedad refrt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREFRT(BigDecimal value) {
            this.refrt = value;
        }

        /**
         * Obtiene el valor de la propiedad refrttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFRTTYPE() {
            return refrttype;
        }

        /**
         * Define el valor de la propiedad refrttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFRTTYPE(String value) {
            this.refrttype = value;
        }

        /**
         * Obtiene el valor de la propiedad calcmeth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCMETH() {
            return calcmeth;
        }

        /**
         * Define el valor de la propiedad calcmeth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCMETH(String value) {
            this.calcmeth = value;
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
         * Obtiene el valor de la propiedad refrtcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFRTCD() {
            return refrtcd;
        }

        /**
         * Define el valor de la propiedad refrtcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFRTCD(String value) {
            this.refrtcd = value;
        }

        /**
         * Obtiene el valor de la propiedad refrtsprd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREFRTSPRD() {
            return refrtsprd;
        }

        /**
         * Define el valor de la propiedad refrtsprd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREFRTSPRD(BigDecimal value) {
            this.refrtsprd = value;
        }

        /**
         * Obtiene el valor de la propiedad relacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELACC() {
            return relacc;
        }

        /**
         * Define el valor de la propiedad relacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELACC(String value) {
            this.relacc = value;
        }

        /**
         * Obtiene el valor de la propiedad relref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRELREF() {
            return relref;
        }

        /**
         * Define el valor de la propiedad relref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRELREF(String value) {
            this.relref = value;
        }

        /**
         * Obtiene el valor de la propiedad misgrp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISGRP() {
            return misgrp;
        }

        /**
         * Define el valor de la propiedad misgrp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISGRP(String value) {
            this.misgrp = value;
        }

        /**
         * Obtiene el valor de la propiedad misgrptxn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISGRPTXN() {
            return misgrptxn;
        }

        /**
         * Define el valor de la propiedad misgrptxn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISGRPTXN(String value) {
            this.misgrptxn = value;
        }

        /**
         * Obtiene el valor de la propiedad mishd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISHD() {
            return mishd;
        }

        /**
         * Define el valor de la propiedad mishd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISHD(String value) {
            this.mishd = value;
        }

        /**
         * Obtiene el valor de la propiedad misgrpcomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISGRPCOMP() {
            return misgrpcomp;
        }

        /**
         * Define el valor de la propiedad misgrpcomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISGRPCOMP(String value) {
            this.misgrpcomp = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS1() {
            return txnmis1;
        }

        /**
         * Define el valor de la propiedad txnmis1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS1(String value) {
            this.txnmis1 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS2() {
            return txnmis2;
        }

        /**
         * Define el valor de la propiedad txnmis2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS2(String value) {
            this.txnmis2 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS3() {
            return txnmis3;
        }

        /**
         * Define el valor de la propiedad txnmis3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS3(String value) {
            this.txnmis3 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS4() {
            return txnmis4;
        }

        /**
         * Define el valor de la propiedad txnmis4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS4(String value) {
            this.txnmis4 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS5() {
            return txnmis5;
        }

        /**
         * Define el valor de la propiedad txnmis5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS5(String value) {
            this.txnmis5 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS6() {
            return txnmis6;
        }

        /**
         * Define el valor de la propiedad txnmis6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS6(String value) {
            this.txnmis6 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS7() {
            return txnmis7;
        }

        /**
         * Define el valor de la propiedad txnmis7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS7(String value) {
            this.txnmis7 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS8() {
            return txnmis8;
        }

        /**
         * Define el valor de la propiedad txnmis8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS8(String value) {
            this.txnmis8 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS9() {
            return txnmis9;
        }

        /**
         * Define el valor de la propiedad txnmis9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS9(String value) {
            this.txnmis9 = value;
        }

        /**
         * Obtiene el valor de la propiedad txnmis10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNMIS10() {
            return txnmis10;
        }

        /**
         * Define el valor de la propiedad txnmis10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNMIS10(String value) {
            this.txnmis10 = value;
        }

        /**
         * Obtiene el valor de la propiedad untype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNTYPE() {
            return untype;
        }

        /**
         * Define el valor de la propiedad untype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNTYPE(String value) {
            this.untype = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS1() {
            return compmis1;
        }

        /**
         * Define el valor de la propiedad compmis1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS1(String value) {
            this.compmis1 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS2() {
            return compmis2;
        }

        /**
         * Define el valor de la propiedad compmis2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS2(String value) {
            this.compmis2 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS3() {
            return compmis3;
        }

        /**
         * Define el valor de la propiedad compmis3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS3(String value) {
            this.compmis3 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS4() {
            return compmis4;
        }

        /**
         * Define el valor de la propiedad compmis4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS4(String value) {
            this.compmis4 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS5() {
            return compmis5;
        }

        /**
         * Define el valor de la propiedad compmis5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS5(String value) {
            this.compmis5 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS6() {
            return compmis6;
        }

        /**
         * Define el valor de la propiedad compmis6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS6(String value) {
            this.compmis6 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS7() {
            return compmis7;
        }

        /**
         * Define el valor de la propiedad compmis7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS7(String value) {
            this.compmis7 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS8() {
            return compmis8;
        }

        /**
         * Define el valor de la propiedad compmis8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS8(String value) {
            this.compmis8 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS9() {
            return compmis9;
        }

        /**
         * Define el valor de la propiedad compmis9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS9(String value) {
            this.compmis9 = value;
        }

        /**
         * Obtiene el valor de la propiedad compmis10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPMIS10() {
            return compmis10;
        }

        /**
         * Define el valor de la propiedad compmis10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPMIS10(String value) {
            this.compmis10 = value;
        }

        /**
         * Obtiene el valor de la propiedad costcod1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD1() {
            return costcod1;
        }

        /**
         * Define el valor de la propiedad costcod1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD1(String value) {
            this.costcod1 = value;
        }

        /**
         * Obtiene el valor de la propiedad costcod2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD2() {
            return costcod2;
        }

        /**
         * Define el valor de la propiedad costcod2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD2(String value) {
            this.costcod2 = value;
        }

        /**
         * Obtiene el valor de la propiedad costcod3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD3() {
            return costcod3;
        }

        /**
         * Define el valor de la propiedad costcod3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD3(String value) {
            this.costcod3 = value;
        }

        /**
         * Obtiene el valor de la propiedad costcod4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD4() {
            return costcod4;
        }

        /**
         * Define el valor de la propiedad costcod4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD4(String value) {
            this.costcod4 = value;
        }

        /**
         * Obtiene el valor de la propiedad costcod5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOSTCOD5() {
            return costcod5;
        }

        /**
         * Define el valor de la propiedad costcod5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOSTCOD5(String value) {
            this.costcod5 = value;
        }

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
         * Obtiene el valor de la propiedad fundmis1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS1() {
            return fundmis1;
        }

        /**
         * Define el valor de la propiedad fundmis1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS1(String value) {
            this.fundmis1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS2() {
            return fundmis2;
        }

        /**
         * Define el valor de la propiedad fundmis2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS2(String value) {
            this.fundmis2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS3() {
            return fundmis3;
        }

        /**
         * Define el valor de la propiedad fundmis3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS3(String value) {
            this.fundmis3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS4() {
            return fundmis4;
        }

        /**
         * Define el valor de la propiedad fundmis4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS4(String value) {
            this.fundmis4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS5() {
            return fundmis5;
        }

        /**
         * Define el valor de la propiedad fundmis5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS5(String value) {
            this.fundmis5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS6() {
            return fundmis6;
        }

        /**
         * Define el valor de la propiedad fundmis6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS6(String value) {
            this.fundmis6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS7() {
            return fundmis7;
        }

        /**
         * Define el valor de la propiedad fundmis7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS7(String value) {
            this.fundmis7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS8() {
            return fundmis8;
        }

        /**
         * Define el valor de la propiedad fundmis8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS8(String value) {
            this.fundmis8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS9() {
            return fundmis9;
        }

        /**
         * Define el valor de la propiedad fundmis9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS9(String value) {
            this.fundmis9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fundmis10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFUNDMIS10() {
            return fundmis10;
        }

        /**
         * Define el valor de la propiedad fundmis10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFUNDMIS10(String value) {
            this.fundmis10 = value;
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
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "custid",
        "custname",
        "resp",
        "liabpercnt",
        "liabamt",
        "effdt"
    })
    public static class OTHAPPLCNT {

        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "RESP")
        protected String resp;
        @XmlElement(name = "LIABPERCNT")
        protected BigDecimal liabpercnt;
        @XmlElement(name = "LIABAMT")
        protected BigDecimal liabamt;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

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
         * Obtiene el valor de la propiedad resp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRESP() {
            return resp;
        }

        /**
         * Define el valor de la propiedad resp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRESP(String value) {
            this.resp = value;
        }

        /**
         * Obtiene el valor de la propiedad liabpercnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABPERCNT() {
            return liabpercnt;
        }

        /**
         * Define el valor de la propiedad liabpercnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABPERCNT(BigDecimal value) {
            this.liabpercnt = value;
        }

        /**
         * Obtiene el valor de la propiedad liabamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABAMT() {
            return liabamt;
        }

        /**
         * Define el valor de la propiedad liabamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABAMT(BigDecimal value) {
            this.liabamt = value;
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
     *         <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "prtyp",
        "prid",
        "benefcif",
        "priority"
    })
    public static class PROMOTIONS {

        @XmlElement(name = "PRTYP")
        protected String prtyp;
        @XmlElement(name = "PRID")
        protected String prid;
        @XmlElement(name = "BENEFCIF")
        protected String benefcif;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;

        /**
         * Obtiene el valor de la propiedad prtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYP() {
            return prtyp;
        }

        /**
         * Define el valor de la propiedad prtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYP(String value) {
            this.prtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad prid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRID() {
            return prid;
        }

        /**
         * Define el valor de la propiedad prid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRID(String value) {
            this.prid = value;
        }

        /**
         * Obtiene el valor de la propiedad benefcif.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENEFCIF() {
            return benefcif;
        }

        /**
         * Define el valor de la propiedad benefcif.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENEFCIF(String value) {
            this.benefcif = value;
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
     *         <element name="AMOUNTS_OF_OLD_CREDITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INITIAL_DAYS" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="VALIDITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MONTHS_CHARGED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CUMULATIVE_TAX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TAXAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "amountsofoldcredits",
        "initialdays",
        "validitydate",
        "monthscharged",
        "cumulativetaxrate",
        "taxamt",
        "lcyamt"
    })
    public static class Refinance {

        @XmlElement(name = "AMOUNTS_OF_OLD_CREDITS")
        protected BigDecimal amountsofoldcredits;
        @XmlElement(name = "INITIAL_DAYS")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar initialdays;
        @XmlElement(name = "VALIDITY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar validitydate;
        @XmlElement(name = "MONTHS_CHARGED")
        protected BigDecimal monthscharged;
        @XmlElement(name = "CUMULATIVE_TAX_RATE")
        protected BigDecimal cumulativetaxrate;
        @XmlElement(name = "TAXAMT")
        protected BigDecimal taxamt;
        @XmlElement(name = "LCYAMT")
        protected BigDecimal lcyamt;

        /**
         * Obtiene el valor de la propiedad amountsofoldcredits.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNTSOFOLDCREDITS() {
            return amountsofoldcredits;
        }

        /**
         * Define el valor de la propiedad amountsofoldcredits.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNTSOFOLDCREDITS(BigDecimal value) {
            this.amountsofoldcredits = value;
        }

        /**
         * Obtiene el valor de la propiedad initialdays.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINITIALDAYS() {
            return initialdays;
        }

        /**
         * Define el valor de la propiedad initialdays.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINITIALDAYS(XMLGregorianCalendar value) {
            this.initialdays = value;
        }

        /**
         * Obtiene el valor de la propiedad validitydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALIDITYDATE() {
            return validitydate;
        }

        /**
         * Define el valor de la propiedad validitydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALIDITYDATE(XMLGregorianCalendar value) {
            this.validitydate = value;
        }

        /**
         * Obtiene el valor de la propiedad monthscharged.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMONTHSCHARGED() {
            return monthscharged;
        }

        /**
         * Define el valor de la propiedad monthscharged.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMONTHSCHARGED(BigDecimal value) {
            this.monthscharged = value;
        }

        /**
         * Obtiene el valor de la propiedad cumulativetaxrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCUMULATIVETAXRATE() {
            return cumulativetaxrate;
        }

        /**
         * Define el valor de la propiedad cumulativetaxrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCUMULATIVETAXRATE(BigDecimal value) {
            this.cumulativetaxrate = value;
        }

        /**
         * Obtiene el valor de la propiedad taxamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXAMT() {
            return taxamt;
        }

        /**
         * Define el valor de la propiedad taxamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXAMT(BigDecimal value) {
            this.taxamt = value;
        }

        /**
         * Obtiene el valor de la propiedad lcyamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLCYAMT() {
            return lcyamt;
        }

        /**
         * Define el valor de la propiedad lcyamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLCYAMT(BigDecimal value) {
            this.lcyamt = value;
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
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "remark10",
        "esn"
    })
    public static class REMARK {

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
        @XmlElement(name = "ESN")
        protected BigDecimal esn;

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
        "compname"
    })
    public static class ROLLCOMP {

        @XmlElement(name = "COMPNAME")
        protected String compname;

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
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSION_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TAG_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY_RESTRICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHANGE_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHANGE_RATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_INFO_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NETTING_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EX_RATE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ERI_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ERI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_CODE_PREFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEND_MESG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MIN_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INTERPAY_GENERATED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLEARING_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GENERATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="IBAN_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYABLE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRINTED_STATIONARY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS_TYPE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS_TYPE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS_TYPE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS_TYPE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS_TYPE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS_TYPE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NETTING_ACROSS_MODULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NETTING_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVER_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_PROD_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_STATION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_CPTY_AC_PREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_PARTY_BIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_PARTY_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REQD_103" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REQD_103P" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AGREEMENT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POST_ACCOUNTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="XREF_PC_CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_PARTY_CLG_NTWK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUST_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXTERNAL_EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPREAD_DEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BANKING_PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DSBR_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="NET_DEBITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAIN_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVER_MSG_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "eventseqno",
        "amounttag",
        "versionflag",
        "tagccy",
        "accbranch",
        "account",
        "accccy",
        "ccyrestriction",
        "exrate",
        "valuedate",
        "settlementamt",
        "payreceive",
        "paymentby",
        "transfertype",
        "instrumenttype",
        "instrumentno",
        "changeac",
        "changerate",
        "partyinfoallowed",
        "coverrequired",
        "nettingindicator",
        "chargesdetails",
        "ourcorrespondent",
        "receiver",
        "intreiminst1",
        "intreiminst2",
        "intreiminst3",
        "intreiminst4",
        "rcvrcorresp1",
        "rcvrcorresp2",
        "rcvrcorresp3",
        "rcvrcorresp4",
        "intermediary1",
        "intermediary2",
        "intermediary3",
        "intermediary4",
        "accwithinstn1",
        "accwithinstn2",
        "accwithinstn3",
        "accwithinstn4",
        "paymentdetails1",
        "paymentdetails2",
        "paymentdetails3",
        "paymentdetails4",
        "sndrtorcvrinfo1",
        "sndrtorcvrinfo2",
        "sndrtorcvrinfo3",
        "sndrtorcvrinfo4",
        "sndrtorcvrinfo5",
        "sndrtorcvrinfo6",
        "orderinginstitution1",
        "orderinginstitution2",
        "orderinginstitution3",
        "orderinginstitution4",
        "orderingcustomer1",
        "orderingcustomer2",
        "orderingcustomer3",
        "orderingcustomer4",
        "benefinstitution1",
        "benefinstitution2",
        "benefinstitution3",
        "benefinstitution4",
        "ultbeneficiary1",
        "ultbeneficiary2",
        "ultbeneficiary3",
        "ultbeneficiary4",
        "exrateflag",
        "ericcy",
        "eriamount",
        "ratecodepreferred",
        "accwithinstn5",
        "benefinstitution5",
        "intermediary5",
        "intreiminst5",
        "orderingcustomer5",
        "orderinginstitution5",
        "rcvrcorresp5",
        "ultbeneficiary5",
        "sendmesg",
        "mineventseqno",
        "interpaygenerated",
        "benefinst1FORCOVER",
        "benefinst2FORCOVER",
        "benefinst3FORCOVER",
        "benefinst4FORCOVER",
        "benefinst5FORCOVER",
        "clearingnetwork",
        "generationdate",
        "ibanacno",
        "issuingbank",
        "payablebranch",
        "printedstationaryno",
        "routingno",
        "otherdetailstype1",
        "otherdetailstype2",
        "otherdetailstype3",
        "otherdetailstype4",
        "otherdetailstype5",
        "otherdetailstype6",
        "status",
        "otherdetails1",
        "otherdetails2",
        "otherdetails3",
        "otherdetails4",
        "otherdetails5",
        "otherdetails6",
        "nettingacrossmodules",
        "nettingreferenceno",
        "coverby",
        "extprodcategory",
        "extstationid",
        "extsource",
        "extcptyacprefix",
        "extpartybic",
        "extpartyaccount",
        "extpartyname",
        "reqd103",
        "reqd103P",
        "agreementid",
        "postaccounting",
        "xrefpccontractrefno",
        "extpartyclgntwk",
        "custspread",
        "externalexrate",
        "spreaddefn",
        "rtgspayment",
        "bankingpriority",
        "rtgsnetwork",
        "dsbrduedate",
        "splitseqno",
        "netdebits",
        "mainmsgref",
        "covermsgref"
    })
    public static class SETTLDETAILS {

        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "AMOUNT_TAG")
        protected String amounttag;
        @XmlElement(name = "VERSION_FLAG")
        protected String versionflag;
        @XmlElement(name = "TAG_CCY")
        protected String tagccy;
        @XmlElement(name = "ACC_BRANCH")
        protected String accbranch;
        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "ACC_CCY")
        protected String accccy;
        @XmlElement(name = "CCY_RESTRICTION")
        protected String ccyrestriction;
        @XmlElement(name = "EX_RATE")
        protected BigDecimal exrate;
        @XmlElement(name = "VALUE_DATE")
        protected String valuedate;
        @XmlElement(name = "SETTLEMENT_AMT")
        protected BigDecimal settlementamt;
        @XmlElement(name = "PAY_RECEIVE")
        protected String payreceive;
        @XmlElement(name = "PAYMENT_BY")
        protected String paymentby;
        @XmlElement(name = "TRANSFER_TYPE")
        protected String transfertype;
        @XmlElement(name = "INSTRUMENT_TYPE")
        protected String instrumenttype;
        @XmlElement(name = "INSTRUMENT_NO")
        protected String instrumentno;
        @XmlElement(name = "CHANGE_AC")
        protected String changeac;
        @XmlElement(name = "CHANGE_RATE")
        protected String changerate;
        @XmlElement(name = "PARTY_INFO_ALLOWED")
        protected String partyinfoallowed;
        @XmlElement(name = "COVER_REQUIRED")
        protected String coverrequired;
        @XmlElement(name = "NETTING_INDICATOR")
        protected String nettingindicator;
        @XmlElement(name = "CHARGES_DETAILS")
        protected String chargesdetails;
        @XmlElement(name = "OUR_CORRESPONDENT")
        protected String ourcorrespondent;
        @XmlElement(name = "RECEIVER")
        protected String receiver;
        @XmlElement(name = "INT_REIM_INST1")
        protected String intreiminst1;
        @XmlElement(name = "INT_REIM_INST2")
        protected String intreiminst2;
        @XmlElement(name = "INT_REIM_INST3")
        protected String intreiminst3;
        @XmlElement(name = "INT_REIM_INST4")
        protected String intreiminst4;
        @XmlElement(name = "RCVR_CORRESP1")
        protected String rcvrcorresp1;
        @XmlElement(name = "RCVR_CORRESP2")
        protected String rcvrcorresp2;
        @XmlElement(name = "RCVR_CORRESP3")
        protected String rcvrcorresp3;
        @XmlElement(name = "RCVR_CORRESP4")
        protected String rcvrcorresp4;
        @XmlElement(name = "INTERMEDIARY1")
        protected String intermediary1;
        @XmlElement(name = "INTERMEDIARY2")
        protected String intermediary2;
        @XmlElement(name = "INTERMEDIARY3")
        protected String intermediary3;
        @XmlElement(name = "INTERMEDIARY4")
        protected String intermediary4;
        @XmlElement(name = "ACC_WITH_INSTN1")
        protected String accwithinstn1;
        @XmlElement(name = "ACC_WITH_INSTN2")
        protected String accwithinstn2;
        @XmlElement(name = "ACC_WITH_INSTN3")
        protected String accwithinstn3;
        @XmlElement(name = "ACC_WITH_INSTN4")
        protected String accwithinstn4;
        @XmlElement(name = "PAYMENT_DETAILS1")
        protected String paymentdetails1;
        @XmlElement(name = "PAYMENT_DETAILS2")
        protected String paymentdetails2;
        @XmlElement(name = "PAYMENT_DETAILS3")
        protected String paymentdetails3;
        @XmlElement(name = "PAYMENT_DETAILS4")
        protected String paymentdetails4;
        @XmlElement(name = "SNDR_TO_RCVR_INFO1")
        protected String sndrtorcvrinfo1;
        @XmlElement(name = "SNDR_TO_RCVR_INFO2")
        protected String sndrtorcvrinfo2;
        @XmlElement(name = "SNDR_TO_RCVR_INFO3")
        protected String sndrtorcvrinfo3;
        @XmlElement(name = "SNDR_TO_RCVR_INFO4")
        protected String sndrtorcvrinfo4;
        @XmlElement(name = "SNDR_TO_RCVR_INFO5")
        protected String sndrtorcvrinfo5;
        @XmlElement(name = "SNDR_TO_RCVR_INFO6")
        protected String sndrtorcvrinfo6;
        @XmlElement(name = "ORDERING_INSTITUTION1")
        protected String orderinginstitution1;
        @XmlElement(name = "ORDERING_INSTITUTION2")
        protected String orderinginstitution2;
        @XmlElement(name = "ORDERING_INSTITUTION3")
        protected String orderinginstitution3;
        @XmlElement(name = "ORDERING_INSTITUTION4")
        protected String orderinginstitution4;
        @XmlElement(name = "ORDERING_CUSTOMER1")
        protected String orderingcustomer1;
        @XmlElement(name = "ORDERING_CUSTOMER2")
        protected String orderingcustomer2;
        @XmlElement(name = "ORDERING_CUSTOMER3")
        protected String orderingcustomer3;
        @XmlElement(name = "ORDERING_CUSTOMER4")
        protected String orderingcustomer4;
        @XmlElement(name = "BENEF_INSTITUTION1")
        protected String benefinstitution1;
        @XmlElement(name = "BENEF_INSTITUTION2")
        protected String benefinstitution2;
        @XmlElement(name = "BENEF_INSTITUTION3")
        protected String benefinstitution3;
        @XmlElement(name = "BENEF_INSTITUTION4")
        protected String benefinstitution4;
        @XmlElement(name = "ULT_BENEFICIARY1")
        protected String ultbeneficiary1;
        @XmlElement(name = "ULT_BENEFICIARY2")
        protected String ultbeneficiary2;
        @XmlElement(name = "ULT_BENEFICIARY3")
        protected String ultbeneficiary3;
        @XmlElement(name = "ULT_BENEFICIARY4")
        protected String ultbeneficiary4;
        @XmlElement(name = "EX_RATE_FLAG")
        protected String exrateflag;
        @XmlElement(name = "ERI_CCY")
        protected String ericcy;
        @XmlElement(name = "ERI_AMOUNT")
        protected BigDecimal eriamount;
        @XmlElement(name = "RATE_CODE_PREFERRED")
        protected String ratecodepreferred;
        @XmlElement(name = "ACC_WITH_INSTN5")
        protected String accwithinstn5;
        @XmlElement(name = "BENEF_INSTITUTION5")
        protected String benefinstitution5;
        @XmlElement(name = "INTERMEDIARY5")
        protected String intermediary5;
        @XmlElement(name = "INT_REIM_INST5")
        protected String intreiminst5;
        @XmlElement(name = "ORDERING_CUSTOMER5")
        protected String orderingcustomer5;
        @XmlElement(name = "ORDERING_INSTITUTION5")
        protected String orderinginstitution5;
        @XmlElement(name = "RCVR_CORRESP5")
        protected String rcvrcorresp5;
        @XmlElement(name = "ULT_BENEFICIARY5")
        protected String ultbeneficiary5;
        @XmlElement(name = "SEND_MESG")
        protected String sendmesg;
        @XmlElement(name = "MIN_EVENT_SEQ_NO")
        protected BigDecimal mineventseqno;
        @XmlElement(name = "INTERPAY_GENERATED")
        protected String interpaygenerated;
        @XmlElement(name = "BENEF_INST1_FOR_COVER")
        protected String benefinst1FORCOVER;
        @XmlElement(name = "BENEF_INST2_FOR_COVER")
        protected String benefinst2FORCOVER;
        @XmlElement(name = "BENEF_INST3_FOR_COVER")
        protected String benefinst3FORCOVER;
        @XmlElement(name = "BENEF_INST4_FOR_COVER")
        protected String benefinst4FORCOVER;
        @XmlElement(name = "BENEF_INST5_FOR_COVER")
        protected String benefinst5FORCOVER;
        @XmlElement(name = "CLEARING_NETWORK")
        protected String clearingnetwork;
        @XmlElement(name = "GENERATION_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar generationdate;
        @XmlElement(name = "IBAN_AC_NO")
        protected String ibanacno;
        @XmlElement(name = "ISSUING_BANK")
        protected String issuingbank;
        @XmlElement(name = "PAYABLE_BRANCH")
        protected String payablebranch;
        @XmlElement(name = "PRINTED_STATIONARY_NO")
        protected String printedstationaryno;
        @XmlElement(name = "ROUTING_NO")
        protected String routingno;
        @XmlElement(name = "OTHER_DETAILS_TYPE1")
        protected String otherdetailstype1;
        @XmlElement(name = "OTHER_DETAILS_TYPE2")
        protected String otherdetailstype2;
        @XmlElement(name = "OTHER_DETAILS_TYPE3")
        protected String otherdetailstype3;
        @XmlElement(name = "OTHER_DETAILS_TYPE4")
        protected String otherdetailstype4;
        @XmlElement(name = "OTHER_DETAILS_TYPE5")
        protected String otherdetailstype5;
        @XmlElement(name = "OTHER_DETAILS_TYPE6")
        protected String otherdetailstype6;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "OTHER_DETAILS1")
        protected String otherdetails1;
        @XmlElement(name = "OTHER_DETAILS2")
        protected String otherdetails2;
        @XmlElement(name = "OTHER_DETAILS3")
        protected String otherdetails3;
        @XmlElement(name = "OTHER_DETAILS4")
        protected String otherdetails4;
        @XmlElement(name = "OTHER_DETAILS5")
        protected String otherdetails5;
        @XmlElement(name = "OTHER_DETAILS6")
        protected String otherdetails6;
        @XmlElement(name = "NETTING_ACROSS_MODULES")
        protected String nettingacrossmodules;
        @XmlElement(name = "NETTING_REFERENCE_NO")
        protected String nettingreferenceno;
        @XmlElement(name = "COVER_BY")
        protected String coverby;
        @XmlElement(name = "EXT_PROD_CATEGORY")
        protected String extprodcategory;
        @XmlElement(name = "EXT_STATION_ID")
        protected String extstationid;
        @XmlElement(name = "EXT_SOURCE")
        protected String extsource;
        @XmlElement(name = "EXT_CPTY_AC_PREFIX")
        protected String extcptyacprefix;
        @XmlElement(name = "EXT_PARTY_BIC")
        protected String extpartybic;
        @XmlElement(name = "EXT_PARTY_ACCOUNT")
        protected String extpartyaccount;
        @XmlElement(name = "EXT_PARTY_NAME")
        protected String extpartyname;
        @XmlElement(name = "REQD_103")
        protected String reqd103;
        @XmlElement(name = "REQD_103P")
        protected String reqd103P;
        @XmlElement(name = "AGREEMENT_ID")
        protected String agreementid;
        @XmlElement(name = "POST_ACCOUNTING")
        protected String postaccounting;
        @XmlElement(name = "XREF_PC_CONTRACT_REF_NO")
        protected String xrefpccontractrefno;
        @XmlElement(name = "EXT_PARTY_CLG_NTWK")
        protected String extpartyclgntwk;
        @XmlElement(name = "CUST_SPREAD")
        protected BigDecimal custspread;
        @XmlElement(name = "EXTERNAL_EX_RATE")
        protected BigDecimal externalexrate;
        @XmlElement(name = "SPREAD_DEFN")
        protected String spreaddefn;
        @XmlElement(name = "RTGS_PAYMENT")
        protected String rtgspayment;
        @XmlElement(name = "BANKING_PRIORITY")
        protected String bankingpriority;
        @XmlElement(name = "RTGS_NETWORK")
        protected String rtgsnetwork;
        @XmlElement(name = "DSBR_DUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar dsbrduedate;
        @XmlElement(name = "SPLIT_SEQ_NO", required = true)
        protected BigInteger splitseqno;
        @XmlElement(name = "NET_DEBITS")
        protected String netdebits;
        @XmlElement(name = "MAIN_MSG_REF")
        protected String mainmsgref;
        @XmlElement(name = "COVER_MSG_REF")
        protected String covermsgref;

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
         * Obtiene el valor de la propiedad versionflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERSIONFLAG() {
            return versionflag;
        }

        /**
         * Define el valor de la propiedad versionflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERSIONFLAG(String value) {
            this.versionflag = value;
        }

        /**
         * Obtiene el valor de la propiedad tagccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTAGCCY() {
            return tagccy;
        }

        /**
         * Define el valor de la propiedad tagccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTAGCCY(String value) {
            this.tagccy = value;
        }

        /**
         * Obtiene el valor de la propiedad accbranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCBRANCH() {
            return accbranch;
        }

        /**
         * Define el valor de la propiedad accbranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCBRANCH(String value) {
            this.accbranch = value;
        }

        /**
         * Obtiene el valor de la propiedad account.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNT() {
            return account;
        }

        /**
         * Define el valor de la propiedad account.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNT(String value) {
            this.account = value;
        }

        /**
         * Obtiene el valor de la propiedad accccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCCY() {
            return accccy;
        }

        /**
         * Define el valor de la propiedad accccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCCY(String value) {
            this.accccy = value;
        }

        /**
         * Obtiene el valor de la propiedad ccyrestriction.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYRESTRICTION() {
            return ccyrestriction;
        }

        /**
         * Define el valor de la propiedad ccyrestriction.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYRESTRICTION(String value) {
            this.ccyrestriction = value;
        }

        /**
         * Obtiene el valor de la propiedad exrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXRATE() {
            return exrate;
        }

        /**
         * Define el valor de la propiedad exrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXRATE(BigDecimal value) {
            this.exrate = value;
        }

        /**
         * Obtiene el valor de la propiedad valuedate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALUEDATE() {
            return valuedate;
        }

        /**
         * Define el valor de la propiedad valuedate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALUEDATE(String value) {
            this.valuedate = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSETTLEMENTAMT() {
            return settlementamt;
        }

        /**
         * Define el valor de la propiedad settlementamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSETTLEMENTAMT(BigDecimal value) {
            this.settlementamt = value;
        }

        /**
         * Obtiene el valor de la propiedad payreceive.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYRECEIVE() {
            return payreceive;
        }

        /**
         * Define el valor de la propiedad payreceive.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYRECEIVE(String value) {
            this.payreceive = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentby.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMENTBY() {
            return paymentby;
        }

        /**
         * Define el valor de la propiedad paymentby.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMENTBY(String value) {
            this.paymentby = value;
        }

        /**
         * Obtiene el valor de la propiedad transfertype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERTYPE() {
            return transfertype;
        }

        /**
         * Define el valor de la propiedad transfertype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERTYPE(String value) {
            this.transfertype = value;
        }

        /**
         * Obtiene el valor de la propiedad instrumenttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUMENTTYPE() {
            return instrumenttype;
        }

        /**
         * Define el valor de la propiedad instrumenttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUMENTTYPE(String value) {
            this.instrumenttype = value;
        }

        /**
         * Obtiene el valor de la propiedad instrumentno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUMENTNO() {
            return instrumentno;
        }

        /**
         * Define el valor de la propiedad instrumentno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUMENTNO(String value) {
            this.instrumentno = value;
        }

        /**
         * Obtiene el valor de la propiedad changeac.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHANGEAC() {
            return changeac;
        }

        /**
         * Define el valor de la propiedad changeac.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHANGEAC(String value) {
            this.changeac = value;
        }

        /**
         * Obtiene el valor de la propiedad changerate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHANGERATE() {
            return changerate;
        }

        /**
         * Define el valor de la propiedad changerate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHANGERATE(String value) {
            this.changerate = value;
        }

        /**
         * Obtiene el valor de la propiedad partyinfoallowed.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYINFOALLOWED() {
            return partyinfoallowed;
        }

        /**
         * Define el valor de la propiedad partyinfoallowed.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYINFOALLOWED(String value) {
            this.partyinfoallowed = value;
        }

        /**
         * Obtiene el valor de la propiedad coverrequired.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERREQUIRED() {
            return coverrequired;
        }

        /**
         * Define el valor de la propiedad coverrequired.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERREQUIRED(String value) {
            this.coverrequired = value;
        }

        /**
         * Obtiene el valor de la propiedad nettingindicator.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETTINGINDICATOR() {
            return nettingindicator;
        }

        /**
         * Define el valor de la propiedad nettingindicator.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETTINGINDICATOR(String value) {
            this.nettingindicator = value;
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
         * Obtiene el valor de la propiedad ourcorrespondent.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOURCORRESPONDENT() {
            return ourcorrespondent;
        }

        /**
         * Define el valor de la propiedad ourcorrespondent.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOURCORRESPONDENT(String value) {
            this.ourcorrespondent = value;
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
         * Obtiene el valor de la propiedad exrateflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXRATEFLAG() {
            return exrateflag;
        }

        /**
         * Define el valor de la propiedad exrateflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXRATEFLAG(String value) {
            this.exrateflag = value;
        }

        /**
         * Obtiene el valor de la propiedad ericcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getERICCY() {
            return ericcy;
        }

        /**
         * Define el valor de la propiedad ericcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setERICCY(String value) {
            this.ericcy = value;
        }

        /**
         * Obtiene el valor de la propiedad eriamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getERIAMOUNT() {
            return eriamount;
        }

        /**
         * Define el valor de la propiedad eriamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setERIAMOUNT(BigDecimal value) {
            this.eriamount = value;
        }

        /**
         * Obtiene el valor de la propiedad ratecodepreferred.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODEPREFERRED() {
            return ratecodepreferred;
        }

        /**
         * Define el valor de la propiedad ratecodepreferred.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODEPREFERRED(String value) {
            this.ratecodepreferred = value;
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
         * Obtiene el valor de la propiedad sendmesg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSENDMESG() {
            return sendmesg;
        }

        /**
         * Define el valor de la propiedad sendmesg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSENDMESG(String value) {
            this.sendmesg = value;
        }

        /**
         * Obtiene el valor de la propiedad mineventseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINEVENTSEQNO() {
            return mineventseqno;
        }

        /**
         * Define el valor de la propiedad mineventseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINEVENTSEQNO(BigDecimal value) {
            this.mineventseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad interpaygenerated.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERPAYGENERATED() {
            return interpaygenerated;
        }

        /**
         * Define el valor de la propiedad interpaygenerated.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERPAYGENERATED(String value) {
            this.interpaygenerated = value;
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
         * Obtiene el valor de la propiedad clearingnetwork.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLEARINGNETWORK() {
            return clearingnetwork;
        }

        /**
         * Define el valor de la propiedad clearingnetwork.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLEARINGNETWORK(String value) {
            this.clearingnetwork = value;
        }

        /**
         * Obtiene el valor de la propiedad generationdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getGENERATIONDATE() {
            return generationdate;
        }

        /**
         * Define el valor de la propiedad generationdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setGENERATIONDATE(XMLGregorianCalendar value) {
            this.generationdate = value;
        }

        /**
         * Obtiene el valor de la propiedad ibanacno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIBANACNO() {
            return ibanacno;
        }

        /**
         * Define el valor de la propiedad ibanacno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIBANACNO(String value) {
            this.ibanacno = value;
        }

        /**
         * Obtiene el valor de la propiedad issuingbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSUINGBANK() {
            return issuingbank;
        }

        /**
         * Define el valor de la propiedad issuingbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSUINGBANK(String value) {
            this.issuingbank = value;
        }

        /**
         * Obtiene el valor de la propiedad payablebranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYABLEBRANCH() {
            return payablebranch;
        }

        /**
         * Define el valor de la propiedad payablebranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYABLEBRANCH(String value) {
            this.payablebranch = value;
        }

        /**
         * Obtiene el valor de la propiedad printedstationaryno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRINTEDSTATIONARYNO() {
            return printedstationaryno;
        }

        /**
         * Define el valor de la propiedad printedstationaryno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRINTEDSTATIONARYNO(String value) {
            this.printedstationaryno = value;
        }

        /**
         * Obtiene el valor de la propiedad routingno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGNO() {
            return routingno;
        }

        /**
         * Define el valor de la propiedad routingno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGNO(String value) {
            this.routingno = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetailstype1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE1() {
            return otherdetailstype1;
        }

        /**
         * Define el valor de la propiedad otherdetailstype1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE1(String value) {
            this.otherdetailstype1 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetailstype2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE2() {
            return otherdetailstype2;
        }

        /**
         * Define el valor de la propiedad otherdetailstype2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE2(String value) {
            this.otherdetailstype2 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetailstype3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE3() {
            return otherdetailstype3;
        }

        /**
         * Define el valor de la propiedad otherdetailstype3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE3(String value) {
            this.otherdetailstype3 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetailstype4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE4() {
            return otherdetailstype4;
        }

        /**
         * Define el valor de la propiedad otherdetailstype4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE4(String value) {
            this.otherdetailstype4 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetailstype5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE5() {
            return otherdetailstype5;
        }

        /**
         * Define el valor de la propiedad otherdetailstype5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE5(String value) {
            this.otherdetailstype5 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetailstype6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILSTYPE6() {
            return otherdetailstype6;
        }

        /**
         * Define el valor de la propiedad otherdetailstype6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILSTYPE6(String value) {
            this.otherdetailstype6 = value;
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
         * Obtiene el valor de la propiedad otherdetails1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS1() {
            return otherdetails1;
        }

        /**
         * Define el valor de la propiedad otherdetails1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS1(String value) {
            this.otherdetails1 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetails2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS2() {
            return otherdetails2;
        }

        /**
         * Define el valor de la propiedad otherdetails2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS2(String value) {
            this.otherdetails2 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetails3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS3() {
            return otherdetails3;
        }

        /**
         * Define el valor de la propiedad otherdetails3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS3(String value) {
            this.otherdetails3 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetails4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS4() {
            return otherdetails4;
        }

        /**
         * Define el valor de la propiedad otherdetails4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS4(String value) {
            this.otherdetails4 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetails5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS5() {
            return otherdetails5;
        }

        /**
         * Define el valor de la propiedad otherdetails5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS5(String value) {
            this.otherdetails5 = value;
        }

        /**
         * Obtiene el valor de la propiedad otherdetails6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOTHERDETAILS6() {
            return otherdetails6;
        }

        /**
         * Define el valor de la propiedad otherdetails6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOTHERDETAILS6(String value) {
            this.otherdetails6 = value;
        }

        /**
         * Obtiene el valor de la propiedad nettingacrossmodules.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETTINGACROSSMODULES() {
            return nettingacrossmodules;
        }

        /**
         * Define el valor de la propiedad nettingacrossmodules.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETTINGACROSSMODULES(String value) {
            this.nettingacrossmodules = value;
        }

        /**
         * Obtiene el valor de la propiedad nettingreferenceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETTINGREFERENCENO() {
            return nettingreferenceno;
        }

        /**
         * Define el valor de la propiedad nettingreferenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETTINGREFERENCENO(String value) {
            this.nettingreferenceno = value;
        }

        /**
         * Obtiene el valor de la propiedad coverby.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERBY() {
            return coverby;
        }

        /**
         * Define el valor de la propiedad coverby.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERBY(String value) {
            this.coverby = value;
        }

        /**
         * Obtiene el valor de la propiedad extprodcategory.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPRODCATEGORY() {
            return extprodcategory;
        }

        /**
         * Define el valor de la propiedad extprodcategory.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPRODCATEGORY(String value) {
            this.extprodcategory = value;
        }

        /**
         * Obtiene el valor de la propiedad extstationid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTSTATIONID() {
            return extstationid;
        }

        /**
         * Define el valor de la propiedad extstationid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTSTATIONID(String value) {
            this.extstationid = value;
        }

        /**
         * Obtiene el valor de la propiedad extsource.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTSOURCE() {
            return extsource;
        }

        /**
         * Define el valor de la propiedad extsource.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTSOURCE(String value) {
            this.extsource = value;
        }

        /**
         * Obtiene el valor de la propiedad extcptyacprefix.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTCPTYACPREFIX() {
            return extcptyacprefix;
        }

        /**
         * Define el valor de la propiedad extcptyacprefix.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTCPTYACPREFIX(String value) {
            this.extcptyacprefix = value;
        }

        /**
         * Obtiene el valor de la propiedad extpartybic.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYBIC() {
            return extpartybic;
        }

        /**
         * Define el valor de la propiedad extpartybic.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYBIC(String value) {
            this.extpartybic = value;
        }

        /**
         * Obtiene el valor de la propiedad extpartyaccount.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYACCOUNT() {
            return extpartyaccount;
        }

        /**
         * Define el valor de la propiedad extpartyaccount.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYACCOUNT(String value) {
            this.extpartyaccount = value;
        }

        /**
         * Obtiene el valor de la propiedad extpartyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYNAME() {
            return extpartyname;
        }

        /**
         * Define el valor de la propiedad extpartyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYNAME(String value) {
            this.extpartyname = value;
        }

        /**
         * Obtiene el valor de la propiedad reqd103.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREQD103() {
            return reqd103;
        }

        /**
         * Define el valor de la propiedad reqd103.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREQD103(String value) {
            this.reqd103 = value;
        }

        /**
         * Obtiene el valor de la propiedad reqd103P.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREQD103P() {
            return reqd103P;
        }

        /**
         * Define el valor de la propiedad reqd103P.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREQD103P(String value) {
            this.reqd103P = value;
        }

        /**
         * Obtiene el valor de la propiedad agreementid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGREEMENTID() {
            return agreementid;
        }

        /**
         * Define el valor de la propiedad agreementid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGREEMENTID(String value) {
            this.agreementid = value;
        }

        /**
         * Obtiene el valor de la propiedad postaccounting.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOSTACCOUNTING() {
            return postaccounting;
        }

        /**
         * Define el valor de la propiedad postaccounting.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOSTACCOUNTING(String value) {
            this.postaccounting = value;
        }

        /**
         * Obtiene el valor de la propiedad xrefpccontractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getXREFPCCONTRACTREFNO() {
            return xrefpccontractrefno;
        }

        /**
         * Define el valor de la propiedad xrefpccontractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setXREFPCCONTRACTREFNO(String value) {
            this.xrefpccontractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad extpartyclgntwk.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTPARTYCLGNTWK() {
            return extpartyclgntwk;
        }

        /**
         * Define el valor de la propiedad extpartyclgntwk.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTPARTYCLGNTWK(String value) {
            this.extpartyclgntwk = value;
        }

        /**
         * Obtiene el valor de la propiedad custspread.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCUSTSPREAD() {
            return custspread;
        }

        /**
         * Define el valor de la propiedad custspread.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCUSTSPREAD(BigDecimal value) {
            this.custspread = value;
        }

        /**
         * Obtiene el valor de la propiedad externalexrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXTERNALEXRATE() {
            return externalexrate;
        }

        /**
         * Define el valor de la propiedad externalexrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXTERNALEXRATE(BigDecimal value) {
            this.externalexrate = value;
        }

        /**
         * Obtiene el valor de la propiedad spreaddefn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPREADDEFN() {
            return spreaddefn;
        }

        /**
         * Define el valor de la propiedad spreaddefn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPREADDEFN(String value) {
            this.spreaddefn = value;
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
         * Obtiene el valor de la propiedad bankingpriority.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBANKINGPRIORITY() {
            return bankingpriority;
        }

        /**
         * Define el valor de la propiedad bankingpriority.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBANKINGPRIORITY(String value) {
            this.bankingpriority = value;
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
         * Obtiene el valor de la propiedad dsbrduedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDSBRDUEDATE() {
            return dsbrduedate;
        }

        /**
         * Define el valor de la propiedad dsbrduedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDSBRDUEDATE(XMLGregorianCalendar value) {
            this.dsbrduedate = value;
        }

        /**
         * Obtiene el valor de la propiedad splitseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getSPLITSEQNO() {
            return splitseqno;
        }

        /**
         * Define el valor de la propiedad splitseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setSPLITSEQNO(BigInteger value) {
            this.splitseqno = value;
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
         * Obtiene el valor de la propiedad mainmsgref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINMSGREF() {
            return mainmsgref;
        }

        /**
         * Define el valor de la propiedad mainmsgref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINMSGREF(String value) {
            this.mainmsgref = value;
        }

        /**
         * Obtiene el valor de la propiedad covermsgref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOVERMSGREF() {
            return covermsgref;
        }

        /**
         * Define el valor de la propiedad covermsgref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOVERMSGREF(String value) {
            this.covermsgref = value;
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
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MAINT_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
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
        "udevals"
    })
    public static class UDEDET {

        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "UDEVALS")
        protected List<QueryClInfoResponse.UDEDET.UDEVALS> udevals;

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
         * Gets the value of the udevals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udevals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUDEVALS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryClInfoResponse.UDEDET.UDEVALS }
         * 
         * 
         * @return
         *     The value of the udevals property.
         */
        public List<QueryClInfoResponse.UDEDET.UDEVALS> getUDEVALS() {
            if (udevals == null) {
                udevals = new ArrayList<>();
            }
            return this.udevals;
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
         *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MAINT_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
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
            "ratecd",
            "ratetyp",
            "codeuse",
            "resolval",
            "maintvalue",
            "ratebasis"
        })
        public static class UDEVALS {

            @XmlElement(name = "UDEID")
            protected String udeid;
            @XmlElement(name = "UDEVAL")
            protected BigDecimal udeval;
            @XmlElement(name = "RATECD")
            protected String ratecd;
            @XmlElement(name = "RATETYP")
            protected String ratetyp;
            @XmlElement(name = "CODEUSE")
            protected String codeuse;
            @XmlElement(name = "RESOLVAL")
            protected BigDecimal resolval;
            @XmlElement(name = "MAINT_VALUE", required = true)
            protected BigDecimal maintvalue;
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
             * Obtiene el valor de la propiedad ratecd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATECD() {
                return ratecd;
            }

            /**
             * Define el valor de la propiedad ratecd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATECD(String value) {
                this.ratecd = value;
            }

            /**
             * Obtiene el valor de la propiedad ratetyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATETYP() {
                return ratetyp;
            }

            /**
             * Define el valor de la propiedad ratetyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATETYP(String value) {
                this.ratetyp = value;
            }

            /**
             * Obtiene el valor de la propiedad codeuse.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODEUSE() {
                return codeuse;
            }

            /**
             * Define el valor de la propiedad codeuse.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODEUSE(String value) {
                this.codeuse = value;
            }

            /**
             * Obtiene el valor de la propiedad resolval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRESOLVAL() {
                return resolval;
            }

            /**
             * Define el valor de la propiedad resolval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRESOLVAL(BigDecimal value) {
                this.resolval = value;
            }

            /**
             * Obtiene el valor de la propiedad maintvalue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getMAINTVALUE() {
                return maintvalue;
            }

            /**
             * Define el valor de la propiedad maintvalue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setMAINTVALUE(BigDecimal value) {
                this.maintvalue = value;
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
     *         <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fieldname",
        "fieldvalue"
    })
    public static class UDFDETAILS {

        @XmlElement(name = "FIELD_NAME")
        protected String fieldname;
        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;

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
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFIELDVALUE(String value) {
            this.fieldvalue = value;
        }

    }

}
