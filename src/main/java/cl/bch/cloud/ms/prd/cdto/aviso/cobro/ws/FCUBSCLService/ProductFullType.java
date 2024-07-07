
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
 * <p>Clase Java para Product-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Product-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PRDSLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDRMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDSTRTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PRDGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NRMLRTVARI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXRTVARI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RTCODEPRFERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RATE_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RATETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NORMVAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXVAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIQMOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALIQ_REV_PMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RETAUTO_LIQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="UDEUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RPWNDTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RPWNDUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DSBRMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MINTEN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="STDTEN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXTEN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TENUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTOMROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDEROLLBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLWINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VAMIACT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="VAMIEMI" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ACINST" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="INTERESTONLYPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INTERESTONLYUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PASSBLFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ATMFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRCKRECALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHBOOKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQBAKVLSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BCKVALDTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SPLINTACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAGBILL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NTCDAYBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PACKCRFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOTCONFREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SCHBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLCHKMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRNHOLMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="IGNHOLMATVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MMDAMMATVLDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MDMMATVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MOVACMN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SCHMNMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CASSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADHOCHOLTRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLCCYSCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="IGNHOL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FACHOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONHOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCHOLCCYMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQCOMFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="YACRFRQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRPAYTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACQTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RECMPBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRPAYEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MINEMICCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MINEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASCDAC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUSAPPFORAGUA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LEASE_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOAN_AGAINST_SAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVOLVING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="OPEN_LINE_LOANS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTO_LIQD_PERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AUTO_LIQD_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROJECT_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RETRIES_FOR_ADVICE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RATE_CHANGE_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PARTIALRELEASEBLOCK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADJUST_INTEREST_DISCOUNTED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GRACE_PERIOD_COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADHOC_HOLIDAY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="IOF_PAYMENT_METHOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLL_CONS_LMT_GRACE_DYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REGENBILLNOTC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADJUSTDUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="IBAN_ACC_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FI_LOAN_PRODUCT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CATG_RES_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTCALCREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STCH_CUSTOMER_RATING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAXPAYDUEDATE_K" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXINITIALGRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BEAR_PRODUCT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INDIRECT_PAYMENT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDENTITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIABPRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_FAMILY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Holperiod-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Rollcomp-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Status-Level" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADVERSTYLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STOPREV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="READINSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REV_INC_TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REV_INC_UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LEAST_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPOUND_ON_STCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WRITE_OFF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Status-Det" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="TOSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MVMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CMPACCRSTCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Stch-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Stch-Polcs" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Stch-Adv" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Stch-Chgs" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="Liq-Order" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LIQORDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Component-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTPOSTREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INCLUDEINEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSYR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GRCDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VERFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSFRMCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IRRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PENBASCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIODICITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PM_FORMULA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BALTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MORPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MORPERDUN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRSTMTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ACCRSTDATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRPMTTHCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRPMTTHAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMPOUNDINGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACK_RECEIVABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACK_PAYABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXP_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WITHHOLD_TAX_PER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DEF_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEGATIVEINTEREST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INC_IN_PENAL_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INCLUDEBASERATECALC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE_CONV_DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE_PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCRUE_ON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONT_POST_MATURITY_UNTIL_WOFF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSURANCE_TERMINATION_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Dflt-Schedules" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="STARTMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLSSN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CAPTLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DUEON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Comp-Frm-Intermediate" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="BKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Intermediate-Expr" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Intermediate-Elem" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="Comp-Frm-Moratorium" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DFLTMORFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MORLIQFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LIQMORTOEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Moratorium-Expr" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Moratorium-Elem" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="Comp-Frm-Book" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMORT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMORTBASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="Book-Expr" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Book-Elem" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="Install-Status" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STATRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPPENACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Stsh-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Stsh-Chgs" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="Stsh-Polcs" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Rekey-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cvs-Liq" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Prod-Summary" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRODUCT_CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Loan-Topup" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOPUP_ELIGIBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERCENT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PERCENT2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAX_ODUE_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TENOR_FROM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TENOR_TO_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXIMUM_TOPUP_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Product-Event-Udf-C" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Product-Event-Udf-N" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Product-Event-Udf-D" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Deterioration" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AVG_OD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAX_OD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PROCESSING_NO_OF_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RENOG_SCH_COUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Product-Mis-Details" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProdMisDetails-Full-Type" minOccurs="0"/>
 *         <element name="Prd-Dtls-Def" type="{http://fcubs.ofss.com/service/FCUBSCLService}UserDataElmnt-Full-Type" minOccurs="0"/>
 *         <element name="Prod-Det-Rth" type="{http://fcubs.ofss.com/service/FCUBSCLService}RoleHeadMap-Full-Type" minOccurs="0"/>
 *         <element name="Prd-Dtls-Notc" type="{http://fcubs.ofss.com/service/FCUBSCLService}NoticStmnt-Full-Type" minOccurs="0"/>
 *         <element name="Prd-Dtls" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProdEvent-Full-Type" minOccurs="0"/>
 *         <element name="Prod-Credit" type="{http://fcubs.ofss.com/service/FCUBSCLService}CreditScore-Full-Type" minOccurs="0"/>
 *         <element name="Product-Madc" type="{http://fcubs.ofss.com/service/FCUBSCLService}AmtCalMethd-Full-Type" minOccurs="0"/>
 *         <element name="UDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCLService}UDFDETAILSType2" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Product-Full-Type", propOrder = {
    "prdcd",
    "prddesc",
    "prdslg",
    "prdrmrks",
    "prdstrtdt",
    "enddt",
    "prdgrp",
    "nrmlrtvari",
    "maxrtvari",
    "rtcodeprferd",
    "rateindicator",
    "ratetype",
    "normvar",
    "maxvar",
    "liqmod",
    "parliq",
    "aliqrevpmt",
    "retautoliq",
    "tenor",
    "udeunit",
    "rpwndtnr",
    "rpwndunit",
    "dsbrmd",
    "drent",
    "crent",
    "minten",
    "stdten",
    "maxten",
    "tenunit",
    "rollby",
    "automroll",
    "uderollbas",
    "rollwint",
    "vamiact",
    "vamiemi",
    "acinst",
    "interestonlyperd",
    "interestonlyunit",
    "passblflg",
    "atmflg",
    "trckrecaliq",
    "chbookflg",
    "liqbakvlsch",
    "bckvaldtflg",
    "splintaccr",
    "clagbill",
    "ntcdaybas",
    "packcrflag",
    "notconfreqd",
    "schbas",
    "holchkmat",
    "brnholmat",
    "ignholmatval",
    "mmdammatvldt",
    "mdmmatval",
    "holccymat",
    "movacmn",
    "schmnmt",
    "cassch",
    "adhocholtrreq",
    "holchk",
    "holccysch",
    "ignhol",
    "facholccymat",
    "conholccymat",
    "locholccymat",
    "liqcomflg",
    "yacrfrq",
    "prpaytr",
    "acqtype",
    "recmpbas",
    "prpayemi",
    "minemiccy",
    "minemiamt",
    "clascd",
    "clasdesc",
    "clascdac",
    "classdesc",
    "statusappforagua",
    "leasepaymentmode",
    "loanagainstsal",
    "revolvingtype",
    "creditdays",
    "openlineloans",
    "autoliqdpercent",
    "autoliqdbasis",
    "projectaccount",
    "retriesforadvice",
    "ratechangeaction",
    "partialreleaseblock",
    "adjustinterestdiscounted",
    "graceperiodcomp",
    "ignoreholidaysrev",
    "moveacrossmonthrev",
    "cascadescedulesrev",
    "holidayccyrev",
    "schedulemovementrev",
    "adhocholidayrev",
    "paymentsch",
    "holidaychkrev",
    "iofpaymentmethod",
    "rollconslmtgracedys",
    "provisioningmode",
    "regenbillnotc",
    "adjustdue",
    "ibanacctype",
    "filoanproduct",
    "brnrestlist",
    "catgreslist",
    "ccyrestlist",
    "intcalcreq",
    "stchcustomerrating",
    "maxpayduedatek",
    "maxinitialgracedays",
    "bearproduct",
    "indirectpaymentgl",
    "fundentity",
    "liabprdcd",
    "productfamily",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "holperiodDet",
    "rollcompDet",
    "statusLevel",
    "componentDet",
    "rekeyDet",
    "cvsLiq",
    "prodSummary",
    "loanTopup",
    "productEventUdfC",
    "productEventUdfN",
    "productEventUdfD",
    "deterioration",
    "productMisDetails",
    "prdDtlsDef",
    "prodDetRth",
    "prdDtlsNotc",
    "prdDtls",
    "prodCredit",
    "productMadc",
    "udfdetails"
})
public class ProductFullType {

    @XmlElement(name = "PRDCD", required = true)
    protected String prdcd;
    @XmlElement(name = "PRDDESC", required = true)
    protected String prddesc;
    @XmlElement(name = "PRDSLG")
    protected String prdslg;
    @XmlElement(name = "PRDRMRKS")
    protected String prdrmrks;
    @XmlElement(name = "PRDSTRTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar prdstrtdt;
    @XmlElement(name = "ENDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddt;
    @XmlElement(name = "PRDGRP")
    protected String prdgrp;
    @XmlElement(name = "NRMLRTVARI")
    protected BigDecimal nrmlrtvari;
    @XmlElement(name = "MAXRTVARI")
    protected BigDecimal maxrtvari;
    @XmlElement(name = "RTCODEPRFERD")
    protected String rtcodeprferd;
    @XmlElement(name = "RATE_INDICATOR")
    protected String rateindicator;
    @XmlElement(name = "RATETYPE")
    protected String ratetype;
    @XmlElement(name = "NORMVAR")
    protected BigDecimal normvar;
    @XmlElement(name = "MAXVAR")
    protected BigDecimal maxvar;
    @XmlElement(name = "LIQMOD")
    protected String liqmod;
    @XmlElement(name = "PARLIQ")
    protected String parliq;
    @XmlElement(name = "ALIQ_REV_PMT")
    protected String aliqrevpmt;
    @XmlElement(name = "RETAUTO_LIQ")
    protected BigDecimal retautoliq;
    @XmlElement(name = "TENOR")
    protected BigDecimal tenor;
    @XmlElement(name = "UDEUNIT")
    protected String udeunit;
    @XmlElement(name = "RPWNDTNR")
    protected BigDecimal rpwndtnr;
    @XmlElement(name = "RPWNDUNIT")
    protected String rpwndunit;
    @XmlElement(name = "DSBRMD")
    protected String dsbrmd;
    @XmlElement(name = "DRENT")
    protected String drent;
    @XmlElement(name = "CRENT")
    protected String crent;
    @XmlElement(name = "MINTEN")
    protected BigDecimal minten;
    @XmlElement(name = "STDTEN")
    protected BigDecimal stdten;
    @XmlElement(name = "MAXTEN")
    protected BigDecimal maxten;
    @XmlElement(name = "TENUNIT")
    protected String tenunit;
    @XmlElement(name = "ROLLBY")
    protected String rollby;
    @XmlElement(name = "AUTOMROLL")
    protected String automroll;
    @XmlElement(name = "UDEROLLBAS")
    protected String uderollbas;
    @XmlElement(name = "ROLLWINT")
    protected String rollwint;
    @XmlElement(name = "VAMIACT", required = true)
    protected String vamiact;
    @XmlElement(name = "VAMIEMI", required = true)
    protected String vamiemi;
    @XmlElement(name = "ACINST", required = true)
    protected String acinst;
    @XmlElement(name = "INTERESTONLYPERD")
    protected BigDecimal interestonlyperd;
    @XmlElement(name = "INTERESTONLYUNIT")
    protected String interestonlyunit;
    @XmlElement(name = "PASSBLFLG")
    protected String passblflg;
    @XmlElement(name = "ATMFLG")
    protected String atmflg;
    @XmlElement(name = "TRCKRECALIQ")
    protected String trckrecaliq;
    @XmlElement(name = "CHBOOKFLG")
    protected String chbookflg;
    @XmlElement(name = "LIQBAKVLSCH")
    protected String liqbakvlsch;
    @XmlElement(name = "BCKVALDTFLG")
    protected String bckvaldtflg;
    @XmlElement(name = "SPLINTACCR")
    protected String splintaccr;
    @XmlElement(name = "CLAGBILL")
    protected String clagbill;
    @XmlElement(name = "NTCDAYBAS")
    protected String ntcdaybas;
    @XmlElement(name = "PACKCRFLAG")
    protected String packcrflag;
    @XmlElement(name = "NOTCONFREQD")
    protected String notconfreqd;
    @XmlElement(name = "SCHBAS")
    protected String schbas;
    @XmlElement(name = "HOLCHKMAT")
    protected String holchkmat;
    @XmlElement(name = "BRNHOLMAT")
    protected String brnholmat;
    @XmlElement(name = "IGNHOLMATVAL")
    protected String ignholmatval;
    @XmlElement(name = "MMDAMMATVLDT")
    protected String mmdammatvldt;
    @XmlElement(name = "MDMMATVAL")
    protected String mdmmatval;
    @XmlElement(name = "HOLCCYMAT")
    protected String holccymat;
    @XmlElement(name = "MOVACMN")
    protected String movacmn;
    @XmlElement(name = "SCHMNMT")
    protected String schmnmt;
    @XmlElement(name = "CASSCH")
    protected String cassch;
    @XmlElement(name = "ADHOCHOLTRREQ")
    protected String adhocholtrreq;
    @XmlElement(name = "HOLCHK")
    protected String holchk;
    @XmlElement(name = "HOLCCYSCH")
    protected String holccysch;
    @XmlElement(name = "IGNHOL")
    protected String ignhol;
    @XmlElement(name = "FACHOLCCYMAT")
    protected String facholccymat;
    @XmlElement(name = "CONHOLCCYMAT")
    protected String conholccymat;
    @XmlElement(name = "LOCHOLCCYMAT")
    protected String locholccymat;
    @XmlElement(name = "LIQCOMFLG")
    protected String liqcomflg;
    @XmlElement(name = "YACRFRQ")
    protected String yacrfrq;
    @XmlElement(name = "PRPAYTR")
    protected String prpaytr;
    @XmlElement(name = "ACQTYPE")
    protected String acqtype;
    @XmlElement(name = "RECMPBAS")
    protected String recmpbas;
    @XmlElement(name = "PRPAYEMI")
    protected String prpayemi;
    @XmlElement(name = "MINEMICCY")
    protected String minemiccy;
    @XmlElement(name = "MINEMIAMT")
    protected BigDecimal minemiamt;
    @XmlElement(name = "CLASCD")
    protected String clascd;
    @XmlElement(name = "CLASDESC")
    protected String clasdesc;
    @XmlElement(name = "CLASCDAC")
    protected String clascdac;
    @XmlElement(name = "CLASS_DESC")
    protected String classdesc;
    @XmlElement(name = "STATUSAPPFORAGUA")
    protected String statusappforagua;
    @XmlElement(name = "LEASE_PAYMENT_MODE")
    protected String leasepaymentmode;
    @XmlElement(name = "LOAN_AGAINST_SAL")
    protected String loanagainstsal;
    @XmlElement(name = "REVOLVING_TYPE")
    protected String revolvingtype;
    @XmlElement(name = "CREDITDAYS")
    protected BigDecimal creditdays;
    @XmlElement(name = "OPEN_LINE_LOANS")
    protected String openlineloans;
    @XmlElement(name = "AUTO_LIQD_PERCENT")
    protected BigDecimal autoliqdpercent;
    @XmlElement(name = "AUTO_LIQD_BASIS")
    protected String autoliqdbasis;
    @XmlElement(name = "PROJECT_ACCOUNT")
    protected String projectaccount;
    @XmlElement(name = "RETRIES_FOR_ADVICE")
    protected BigDecimal retriesforadvice;
    @XmlElement(name = "RATE_CHANGE_ACTION")
    protected String ratechangeaction;
    @XmlElement(name = "PARTIALRELEASEBLOCK")
    protected String partialreleaseblock;
    @XmlElement(name = "ADJUST_INTEREST_DISCOUNTED")
    protected String adjustinterestdiscounted;
    @XmlElement(name = "GRACE_PERIOD_COMP")
    protected String graceperiodcomp;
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
    @XmlElement(name = "ADHOC_HOLIDAY_REV")
    protected String adhocholidayrev;
    @XmlElement(name = "PAYMENT_SCH")
    protected String paymentsch;
    @XmlElement(name = "HOLIDAY_CHK_REV")
    protected String holidaychkrev;
    @XmlElement(name = "IOF_PAYMENT_METHOD")
    protected String iofpaymentmethod;
    @XmlElement(name = "ROLL_CONS_LMT_GRACE_DYS")
    protected String rollconslmtgracedys;
    @XmlElement(name = "PROVISIONING_MODE")
    protected String provisioningmode;
    @XmlElement(name = "REGENBILLNOTC")
    protected String regenbillnotc;
    @XmlElement(name = "ADJUSTDUE")
    protected String adjustdue;
    @XmlElement(name = "IBAN_ACC_TYPE")
    protected String ibanacctype;
    @XmlElement(name = "FI_LOAN_PRODUCT")
    protected String filoanproduct;
    @XmlElement(name = "BRN_REST_LIST")
    protected String brnrestlist;
    @XmlElement(name = "CATG_RES_LIST")
    protected String catgreslist;
    @XmlElement(name = "CCY_REST_LIST")
    protected String ccyrestlist;
    @XmlElement(name = "INTCALCREQ")
    protected String intcalcreq;
    @XmlElement(name = "STCH_CUSTOMER_RATING")
    protected String stchcustomerrating;
    @XmlElement(name = "MAXPAYDUEDATE_K")
    protected BigDecimal maxpayduedatek;
    @XmlElement(name = "MAXINITIALGRACEDAYS")
    protected BigDecimal maxinitialgracedays;
    @XmlElement(name = "BEAR_PRODUCT")
    protected String bearproduct;
    @XmlElement(name = "INDIRECT_PAYMENT_GL")
    protected String indirectpaymentgl;
    @XmlElement(name = "FUNDENTITY")
    protected String fundentity;
    @XmlElement(name = "LIABPRDCD")
    protected String liabprdcd;
    @XmlElement(name = "PRODUCT_FAMILY")
    protected String productfamily;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "MODNO")
    protected BigDecimal modno;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "Holperiod-Det")
    protected List<ProductFullType.HolperiodDet> holperiodDet;
    @XmlElement(name = "Rollcomp-Det")
    protected List<ProductFullType.RollcompDet> rollcompDet;
    @XmlElement(name = "Status-Level")
    protected List<ProductFullType.StatusLevel> statusLevel;
    @XmlElement(name = "Component-Det")
    protected List<ProductFullType.ComponentDet> componentDet;
    @XmlElement(name = "Rekey-Det")
    protected List<ProductFullType.RekeyDet> rekeyDet;
    @XmlElement(name = "Cvs-Liq")
    protected ProductFullType.CvsLiq cvsLiq;
    @XmlElement(name = "Prod-Summary")
    protected ProductFullType.ProdSummary prodSummary;
    @XmlElement(name = "Loan-Topup")
    protected ProductFullType.LoanTopup loanTopup;
    @XmlElement(name = "Product-Event-Udf-C")
    protected List<ProductFullType.ProductEventUdfC> productEventUdfC;
    @XmlElement(name = "Product-Event-Udf-N")
    protected List<ProductFullType.ProductEventUdfN> productEventUdfN;
    @XmlElement(name = "Product-Event-Udf-D")
    protected List<ProductFullType.ProductEventUdfD> productEventUdfD;
    @XmlElement(name = "Deterioration")
    protected ProductFullType.Deterioration deterioration;
    @XmlElement(name = "Product-Mis-Details")
    protected ProdMisDetailsFullType productMisDetails;
    @XmlElement(name = "Prd-Dtls-Def")
    protected UserDataElmntFullType prdDtlsDef;
    @XmlElement(name = "Prod-Det-Rth")
    protected RoleHeadMapFullType prodDetRth;
    @XmlElement(name = "Prd-Dtls-Notc")
    protected NoticStmntFullType prdDtlsNotc;
    @XmlElement(name = "Prd-Dtls")
    protected ProdEventFullType prdDtls;
    @XmlElement(name = "Prod-Credit")
    protected CreditScoreFullType prodCredit;
    @XmlElement(name = "Product-Madc")
    protected AmtCalMethdFullType productMadc;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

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
     * Obtiene el valor de la propiedad prddesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDDESC() {
        return prddesc;
    }

