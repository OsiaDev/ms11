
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
 * <p>Clase Java para SaveRenogFS complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SaveRenogFS">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CALCGR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ROLLCOMPONENT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="LIQUIDATIONORDER" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="DRROLLSETT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ROLLCOMPPMNTDET" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="CRROLLSETT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="ROLLCOMPPMNTDET" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="LOANDET" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOTARYAUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALLOW_BULK_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DELIQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRO_MODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRO_SERVICE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_BRANCH_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_BANK_CODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRO_NUMBER_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS1_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS2_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS3_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS4_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRO_MODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRO_SERVICE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GIRO_NUMBER_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_CHAR_20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_DATE_10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIELD_NUMBER_20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ALIQ_REVERSED_PMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALLOW_BACK_PERIOD_ENTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMORTIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNT_DISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="APPLICATION_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ARVN_APPLIED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTO_MAN_ROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BACK_VAL_EFF_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CALC_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXECUTION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EXT_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXT_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FUNDED_STATUS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="HAS_PROBLEMS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_STMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LAST_INTRADAY_ACCR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQ_COMP_DATES_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATURITY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MIGRATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NEXT_ACCR_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PRIMARY_APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_CODE_PREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECALC_ACTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STOP_ACCRUALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USER_DEFINED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DERIVED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USGT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT_AVAILABLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMMITMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVER_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUBCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   <element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="HOLIDAYPRD" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="COMPDET" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SVCACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTACNMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPSCH" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *                   <element name="UDEDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="OTHAPPLCNT" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="LINKAGES" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="UDERTPLAN" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="COMMPREF" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="PROPERTY" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="PROMOTIONS" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="MISDETAILS" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="RATEFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="POOLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="REFRTTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CALCMETHO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SERIALNO" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             <element name="MISGROUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MISGRTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MISGRCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UNITTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COSTCODE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COSTCODE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COSTCODE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COSTCODE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COSTCODE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="ADVSUPPRESS" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="EVENTREMK" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="REMARK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="UDFDETAILS" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FIELD_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="CHARGEDET" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="ACCOUNT-HOLIDAY" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="IGNORE_HOLIDAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MOVE_ACROSS_MONTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHEDULE_MOVEMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CASCADE_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ADHOC_HOL_TREATMENT_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_CHECK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_CHECK_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_DEFAULT_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONSIDER_BRANCH_HOLIDAY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_CCY_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="IGNORE_HOLIDAYS_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MOVE_ACROSS_MONTH_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="APPLY_FACILITY_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="APPLY_CONTRACT_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="APPLY_LOCAL_HOL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHEDULE_MOVEMENT_MAT_VAL_DT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="APPLY_FACILITY_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="APPLY_CONTRACT_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="APPLY_LOCAL_HOL_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_CCY_MAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_SCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_CHK_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="IGNORE_HOLIDAYS_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MOVE_ACROSS_MONTH_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CASCADE_SCEDULES_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="HOLIDAY_CCY_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHEDULE_MOVEMENT_REV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="ROLLPENALRATE" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="UDENM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDERTPLAN" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date"/>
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
@XmlType(name = "SaveRenogFS", propOrder = {
    "scode",
    "xref",
    "accno",
    "brn",
    "altaccno",
    "execdt",
    "valdt",
    "prd",
    "ccy",
    "esn",
    "custid",
    "isavail",
    "authstat",
    "calcgr",
    "rollcomponent",
    "liquidationorder",
    "drrollsett",
    "crrollsett",
    "loandet",
    "accountemichg",
    "rollpenalrate",
    "udertplan"
})
public class SaveRenogFS {