    /**
     * Define el valor de la propiedad prddesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDDESC(String value) {
        this.prddesc = value;
    }

    /**
     * Obtiene el valor de la propiedad prdslg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDSLG() {
        return prdslg;
    }

    /**
     * Define el valor de la propiedad prdslg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDSLG(String value) {
        this.prdslg = value;
    }

    /**
     * Obtiene el valor de la propiedad prdrmrks.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDRMRKS() {
        return prdrmrks;
    }

    /**
     * Define el valor de la propiedad prdrmrks.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDRMRKS(String value) {
        this.prdrmrks = value;
    }

    /**
     * Obtiene el valor de la propiedad prdstrtdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPRDSTRTDT() {
        return prdstrtdt;
    }

    /**
     * Define el valor de la propiedad prdstrtdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPRDSTRTDT(XMLGregorianCalendar value) {
        this.prdstrtdt = value;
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
     * Obtiene el valor de la propiedad prdgrp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDGRP() {
        return prdgrp;
    }

    /**
     * Define el valor de la propiedad prdgrp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDGRP(String value) {
        this.prdgrp = value;
    }

    /**
     * Obtiene el valor de la propiedad nrmlrtvari.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNRMLRTVARI() {
        return nrmlrtvari;
    }

    /**
     * Define el valor de la propiedad nrmlrtvari.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNRMLRTVARI(BigDecimal value) {
        this.nrmlrtvari = value;
    }

    /**
     * Obtiene el valor de la propiedad maxrtvari.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXRTVARI() {
        return maxrtvari;
    }

    /**
     * Define el valor de la propiedad maxrtvari.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXRTVARI(BigDecimal value) {
        this.maxrtvari = value;
    }

    /**
     * Obtiene el valor de la propiedad rtcodeprferd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRTCODEPRFERD() {
        return rtcodeprferd;
    }

    /**
     * Define el valor de la propiedad rtcodeprferd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRTCODEPRFERD(String value) {
        this.rtcodeprferd = value;
    }

    /**
     * Obtiene el valor de la propiedad rateindicator.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATEINDICATOR() {
        return rateindicator;
    }

    /**
     * Define el valor de la propiedad rateindicator.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATEINDICATOR(String value) {
        this.rateindicator = value;
    }

    /**
     * Obtiene el valor de la propiedad ratetype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATETYPE() {
        return ratetype;
    }

    /**
     * Define el valor de la propiedad ratetype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATETYPE(String value) {
        this.ratetype = value;
    }

    /**
     * Obtiene el valor de la propiedad normvar.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNORMVAR() {
        return normvar;
    }

    /**
     * Define el valor de la propiedad normvar.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNORMVAR(BigDecimal value) {
        this.normvar = value;
    }

    /**
     * Obtiene el valor de la propiedad maxvar.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXVAR() {
        return maxvar;
    }

    /**
     * Define el valor de la propiedad maxvar.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXVAR(BigDecimal value) {
        this.maxvar = value;
    }

    /**
     * Obtiene el valor de la propiedad liqmod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQMOD() {
        return liqmod;
    }

    /**
     * Define el valor de la propiedad liqmod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQMOD(String value) {
        this.liqmod = value;
    }

    /**
     * Obtiene el valor de la propiedad parliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARLIQ() {
        return parliq;
    }

    /**
     * Define el valor de la propiedad parliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARLIQ(String value) {
        this.parliq = value;
    }

    /**
     * Obtiene el valor de la propiedad aliqrevpmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALIQREVPMT() {
        return aliqrevpmt;
    }

    /**
     * Define el valor de la propiedad aliqrevpmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALIQREVPMT(String value) {
        this.aliqrevpmt = value;
    }

    /**
     * Obtiene el valor de la propiedad retautoliq.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETAUTOLIQ() {
        return retautoliq;
    }

    /**
     * Define el valor de la propiedad retautoliq.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETAUTOLIQ(BigDecimal value) {
        this.retautoliq = value;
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
     * Obtiene el valor de la propiedad udeunit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEUNIT() {
        return udeunit;
    }

    /**
     * Define el valor de la propiedad udeunit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEUNIT(String value) {
        this.udeunit = value;
    }

    /**
     * Obtiene el valor de la propiedad rpwndtnr.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRPWNDTNR() {
        return rpwndtnr;
    }

    /**
     * Define el valor de la propiedad rpwndtnr.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRPWNDTNR(BigDecimal value) {
        this.rpwndtnr = value;
    }

    /**
     * Obtiene el valor de la propiedad rpwndunit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRPWNDUNIT() {
        return rpwndunit;
    }

    /**
     * Define el valor de la propiedad rpwndunit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRPWNDUNIT(String value) {
        this.rpwndunit = value;
    }

    /**
     * Obtiene el valor de la propiedad dsbrmd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDSBRMD() {
        return dsbrmd;
    }

    /**
     * Define el valor de la propiedad dsbrmd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDSBRMD(String value) {
        this.dsbrmd = value;
    }

    /**
     * Obtiene el valor de la propiedad drent.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRENT() {
        return drent;
    }

    /**
     * Define el valor de la propiedad drent.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRENT(String value) {
        this.drent = value;
    }

    /**
     * Obtiene el valor de la propiedad crent.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRENT() {
        return crent;
    }

    /**
     * Define el valor de la propiedad crent.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRENT(String value) {
        this.crent = value;
    }

    /**
     * Obtiene el valor de la propiedad minten.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINTEN() {
        return minten;
    }

    /**
     * Define el valor de la propiedad minten.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINTEN(BigDecimal value) {
        this.minten = value;
    }

    /**
     * Obtiene el valor de la propiedad stdten.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSTDTEN() {
        return stdten;
    }

    /**
     * Define el valor de la propiedad stdten.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSTDTEN(BigDecimal value) {
        this.stdten = value;
    }

    /**
     * Obtiene el valor de la propiedad maxten.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXTEN() {
        return maxten;
    }

    /**
     * Define el valor de la propiedad maxten.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXTEN(BigDecimal value) {
        this.maxten = value;
    }

    /**
     * Obtiene el valor de la propiedad tenunit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENUNIT() {
        return tenunit;
    }

    /**
     * Define el valor de la propiedad tenunit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENUNIT(String value) {
        this.tenunit = value;
    }

    /**
     * Obtiene el valor de la propiedad rollby.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLBY() {
        return rollby;
    }

    /**
     * Define el valor de la propiedad rollby.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLBY(String value) {
        this.rollby = value;
    }

    /**
     * Obtiene el valor de la propiedad automroll.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOMROLL() {
        return automroll;
    }

    /**
     * Define el valor de la propiedad automroll.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOMROLL(String value) {
        this.automroll = value;
    }

    /**
     * Obtiene el valor de la propiedad uderollbas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDEROLLBAS() {
        return uderollbas;
    }

    /**
     * Define el valor de la propiedad uderollbas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDEROLLBAS(String value) {
        this.uderollbas = value;
    }

    /**
     * Obtiene el valor de la propiedad rollwint.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLWINT() {
        return rollwint;
    }

    /**
     * Define el valor de la propiedad rollwint.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLWINT(String value) {
        this.rollwint = value;
    }

    /**
     * Obtiene el valor de la propiedad vamiact.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVAMIACT() {
        return vamiact;
    }

    /**
     * Define el valor de la propiedad vamiact.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVAMIACT(String value) {
        this.vamiact = value;
    }

    /**
     * Obtiene el valor de la propiedad vamiemi.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVAMIEMI() {
        return vamiemi;
    }

    /**
     * Define el valor de la propiedad vamiemi.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVAMIEMI(String value) {
        this.vamiemi = value;
    }

    /**
     * Obtiene el valor de la propiedad acinst.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACINST() {
        return acinst;
    }

    /**
     * Define el valor de la propiedad acinst.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACINST(String value) {
        this.acinst = value;
    }

    /**
     * Obtiene el valor de la propiedad interestonlyperd.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getINTERESTONLYPERD() {
        return interestonlyperd;
    }

    /**
     * Define el valor de la propiedad interestonlyperd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setINTERESTONLYPERD(BigDecimal value) {
        this.interestonlyperd = value;
    }

    /**
     * Obtiene el valor de la propiedad interestonlyunit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERESTONLYUNIT() {
        return interestonlyunit;
    }

    /**
     * Define el valor de la propiedad interestonlyunit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERESTONLYUNIT(String value) {
        this.interestonlyunit = value;
    }

    /**
     * Obtiene el valor de la propiedad passblflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSBLFLG() {
        return passblflg;
    }

    /**
     * Define el valor de la propiedad passblflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSBLFLG(String value) {
        this.passblflg = value;
    }

    /**
     * Obtiene el valor de la propiedad atmflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getATMFLG() {
        return atmflg;
    }

    /**
     * Define el valor de la propiedad atmflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setATMFLG(String value) {
        this.atmflg = value;
    }

    /**
     * Obtiene el valor de la propiedad trckrecaliq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRCKRECALIQ() {
        return trckrecaliq;
    }

    /**
     * Define el valor de la propiedad trckrecaliq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRCKRECALIQ(String value) {
        this.trckrecaliq = value;
    }

    /**
     * Obtiene el valor de la propiedad chbookflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHBOOKFLG() {
        return chbookflg;
    }

    /**
     * Define el valor de la propiedad chbookflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHBOOKFLG(String value) {
        this.chbookflg = value;
    }

    /**
     * Obtiene el valor de la propiedad liqbakvlsch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQBAKVLSCH() {
        return liqbakvlsch;
    }

    /**
     * Define el valor de la propiedad liqbakvlsch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQBAKVLSCH(String value) {
        this.liqbakvlsch = value;
    }

    /**
     * Obtiene el valor de la propiedad bckvaldtflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBCKVALDTFLG() {
        return bckvaldtflg;
    }

    /**
     * Define el valor de la propiedad bckvaldtflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBCKVALDTFLG(String value) {
        this.bckvaldtflg = value;
    }

    /**
     * Obtiene el valor de la propiedad splintaccr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSPLINTACCR() {
        return splintaccr;
    }

    /**
     * Define el valor de la propiedad splintaccr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSPLINTACCR(String value) {
        this.splintaccr = value;
    }

    /**
     * Obtiene el valor de la propiedad clagbill.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLAGBILL() {
        return clagbill;
    }

    /**
     * Define el valor de la propiedad clagbill.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLAGBILL(String value) {
        this.clagbill = value;
    }

    /**
     * Obtiene el valor de la propiedad ntcdaybas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNTCDAYBAS() {
        return ntcdaybas;
    }

    /**
     * Define el valor de la propiedad ntcdaybas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNTCDAYBAS(String value) {
        this.ntcdaybas = value;
    }

    /**
     * Obtiene el valor de la propiedad packcrflag.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPACKCRFLAG() {
        return packcrflag;
    }

    /**
     * Define el valor de la propiedad packcrflag.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPACKCRFLAG(String value) {
        this.packcrflag = value;
    }

    /**
     * Obtiene el valor de la propiedad notconfreqd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTCONFREQD() {
        return notconfreqd;
    }

    /**
     * Define el valor de la propiedad notconfreqd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTCONFREQD(String value) {
        this.notconfreqd = value;
    }

    /**
     * Obtiene el valor de la propiedad schbas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHBAS() {
        return schbas;
    }

    /**
     * Define el valor de la propiedad schbas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHBAS(String value) {
        this.schbas = value;
    }

    /**
     * Obtiene el valor de la propiedad holchkmat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCHKMAT() {
        return holchkmat;
    }

    /**
     * Define el valor de la propiedad holchkmat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCHKMAT(String value) {
        this.holchkmat = value;
    }

    /**
     * Obtiene el valor de la propiedad brnholmat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNHOLMAT() {
        return brnholmat;
    }

    /**
     * Define el valor de la propiedad brnholmat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNHOLMAT(String value) {
        this.brnholmat = value;
    }

    /**
     * Obtiene el valor de la propiedad ignholmatval.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIGNHOLMATVAL() {
        return ignholmatval;
    }

    /**
     * Define el valor de la propiedad ignholmatval.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIGNHOLMATVAL(String value) {
        this.ignholmatval = value;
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
     * Obtiene el valor de la propiedad holccymat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCCYMAT() {
        return holccymat;
    }

    /**
     * Define el valor de la propiedad holccymat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCCYMAT(String value) {
        this.holccymat = value;
    }

    /**
     * Obtiene el valor de la propiedad movacmn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMOVACMN() {
        return movacmn;
    }

    /**
     * Define el valor de la propiedad movacmn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMOVACMN(String value) {
        this.movacmn = value;
    }

    /**
     * Obtiene el valor de la propiedad schmnmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCHMNMT() {
        return schmnmt;
    }

    /**
     * Define el valor de la propiedad schmnmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCHMNMT(String value) {
        this.schmnmt = value;
    }

    /**
     * Obtiene el valor de la propiedad cassch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCASSCH() {
        return cassch;
    }

    /**
     * Define el valor de la propiedad cassch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCASSCH(String value) {
        this.cassch = value;
    }

    /**
     * Obtiene el valor de la propiedad adhocholtrreq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADHOCHOLTRREQ() {
        return adhocholtrreq;
    }

    /**
     * Define el valor de la propiedad adhocholtrreq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADHOCHOLTRREQ(String value) {
        this.adhocholtrreq = value;
    }

    /**
     * Obtiene el valor de la propiedad holchk.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCHK() {
        return holchk;
    }

    /**
     * Define el valor de la propiedad holchk.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCHK(String value) {
        this.holchk = value;
    }

    /**
     * Obtiene el valor de la propiedad holccysch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHOLCCYSCH() {
        return holccysch;
    }

    /**
     * Define el valor de la propiedad holccysch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHOLCCYSCH(String value) {
        this.holccysch = value;
    }

    /**
     * Obtiene el valor de la propiedad ignhol.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIGNHOL() {
        return ignhol;
    }

    /**
     * Define el valor de la propiedad ignhol.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIGNHOL(String value) {
        this.ignhol = value;
    }

    /**
     * Obtiene el valor de la propiedad facholccymat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFACHOLCCYMAT() {
        return facholccymat;
    }

    /**
     * Define el valor de la propiedad facholccymat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFACHOLCCYMAT(String value) {
        this.facholccymat = value;
    }

    /**
     * Obtiene el valor de la propiedad conholccymat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONHOLCCYMAT() {
        return conholccymat;
    }

    /**
     * Define el valor de la propiedad conholccymat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONHOLCCYMAT(String value) {
        this.conholccymat = value;
    }

    /**
     * Obtiene el valor de la propiedad locholccymat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOCHOLCCYMAT() {
        return locholccymat;
    }

    /**
     * Define el valor de la propiedad locholccymat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOCHOLCCYMAT(String value) {
        this.locholccymat = value;
    }

    /**
     * Obtiene el valor de la propiedad liqcomflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQCOMFLG() {
        return liqcomflg;
    }

    /**
     * Define el valor de la propiedad liqcomflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQCOMFLG(String value) {
        this.liqcomflg = value;
    }

    /**
     * Obtiene el valor de la propiedad yacrfrq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getYACRFRQ() {
        return yacrfrq;
    }

    /**
     * Define el valor de la propiedad yacrfrq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setYACRFRQ(String value) {
        this.yacrfrq = value;
    }

    /**
     * Obtiene el valor de la propiedad prpaytr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRPAYTR() {
        return prpaytr;
    }

    /**
     * Define el valor de la propiedad prpaytr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRPAYTR(String value) {
        this.prpaytr = value;
    }

    /**
     * Obtiene el valor de la propiedad acqtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACQTYPE() {
        return acqtype;
    }

    /**
     * Define el valor de la propiedad acqtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACQTYPE(String value) {
        this.acqtype = value;
    }

    /**
     * Obtiene el valor de la propiedad recmpbas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECMPBAS() {
        return recmpbas;
    }

    /**
     * Define el valor de la propiedad recmpbas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECMPBAS(String value) {
        this.recmpbas = value;
    }

    /**
     * Obtiene el valor de la propiedad prpayemi.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRPAYEMI() {
        return prpayemi;
    }

    /**
     * Define el valor de la propiedad prpayemi.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRPAYEMI(String value) {
        this.prpayemi = value;
    }

    /**
     * Obtiene el valor de la propiedad minemiccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMINEMICCY() {
        return minemiccy;
    }

    /**
     * Define el valor de la propiedad minemiccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMINEMICCY(String value) {
        this.minemiccy = value;
    }

    /**
     * Obtiene el valor de la propiedad minemiamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINEMIAMT() {
        return minemiamt;
    }

    /**
     * Define el valor de la propiedad minemiamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINEMIAMT(BigDecimal value) {
        this.minemiamt = value;
    }

    /**
     * Obtiene el valor de la propiedad clascd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASCD() {
        return clascd;
    }

    /**
     * Define el valor de la propiedad clascd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASCD(String value) {
        this.clascd = value;
    }

    /**
     * Obtiene el valor de la propiedad clasdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASDESC() {
        return clasdesc;
    }

    /**
     * Define el valor de la propiedad clasdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASDESC(String value) {
        this.clasdesc = value;
    }

    /**
     * Obtiene el valor de la propiedad clascdac.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASCDAC() {
        return clascdac;
    }

    /**
     * Define el valor de la propiedad clascdac.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASCDAC(String value) {
        this.clascdac = value;
    }

    /**
     * Obtiene el valor de la propiedad classdesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLASSDESC() {
        return classdesc;
    }

    /**
     * Define el valor de la propiedad classdesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLASSDESC(String value) {
        this.classdesc = value;
    }

    /**
     * Obtiene el valor de la propiedad statusappforagua.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSAPPFORAGUA() {
        return statusappforagua;
    }

    /**
     * Define el valor de la propiedad statusappforagua.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSAPPFORAGUA(String value) {
        this.statusappforagua = value;
    }

    /**
     * Obtiene el valor de la propiedad leasepaymentmode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLEASEPAYMENTMODE() {
        return leasepaymentmode;
    }

    /**
     * Define el valor de la propiedad leasepaymentmode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLEASEPAYMENTMODE(String value) {
        this.leasepaymentmode = value;
    }

    /**
     * Obtiene el valor de la propiedad loanagainstsal.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLOANAGAINSTSAL() {
        return loanagainstsal;
    }

    /**
     * Define el valor de la propiedad loanagainstsal.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLOANAGAINSTSAL(String value) {
        this.loanagainstsal = value;
    }

    /**
     * Obtiene el valor de la propiedad revolvingtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVOLVINGTYPE() {
        return revolvingtype;
    }

    /**
     * Define el valor de la propiedad revolvingtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVOLVINGTYPE(String value) {
        this.revolvingtype = value;
    }

    /**
     * Obtiene el valor de la propiedad creditdays.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCREDITDAYS() {
        return creditdays;
    }

    /**
     * Define el valor de la propiedad creditdays.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCREDITDAYS(BigDecimal value) {
        this.creditdays = value;
    }

    /**
     * Obtiene el valor de la propiedad openlineloans.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPENLINELOANS() {
        return openlineloans;
    }

    /**
     * Define el valor de la propiedad openlineloans.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPENLINELOANS(String value) {
        this.openlineloans = value;
    }

    /**
     * Obtiene el valor de la propiedad autoliqdpercent.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAUTOLIQDPERCENT() {
        return autoliqdpercent;
    }

    /**
     * Define el valor de la propiedad autoliqdpercent.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAUTOLIQDPERCENT(BigDecimal value) {
        this.autoliqdpercent = value;
    }

    /**
     * Obtiene el valor de la propiedad autoliqdbasis.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTOLIQDBASIS() {
        return autoliqdbasis;
    }

    /**
     * Define el valor de la propiedad autoliqdbasis.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTOLIQDBASIS(String value) {
        this.autoliqdbasis = value;
    }

    /**
     * Obtiene el valor de la propiedad projectaccount.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROJECTACCOUNT() {
        return projectaccount;
    }

    /**
     * Define el valor de la propiedad projectaccount.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROJECTACCOUNT(String value) {
        this.projectaccount = value;
    }

    /**
     * Obtiene el valor de la propiedad retriesforadvice.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRETRIESFORADVICE() {
        return retriesforadvice;
    }

    /**
     * Define el valor de la propiedad retriesforadvice.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRETRIESFORADVICE(BigDecimal value) {
        this.retriesforadvice = value;
    }

    /**
     * Obtiene el valor de la propiedad ratechangeaction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECHANGEACTION() {
        return ratechangeaction;
    }

    /**
     * Define el valor de la propiedad ratechangeaction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECHANGEACTION(String value) {
        this.ratechangeaction = value;
    }

    /**
     * Obtiene el valor de la propiedad partialreleaseblock.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARTIALRELEASEBLOCK() {
        return partialreleaseblock;
    }

    /**
     * Define el valor de la propiedad partialreleaseblock.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARTIALRELEASEBLOCK(String value) {
        this.partialreleaseblock = value;
    }

    /**
     * Obtiene el valor de la propiedad adjustinterestdiscounted.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADJUSTINTERESTDISCOUNTED() {
        return adjustinterestdiscounted;
    }

    /**
     * Define el valor de la propiedad adjustinterestdiscounted.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADJUSTINTERESTDISCOUNTED(String value) {
        this.adjustinterestdiscounted = value;
    }

    /**
     * Obtiene el valor de la propiedad graceperiodcomp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGRACEPERIODCOMP() {
        return graceperiodcomp;
    }

    /**
     * Define el valor de la propiedad graceperiodcomp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGRACEPERIODCOMP(String value) {
        this.graceperiodcomp = value;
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

    /**
     * Obtiene el valor de la propiedad adhocholidayrev.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADHOCHOLIDAYREV() {
        return adhocholidayrev;
    }

    /**
     * Define el valor de la propiedad adhocholidayrev.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADHOCHOLIDAYREV(String value) {
        this.adhocholidayrev = value;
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
     * Obtiene el valor de la propiedad iofpaymentmethod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIOFPAYMENTMETHOD() {
        return iofpaymentmethod;
    }

    /**
     * Define el valor de la propiedad iofpaymentmethod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIOFPAYMENTMETHOD(String value) {
        this.iofpaymentmethod = value;
    }

    /**
     * Obtiene el valor de la propiedad rollconslmtgracedys.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getROLLCONSLMTGRACEDYS() {
        return rollconslmtgracedys;
    }

    /**
     * Define el valor de la propiedad rollconslmtgracedys.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setROLLCONSLMTGRACEDYS(String value) {
        this.rollconslmtgracedys = value;
    }

    /**
     * Obtiene el valor de la propiedad provisioningmode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROVISIONINGMODE() {
        return provisioningmode;
    }

    /**
     * Define el valor de la propiedad provisioningmode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROVISIONINGMODE(String value) {
        this.provisioningmode = value;
    }

    /**
     * Obtiene el valor de la propiedad regenbillnotc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREGENBILLNOTC() {
        return regenbillnotc;
    }

    /**
     * Define el valor de la propiedad regenbillnotc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREGENBILLNOTC(String value) {
        this.regenbillnotc = value;
    }

    /**
     * Obtiene el valor de la propiedad adjustdue.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADJUSTDUE() {
        return adjustdue;
    }

    /**
     * Define el valor de la propiedad adjustdue.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADJUSTDUE(String value) {
        this.adjustdue = value;
    }

    /**
     * Obtiene el valor de la propiedad ibanacctype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIBANACCTYPE() {
        return ibanacctype;
    }

    /**
     * Define el valor de la propiedad ibanacctype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIBANACCTYPE(String value) {
        this.ibanacctype = value;
    }

    /**
     * Obtiene el valor de la propiedad filoanproduct.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFILOANPRODUCT() {
        return filoanproduct;
    }

    /**
     * Define el valor de la propiedad filoanproduct.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFILOANPRODUCT(String value) {
        this.filoanproduct = value;
    }

    /**
     * Obtiene el valor de la propiedad brnrestlist.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNRESTLIST() {
        return brnrestlist;
    }

    /**
     * Define el valor de la propiedad brnrestlist.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNRESTLIST(String value) {
        this.brnrestlist = value;
    }

    /**
     * Obtiene el valor de la propiedad catgreslist.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCATGRESLIST() {
        return catgreslist;
    }

    /**
     * Define el valor de la propiedad catgreslist.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCATGRESLIST(String value) {
        this.catgreslist = value;
    }

    /**
     * Obtiene el valor de la propiedad ccyrestlist.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCCYRESTLIST() {
        return ccyrestlist;
    }

    /**
     * Define el valor de la propiedad ccyrestlist.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCCYRESTLIST(String value) {
        this.ccyrestlist = value;
    }

    /**
     * Obtiene el valor de la propiedad intcalcreq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTCALCREQ() {
        return intcalcreq;
    }

    /**
     * Define el valor de la propiedad intcalcreq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTCALCREQ(String value) {
        this.intcalcreq = value;
    }

    /**
     * Obtiene el valor de la propiedad stchcustomerrating.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTCHCUSTOMERRATING() {
        return stchcustomerrating;
    }

    /**
     * Define el valor de la propiedad stchcustomerrating.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTCHCUSTOMERRATING(String value) {
        this.stchcustomerrating = value;
    }

    /**
     * Obtiene el valor de la propiedad maxpayduedatek.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXPAYDUEDATEK() {
        return maxpayduedatek;
    }

    /**
     * Define el valor de la propiedad maxpayduedatek.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXPAYDUEDATEK(BigDecimal value) {
        this.maxpayduedatek = value;
    }

    /**
     * Obtiene el valor de la propiedad maxinitialgracedays.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXINITIALGRACEDAYS() {
        return maxinitialgracedays;
    }

    /**
     * Define el valor de la propiedad maxinitialgracedays.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXINITIALGRACEDAYS(BigDecimal value) {
        this.maxinitialgracedays = value;
    }

    /**
     * Obtiene el valor de la propiedad bearproduct.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBEARPRODUCT() {
        return bearproduct;
    }

    /**
     * Define el valor de la propiedad bearproduct.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBEARPRODUCT(String value) {
        this.bearproduct = value;
    }

    /**
     * Obtiene el valor de la propiedad indirectpaymentgl.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINDIRECTPAYMENTGL() {
        return indirectpaymentgl;
    }

    /**
     * Define el valor de la propiedad indirectpaymentgl.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINDIRECTPAYMENTGL(String value) {
        this.indirectpaymentgl = value;
    }

    /**
     * Obtiene el valor de la propiedad fundentity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNDENTITY() {
        return fundentity;
    }

    /**
     * Define el valor de la propiedad fundentity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNDENTITY(String value) {
        this.fundentity = value;
    }

    /**
     * Obtiene el valor de la propiedad liabprdcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIABPRDCD() {
        return liabprdcd;
    }

    /**
     * Define el valor de la propiedad liabprdcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIABPRDCD(String value) {
        this.liabprdcd = value;
    }

    /**
     * Obtiene el valor de la propiedad productfamily.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTFAMILY() {
        return productfamily;
    }

    /**
     * Define el valor de la propiedad productfamily.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTFAMILY(String value) {
        this.productfamily = value;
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
     * Obtiene el valor de la propiedad modno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMODNO() {
        return modno;
    }

    /**
     * Define el valor de la propiedad modno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMODNO(BigDecimal value) {
        this.modno = value;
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
     * Gets the value of the holperiodDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the holperiodDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHolperiodDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.HolperiodDet }
     * 
     * 
     * @return
     *     The value of the holperiodDet property.
     */
    public List<ProductFullType.HolperiodDet> getHolperiodDet() {
        if (holperiodDet == null) {
            holperiodDet = new ArrayList<>();
        }
        return this.holperiodDet;
    }

    /**
     * Gets the value of the rollcompDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rollcompDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRollcompDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.RollcompDet }
     * 
     * 
     * @return
     *     The value of the rollcompDet property.
     */
    public List<ProductFullType.RollcompDet> getRollcompDet() {
        if (rollcompDet == null) {
            rollcompDet = new ArrayList<>();
        }
        return this.rollcompDet;
    }

    /**
     * Gets the value of the statusLevel property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the statusLevel property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStatusLevel().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.StatusLevel }
     * 
     * 
     * @return
     *     The value of the statusLevel property.
     */
    public List<ProductFullType.StatusLevel> getStatusLevel() {
        if (statusLevel == null) {
            statusLevel = new ArrayList<>();
        }
        return this.statusLevel;
    }

    /**
     * Gets the value of the componentDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the componentDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getComponentDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ComponentDet }
     * 
     * 
     * @return
     *     The value of the componentDet property.
     */
    public List<ProductFullType.ComponentDet> getComponentDet() {
        if (componentDet == null) {
            componentDet = new ArrayList<>();
        }
        return this.componentDet;
    }

    /**
     * Gets the value of the rekeyDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rekeyDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRekeyDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.RekeyDet }
     * 
     * 
     * @return
     *     The value of the rekeyDet property.
     */
    public List<ProductFullType.RekeyDet> getRekeyDet() {
        if (rekeyDet == null) {
            rekeyDet = new ArrayList<>();
        }
        return this.rekeyDet;
    }

    /**
     * Obtiene el valor de la propiedad cvsLiq.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.CvsLiq }
     *     
     */
    public ProductFullType.CvsLiq getCvsLiq() {
        return cvsLiq;
    }

    /**
     * Define el valor de la propiedad cvsLiq.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.CvsLiq }
     *     
     */
    public void setCvsLiq(ProductFullType.CvsLiq value) {
        this.cvsLiq = value;
    }