    @XmlElement(name = "SCODE")
    protected String scode;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "EXECDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar execdt;
    @XmlElement(name = "VALDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "PRD")
    protected String prd;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "ESN")
    protected BigInteger esn;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "ISAVAIL")
    protected String isavail;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "CALCGR")
    protected String calcgr;
    @XmlElement(name = "ROLLCOMPONENT")
    protected SaveRenogFS.ROLLCOMPONENT rollcomponent;
    @XmlElement(name = "LIQUIDATIONORDER")
    protected List<SaveRenogFS.LIQUIDATIONORDER> liquidationorder;
    @XmlElement(name = "DRROLLSETT")
    protected SaveRenogFS.DRROLLSETT drrollsett;
    @XmlElement(name = "CRROLLSETT")
    protected SaveRenogFS.CRROLLSETT crrollsett;
    @XmlElement(name = "LOANDET")
    protected SaveRenogFS.LOANDET loandet;
    @XmlElement(name = "ACCOUNT-EMI-CHG")
    protected SaveRenogFS.ACCOUNTEMICHG accountemichg;
    @XmlElement(name = "ROLLPENALRATE")
    protected SaveRenogFS.ROLLPENALRATE rollpenalrate;
    @XmlElement(name = "UDERTPLAN")
    protected SaveRenogFS.UDERTPLAN udertplan;

    /**
     * Obtiene el valor de la propiedad scode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCODE() {
        return scode;
    }

    /**
     * Define el valor de la propiedad scode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCODE(String value) {
        this.scode = value;
    }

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
     * Obtiene el valor de la propiedad execdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXECDT() {
        return execdt;
    }

    /**
     * Define el valor de la propiedad execdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXECDT(XMLGregorianCalendar value) {
        this.execdt = value;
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
     * Obtiene el valor de la propiedad esn.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getESN() {
        return esn;
    }

    /**
     * Define el valor de la propiedad esn.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setESN(BigInteger value) {
        this.esn = value;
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
     * Obtiene el valor de la propiedad calcgr.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALCGR() {
        return calcgr;
    }

    /**
     * Define el valor de la propiedad calcgr.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALCGR(String value) {
        this.calcgr = value;
    }

    /**
     * Obtiene el valor de la propiedad rollcomponent.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.ROLLCOMPONENT }
     *     
     */
    public SaveRenogFS.ROLLCOMPONENT getROLLCOMPONENT() {
        return rollcomponent;
    }

    /**
     * Define el valor de la propiedad rollcomponent.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.ROLLCOMPONENT }
     *     
     */
    public void setROLLCOMPONENT(SaveRenogFS.ROLLCOMPONENT value) {
        this.rollcomponent = value;
    }

    /**
     * Gets the value of the liquidationorder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the liquidationorder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLIQUIDATIONORDER().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveRenogFS.LIQUIDATIONORDER }
     * 
     * 
     * @return
     *     The value of the liquidationorder property.
     */
    public List<SaveRenogFS.LIQUIDATIONORDER> getLIQUIDATIONORDER() {
        if (liquidationorder == null) {
            liquidationorder = new ArrayList<>();
        }
        return this.liquidationorder;
    }

    /**
     * Obtiene el valor de la propiedad drrollsett.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.DRROLLSETT }
     *     
     */
    public SaveRenogFS.DRROLLSETT getDRROLLSETT() {
        return drrollsett;
    }

    /**
     * Define el valor de la propiedad drrollsett.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.DRROLLSETT }
     *     
     */
    public void setDRROLLSETT(SaveRenogFS.DRROLLSETT value) {
        this.drrollsett = value;
    }

    /**
     * Obtiene el valor de la propiedad crrollsett.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.CRROLLSETT }
     *     
     */
    public SaveRenogFS.CRROLLSETT getCRROLLSETT() {
        return crrollsett;
    }

    /**
     * Define el valor de la propiedad crrollsett.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.CRROLLSETT }
     *     
     */
    public void setCRROLLSETT(SaveRenogFS.CRROLLSETT value) {
        this.crrollsett = value;
    }

    /**
     * Obtiene el valor de la propiedad loandet.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.LOANDET }
     *     
     */
    public SaveRenogFS.LOANDET getLOANDET() {
        return loandet;
    }

    /**
     * Define el valor de la propiedad loandet.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.LOANDET }
     *     
     */
    public void setLOANDET(SaveRenogFS.LOANDET value) {
        this.loandet = value;
    }

    /**
     * Obtiene el valor de la propiedad accountemichg.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.ACCOUNTEMICHG }
     *     
     */
    public SaveRenogFS.ACCOUNTEMICHG getACCOUNTEMICHG() {
        return accountemichg;
    }

    /**
     * Define el valor de la propiedad accountemichg.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.ACCOUNTEMICHG }
     *     
     */
    public void setACCOUNTEMICHG(SaveRenogFS.ACCOUNTEMICHG value) {
        this.accountemichg = value;
    }

    /**
     * Obtiene el valor de la propiedad rollpenalrate.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.ROLLPENALRATE }
     *     
     */
    public SaveRenogFS.ROLLPENALRATE getROLLPENALRATE() {
        return rollpenalrate;
    }

    /**
     * Define el valor de la propiedad rollpenalrate.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.ROLLPENALRATE }
     *     
     */
    public void setROLLPENALRATE(SaveRenogFS.ROLLPENALRATE value) {
        this.rollpenalrate = value;
    }

    /**
     * Obtiene el valor de la propiedad udertplan.
     * 
     * @return
     *     possible object is
     *     {@link SaveRenogFS.UDERTPLAN }
     *     
     */
    public SaveRenogFS.UDERTPLAN getUDERTPLAN() {
        return udertplan;
    }

    /**
     * Define el valor de la propiedad udertplan.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveRenogFS.UDERTPLAN }
     *     
     */
    public void setUDERTPLAN(SaveRenogFS.UDERTPLAN value) {
        this.udertplan = value;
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
     *         <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="ROLLCOMPPMNTDET" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "pmntmode",
        "sttlccy",
        "amtsttl",
        "amtsttlacy",
        "exchrate",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "rembank",
        "rembrn",
        "remacc",
        "instrno",
        "clrhouse",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "splitseqno",
        "settlementseqnum",
        "rollcomppmntdet"
    })
    public static class CRROLLSETT {

        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "ROUTING")
        protected String routing;
        @XmlElement(name = "ENDPT")
        protected String endpt;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "EXTACNO")
        protected String extacno;
        @XmlElement(name = "EXTACNM")
        protected String extacnm;
        @XmlElement(name = "CLGBK")
        protected String clgbk;
        @XmlElement(name = "CLGBRN")
        protected String clgbrn;
        @XmlElement(name = "SECTOR")
        protected String sector;
        @XmlElement(name = "UPSOURCE")
        protected String upsource;
        @XmlElement(name = "SPLIT_SEQ_NO", required = true)
        protected BigInteger splitseqno;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
        protected BigInteger settlementseqnum;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET rollcomppmntdet;

        /**
         * Obtiene el valor de la propiedad pmntmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPMNTMODE() {
            return pmntmode;
        }

        /**
         * Define el valor de la propiedad pmntmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPMNTMODE(String value) {
            this.pmntmode = value;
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
         * Obtiene el valor de la propiedad amtsttl.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTL() {
            return amtsttl;
        }

        /**
         * Define el valor de la propiedad amtsttl.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTL(BigDecimal value) {
            this.amtsttl = value;
        }

        /**
         * Obtiene el valor de la propiedad amtsttlacy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTLACY() {
            return amtsttlacy;
        }

        /**
         * Define el valor de la propiedad amtsttlacy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTLACY(BigDecimal value) {
            this.amtsttlacy = value;
        }

        /**
         * Obtiene el valor de la propiedad exchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATE() {
            return exchrate;
        }

        /**
         * Define el valor de la propiedad exchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATE(BigDecimal value) {
            this.exchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLBRN() {
            return sttlbrn;
        }

        /**
         * Define el valor de la propiedad sttlbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLBRN(String value) {
            this.sttlbrn = value;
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
         * Obtiene el valor de la propiedad sttlprd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLPRD() {
            return sttlprd;
        }

        /**
         * Define el valor de la propiedad sttlprd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLPRD(String value) {
            this.sttlprd = value;
        }

        /**
         * Obtiene el valor de la propiedad rembank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBANK() {
            return rembank;
        }

        /**
         * Define el valor de la propiedad rembank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBANK(String value) {
            this.rembank = value;
        }

        /**
         * Obtiene el valor de la propiedad rembrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBRN() {
            return rembrn;
        }

        /**
         * Define el valor de la propiedad rembrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBRN(String value) {
            this.rembrn = value;
        }

        /**
         * Obtiene el valor de la propiedad remacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMACC() {
            return remacc;
        }

        /**
         * Define el valor de la propiedad remacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMACC(String value) {
            this.remacc = value;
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
         * Obtiene el valor de la propiedad clrhouse.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRHOUSE() {
            return clrhouse;
        }

        /**
         * Define el valor de la propiedad clrhouse.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRHOUSE(String value) {
            this.clrhouse = value;
        }

        /**
         * Obtiene el valor de la propiedad routing.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTING() {
            return routing;
        }

        /**
         * Define el valor de la propiedad routing.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTING(String value) {
            this.routing = value;
        }

        /**
         * Obtiene el valor de la propiedad endpt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPT() {
            return endpt;
        }

        /**
         * Define el valor de la propiedad endpt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPT(String value) {
            this.endpt = value;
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
         * Obtiene el valor de la propiedad clgbk.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBK() {
            return clgbk;
        }

        /**
         * Define el valor de la propiedad clgbk.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBK(String value) {
            this.clgbk = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRN() {
            return clgbrn;
        }

        /**
         * Define el valor de la propiedad clgbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRN(String value) {
            this.clgbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad sector.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTOR() {
            return sector;
        }

        /**
         * Define el valor de la propiedad sector.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTOR(String value) {
            this.sector = value;
        }

        /**
         * Obtiene el valor de la propiedad upsource.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCE() {
            return upsource;
        }

        /**
         * Define el valor de la propiedad upsource.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCE(String value) {
            this.upsource = value;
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
         * Obtiene el valor de la propiedad rollcomppmntdet.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET getROLLCOMPPMNTDET() {
            return rollcomppmntdet;
        }

        /**
         * Define el valor de la propiedad rollcomppmntdet.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public void setROLLCOMPPMNTDET(SaveRenogFS.CRROLLSETT.ROLLCOMPPMNTDET value) {
            this.rollcomppmntdet = value;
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
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "amtsettl"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;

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
     *         <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ROLLCOMPPMNTDET" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "pmntmode",
        "sttlccy",
        "amtsttl",
        "amtsttlacy",
        "exchrate",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "rembank",
        "rembrn",
        "remacc",
        "instrno",
        "clrhouse",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "sttlref",
        "rollcomppmntdet"
    })
    public static class DRROLLSETT {

        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "ROUTING")
        protected String routing;
        @XmlElement(name = "ENDPT")
        protected String endpt;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "EXTACNO")
        protected String extacno;
        @XmlElement(name = "EXTACNM")
        protected String extacnm;
        @XmlElement(name = "CLGBK")
        protected String clgbk;
        @XmlElement(name = "CLGBRN")
        protected String clgbrn;
        @XmlElement(name = "SECTOR")
        protected String sector;
        @XmlElement(name = "UPSOURCE")
        protected String upsource;
        @XmlElement(name = "STTLREF", required = true)
        protected String sttlref;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET rollcomppmntdet;

        /**
         * Obtiene el valor de la propiedad pmntmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPMNTMODE() {
            return pmntmode;
        }

        /**
         * Define el valor de la propiedad pmntmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPMNTMODE(String value) {
            this.pmntmode = value;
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
         * Obtiene el valor de la propiedad amtsttl.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTL() {
            return amtsttl;
        }

        /**
         * Define el valor de la propiedad amtsttl.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTL(BigDecimal value) {
            this.amtsttl = value;
        }

        /**
         * Obtiene el valor de la propiedad amtsttlacy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTSTTLACY() {
            return amtsttlacy;
        }

        /**
         * Define el valor de la propiedad amtsttlacy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTSTTLACY(BigDecimal value) {
            this.amtsttlacy = value;
        }

        /**
         * Obtiene el valor de la propiedad exchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRATE() {
            return exchrate;
        }

        /**
         * Define el valor de la propiedad exchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRATE(BigDecimal value) {
            this.exchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLBRN() {
            return sttlbrn;
        }

        /**
         * Define el valor de la propiedad sttlbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLBRN(String value) {
            this.sttlbrn = value;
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
         * Obtiene el valor de la propiedad sttlprd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLPRD() {
            return sttlprd;
        }

        /**
         * Define el valor de la propiedad sttlprd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLPRD(String value) {
            this.sttlprd = value;
        }

        /**
         * Obtiene el valor de la propiedad rembank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBANK() {
            return rembank;
        }

        /**
         * Define el valor de la propiedad rembank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBANK(String value) {
            this.rembank = value;
        }

        /**
         * Obtiene el valor de la propiedad rembrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMBRN() {
            return rembrn;
        }

        /**
         * Define el valor de la propiedad rembrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMBRN(String value) {
            this.rembrn = value;
        }

        /**
         * Obtiene el valor de la propiedad remacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMACC() {
            return remacc;
        }

        /**
         * Define el valor de la propiedad remacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMACC(String value) {
            this.remacc = value;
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
         * Obtiene el valor de la propiedad clrhouse.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLRHOUSE() {
            return clrhouse;
        }

        /**
         * Define el valor de la propiedad clrhouse.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLRHOUSE(String value) {
            this.clrhouse = value;
        }

        /**
         * Obtiene el valor de la propiedad routing.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTING() {
            return routing;
        }

        /**
         * Define el valor de la propiedad routing.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTING(String value) {
            this.routing = value;
        }

        /**
         * Obtiene el valor de la propiedad endpt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPT() {
            return endpt;
        }

        /**
         * Define el valor de la propiedad endpt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPT(String value) {
            this.endpt = value;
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
         * Obtiene el valor de la propiedad clgbk.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBK() {
            return clgbk;
        }

        /**
         * Define el valor de la propiedad clgbk.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBK(String value) {
            this.clgbk = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRN() {
            return clgbrn;
        }

        /**
         * Define el valor de la propiedad clgbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRN(String value) {
            this.clgbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad sector.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTOR() {
            return sector;
        }

        /**
         * Define el valor de la propiedad sector.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTOR(String value) {
            this.sector = value;
        }

        /**
         * Obtiene el valor de la propiedad upsource.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCE() {
            return upsource;
        }

        /**
         * Define el valor de la propiedad upsource.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCE(String value) {
            this.upsource = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLREF() {
            return sttlref;
        }

        /**
         * Define el valor de la propiedad sttlref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLREF(String value) {
            this.sttlref = value;
        }

        /**
         * Obtiene el valor de la propiedad rollcomppmntdet.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET getROLLCOMPPMNTDET() {
            return rollcomppmntdet;
        }

        /**
         * Define el valor de la propiedad rollcomppmntdet.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET }
         *     
         */
        public void setROLLCOMPPMNTDET(SaveRenogFS.DRROLLSETT.ROLLCOMPPMNTDET value) {
            this.rollcomppmntdet = value;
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
         *         <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "amtsettl"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;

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
     *         <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "stat",
        "comp",
        "liqorder"
    })
    public static class LIQUIDATIONORDER {

        @XmlElement(name = "STAT")
        protected String stat;
        @XmlElement(name = "COMP")
        protected String comp;
        @XmlElement(name = "LIQORDER")
        protected BigDecimal liqorder;

        /**
         * Obtiene el valor de la propiedad stat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTAT() {
            return stat;
        }

        /**
         * Define el valor de la propiedad stat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTAT(String value) {
            this.stat = value;
        }

        /**
         * Obtiene el valor de la propiedad comp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMP() {
            return comp;
        }

        /**
         * Define el valor de la propiedad comp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMP(String value) {
            this.comp = value;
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
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOTARYAUTO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALLOW_BULK_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DELIQSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRO_MODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRO_SERVICE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_BRANCH_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_BANK_CODE_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRO_NUMBER_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS1_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS2_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS3_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS4_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRO_MODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRO_SERVICE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GIRO_NUMBER_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_CHAR_20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_DATE_10" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_17" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_18" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIELD_NUMBER_20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ALIQ_REVERSED_PMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALLOW_BACK_PERIOD_ENTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMORTIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNT_DISBURSED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="APPLICATION_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ARVN_APPLIED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTO_MAN_ROLLOVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BACK_VAL_EFF_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CALC_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DR_ACC_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DR_PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DR_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXECUTION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EXT_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXT_ACC_NO_DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FUNDED_STATUS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="HAS_PROBLEMS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_STMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LAST_INTRADAY_ACCR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQ_COMP_DATES_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATURITY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MIGRATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NEXT_ACCR_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PRIMARY_APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIMARY_APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_CODE_PREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECALC_ACTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STOP_ACCRUALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USER_DEFINED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DERIVED_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USGT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT_AVAILABLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMMITMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVER_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOANTOVALUE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="RECALCANNUITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MORTGAGEG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STOPDSBR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SUBCUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERINIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PROVISIONING_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LEAD_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         <element name="SANCTION_CHECK_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LAST_SANCTION_CHECK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="HOLIDAYPRD" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="COMPDET" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="SVCACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTACNMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPSCH" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
     *                             <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="OTHAPPLCNT" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="LINKAGES" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="UDERTPLAN" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="COMMPREF" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="PROPERTY" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="PROMOTIONS" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="MISDETAILS" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="RATEFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="POOLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="REFRTTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CALCMETHO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SERIALNO" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   <element name="MISGROUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MISGRTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MISGRCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="UNITTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="COSTCODE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COSTCODE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COSTCODE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COSTCODE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COSTCODE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="ADVSUPPRESS" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="EVENTREMK" minOccurs="0">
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
     *         <element name="UDFDETAILS" minOccurs="0">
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
     *         <element name="CHARGEDET" minOccurs="0">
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
     *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="ACCOUNT-HOLIDAY" minOccurs="0">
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
    @XmlType(name = "", propOrder = {
        "amount",
        "valdt",
        "matdt",
        "bookdt",
        "noofinst",
        "frequnit",
        "freq",
        "firstinsdate",
        "duedateson",
        "emiamt",
        "altaccno",
        "netamt",
        "exchrt",
        "downpayamt",
        "origstdt",
        "cheqbook",
        "amountblockflag",
        "amendpast",
        "atmfacility",
        "notaryauto",
        "passbook",
        "liqdback",
        "allowbulkpayment",
        "autoliq",
        "partliq",
        "retries",
        "trkrecialiq",
        "trkrecimliq",
        "uderollbasis",
        "splamt",
        "schbasis",
        "rollovrmode",
        "rollovrtype",
        "clgbrncr",
        "pccatcr",
        "extacnodr",
        "extacnmdr",
        "clgbkdr",
        "clgbrndr",
        "pccatdr",
        "cardno",
        "instnocr",
        "routingcr",
        "endptcr",
        "clgprodcr",
        "sectorcr",
        "upsourcercr",
        "instnodr",
        "routingdr",
        "endptdr",
        "clgproddr",
        "sectordr",
        "upsourcedr",
        "cutofftrn",
        "deliqstat",
        "giromodedr",
        "giroservicedr",
        "payeraccnodr",
        "payerbranchdr",
        "payerbankcodedr",
        "gironumberdr",
        "payeraddress1DR",
        "payeraddress2DR",
        "payeraddress3DR",
        "payeraddress4DR",
        "giromodecr",
        "giroservicecr",
        "gironumbercr",
        "payeraccnocr",
        "payerbranchcr",
        "payerbankcodecr",
        "payeraddress1CR",
        "payeraddress2CR",
        "payeraddress3CR",
        "payeraddress4CR",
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
        "fielddate1",
        "fielddate2",
        "fielddate3",
        "fielddate4",
        "fielddate5",
        "fielddate6",
        "fielddate7",
        "fielddate8",
        "fielddate9",
        "fielddate10",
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
        "aliqreversedpmt",
        "allowbackperiodentry",
        "amortized",
        "amountdisbursed",
        "applicationnum",
        "arvnapplied",
        "automanrollover",
        "backvaleffdt",
        "calcreqd",
        "craccbrn",
        "crpaymentmode",
        "crprodac",
        "draccbrn",
        "drpaymentmode",
        "drprodac",
        "executiondate",
        "extaccnocr",
        "extaccnodr",
        "fundedstatus",
        "hasproblems",
        "intstmt",
        "lastintradayaccrdt",
        "linkagetype",
        "linkedreference",
        "liqcompdatesflag",
        "maturitytype",
        "migrationdate",
        "nextaccrdate",
        "primaryapplicantid",
        "primaryapplicantname",
        "processno",
        "ratecodepref",
        "recalcactioncode",
        "residualamount",
        "stopaccruals",
        "userdefinedstatus",
        "derivedstatus",
        "usgtstatus",
        "calcgp",
        "amtavailable",
        "commitmenttype",
        "rolloverallowed",
        "loantype",
        "loantovalue",
        "recalcannuity",
        "mortgageg",
        "stopdsbr",
        "subcustid",
        "interinit",
        "intercode",
        "emifreq",
        "minemi",
        "maxemi",
        "emifrequnit",
        "enddate",
        "provisioningmode",
        "ratechgaction",
        "leadid",
        "lcrefno",
        "purchaseordrefno",
        "settlementseqnum",
        "sanctioncheckstatus",
        "lastsanctioncheckdate",
        "holidayprd",
        "compdet",
        "udedet",
        "othapplcnt",
        "linkages",
        "udertplan",
        "commpref",
        "property",
        "promotions",
        "misdetails",
        "advsuppress",
        "eventremk",
        "udfdetails",
        "chargedet",
        "accountholiday"
    })
    public static class LOANDET {

        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "VALDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "MATDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar matdt;
        @XmlElement(name = "BOOKDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar bookdt;
        @XmlElement(name = "NO_OF_INST")
        protected BigDecimal noofinst;
        @XmlElement(name = "FREQ_UNIT")
        protected String frequnit;
        @XmlElement(name = "FREQ")
        protected BigDecimal freq;
        @XmlElement(name = "FIRST_INS_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar firstinsdate;
        @XmlElement(name = "DUE_DATES_ON")
        protected BigDecimal duedateson;
        @XmlElement(name = "EMIAMT")
        protected BigDecimal emiamt;
        @XmlElement(name = "ALTACCNO")
        protected String altaccno;
        @XmlElement(name = "NETAMT")
        protected BigDecimal netamt;
        @XmlElement(name = "EXCHRT")
        protected BigDecimal exchrt;
        @XmlElement(name = "DOWNPAYAMT")
        protected BigDecimal downpayamt;
        @XmlElement(name = "ORIGSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar origstdt;
        @XmlElement(name = "CHEQBOOK")
        protected String cheqbook;
        @XmlElement(name = "AMOUNT_BLOCK_FLAG")
        protected String amountblockflag;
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
        @XmlElement(name = "PARTLIQ")
        protected String partliq;
        @XmlElement(name = "RETRIES")
        protected BigDecimal retries;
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
        @XmlElement(name = "ROLLOVRMODE")
        protected String rollovrmode;
        @XmlElement(name = "ROLLOVRTYPE")
        protected String rollovrtype;
        @XmlElement(name = "CLGBRNCR")
        protected String clgbrncr;
        @XmlElement(name = "PCCATCR")
        protected String pccatcr;
        @XmlElement(name = "EXTACNODR")
        protected String extacnodr;
        @XmlElement(name = "EXTACNMDR")
        protected String extacnmdr;
        @XmlElement(name = "CLGBKDR")
        protected String clgbkdr;
        @XmlElement(name = "CLGBRNDR")
        protected String clgbrndr;
        @XmlElement(name = "PCCATDR")
        protected String pccatdr;
        @XmlElement(name = "CARDNO")
        protected String cardno;
        @XmlElement(name = "INSTNOCR")
        protected String instnocr;
        @XmlElement(name = "ROUTINGCR")
        protected String routingcr;
        @XmlElement(name = "ENDPTCR")
        protected String endptcr;
        @XmlElement(name = "CLGPRODCR")
        protected String clgprodcr;
        @XmlElement(name = "SECTORCR")
        protected String sectorcr;
        @XmlElement(name = "UPSOURCERCR")
        protected String upsourcercr;
        @XmlElement(name = "INSTNODR")
        protected String instnodr;
        @XmlElement(name = "ROUTINGDR")
        protected String routingdr;
        @XmlElement(name = "ENDPTDR")
        protected String endptdr;
        @XmlElement(name = "CLGPRODDR")
        protected String clgproddr;
        @XmlElement(name = "SECTORDR")
        protected String sectordr;
        @XmlElement(name = "UPSOURCEDR")
        protected String upsourcedr;
        @XmlElement(name = "CUTOFFTRN")
        protected String cutofftrn;
        @XmlElement(name = "DELIQSTAT")
        protected String deliqstat;
        @XmlElement(name = "GIRO_MODE_DR")
        protected String giromodedr;
        @XmlElement(name = "GIRO_SERVICE_DR")
        protected String giroservicedr;
        @XmlElement(name = "PAYER_ACC_NO_DR")
        protected String payeraccnodr;
        @XmlElement(name = "PAYER_BRANCH_DR")
        protected String payerbranchdr;
        @XmlElement(name = "PAYER_BANK_CODE_DR")
        protected String payerbankcodedr;
        @XmlElement(name = "GIRO_NUMBER_DR")
        protected String gironumberdr;
        @XmlElement(name = "PAYER_ADDRESS1_DR")
        protected String payeraddress1DR;
        @XmlElement(name = "PAYER_ADDRESS2_DR")
        protected String payeraddress2DR;
        @XmlElement(name = "PAYER_ADDRESS3_DR")
        protected String payeraddress3DR;
        @XmlElement(name = "PAYER_ADDRESS4_DR")
        protected String payeraddress4DR;
        @XmlElement(name = "GIRO_MODE_CR")
        protected String giromodecr;
        @XmlElement(name = "GIRO_SERVICE_CR")
        protected String giroservicecr;
        @XmlElement(name = "GIRO_NUMBER_CR")
        protected String gironumbercr;
        @XmlElement(name = "PAYER_ACC_NO_CR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYER_BRANCH_CR")
        protected String payerbranchcr;
        @XmlElement(name = "PAYER_BANK_CODE_CR")
        protected String payerbankcodecr;
        @XmlElement(name = "PAYER_ADDRESS1_CR")
        protected String payeraddress1CR;
        @XmlElement(name = "PAYER_ADDRESS2_CR")
        protected String payeraddress2CR;
        @XmlElement(name = "PAYER_ADDRESS3_CR")
        protected String payeraddress3CR;
        @XmlElement(name = "PAYER_ADDRESS4_CR")
        protected String payeraddress4CR;
        @XmlElement(name = "FIELD_CHAR_1")
        protected String fieldchar1;
        @XmlElement(name = "FIELD_CHAR_2")
        protected String fieldchar2;
        @XmlElement(name = "FIELD_CHAR_3")
        protected String fieldchar3;
        @XmlElement(name = "FIELD_CHAR_4")
        protected String fieldchar4;
        @XmlElement(name = "FIELD_CHAR_5")
        protected String fieldchar5;
        @XmlElement(name = "FIELD_CHAR_6")
        protected String fieldchar6;
        @XmlElement(name = "FIELD_CHAR_7")
        protected String fieldchar7;
        @XmlElement(name = "FIELD_CHAR_8")
        protected String fieldchar8;
        @XmlElement(name = "FIELD_CHAR_9")
        protected String fieldchar9;
        @XmlElement(name = "FIELD_CHAR_10")
        protected String fieldchar10;
        @XmlElement(name = "FIELD_CHAR_11")
        protected String fieldchar11;
        @XmlElement(name = "FIELD_CHAR_12")
        protected String fieldchar12;
        @XmlElement(name = "FIELD_CHAR_13")
        protected String fieldchar13;
        @XmlElement(name = "FIELD_CHAR_14")
        protected String fieldchar14;
        @XmlElement(name = "FIELD_CHAR_15")
        protected String fieldchar15;
        @XmlElement(name = "FIELD_CHAR_16")
        protected String fieldchar16;
        @XmlElement(name = "FIELD_CHAR_17")
        protected String fieldchar17;
        @XmlElement(name = "FIELD_CHAR_18")
        protected String fieldchar18;
        @XmlElement(name = "FIELD_CHAR_19")
        protected String fieldchar19;
        @XmlElement(name = "FIELD_CHAR_20")
        protected String fieldchar20;
        @XmlElement(name = "FIELD_DATE_1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate1;
        @XmlElement(name = "FIELD_DATE_2")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate2;
        @XmlElement(name = "FIELD_DATE_3")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate3;
        @XmlElement(name = "FIELD_DATE_4")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate4;
        @XmlElement(name = "FIELD_DATE_5")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate5;
        @XmlElement(name = "FIELD_DATE_6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate6;
        @XmlElement(name = "FIELD_DATE_7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate7;
        @XmlElement(name = "FIELD_DATE_8")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate8;
        @XmlElement(name = "FIELD_DATE_9")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate9;
        @XmlElement(name = "FIELD_DATE_10")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fielddate10;
        @XmlElement(name = "FIELD_NUMBER_1")
        protected BigDecimal fieldnumber1;
        @XmlElement(name = "FIELD_NUMBER_2")
        protected BigDecimal fieldnumber2;
        @XmlElement(name = "FIELD_NUMBER_3")
        protected BigDecimal fieldnumber3;
        @XmlElement(name = "FIELD_NUMBER_4")
        protected BigDecimal fieldnumber4;
        @XmlElement(name = "FIELD_NUMBER_5")
        protected BigDecimal fieldnumber5;
        @XmlElement(name = "FIELD_NUMBER_6")
        protected BigDecimal fieldnumber6;
        @XmlElement(name = "FIELD_NUMBER_7")
        protected BigDecimal fieldnumber7;
        @XmlElement(name = "FIELD_NUMBER_8")
        protected BigDecimal fieldnumber8;
        @XmlElement(name = "FIELD_NUMBER_9")
        protected BigDecimal fieldnumber9;
        @XmlElement(name = "FIELD_NUMBER_10")
        protected BigDecimal fieldnumber10;
        @XmlElement(name = "FIELD_NUMBER_11")
        protected BigDecimal fieldnumber11;
        @XmlElement(name = "FIELD_NUMBER_12")
        protected BigDecimal fieldnumber12;
        @XmlElement(name = "FIELD_NUMBER_13")
        protected BigDecimal fieldnumber13;
        @XmlElement(name = "FIELD_NUMBER_14")
        protected BigDecimal fieldnumber14;
        @XmlElement(name = "FIELD_NUMBER_15")
        protected BigDecimal fieldnumber15;
        @XmlElement(name = "FIELD_NUMBER_16")
        protected BigDecimal fieldnumber16;
        @XmlElement(name = "FIELD_NUMBER_17")
        protected BigDecimal fieldnumber17;
        @XmlElement(name = "FIELD_NUMBER_18")
        protected BigDecimal fieldnumber18;
        @XmlElement(name = "FIELD_NUMBER_19")
        protected BigDecimal fieldnumber19;
        @XmlElement(name = "FIELD_NUMBER_20")
        protected BigDecimal fieldnumber20;
        @XmlElement(name = "ALIQ_REVERSED_PMT")
        protected String aliqreversedpmt;
        @XmlElement(name = "ALLOW_BACK_PERIOD_ENTRY")
        protected String allowbackperiodentry;
        @XmlElement(name = "AMORTIZED")
        protected String amortized;
        @XmlElement(name = "AMOUNT_DISBURSED")
        protected BigDecimal amountdisbursed;
        @XmlElement(name = "APPLICATION_NUM")
        protected String applicationnum;
        @XmlElement(name = "ARVN_APPLIED")
        protected String arvnapplied;
        @XmlElement(name = "AUTO_MAN_ROLLOVER")
        protected String automanrollover;
        @XmlElement(name = "BACK_VAL_EFF_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar backvaleffdt;
        @XmlElement(name = "CALC_REQD")
        protected String calcreqd;
        @XmlElement(name = "CR_ACC_BRN")
        protected String craccbrn;
        @XmlElement(name = "CR_PAYMENT_MODE")
        protected String crpaymentmode;
        @XmlElement(name = "CR_PROD_AC")
        protected String crprodac;
        @XmlElement(name = "DR_ACC_BRN")
        protected String draccbrn;
        @XmlElement(name = "DR_PAYMENT_MODE")
        protected String drpaymentmode;
        @XmlElement(name = "DR_PROD_AC")
        protected String drprodac;
        @XmlElement(name = "EXECUTION_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar executiondate;
        @XmlElement(name = "EXT_ACC_NO_CR")
        protected String extaccnocr;
        @XmlElement(name = "EXT_ACC_NO_DR")
        protected String extaccnodr;
        @XmlElement(name = "FUNDED_STATUS")
        protected BigDecimal fundedstatus;
        @XmlElement(name = "HAS_PROBLEMS")
        protected String hasproblems;
        @XmlElement(name = "INT_STMT")
        protected String intstmt;
        @XmlElement(name = "LAST_INTRADAY_ACCR_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lastintradayaccrdt;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKED_REFERENCE")
        protected String linkedreference;
        @XmlElement(name = "LIQ_COMP_DATES_FLAG")
        protected String liqcompdatesflag;
        @XmlElement(name = "MATURITY_TYPE")
        protected String maturitytype;
        @XmlElement(name = "MIGRATION_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar migrationdate;
        @XmlElement(name = "NEXT_ACCR_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar nextaccrdate;
        @XmlElement(name = "PRIMARY_APPLICANT_ID")
        protected String primaryapplicantid;
        @XmlElement(name = "PRIMARY_APPLICANT_NAME")
        protected String primaryapplicantname;
        @XmlElement(name = "PROCESS_NO")
        protected BigDecimal processno;
        @XmlElement(name = "RATE_CODE_PREF")
        protected String ratecodepref;
        @XmlElement(name = "RECALC_ACTION_CODE")
        protected String recalcactioncode;
        @XmlElement(name = "RESIDUAL_AMOUNT")
        protected BigDecimal residualamount;
        @XmlElement(name = "STOP_ACCRUALS")
        protected String stopaccruals;
        @XmlElement(name = "USER_DEFINED_STATUS")
        protected String userdefinedstatus;
        @XmlElement(name = "DERIVED_STATUS")
        protected String derivedstatus;
        @XmlElement(name = "USGT_STATUS")
        protected String usgtstatus;
        @XmlElement(name = "CALCGP")
        protected String calcgp;
        @XmlElement(name = "AMT_AVAILABLE")
        protected BigDecimal amtavailable;
        @XmlElement(name = "COMMITMENT_TYPE")
        protected String commitmenttype;
        @XmlElement(name = "ROLLOVER_ALLOWED")
        protected String rolloverallowed;
        @XmlElement(name = "LOAN_TYPE")
        protected String loantype;
        @XmlElement(name = "LOANTOVALUE")
        protected BigInteger loantovalue;
        @XmlElement(name = "RECALCANNUITY")
        protected String recalcannuity;
        @XmlElement(name = "MORTGAGEG")
        protected String mortgageg;
        @XmlElement(name = "STOPDSBR")
        protected String stopdsbr;
        @XmlElement(name = "SUBCUSTID")
        protected String subcustid;
        @XmlElement(name = "INTERINIT")
        protected String interinit;
        @XmlElement(name = "INTERCODE")
        protected String intercode;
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
        @XmlElement(name = "PROVISIONING_MODE")
        protected String provisioningmode;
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
        @XmlElement(name = "HOLIDAYPRD")
        protected SaveRenogFS.LOANDET.HOLIDAYPRD holidayprd;
        @XmlElement(name = "COMPDET")
        protected SaveRenogFS.LOANDET.COMPDET compdet;
        @XmlElement(name = "UDEDET")
        protected List<SaveRenogFS.LOANDET.UDEDET> udedet;
        @XmlElement(name = "OTHAPPLCNT")
        protected SaveRenogFS.LOANDET.OTHAPPLCNT othapplcnt;
        @XmlElement(name = "LINKAGES")
        protected SaveRenogFS.LOANDET.LINKAGES linkages;
        @XmlElement(name = "UDERTPLAN")
        protected List<SaveRenogFS.LOANDET.UDERTPLAN> udertplan;
        @XmlElement(name = "COMMPREF")
        protected List<SaveRenogFS.LOANDET.COMMPREF> commpref;
        @XmlElement(name = "PROPERTY")
        protected List<SaveRenogFS.LOANDET.PROPERTY> property;
        @XmlElement(name = "PROMOTIONS")
        protected SaveRenogFS.LOANDET.PROMOTIONS promotions;
        @XmlElement(name = "MISDETAILS")
        protected SaveRenogFS.LOANDET.MISDETAILS misdetails;
        @XmlElement(name = "ADVSUPPRESS")
        protected SaveRenogFS.LOANDET.ADVSUPPRESS advsuppress;
        @XmlElement(name = "EVENTREMK")
        protected SaveRenogFS.LOANDET.EVENTREMK eventremk;
        @XmlElement(name = "UDFDETAILS")
        protected SaveRenogFS.LOANDET.UDFDETAILS udfdetails;
        @XmlElement(name = "CHARGEDET")
        protected SaveRenogFS.LOANDET.CHARGEDET chargedet;
        @XmlElement(name = "ACCOUNT-HOLIDAY")
        protected SaveRenogFS.LOANDET.ACCOUNTHOLIDAY accountholiday;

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
         * Obtiene el valor de la propiedad noofinst.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFINST() {
            return noofinst;
        }

        /**
         * Define el valor de la propiedad noofinst.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFINST(BigDecimal value) {
            this.noofinst = value;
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
         * Obtiene el valor de la propiedad firstinsdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIRSTINSDATE() {
            return firstinsdate;
        }

        /**
         * Define el valor de la propiedad firstinsdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIRSTINSDATE(XMLGregorianCalendar value) {
            this.firstinsdate = value;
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
         * Obtiene el valor de la propiedad amountblockflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTBLOCKFLAG() {
            return amountblockflag;
        }

        /**
         * Define el valor de la propiedad amountblockflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTBLOCKFLAG(String value) {
            this.amountblockflag = value;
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
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRETRIES() {
            return retries;
        }

        /**
         * Define el valor de la propiedad retries.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRETRIES(BigDecimal value) {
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
         * Obtiene el valor de la propiedad clgbrncr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNCR() {
            return clgbrncr;
        }

        /**
         * Define el valor de la propiedad clgbrncr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNCR(String value) {
            this.clgbrncr = value;
        }

        /**
         * Obtiene el valor de la propiedad pccatcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATCR() {
            return pccatcr;
        }

        /**
         * Define el valor de la propiedad pccatcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATCR(String value) {
            this.pccatcr = value;
        }

        /**
         * Obtiene el valor de la propiedad extacnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNODR() {
            return extacnodr;
        }

        /**
         * Define el valor de la propiedad extacnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNODR(String value) {
            this.extacnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad extacnmdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACNMDR() {
            return extacnmdr;
        }

        /**
         * Define el valor de la propiedad extacnmdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACNMDR(String value) {
            this.extacnmdr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbkdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBKDR() {
            return clgbkdr;
        }

        /**
         * Define el valor de la propiedad clgbkdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBKDR(String value) {
            this.clgbkdr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgbrndr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGBRNDR() {
            return clgbrndr;
        }

        /**
         * Define el valor de la propiedad clgbrndr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGBRNDR(String value) {
            this.clgbrndr = value;
        }

        /**
         * Obtiene el valor de la propiedad pccatdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCCATDR() {
            return pccatdr;
        }

        /**
         * Define el valor de la propiedad pccatdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCCATDR(String value) {
            this.pccatdr = value;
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
         * Obtiene el valor de la propiedad instnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTNOCR() {
            return instnocr;
        }

        /**
         * Define el valor de la propiedad instnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTNOCR(String value) {
            this.instnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad routingcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGCR() {
            return routingcr;
        }

        /**
         * Define el valor de la propiedad routingcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGCR(String value) {
            this.routingcr = value;
        }

        /**
         * Obtiene el valor de la propiedad endptcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPTCR() {
            return endptcr;
        }

        /**
         * Define el valor de la propiedad endptcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPTCR(String value) {
            this.endptcr = value;
        }

        /**
         * Obtiene el valor de la propiedad clgprodcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLGPRODCR() {
            return clgprodcr;
        }

        /**
         * Define el valor de la propiedad clgprodcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLGPRODCR(String value) {
            this.clgprodcr = value;
        }

        /**
         * Obtiene el valor de la propiedad sectorcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCR() {
            return sectorcr;
        }

        /**
         * Define el valor de la propiedad sectorcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCR(String value) {
            this.sectorcr = value;
        }

        /**
         * Obtiene el valor de la propiedad upsourcercr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCERCR() {
            return upsourcercr;
        }

        /**
         * Define el valor de la propiedad upsourcercr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCERCR(String value) {
            this.upsourcercr = value;
        }

        /**
         * Obtiene el valor de la propiedad instnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTNODR() {
            return instnodr;
        }

        /**
         * Define el valor de la propiedad instnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTNODR(String value) {
            this.instnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad routingdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTINGDR() {
            return routingdr;
        }

        /**
         * Define el valor de la propiedad routingdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTINGDR(String value) {
            this.routingdr = value;
        }

        /**
         * Obtiene el valor de la propiedad endptdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENDPTDR() {
            return endptdr;
        }

        /**
         * Define el valor de la propiedad endptdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENDPTDR(String value) {
            this.endptdr = value;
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
         * Obtiene el valor de la propiedad sectordr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORDR() {
            return sectordr;
        }

        /**
         * Define el valor de la propiedad sectordr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORDR(String value) {
            this.sectordr = value;
        }

        /**
         * Obtiene el valor de la propiedad upsourcedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUPSOURCEDR() {
            return upsourcedr;
        }

        /**
         * Define el valor de la propiedad upsourcedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUPSOURCEDR(String value) {
            this.upsourcedr = value;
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
         * Obtiene el valor de la propiedad deliqstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDELIQSTAT() {
            return deliqstat;
        }

        /**
         * Define el valor de la propiedad deliqstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDELIQSTAT(String value) {
            this.deliqstat = value;
        }

        /**
         * Obtiene el valor de la propiedad giromodedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODEDR() {
            return giromodedr;
        }

        /**
         * Define el valor de la propiedad giromodedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODEDR(String value) {
            this.giromodedr = value;
        }

        /**
         * Obtiene el valor de la propiedad giroservicedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICEDR() {
            return giroservicedr;
        }

        /**
         * Define el valor de la propiedad giroservicedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICEDR(String value) {
            this.giroservicedr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraccnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNODR() {
            return payeraccnodr;
        }

        /**
         * Define el valor de la propiedad payeraccnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNODR(String value) {
            this.payeraccnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbranchdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRANCHDR() {
            return payerbranchdr;
        }

        /**
         * Define el valor de la propiedad payerbranchdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRANCHDR(String value) {
            this.payerbranchdr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbankcodedr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCODEDR() {
            return payerbankcodedr;
        }

        /**
         * Define el valor de la propiedad payerbankcodedr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCODEDR(String value) {
            this.payerbankcodedr = value;
        }

        /**
         * Obtiene el valor de la propiedad gironumberdr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERDR() {
            return gironumberdr;
        }

        /**
         * Define el valor de la propiedad gironumberdr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERDR(String value) {
            this.gironumberdr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress1DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS1DR() {
            return payeraddress1DR;
        }

        /**
         * Define el valor de la propiedad payeraddress1DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS1DR(String value) {
            this.payeraddress1DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress2DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS2DR() {
            return payeraddress2DR;
        }

        /**
         * Define el valor de la propiedad payeraddress2DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS2DR(String value) {
            this.payeraddress2DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress3DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS3DR() {
            return payeraddress3DR;
        }

        /**
         * Define el valor de la propiedad payeraddress3DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS3DR(String value) {
            this.payeraddress3DR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress4DR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS4DR() {
            return payeraddress4DR;
        }

        /**
         * Define el valor de la propiedad payeraddress4DR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS4DR(String value) {
            this.payeraddress4DR = value;
        }

        /**
         * Obtiene el valor de la propiedad giromodecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROMODECR() {
            return giromodecr;
        }

        /**
         * Define el valor de la propiedad giromodecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROMODECR(String value) {
            this.giromodecr = value;
        }

        /**
         * Obtiene el valor de la propiedad giroservicecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIROSERVICECR() {
            return giroservicecr;
        }

        /**
         * Define el valor de la propiedad giroservicecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIROSERVICECR(String value) {
            this.giroservicecr = value;
        }

        /**
         * Obtiene el valor de la propiedad gironumbercr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGIRONUMBERCR() {
            return gironumbercr;
        }

        /**
         * Define el valor de la propiedad gironumbercr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGIRONUMBERCR(String value) {
            this.gironumbercr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraccnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERACCNOCR() {
            return payeraccnocr;
        }

        /**
         * Define el valor de la propiedad payeraccnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERACCNOCR(String value) {
            this.payeraccnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbranchcr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBRANCHCR() {
            return payerbranchcr;
        }

        /**
         * Define el valor de la propiedad payerbranchcr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBRANCHCR(String value) {
            this.payerbranchcr = value;
        }

        /**
         * Obtiene el valor de la propiedad payerbankcodecr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERBANKCODECR() {
            return payerbankcodecr;
        }

        /**
         * Define el valor de la propiedad payerbankcodecr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERBANKCODECR(String value) {
            this.payerbankcodecr = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress1CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS1CR() {
            return payeraddress1CR;
        }

        /**
         * Define el valor de la propiedad payeraddress1CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS1CR(String value) {
            this.payeraddress1CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress2CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS2CR() {
            return payeraddress2CR;
        }

        /**
         * Define el valor de la propiedad payeraddress2CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS2CR(String value) {
            this.payeraddress2CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress3CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS3CR() {
            return payeraddress3CR;
        }

        /**
         * Define el valor de la propiedad payeraddress3CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS3CR(String value) {
            this.payeraddress3CR = value;
        }

        /**
         * Obtiene el valor de la propiedad payeraddress4CR.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYERADDRESS4CR() {
            return payeraddress4CR;
        }

        /**
         * Define el valor de la propiedad payeraddress4CR.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYERADDRESS4CR(String value) {
            this.payeraddress4CR = value;
        }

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
         * Obtiene el valor de la propiedad fielddate4.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDDATE4() {
            return fielddate4;
        }

        /**
         * Define el valor de la propiedad fielddate4.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDDATE4(XMLGregorianCalendar value) {
            this.fielddate4 = value;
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
         * Obtiene el valor de la propiedad aliqreversedpmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALIQREVERSEDPMT() {
            return aliqreversedpmt;
        }

        /**
         * Define el valor de la propiedad aliqreversedpmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALIQREVERSEDPMT(String value) {
            this.aliqreversedpmt = value;
        }

        /**
         * Obtiene el valor de la propiedad allowbackperiodentry.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALLOWBACKPERIODENTRY() {
            return allowbackperiodentry;
        }

        /**
         * Define el valor de la propiedad allowbackperiodentry.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALLOWBACKPERIODENTRY(String value) {
            this.allowbackperiodentry = value;
        }

        /**
         * Obtiene el valor de la propiedad amortized.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMORTIZED() {
            return amortized;
        }

        /**
         * Define el valor de la propiedad amortized.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMORTIZED(String value) {
            this.amortized = value;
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
         * Obtiene el valor de la propiedad applicationnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLICATIONNUM() {
            return applicationnum;
        }

        /**
         * Define el valor de la propiedad applicationnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLICATIONNUM(String value) {
            this.applicationnum = value;
        }

        /**
         * Obtiene el valor de la propiedad arvnapplied.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getARVNAPPLIED() {
            return arvnapplied;
        }

        /**
         * Define el valor de la propiedad arvnapplied.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setARVNAPPLIED(String value) {
            this.arvnapplied = value;
        }

        /**
         * Obtiene el valor de la propiedad automanrollover.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTOMANROLLOVER() {
            return automanrollover;
        }

        /**
         * Define el valor de la propiedad automanrollover.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTOMANROLLOVER(String value) {
            this.automanrollover = value;
        }

        /**
         * Obtiene el valor de la propiedad backvaleffdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getBACKVALEFFDT() {
            return backvaleffdt;
        }

        /**
         * Define el valor de la propiedad backvaleffdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setBACKVALEFFDT(XMLGregorianCalendar value) {
            this.backvaleffdt = value;
        }

        /**
         * Obtiene el valor de la propiedad calcreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCREQD() {
            return calcreqd;
        }

        /**
         * Define el valor de la propiedad calcreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCREQD(String value) {
            this.calcreqd = value;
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
         * Obtiene el valor de la propiedad crpaymentmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMENTMODE() {
            return crpaymentmode;
        }

        /**
         * Define el valor de la propiedad crpaymentmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMENTMODE(String value) {
            this.crpaymentmode = value;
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
         * Obtiene el valor de la propiedad drpaymentmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMENTMODE() {
            return drpaymentmode;
        }

        /**
         * Define el valor de la propiedad drpaymentmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMENTMODE(String value) {
            this.drpaymentmode = value;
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
         * Obtiene el valor de la propiedad extaccnocr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNOCR() {
            return extaccnocr;
        }

        /**
         * Define el valor de la propiedad extaccnocr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNOCR(String value) {
            this.extaccnocr = value;
        }

        /**
         * Obtiene el valor de la propiedad extaccnodr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTACCNODR() {
            return extaccnodr;
        }

        /**
         * Define el valor de la propiedad extaccnodr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTACCNODR(String value) {
            this.extaccnodr = value;
        }

        /**
         * Obtiene el valor de la propiedad fundedstatus.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFUNDEDSTATUS() {
            return fundedstatus;
        }

        /**
         * Define el valor de la propiedad fundedstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFUNDEDSTATUS(BigDecimal value) {
            this.fundedstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad hasproblems.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHASPROBLEMS() {
            return hasproblems;
        }

        /**
         * Define el valor de la propiedad hasproblems.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHASPROBLEMS(String value) {
            this.hasproblems = value;
        }

        /**
         * Obtiene el valor de la propiedad intstmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTSTMT() {
            return intstmt;
        }

        /**
         * Define el valor de la propiedad intstmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTSTMT(String value) {
            this.intstmt = value;
        }

        /**
         * Obtiene el valor de la propiedad lastintradayaccrdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLASTINTRADAYACCRDT() {
            return lastintradayaccrdt;
        }

        /**
         * Define el valor de la propiedad lastintradayaccrdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLASTINTRADAYACCRDT(XMLGregorianCalendar value) {
            this.lastintradayaccrdt = value;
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
         * Obtiene el valor de la propiedad linkedreference.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFERENCE() {
            return linkedreference;
        }

        /**
         * Define el valor de la propiedad linkedreference.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFERENCE(String value) {
            this.linkedreference = value;
        }

        /**
         * Obtiene el valor de la propiedad liqcompdatesflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQCOMPDATESFLAG() {
            return liqcompdatesflag;
        }

        /**
         * Define el valor de la propiedad liqcompdatesflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQCOMPDATESFLAG(String value) {
            this.liqcompdatesflag = value;
        }

        /**
         * Obtiene el valor de la propiedad maturitytype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMATURITYTYPE() {
            return maturitytype;
        }

        /**
         * Define el valor de la propiedad maturitytype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMATURITYTYPE(String value) {
            this.maturitytype = value;
        }

        /**
         * Obtiene el valor de la propiedad migrationdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMIGRATIONDATE() {
            return migrationdate;
        }

        /**
         * Define el valor de la propiedad migrationdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMIGRATIONDATE(XMLGregorianCalendar value) {
            this.migrationdate = value;
        }

        /**
         * Obtiene el valor de la propiedad nextaccrdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNEXTACCRDATE() {
            return nextaccrdate;
        }

        /**
         * Define el valor de la propiedad nextaccrdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNEXTACCRDATE(XMLGregorianCalendar value) {
            this.nextaccrdate = value;
        }

        /**
         * Obtiene el valor de la propiedad primaryapplicantid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRIMARYAPPLICANTID() {
            return primaryapplicantid;
        }

        /**
         * Define el valor de la propiedad primaryapplicantid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRIMARYAPPLICANTID(String value) {
            this.primaryapplicantid = value;
        }

        /**
         * Obtiene el valor de la propiedad primaryapplicantname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRIMARYAPPLICANTNAME() {
            return primaryapplicantname;
        }

        /**
         * Define el valor de la propiedad primaryapplicantname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRIMARYAPPLICANTNAME(String value) {
            this.primaryapplicantname = value;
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
         * Obtiene el valor de la propiedad ratecodepref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECODEPREF() {
            return ratecodepref;
        }

        /**
         * Define el valor de la propiedad ratecodepref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECODEPREF(String value) {
            this.ratecodepref = value;
        }

        /**
         * Obtiene el valor de la propiedad recalcactioncode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECALCACTIONCODE() {
            return recalcactioncode;
        }

        /**
         * Define el valor de la propiedad recalcactioncode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECALCACTIONCODE(String value) {
            this.recalcactioncode = value;
        }

        /**
         * Obtiene el valor de la propiedad residualamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRESIDUALAMOUNT() {
            return residualamount;
        }

        /**
         * Define el valor de la propiedad residualamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRESIDUALAMOUNT(BigDecimal value) {
            this.residualamount = value;
        }

        /**
         * Obtiene el valor de la propiedad stopaccruals.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTOPACCRUALS() {
            return stopaccruals;
        }

        /**
         * Define el valor de la propiedad stopaccruals.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTOPACCRUALS(String value) {
            this.stopaccruals = value;
        }

        /**
         * Obtiene el valor de la propiedad userdefinedstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSERDEFINEDSTATUS() {
            return userdefinedstatus;
        }

        /**
         * Define el valor de la propiedad userdefinedstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSERDEFINEDSTATUS(String value) {
            this.userdefinedstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad derivedstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDERIVEDSTATUS() {
            return derivedstatus;
        }

        /**
         * Define el valor de la propiedad derivedstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDERIVEDSTATUS(String value) {
            this.derivedstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad usgtstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSGTSTATUS() {
            return usgtstatus;
        }

        /**
         * Define el valor de la propiedad usgtstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSGTSTATUS(String value) {
            this.usgtstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad calcgp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCALCGP() {
            return calcgp;
        }

        /**
         * Define el valor de la propiedad calcgp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCALCGP(String value) {
            this.calcgp = value;
        }

        /**
         * Obtiene el valor de la propiedad amtavailable.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTAVAILABLE() {
            return amtavailable;
        }

        /**
         * Define el valor de la propiedad amtavailable.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTAVAILABLE(BigDecimal value) {
            this.amtavailable = value;
        }

        /**
         * Obtiene el valor de la propiedad commitmenttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMMITMENTTYPE() {
            return commitmenttype;
        }

        /**
         * Define el valor de la propiedad commitmenttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMMITMENTTYPE(String value) {
            this.commitmenttype = value;
        }

        /**
         * Obtiene el valor de la propiedad rolloverallowed.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVERALLOWED() {
            return rolloverallowed;
        }

        /**
         * Define el valor de la propiedad rolloverallowed.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVERALLOWED(String value) {
            this.rolloverallowed = value;
        }

        /**
         * Obtiene el valor de la propiedad loantype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANTYPE() {
            return loantype;
        }

        /**
         * Define el valor de la propiedad loantype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANTYPE(String value) {
            this.loantype = value;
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
         * Obtiene el valor de la propiedad recalcannuity.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECALCANNUITY() {
            return recalcannuity;
        }

        /**
         * Define el valor de la propiedad recalcannuity.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECALCANNUITY(String value) {
            this.recalcannuity = value;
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
         * Obtiene el valor de la propiedad holidayprd.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.HOLIDAYPRD }
         *     
         */
        public SaveRenogFS.LOANDET.HOLIDAYPRD getHOLIDAYPRD() {
            return holidayprd;
        }

        /**
         * Define el valor de la propiedad holidayprd.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.HOLIDAYPRD }
         *     
         */
        public void setHOLIDAYPRD(SaveRenogFS.LOANDET.HOLIDAYPRD value) {
            this.holidayprd = value;
        }

        /**
         * Obtiene el valor de la propiedad compdet.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.COMPDET }
         *     
         */
        public SaveRenogFS.LOANDET.COMPDET getCOMPDET() {
            return compdet;
        }

        /**
         * Define el valor de la propiedad compdet.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.COMPDET }
         *     
         */
        public void setCOMPDET(SaveRenogFS.LOANDET.COMPDET value) {
            this.compdet = value;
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
         * {@link SaveRenogFS.LOANDET.UDEDET }
         * 
         * 
         * @return
         *     The value of the udedet property.
         */
        public List<SaveRenogFS.LOANDET.UDEDET> getUDEDET() {
            if (udedet == null) {
                udedet = new ArrayList<>();
            }
            return this.udedet;
        }

        /**
         * Obtiene el valor de la propiedad othapplcnt.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.OTHAPPLCNT }
         *     
         */
        public SaveRenogFS.LOANDET.OTHAPPLCNT getOTHAPPLCNT() {
            return othapplcnt;
        }

        /**
         * Define el valor de la propiedad othapplcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.OTHAPPLCNT }
         *     
         */
        public void setOTHAPPLCNT(SaveRenogFS.LOANDET.OTHAPPLCNT value) {
            this.othapplcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad linkages.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.LINKAGES }
         *     
         */
        public SaveRenogFS.LOANDET.LINKAGES getLINKAGES() {
            return linkages;
        }

        /**
         * Define el valor de la propiedad linkages.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.LINKAGES }
         *     
         */
        public void setLINKAGES(SaveRenogFS.LOANDET.LINKAGES value) {
            this.linkages = value;
        }

        /**
         * Gets the value of the udertplan property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udertplan property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUDERTPLAN().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFS.LOANDET.UDERTPLAN }
         * 
         * 
         * @return
         *     The value of the udertplan property.
         */
        public List<SaveRenogFS.LOANDET.UDERTPLAN> getUDERTPLAN() {
            if (udertplan == null) {
                udertplan = new ArrayList<>();
            }
            return this.udertplan;
        }

        /**
         * Gets the value of the commpref property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the commpref property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMMPREF().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFS.LOANDET.COMMPREF }
         * 
         * 
         * @return
         *     The value of the commpref property.
         */
        public List<SaveRenogFS.LOANDET.COMMPREF> getCOMMPREF() {
            if (commpref == null) {
                commpref = new ArrayList<>();
            }
            return this.commpref;
        }

        /**
         * Gets the value of the property property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the property property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPROPERTY().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFS.LOANDET.PROPERTY }
         * 
         * 
         * @return
         *     The value of the property property.
         */
        public List<SaveRenogFS.LOANDET.PROPERTY> getPROPERTY() {
            if (property == null) {
                property = new ArrayList<>();
            }
            return this.property;
        }

        /**
         * Obtiene el valor de la propiedad promotions.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.PROMOTIONS }
         *     
         */
        public SaveRenogFS.LOANDET.PROMOTIONS getPROMOTIONS() {
            return promotions;
        }

        /**
         * Define el valor de la propiedad promotions.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.PROMOTIONS }
         *     
         */
        public void setPROMOTIONS(SaveRenogFS.LOANDET.PROMOTIONS value) {
            this.promotions = value;
        }

        /**
         * Obtiene el valor de la propiedad misdetails.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.MISDETAILS }
         *     
         */
        public SaveRenogFS.LOANDET.MISDETAILS getMISDETAILS() {
            return misdetails;
        }

        /**
         * Define el valor de la propiedad misdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.MISDETAILS }
         *     
         */
        public void setMISDETAILS(SaveRenogFS.LOANDET.MISDETAILS value) {
            this.misdetails = value;
        }

        /**
         * Obtiene el valor de la propiedad advsuppress.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.ADVSUPPRESS }
         *     
         */
        public SaveRenogFS.LOANDET.ADVSUPPRESS getADVSUPPRESS() {
            return advsuppress;
        }

        /**
         * Define el valor de la propiedad advsuppress.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.ADVSUPPRESS }
         *     
         */
        public void setADVSUPPRESS(SaveRenogFS.LOANDET.ADVSUPPRESS value) {
            this.advsuppress = value;
        }

        /**
         * Obtiene el valor de la propiedad eventremk.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.EVENTREMK }
         *     
         */
        public SaveRenogFS.LOANDET.EVENTREMK getEVENTREMK() {
            return eventremk;
        }

        /**
         * Define el valor de la propiedad eventremk.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.EVENTREMK }
         *     
         */
        public void setEVENTREMK(SaveRenogFS.LOANDET.EVENTREMK value) {
            this.eventremk = value;
        }

        /**
         * Obtiene el valor de la propiedad udfdetails.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.UDFDETAILS }
         *     
         */
        public SaveRenogFS.LOANDET.UDFDETAILS getUDFDETAILS() {
            return udfdetails;
        }

        /**
         * Define el valor de la propiedad udfdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.UDFDETAILS }
         *     
         */
        public void setUDFDETAILS(SaveRenogFS.LOANDET.UDFDETAILS value) {
            this.udfdetails = value;
        }

        /**
         * Obtiene el valor de la propiedad chargedet.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.CHARGEDET }
         *     
         */
        public SaveRenogFS.LOANDET.CHARGEDET getCHARGEDET() {
            return chargedet;
        }

        /**
         * Define el valor de la propiedad chargedet.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.CHARGEDET }
         *     
         */
        public void setCHARGEDET(SaveRenogFS.LOANDET.CHARGEDET value) {
            this.chargedet = value;
        }

        /**
         * Obtiene el valor de la propiedad accountholiday.
         * 
         * @return
         *     possible object is
         *     {@link SaveRenogFS.LOANDET.ACCOUNTHOLIDAY }
         *     
         */
        public SaveRenogFS.LOANDET.ACCOUNTHOLIDAY getACCOUNTHOLIDAY() {
            return accountholiday;
        }

        /**
         * Define el valor de la propiedad accountholiday.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveRenogFS.LOANDET.ACCOUNTHOLIDAY }
         *     
         */
        public void setACCOUNTHOLIDAY(SaveRenogFS.LOANDET.ACCOUNTHOLIDAY value) {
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
         *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
        public static class ADVSUPPRESS {

            @XmlElement(name = "MSGTYPE")
            protected BigInteger msgtype;

            /**
             * Obtiene el valor de la propiedad msgtype.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getMSGTYPE() {
                return msgtype;
            }

            /**
             * Define el valor de la propiedad msgtype.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setMSGTYPE(BigInteger value) {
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "waiverflag",
            "sttlmtccy",
            "amtdue",
            "settlementseqnum",
            "exponentialflag"
        })
        public static class CHARGEDET {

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
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;
            @XmlElement(name = "STTLMTCCY")
            protected String sttlmtccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
            protected BigInteger settlementseqnum;
            @XmlElement(name = "EXPONENTIAL_FLAG")
            protected String exponentialflag;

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
         *         <element name="LAST_DSBR_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="MATURITY_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="DSBR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "lastdsbrdt",
            "maturitydt",
            "dsbrflag"
        })
        public static class COMMPREF {

            @XmlElement(name = "LAST_DSBR_DT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar lastdsbrdt;
            @XmlElement(name = "MATURITY_DT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar maturitydt;
            @XmlElement(name = "DSBR_FLAG")
            protected String dsbrflag;

            /**
             * Obtiene el valor de la propiedad lastdsbrdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLASTDSBRDT() {
                return lastdsbrdt;
            }

            /**
             * Define el valor de la propiedad lastdsbrdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLASTDSBRDT(XMLGregorianCalendar value) {
                this.lastdsbrdt = value;
            }

            /**
             * Obtiene el valor de la propiedad maturitydt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getMATURITYDT() {
                return maturitydt;
            }

            /**
             * Define el valor de la propiedad maturitydt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setMATURITYDT(XMLGregorianCalendar value) {
                this.maturitydt = value;
            }

            /**
             * Obtiene el valor de la propiedad dsbrflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDSBRFLAG() {
                return dsbrflag;
            }

            /**
             * Define el valor de la propiedad dsbrflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDSBRFLAG(String value) {
                this.dsbrflag = value;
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
         *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *         <element name="SVCACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SVCACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTACNMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PCCATCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXTACNMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PCCATDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ROUTINGCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDPTCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGPRODCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SECTORCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         <element name="EXPONENTIAL_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPSCH" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "comptype",
            "compccy",
            "capitalized",
            "maincompflag",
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
            "svcacc",
            "svcaccbrn",
            "extacnocr",
            "extacnmcr",
            "clgbkcr",
            "clgbrncr",
            "pccatcr",
            "extacnodr",
            "extacnmdr",
            "clgbkdr",
            "clgbrndr",
            "pccatdr",
            "cardno",
            "instnocr",
            "routingcr",
            "endptcr",
            "clgprodcr",
            "sectorcr",
            "upsourcercr",
            "instnodr",
            "routingdr",
            "endptdr",
            "clgproddr",
            "sectordr",
            "upsourcedr",
            "giroserdr",
            "giromddr",
            "gironumdr",
            "payerbkdr",
            "payerbrndr",
            "payeracnodr",
            "payeradd1DR",
            "payeradd2DR",
            "payeradd3DR",
            "payeradd4DR",
            "girosercr",
            "giromdcr",
            "gironumcr",
            "payerbkcr",
            "payerbrncr",
            "payeracnocr",
            "payeradd1CR",
            "payeradd2CR",
            "payeradd3CR",
            "payeradd4CR",
            "fundint",
            "fundroll",
            "verifyfunds",
            "irrappl",
            "settlementseqnum",
            "exponentialflag",
            "compsch"
        })
        public static class COMPDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "COMPCCY")
            protected String compccy;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "MAINCOMPFLAG")
            protected String maincompflag;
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
            @XmlElement(name = "SVCACC")
            protected String svcacc;
            @XmlElement(name = "SVCACCBRN")
            protected String svcaccbrn;
            @XmlElement(name = "EXTACNOCR")
            protected String extacnocr;
            @XmlElement(name = "EXTACNMCR")
            protected String extacnmcr;
            @XmlElement(name = "CLGBKCR")
            protected String clgbkcr;
            @XmlElement(name = "CLGBRNCR")
            protected String clgbrncr;
            @XmlElement(name = "PCCATCR")
            protected String pccatcr;
            @XmlElement(name = "EXTACNODR")
            protected String extacnodr;
            @XmlElement(name = "EXTACNMDR")
            protected String extacnmdr;
            @XmlElement(name = "CLGBKDR")
            protected String clgbkdr;
            @XmlElement(name = "CLGBRNDR")
            protected String clgbrndr;
            @XmlElement(name = "PCCATDR")
            protected String pccatdr;
            @XmlElement(name = "CARDNO")
            protected String cardno;
            @XmlElement(name = "INSTNOCR")
            protected String instnocr;
            @XmlElement(name = "ROUTINGCR")
            protected String routingcr;
            @XmlElement(name = "ENDPTCR")
            protected String endptcr;
            @XmlElement(name = "CLGPRODCR")
            protected String clgprodcr;
            @XmlElement(name = "SECTORCR")
            protected String sectorcr;
            @XmlElement(name = "UPSOURCERCR")
            protected String upsourcercr;
            @XmlElement(name = "INSTNODR")
            protected String instnodr;
            @XmlElement(name = "ROUTINGDR")
            protected String routingdr;
            @XmlElement(name = "ENDPTDR")
            protected String endptdr;
            @XmlElement(name = "CLGPRODDR")
            protected String clgproddr;
            @XmlElement(name = "SECTORDR")
            protected String sectordr;
            @XmlElement(name = "UPSOURCEDR")
            protected String upsourcedr;
            @XmlElement(name = "GIROSERDR")
            protected String giroserdr;
            @XmlElement(name = "GIROMDDR")
            protected String giromddr;
            @XmlElement(name = "GIRONUMDR")
            protected String gironumdr;
            @XmlElement(name = "PAYERBKDR")
            protected String payerbkdr;
            @XmlElement(name = "PAYERBRNDR")
            protected String payerbrndr;
            @XmlElement(name = "PAYERACNODR")
            protected String payeracnodr;
            @XmlElement(name = "PAYERADD1DR")
            protected String payeradd1DR;
            @XmlElement(name = "PAYERADD2DR")
            protected String payeradd2DR;
            @XmlElement(name = "PAYERADD3DR")
            protected String payeradd3DR;
            @XmlElement(name = "PAYERADD4DR")
            protected String payeradd4DR;
            @XmlElement(name = "GIROSERCR")
            protected String girosercr;
            @XmlElement(name = "GIROMDCR")
            protected String giromdcr;
            @XmlElement(name = "GIRONUMCR")
            protected String gironumcr;
            @XmlElement(name = "PAYERBKCR")
            protected String payerbkcr;
            @XmlElement(name = "PAYERBRNCR")
            protected String payerbrncr;
            @XmlElement(name = "PAYERACNOCR")
            protected String payeracnocr;
            @XmlElement(name = "PAYERADD1CR")
            protected String payeradd1CR;
            @XmlElement(name = "PAYERADD2CR")
            protected String payeradd2CR;
            @XmlElement(name = "PAYERADD3CR")
            protected String payeradd3CR;
            @XmlElement(name = "PAYERADD4CR")
            protected String payeradd4CR;
            @XmlElement(name = "FUNDINT")
            protected String fundint;
            @XmlElement(name = "FUNDROLL")
            protected String fundroll;
            @XmlElement(name = "VERIFYFUNDS")
            protected String verifyfunds;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "SETTLEMENT_SEQ_NUM", required = true)
            protected BigInteger settlementseqnum;
            @XmlElement(name = "EXPONENTIAL_FLAG")
            protected String exponentialflag;
            @XmlElement(name = "COMPSCH")
            protected SaveRenogFS.LOANDET.COMPDET.COMPSCH compsch;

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
             * Obtiene el valor de la propiedad svcacc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSVCACC() {
                return svcacc;
            }

            /**
             * Define el valor de la propiedad svcacc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSVCACC(String value) {
                this.svcacc = value;
            }

            /**
             * Obtiene el valor de la propiedad svcaccbrn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSVCACCBRN() {
                return svcaccbrn;
            }

            /**
             * Define el valor de la propiedad svcaccbrn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSVCACCBRN(String value) {
                this.svcaccbrn = value;
            }

            /**
             * Obtiene el valor de la propiedad extacnocr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNOCR() {
                return extacnocr;
            }

            /**
             * Define el valor de la propiedad extacnocr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNOCR(String value) {
                this.extacnocr = value;
            }

            /**
             * Obtiene el valor de la propiedad extacnmcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNMCR() {
                return extacnmcr;
            }

            /**
             * Define el valor de la propiedad extacnmcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNMCR(String value) {
                this.extacnmcr = value;
            }

            /**
             * Obtiene el valor de la propiedad clgbkcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBKCR() {
                return clgbkcr;
            }

            /**
             * Define el valor de la propiedad clgbkcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBKCR(String value) {
                this.clgbkcr = value;
            }

            /**
             * Obtiene el valor de la propiedad clgbrncr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBRNCR() {
                return clgbrncr;
            }

            /**
             * Define el valor de la propiedad clgbrncr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBRNCR(String value) {
                this.clgbrncr = value;
            }

            /**
             * Obtiene el valor de la propiedad pccatcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPCCATCR() {
                return pccatcr;
            }

            /**
             * Define el valor de la propiedad pccatcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPCCATCR(String value) {
                this.pccatcr = value;
            }

            /**
             * Obtiene el valor de la propiedad extacnodr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNODR() {
                return extacnodr;
            }

            /**
             * Define el valor de la propiedad extacnodr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNODR(String value) {
                this.extacnodr = value;
            }

            /**
             * Obtiene el valor de la propiedad extacnmdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEXTACNMDR() {
                return extacnmdr;
            }

            /**
             * Define el valor de la propiedad extacnmdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEXTACNMDR(String value) {
                this.extacnmdr = value;
            }

            /**
             * Obtiene el valor de la propiedad clgbkdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBKDR() {
                return clgbkdr;
            }

            /**
             * Define el valor de la propiedad clgbkdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBKDR(String value) {
                this.clgbkdr = value;
            }

            /**
             * Obtiene el valor de la propiedad clgbrndr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGBRNDR() {
                return clgbrndr;
            }

            /**
             * Define el valor de la propiedad clgbrndr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGBRNDR(String value) {
                this.clgbrndr = value;
            }

            /**
             * Obtiene el valor de la propiedad pccatdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPCCATDR() {
                return pccatdr;
            }

            /**
             * Define el valor de la propiedad pccatdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPCCATDR(String value) {
                this.pccatdr = value;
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
             * Obtiene el valor de la propiedad instnocr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTNOCR() {
                return instnocr;
            }

            /**
             * Define el valor de la propiedad instnocr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTNOCR(String value) {
                this.instnocr = value;
            }

            /**
             * Obtiene el valor de la propiedad routingcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getROUTINGCR() {
                return routingcr;
            }

            /**
             * Define el valor de la propiedad routingcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setROUTINGCR(String value) {
                this.routingcr = value;
            }

            /**
             * Obtiene el valor de la propiedad endptcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENDPTCR() {
                return endptcr;
            }

            /**
             * Define el valor de la propiedad endptcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENDPTCR(String value) {
                this.endptcr = value;
            }

            /**
             * Obtiene el valor de la propiedad clgprodcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCLGPRODCR() {
                return clgprodcr;
            }

            /**
             * Define el valor de la propiedad clgprodcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCLGPRODCR(String value) {
                this.clgprodcr = value;
            }

            /**
             * Obtiene el valor de la propiedad sectorcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSECTORCR() {
                return sectorcr;
            }

            /**
             * Define el valor de la propiedad sectorcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSECTORCR(String value) {
                this.sectorcr = value;
            }

            /**
             * Obtiene el valor de la propiedad upsourcercr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUPSOURCERCR() {
                return upsourcercr;
            }

            /**
             * Define el valor de la propiedad upsourcercr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUPSOURCERCR(String value) {
                this.upsourcercr = value;
            }

            /**
             * Obtiene el valor de la propiedad instnodr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTNODR() {
                return instnodr;
            }

            /**
             * Define el valor de la propiedad instnodr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTNODR(String value) {
                this.instnodr = value;
            }

            /**
             * Obtiene el valor de la propiedad routingdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getROUTINGDR() {
                return routingdr;
            }

            /**
             * Define el valor de la propiedad routingdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setROUTINGDR(String value) {
                this.routingdr = value;
            }

            /**
             * Obtiene el valor de la propiedad endptdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENDPTDR() {
                return endptdr;
            }

            /**
             * Define el valor de la propiedad endptdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENDPTDR(String value) {
                this.endptdr = value;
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
             * Obtiene el valor de la propiedad sectordr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSECTORDR() {
                return sectordr;
            }

            /**
             * Define el valor de la propiedad sectordr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSECTORDR(String value) {
                this.sectordr = value;
            }

            /**
             * Obtiene el valor de la propiedad upsourcedr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUPSOURCEDR() {
                return upsourcedr;
            }

            /**
             * Define el valor de la propiedad upsourcedr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUPSOURCEDR(String value) {
                this.upsourcedr = value;
            }

            /**
             * Obtiene el valor de la propiedad giroserdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROSERDR() {
                return giroserdr;
            }

            /**
             * Define el valor de la propiedad giroserdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROSERDR(String value) {
                this.giroserdr = value;
            }

            /**
             * Obtiene el valor de la propiedad giromddr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROMDDR() {
                return giromddr;
            }

            /**
             * Define el valor de la propiedad giromddr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROMDDR(String value) {
                this.giromddr = value;
            }

            /**
             * Obtiene el valor de la propiedad gironumdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIRONUMDR() {
                return gironumdr;
            }

            /**
             * Define el valor de la propiedad gironumdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIRONUMDR(String value) {
                this.gironumdr = value;
            }

            /**
             * Obtiene el valor de la propiedad payerbkdr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBKDR() {
                return payerbkdr;
            }

            /**
             * Define el valor de la propiedad payerbkdr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBKDR(String value) {
                this.payerbkdr = value;
            }

            /**
             * Obtiene el valor de la propiedad payerbrndr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBRNDR() {
                return payerbrndr;
            }

            /**
             * Define el valor de la propiedad payerbrndr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBRNDR(String value) {
                this.payerbrndr = value;
            }

            /**
             * Obtiene el valor de la propiedad payeracnodr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERACNODR() {
                return payeracnodr;
            }

            /**
             * Define el valor de la propiedad payeracnodr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERACNODR(String value) {
                this.payeracnodr = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd1DR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD1DR() {
                return payeradd1DR;
            }

            /**
             * Define el valor de la propiedad payeradd1DR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD1DR(String value) {
                this.payeradd1DR = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd2DR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD2DR() {
                return payeradd2DR;
            }

            /**
             * Define el valor de la propiedad payeradd2DR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD2DR(String value) {
                this.payeradd2DR = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd3DR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD3DR() {
                return payeradd3DR;
            }

            /**
             * Define el valor de la propiedad payeradd3DR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD3DR(String value) {
                this.payeradd3DR = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd4DR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD4DR() {
                return payeradd4DR;
            }

            /**
             * Define el valor de la propiedad payeradd4DR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD4DR(String value) {
                this.payeradd4DR = value;
            }

            /**
             * Obtiene el valor de la propiedad girosercr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROSERCR() {
                return girosercr;
            }

            /**
             * Define el valor de la propiedad girosercr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROSERCR(String value) {
                this.girosercr = value;
            }

            /**
             * Obtiene el valor de la propiedad giromdcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIROMDCR() {
                return giromdcr;
            }

            /**
             * Define el valor de la propiedad giromdcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIROMDCR(String value) {
                this.giromdcr = value;
            }

            /**
             * Obtiene el valor de la propiedad gironumcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGIRONUMCR() {
                return gironumcr;
            }

            /**
             * Define el valor de la propiedad gironumcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGIRONUMCR(String value) {
                this.gironumcr = value;
            }

            /**
             * Obtiene el valor de la propiedad payerbkcr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBKCR() {
                return payerbkcr;
            }

            /**
             * Define el valor de la propiedad payerbkcr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBKCR(String value) {
                this.payerbkcr = value;
            }

            /**
             * Obtiene el valor de la propiedad payerbrncr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERBRNCR() {
                return payerbrncr;
            }

            /**
             * Define el valor de la propiedad payerbrncr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERBRNCR(String value) {
                this.payerbrncr = value;
            }

            /**
             * Obtiene el valor de la propiedad payeracnocr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERACNOCR() {
                return payeracnocr;
            }

            /**
             * Define el valor de la propiedad payeracnocr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERACNOCR(String value) {
                this.payeracnocr = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd1CR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD1CR() {
                return payeradd1CR;
            }

            /**
             * Define el valor de la propiedad payeradd1CR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD1CR(String value) {
                this.payeradd1CR = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd2CR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD2CR() {
                return payeradd2CR;
            }

            /**
             * Define el valor de la propiedad payeradd2CR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD2CR(String value) {
                this.payeradd2CR = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd3CR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD3CR() {
                return payeradd3CR;
            }

            /**
             * Define el valor de la propiedad payeradd3CR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD3CR(String value) {
                this.payeradd3CR = value;
            }

            /**
             * Obtiene el valor de la propiedad payeradd4CR.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPAYERADD4CR() {
                return payeradd4CR;
            }

            /**
             * Define el valor de la propiedad payeradd4CR.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPAYERADD4CR(String value) {
                this.payeradd4CR = value;
            }

            /**
             * Obtiene el valor de la propiedad fundint.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFUNDINT() {
                return fundint;
            }

            /**
             * Define el valor de la propiedad fundint.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFUNDINT(String value) {
                this.fundint = value;
            }

            /**
             * Obtiene el valor de la propiedad fundroll.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFUNDROLL() {
                return fundroll;
            }

            /**
             * Define el valor de la propiedad fundroll.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFUNDROLL(String value) {
                this.fundroll = value;
            }

            /**
             * Obtiene el valor de la propiedad verifyfunds.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVERIFYFUNDS() {
                return verifyfunds;
            }

            /**
             * Define el valor de la propiedad verifyfunds.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVERIFYFUNDS(String value) {
                this.verifyfunds = value;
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
             * Obtiene el valor de la propiedad compsch.
             * 
             * @return
             *     possible object is
             *     {@link SaveRenogFS.LOANDET.COMPDET.COMPSCH }
             *     
             */
            public SaveRenogFS.LOANDET.COMPDET.COMPSCH getCOMPSCH() {
                return compsch;
            }

            /**
             * Define el valor de la propiedad compsch.
             * 
             * @param value
             *     allowed object is
             *     {@link SaveRenogFS.LOANDET.COMPDET.COMPSCH }
             *     
             */
            public void setCOMPSCH(SaveRenogFS.LOANDET.COMPDET.COMPSCH value) {
                this.compsch = value;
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
             *         <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="DUEDTON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
                "firstdue",
                "noofsch",
                "freq",
                "unit",
                "enddt",
                "amount",
                "capitalized",
                "waiverflag",
                "schstdt",
                "duedton"
            })
            public static class COMPSCH {

                @XmlElement(name = "SCHTYPE")
                protected String schtype;
                @XmlElement(name = "SCHFLAG")
                protected String schflag;
                @XmlElement(name = "FORMULA")
                protected String formula;
                @XmlElement(name = "FIRSTDUE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar firstdue;
                @XmlElement(name = "NOOFSCH")
                protected BigInteger noofsch;
                @XmlElement(name = "FREQ")
                protected BigInteger freq;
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
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedton;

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
                 * Obtiene el valor de la propiedad firstdue.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getFIRSTDUE() {
                    return firstdue;
                }

                /**
                 * Define el valor de la propiedad firstdue.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setFIRSTDUE(XMLGregorianCalendar value) {
                    this.firstdue = value;
                }

                /**
                 * Obtiene el valor de la propiedad noofsch.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getNOOFSCH() {
                    return noofsch;
                }

                /**
                 * Define el valor de la propiedad noofsch.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setNOOFSCH(BigInteger value) {
                    this.noofsch = value;
                }

                /**
                 * Obtiene el valor de la propiedad freq.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getFREQ() {
                    return freq;
                }

                /**
                 * Define el valor de la propiedad freq.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setFREQ(BigInteger value) {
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
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getDUEDTON() {
                    return duedton;
                }

                /**
                 * Define el valor de la propiedad duedton.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setDUEDTON(XMLGregorianCalendar value) {
                    this.duedton = value;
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
        public static class EVENTREMK {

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
            "period"
        })
        public static class HOLIDAYPRD {

            @XmlElement(name = "PERIOD")
            protected String period;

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
         *         <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "linkageseqno",
            "linktype",
            "linkagebranch",
            "linkrefno",
            "linkamt",
            "custid",
            "secportion"
        })
        public static class LINKAGES {

            @XmlElement(name = "LINKAGE_SEQ_NO")
            protected String linkageseqno;
            @XmlElement(name = "LINKTYPE")
            protected String linktype;
            @XmlElement(name = "LINKAGE_BRANCH")
            protected String linkagebranch;
            @XmlElement(name = "LINKREFNO")
            protected String linkrefno;
            @XmlElement(name = "LINKAMT")
            protected BigDecimal linkamt;
            @XmlElement(name = "CUSTID")
            protected String custid;
            @XmlElement(name = "SECPORTION")
            protected BigDecimal secportion;

            /**
             * Obtiene el valor de la propiedad linkageseqno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKAGESEQNO() {
                return linkageseqno;
            }

            /**
             * Define el valor de la propiedad linkageseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKAGESEQNO(String value) {
                this.linkageseqno = value;
            }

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
             * Obtiene el valor de la propiedad linkagebranch.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKAGEBRANCH() {
                return linkagebranch;
            }

            /**
             * Define el valor de la propiedad linkagebranch.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKAGEBRANCH(String value) {
                this.linkagebranch = value;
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
         *         <element name="RATEFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="POOLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRCFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="REFRTTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CALCMETHO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SERIALNO" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         <element name="MISGROUP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MISGRTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MISGRCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *         <element name="UNITTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *         <element name="COSTCODE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COSTCODE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COSTCODE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COSTCODE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COSTCODE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CUSTOMER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "rateflag",
            "poolcode",
            "prcflag",
            "refrate",
            "refrtty",
            "calcmetho",
            "ccy",
            "refrtcd",
            "refspread",
            "relacc",
            "relref",
            "serialno",
            "misgroup",
            "misgrtxn",
            "mishead",
            "misgrcomp",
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
            "unittype",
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
            "costcode1",
            "costcode2",
            "costcode3",
            "costcode4",
            "costcode5",
            "customer",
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

            @XmlElement(name = "RATEFLAG")
            protected String rateflag;
            @XmlElement(name = "POOLCODE")
            protected String poolcode;
            @XmlElement(name = "PRCFLAG")
            protected String prcflag;
            @XmlElement(name = "REFRATE")
            protected BigDecimal refrate;
            @XmlElement(name = "REFRTTY")
            protected String refrtty;
            @XmlElement(name = "CALCMETHO")
            protected String calcmetho;
            @XmlElement(name = "CCY")
            protected String ccy;
            @XmlElement(name = "REFRTCD")
            protected String refrtcd;
            @XmlElement(name = "REFSPREAD")
            protected String refspread;
            @XmlElement(name = "RELACC")
            protected String relacc;
            @XmlElement(name = "RELREF")
            protected String relref;
            @XmlElement(name = "SERIALNO")
            protected BigInteger serialno;
            @XmlElement(name = "MISGROUP")
            protected String misgroup;
            @XmlElement(name = "MISGRTXN")
            protected String misgrtxn;
            @XmlElement(name = "MISHEAD")
            protected String mishead;
            @XmlElement(name = "MISGRCOMP")
            protected String misgrcomp;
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
            @XmlElement(name = "UNITTYPE")
            protected String unittype;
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
            @XmlElement(name = "COSTCODE1")
            protected String costcode1;
            @XmlElement(name = "COSTCODE2")
            protected String costcode2;
            @XmlElement(name = "COSTCODE3")
            protected String costcode3;
            @XmlElement(name = "COSTCODE4")
            protected String costcode4;
            @XmlElement(name = "COSTCODE5")
            protected String costcode5;
            @XmlElement(name = "CUSTOMER")
            protected String customer;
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
             * Obtiene el valor de la propiedad rateflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATEFLAG() {
                return rateflag;
            }

            /**
             * Define el valor de la propiedad rateflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATEFLAG(String value) {
                this.rateflag = value;
            }

            /**
             * Obtiene el valor de la propiedad poolcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPOOLCODE() {
                return poolcode;
            }

            /**
             * Define el valor de la propiedad poolcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPOOLCODE(String value) {
                this.poolcode = value;
            }

            /**
             * Obtiene el valor de la propiedad prcflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRCFLAG() {
                return prcflag;
            }

            /**
             * Define el valor de la propiedad prcflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRCFLAG(String value) {
                this.prcflag = value;
            }

            /**
             * Obtiene el valor de la propiedad refrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getREFRATE() {
                return refrate;
            }

            /**
             * Define el valor de la propiedad refrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setREFRATE(BigDecimal value) {
                this.refrate = value;
            }

            /**
             * Obtiene el valor de la propiedad refrtty.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREFRTTY() {
                return refrtty;
            }

            /**
             * Define el valor de la propiedad refrtty.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREFRTTY(String value) {
                this.refrtty = value;
            }

            /**
             * Obtiene el valor de la propiedad calcmetho.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCALCMETHO() {
                return calcmetho;
            }

            /**
             * Define el valor de la propiedad calcmetho.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCALCMETHO(String value) {
                this.calcmetho = value;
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
             * Obtiene el valor de la propiedad refspread.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREFSPREAD() {
                return refspread;
            }

            /**
             * Define el valor de la propiedad refspread.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREFSPREAD(String value) {
                this.refspread = value;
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
             * Obtiene el valor de la propiedad serialno.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getSERIALNO() {
                return serialno;
            }

            /**
             * Define el valor de la propiedad serialno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setSERIALNO(BigInteger value) {
                this.serialno = value;
            }

            /**
             * Obtiene el valor de la propiedad misgroup.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMISGROUP() {
                return misgroup;
            }

            /**
             * Define el valor de la propiedad misgroup.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMISGROUP(String value) {
                this.misgroup = value;
            }

            /**
             * Obtiene el valor de la propiedad misgrtxn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMISGRTXN() {
                return misgrtxn;
            }

            /**
             * Define el valor de la propiedad misgrtxn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMISGRTXN(String value) {
                this.misgrtxn = value;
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
             * Obtiene el valor de la propiedad misgrcomp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMISGRCOMP() {
                return misgrcomp;
            }

            /**
             * Define el valor de la propiedad misgrcomp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMISGRCOMP(String value) {
                this.misgrcomp = value;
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
             * Obtiene el valor de la propiedad unittype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUNITTYPE() {
                return unittype;
            }

            /**
             * Define el valor de la propiedad unittype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUNITTYPE(String value) {
                this.unittype = value;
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
             * Obtiene el valor de la propiedad costcode1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE1() {
                return costcode1;
            }

            /**
             * Define el valor de la propiedad costcode1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE1(String value) {
                this.costcode1 = value;
            }

            /**
             * Obtiene el valor de la propiedad costcode2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE2() {
                return costcode2;
            }

            /**
             * Define el valor de la propiedad costcode2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE2(String value) {
                this.costcode2 = value;
            }

            /**
             * Obtiene el valor de la propiedad costcode3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE3() {
                return costcode3;
            }

            /**
             * Define el valor de la propiedad costcode3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE3(String value) {
                this.costcode3 = value;
            }

            /**
             * Obtiene el valor de la propiedad costcode4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE4() {
                return costcode4;
            }

            /**
             * Define el valor de la propiedad costcode4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE4(String value) {
                this.costcode4 = value;
            }

            /**
             * Obtiene el valor de la propiedad costcode5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOSTCODE5() {
                return costcode5;
            }

            /**
             * Define el valor de la propiedad costcode5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOSTCODE5(String value) {
                this.costcode5 = value;
            }

            /**
             * Obtiene el valor de la propiedad customer.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCUSTOMER() {
                return customer;
            }

            /**
             * Define el valor de la propiedad customer.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCUSTOMER(String value) {
                this.customer = value;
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
         *         <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "effdate"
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
            @XmlElement(name = "EFFDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdate;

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
             * Obtiene el valor de la propiedad effdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEFFDATE() {
                return effdate;
            }

            /**
             * Define el valor de la propiedad effdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEFFDATE(XMLGregorianCalendar value) {
                this.effdate = value;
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
         *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
            protected BigInteger priority;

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
             *     {@link BigInteger }
             *     
             */
            public BigInteger getPRIORITY() {
                return priority;
            }

            /**
             * Define el valor de la propiedad priority.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setPRIORITY(BigInteger value) {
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
         *         <element name="PNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PADDRESS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PADDRESS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PADDRESS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="POWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="OMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LMARGIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="VCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "pname",
            "ptype",
            "paddress1",
            "paddress2",
            "paddress3",
            "paddress4",
            "country",
            "powner",
            "page",
            "pvalue",
            "omargin",
            "lmargin",
            "vccy"
        })
        public static class PROPERTY {

            @XmlElement(name = "PNAME")
            protected String pname;
            @XmlElement(name = "PTYPE")
            protected String ptype;
            @XmlElement(name = "PADDRESS1")
            protected String paddress1;
            @XmlElement(name = "PADDRESS2")
            protected String paddress2;
            @XmlElement(name = "PADDRESS3")
            protected String paddress3;
            @XmlElement(name = "PADDRESS4")
            protected String paddress4;
            @XmlElement(name = "COUNTRY")
            protected String country;
            @XmlElement(name = "POWNER")
            protected String powner;
            @XmlElement(name = "PAGE")
            protected BigDecimal page;
            @XmlElement(name = "PVALUE")
            protected BigDecimal pvalue;
            @XmlElement(name = "OMARGIN")
            protected BigDecimal omargin;
            @XmlElement(name = "LMARGIN")
            protected BigDecimal lmargin;
            @XmlElement(name = "VCCY")
            protected String vccy;

            /**
             * Obtiene el valor de la propiedad pname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPNAME() {
                return pname;
            }

            /**
             * Define el valor de la propiedad pname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPNAME(String value) {
                this.pname = value;
            }

            /**
             * Obtiene el valor de la propiedad ptype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPTYPE() {
                return ptype;
            }

            /**
             * Define el valor de la propiedad ptype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPTYPE(String value) {
                this.ptype = value;
            }

            /**
             * Obtiene el valor de la propiedad paddress1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPADDRESS1() {
                return paddress1;
            }

            /**
             * Define el valor de la propiedad paddress1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPADDRESS1(String value) {
                this.paddress1 = value;
            }

            /**
             * Obtiene el valor de la propiedad paddress2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPADDRESS2() {
                return paddress2;
            }

            /**
             * Define el valor de la propiedad paddress2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPADDRESS2(String value) {
                this.paddress2 = value;
            }

            /**
             * Obtiene el valor de la propiedad paddress3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPADDRESS3() {
                return paddress3;
            }

            /**
             * Define el valor de la propiedad paddress3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPADDRESS3(String value) {
                this.paddress3 = value;
            }

            /**
             * Obtiene el valor de la propiedad paddress4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPADDRESS4() {
                return paddress4;
            }

            /**
             * Define el valor de la propiedad paddress4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPADDRESS4(String value) {
                this.paddress4 = value;
            }

            /**
             * Obtiene el valor de la propiedad country.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOUNTRY() {
                return country;
            }

            /**
             * Define el valor de la propiedad country.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOUNTRY(String value) {
                this.country = value;
            }

            /**
             * Obtiene el valor de la propiedad powner.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPOWNER() {
                return powner;
            }

            /**
             * Define el valor de la propiedad powner.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPOWNER(String value) {
                this.powner = value;
            }

            /**
             * Obtiene el valor de la propiedad page.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPAGE() {
                return page;
            }

            /**
             * Define el valor de la propiedad page.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPAGE(BigDecimal value) {
                this.page = value;
            }

            /**
             * Obtiene el valor de la propiedad pvalue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getPVALUE() {
                return pvalue;
            }

            /**
             * Define el valor de la propiedad pvalue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setPVALUE(BigDecimal value) {
                this.pvalue = value;
            }

            /**
             * Obtiene el valor de la propiedad omargin.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getOMARGIN() {
                return omargin;
            }

            /**
             * Define el valor de la propiedad omargin.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setOMARGIN(BigDecimal value) {
                this.omargin = value;
            }

            /**
             * Obtiene el valor de la propiedad lmargin.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLMARGIN() {
                return lmargin;
            }

            /**
             * Define el valor de la propiedad lmargin.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLMARGIN(BigDecimal value) {
                this.lmargin = value;
            }

            /**
             * Obtiene el valor de la propiedad vccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVCCY() {
                return vccy;
            }

            /**
             * Define el valor de la propiedad vccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVCCY(String value) {
                this.vccy = value;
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
         *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            protected List<SaveRenogFS.LOANDET.UDEDET.UDEVALS> udevals;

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
             * {@link SaveRenogFS.LOANDET.UDEDET.UDEVALS }
             * 
             * 
             * @return
             *     The value of the udevals property.
             */
            public List<SaveRenogFS.LOANDET.UDEDET.UDEVALS> getUDEVALS() {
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
             *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "udeval",
                "udeid",
                "resolval",
                "ratecd",
                "tdbranch",
                "codeuse",
                "ratetyp",
                "ratebasis"
            })
            public static class UDEVALS {

                @XmlElement(name = "UDEVAL")
                protected BigInteger udeval;
                @XmlElement(name = "UDEID")
                protected String udeid;
                @XmlElement(name = "RESOLVAL")
                protected BigDecimal resolval;
                @XmlElement(name = "RATECD")
                protected String ratecd;
                @XmlElement(name = "TD_BRANCH")
                protected String tdbranch;
                @XmlElement(name = "CODEUSE")
                protected String codeuse;
                @XmlElement(name = "RATETYP")
                protected String ratetyp;
                @XmlElement(name = "RATE_BASIS")
                protected String ratebasis;

                /**
                 * Obtiene el valor de la propiedad udeval.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getUDEVAL() {
                    return udeval;
                }

                /**
                 * Define el valor de la propiedad udeval.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setUDEVAL(BigInteger value) {
                    this.udeval = value;
                }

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
                 * Obtiene el valor de la propiedad tdbranch.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTDBRANCH() {
                    return tdbranch;
                }

                /**
                 * Define el valor de la propiedad tdbranch.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTDBRANCH(String value) {
                    this.tdbranch = value;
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
         *         <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "periodstdt",
            "periodenddt"
        })
        public static class UDERTPLAN {

            @XmlElement(name = "PERIOD_ST_DT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar periodstdt;
            @XmlElement(name = "PERIOD_END_DT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar periodenddt;

            /**
             * Obtiene el valor de la propiedad periodstdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getPERIODSTDT() {
                return periodstdt;
            }

            /**
             * Define el valor de la propiedad periodstdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setPERIODSTDT(XMLGregorianCalendar value) {
                this.periodstdt = value;
            }

            /**
             * Obtiene el valor de la propiedad periodenddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getPERIODENDDT() {
                return periodenddt;
            }

            /**
             * Define el valor de la propiedad periodenddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setPERIODENDDT(XMLGregorianCalendar value) {
                this.periodenddt = value;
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
     *         <element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "liqdamt",
        "rollamt",
        "waiveamt"
    })
    public static class ROLLCOMPONENT {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "LIQDAMT")
        protected BigDecimal liqdamt;
        @XmlElement(name = "ROLLAMT")
        protected BigDecimal rollamt;
        @XmlElement(name = "WAIVEAMT")
        protected BigDecimal waiveamt;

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
         * Obtiene el valor de la propiedad liqdamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIQDAMT() {
            return liqdamt;
        }

        /**
         * Define el valor de la propiedad liqdamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIQDAMT(BigDecimal value) {
            this.liqdamt = value;
        }

        /**
         * Obtiene el valor de la propiedad rollamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getROLLAMT() {
            return rollamt;
        }

        /**
         * Define el valor de la propiedad rollamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setROLLAMT(BigDecimal value) {
            this.rollamt = value;
        }

        /**
         * Obtiene el valor de la propiedad waiveamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getWAIVEAMT() {
            return waiveamt;
        }

        /**
         * Define el valor de la propiedad waiveamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setWAIVEAMT(BigDecimal value) {
            this.waiveamt = value;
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
     *         <element name="UDENM" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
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
        "udenm",
        "udeval",
        "effdt"
    })
    public static class ROLLPENALRATE {

        @XmlElement(name = "UDENM", required = true)
        protected String udenm;
        @XmlElement(name = "UDEVAL")
        protected BigInteger udeval;
        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

        /**
         * Obtiene el valor de la propiedad udenm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDENM() {
            return udenm;
        }

        /**
         * Define el valor de la propiedad udenm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDENM(String value) {
            this.udenm = value;
        }

        /**
         * Obtiene el valor de la propiedad udeval.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getUDEVAL() {
            return udeval;
        }

        /**
         * Define el valor de la propiedad udeval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setUDEVAL(BigInteger value) {
            this.udeval = value;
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
     *         <element name="PERIOD_ST_DT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="PERIOD_END_DT" type="{http://www.w3.org/2001/XMLSchema}date"/>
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
        "periodstdt",
        "periodenddt"
    })
    public static class UDERTPLAN {

        @XmlElement(name = "PERIOD_ST_DT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodstdt;
        @XmlElement(name = "PERIOD_END_DT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar periodenddt;

        /**
         * Obtiene el valor de la propiedad periodstdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODSTDT() {
            return periodstdt;
        }

        /**
         * Define el valor de la propiedad periodstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODSTDT(XMLGregorianCalendar value) {
            this.periodstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad periodenddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPERIODENDDT() {
            return periodenddt;
        }

        /**
         * Define el valor de la propiedad periodenddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPERIODENDDT(XMLGregorianCalendar value) {
            this.periodenddt = value;
        }

    }

}