    /**
     * Obtiene el valor de la propiedad prodSummary.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.ProdSummary }
     *     
     */
    public ProductFullType.ProdSummary getProdSummary() {
        return prodSummary;
    }

    /**
     * Define el valor de la propiedad prodSummary.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.ProdSummary }
     *     
     */
    public void setProdSummary(ProductFullType.ProdSummary value) {
        this.prodSummary = value;
    }

    /**
     * Obtiene el valor de la propiedad loanTopup.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.LoanTopup }
     *     
     */
    public ProductFullType.LoanTopup getLoanTopup() {
        return loanTopup;
    }

    /**
     * Define el valor de la propiedad loanTopup.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.LoanTopup }
     *     
     */
    public void setLoanTopup(ProductFullType.LoanTopup value) {
        this.loanTopup = value;
    }

    /**
     * Gets the value of the productEventUdfC property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the productEventUdfC property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductEventUdfC().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ProductEventUdfC }
     * 
     * 
     * @return
     *     The value of the productEventUdfC property.
     */
    public List<ProductFullType.ProductEventUdfC> getProductEventUdfC() {
        if (productEventUdfC == null) {
            productEventUdfC = new ArrayList<>();
        }
        return this.productEventUdfC;
    }

    /**
     * Gets the value of the productEventUdfN property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the productEventUdfN property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductEventUdfN().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ProductEventUdfN }
     * 
     * 
     * @return
     *     The value of the productEventUdfN property.
     */
    public List<ProductFullType.ProductEventUdfN> getProductEventUdfN() {
        if (productEventUdfN == null) {
            productEventUdfN = new ArrayList<>();
        }
        return this.productEventUdfN;
    }

    /**
     * Gets the value of the productEventUdfD property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the productEventUdfD property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProductEventUdfD().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProductFullType.ProductEventUdfD }
     * 
     * 
     * @return
     *     The value of the productEventUdfD property.
     */
    public List<ProductFullType.ProductEventUdfD> getProductEventUdfD() {
        if (productEventUdfD == null) {
            productEventUdfD = new ArrayList<>();
        }
        return this.productEventUdfD;
    }

    /**
     * Obtiene el valor de la propiedad deterioration.
     * 
     * @return
     *     possible object is
     *     {@link ProductFullType.Deterioration }
     *     
     */
    public ProductFullType.Deterioration getDeterioration() {
        return deterioration;
    }

    /**
     * Define el valor de la propiedad deterioration.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductFullType.Deterioration }
     *     
     */
    public void setDeterioration(ProductFullType.Deterioration value) {
        this.deterioration = value;
    }

    /**
     * Obtiene el valor de la propiedad productMisDetails.
     * 
     * @return
     *     possible object is
     *     {@link ProdMisDetailsFullType }
     *     
     */
    public ProdMisDetailsFullType getProductMisDetails() {
        return productMisDetails;
    }

    /**
     * Define el valor de la propiedad productMisDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdMisDetailsFullType }
     *     
     */
    public void setProductMisDetails(ProdMisDetailsFullType value) {
        this.productMisDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad prdDtlsDef.
     * 
     * @return
     *     possible object is
     *     {@link UserDataElmntFullType }
     *     
     */
    public UserDataElmntFullType getPrdDtlsDef() {
        return prdDtlsDef;
    }

    /**
     * Define el valor de la propiedad prdDtlsDef.
     * 
     * @param value
     *     allowed object is
     *     {@link UserDataElmntFullType }
     *     
     */
    public void setPrdDtlsDef(UserDataElmntFullType value) {
        this.prdDtlsDef = value;
    }

    /**
     * Obtiene el valor de la propiedad prodDetRth.
     * 
     * @return
     *     possible object is
     *     {@link RoleHeadMapFullType }
     *     
     */
    public RoleHeadMapFullType getProdDetRth() {
        return prodDetRth;
    }

    /**
     * Define el valor de la propiedad prodDetRth.
     * 
     * @param value
     *     allowed object is
     *     {@link RoleHeadMapFullType }
     *     
     */
    public void setProdDetRth(RoleHeadMapFullType value) {
        this.prodDetRth = value;
    }

    /**
     * Obtiene el valor de la propiedad prdDtlsNotc.
     * 
     * @return
     *     possible object is
     *     {@link NoticStmntFullType }
     *     
     */
    public NoticStmntFullType getPrdDtlsNotc() {
        return prdDtlsNotc;
    }

    /**
     * Define el valor de la propiedad prdDtlsNotc.
     * 
     * @param value
     *     allowed object is
     *     {@link NoticStmntFullType }
     *     
     */
    public void setPrdDtlsNotc(NoticStmntFullType value) {
        this.prdDtlsNotc = value;
    }

    /**
     * Obtiene el valor de la propiedad prdDtls.
     * 
     * @return
     *     possible object is
     *     {@link ProdEventFullType }
     *     
     */
    public ProdEventFullType getPrdDtls() {
        return prdDtls;
    }

    /**
     * Define el valor de la propiedad prdDtls.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdEventFullType }
     *     
     */
    public void setPrdDtls(ProdEventFullType value) {
        this.prdDtls = value;
    }

    /**
     * Obtiene el valor de la propiedad prodCredit.
     * 
     * @return
     *     possible object is
     *     {@link CreditScoreFullType }
     *     
     */
    public CreditScoreFullType getProdCredit() {
        return prodCredit;
    }

    /**
     * Define el valor de la propiedad prodCredit.
     * 
     * @param value
     *     allowed object is
     *     {@link CreditScoreFullType }
     *     
     */
    public void setProdCredit(CreditScoreFullType value) {
        this.prodCredit = value;
    }

    /**
     * Obtiene el valor de la propiedad productMadc.
     * 
     * @return
     *     possible object is
     *     {@link AmtCalMethdFullType }
     *     
     */
    public AmtCalMethdFullType getProductMadc() {
        return productMadc;
    }

    /**
     * Define el valor de la propiedad productMadc.
     * 
     * @param value
     *     allowed object is
     *     {@link AmtCalMethdFullType }
     *     
     */
    public void setProductMadc(AmtCalMethdFullType value) {
        this.productMadc = value;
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
     *         <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTPOSTREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INCLUDEINEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSYR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GRCDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VERFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSFRMCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IRRAPP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PENBASCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIODICITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PM_FORMULA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BALTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MORPERD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MORPERDUN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRFREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRSTMTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ACCRSTDATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRPMTTHCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRPMTTHAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMPOUNDINGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQUIDATION_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACK_RECEIVABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACK_PAYABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXP_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WITHHOLD_TAX_PER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DEF_CHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEGATIVEINTEREST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INC_IN_PENAL_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INCLUDEBASERATECALC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE_CONV_DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE_PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCRUE_ON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONT_POST_MATURITY_UNTIL_WOFF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSURANCE_TERMINATION_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Dflt-Schedules" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="STARTMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLSSN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CAPTLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DUEON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Comp-Frm-Intermediate" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="BKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INTERMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Intermediate-Expr" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Intermediate-Elem" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="Comp-Frm-Moratorium" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DFLTMORFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MORLIQFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LIQMORTOEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Moratorium-Expr" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Moratorium-Elem" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="Comp-Frm-Book" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMORT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMORTBASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="Book-Expr" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Book-Elem" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="Install-Status" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STATRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPPENACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Stsh-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Stsh-Chgs" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Stsh-Polcs" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "cmpname",
        "cmpdesc",
        "cmptype",
        "maincmp",
        "cmpccy",
        "intpostreq",
        "reptype",
        "propreq",
        "includeinemi",
        "daysmth",
        "daysyr",
        "grcdays",
        "verfunds",
        "daysfrmccy",
        "irrapp",
        "splint",
        "penbascmp",
        "priodicity",
        "pmformulatype",
        "rateuse",
        "baselem",
        "baltype",
        "morperd",
        "morperdun",
        "accrreq",
        "accrfreq",
        "accrstmth",
        "accrstdate",
        "prpmtthccy",
        "prpmtthamt",
        "compoundingreq",
        "liquidationmode",
        "trackreceivable",
        "trackpayable",
        "expflag",
        "withholdtaxper",
        "defcharge",
        "negativeinterest",
        "incinpenalbasis",
        "includebaseratecalc",
        "rateconvdaysyear",
        "rateperiod",
        "accrueon",
        "contpostmaturityuntilwoff",
        "insuranceterminationdays",
        "dfltSchedules",
        "compFrmIntermediate",
        "compFrmMoratorium",
        "compFrmBook",
        "installStatus"
    })
    public static class ComponentDet {

        @XmlElement(name = "CMPNAME")
        protected String cmpname;
        @XmlElement(name = "CMPDESC")
        protected String cmpdesc;
        @XmlElement(name = "CMPTYPE")
        protected String cmptype;
        @XmlElement(name = "MAINCMP")
        protected String maincmp;
        @XmlElement(name = "CMPCCY")
        protected String cmpccy;
        @XmlElement(name = "INTPOSTREQ")
        protected String intpostreq;
        @XmlElement(name = "REPTYPE")
        protected String reptype;
        @XmlElement(name = "PROPREQ")
        protected String propreq;
        @XmlElement(name = "INCLUDEINEMI")
        protected String includeinemi;
        @XmlElement(name = "DAYSMTH")
        protected String daysmth;
        @XmlElement(name = "DAYSYR")
        protected String daysyr;
        @XmlElement(name = "GRCDAYS")
        protected BigDecimal grcdays;
        @XmlElement(name = "VERFUNDS")
        protected String verfunds;
        @XmlElement(name = "DAYSFRMCCY")
        protected String daysfrmccy;
        @XmlElement(name = "IRRAPP")
        protected String irrapp;
        @XmlElement(name = "SPLINT")
        protected String splint;
        @XmlElement(name = "PENBASCMP")
        protected String penbascmp;
        @XmlElement(name = "PRIODICITY")
        protected String priodicity;
        @XmlElement(name = "PM_FORMULA_TYPE")
        protected String pmformulatype;
        @XmlElement(name = "RATEUSE")
        protected String rateuse;
        @XmlElement(name = "BASELEM")
        protected String baselem;
        @XmlElement(name = "BALTYPE")
        protected String baltype;
        @XmlElement(name = "MORPERD")
        protected BigDecimal morperd;
        @XmlElement(name = "MORPERDUN")
        protected String morperdun;
        @XmlElement(name = "ACCRREQ")
        protected String accrreq;
        @XmlElement(name = "ACCRFREQ")
        protected String accrfreq;
        @XmlElement(name = "ACCRSTMTH")
        protected BigDecimal accrstmth;
        @XmlElement(name = "ACCRSTDATE")
        protected BigDecimal accrstdate;
        @XmlElement(name = "PRPMTTHCCY")
        protected String prpmtthccy;
        @XmlElement(name = "PRPMTTHAMT")
        protected BigDecimal prpmtthamt;
        @XmlElement(name = "COMPOUNDINGREQ")
        protected String compoundingreq;
        @XmlElement(name = "LIQUIDATION_MODE")
        protected String liquidationmode;
        @XmlElement(name = "TRACK_RECEIVABLE")
        protected String trackreceivable;
        @XmlElement(name = "TRACK_PAYABLE")
        protected String trackpayable;
        @XmlElement(name = "EXP_FLAG")
        protected String expflag;
        @XmlElement(name = "WITHHOLD_TAX_PER")
        protected BigDecimal withholdtaxper;
        @XmlElement(name = "DEF_CHARGE")
        protected String defcharge;
        @XmlElement(name = "NEGATIVEINTEREST")
        protected String negativeinterest;
        @XmlElement(name = "INC_IN_PENAL_BASIS")
        protected String incinpenalbasis;
        @XmlElement(name = "INCLUDEBASERATECALC")
        protected String includebaseratecalc;
        @XmlElement(name = "RATE_CONV_DAYS_YEAR")
        protected String rateconvdaysyear;
        @XmlElement(name = "RATE_PERIOD")
        protected String rateperiod;
        @XmlElement(name = "ACCRUE_ON")
        protected String accrueon;
        @XmlElement(name = "CONT_POST_MATURITY_UNTIL_WOFF")
        protected String contpostmaturityuntilwoff;
        @XmlElement(name = "INSURANCE_TERMINATION_DAYS")
        protected BigDecimal insuranceterminationdays;
        @XmlElement(name = "Dflt-Schedules")
        protected List<ProductFullType.ComponentDet.DfltSchedules> dfltSchedules;
        @XmlElement(name = "Comp-Frm-Intermediate")
        protected List<ProductFullType.ComponentDet.CompFrmIntermediate> compFrmIntermediate;
        @XmlElement(name = "Comp-Frm-Moratorium")
        protected List<ProductFullType.ComponentDet.CompFrmMoratorium> compFrmMoratorium;
        @XmlElement(name = "Comp-Frm-Book")
        protected List<ProductFullType.ComponentDet.CompFrmBook> compFrmBook;
        @XmlElement(name = "Install-Status")
        protected List<ProductFullType.ComponentDet.InstallStatus> installStatus;

        /**
         * Obtiene el valor de la propiedad cmpname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPNAME() {
            return cmpname;
        }

        /**
         * Define el valor de la propiedad cmpname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPNAME(String value) {
            this.cmpname = value;
        }

        /**
         * Obtiene el valor de la propiedad cmpdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPDESC() {
            return cmpdesc;
        }

        /**
         * Define el valor de la propiedad cmpdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPDESC(String value) {
            this.cmpdesc = value;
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
         * Obtiene el valor de la propiedad maincmp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCMP() {
            return maincmp;
        }

        /**
         * Define el valor de la propiedad maincmp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCMP(String value) {
            this.maincmp = value;
        }

        /**
         * Obtiene el valor de la propiedad cmpccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPCCY() {
            return cmpccy;
        }

        /**
         * Define el valor de la propiedad cmpccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPCCY(String value) {
            this.cmpccy = value;
        }

        /**
         * Obtiene el valor de la propiedad intpostreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTPOSTREQ() {
            return intpostreq;
        }

        /**
         * Define el valor de la propiedad intpostreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTPOSTREQ(String value) {
            this.intpostreq = value;
        }

        /**
         * Obtiene el valor de la propiedad reptype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREPTYPE() {
            return reptype;
        }

        /**
         * Define el valor de la propiedad reptype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREPTYPE(String value) {
            this.reptype = value;
        }

        /**
         * Obtiene el valor de la propiedad propreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPREQ() {
            return propreq;
        }

        /**
         * Define el valor de la propiedad propreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPREQ(String value) {
            this.propreq = value;
        }

        /**
         * Obtiene el valor de la propiedad includeinemi.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCLUDEINEMI() {
            return includeinemi;
        }

        /**
         * Define el valor de la propiedad includeinemi.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCLUDEINEMI(String value) {
            this.includeinemi = value;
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
         * Obtiene el valor de la propiedad daysyr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSYR() {
            return daysyr;
        }

        /**
         * Define el valor de la propiedad daysyr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSYR(String value) {
            this.daysyr = value;
        }

        /**
         * Obtiene el valor de la propiedad grcdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getGRCDAYS() {
            return grcdays;
        }

        /**
         * Define el valor de la propiedad grcdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setGRCDAYS(BigDecimal value) {
            this.grcdays = value;
        }

        /**
         * Obtiene el valor de la propiedad verfunds.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVERFUNDS() {
            return verfunds;
        }

        /**
         * Define el valor de la propiedad verfunds.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVERFUNDS(String value) {
            this.verfunds = value;
        }

        /**
         * Obtiene el valor de la propiedad daysfrmccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSFRMCCY() {
            return daysfrmccy;
        }

        /**
         * Define el valor de la propiedad daysfrmccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSFRMCCY(String value) {
            this.daysfrmccy = value;
        }

        /**
         * Obtiene el valor de la propiedad irrapp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRAPP() {
            return irrapp;
        }

        /**
         * Define el valor de la propiedad irrapp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRAPP(String value) {
            this.irrapp = value;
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
         * Obtiene el valor de la propiedad penbascmp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENBASCMP() {
            return penbascmp;
        }

        /**
         * Define el valor de la propiedad penbascmp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENBASCMP(String value) {
            this.penbascmp = value;
        }

        /**
         * Obtiene el valor de la propiedad priodicity.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRIODICITY() {
            return priodicity;
        }

        /**
         * Define el valor de la propiedad priodicity.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRIODICITY(String value) {
            this.priodicity = value;
        }

        /**
         * Obtiene el valor de la propiedad pmformulatype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPMFORMULATYPE() {
            return pmformulatype;
        }

        /**
         * Define el valor de la propiedad pmformulatype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPMFORMULATYPE(String value) {
            this.pmformulatype = value;
        }

        /**
         * Obtiene el valor de la propiedad rateuse.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEUSE() {
            return rateuse;
        }

        /**
         * Define el valor de la propiedad rateuse.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEUSE(String value) {
            this.rateuse = value;
        }

        /**
         * Obtiene el valor de la propiedad baselem.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASELEM() {
            return baselem;
        }

        /**
         * Define el valor de la propiedad baselem.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASELEM(String value) {
            this.baselem = value;
        }

        /**
         * Obtiene el valor de la propiedad baltype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBALTYPE() {
            return baltype;
        }

        /**
         * Define el valor de la propiedad baltype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBALTYPE(String value) {
            this.baltype = value;
        }

        /**
         * Obtiene el valor de la propiedad morperd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMORPERD() {
            return morperd;
        }

        /**
         * Define el valor de la propiedad morperd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMORPERD(BigDecimal value) {
            this.morperd = value;
        }

        /**
         * Obtiene el valor de la propiedad morperdun.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMORPERDUN() {
            return morperdun;
        }

        /**
         * Define el valor de la propiedad morperdun.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMORPERDUN(String value) {
            this.morperdun = value;
        }

        /**
         * Obtiene el valor de la propiedad accrreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRREQ() {
            return accrreq;
        }

        /**
         * Define el valor de la propiedad accrreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRREQ(String value) {
            this.accrreq = value;
        }

        /**
         * Obtiene el valor de la propiedad accrfreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRFREQ() {
            return accrfreq;
        }

        /**
         * Define el valor de la propiedad accrfreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRFREQ(String value) {
            this.accrfreq = value;
        }

        /**
         * Obtiene el valor de la propiedad accrstmth.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRSTMTH() {
            return accrstmth;
        }

        /**
         * Define el valor de la propiedad accrstmth.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRSTMTH(BigDecimal value) {
            this.accrstmth = value;
        }

        /**
         * Obtiene el valor de la propiedad accrstdate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getACCRSTDATE() {
            return accrstdate;
        }

        /**
         * Define el valor de la propiedad accrstdate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setACCRSTDATE(BigDecimal value) {
            this.accrstdate = value;
        }

        /**
         * Obtiene el valor de la propiedad prpmtthccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRPMTTHCCY() {
            return prpmtthccy;
        }

        /**
         * Define el valor de la propiedad prpmtthccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRPMTTHCCY(String value) {
            this.prpmtthccy = value;
        }

        /**
         * Obtiene el valor de la propiedad prpmtthamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRPMTTHAMT() {
            return prpmtthamt;
        }

        /**
         * Define el valor de la propiedad prpmtthamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRPMTTHAMT(BigDecimal value) {
            this.prpmtthamt = value;
        }

        /**
         * Obtiene el valor de la propiedad compoundingreq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPOUNDINGREQ() {
            return compoundingreq;
        }

        /**
         * Define el valor de la propiedad compoundingreq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPOUNDINGREQ(String value) {
            this.compoundingreq = value;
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
         * Obtiene el valor de la propiedad trackreceivable.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACKRECEIVABLE() {
            return trackreceivable;
        }

        /**
         * Define el valor de la propiedad trackreceivable.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACKRECEIVABLE(String value) {
            this.trackreceivable = value;
        }

        /**
         * Obtiene el valor de la propiedad trackpayable.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACKPAYABLE() {
            return trackpayable;
        }

        /**
         * Define el valor de la propiedad trackpayable.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACKPAYABLE(String value) {
            this.trackpayable = value;
        }

        /**
         * Obtiene el valor de la propiedad expflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXPFLAG() {
            return expflag;
        }

        /**
         * Define el valor de la propiedad expflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXPFLAG(String value) {
            this.expflag = value;
        }

        /**
         * Obtiene el valor de la propiedad withholdtaxper.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getWITHHOLDTAXPER() {
            return withholdtaxper;
        }

        /**
         * Define el valor de la propiedad withholdtaxper.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setWITHHOLDTAXPER(BigDecimal value) {
            this.withholdtaxper = value;
        }

        /**
         * Obtiene el valor de la propiedad defcharge.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDEFCHARGE() {
            return defcharge;
        }

        /**
         * Define el valor de la propiedad defcharge.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDEFCHARGE(String value) {
            this.defcharge = value;
        }

        /**
         * Obtiene el valor de la propiedad negativeinterest.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGATIVEINTEREST() {
            return negativeinterest;
        }

        /**
         * Define el valor de la propiedad negativeinterest.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGATIVEINTEREST(String value) {
            this.negativeinterest = value;
        }

        /**
         * Obtiene el valor de la propiedad incinpenalbasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCINPENALBASIS() {
            return incinpenalbasis;
        }

        /**
         * Define el valor de la propiedad incinpenalbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCINPENALBASIS(String value) {
            this.incinpenalbasis = value;
        }

        /**
         * Obtiene el valor de la propiedad includebaseratecalc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINCLUDEBASERATECALC() {
            return includebaseratecalc;
        }

        /**
         * Define el valor de la propiedad includebaseratecalc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINCLUDEBASERATECALC(String value) {
            this.includebaseratecalc = value;
        }

        /**
         * Obtiene el valor de la propiedad rateconvdaysyear.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECONVDAYSYEAR() {
            return rateconvdaysyear;
        }

        /**
         * Define el valor de la propiedad rateconvdaysyear.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECONVDAYSYEAR(String value) {
            this.rateconvdaysyear = value;
        }

        /**
         * Obtiene el valor de la propiedad rateperiod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEPERIOD() {
            return rateperiod;
        }

        /**
         * Define el valor de la propiedad rateperiod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEPERIOD(String value) {
            this.rateperiod = value;
        }

        /**
         * Obtiene el valor de la propiedad accrueon.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCRUEON() {
            return accrueon;
        }

        /**
         * Define el valor de la propiedad accrueon.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCRUEON(String value) {
            this.accrueon = value;
        }

        /**
         * Obtiene el valor de la propiedad contpostmaturityuntilwoff.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTPOSTMATURITYUNTILWOFF() {
            return contpostmaturityuntilwoff;
        }

        /**
         * Define el valor de la propiedad contpostmaturityuntilwoff.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTPOSTMATURITYUNTILWOFF(String value) {
            this.contpostmaturityuntilwoff = value;
        }

        /**
         * Obtiene el valor de la propiedad insuranceterminationdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSURANCETERMINATIONDAYS() {
            return insuranceterminationdays;
        }

        /**
         * Define el valor de la propiedad insuranceterminationdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSURANCETERMINATIONDAYS(BigDecimal value) {
            this.insuranceterminationdays = value;
        }

        /**
         * Gets the value of the dfltSchedules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the dfltSchedules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDfltSchedules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.DfltSchedules }
         * 
         * 
         * @return
         *     The value of the dfltSchedules property.
         */
        public List<ProductFullType.ComponentDet.DfltSchedules> getDfltSchedules() {
            if (dfltSchedules == null) {
                dfltSchedules = new ArrayList<>();
            }
            return this.dfltSchedules;
        }

        /**
         * Gets the value of the compFrmIntermediate property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compFrmIntermediate property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompFrmIntermediate().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.CompFrmIntermediate }
         * 
         * 
         * @return
         *     The value of the compFrmIntermediate property.
         */
        public List<ProductFullType.ComponentDet.CompFrmIntermediate> getCompFrmIntermediate() {
            if (compFrmIntermediate == null) {
                compFrmIntermediate = new ArrayList<>();
            }
            return this.compFrmIntermediate;
        }

        /**
         * Gets the value of the compFrmMoratorium property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compFrmMoratorium property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompFrmMoratorium().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.CompFrmMoratorium }
         * 
         * 
         * @return
         *     The value of the compFrmMoratorium property.
         */
        public List<ProductFullType.ComponentDet.CompFrmMoratorium> getCompFrmMoratorium() {
            if (compFrmMoratorium == null) {
                compFrmMoratorium = new ArrayList<>();
            }
            return this.compFrmMoratorium;
        }

        /**
         * Gets the value of the compFrmBook property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compFrmBook property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompFrmBook().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.CompFrmBook }
         * 
         * 
         * @return
         *     The value of the compFrmBook property.
         */
        public List<ProductFullType.ComponentDet.CompFrmBook> getCompFrmBook() {
            if (compFrmBook == null) {
                compFrmBook = new ArrayList<>();
            }
            return this.compFrmBook;
        }

        /**
         * Gets the value of the installStatus property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the installStatus property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getInstallStatus().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.ComponentDet.InstallStatus }
         * 
         * 
         * @return
         *     The value of the installStatus property.
         */
        public List<ProductFullType.ComponentDet.InstallStatus> getInstallStatus() {
            if (installStatus == null) {
                installStatus = new ArrayList<>();
            }
            return this.installStatus;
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
         *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMORT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMORTBASELEM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="Book-Expr" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Book-Elem" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "formula",
            "amort",
            "rndupto",
            "cmpddays",
            "cmpdmon",
            "cmpdyr",
            "amortbaselem",
            "rndupdwn",
            "duedateson",
            "startmonth",
            "bookExpr",
            "bookElem"
        })
        public static class CompFrmBook {

            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "AMORT")
            protected String amort;
            @XmlElement(name = "RNDUPTO")
            protected BigDecimal rndupto;
            @XmlElement(name = "CMPDDAYS")
            protected BigDecimal cmpddays;
            @XmlElement(name = "CMPDMON")
            protected BigDecimal cmpdmon;
            @XmlElement(name = "CMPDYR")
            protected BigDecimal cmpdyr;
            @XmlElement(name = "AMORTBASELEM")
            protected String amortbaselem;
            @XmlElement(name = "RNDUPDWN")
            protected String rndupdwn;
            @XmlElement(name = "DUE_DATES_ON")
            protected BigDecimal duedateson;
            @XmlElement(name = "START_MONTH")
            protected BigDecimal startmonth;
            @XmlElement(name = "Book-Expr")
            protected List<ProductFullType.ComponentDet.CompFrmBook.BookExpr> bookExpr;
            @XmlElement(name = "Book-Elem")
            protected List<ProductFullType.ComponentDet.CompFrmBook.BookElem> bookElem;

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
             * Obtiene el valor de la propiedad amort.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMORT() {
                return amort;
            }

            /**
             * Define el valor de la propiedad amort.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORT(String value) {
                this.amort = value;
            }

            /**
             * Obtiene el valor de la propiedad rndupto.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRNDUPTO() {
                return rndupto;
            }

            /**
             * Define el valor de la propiedad rndupto.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRNDUPTO(BigDecimal value) {
                this.rndupto = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpddays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDDAYS() {
                return cmpddays;
            }

            /**
             * Define el valor de la propiedad cmpddays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDDAYS(BigDecimal value) {
                this.cmpddays = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpdmon.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDMON() {
                return cmpdmon;
            }

            /**
             * Define el valor de la propiedad cmpdmon.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDMON(BigDecimal value) {
                this.cmpdmon = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpdyr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDYR() {
                return cmpdyr;
            }

            /**
             * Define el valor de la propiedad cmpdyr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDYR(BigDecimal value) {
                this.cmpdyr = value;
            }

            /**
             * Obtiene el valor de la propiedad amortbaselem.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAMORTBASELEM() {
                return amortbaselem;
            }

            /**
             * Define el valor de la propiedad amortbaselem.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMORTBASELEM(String value) {
                this.amortbaselem = value;
            }

            /**
             * Obtiene el valor de la propiedad rndupdwn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRNDUPDWN() {
                return rndupdwn;
            }

            /**
             * Define el valor de la propiedad rndupdwn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRNDUPDWN(String value) {
                this.rndupdwn = value;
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
             * Obtiene el valor de la propiedad startmonth.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTMONTH() {
                return startmonth;
            }

            /**
             * Define el valor de la propiedad startmonth.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTMONTH(BigDecimal value) {
                this.startmonth = value;
            }

            /**
             * Gets the value of the bookExpr property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the bookExpr property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getBookExpr().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmBook.BookExpr }
             * 
             * 
             * @return
             *     The value of the bookExpr property.
             */
            public List<ProductFullType.ComponentDet.CompFrmBook.BookExpr> getBookExpr() {
                if (bookExpr == null) {
                    bookExpr = new ArrayList<>();
                }
                return this.bookExpr;
            }

            /**
             * Gets the value of the bookElem property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the bookElem property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getBookElem().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmBook.BookElem }
             * 
             * 
             * @return
             *     The value of the bookElem property.
             */
            public List<ProductFullType.ComponentDet.CompFrmBook.BookElem> getBookElem() {
                if (bookElem == null) {
                    bookElem = new ArrayList<>();
                }
                return this.bookElem;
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
             *         <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "elemdatatype",
                "elemid",
                "elemtype"
            })
            public static class BookElem {

                @XmlElement(name = "ELEM_DATATYPE")
                protected String elemdatatype;
                @XmlElement(name = "ELEM_ID")
                protected String elemid;
                @XmlElement(name = "ELEM_TYPE")
                protected String elemtype;

                /**
                 * Obtiene el valor de la propiedad elemdatatype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMDATATYPE() {
                    return elemdatatype;
                }

                /**
                 * Define el valor de la propiedad elemdatatype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMDATATYPE(String value) {
                    this.elemdatatype = value;
                }

                /**
                 * Obtiene el valor de la propiedad elemid.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMID() {
                    return elemid;
                }

                /**
                 * Define el valor de la propiedad elemid.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMID(String value) {
                    this.elemid = value;
                }

                /**
                 * Obtiene el valor de la propiedad elemtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMTYPE() {
                    return elemtype;
                }

                /**
                 * Define el valor de la propiedad elemtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMTYPE(String value) {
                    this.elemtype = value;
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
             *         <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "exprline",
                "cond",
                "result",
                "frmtype"
            })
            public static class BookExpr {

                @XmlElement(name = "EXPRLINE")
                protected BigDecimal exprline;
                @XmlElement(name = "COND")
                protected String cond;
                @XmlElement(name = "RESULT")
                protected String result;
                @XmlElement(name = "FRMTYPE")
                protected String frmtype;

                /**
                 * Obtiene el valor de la propiedad exprline.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getEXPRLINE() {
                    return exprline;
                }

                /**
                 * Define el valor de la propiedad exprline.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setEXPRLINE(BigDecimal value) {
                    this.exprline = value;
                }

                /**
                 * Obtiene el valor de la propiedad cond.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOND() {
                    return cond;
                }

                /**
                 * Define el valor de la propiedad cond.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOND(String value) {
                    this.cond = value;
                }

                /**
                 * Obtiene el valor de la propiedad result.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRESULT() {
                    return result;
                }

                /**
                 * Define el valor de la propiedad result.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRESULT(String value) {
                    this.result = value;
                }

                /**
                 * Obtiene el valor de la propiedad frmtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMTYPE() {
                    return frmtype;
                }

                /**
                 * Define el valor de la propiedad frmtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMTYPE(String value) {
                    this.frmtype = value;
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
         *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="BKFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INTERMED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Intermediate-Expr" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Intermediate-Elem" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "formula",
            "rndupto",
            "bkflg",
            "cmpddays",
            "cmpdmon",
            "cmpdyr",
            "rndupdwn",
            "intermed",
            "intermediateExpr",
            "intermediateElem"
        })
        public static class CompFrmIntermediate {

            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "RNDUPTO")
            protected BigDecimal rndupto;
            @XmlElement(name = "BKFLG")
            protected String bkflg;
            @XmlElement(name = "CMPDDAYS")
            protected BigDecimal cmpddays;
            @XmlElement(name = "CMPDMON")
            protected BigDecimal cmpdmon;
            @XmlElement(name = "CMPDYR")
            protected BigDecimal cmpdyr;
            @XmlElement(name = "RNDUPDWN")
            protected String rndupdwn;
            @XmlElement(name = "INTERMED")
            protected String intermed;
            @XmlElement(name = "Intermediate-Expr")
            protected List<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr> intermediateExpr;
            @XmlElement(name = "Intermediate-Elem")
            protected List<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateElem> intermediateElem;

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
             * Obtiene el valor de la propiedad rndupto.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRNDUPTO() {
                return rndupto;
            }

            /**
             * Define el valor de la propiedad rndupto.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRNDUPTO(BigDecimal value) {
                this.rndupto = value;
            }

            /**
             * Obtiene el valor de la propiedad bkflg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBKFLG() {
                return bkflg;
            }

            /**
             * Define el valor de la propiedad bkflg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBKFLG(String value) {
                this.bkflg = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpddays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDDAYS() {
                return cmpddays;
            }

            /**
             * Define el valor de la propiedad cmpddays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDDAYS(BigDecimal value) {
                this.cmpddays = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpdmon.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDMON() {
                return cmpdmon;
            }

            /**
             * Define el valor de la propiedad cmpdmon.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDMON(BigDecimal value) {
                this.cmpdmon = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpdyr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDYR() {
                return cmpdyr;
            }

            /**
             * Define el valor de la propiedad cmpdyr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDYR(BigDecimal value) {
                this.cmpdyr = value;
            }

            /**
             * Obtiene el valor de la propiedad rndupdwn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRNDUPDWN() {
                return rndupdwn;
            }

            /**
             * Define el valor de la propiedad rndupdwn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRNDUPDWN(String value) {
                this.rndupdwn = value;
            }

            /**
             * Obtiene el valor de la propiedad intermed.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINTERMED() {
                return intermed;
            }

            /**
             * Define el valor de la propiedad intermed.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINTERMED(String value) {
                this.intermed = value;
            }

            /**
             * Gets the value of the intermediateExpr property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the intermediateExpr property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getIntermediateExpr().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr }
             * 
             * 
             * @return
             *     The value of the intermediateExpr property.
             */
            public List<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateExpr> getIntermediateExpr() {
                if (intermediateExpr == null) {
                    intermediateExpr = new ArrayList<>();
                }
                return this.intermediateExpr;
            }

            /**
             * Gets the value of the intermediateElem property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the intermediateElem property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getIntermediateElem().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateElem }
             * 
             * 
             * @return
             *     The value of the intermediateElem property.
             */
            public List<ProductFullType.ComponentDet.CompFrmIntermediate.IntermediateElem> getIntermediateElem() {
                if (intermediateElem == null) {
                    intermediateElem = new ArrayList<>();
                }
                return this.intermediateElem;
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
             *         <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "elemdatatype",
                "elemid",
                "elemtype"
            })
            public static class IntermediateElem {

                @XmlElement(name = "ELEM_DATATYPE")
                protected String elemdatatype;
                @XmlElement(name = "ELEM_ID")
                protected String elemid;
                @XmlElement(name = "ELEM_TYPE")
                protected String elemtype;

                /**
                 * Obtiene el valor de la propiedad elemdatatype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMDATATYPE() {
                    return elemdatatype;
                }

                /**
                 * Define el valor de la propiedad elemdatatype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMDATATYPE(String value) {
                    this.elemdatatype = value;
                }

                /**
                 * Obtiene el valor de la propiedad elemid.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMID() {
                    return elemid;
                }

                /**
                 * Define el valor de la propiedad elemid.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMID(String value) {
                    this.elemid = value;
                }

                /**
                 * Obtiene el valor de la propiedad elemtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMTYPE() {
                    return elemtype;
                }

                /**
                 * Define el valor de la propiedad elemtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMTYPE(String value) {
                    this.elemtype = value;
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
             *         <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "exprline",
                "cond",
                "result",
                "frmtype"
            })
            public static class IntermediateExpr {

                @XmlElement(name = "EXPRLINE")
                protected BigDecimal exprline;
                @XmlElement(name = "COND")
                protected String cond;
                @XmlElement(name = "RESULT")
                protected String result;
                @XmlElement(name = "FRMTYPE")
                protected String frmtype;

                /**
                 * Obtiene el valor de la propiedad exprline.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getEXPRLINE() {
                    return exprline;
                }

                /**
                 * Define el valor de la propiedad exprline.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setEXPRLINE(BigDecimal value) {
                    this.exprline = value;
                }

                /**
                 * Obtiene el valor de la propiedad cond.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOND() {
                    return cond;
                }

                /**
                 * Define el valor de la propiedad cond.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOND(String value) {
                    this.cond = value;
                }

                /**
                 * Obtiene el valor de la propiedad result.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRESULT() {
                    return result;
                }

                /**
                 * Define el valor de la propiedad result.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRESULT(String value) {
                    this.result = value;
                }

                /**
                 * Obtiene el valor de la propiedad frmtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMTYPE() {
                    return frmtype;
                }

                /**
                 * Define el valor de la propiedad frmtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMTYPE(String value) {
                    this.frmtype = value;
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
         *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RNDUPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DFLTMORFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MORLIQFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CMPDDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPDYR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LIQMORTOEMI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RNDUPDWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Moratorium-Expr" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Moratorium-Elem" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "formula",
            "rndupto",
            "dfltmorfrm",
            "morliqfrm",
            "cmpddays",
            "cmpdmon",
            "cmpdyr",
            "liqmortoemi",
            "rndupdwn",
            "moratoriumExpr",
            "moratoriumElem"
        })
        public static class CompFrmMoratorium {

            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "RNDUPTO")
            protected BigDecimal rndupto;
            @XmlElement(name = "DFLTMORFRM")
            protected String dfltmorfrm;
            @XmlElement(name = "MORLIQFRM")
            protected String morliqfrm;
            @XmlElement(name = "CMPDDAYS")
            protected BigDecimal cmpddays;
            @XmlElement(name = "CMPDMON")
            protected BigDecimal cmpdmon;
            @XmlElement(name = "CMPDYR")
            protected BigDecimal cmpdyr;
            @XmlElement(name = "LIQMORTOEMI")
            protected String liqmortoemi;
            @XmlElement(name = "RNDUPDWN")
            protected String rndupdwn;
            @XmlElement(name = "Moratorium-Expr")
            protected List<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr> moratoriumExpr;
            @XmlElement(name = "Moratorium-Elem")
            protected List<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumElem> moratoriumElem;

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
             * Obtiene el valor de la propiedad rndupto.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRNDUPTO() {
                return rndupto;
            }

            /**
             * Define el valor de la propiedad rndupto.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRNDUPTO(BigDecimal value) {
                this.rndupto = value;
            }

            /**
             * Obtiene el valor de la propiedad dfltmorfrm.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDFLTMORFRM() {
                return dfltmorfrm;
            }

            /**
             * Define el valor de la propiedad dfltmorfrm.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDFLTMORFRM(String value) {
                this.dfltmorfrm = value;
            }

            /**
             * Obtiene el valor de la propiedad morliqfrm.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMORLIQFRM() {
                return morliqfrm;
            }

            /**
             * Define el valor de la propiedad morliqfrm.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMORLIQFRM(String value) {
                this.morliqfrm = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpddays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDDAYS() {
                return cmpddays;
            }

            /**
             * Define el valor de la propiedad cmpddays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDDAYS(BigDecimal value) {
                this.cmpddays = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpdmon.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDMON() {
                return cmpdmon;
            }

            /**
             * Define el valor de la propiedad cmpdmon.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDMON(BigDecimal value) {
                this.cmpdmon = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpdyr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPDYR() {
                return cmpdyr;
            }

            /**
             * Define el valor de la propiedad cmpdyr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPDYR(BigDecimal value) {
                this.cmpdyr = value;
            }

            /**
             * Obtiene el valor de la propiedad liqmortoemi.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLIQMORTOEMI() {
                return liqmortoemi;
            }

            /**
             * Define el valor de la propiedad liqmortoemi.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLIQMORTOEMI(String value) {
                this.liqmortoemi = value;
            }

            /**
             * Obtiene el valor de la propiedad rndupdwn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRNDUPDWN() {
                return rndupdwn;
            }

            /**
             * Define el valor de la propiedad rndupdwn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRNDUPDWN(String value) {
                this.rndupdwn = value;
            }

            /**
             * Gets the value of the moratoriumExpr property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the moratoriumExpr property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getMoratoriumExpr().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr }
             * 
             * 
             * @return
             *     The value of the moratoriumExpr property.
             */
            public List<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumExpr> getMoratoriumExpr() {
                if (moratoriumExpr == null) {
                    moratoriumExpr = new ArrayList<>();
                }
                return this.moratoriumExpr;
            }

            /**
             * Gets the value of the moratoriumElem property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the moratoriumElem property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getMoratoriumElem().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumElem }
             * 
             * 
             * @return
             *     The value of the moratoriumElem property.
             */
            public List<ProductFullType.ComponentDet.CompFrmMoratorium.MoratoriumElem> getMoratoriumElem() {
                if (moratoriumElem == null) {
                    moratoriumElem = new ArrayList<>();
                }
                return this.moratoriumElem;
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
             *         <element name="ELEM_DATATYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ELEM_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ELEM_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "elemdatatype",
                "elemid",
                "elemtype"
            })
            public static class MoratoriumElem {

                @XmlElement(name = "ELEM_DATATYPE")
                protected String elemdatatype;
                @XmlElement(name = "ELEM_ID")
                protected String elemid;
                @XmlElement(name = "ELEM_TYPE")
                protected String elemtype;

                /**
                 * Obtiene el valor de la propiedad elemdatatype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMDATATYPE() {
                    return elemdatatype;
                }

                /**
                 * Define el valor de la propiedad elemdatatype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMDATATYPE(String value) {
                    this.elemdatatype = value;
                }

                /**
                 * Obtiene el valor de la propiedad elemid.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMID() {
                    return elemid;
                }

                /**
                 * Define el valor de la propiedad elemid.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMID(String value) {
                    this.elemid = value;
                }

                /**
                 * Obtiene el valor de la propiedad elemtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getELEMTYPE() {
                    return elemtype;
                }

                /**
                 * Define el valor de la propiedad elemtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setELEMTYPE(String value) {
                    this.elemtype = value;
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
             *         <element name="EXPRLINE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RESULT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FRMTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "exprline",
                "cond",
                "result",
                "frmtype"
            })
            public static class MoratoriumExpr {

                @XmlElement(name = "EXPRLINE")
                protected BigDecimal exprline;
                @XmlElement(name = "COND")
                protected String cond;
                @XmlElement(name = "RESULT")
                protected String result;
                @XmlElement(name = "FRMTYPE")
                protected String frmtype;

                /**
                 * Obtiene el valor de la propiedad exprline.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getEXPRLINE() {
                    return exprline;
                }

                /**
                 * Define el valor de la propiedad exprline.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setEXPRLINE(BigDecimal value) {
                    this.exprline = value;
                }

                /**
                 * Obtiene el valor de la propiedad cond.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOND() {
                    return cond;
                }

                /**
                 * Define el valor de la propiedad cond.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOND(String value) {
                    this.cond = value;
                }

                /**
                 * Obtiene el valor de la propiedad result.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRESULT() {
                    return result;
                }

                /**
                 * Define el valor de la propiedad result.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRESULT(String value) {
                    this.result = value;
                }

                /**
                 * Obtiene el valor de la propiedad frmtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMTYPE() {
                    return frmtype;
                }

                /**
                 * Define el valor de la propiedad frmtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMTYPE(String value) {
                    this.frmtype = value;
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
         *         <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FRQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="STARTMON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLSSN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CAPTLD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DUEON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "stref",
            "freq",
            "frqunit",
            "startday",
            "startdt",
            "startmon",
            "noofsch",
            "formula",
            "clssn",
            "schflag",
            "captld",
            "dueon"
        })
        public static class DfltSchedules {

            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "STREF")
            protected String stref;
            @XmlElement(name = "FREQ")
            protected BigDecimal freq;
            @XmlElement(name = "FRQUNIT")
            protected String frqunit;
            @XmlElement(name = "STARTDAY")
            protected String startday;
            @XmlElement(name = "STARTDT")
            protected BigDecimal startdt;
            @XmlElement(name = "STARTMON")
            protected BigDecimal startmon;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "CLSSN")
            protected BigDecimal clssn;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "CAPTLD")
            protected String captld;
            @XmlElement(name = "DUEON")
            protected BigDecimal dueon;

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
             * Obtiene el valor de la propiedad stref.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTREF() {
                return stref;
            }

            /**
             * Define el valor de la propiedad stref.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTREF(String value) {
                this.stref = value;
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
             * Obtiene el valor de la propiedad frqunit.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFRQUNIT() {
                return frqunit;
            }

            /**
             * Define el valor de la propiedad frqunit.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFRQUNIT(String value) {
                this.frqunit = value;
            }

            /**
             * Obtiene el valor de la propiedad startday.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTARTDAY() {
                return startday;
            }

            /**
             * Define el valor de la propiedad startday.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTARTDAY(String value) {
                this.startday = value;
            }

            /**
             * Obtiene el valor de la propiedad startdt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTDT() {
                return startdt;
            }

            /**
             * Define el valor de la propiedad startdt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTDT(BigDecimal value) {
                this.startdt = value;
            }

            /**
             * Obtiene el valor de la propiedad startmon.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTMON() {
                return startmon;
            }

            /**
             * Define el valor de la propiedad startmon.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTMON(BigDecimal value) {
                this.startmon = value;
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
             * Obtiene el valor de la propiedad clssn.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCLSSN() {
                return clssn;
            }

            /**
             * Define el valor de la propiedad clssn.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCLSSN(BigDecimal value) {
                this.clssn = value;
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
             * Obtiene el valor de la propiedad captld.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPTLD() {
                return captld;
            }

            /**
             * Define el valor de la propiedad captld.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPTLD(String value) {
                this.captld = value;
            }

            /**
             * Obtiene el valor de la propiedad dueon.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getDUEON() {
                return dueon;
            }

            /**
             * Define el valor de la propiedad dueon.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setDUEON(BigDecimal value) {
                this.dueon = value;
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
         *         <element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STATRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CMPPENACCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Stsh-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Stsh-Chgs" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Stsh-Polcs" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "statcd",
            "statrule",
            "seqno",
            "cmppenaccr",
            "statdes",
            "stshAcctEntry",
            "stshChgs",
            "stshPolcs"
        })
        public static class InstallStatus {

            @XmlElement(name = "STATCD")
            protected String statcd;
            @XmlElement(name = "STATRULE")
            protected String statrule;
            @XmlElement(name = "SEQNO")
            protected BigDecimal seqno;
            @XmlElement(name = "CMPPENACCR")
            protected String cmppenaccr;
            @XmlElement(name = "STATDES")
            protected String statdes;
            @XmlElement(name = "Stsh-Acct-Entry")
            protected List<ProductFullType.ComponentDet.InstallStatus.StshAcctEntry> stshAcctEntry;
            @XmlElement(name = "Stsh-Chgs")
            protected List<ProductFullType.ComponentDet.InstallStatus.StshChgs> stshChgs;
            @XmlElement(name = "Stsh-Polcs")
            protected List<ProductFullType.ComponentDet.InstallStatus.StshPolcs> stshPolcs;

            /**
             * Obtiene el valor de la propiedad statcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATCD() {
                return statcd;
            }

            /**
             * Define el valor de la propiedad statcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATCD(String value) {
                this.statcd = value;
            }

            /**
             * Obtiene el valor de la propiedad statrule.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATRULE() {
                return statrule;
            }

            /**
             * Define el valor de la propiedad statrule.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATRULE(String value) {
                this.statrule = value;
            }

            /**
             * Obtiene el valor de la propiedad seqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSEQNO() {
                return seqno;
            }

            /**
             * Define el valor de la propiedad seqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSEQNO(BigDecimal value) {
                this.seqno = value;
            }

            /**
             * Obtiene el valor de la propiedad cmppenaccr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCMPPENACCR() {
                return cmppenaccr;
            }

            /**
             * Define el valor de la propiedad cmppenaccr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCMPPENACCR(String value) {
                this.cmppenaccr = value;
            }

            /**
             * Obtiene el valor de la propiedad statdes.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATDES() {
                return statdes;
            }

            /**
             * Define el valor de la propiedad statdes.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATDES(String value) {
                this.statdes = value;
            }

            /**
             * Gets the value of the stshAcctEntry property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stshAcctEntry property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStshAcctEntry().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.InstallStatus.StshAcctEntry }
             * 
             * 
             * @return
             *     The value of the stshAcctEntry property.
             */
            public List<ProductFullType.ComponentDet.InstallStatus.StshAcctEntry> getStshAcctEntry() {
                if (stshAcctEntry == null) {
                    stshAcctEntry = new ArrayList<>();
                }
                return this.stshAcctEntry;
            }

            /**
             * Gets the value of the stshChgs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stshChgs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStshChgs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.InstallStatus.StshChgs }
             * 
             * 
             * @return
             *     The value of the stshChgs property.
             */
            public List<ProductFullType.ComponentDet.InstallStatus.StshChgs> getStshChgs() {
                if (stshChgs == null) {
                    stshChgs = new ArrayList<>();
                }
                return this.stshChgs;
            }

            /**
             * Gets the value of the stshPolcs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stshPolcs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStshPolcs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.ComponentDet.InstallStatus.StshPolcs }
             * 
             * 
             * @return
             *     The value of the stshPolcs property.
             */
            public List<ProductFullType.ComponentDet.InstallStatus.StshPolcs> getStshPolcs() {
                if (stshPolcs == null) {
                    stshPolcs = new ArrayList<>();
                }
                return this.stshPolcs;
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
             *         <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLLOSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "txncd",
                "drcrind",
                "netind",
                "accrolecd",
                "amttag",
                "roletype",
                "amttagtype",
                "mishead",
                "revlreq",
                "revlprftgl",
                "revllosgl",
                "revlratecd",
                "revltxncd",
                "holtr",
                "balchkbat",
                "dlnqprd",
                "entprno"
            })
            public static class StshAcctEntry {

                @XmlElement(name = "TXNCD")
                protected String txncd;
                @XmlElement(name = "DRCRIND")
                protected String drcrind;
                @XmlElement(name = "NETIND")
                protected String netind;
                @XmlElement(name = "ACCROLECD")
                protected String accrolecd;
                @XmlElement(name = "AMTTAG")
                protected String amttag;
                @XmlElement(name = "ROLETYPE")
                protected String roletype;
                @XmlElement(name = "AMTTAGTYPE")
                protected String amttagtype;
                @XmlElement(name = "MISHEAD")
                protected String mishead;
                @XmlElement(name = "REVLREQ")
                protected String revlreq;
                @XmlElement(name = "REVLPRFTGL")
                protected String revlprftgl;
                @XmlElement(name = "REVLLOSGL")
                protected String revllosgl;
                @XmlElement(name = "REVLRATECD")
                protected String revlratecd;
                @XmlElement(name = "REVLTXNCD")
                protected String revltxncd;
                @XmlElement(name = "HOLTR")
                protected String holtr;
                @XmlElement(name = "BALCHKBAT")
                protected String balchkbat;
                @XmlElement(name = "DLNQPRD")
                protected String dlnqprd;
                @XmlElement(name = "ENTPRNO")
                protected BigDecimal entprno;

                /**
                 * Obtiene el valor de la propiedad txncd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNCD() {
                    return txncd;
                }

                /**
                 * Define el valor de la propiedad txncd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNCD(String value) {
                    this.txncd = value;
                }

                /**
                 * Obtiene el valor de la propiedad drcrind.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDRCRIND() {
                    return drcrind;
                }

                /**
                 * Define el valor de la propiedad drcrind.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDRCRIND(String value) {
                    this.drcrind = value;
                }

                /**
                 * Obtiene el valor de la propiedad netind.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getNETIND() {
                    return netind;
                }

                /**
                 * Define el valor de la propiedad netind.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setNETIND(String value) {
                    this.netind = value;
                }

                /**
                 * Obtiene el valor de la propiedad accrolecd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCROLECD() {
                    return accrolecd;
                }

                /**
                 * Define el valor de la propiedad accrolecd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCROLECD(String value) {
                    this.accrolecd = value;
                }

                /**
                 * Obtiene el valor de la propiedad amttag.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAG() {
                    return amttag;
                }

                /**
                 * Define el valor de la propiedad amttag.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAG(String value) {
                    this.amttag = value;
                }

                /**
                 * Obtiene el valor de la propiedad roletype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getROLETYPE() {
                    return roletype;
                }

                /**
                 * Define el valor de la propiedad roletype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setROLETYPE(String value) {
                    this.roletype = value;
                }

                /**
                 * Obtiene el valor de la propiedad amttagtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAGTYPE() {
                    return amttagtype;
                }

                /**
                 * Define el valor de la propiedad amttagtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAGTYPE(String value) {
                    this.amttagtype = value;
                }

                /**
                 * Obtiene el valor de la propiedad mishead.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMISHEAD() {
                    return mishead;
                }

                /**
                 * Define el valor de la propiedad mishead.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMISHEAD(String value) {
                    this.mishead = value;
                }

                /**
                 * Obtiene el valor de la propiedad revlreq.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLREQ() {
                    return revlreq;
                }

                /**
                 * Define el valor de la propiedad revlreq.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLREQ(String value) {
                    this.revlreq = value;
                }

                /**
                 * Obtiene el valor de la propiedad revlprftgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLPRFTGL() {
                    return revlprftgl;
                }

                /**
                 * Define el valor de la propiedad revlprftgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLPRFTGL(String value) {
                    this.revlprftgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad revllosgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLLOSGL() {
                    return revllosgl;
                }

                /**
                 * Define el valor de la propiedad revllosgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLLOSGL(String value) {
                    this.revllosgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad revlratecd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLRATECD() {
                    return revlratecd;
                }

                /**
                 * Define el valor de la propiedad revlratecd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLRATECD(String value) {
                    this.revlratecd = value;
                }

                /**
                 * Obtiene el valor de la propiedad revltxncd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLTXNCD() {
                    return revltxncd;
                }

                /**
                 * Define el valor de la propiedad revltxncd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLTXNCD(String value) {
                    this.revltxncd = value;
                }

                /**
                 * Obtiene el valor de la propiedad holtr.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getHOLTR() {
                    return holtr;
                }

                /**
                 * Define el valor de la propiedad holtr.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setHOLTR(String value) {
                    this.holtr = value;
                }

                /**
                 * Obtiene el valor de la propiedad balchkbat.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBALCHKBAT() {
                    return balchkbat;
                }

                /**
                 * Define el valor de la propiedad balchkbat.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBALCHKBAT(String value) {
                    this.balchkbat = value;
                }

                /**
                 * Obtiene el valor de la propiedad dlnqprd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDLNQPRD() {
                    return dlnqprd;
                }

                /**
                 * Define el valor de la propiedad dlnqprd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDLNQPRD(String value) {
                    this.dlnqprd = value;
                }

                /**
                 * Obtiene el valor de la propiedad entprno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getENTPRNO() {
                    return entprno;
                }

                /**
                 * Define el valor de la propiedad entprno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setENTPRNO(BigDecimal value) {
                    this.entprno = value;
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
             *         <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "chgcmp"
            })
            public static class StshChgs {

                @XmlElement(name = "CHGCMP")
                protected String chgcmp;

                /**
                 * Obtiene el valor de la propiedad chgcmp.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCHGCMP() {
                    return chgcmp;
                }

                /**
                 * Define el valor de la propiedad chgcmp.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCHGCMP(String value) {
                    this.chgcmp = value;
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
             *         <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "polcd",
                "exectype"
            })
            public static class StshPolcs {

                @XmlElement(name = "POLCD")
                protected String polcd;
                @XmlElement(name = "EXECTYPE")
                protected String exectype;

                /**
                 * Obtiene el valor de la propiedad polcd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPOLCD() {
                    return polcd;
                }

                /**
                 * Define el valor de la propiedad polcd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPOLCD(String value) {
                    this.polcd = value;
                }

                /**
                 * Obtiene el valor de la propiedad exectype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getEXECTYPE() {
                    return exectype;
                }

                /**
                 * Define el valor de la propiedad exectype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setEXECTYPE(String value) {
                    this.exectype = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class CvsLiq {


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
     *         <element name="AVG_OD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAX_OD_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PROCESSING_NO_OF_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RENOG_SCH_COUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "avgoddays",
        "maxoddays",
        "processingnoofmonths",
        "renogschcount"
    })
    public static class Deterioration {

        @XmlElement(name = "AVG_OD_DAYS")
        protected BigDecimal avgoddays;
        @XmlElement(name = "MAX_OD_DAYS")
        protected BigDecimal maxoddays;
        @XmlElement(name = "PROCESSING_NO_OF_MONTHS")
        protected BigDecimal processingnoofmonths;
        @XmlElement(name = "RENOG_SCH_COUNT")
        protected BigDecimal renogschcount;

        /**
         * Obtiene el valor de la propiedad avgoddays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAVGODDAYS() {
            return avgoddays;
        }

        /**
         * Define el valor de la propiedad avgoddays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAVGODDAYS(BigDecimal value) {
            this.avgoddays = value;
        }

        /**
         * Obtiene el valor de la propiedad maxoddays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXODDAYS() {
            return maxoddays;
        }

        /**
         * Define el valor de la propiedad maxoddays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXODDAYS(BigDecimal value) {
            this.maxoddays = value;
        }

        /**
         * Obtiene el valor de la propiedad processingnoofmonths.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROCESSINGNOOFMONTHS() {
            return processingnoofmonths;
        }

        /**
         * Define el valor de la propiedad processingnoofmonths.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROCESSINGNOOFMONTHS(BigDecimal value) {
            this.processingnoofmonths = value;
        }

        /**
         * Obtiene el valor de la propiedad renogschcount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRENOGSCHCOUNT() {
            return renogschcount;
        }

        /**
         * Define el valor de la propiedad renogschcount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRENOGSCHCOUNT(BigDecimal value) {
            this.renogschcount = value;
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
     *         <element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "holperd"
    })
    public static class HolperiodDet {

        @XmlElement(name = "HOLPERD")
        protected String holperd;

        /**
         * Obtiene el valor de la propiedad holperd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLPERD() {
            return holperd;
        }

        /**
         * Define el valor de la propiedad holperd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLPERD(String value) {
            this.holperd = value;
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
     *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOPUP_ELIGIBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PERCENT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PERCENT2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAX_ODUE_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TENOR_FROM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TENOR_TO_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXIMUM_TOPUP_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "productcode",
        "topupeligible",
        "percent1",
        "percent2",
        "basis",
        "maxoduedays",
        "tenorfromdays",
        "tenortodays",
        "maximumtopupallowed",
        "minbasis"
    })
    public static class LoanTopup {

        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;
        @XmlElement(name = "TOPUP_ELIGIBLE")
        protected String topupeligible;
        @XmlElement(name = "PERCENT1")
        protected BigDecimal percent1;
        @XmlElement(name = "PERCENT2")
        protected BigDecimal percent2;
        @XmlElement(name = "BASIS")
        protected String basis;
        @XmlElement(name = "MAX_ODUE_DAYS")
        protected BigDecimal maxoduedays;
        @XmlElement(name = "TENOR_FROM_DAYS")
        protected BigDecimal tenorfromdays;
        @XmlElement(name = "TENOR_TO_DAYS")
        protected BigDecimal tenortodays;
        @XmlElement(name = "MAXIMUM_TOPUP_ALLOWED")
        protected BigDecimal maximumtopupallowed;
        @XmlElement(name = "MINBASIS")
        protected String minbasis;

        /**
         * Obtiene el valor de la propiedad productcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCODE() {
            return productcode;
        }

        /**
         * Define el valor de la propiedad productcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCODE(String value) {
            this.productcode = value;
        }

        /**
         * Obtiene el valor de la propiedad topupeligible.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOPUPELIGIBLE() {
            return topupeligible;
        }

        /**
         * Define el valor de la propiedad topupeligible.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOPUPELIGIBLE(String value) {
            this.topupeligible = value;
        }

        /**
         * Obtiene el valor de la propiedad percent1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENT1() {
            return percent1;
        }

        /**
         * Define el valor de la propiedad percent1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENT1(BigDecimal value) {
            this.percent1 = value;
        }

        /**
         * Obtiene el valor de la propiedad percent2.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENT2() {
            return percent2;
        }

        /**
         * Define el valor de la propiedad percent2.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENT2(BigDecimal value) {
            this.percent2 = value;
        }

        /**
         * Obtiene el valor de la propiedad basis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASIS() {
            return basis;
        }

        /**
         * Define el valor de la propiedad basis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASIS(String value) {
            this.basis = value;
        }

        /**
         * Obtiene el valor de la propiedad maxoduedays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXODUEDAYS() {
            return maxoduedays;
        }

        /**
         * Define el valor de la propiedad maxoduedays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXODUEDAYS(BigDecimal value) {
            this.maxoduedays = value;
        }

        /**
         * Obtiene el valor de la propiedad tenorfromdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTENORFROMDAYS() {
            return tenorfromdays;
        }

        /**
         * Define el valor de la propiedad tenorfromdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTENORFROMDAYS(BigDecimal value) {
            this.tenorfromdays = value;
        }

        /**
         * Obtiene el valor de la propiedad tenortodays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTENORTODAYS() {
            return tenortodays;
        }

        /**
         * Define el valor de la propiedad tenortodays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTENORTODAYS(BigDecimal value) {
            this.tenortodays = value;
        }

        /**
         * Obtiene el valor de la propiedad maximumtopupallowed.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXIMUMTOPUPALLOWED() {
            return maximumtopupallowed;
        }

        /**
         * Define el valor de la propiedad maximumtopupallowed.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXIMUMTOPUPALLOWED(BigDecimal value) {
            this.maximumtopupallowed = value;
        }

        /**
         * Obtiene el valor de la propiedad minbasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMINBASIS() {
            return minbasis;
        }

        /**
         * Define el valor de la propiedad minbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMINBASIS(String value) {
            this.minbasis = value;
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
     *         <element name="MODULECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLALWD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRODUCT_CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "modulecd",
        "prdcd",
        "prddesc",
        "enddt",
        "prdcat",
        "prdtyp",
        "rollalwd",
        "productclass"
    })
    public static class ProdSummary {

        @XmlElement(name = "MODULECD")
        protected String modulecd;
        @XmlElement(name = "PRDCD")
        protected String prdcd;
        @XmlElement(name = "PRDDESC")
        protected String prddesc;
        @XmlElement(name = "ENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar enddt;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "PRDTYP")
        protected String prdtyp;
        @XmlElement(name = "ROLLALWD")
        protected String rollalwd;
        @XmlElement(name = "PRODUCT_CLASS")
        protected String productclass;

        /**
         * Obtiene el valor de la propiedad modulecd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMODULECD() {
            return modulecd;
        }

        /**
         * Define el valor de la propiedad modulecd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMODULECD(String value) {
            this.modulecd = value;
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
         * Obtiene el valor de la propiedad prddesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRDDESC() {
            return prddesc;
        }

        /**
         * Define el valor de la propiedad prddesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRDDESC(String value) {
            this.prddesc = value;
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
         * Obtiene el valor de la propiedad prdtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRDTYP() {
            return prdtyp;
        }

        /**
         * Define el valor de la propiedad prdtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRDTYP(String value) {
            this.prdtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad rollalwd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLALWD() {
            return rollalwd;
        }

        /**
         * Define el valor de la propiedad rollalwd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLALWD(String value) {
            this.rollalwd = value;
        }

        /**
         * Obtiene el valor de la propiedad productclass.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCLASS() {
            return productclass;
        }

        /**
         * Define el valor de la propiedad productclass.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCLASS(String value) {
            this.productclass = value;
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
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "fieldname",
        "fldno"
    })
    public static class ProductEventUdfC {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "FIELDNAME")
        protected String fieldname;
        @XmlElement(name = "FLDNO")
        protected BigDecimal fldno;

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
         * Obtiene el valor de la propiedad fldno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Define el valor de la propiedad fldno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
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
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "fieldname",
        "fldno"
    })
    public static class ProductEventUdfD {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "FIELDNAME")
        protected String fieldname;
        @XmlElement(name = "FLDNO")
        protected BigDecimal fldno;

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
         * Obtiene el valor de la propiedad fldno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Define el valor de la propiedad fldno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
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
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "fieldname",
        "fldno"
    })
    public static class ProductEventUdfN {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "FIELDNAME")
        protected String fieldname;
        @XmlElement(name = "FLDNO")
        protected BigDecimal fldno;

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
         * Obtiene el valor de la propiedad fldno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNO() {
            return fldno;
        }

        /**
         * Define el valor de la propiedad fldno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNO(BigDecimal value) {
            this.fldno = value;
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
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname"
    })
    public static class RekeyDet {

        @XmlElement(name = "FLDNAME")
        protected String fldname;

        /**
         * Obtiene el valor de la propiedad fldname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNAME() {
            return fldname;
        }

        /**
         * Define el valor de la propiedad fldname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNAME(String value) {
            this.fldname = value;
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
     *         <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "cmpname"
    })
    public static class RollcompDet {

        @XmlElement(name = "CMPNAME")
        protected String cmpname;

        /**
         * Obtiene el valor de la propiedad cmpname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCMPNAME() {
            return cmpname;
        }

        /**
         * Define el valor de la propiedad cmpname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCMPNAME(String value) {
            this.cmpname = value;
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
     *         <element name="STATCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADVERSTYLVL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STOPREV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="READINSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REV_INC_TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REV_INC_UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LEAST_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPOUND_ON_STCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WRITE_OFF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Status-Det" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="TOSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MVMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CMPACCRSTCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Stch-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Stch-Polcs" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Stch-Adv" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                           </sequence>
     *                         </restriction>
     *                       </complexContent>
     *                     </complexType>
     *                   </element>
     *                   <element name="Stch-Chgs" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="Liq-Order" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LIQORDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "statcd",
        "statdes",
        "adverstylvl",
        "stoprev",
        "readinstat",
        "revinctenor",
        "revincunits",
        "leastint",
        "compoundonstch",
        "writeoff",
        "statusDet",
        "liqOrder"
    })
    public static class StatusLevel {

        @XmlElement(name = "STATCD")
        protected String statcd;
        @XmlElement(name = "STATDES")
        protected String statdes;
        @XmlElement(name = "ADVERSTYLVL")
        protected BigDecimal adverstylvl;
        @XmlElement(name = "STOPREV")
        protected String stoprev;
        @XmlElement(name = "READINSTAT")
        protected String readinstat;
        @XmlElement(name = "REV_INC_TENOR")
        protected BigDecimal revinctenor;
        @XmlElement(name = "REV_INC_UNITS")
        protected String revincunits;
        @XmlElement(name = "LEAST_INT")
        protected String leastint;
        @XmlElement(name = "COMPOUND_ON_STCH")
        protected String compoundonstch;
        @XmlElement(name = "WRITE_OFF")
        protected String writeoff;
        @XmlElement(name = "Status-Det")
        protected List<ProductFullType.StatusLevel.StatusDet> statusDet;
        @XmlElement(name = "Liq-Order")
        protected List<ProductFullType.StatusLevel.LiqOrder> liqOrder;

        /**
         * Obtiene el valor de la propiedad statcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATCD() {
            return statcd;
        }

        /**
         * Define el valor de la propiedad statcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATCD(String value) {
            this.statcd = value;
        }

        /**
         * Obtiene el valor de la propiedad statdes.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATDES() {
            return statdes;
        }

        /**
         * Define el valor de la propiedad statdes.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATDES(String value) {
            this.statdes = value;
        }

        /**
         * Obtiene el valor de la propiedad adverstylvl.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADVERSTYLVL() {
            return adverstylvl;
        }

        /**
         * Define el valor de la propiedad adverstylvl.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADVERSTYLVL(BigDecimal value) {
            this.adverstylvl = value;
        }

        /**
         * Obtiene el valor de la propiedad stoprev.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTOPREV() {
            return stoprev;
        }

        /**
         * Define el valor de la propiedad stoprev.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTOPREV(String value) {
            this.stoprev = value;
        }

        /**
         * Obtiene el valor de la propiedad readinstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREADINSTAT() {
            return readinstat;
        }

        /**
         * Define el valor de la propiedad readinstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREADINSTAT(String value) {
            this.readinstat = value;
        }

        /**
         * Obtiene el valor de la propiedad revinctenor.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREVINCTENOR() {
            return revinctenor;
        }

        /**
         * Define el valor de la propiedad revinctenor.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREVINCTENOR(BigDecimal value) {
            this.revinctenor = value;
        }

        /**
         * Obtiene el valor de la propiedad revincunits.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVINCUNITS() {
            return revincunits;
        }

        /**
         * Define el valor de la propiedad revincunits.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVINCUNITS(String value) {
            this.revincunits = value;
        }

        /**
         * Obtiene el valor de la propiedad leastint.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLEASTINT() {
            return leastint;
        }

        /**
         * Define el valor de la propiedad leastint.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLEASTINT(String value) {
            this.leastint = value;
        }

        /**
         * Obtiene el valor de la propiedad compoundonstch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPOUNDONSTCH() {
            return compoundonstch;
        }

        /**
         * Define el valor de la propiedad compoundonstch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPOUNDONSTCH(String value) {
            this.compoundonstch = value;
        }

        /**
         * Obtiene el valor de la propiedad writeoff.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWRITEOFF() {
            return writeoff;
        }

        /**
         * Define el valor de la propiedad writeoff.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWRITEOFF(String value) {
            this.writeoff = value;
        }

        /**
         * Gets the value of the statusDet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the statusDet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getStatusDet().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.StatusLevel.StatusDet }
         * 
         * 
         * @return
         *     The value of the statusDet property.
         */
        public List<ProductFullType.StatusLevel.StatusDet> getStatusDet() {
            if (statusDet == null) {
                statusDet = new ArrayList<>();
            }
            return this.statusDet;
        }

        /**
         * Gets the value of the liqOrder property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the liqOrder property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getLiqOrder().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProductFullType.StatusLevel.LiqOrder }
         * 
         * 
         * @return
         *     The value of the liqOrder property.
         */
        public List<ProductFullType.StatusLevel.LiqOrder> getLiqOrder() {
            if (liqOrder == null) {
                liqOrder = new ArrayList<>();
            }
            return this.liqOrder;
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
         *         <element name="CMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LIQORDR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "cmpname",
            "liqordr"
        })
        public static class LiqOrder {

            @XmlElement(name = "CMPNAME")
            protected String cmpname;
            @XmlElement(name = "LIQORDR")
            protected BigDecimal liqordr;

            /**
             * Obtiene el valor de la propiedad cmpname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCMPNAME() {
                return cmpname;
            }

            /**
             * Define el valor de la propiedad cmpname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCMPNAME(String value) {
                this.cmpname = value;
            }

            /**
             * Obtiene el valor de la propiedad liqordr.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLIQORDR() {
                return liqordr;
            }

            /**
             * Define el valor de la propiedad liqordr.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLIQORDR(BigDecimal value) {
                this.liqordr = value;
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
         *         <element name="TOSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRVRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MVMTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CMPACCRSTCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Stch-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Stch-Polcs" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Stch-Adv" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                 </sequence>
         *               </restriction>
         *             </complexContent>
         *           </complexType>
         *         </element>
         *         <element name="Stch-Chgs" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "tostat",
            "drvrule",
            "mvmttype",
            "cmpaccrstch",
            "stchAcctEntry",
            "stchPolcs",
            "stchAdv",
            "stchChgs"
        })
        public static class StatusDet {

            @XmlElement(name = "TOSTAT")
            protected String tostat;
            @XmlElement(name = "DRVRULE")
            protected String drvrule;
            @XmlElement(name = "MVMTTYPE")
            protected String mvmttype;
            @XmlElement(name = "CMPACCRSTCH")
            protected String cmpaccrstch;
            @XmlElement(name = "Stch-Acct-Entry")
            protected List<ProductFullType.StatusLevel.StatusDet.StchAcctEntry> stchAcctEntry;
            @XmlElement(name = "Stch-Polcs")
            protected List<ProductFullType.StatusLevel.StatusDet.StchPolcs> stchPolcs;
            @XmlElement(name = "Stch-Adv")
            protected List<ProductFullType.StatusLevel.StatusDet.StchAdv> stchAdv;
            @XmlElement(name = "Stch-Chgs")
            protected List<ProductFullType.StatusLevel.StatusDet.StchChgs> stchChgs;

            /**
             * Obtiene el valor de la propiedad tostat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTOSTAT() {
                return tostat;
            }

            /**
             * Define el valor de la propiedad tostat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTOSTAT(String value) {
                this.tostat = value;
            }

            /**
             * Obtiene el valor de la propiedad drvrule.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRVRULE() {
                return drvrule;
            }

            /**
             * Define el valor de la propiedad drvrule.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRVRULE(String value) {
                this.drvrule = value;
            }

            /**
             * Obtiene el valor de la propiedad mvmttype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMVMTTYPE() {
                return mvmttype;
            }

            /**
             * Define el valor de la propiedad mvmttype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMVMTTYPE(String value) {
                this.mvmttype = value;
            }

            /**
             * Obtiene el valor de la propiedad cmpaccrstch.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCMPACCRSTCH() {
                return cmpaccrstch;
            }

            /**
             * Define el valor de la propiedad cmpaccrstch.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCMPACCRSTCH(String value) {
                this.cmpaccrstch = value;
            }

            /**
             * Gets the value of the stchAcctEntry property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stchAcctEntry property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchAcctEntry().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchAcctEntry }
             * 
             * 
             * @return
             *     The value of the stchAcctEntry property.
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchAcctEntry> getStchAcctEntry() {
                if (stchAcctEntry == null) {
                    stchAcctEntry = new ArrayList<>();
                }
                return this.stchAcctEntry;
            }

            /**
             * Gets the value of the stchPolcs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stchPolcs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchPolcs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchPolcs }
             * 
             * 
             * @return
             *     The value of the stchPolcs property.
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchPolcs> getStchPolcs() {
                if (stchPolcs == null) {
                    stchPolcs = new ArrayList<>();
                }
                return this.stchPolcs;
            }

            /**
             * Gets the value of the stchAdv property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stchAdv property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchAdv().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchAdv }
             * 
             * 
             * @return
             *     The value of the stchAdv property.
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchAdv> getStchAdv() {
                if (stchAdv == null) {
                    stchAdv = new ArrayList<>();
                }
                return this.stchAdv;
            }

            /**
             * Gets the value of the stchChgs property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the stchChgs property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getStchChgs().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProductFullType.StatusLevel.StatusDet.StchChgs }
             * 
             * 
             * @return
             *     The value of the stchChgs property.
             */
            public List<ProductFullType.StatusLevel.StatusDet.StchChgs> getStchChgs() {
                if (stchChgs == null) {
                    stchChgs = new ArrayList<>();
                }
                return this.stchChgs;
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
             *         <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ROLETYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLPRFTGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVLTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="HOLTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BALCHKBAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DLNQPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "txncd",
                "drcrind",
                "netind",
                "accrolecd",
                "amttag",
                "roletype",
                "amttagtype",
                "mishead",
                "revlreq",
                "revlprftgl",
                "revllossgl",
                "revlratecd",
                "revltxncd",
                "holtr",
                "balchkbat",
                "dlnqprd",
                "entprno"
            })
            public static class StchAcctEntry {

                @XmlElement(name = "TXNCD")
                protected String txncd;
                @XmlElement(name = "DRCRIND")
                protected String drcrind;
                @XmlElement(name = "NETIND")
                protected String netind;
                @XmlElement(name = "ACCROLECD")
                protected String accrolecd;
                @XmlElement(name = "AMTTAG")
                protected String amttag;
                @XmlElement(name = "ROLETYPE")
                protected String roletype;
                @XmlElement(name = "AMTTAGTYPE")
                protected String amttagtype;
                @XmlElement(name = "MISHEAD")
                protected String mishead;
                @XmlElement(name = "REVLREQ")
                protected String revlreq;
                @XmlElement(name = "REVLPRFTGL")
                protected String revlprftgl;
                @XmlElement(name = "REVLLOSSGL")
                protected String revllossgl;
                @XmlElement(name = "REVLRATECD")
                protected String revlratecd;
                @XmlElement(name = "REVLTXNCD")
                protected String revltxncd;
                @XmlElement(name = "HOLTR")
                protected String holtr;
                @XmlElement(name = "BALCHKBAT")
                protected String balchkbat;
                @XmlElement(name = "DLNQPRD")
                protected String dlnqprd;
                @XmlElement(name = "ENTPRNO")
                protected BigDecimal entprno;

                /**
                 * Obtiene el valor de la propiedad txncd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNCD() {
                    return txncd;
                }

                /**
                 * Define el valor de la propiedad txncd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNCD(String value) {
                    this.txncd = value;
                }

                /**
                 * Obtiene el valor de la propiedad drcrind.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDRCRIND() {
                    return drcrind;
                }

                /**
                 * Define el valor de la propiedad drcrind.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDRCRIND(String value) {
                    this.drcrind = value;
                }

                /**
                 * Obtiene el valor de la propiedad netind.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getNETIND() {
                    return netind;
                }

                /**
                 * Define el valor de la propiedad netind.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setNETIND(String value) {
                    this.netind = value;
                }

                /**
                 * Obtiene el valor de la propiedad accrolecd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCROLECD() {
                    return accrolecd;
                }

                /**
                 * Define el valor de la propiedad accrolecd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCROLECD(String value) {
                    this.accrolecd = value;
                }

                /**
                 * Obtiene el valor de la propiedad amttag.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAG() {
                    return amttag;
                }

                /**
                 * Define el valor de la propiedad amttag.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAG(String value) {
                    this.amttag = value;
                }

                /**
                 * Obtiene el valor de la propiedad roletype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getROLETYPE() {
                    return roletype;
                }

                /**
                 * Define el valor de la propiedad roletype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setROLETYPE(String value) {
                    this.roletype = value;
                }

                /**
                 * Obtiene el valor de la propiedad amttagtype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAMTTAGTYPE() {
                    return amttagtype;
                }

                /**
                 * Define el valor de la propiedad amttagtype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAMTTAGTYPE(String value) {
                    this.amttagtype = value;
                }

                /**
                 * Obtiene el valor de la propiedad mishead.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMISHEAD() {
                    return mishead;
                }

                /**
                 * Define el valor de la propiedad mishead.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMISHEAD(String value) {
                    this.mishead = value;
                }

                /**
                 * Obtiene el valor de la propiedad revlreq.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLREQ() {
                    return revlreq;
                }

                /**
                 * Define el valor de la propiedad revlreq.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLREQ(String value) {
                    this.revlreq = value;
                }

                /**
                 * Obtiene el valor de la propiedad revlprftgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLPRFTGL() {
                    return revlprftgl;
                }

                /**
                 * Define el valor de la propiedad revlprftgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLPRFTGL(String value) {
                    this.revlprftgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad revllossgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLLOSSGL() {
                    return revllossgl;
                }

                /**
                 * Define el valor de la propiedad revllossgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLLOSSGL(String value) {
                    this.revllossgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad revlratecd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLRATECD() {
                    return revlratecd;
                }

                /**
                 * Define el valor de la propiedad revlratecd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLRATECD(String value) {
                    this.revlratecd = value;
                }

                /**
                 * Obtiene el valor de la propiedad revltxncd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVLTXNCD() {
                    return revltxncd;
                }

                /**
                 * Define el valor de la propiedad revltxncd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVLTXNCD(String value) {
                    this.revltxncd = value;
                }

                /**
                 * Obtiene el valor de la propiedad holtr.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getHOLTR() {
                    return holtr;
                }

                /**
                 * Define el valor de la propiedad holtr.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setHOLTR(String value) {
                    this.holtr = value;
                }

                /**
                 * Obtiene el valor de la propiedad balchkbat.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBALCHKBAT() {
                    return balchkbat;
                }

                /**
                 * Define el valor de la propiedad balchkbat.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBALCHKBAT(String value) {
                    this.balchkbat = value;
                }

                /**
                 * Obtiene el valor de la propiedad dlnqprd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDLNQPRD() {
                    return dlnqprd;
                }

                /**
                 * Define el valor de la propiedad dlnqprd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDLNQPRD(String value) {
                    this.dlnqprd = value;
                }

                /**
                 * Obtiene el valor de la propiedad entprno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getENTPRNO() {
                    return entprno;
                }

                /**
                 * Define el valor de la propiedad entprno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setENTPRNO(BigDecimal value) {
                    this.entprno = value;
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
             *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "gentime",
                "supress",
                "priority",
                "chgreq",
                "frmt"
            })
            public static class StchAdv {

                @XmlElement(name = "MSGTYPE")
                protected String msgtype;
                @XmlElement(name = "GENTIME")
                protected String gentime;
                @XmlElement(name = "SUPRESS")
                protected String supress;
                @XmlElement(name = "PRIORITY")
                protected BigDecimal priority;
                @XmlElement(name = "CHGREQ")
                protected String chgreq;
                @XmlElement(name = "FRMT")
                protected String frmt;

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
                 * Obtiene el valor de la propiedad gentime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGENTIME() {
                    return gentime;
                }

                /**
                 * Define el valor de la propiedad gentime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGENTIME(String value) {
                    this.gentime = value;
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
                 * Obtiene el valor de la propiedad chgreq.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCHGREQ() {
                    return chgreq;
                }

                /**
                 * Define el valor de la propiedad chgreq.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCHGREQ(String value) {
                    this.chgreq = value;
                }

                /**
                 * Obtiene el valor de la propiedad frmt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFRMT() {
                    return frmt;
                }

                /**
                 * Define el valor de la propiedad frmt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFRMT(String value) {
                    this.frmt = value;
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
             *         <element name="CHGCMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "chgcmp"
            })
            public static class StchChgs {

                @XmlElement(name = "CHGCMP")
                protected String chgcmp;

                /**
                 * Obtiene el valor de la propiedad chgcmp.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCHGCMP() {
                    return chgcmp;
                }

                /**
                 * Define el valor de la propiedad chgcmp.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCHGCMP(String value) {
                    this.chgcmp = value;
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
             *         <element name="EXECTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="POLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "exectype",
                "polcd"
            })
            public static class StchPolcs {

                @XmlElement(name = "EXECTYPE")
                protected String exectype;
                @XmlElement(name = "POLCD")
                protected String polcd;

                /**
                 * Obtiene el valor de la propiedad exectype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getEXECTYPE() {
                    return exectype;
                }

                /**
                 * Define el valor de la propiedad exectype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setEXECTYPE(String value) {
                    this.exectype = value;
                }

                /**
                 * Obtiene el valor de la propiedad polcd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPOLCD() {
                    return polcd;
                }

                /**
                 * Define el valor de la propiedad polcd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPOLCD(String value) {
                    this.polcd = value;
                }

            }

        }

    }

}
