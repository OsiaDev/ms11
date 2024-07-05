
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
 * <p>Clase Java para AuthRolloverFSResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AuthRolloverFSResponse">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TOTAMTTOBEPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOTAMTTOBEPAID_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="ROLLCOMPDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTOUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="DRROLLSETT" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="CRROLLSETT" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="ROLLLOANDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
 *                   <element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="USGT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="L_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="L_NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="L_VALDAT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="L_MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="L_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="L_CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="L_CUSTNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTAT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMT_AVAILABLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COMMITMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVER_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOAN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USER_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   <element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEFCIF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="OTHAPPLCNT" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="HOLIDAYPRD" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="SETTLDETAILS" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VERSION_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TAG_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CCY_RESTRICTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="SETTLEMENT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PAY_RECEIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRUMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRUMENT_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHANGE_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHANGE_RATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PARTY_INFO_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NETTING_INDICATOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OUR_CORRESPONDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYMENT_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SNDR_TO_RCVR_INFO6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EX_RATE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ERI_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ERI_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RATE_CODE_PREFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SEND_MESG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MIN_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="INTERPAY_GENERATED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLEARING_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GENERATION_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="IBAN_AC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ISSUING_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYABLE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRINTED_STATIONARY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROUTING_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS_TYPE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS_TYPE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS_TYPE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS_TYPE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS_TYPE5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS_TYPE6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OTHER_DETAILS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NETTING_ACROSS_MODULES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NETTING_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COVER_BY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_PROD_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_STATION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_CPTY_AC_PREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_PARTY_BIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_PARTY_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REQD_103" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REQD_103P" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AGREEMENT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="POST_ACCOUNTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="XREF_PC_CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXT_PARTY_CLG_NTWK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CUST_SPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EXTERNAL_EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SPREAD_DEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RTGS_PAYMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BANKING_PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RTGS_NETWORK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="CHECKLIST" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="REMARK" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="COMPDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                                         <complexType>
 *                                           <complexContent>
 *                                             <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               <sequence>
 *                                                 <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                                 <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                                 <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                                 <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                               </sequence>
 *                                             </restriction>
 *                                           </complexContent>
 *                                         </complexType>
 *                                       </element>
 *                                       <element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                                         <complexType>
 *                                           <complexContent>
 *                                             <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               <sequence>
 *                                                 <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                                 <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                                 <element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                               </sequence>
 *                                             </restriction>
 *                                           </complexContent>
 *                                         </complexType>
 *                                       </element>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                     </sequence>
 *                                   </restriction>
 *                                 </complexContent>
 *                               </complexType>
 *                             </element>
 *                             <element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="CHARGEDET" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                             <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="CHARGESCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                                       <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *                   <element name="LINKAGES" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMT_BLOCK_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="EVENTADVICES" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FORMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GENERATION_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="ADVSUPPRESS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="MIS-MASTER" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="COMMITUTILS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMMIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMMIT_EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINK_BRN_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="LINK_EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINK_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LINK_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LINK_CCY_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="INCR_DECR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMMIT_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="ACCOUNT-EMI-CHG" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHGEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CHGEMIPCNT" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                             <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
@XmlType(name = "AuthRolloverFSResponse", propOrder = {
    "xref",
    "accno",
    "brn",
    "execdt",
    "valdt",
    "prd",
    "ccy",
    "esn",
    "custid",
    "isavail",
    "totamttobepaid",
    "totamttobepaidlcy",
    "liquidationorder",
    "rollcompdet",
    "drrollsett",
    "crrollsett",
    "rollloandet"
})
public class AuthRolloverFSResponse {

    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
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
    @XmlElement(name = "TOTAMTTOBEPAID")
    protected BigDecimal totamttobepaid;
    @XmlElement(name = "TOTAMTTOBEPAID_LCY")
    protected BigDecimal totamttobepaidlcy;
    @XmlElement(name = "LIQUIDATIONORDER")
    protected List<AuthRolloverFSResponse.LIQUIDATIONORDER> liquidationorder;
    @XmlElement(name = "ROLLCOMPDET")
    protected List<AuthRolloverFSResponse.ROLLCOMPDET> rollcompdet;
    @XmlElement(name = "DRROLLSETT")
    protected List<AuthRolloverFSResponse.DRROLLSETT> drrollsett;
    @XmlElement(name = "CRROLLSETT")
    protected List<AuthRolloverFSResponse.CRROLLSETT> crrollsett;
    @XmlElement(name = "ROLLLOANDET")
    protected List<AuthRolloverFSResponse.ROLLLOANDET> rollloandet;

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
     * Obtiene el valor de la propiedad totamttobepaid.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTAMTTOBEPAID() {
        return totamttobepaid;
    }

    /**
     * Define el valor de la propiedad totamttobepaid.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTAMTTOBEPAID(BigDecimal value) {
        this.totamttobepaid = value;
    }

    /**
     * Obtiene el valor de la propiedad totamttobepaidlcy.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTAMTTOBEPAIDLCY() {
        return totamttobepaidlcy;
    }

    /**
     * Define el valor de la propiedad totamttobepaidlcy.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTAMTTOBEPAIDLCY(BigDecimal value) {
        this.totamttobepaidlcy = value;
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
     * {@link AuthRolloverFSResponse.LIQUIDATIONORDER }
     * 
     * 
     * @return
     *     The value of the liquidationorder property.
     */
    public List<AuthRolloverFSResponse.LIQUIDATIONORDER> getLIQUIDATIONORDER() {
        if (liquidationorder == null) {
            liquidationorder = new ArrayList<>();
        }
        return this.liquidationorder;
    }

    /**
     * Gets the value of the rollcompdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rollcompdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLCOMPDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthRolloverFSResponse.ROLLCOMPDET }
     * 
     * 
     * @return
     *     The value of the rollcompdet property.
     */
    public List<AuthRolloverFSResponse.ROLLCOMPDET> getROLLCOMPDET() {
        if (rollcompdet == null) {
            rollcompdet = new ArrayList<>();
        }
        return this.rollcompdet;
    }

    /**
     * Gets the value of the drrollsett property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the drrollsett property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDRROLLSETT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthRolloverFSResponse.DRROLLSETT }
     * 
     * 
     * @return
     *     The value of the drrollsett property.
     */
    public List<AuthRolloverFSResponse.DRROLLSETT> getDRROLLSETT() {
        if (drrollsett == null) {
            drrollsett = new ArrayList<>();
        }
        return this.drrollsett;
    }

    /**
     * Gets the value of the crrollsett property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the crrollsett property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCRROLLSETT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthRolloverFSResponse.CRROLLSETT }
     * 
     * 
     * @return
     *     The value of the crrollsett property.
     */
    public List<AuthRolloverFSResponse.CRROLLSETT> getCRROLLSETT() {
        if (crrollsett == null) {
            crrollsett = new ArrayList<>();
        }
        return this.crrollsett;
    }

    /**
     * Gets the value of the rollloandet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the rollloandet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getROLLLOANDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AuthRolloverFSResponse.ROLLLOANDET }
     * 
     * 
     * @return
     *     The value of the rollloandet property.
     */
    public List<AuthRolloverFSResponse.ROLLLOANDET> getROLLLOANDET() {
        if (rollloandet == null) {
            rollloandet = new ArrayList<>();
        }
        return this.rollloandet;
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
     *         <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "sttlref",
        "drcrsttl",
        "pmntmode",
        "amtsttl",
        "exchrate",
        "amtsttlacy",
        "sttlccy",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "instrno",
        "clrhouse",
        "rembank",
        "rembrn",
        "remacc",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "accno",
        "brn",
        "esn",
        "rollcomppmntdet"
    })
    public static class CRROLLSETT {

        @XmlElement(name = "STTLREF")
        protected String sttlref;
        @XmlElement(name = "DRCRSTTL")
        protected String drcrsttl;
        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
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
        @XmlElement(name = "ACCNO", required = true)
        protected String accno;
        @XmlElement(name = "BRN", required = true)
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigInteger esn;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected List<AuthRolloverFSResponse.CRROLLSETT.ROLLCOMPPMNTDET> rollcomppmntdet;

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
         * Obtiene el valor de la propiedad drcrsttl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRCRSTTL() {
            return drcrsttl;
        }

        /**
         * Define el valor de la propiedad drcrsttl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRCRSTTL(String value) {
            this.drcrsttl = value;
        }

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
         * Gets the value of the rollcomppmntdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rollcomppmntdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLCOMPPMNTDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.CRROLLSETT.ROLLCOMPPMNTDET }
         * 
         * 
         * @return
         *     The value of the rollcomppmntdet property.
         */
        public List<AuthRolloverFSResponse.CRROLLSETT.ROLLCOMPPMNTDET> getROLLCOMPPMNTDET() {
            if (rollcomppmntdet == null) {
                rollcomppmntdet = new ArrayList<>();
            }
            return this.rollcomppmntdet;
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
         *         <element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "amtsettl",
            "cmpsttlccy",
            "accno",
            "brn",
            "esn",
            "sttlref"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "CMPSTTLCCY")
            protected BigDecimal cmpsttlccy;
            @XmlElement(name = "ACCNO", required = true)
            protected String accno;
            @XmlElement(name = "BRN", required = true)
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigInteger esn;
            @XmlElement(name = "STTLREF")
            protected String sttlref;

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

            /**
             * Obtiene el valor de la propiedad cmpsttlccy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPSTTLCCY() {
                return cmpsttlccy;
            }

            /**
             * Define el valor de la propiedad cmpsttlccy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPSTTLCCY(BigDecimal value) {
                this.cmpsttlccy = value;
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
     *         <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRCRSTTL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PMNTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTSTTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTSTTLACY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STTLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRHOUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REMACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CARDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTACNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UPSOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="ROLLCOMPPMNTDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSETTL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                   <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "sttlref",
        "drcrsttl",
        "pmntmode",
        "amtsttl",
        "exchrate",
        "amtsttlacy",
        "sttlccy",
        "sttlbrn",
        "sttlacc",
        "sttlprd",
        "instrno",
        "clrhouse",
        "rembank",
        "rembrn",
        "remacc",
        "routing",
        "endpt",
        "cardno",
        "extacno",
        "extacnm",
        "clgbk",
        "clgbrn",
        "sector",
        "upsource",
        "accno",
        "brn",
        "esn",
        "rollcomppmntdet"
    })
    public static class DRROLLSETT {

        @XmlElement(name = "STTLREF")
        protected String sttlref;
        @XmlElement(name = "DRCRSTTL")
        protected String drcrsttl;
        @XmlElement(name = "PMNTMODE")
        protected String pmntmode;
        @XmlElement(name = "AMTSTTL")
        protected BigDecimal amtsttl;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;
        @XmlElement(name = "AMTSTTLACY")
        protected BigDecimal amtsttlacy;
        @XmlElement(name = "STTLCCY")
        protected String sttlccy;
        @XmlElement(name = "STTLBRN")
        protected String sttlbrn;
        @XmlElement(name = "STTLACC")
        protected String sttlacc;
        @XmlElement(name = "STTLPRD")
        protected String sttlprd;
        @XmlElement(name = "INSTRNO")
        protected String instrno;
        @XmlElement(name = "CLRHOUSE")
        protected String clrhouse;
        @XmlElement(name = "REMBANK")
        protected String rembank;
        @XmlElement(name = "REMBRN")
        protected String rembrn;
        @XmlElement(name = "REMACC")
        protected String remacc;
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
        @XmlElement(name = "ACCNO", required = true)
        protected String accno;
        @XmlElement(name = "BRN", required = true)
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigInteger esn;
        @XmlElement(name = "ROLLCOMPPMNTDET")
        protected List<AuthRolloverFSResponse.DRROLLSETT.ROLLCOMPPMNTDET> rollcomppmntdet;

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
         * Obtiene el valor de la propiedad drcrsttl.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRCRSTTL() {
            return drcrsttl;
        }

        /**
         * Define el valor de la propiedad drcrsttl.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRCRSTTL(String value) {
            this.drcrsttl = value;
        }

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
         * Gets the value of the rollcomppmntdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rollcomppmntdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLCOMPPMNTDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.DRROLLSETT.ROLLCOMPPMNTDET }
         * 
         * 
         * @return
         *     The value of the rollcomppmntdet property.
         */
        public List<AuthRolloverFSResponse.DRROLLSETT.ROLLCOMPPMNTDET> getROLLCOMPPMNTDET() {
            if (rollcomppmntdet == null) {
                rollcomppmntdet = new ArrayList<>();
            }
            return this.rollcomppmntdet;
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
         *         <element name="CMPSTTLCCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *         <element name="STTLREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "amtsettl",
            "cmpsttlccy",
            "accno",
            "brn",
            "esn",
            "sttlref"
        })
        public static class ROLLCOMPPMNTDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTSETTL")
            protected BigDecimal amtsettl;
            @XmlElement(name = "CMPSTTLCCY")
            protected BigDecimal cmpsttlccy;
            @XmlElement(name = "ACCNO", required = true)
            protected String accno;
            @XmlElement(name = "BRN", required = true)
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigInteger esn;
            @XmlElement(name = "STTLREF")
            protected String sttlref;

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

            /**
             * Obtiene el valor de la propiedad cmpsttlccy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCMPSTTLCCY() {
                return cmpsttlccy;
            }

            /**
             * Define el valor de la propiedad cmpsttlccy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCMPSTTLCCY(BigDecimal value) {
                this.cmpsttlccy = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTOUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIQDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ROLLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
        "amtout",
        "liqdamt",
        "rollamt",
        "waiveamt",
        "accno",
        "brn",
        "esn"
    })
    public static class ROLLCOMPDET {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "AMTOUT")
        protected BigDecimal amtout;
        @XmlElement(name = "LIQDAMT")
        protected BigDecimal liqdamt;
        @XmlElement(name = "ROLLAMT")
        protected BigDecimal rollamt;
        @XmlElement(name = "WAIVEAMT")
        protected BigDecimal waiveamt;
        @XmlElement(name = "ACCNO", required = true)
        protected String accno;
        @XmlElement(name = "BRN", required = true)
        protected String brn;
        @XmlElement(name = "ESN")
        protected BigInteger esn;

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
         * Obtiene el valor de la propiedad amtout.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTOUT() {
            return amtout;
        }

        /**
         * Define el valor de la propiedad amtout.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTOUT(BigDecimal value) {
            this.amtout = value;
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
     *         <element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NO_OF_INST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FREQ_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FIRST_INS_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOWNPAYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNT_BLOCK_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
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
     *         <element name="PAYER_BANK_CODE_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_BRANCH_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ACC_NO_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS1_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS2_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS3_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYER_ADDRESS4_CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="USGT_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CALCGP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="L_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="L_NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="L_VALDAT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="L_MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="L_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="L_CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="L_CUSTNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTAT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMT_AVAILABLE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COMMITMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVER_ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOAN_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USER_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EMIFREQ" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         <element name="MINEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXEMI" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EMIFREQUNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROMOTIONS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="UDEDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
     *         <element name="HOLIDAYPRD" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PERIOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="SETTLDETAILS" minOccurs="0">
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
     *                   <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
     *                   <element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="CHECKLIST" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CHECKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
     *         <element name="COMPDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
     *                               <complexType>
     *                                 <complexContent>
     *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     <sequence>
     *                                       <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                                       <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                                       <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                                       <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                                     </sequence>
     *                                   </restriction>
     *                                 </complexContent>
     *                               </complexType>
     *                             </element>
     *                             <element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0">
     *                               <complexType>
     *                                 <complexContent>
     *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     <sequence>
     *                                       <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                                       <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                                       <element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
     *                   <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
     *                             <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
     *         <element name="CHARGEDET" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                   <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="CHARGESCHEDULE" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                             <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
     *         <element name="LINKAGES" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="LINKAGE_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMT_BLOCK_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="EVENTADVICES" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FORMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GENERATION_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="ADVSUPPRESS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="MIS-MASTER" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
     *                             <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                             <element name="COSTCOD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COSTCOD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COSTCOD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COSTCOD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COSTCOD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *                             <element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="COMMITUTILS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMMIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMMIT_EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINK_BRN_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="LINK_EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINK_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LINK_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LINK_CCY_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="INCR_DECR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMMIT_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "scode",
        "xref",
        "accno",
        "brn",
        "prd",
        "prdcat",
        "custid",
        "ccy",
        "amount",
        "valdt",
        "bookdt",
        "matdt",
        "noofinst",
        "frequnit",
        "freq",
        "firstinsdate",
        "duedateson",
        "emiamt",
        "altaccno",
        "contstat",
        "netamt",
        "exchrt",
        "downpayamt",
        "origstdt",
        "cheqbook",
        "amountblockflag",
        "amendpast",
        "atmfacility",
        "passbook",
        "liqdback",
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
        "payerbankcodecr",
        "payerbranchcr",
        "payeraccnocr",
        "payeraddress1CR",
        "payeraddress2CR",
        "payeraddress3CR",
        "payeraddress4CR",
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
        "usgtstatus",
        "calcgp",
        "authstat",
        "verno",
        "lamount",
        "lnetamt",
        "lvaldat",
        "lmatdt",
        "lccy",
        "lcustid",
        "lcustnm",
        "makerid",
        "makerstamp",
        "authstat1",
        "checkerid",
        "checkerstamp",
        "clgbkcr",
        "esn",
        "amtavailable",
        "commitmenttype",
        "rolloverallowed",
        "loantype",
        "userrefno",
        "emifreq",
        "minemi",
        "maxemi",
        "emifrequnit",
        "enddate",
        "ratechgaction",
        "promotions",
        "othapplcnt",
        "udedet",
        "holidayprd",
        "settldetails",
        "rollcomp",
        "checklist",
        "remark",
        "compdet",
        "chargedet",
        "linkages",
        "eventadvices",
        "advsuppress",
        "mismaster",
        "commitutils",
        "accountemichg"
    })
    public static class ROLLLOANDET {

        @XmlElement(name = "SCODE")
        protected String scode;
        @XmlElement(name = "XREF")
        protected String xref;
        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "PRD")
        protected String prd;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "BOOKDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar bookdt;
        @XmlElement(name = "MATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar matdt;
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
        @XmlElement(name = "CONTSTAT")
        protected String contstat;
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
        @XmlElement(name = "PASSBOOK")
        protected String passbook;
        @XmlElement(name = "LIQDBACK")
        protected String liqdback;
        @XmlElement(name = "AUTOLIQ")
        protected String autoliq;
        @XmlElement(name = "PARTLIQ")
        protected String partliq;
        @XmlElement(name = "RETRIES")
        protected BigInteger retries;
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
        @XmlElement(name = "PAYER_BANK_CODE_CR")
        protected String payerbankcodecr;
        @XmlElement(name = "PAYER_BRANCH_CR")
        protected String payerbranchcr;
        @XmlElement(name = "PAYER_ACC_NO_CR")
        protected String payeraccnocr;
        @XmlElement(name = "PAYER_ADDRESS1_CR")
        protected String payeraddress1CR;
        @XmlElement(name = "PAYER_ADDRESS2_CR")
        protected String payeraddress2CR;
        @XmlElement(name = "PAYER_ADDRESS3_CR")
        protected String payeraddress3CR;
        @XmlElement(name = "PAYER_ADDRESS4_CR")
        protected String payeraddress4CR;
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
        @XmlElement(name = "USGT_STATUS")
        protected String usgtstatus;
        @XmlElement(name = "CALCGP")
        protected String calcgp;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "VERNO")
        protected BigDecimal verno;
        @XmlElement(name = "L_AMOUNT")
        protected BigDecimal lamount;
        @XmlElement(name = "L_NETAMT")
        protected BigDecimal lnetamt;
        @XmlElement(name = "L_VALDAT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lvaldat;
        @XmlElement(name = "L_MATDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lmatdt;
        @XmlElement(name = "L_CCY")
        protected String lccy;
        @XmlElement(name = "L_CUSTID")
        protected String lcustid;
        @XmlElement(name = "L_CUSTNM")
        protected String lcustnm;
        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "MAKERSTAMP")
        protected String makerstamp;
        @XmlElement(name = "AUTHSTAT1")
        protected String authstat1;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "CHECKERSTAMP")
        protected String checkerstamp;
        @XmlElement(name = "CLGBKCR")
        protected String clgbkcr;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "AMT_AVAILABLE")
        protected BigDecimal amtavailable;
        @XmlElement(name = "COMMITMENT_TYPE")
        protected String commitmenttype;
        @XmlElement(name = "ROLLOVER_ALLOWED")
        protected String rolloverallowed;
        @XmlElement(name = "LOAN_TYPE")
        protected String loantype;
        @XmlElement(name = "USER_REF_NO")
        protected String userrefno;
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
        @XmlElement(name = "PROMOTIONS")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.PROMOTIONS> promotions;
        @XmlElement(name = "OTHAPPLCNT")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.OTHAPPLCNT> othapplcnt;
        @XmlElement(name = "UDEDET")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.UDEDET> udedet;
        @XmlElement(name = "HOLIDAYPRD")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.HOLIDAYPRD> holidayprd;
        @XmlElement(name = "SETTLDETAILS")
        protected AuthRolloverFSResponse.ROLLLOANDET.SETTLDETAILS settldetails;
        @XmlElement(name = "ROLLCOMP")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.ROLLCOMP> rollcomp;
        @XmlElement(name = "CHECKLIST")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.CHECKLIST> checklist;
        @XmlElement(name = "REMARK")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.REMARK> remark;
        @XmlElement(name = "COMPDET")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET> compdet;
        @XmlElement(name = "CHARGEDET")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.CHARGEDET> chargedet;
        @XmlElement(name = "LINKAGES")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.LINKAGES> linkages;
        @XmlElement(name = "EVENTADVICES")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.EVENTADVICES> eventadvices;
        @XmlElement(name = "ADVSUPPRESS")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.ADVSUPPRESS> advsuppress;
        @XmlElement(name = "MIS-MASTER")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.MISMASTER> mismaster;
        @XmlElement(name = "COMMITUTILS")
        protected List<AuthRolloverFSResponse.ROLLLOANDET.COMMITUTILS> commitutils;
        @XmlElement(name = "ACCOUNT-EMI-CHG")
        protected AuthRolloverFSResponse.ROLLLOANDET.ACCOUNTEMICHG accountemichg;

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
         * Obtiene el valor de la propiedad contstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTSTAT() {
            return contstat;
        }

        /**
         * Define el valor de la propiedad contstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTSTAT(String value) {
            this.contstat = value;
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
         *     {@link BigInteger }
         *     
         */
        public BigInteger getRETRIES() {
            return retries;
        }

        /**
         * Define el valor de la propiedad retries.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setRETRIES(BigInteger value) {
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
         * Obtiene el valor de la propiedad lamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLAMOUNT() {
            return lamount;
        }

        /**
         * Define el valor de la propiedad lamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLAMOUNT(BigDecimal value) {
            this.lamount = value;
        }

        /**
         * Obtiene el valor de la propiedad lnetamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLNETAMT() {
            return lnetamt;
        }

        /**
         * Define el valor de la propiedad lnetamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLNETAMT(BigDecimal value) {
            this.lnetamt = value;
        }

        /**
         * Obtiene el valor de la propiedad lvaldat.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLVALDAT() {
            return lvaldat;
        }

        /**
         * Define el valor de la propiedad lvaldat.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLVALDAT(XMLGregorianCalendar value) {
            this.lvaldat = value;
        }

        /**
         * Obtiene el valor de la propiedad lmatdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLMATDT() {
            return lmatdt;
        }

        /**
         * Define el valor de la propiedad lmatdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLMATDT(XMLGregorianCalendar value) {
            this.lmatdt = value;
        }

        /**
         * Obtiene el valor de la propiedad lccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCCY() {
            return lccy;
        }

        /**
         * Define el valor de la propiedad lccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCCY(String value) {
            this.lccy = value;
        }

        /**
         * Obtiene el valor de la propiedad lcustid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCUSTID() {
            return lcustid;
        }

        /**
         * Define el valor de la propiedad lcustid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCUSTID(String value) {
            this.lcustid = value;
        }

        /**
         * Obtiene el valor de la propiedad lcustnm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLCUSTNM() {
            return lcustnm;
        }

        /**
         * Define el valor de la propiedad lcustnm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLCUSTNM(String value) {
            this.lcustnm = value;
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
         * Obtiene el valor de la propiedad authstat1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTHSTAT1() {
            return authstat1;
        }

        /**
         * Define el valor de la propiedad authstat1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTHSTAT1(String value) {
            this.authstat1 = value;
        }

        /**
         * Obtiene el valor de la propiedad checkerid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKERID() {
            return checkerid;
        }

        /**
         * Define el valor de la propiedad checkerid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKERID(String value) {
            this.checkerid = value;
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.PROMOTIONS }
         * 
         * 
         * @return
         *     The value of the promotions property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.PROMOTIONS> getPROMOTIONS() {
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.OTHAPPLCNT }
         * 
         * 
         * @return
         *     The value of the othapplcnt property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.OTHAPPLCNT> getOTHAPPLCNT() {
            if (othapplcnt == null) {
                othapplcnt = new ArrayList<>();
            }
            return this.othapplcnt;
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.UDEDET }
         * 
         * 
         * @return
         *     The value of the udedet property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.UDEDET> getUDEDET() {
            if (udedet == null) {
                udedet = new ArrayList<>();
            }
            return this.udedet;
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.HOLIDAYPRD }
         * 
         * 
         * @return
         *     The value of the holidayprd property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.HOLIDAYPRD> getHOLIDAYPRD() {
            if (holidayprd == null) {
                holidayprd = new ArrayList<>();
            }
            return this.holidayprd;
        }

        /**
         * Obtiene el valor de la propiedad settldetails.
         * 
         * @return
         *     possible object is
         *     {@link AuthRolloverFSResponse.ROLLLOANDET.SETTLDETAILS }
         *     
         */
        public AuthRolloverFSResponse.ROLLLOANDET.SETTLDETAILS getSETTLDETAILS() {
            return settldetails;
        }

        /**
         * Define el valor de la propiedad settldetails.
         * 
         * @param value
         *     allowed object is
         *     {@link AuthRolloverFSResponse.ROLLLOANDET.SETTLDETAILS }
         *     
         */
        public void setSETTLDETAILS(AuthRolloverFSResponse.ROLLLOANDET.SETTLDETAILS value) {
            this.settldetails = value;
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.ROLLCOMP }
         * 
         * 
         * @return
         *     The value of the rollcomp property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.ROLLCOMP> getROLLCOMP() {
            if (rollcomp == null) {
                rollcomp = new ArrayList<>();
            }
            return this.rollcomp;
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
         *    getCHECKLIST().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.CHECKLIST }
         * 
         * 
         * @return
         *     The value of the checklist property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.CHECKLIST> getCHECKLIST() {
            if (checklist == null) {
                checklist = new ArrayList<>();
            }
            return this.checklist;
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.REMARK }
         * 
         * 
         * @return
         *     The value of the remark property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.REMARK> getREMARK() {
            if (remark == null) {
                remark = new ArrayList<>();
            }
            return this.remark;
        }

        /**
         * Gets the value of the compdet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compdet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.COMPDET }
         * 
         * 
         * @return
         *     The value of the compdet property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET> getCOMPDET() {
            if (compdet == null) {
                compdet = new ArrayList<>();
            }
            return this.compdet;
        }

        /**
         * Gets the value of the chargedet property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the chargedet property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCHARGEDET().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.CHARGEDET }
         * 
         * 
         * @return
         *     The value of the chargedet property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.CHARGEDET> getCHARGEDET() {
            if (chargedet == null) {
                chargedet = new ArrayList<>();
            }
            return this.chargedet;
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
         * {@link AuthRolloverFSResponse.ROLLLOANDET.LINKAGES }
         * 
         * 
         * @return
         *     The value of the linkages property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.LINKAGES> getLINKAGES() {
            if (linkages == null) {
                linkages = new ArrayList<>();
            }
            return this.linkages;
        }

        /**
         * Gets the value of the eventadvices property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the eventadvices property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getEVENTADVICES().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.EVENTADVICES }
         * 
         * 
         * @return
         *     The value of the eventadvices property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.EVENTADVICES> getEVENTADVICES() {
            if (eventadvices == null) {
                eventadvices = new ArrayList<>();
            }
            return this.eventadvices;
        }

        /**
         * Gets the value of the advsuppress property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the advsuppress property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getADVSUPPRESS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.ADVSUPPRESS }
         * 
         * 
         * @return
         *     The value of the advsuppress property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.ADVSUPPRESS> getADVSUPPRESS() {
            if (advsuppress == null) {
                advsuppress = new ArrayList<>();
            }
            return this.advsuppress;
        }

        /**
         * Gets the value of the mismaster property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the mismaster property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMISMASTER().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.MISMASTER }
         * 
         * 
         * @return
         *     The value of the mismaster property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.MISMASTER> getMISMASTER() {
            if (mismaster == null) {
                mismaster = new ArrayList<>();
            }
            return this.mismaster;
        }

        /**
         * Gets the value of the commitutils property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the commitutils property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMMITUTILS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverFSResponse.ROLLLOANDET.COMMITUTILS }
         * 
         * 
         * @return
         *     The value of the commitutils property.
         */
        public List<AuthRolloverFSResponse.ROLLLOANDET.COMMITUTILS> getCOMMITUTILS() {
            if (commitutils == null) {
                commitutils = new ArrayList<>();
            }
            return this.commitutils;
        }

        /**
         * Obtiene el valor de la propiedad accountemichg.
         * 
         * @return
         *     possible object is
         *     {@link AuthRolloverFSResponse.ROLLLOANDET.ACCOUNTEMICHG }
         *     
         */
        public AuthRolloverFSResponse.ROLLLOANDET.ACCOUNTEMICHG getACCOUNTEMICHG() {
            return accountemichg;
        }

        /**
         * Define el valor de la propiedad accountemichg.
         * 
         * @param value
         *     allowed object is
         *     {@link AuthRolloverFSResponse.ROLLLOANDET.ACCOUNTEMICHG }
         *     
         */
        public void setACCOUNTEMICHG(AuthRolloverFSResponse.ROLLLOANDET.ACCOUNTEMICHG value) {
            this.accountemichg = value;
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
         *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *         <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="CHARGESCHEDULE" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "sttlmtccy",
            "comptype",
            "maincompflag",
            "splintflag",
            "splintamt",
            "penalbasiscomp",
            "capitalized",
            "drpaymtmode",
            "crpaymtmode",
            "drprdacc",
            "crprdacc",
            "draccbrn",
            "craccbrn",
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
            "instnodr",
            "routingdr",
            "endptdr",
            "clgproddr",
            "sectordr",
            "verifyfunds",
            "fundint",
            "fundroll",
            "compccy",
            "upsourcedr",
            "upsourcercr",
            "giromddr",
            "giroserdr",
            "gironumdr",
            "payeracnodr",
            "payerbkdr",
            "payerbrndr",
            "payeradd1DR",
            "payeradd2DR",
            "payeradd3DR",
            "payeradd4DR",
            "giromdcr",
            "girosercr",
            "gironumcr",
            "payeracnocr",
            "payerbkcr",
            "payerbrncr",
            "payeradd1CR",
            "payeradd2CR",
            "payeradd3CR",
            "payeradd4CR",
            "irrappl",
            "compdesc",
            "effdate",
            "chargeschedule"
        })
        public static class CHARGEDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "STTLMTCCY")
            protected String sttlmtccy;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "MAINCOMPFLAG")
            protected String maincompflag;
            @XmlElement(name = "SPLINTFLAG")
            protected String splintflag;
            @XmlElement(name = "SPLINTAMT")
            protected BigDecimal splintamt;
            @XmlElement(name = "PENALBASISCOMP")
            protected String penalbasiscomp;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "DRPAYMTMODE")
            protected String drpaymtmode;
            @XmlElement(name = "CRPAYMTMODE")
            protected String crpaymtmode;
            @XmlElement(name = "DRPRDACC")
            protected String drprdacc;
            @XmlElement(name = "CRPRDACC")
            protected String crprdacc;
            @XmlElement(name = "DRACCBRN")
            protected String draccbrn;
            @XmlElement(name = "CRACCBRN")
            protected String craccbrn;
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
            @XmlElement(name = "VERIFYFUNDS")
            protected String verifyfunds;
            @XmlElement(name = "FUNDINT")
            protected String fundint;
            @XmlElement(name = "FUNDROLL")
            protected String fundroll;
            @XmlElement(name = "COMPCCY")
            protected String compccy;
            @XmlElement(name = "UPSOURCEDR")
            protected String upsourcedr;
            @XmlElement(name = "UPSOURCERCR")
            protected String upsourcercr;
            @XmlElement(name = "GIROMDDR")
            protected String giromddr;
            @XmlElement(name = "GIROSERDR")
            protected String giroserdr;
            @XmlElement(name = "GIRONUMDR")
            protected String gironumdr;
            @XmlElement(name = "PAYERACNODR")
            protected String payeracnodr;
            @XmlElement(name = "PAYERBKDR")
            protected String payerbkdr;
            @XmlElement(name = "PAYERBRNDR")
            protected String payerbrndr;
            @XmlElement(name = "PAYERADD1DR")
            protected String payeradd1DR;
            @XmlElement(name = "PAYERADD2DR")
            protected String payeradd2DR;
            @XmlElement(name = "PAYERADD3DR")
            protected String payeradd3DR;
            @XmlElement(name = "PAYERADD4DR")
            protected String payeradd4DR;
            @XmlElement(name = "GIROMDCR")
            protected String giromdcr;
            @XmlElement(name = "GIROSERCR")
            protected String girosercr;
            @XmlElement(name = "GIRONUMCR")
            protected String gironumcr;
            @XmlElement(name = "PAYERACNOCR")
            protected String payeracnocr;
            @XmlElement(name = "PAYERBKCR")
            protected String payerbkcr;
            @XmlElement(name = "PAYERBRNCR")
            protected String payerbrncr;
            @XmlElement(name = "PAYERADD1CR")
            protected String payeradd1CR;
            @XmlElement(name = "PAYERADD2CR")
            protected String payeradd2CR;
            @XmlElement(name = "PAYERADD3CR")
            protected String payeradd3CR;
            @XmlElement(name = "PAYERADD4CR")
            protected String payeradd4CR;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "COMPDESC")
            protected String compdesc;
            @XmlElement(name = "EFFDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdate;
            @XmlElement(name = "CHARGESCHEDULE")
            protected List<AuthRolloverFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE> chargeschedule;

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

            /**
             * Gets the value of the chargeschedule property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the chargeschedule property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getCHARGESCHEDULE().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link AuthRolloverFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE }
             * 
             * 
             * @return
             *     The value of the chargeschedule property.
             */
            public List<AuthRolloverFSResponse.ROLLLOANDET.CHARGEDET.CHARGESCHEDULE> getCHARGESCHEDULE() {
                if (chargeschedule == null) {
                    chargeschedule = new ArrayList<>();
                }
                return this.chargeschedule;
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
             *         <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "formulaname",
                "scheduletype",
                "schedulestdate",
                "duedate",
                "gracedays",
                "origamountdue",
                "amtdue",
                "adjamount",
                "amtsett",
                "amountoverdue",
                "accramt",
                "settlementccy",
                "amtlcy",
                "dlyavgamt",
                "emiamt",
                "scheduleflag",
                "iswaive",
                "eventseqno",
                "schedulelinkage",
                "iscap",
                "processno",
                "amtreadjusted",
                "suspamtdue",
                "suspamtsettled",
                "suspamtlcy",
                "suspreadamt",
                "suspreadsettled",
                "lastsuspxrate",
                "readjsettled",
                "lastreadjxrate",
                "adjsettled",
                "schstatus",
                "accountgl",
                "lastpmntvaluedate",
                "retrystartdate",
                "moraint",
                "scheduleno",
                "writeoffamt",
                "amountwaived",
                "irrapplicable",
                "listdays",
                "listavgamt",
                "amortprinc",
                "effdate"
            })
            public static class CHARGESCHEDULE {

                @XmlElement(name = "FORMULA_NAME")
                protected String formulaname;
                @XmlElement(name = "SCHEDULE_TYPE")
                protected String scheduletype;
                @XmlElement(name = "SCHEDULE_ST_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulestdate;
                @XmlElement(name = "DUEDATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedate;
                @XmlElement(name = "GRACEDAYS")
                protected BigDecimal gracedays;
                @XmlElement(name = "ORIG_AMOUNT_DUE")
                protected BigDecimal origamountdue;
                @XmlElement(name = "AMTDUE")
                protected BigDecimal amtdue;
                @XmlElement(name = "ADJ_AMOUNT")
                protected BigDecimal adjamount;
                @XmlElement(name = "AMTSETT")
                protected BigDecimal amtsett;
                @XmlElement(name = "AMOUNT_OVERDUE")
                protected BigDecimal amountoverdue;
                @XmlElement(name = "ACCRAMT")
                protected BigDecimal accramt;
                @XmlElement(name = "SETTLEMENT_CCY")
                protected String settlementccy;
                @XmlElement(name = "AMTLCY")
                protected BigDecimal amtlcy;
                @XmlElement(name = "DLY_AVG_AMT")
                protected BigDecimal dlyavgamt;
                @XmlElement(name = "EMIAMT")
                protected BigDecimal emiamt;
                @XmlElement(name = "SCHEDULE_FLAG")
                protected String scheduleflag;
                @XmlElement(name = "ISWAIVE")
                protected String iswaive;
                @XmlElement(name = "EVENT_SEQ_NO")
                protected BigDecimal eventseqno;
                @XmlElement(name = "SCHEDULE_LINKAGE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulelinkage;
                @XmlElement(name = "ISCAP")
                protected String iscap;
                @XmlElement(name = "PROCESS_NO")
                protected BigDecimal processno;
                @XmlElement(name = "AMTREADJUSTED")
                protected BigDecimal amtreadjusted;
                @XmlElement(name = "SUSP_AMT_DUE")
                protected BigDecimal suspamtdue;
                @XmlElement(name = "SUSP_AMT_SETTLED")
                protected BigDecimal suspamtsettled;
                @XmlElement(name = "SUSP_AMT_LCY")
                protected BigDecimal suspamtlcy;
                @XmlElement(name = "SUSP_READ_AMT")
                protected BigDecimal suspreadamt;
                @XmlElement(name = "SUSP_READ_SETTLED")
                protected BigDecimal suspreadsettled;
                @XmlElement(name = "LAST_SUSP_XRATE")
                protected BigDecimal lastsuspxrate;
                @XmlElement(name = "READJ_SETTLED")
                protected BigDecimal readjsettled;
                @XmlElement(name = "LAST_READJ_XRATE")
                protected BigDecimal lastreadjxrate;
                @XmlElement(name = "ADJ_SETTLED")
                protected BigDecimal adjsettled;
                @XmlElement(name = "SCHSTATUS")
                protected String schstatus;
                @XmlElement(name = "ACCOUNT_GL")
                protected String accountgl;
                @XmlElement(name = "LAST_PMNT_VALUE_DATE")
                protected String lastpmntvaluedate;
                @XmlElement(name = "RETRY_START_DATE")
                protected String retrystartdate;
                @XmlElement(name = "MORA_INT")
                protected String moraint;
                @XmlElement(name = "SCHEDULE_NO")
                protected BigDecimal scheduleno;
                @XmlElement(name = "WRITEOFF_AMT")
                protected BigDecimal writeoffamt;
                @XmlElement(name = "AMOUNT_WAIVED")
                protected BigDecimal amountwaived;
                @XmlElement(name = "IRR_APPLICABLE")
                protected String irrapplicable;
                @XmlElement(name = "LIST_DAYS")
                protected String listdays;
                @XmlElement(name = "LIST_AVG_AMT")
                protected String listavgamt;
                @XmlElement(name = "AMORT_PRINC")
                protected BigDecimal amortprinc;
                @XmlElement(name = "EFFDATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar effdate;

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
                 * Obtiene el valor de la propiedad scheduletype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSCHEDULETYPE() {
                    return scheduletype;
                }

                /**
                 * Define el valor de la propiedad scheduletype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSCHEDULETYPE(String value) {
                    this.scheduletype = value;
                }

                /**
                 * Obtiene el valor de la propiedad schedulestdate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULESTDATE() {
                    return schedulestdate;
                }

                /**
                 * Define el valor de la propiedad schedulestdate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                    this.schedulestdate = value;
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
                 * Obtiene el valor de la propiedad origamountdue.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getORIGAMOUNTDUE() {
                    return origamountdue;
                }

                /**
                 * Define el valor de la propiedad origamountdue.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setORIGAMOUNTDUE(BigDecimal value) {
                    this.origamountdue = value;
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
                 * Obtiene el valor de la propiedad adjamount.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getADJAMOUNT() {
                    return adjamount;
                }

                /**
                 * Define el valor de la propiedad adjamount.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setADJAMOUNT(BigDecimal value) {
                    this.adjamount = value;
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
                 * Obtiene el valor de la propiedad amountoverdue.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTOVERDUE() {
                    return amountoverdue;
                }

                /**
                 * Define el valor de la propiedad amountoverdue.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTOVERDUE(BigDecimal value) {
                    this.amountoverdue = value;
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
                 * Obtiene el valor de la propiedad settlementccy.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSETTLEMENTCCY() {
                    return settlementccy;
                }

                /**
                 * Define el valor de la propiedad settlementccy.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSETTLEMENTCCY(String value) {
                    this.settlementccy = value;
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
                 * Obtiene el valor de la propiedad scheduleflag.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSCHEDULEFLAG() {
                    return scheduleflag;
                }

                /**
                 * Define el valor de la propiedad scheduleflag.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSCHEDULEFLAG(String value) {
                    this.scheduleflag = value;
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
                 * Obtiene el valor de la propiedad schedulelinkage.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULELINKAGE() {
                    return schedulelinkage;
                }

                /**
                 * Define el valor de la propiedad schedulelinkage.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                    this.schedulelinkage = value;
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
                 * Obtiene el valor de la propiedad accountgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCOUNTGL() {
                    return accountgl;
                }

                /**
                 * Define el valor de la propiedad accountgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCOUNTGL(String value) {
                    this.accountgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad lastpmntvaluedate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLASTPMNTVALUEDATE() {
                    return lastpmntvaluedate;
                }

                /**
                 * Define el valor de la propiedad lastpmntvaluedate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLASTPMNTVALUEDATE(String value) {
                    this.lastpmntvaluedate = value;
                }

                /**
                 * Obtiene el valor de la propiedad retrystartdate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRETRYSTARTDATE() {
                    return retrystartdate;
                }

                /**
                 * Define el valor de la propiedad retrystartdate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRETRYSTARTDATE(String value) {
                    this.retrystartdate = value;
                }

                /**
                 * Obtiene el valor de la propiedad moraint.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMORAINT() {
                    return moraint;
                }

                /**
                 * Define el valor de la propiedad moraint.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMORAINT(String value) {
                    this.moraint = value;
                }

                /**
                 * Obtiene el valor de la propiedad scheduleno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSCHEDULENO() {
                    return scheduleno;
                }

                /**
                 * Define el valor de la propiedad scheduleno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSCHEDULENO(BigDecimal value) {
                    this.scheduleno = value;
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
                 * Obtiene el valor de la propiedad amountwaived.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTWAIVED() {
                    return amountwaived;
                }

                /**
                 * Define el valor de la propiedad amountwaived.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTWAIVED(BigDecimal value) {
                    this.amountwaived = value;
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

                /**
                 * Obtiene el valor de la propiedad amortprinc.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMORTPRINC() {
                    return amortprinc;
                }

                /**
                 * Define el valor de la propiedad amortprinc.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMORTPRINC(BigDecimal value) {
                    this.amortprinc = value;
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
         *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "accno",
            "brn",
            "description",
            "esn",
            "checked"
        })
        public static class CHECKLIST {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "DESCRIPTION")
            protected String description;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "CHECKED")
            protected String checked;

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
         *         <element name="COMMIT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMMIT_EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINK_BRN_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINK_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINK_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="LINK_EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINK_EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LINK_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LINK_CCY_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="INCR_DECR_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMMIT_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "commitseqno",
            "commitevent",
            "linkbrncode",
            "linkrefno",
            "linkdate",
            "linkevent",
            "linkeventseqno",
            "linkccy",
            "linkccyamount",
            "commitamount",
            "incrdecrflag",
            "commitbal"
        })
        public static class COMMITUTILS {

            @XmlElement(name = "COMMIT_SEQ_NO")
            protected BigDecimal commitseqno;
            @XmlElement(name = "COMMIT_EVENT")
            protected String commitevent;
            @XmlElement(name = "LINK_BRN_CODE")
            protected String linkbrncode;
            @XmlElement(name = "LINK_REF_NO")
            protected String linkrefno;
            @XmlElement(name = "LINK_DATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar linkdate;
            @XmlElement(name = "LINK_EVENT")
            protected String linkevent;
            @XmlElement(name = "LINK_EVENT_SEQ_NO")
            protected BigDecimal linkeventseqno;
            @XmlElement(name = "LINK_CCY")
            protected String linkccy;
            @XmlElement(name = "LINK_CCY_AMOUNT")
            protected BigDecimal linkccyamount;
            @XmlElement(name = "COMMIT_AMOUNT")
            protected BigDecimal commitamount;
            @XmlElement(name = "INCR_DECR_FLAG")
            protected String incrdecrflag;
            @XmlElement(name = "COMMIT_BAL")
            protected BigDecimal commitbal;

            /**
             * Obtiene el valor de la propiedad commitseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMMITSEQNO() {
                return commitseqno;
            }

            /**
             * Define el valor de la propiedad commitseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMMITSEQNO(BigDecimal value) {
                this.commitseqno = value;
            }

            /**
             * Obtiene el valor de la propiedad commitevent.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMMITEVENT() {
                return commitevent;
            }

            /**
             * Define el valor de la propiedad commitevent.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMMITEVENT(String value) {
                this.commitevent = value;
            }

            /**
             * Obtiene el valor de la propiedad linkbrncode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKBRNCODE() {
                return linkbrncode;
            }

            /**
             * Define el valor de la propiedad linkbrncode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKBRNCODE(String value) {
                this.linkbrncode = value;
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
             * Obtiene el valor de la propiedad linkdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getLINKDATE() {
                return linkdate;
            }

            /**
             * Define el valor de la propiedad linkdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setLINKDATE(XMLGregorianCalendar value) {
                this.linkdate = value;
            }

            /**
             * Obtiene el valor de la propiedad linkevent.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKEVENT() {
                return linkevent;
            }

            /**
             * Define el valor de la propiedad linkevent.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKEVENT(String value) {
                this.linkevent = value;
            }

            /**
             * Obtiene el valor de la propiedad linkeventseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLINKEVENTSEQNO() {
                return linkeventseqno;
            }

            /**
             * Define el valor de la propiedad linkeventseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLINKEVENTSEQNO(BigDecimal value) {
                this.linkeventseqno = value;
            }

            /**
             * Obtiene el valor de la propiedad linkccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLINKCCY() {
                return linkccy;
            }

            /**
             * Define el valor de la propiedad linkccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLINKCCY(String value) {
                this.linkccy = value;
            }

            /**
             * Obtiene el valor de la propiedad linkccyamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLINKCCYAMOUNT() {
                return linkccyamount;
            }

            /**
             * Define el valor de la propiedad linkccyamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLINKCCYAMOUNT(BigDecimal value) {
                this.linkccyamount = value;
            }

            /**
             * Obtiene el valor de la propiedad commitamount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMMITAMOUNT() {
                return commitamount;
            }

            /**
             * Define el valor de la propiedad commitamount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMMITAMOUNT(BigDecimal value) {
                this.commitamount = value;
            }

            /**
             * Obtiene el valor de la propiedad incrdecrflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINCRDECRFLAG() {
                return incrdecrflag;
            }

            /**
             * Define el valor de la propiedad incrdecrflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINCRDECRFLAG(String value) {
                this.incrdecrflag = value;
            }

            /**
             * Obtiene el valor de la propiedad commitbal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCOMMITBAL() {
                return commitbal;
            }

            /**
             * Define el valor de la propiedad commitbal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCOMMITBAL(BigDecimal value) {
                this.commitbal = value;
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
         *         <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *         <element name="INSTNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ROUTINGDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDPTDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CLGPRODDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SECTORDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VERIFYFUNDS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FUNDINT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FUNDROLL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPSOURCEDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UPSOURCERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROMDDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROSERDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIRONUMDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERACNODR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBKDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBRNDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD1DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD2DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD3DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD4DR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROMDCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIROSERCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GIRONUMCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERACNOCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERBRNCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD1CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD2CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD3CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PAYERADD4CR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="IRRAPPL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EFFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
         *                     <complexType>
         *                       <complexContent>
         *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           <sequence>
         *                             <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                             <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                             <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                             <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                           </sequence>
         *                         </restriction>
         *                       </complexContent>
         *                     </complexType>
         *                   </element>
         *                   <element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0">
         *                     <complexType>
         *                       <complexContent>
         *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           <sequence>
         *                             <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                             <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                             <element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
         *         <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
         *                   <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "sttlmtccy",
            "comptype",
            "maincompflag",
            "splintflag",
            "splintamt",
            "penalbasiscomp",
            "capitalized",
            "drpaymtmode",
            "crpaymtmode",
            "drprdacc",
            "crprdacc",
            "waiverflag",
            "draccbrn",
            "craccbrn",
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
            "instnodr",
            "routingdr",
            "endptdr",
            "clgproddr",
            "sectordr",
            "verifyfunds",
            "fundint",
            "fundroll",
            "compccy",
            "upsourcedr",
            "upsourcercr",
            "giromddr",
            "giroserdr",
            "gironumdr",
            "payeracnodr",
            "payerbkdr",
            "payerbrndr",
            "payeradd1DR",
            "payeradd2DR",
            "payeradd3DR",
            "payeradd4DR",
            "giromdcr",
            "girosercr",
            "gironumcr",
            "payeracnocr",
            "payerbkcr",
            "payerbrncr",
            "payeradd1CR",
            "payeradd2CR",
            "payeradd3CR",
            "payeradd4CR",
            "irrappl",
            "compdesc",
            "effdate",
            "compsch",
            "dsbrschedule",
            "schedule"
        })
        public static class COMPDET {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "STTLMTCCY")
            protected String sttlmtccy;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "MAINCOMPFLAG")
            protected String maincompflag;
            @XmlElement(name = "SPLINTFLAG")
            protected String splintflag;
            @XmlElement(name = "SPLINTAMT")
            protected BigDecimal splintamt;
            @XmlElement(name = "PENALBASISCOMP")
            protected String penalbasiscomp;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "DRPAYMTMODE")
            protected String drpaymtmode;
            @XmlElement(name = "CRPAYMTMODE")
            protected String crpaymtmode;
            @XmlElement(name = "DRPRDACC")
            protected String drprdacc;
            @XmlElement(name = "CRPRDACC")
            protected String crprdacc;
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;
            @XmlElement(name = "DRACCBRN")
            protected String draccbrn;
            @XmlElement(name = "CRACCBRN")
            protected String craccbrn;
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
            @XmlElement(name = "VERIFYFUNDS")
            protected String verifyfunds;
            @XmlElement(name = "FUNDINT")
            protected String fundint;
            @XmlElement(name = "FUNDROLL")
            protected String fundroll;
            @XmlElement(name = "COMPCCY")
            protected String compccy;
            @XmlElement(name = "UPSOURCEDR")
            protected String upsourcedr;
            @XmlElement(name = "UPSOURCERCR")
            protected String upsourcercr;
            @XmlElement(name = "GIROMDDR")
            protected String giromddr;
            @XmlElement(name = "GIROSERDR")
            protected String giroserdr;
            @XmlElement(name = "GIRONUMDR")
            protected String gironumdr;
            @XmlElement(name = "PAYERACNODR")
            protected String payeracnodr;
            @XmlElement(name = "PAYERBKDR")
            protected String payerbkdr;
            @XmlElement(name = "PAYERBRNDR")
            protected String payerbrndr;
            @XmlElement(name = "PAYERADD1DR")
            protected String payeradd1DR;
            @XmlElement(name = "PAYERADD2DR")
            protected String payeradd2DR;
            @XmlElement(name = "PAYERADD3DR")
            protected String payeradd3DR;
            @XmlElement(name = "PAYERADD4DR")
            protected String payeradd4DR;
            @XmlElement(name = "GIROMDCR")
            protected String giromdcr;
            @XmlElement(name = "GIROSERCR")
            protected String girosercr;
            @XmlElement(name = "GIRONUMCR")
            protected String gironumcr;
            @XmlElement(name = "PAYERACNOCR")
            protected String payeracnocr;
            @XmlElement(name = "PAYERBKCR")
            protected String payerbkcr;
            @XmlElement(name = "PAYERBRNCR")
            protected String payerbrncr;
            @XmlElement(name = "PAYERADD1CR")
            protected String payeradd1CR;
            @XmlElement(name = "PAYERADD2CR")
            protected String payeradd2CR;
            @XmlElement(name = "PAYERADD3CR")
            protected String payeradd3CR;
            @XmlElement(name = "PAYERADD4CR")
            protected String payeradd4CR;
            @XmlElement(name = "IRRAPPL")
            protected String irrappl;
            @XmlElement(name = "COMPDESC")
            protected String compdesc;
            @XmlElement(name = "EFFDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdate;
            @XmlElement(name = "COMPSCH")
            protected List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH> compsch;
            @XmlElement(name = "DSBRSCHEDULE")
            protected List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE> dsbrschedule;
            @XmlElement(name = "SCHEDULE")
            protected List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.SCHEDULE> schedule;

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
             * {@link AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH }
             * 
             * 
             * @return
             *     The value of the compsch property.
             */
            public List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH> getCOMPSCH() {
                if (compsch == null) {
                    compsch = new ArrayList<>();
                }
                return this.compsch;
            }

            /**
             * Gets the value of the dsbrschedule property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the dsbrschedule property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getDSBRSCHEDULE().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link AuthRolloverFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE }
             * 
             * 
             * @return
             *     The value of the dsbrschedule property.
             */
            public List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.DSBRSCHEDULE> getDSBRSCHEDULE() {
                if (dsbrschedule == null) {
                    dsbrschedule = new ArrayList<>();
                }
                return this.dsbrschedule;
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
             * {@link AuthRolloverFSResponse.ROLLLOANDET.COMPDET.SCHEDULE }
             * 
             * 
             * @return
             *     The value of the schedule property.
             */
            public List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.SCHEDULE> getSCHEDULE() {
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
             *         <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="PAYMENT_MODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="PMNT_PROD_AC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="PAYMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BEN_ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BEN_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BEN_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FIRSTDUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPOUND_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="COMPOUND_MONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="COMPOUND_YEARS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="DUE_DATES_ON" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="DAYS_MTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="DAYS_YEAR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="DSBRSCHEDULE" maxOccurs="unbounded" minOccurs="0">
             *           <complexType>
             *             <complexContent>
             *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 <sequence>
             *                   <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *                   <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *                   <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *                   <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *                 </sequence>
             *               </restriction>
             *             </complexContent>
             *           </complexType>
             *         </element>
             *         <element name="REVNSCHEDULE" maxOccurs="unbounded" minOccurs="0">
             *           <complexType>
             *             <complexContent>
             *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 <sequence>
             *                   <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *                   <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *                   <element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
                "schtype",
                "schflag",
                "formula",
                "schstdt",
                "noofsch",
                "freq",
                "unit",
                "enddt",
                "amount",
                "paymentmode",
                "pmntprodac",
                "paymentdetails",
                "benaccount",
                "benbank",
                "benname",
                "capitalized",
                "firstdue",
                "waiverflag",
                "compounddays",
                "compoundmonths",
                "compoundyears",
                "emiamt",
                "duedateson",
                "daysmth",
                "daysyear",
                "dsbrschedule",
                "revnschedule"
            })
            public static class COMPSCH {

                @XmlElement(name = "SCHTYPE")
                protected String schtype;
                @XmlElement(name = "SCHFLAG")
                protected String schflag;
                @XmlElement(name = "FORMULA")
                protected String formula;
                @XmlElement(name = "SCHSTDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schstdt;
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
                @XmlElement(name = "PAYMENT_MODE")
                protected String paymentmode;
                @XmlElement(name = "PMNT_PROD_AC")
                protected String pmntprodac;
                @XmlElement(name = "PAYMENT_DETAILS")
                protected String paymentdetails;
                @XmlElement(name = "BEN_ACCOUNT")
                protected String benaccount;
                @XmlElement(name = "BEN_BANK")
                protected String benbank;
                @XmlElement(name = "BEN_NAME")
                protected String benname;
                @XmlElement(name = "CAPITALIZED")
                protected String capitalized;
                @XmlElement(name = "FIRSTDUE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar firstdue;
                @XmlElement(name = "WAIVERFLAG")
                protected String waiverflag;
                @XmlElement(name = "COMPOUND_DAYS")
                protected BigDecimal compounddays;
                @XmlElement(name = "COMPOUND_MONTHS")
                protected BigDecimal compoundmonths;
                @XmlElement(name = "COMPOUND_YEARS")
                protected BigDecimal compoundyears;
                @XmlElement(name = "EMIAMT")
                protected BigDecimal emiamt;
                @XmlElement(name = "DUE_DATES_ON")
                protected BigDecimal duedateson;
                @XmlElement(name = "DAYS_MTH")
                protected BigDecimal daysmth;
                @XmlElement(name = "DAYS_YEAR")
                protected BigDecimal daysyear;
                @XmlElement(name = "DSBRSCHEDULE")
                protected List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE> dsbrschedule;
                @XmlElement(name = "REVNSCHEDULE")
                protected List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE> revnschedule;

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
                 * Obtiene el valor de la propiedad paymentmode.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPAYMENTMODE() {
                    return paymentmode;
                }

                /**
                 * Define el valor de la propiedad paymentmode.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPAYMENTMODE(String value) {
                    this.paymentmode = value;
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
                 * Obtiene el valor de la propiedad paymentdetails.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getPAYMENTDETAILS() {
                    return paymentdetails;
                }

                /**
                 * Define el valor de la propiedad paymentdetails.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setPAYMENTDETAILS(String value) {
                    this.paymentdetails = value;
                }

                /**
                 * Obtiene el valor de la propiedad benaccount.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBENACCOUNT() {
                    return benaccount;
                }

                /**
                 * Define el valor de la propiedad benaccount.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBENACCOUNT(String value) {
                    this.benaccount = value;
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
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getDAYSMTH() {
                    return daysmth;
                }

                /**
                 * Define el valor de la propiedad daysmth.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setDAYSMTH(BigDecimal value) {
                    this.daysmth = value;
                }

                /**
                 * Obtiene el valor de la propiedad daysyear.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getDAYSYEAR() {
                    return daysyear;
                }

                /**
                 * Define el valor de la propiedad daysyear.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setDAYSYEAR(BigDecimal value) {
                    this.daysyear = value;
                }

                /**
                 * Gets the value of the dsbrschedule property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the Jakarta XML Binding object.
                 * This is why there is not a {@code set} method for the dsbrschedule property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getDSBRSCHEDULE().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE }
                 * 
                 * 
                 * @return
                 *     The value of the dsbrschedule property.
                 */
                public List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH.DSBRSCHEDULE> getDSBRSCHEDULE() {
                    if (dsbrschedule == null) {
                        dsbrschedule = new ArrayList<>();
                    }
                    return this.dsbrschedule;
                }

                /**
                 * Gets the value of the revnschedule property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the Jakarta XML Binding object.
                 * This is why there is not a {@code set} method for the revnschedule property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getREVNSCHEDULE().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE }
                 * 
                 * 
                 * @return
                 *     The value of the revnschedule property.
                 */
                public List<AuthRolloverFSResponse.ROLLLOANDET.COMPDET.COMPSCH.REVNSCHEDULE> getREVNSCHEDULE() {
                    if (revnschedule == null) {
                        revnschedule = new ArrayList<>();
                    }
                    return this.revnschedule;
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
                 *         <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
                 *         <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
                 *         <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
                 *         <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
                    "schedulestdate",
                    "scheduleduedate",
                    "amounttodisbr",
                    "schedulelinkage"
                })
                public static class DSBRSCHEDULE {

                    @XmlElement(name = "SCHEDULE_ST_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulestdate;
                    @XmlElement(name = "SCHEDULE_DUE_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar scheduleduedate;
                    @XmlElement(name = "AMOUNT_TO_DISBR")
                    protected BigDecimal amounttodisbr;
                    @XmlElement(name = "SCHEDULE_LINKAGE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulelinkage;

                    /**
                     * Obtiene el valor de la propiedad schedulestdate.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULESTDATE() {
                        return schedulestdate;
                    }

                    /**
                     * Define el valor de la propiedad schedulestdate.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                        this.schedulestdate = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad scheduleduedate.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                        return scheduleduedate;
                    }

                    /**
                     * Define el valor de la propiedad scheduleduedate.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                        this.scheduleduedate = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad amounttodisbr.
                     * 
                     * @return
                     *     possible object is
                     *     {@link BigDecimal }
                     *     
                     */
                    public BigDecimal getAMOUNTTODISBR() {
                        return amounttodisbr;
                    }

                    /**
                     * Define el valor de la propiedad amounttodisbr.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link BigDecimal }
                     *     
                     */
                    public void setAMOUNTTODISBR(BigDecimal value) {
                        this.amounttodisbr = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad schedulelinkage.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULELINKAGE() {
                        return schedulelinkage;
                    }

                    /**
                     * Define el valor de la propiedad schedulelinkage.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                        this.schedulelinkage = value;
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
                 *         <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
                 *         <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
                 *         <element name="APPLIED_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
                    "schedulestdate",
                    "scheduleduedate",
                    "appliedflag",
                    "schedulelinkage"
                })
                public static class REVNSCHEDULE {

                    @XmlElement(name = "SCHEDULE_ST_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulestdate;
                    @XmlElement(name = "SCHEDULE_DUE_DATE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar scheduleduedate;
                    @XmlElement(name = "APPLIED_FLAG")
                    protected String appliedflag;
                    @XmlElement(name = "SCHEDULE_LINKAGE")
                    @XmlSchemaType(name = "date")
                    protected XMLGregorianCalendar schedulelinkage;

                    /**
                     * Obtiene el valor de la propiedad schedulestdate.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULESTDATE() {
                        return schedulestdate;
                    }

                    /**
                     * Define el valor de la propiedad schedulestdate.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                        this.schedulestdate = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad scheduleduedate.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                        return scheduleduedate;
                    }

                    /**
                     * Define el valor de la propiedad scheduleduedate.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                        this.scheduleduedate = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad appliedflag.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getAPPLIEDFLAG() {
                        return appliedflag;
                    }

                    /**
                     * Define el valor de la propiedad appliedflag.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setAPPLIEDFLAG(String value) {
                        this.appliedflag = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad schedulelinkage.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSCHEDULELINKAGE() {
                        return schedulelinkage;
                    }

                    /**
                     * Define el valor de la propiedad schedulelinkage.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                        this.schedulelinkage = value;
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
             *         <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="SCHEDULE_DUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="AMOUNT_TO_DISBR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
                "schedulestdate",
                "scheduleduedate",
                "amounttodisbr",
                "schedulelinkage"
            })
            public static class DSBRSCHEDULE {

                @XmlElement(name = "SCHEDULE_ST_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulestdate;
                @XmlElement(name = "SCHEDULE_DUE_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar scheduleduedate;
                @XmlElement(name = "AMOUNT_TO_DISBR")
                protected BigDecimal amounttodisbr;
                @XmlElement(name = "SCHEDULE_LINKAGE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulelinkage;

                /**
                 * Obtiene el valor de la propiedad schedulestdate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULESTDATE() {
                    return schedulestdate;
                }

                /**
                 * Define el valor de la propiedad schedulestdate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                    this.schedulestdate = value;
                }

                /**
                 * Obtiene el valor de la propiedad scheduleduedate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULEDUEDATE() {
                    return scheduleduedate;
                }

                /**
                 * Define el valor de la propiedad scheduleduedate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULEDUEDATE(XMLGregorianCalendar value) {
                    this.scheduleduedate = value;
                }

                /**
                 * Obtiene el valor de la propiedad amounttodisbr.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTTODISBR() {
                    return amounttodisbr;
                }

                /**
                 * Define el valor de la propiedad amounttodisbr.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTTODISBR(BigDecimal value) {
                    this.amounttodisbr = value;
                }

                /**
                 * Obtiene el valor de la propiedad schedulelinkage.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULELINKAGE() {
                    return schedulelinkage;
                }

                /**
                 * Define el valor de la propiedad schedulelinkage.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                    this.schedulelinkage = value;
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
             *         <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHEDULE_ST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ORIG_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ADJ_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMOUNT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SETTLEMENT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="DLY_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHEDULE_LINKAGE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="PROCESS_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_AMT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_AMT_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_READ_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SUSP_READ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="LAST_SUSP_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="READJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="LAST_READJ_XRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="ADJ_SETTLED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACCOUNT_GL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LAST_PMNT_VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RETRY_START_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MORA_INT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="SCHEDULE_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="WRITEOFF_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="AMOUNT_WAIVED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="IRR_APPLICABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LIST_DAYS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="LIST_AVG_AMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMORT_PRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "formulaname",
                "scheduletype",
                "schedulestdate",
                "duedate",
                "gracedays",
                "origamountdue",
                "amtdue",
                "adjamount",
                "amtsett",
                "amountoverdue",
                "accramt",
                "settlementccy",
                "amtlcy",
                "dlyavgamt",
                "emiamt",
                "scheduleflag",
                "iswaive",
                "eventseqno",
                "schedulelinkage",
                "iscap",
                "processno",
                "amtreadjusted",
                "suspamtdue",
                "suspamtsettled",
                "suspamtlcy",
                "suspreadamt",
                "suspreadsettled",
                "lastsuspxrate",
                "readjsettled",
                "lastreadjxrate",
                "adjsettled",
                "schstatus",
                "accountgl",
                "lastpmntvaluedate",
                "retrystartdate",
                "moraint",
                "scheduleno",
                "writeoffamt",
                "amountwaived",
                "irrapplicable",
                "listdays",
                "listavgamt",
                "amortprinc"
            })
            public static class SCHEDULE {

                @XmlElement(name = "FORMULA_NAME")
                protected String formulaname;
                @XmlElement(name = "SCHEDULE_TYPE")
                protected String scheduletype;
                @XmlElement(name = "SCHEDULE_ST_DATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulestdate;
                @XmlElement(name = "DUEDATE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar duedate;
                @XmlElement(name = "GRACEDAYS")
                protected BigDecimal gracedays;
                @XmlElement(name = "ORIG_AMOUNT_DUE")
                protected BigDecimal origamountdue;
                @XmlElement(name = "AMTDUE")
                protected BigDecimal amtdue;
                @XmlElement(name = "ADJ_AMOUNT")
                protected BigDecimal adjamount;
                @XmlElement(name = "AMTSETT")
                protected BigDecimal amtsett;
                @XmlElement(name = "AMOUNT_OVERDUE")
                protected BigDecimal amountoverdue;
                @XmlElement(name = "ACCRAMT")
                protected BigDecimal accramt;
                @XmlElement(name = "SETTLEMENT_CCY")
                protected String settlementccy;
                @XmlElement(name = "AMTLCY")
                protected BigDecimal amtlcy;
                @XmlElement(name = "DLY_AVG_AMT")
                protected BigDecimal dlyavgamt;
                @XmlElement(name = "EMIAMT")
                protected BigDecimal emiamt;
                @XmlElement(name = "SCHEDULE_FLAG")
                protected String scheduleflag;
                @XmlElement(name = "ISWAIVE")
                protected String iswaive;
                @XmlElement(name = "EVENT_SEQ_NO")
                protected BigDecimal eventseqno;
                @XmlElement(name = "SCHEDULE_LINKAGE")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar schedulelinkage;
                @XmlElement(name = "ISCAP")
                protected String iscap;
                @XmlElement(name = "PROCESS_NO")
                protected BigDecimal processno;
                @XmlElement(name = "AMTREADJUSTED")
                protected BigDecimal amtreadjusted;
                @XmlElement(name = "SUSP_AMT_DUE")
                protected BigDecimal suspamtdue;
                @XmlElement(name = "SUSP_AMT_SETTLED")
                protected BigDecimal suspamtsettled;
                @XmlElement(name = "SUSP_AMT_LCY")
                protected BigDecimal suspamtlcy;
                @XmlElement(name = "SUSP_READ_AMT")
                protected BigDecimal suspreadamt;
                @XmlElement(name = "SUSP_READ_SETTLED")
                protected BigDecimal suspreadsettled;
                @XmlElement(name = "LAST_SUSP_XRATE")
                protected BigDecimal lastsuspxrate;
                @XmlElement(name = "READJ_SETTLED")
                protected BigDecimal readjsettled;
                @XmlElement(name = "LAST_READJ_XRATE")
                protected BigDecimal lastreadjxrate;
                @XmlElement(name = "ADJ_SETTLED")
                protected BigDecimal adjsettled;
                @XmlElement(name = "SCHSTATUS")
                protected String schstatus;
                @XmlElement(name = "ACCOUNT_GL")
                protected String accountgl;
                @XmlElement(name = "LAST_PMNT_VALUE_DATE")
                protected String lastpmntvaluedate;
                @XmlElement(name = "RETRY_START_DATE")
                protected String retrystartdate;
                @XmlElement(name = "MORA_INT")
                protected String moraint;
                @XmlElement(name = "SCHEDULE_NO")
                protected BigDecimal scheduleno;
                @XmlElement(name = "WRITEOFF_AMT")
                protected BigDecimal writeoffamt;
                @XmlElement(name = "AMOUNT_WAIVED")
                protected BigDecimal amountwaived;
                @XmlElement(name = "IRR_APPLICABLE")
                protected String irrapplicable;
                @XmlElement(name = "LIST_DAYS")
                protected String listdays;
                @XmlElement(name = "LIST_AVG_AMT")
                protected String listavgamt;
                @XmlElement(name = "AMORT_PRINC")
                protected BigDecimal amortprinc;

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
                 * Obtiene el valor de la propiedad scheduletype.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSCHEDULETYPE() {
                    return scheduletype;
                }

                /**
                 * Define el valor de la propiedad scheduletype.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSCHEDULETYPE(String value) {
                    this.scheduletype = value;
                }

                /**
                 * Obtiene el valor de la propiedad schedulestdate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULESTDATE() {
                    return schedulestdate;
                }

                /**
                 * Define el valor de la propiedad schedulestdate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULESTDATE(XMLGregorianCalendar value) {
                    this.schedulestdate = value;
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
                 * Obtiene el valor de la propiedad origamountdue.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getORIGAMOUNTDUE() {
                    return origamountdue;
                }

                /**
                 * Define el valor de la propiedad origamountdue.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setORIGAMOUNTDUE(BigDecimal value) {
                    this.origamountdue = value;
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
                 * Obtiene el valor de la propiedad adjamount.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getADJAMOUNT() {
                    return adjamount;
                }

                /**
                 * Define el valor de la propiedad adjamount.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setADJAMOUNT(BigDecimal value) {
                    this.adjamount = value;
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
                 * Obtiene el valor de la propiedad amountoverdue.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTOVERDUE() {
                    return amountoverdue;
                }

                /**
                 * Define el valor de la propiedad amountoverdue.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTOVERDUE(BigDecimal value) {
                    this.amountoverdue = value;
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
                 * Obtiene el valor de la propiedad settlementccy.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSETTLEMENTCCY() {
                    return settlementccy;
                }

                /**
                 * Define el valor de la propiedad settlementccy.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSETTLEMENTCCY(String value) {
                    this.settlementccy = value;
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
                 * Obtiene el valor de la propiedad scheduleflag.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSCHEDULEFLAG() {
                    return scheduleflag;
                }

                /**
                 * Define el valor de la propiedad scheduleflag.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSCHEDULEFLAG(String value) {
                    this.scheduleflag = value;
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
                 * Obtiene el valor de la propiedad schedulelinkage.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getSCHEDULELINKAGE() {
                    return schedulelinkage;
                }

                /**
                 * Define el valor de la propiedad schedulelinkage.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setSCHEDULELINKAGE(XMLGregorianCalendar value) {
                    this.schedulelinkage = value;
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
                 * Obtiene el valor de la propiedad accountgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getACCOUNTGL() {
                    return accountgl;
                }

                /**
                 * Define el valor de la propiedad accountgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setACCOUNTGL(String value) {
                    this.accountgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad lastpmntvaluedate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLASTPMNTVALUEDATE() {
                    return lastpmntvaluedate;
                }

                /**
                 * Define el valor de la propiedad lastpmntvaluedate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLASTPMNTVALUEDATE(String value) {
                    this.lastpmntvaluedate = value;
                }

                /**
                 * Obtiene el valor de la propiedad retrystartdate.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getRETRYSTARTDATE() {
                    return retrystartdate;
                }

                /**
                 * Define el valor de la propiedad retrystartdate.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setRETRYSTARTDATE(String value) {
                    this.retrystartdate = value;
                }

                /**
                 * Obtiene el valor de la propiedad moraint.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getMORAINT() {
                    return moraint;
                }

                /**
                 * Define el valor de la propiedad moraint.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setMORAINT(String value) {
                    this.moraint = value;
                }

                /**
                 * Obtiene el valor de la propiedad scheduleno.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getSCHEDULENO() {
                    return scheduleno;
                }

                /**
                 * Define el valor de la propiedad scheduleno.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setSCHEDULENO(BigDecimal value) {
                    this.scheduleno = value;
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
                 * Obtiene el valor de la propiedad amountwaived.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMOUNTWAIVED() {
                    return amountwaived;
                }

                /**
                 * Define el valor de la propiedad amountwaived.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMOUNTWAIVED(BigDecimal value) {
                    this.amountwaived = value;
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

                /**
                 * Obtiene el valor de la propiedad amortprinc.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigDecimal }
                 *     
                 */
                public BigDecimal getAMORTPRINC() {
                    return amortprinc;
                }

                /**
                 * Define el valor de la propiedad amortprinc.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigDecimal }
                 *     
                 */
                public void setAMORTPRINC(BigDecimal value) {
                    this.amortprinc = value;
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
         *         <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FORMAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GENERATION_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "eventcode",
            "eventseqno",
            "msgtype",
            "dcn",
            "suppress",
            "priority",
            "format",
            "generationtime"
        })
        public static class EVENTADVICES {

            @XmlElement(name = "EVENT_CODE")
            protected String eventcode;
            @XmlElement(name = "EVENT_SEQ_NO")
            protected BigDecimal eventseqno;
            @XmlElement(name = "MSG_TYPE")
            protected String msgtype;
            @XmlElement(name = "DCN")
            protected String dcn;
            @XmlElement(name = "SUPPRESS")
            protected String suppress;
            @XmlElement(name = "PRIORITY")
            protected String priority;
            @XmlElement(name = "FORMAT")
            protected String format;
            @XmlElement(name = "GENERATION_TIME")
            protected String generationtime;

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
             * Obtiene el valor de la propiedad dcn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDCN() {
                return dcn;
            }

            /**
             * Define el valor de la propiedad dcn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDCN(String value) {
                this.dcn = value;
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
             *     {@link String }
             *     
             */
            public String getPRIORITY() {
                return priority;
            }

            /**
             * Define el valor de la propiedad priority.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRIORITY(String value) {
                this.priority = value;
            }

            /**
             * Obtiene el valor de la propiedad format.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMAT() {
                return format;
            }

            /**
             * Define el valor de la propiedad format.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMAT(String value) {
                this.format = value;
            }

            /**
             * Obtiene el valor de la propiedad generationtime.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGENERATIONTIME() {
                return generationtime;
            }

            /**
             * Define el valor de la propiedad generationtime.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGENERATIONTIME(String value) {
                this.generationtime = value;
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
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "accno",
            "brn",
            "period"
        })
        public static class HOLIDAYPRD {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "PERIOD")
            protected String period;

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
         *         <element name="AMT_BLOCK_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "amtblockno",
            "secportion",
            "custid"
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
            @XmlElement(name = "AMT_BLOCK_NO")
            protected BigDecimal amtblockno;
            @XmlElement(name = "SECPORTION")
            protected BigDecimal secportion;
            @XmlElement(name = "CUSTID")
            protected String custid;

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
             * Obtiene el valor de la propiedad amtblockno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTBLOCKNO() {
                return amtblockno;
            }

            /**
             * Define el valor de la propiedad amtblockno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTBLOCKNO(BigDecimal value) {
                this.amtblockno = value;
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
         *         <element name="MISDETAILS" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
         *                   <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *                   <element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
         *                   <element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "misdetails"
        })
        public static class MISMASTER {

            @XmlElement(name = "MISDETAILS")
            protected List<AuthRolloverFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS> misdetails;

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
             * {@link AuthRolloverFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS }
             * 
             * 
             * @return
             *     The value of the misdetails property.
             */
            public List<AuthRolloverFSResponse.ROLLLOANDET.MISMASTER.MISDETAILS> getMISDETAILS() {
                if (misdetails == null) {
                    misdetails = new ArrayList<>();
                }
                return this.misdetails;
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
             *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RELREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MISHD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REFRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="REFRTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REFXRT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="CALCMETH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REFRTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REFRTSPRD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
             *         <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
             *         <element name="LINKGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="PROCFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
             *         <element name="FUNDMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="FUNDMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="COMPMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS1LBL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS2LBL2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS3LBL3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS4LBL4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS5LBL5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS6LBL6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS7LBL7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS8LBL8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS9LBL9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TXNMIS10LBL10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "branch",
                "custno",
                "misgrp",
                "relref",
                "relacc",
                "mishd",
                "poolcd",
                "refrt",
                "refrttype",
                "refxrt",
                "calcmeth",
                "misgrptxn",
                "refrtcd",
                "refrtsprd",
                "fundmis1",
                "fundmis2",
                "fundmis3",
                "fundmis4",
                "fundmis5",
                "fundmis6",
                "fundmis7",
                "fundmis8",
                "fundmis9",
                "fundmis10",
                "misgrpcomp",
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
                "linkgrp",
                "ccy",
                "rtflag",
                "procflg",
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
                "fundmis1LBL1",
                "fundmis2LBL2",
                "fundmis3LBL3",
                "fundmis4LBL4",
                "fundmis5LBL5",
                "fundmis6LBL6",
                "fundmis7LBL7",
                "fundmis8LBL8",
                "fundmis9LBL9",
                "fundmis10LBL10",
                "compmis1LBL1",
                "compmis2LBL2",
                "compmis3LBL3",
                "compmis4LBL4",
                "compmis5LBL5",
                "compmis6LBL6",
                "compmis7LBL7",
                "compmis8LBL8",
                "compmis9LBL9",
                "compmis10LBL10",
                "txnmis1LBL1",
                "txnmis2LBL2",
                "txnmis3LBL3",
                "txnmis4LBL4",
                "txnmis5LBL5",
                "txnmis6LBL6",
                "txnmis7LBL7",
                "txnmis8LBL8",
                "txnmis9LBL9",
                "txnmis10LBL10"
            })
            public static class MISDETAILS {

                @XmlElement(name = "BRANCH")
                protected String branch;
                @XmlElement(name = "CUSTNO")
                protected String custno;
                @XmlElement(name = "MISGRP")
                protected String misgrp;
                @XmlElement(name = "RELREF")
                protected String relref;
                @XmlElement(name = "RELACC")
                protected String relacc;
                @XmlElement(name = "MISHD")
                protected String mishd;
                @XmlElement(name = "POOLCD")
                protected String poolcd;
                @XmlElement(name = "REFRT")
                protected BigDecimal refrt;
                @XmlElement(name = "REFRTTYPE")
                protected String refrttype;
                @XmlElement(name = "REFXRT")
                protected String refxrt;
                @XmlElement(name = "CALCMETH")
                protected String calcmeth;
                @XmlElement(name = "MISGRPTXN")
                protected String misgrptxn;
                @XmlElement(name = "REFRTCD")
                protected String refrtcd;
                @XmlElement(name = "REFRTSPRD")
                protected BigDecimal refrtsprd;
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
                @XmlElement(name = "MISGRPCOMP")
                protected String misgrpcomp;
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
                @XmlElement(name = "LINKGRP")
                protected String linkgrp;
                @XmlElement(name = "CCY")
                protected String ccy;
                @XmlElement(name = "RTFLAG")
                protected String rtflag;
                @XmlElement(name = "PROCFLG")
                protected String procflg;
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
                @XmlElement(name = "FUNDMIS1LBL1")
                protected String fundmis1LBL1;
                @XmlElement(name = "FUNDMIS2LBL2")
                protected String fundmis2LBL2;
                @XmlElement(name = "FUNDMIS3LBL3")
                protected String fundmis3LBL3;
                @XmlElement(name = "FUNDMIS4LBL4")
                protected String fundmis4LBL4;
                @XmlElement(name = "FUNDMIS5LBL5")
                protected String fundmis5LBL5;
                @XmlElement(name = "FUNDMIS6LBL6")
                protected String fundmis6LBL6;
                @XmlElement(name = "FUNDMIS7LBL7")
                protected String fundmis7LBL7;
                @XmlElement(name = "FUNDMIS8LBL8")
                protected String fundmis8LBL8;
                @XmlElement(name = "FUNDMIS9LBL9")
                protected String fundmis9LBL9;
                @XmlElement(name = "FUNDMIS10LBL10")
                protected String fundmis10LBL10;
                @XmlElement(name = "COMPMIS1LBL1")
                protected String compmis1LBL1;
                @XmlElement(name = "COMPMIS2LBL2")
                protected String compmis2LBL2;
                @XmlElement(name = "COMPMIS3LBL3")
                protected String compmis3LBL3;
                @XmlElement(name = "COMPMIS4LBL4")
                protected String compmis4LBL4;
                @XmlElement(name = "COMPMIS5LBL5")
                protected String compmis5LBL5;
                @XmlElement(name = "COMPMIS6LBL6")
                protected String compmis6LBL6;
                @XmlElement(name = "COMPMIS7LBL7")
                protected String compmis7LBL7;
                @XmlElement(name = "COMPMIS8LBL8")
                protected String compmis8LBL8;
                @XmlElement(name = "COMPMIS9LBL9")
                protected String compmis9LBL9;
                @XmlElement(name = "COMPMIS10LBL10")
                protected String compmis10LBL10;
                @XmlElement(name = "TXNMIS1LBL1")
                protected String txnmis1LBL1;
                @XmlElement(name = "TXNMIS2LBL2")
                protected String txnmis2LBL2;
                @XmlElement(name = "TXNMIS3LBL3")
                protected String txnmis3LBL3;
                @XmlElement(name = "TXNMIS4LBL4")
                protected String txnmis4LBL4;
                @XmlElement(name = "TXNMIS5LBL5")
                protected String txnmis5LBL5;
                @XmlElement(name = "TXNMIS6LBL6")
                protected String txnmis6LBL6;
                @XmlElement(name = "TXNMIS7LBL7")
                protected String txnmis7LBL7;
                @XmlElement(name = "TXNMIS8LBL8")
                protected String txnmis8LBL8;
                @XmlElement(name = "TXNMIS9LBL9")
                protected String txnmis9LBL9;
                @XmlElement(name = "TXNMIS10LBL10")
                protected String txnmis10LBL10;

                /**
                 * Obtiene el valor de la propiedad branch.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBRANCH() {
                    return branch;
                }

                /**
                 * Define el valor de la propiedad branch.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBRANCH(String value) {
                    this.branch = value;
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
                 * Obtiene el valor de la propiedad refxrt.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREFXRT() {
                    return refxrt;
                }

                /**
                 * Define el valor de la propiedad refxrt.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREFXRT(String value) {
                    this.refxrt = value;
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
                 * Obtiene el valor de la propiedad linkgrp.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLINKGRP() {
                    return linkgrp;
                }

                /**
                 * Define el valor de la propiedad linkgrp.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLINKGRP(String value) {
                    this.linkgrp = value;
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
                 * Obtiene el valor de la propiedad fundmis1LBL1.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS1LBL1() {
                    return fundmis1LBL1;
                }

                /**
                 * Define el valor de la propiedad fundmis1LBL1.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS1LBL1(String value) {
                    this.fundmis1LBL1 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis2LBL2.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS2LBL2() {
                    return fundmis2LBL2;
                }

                /**
                 * Define el valor de la propiedad fundmis2LBL2.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS2LBL2(String value) {
                    this.fundmis2LBL2 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis3LBL3.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS3LBL3() {
                    return fundmis3LBL3;
                }

                /**
                 * Define el valor de la propiedad fundmis3LBL3.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS3LBL3(String value) {
                    this.fundmis3LBL3 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis4LBL4.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS4LBL4() {
                    return fundmis4LBL4;
                }

                /**
                 * Define el valor de la propiedad fundmis4LBL4.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS4LBL4(String value) {
                    this.fundmis4LBL4 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis5LBL5.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS5LBL5() {
                    return fundmis5LBL5;
                }

                /**
                 * Define el valor de la propiedad fundmis5LBL5.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS5LBL5(String value) {
                    this.fundmis5LBL5 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis6LBL6.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS6LBL6() {
                    return fundmis6LBL6;
                }

                /**
                 * Define el valor de la propiedad fundmis6LBL6.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS6LBL6(String value) {
                    this.fundmis6LBL6 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis7LBL7.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS7LBL7() {
                    return fundmis7LBL7;
                }

                /**
                 * Define el valor de la propiedad fundmis7LBL7.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS7LBL7(String value) {
                    this.fundmis7LBL7 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis8LBL8.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS8LBL8() {
                    return fundmis8LBL8;
                }

                /**
                 * Define el valor de la propiedad fundmis8LBL8.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS8LBL8(String value) {
                    this.fundmis8LBL8 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis9LBL9.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS9LBL9() {
                    return fundmis9LBL9;
                }

                /**
                 * Define el valor de la propiedad fundmis9LBL9.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS9LBL9(String value) {
                    this.fundmis9LBL9 = value;
                }

                /**
                 * Obtiene el valor de la propiedad fundmis10LBL10.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getFUNDMIS10LBL10() {
                    return fundmis10LBL10;
                }

                /**
                 * Define el valor de la propiedad fundmis10LBL10.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setFUNDMIS10LBL10(String value) {
                    this.fundmis10LBL10 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis1LBL1.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS1LBL1() {
                    return compmis1LBL1;
                }

                /**
                 * Define el valor de la propiedad compmis1LBL1.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS1LBL1(String value) {
                    this.compmis1LBL1 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis2LBL2.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS2LBL2() {
                    return compmis2LBL2;
                }

                /**
                 * Define el valor de la propiedad compmis2LBL2.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS2LBL2(String value) {
                    this.compmis2LBL2 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis3LBL3.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS3LBL3() {
                    return compmis3LBL3;
                }

                /**
                 * Define el valor de la propiedad compmis3LBL3.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS3LBL3(String value) {
                    this.compmis3LBL3 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis4LBL4.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS4LBL4() {
                    return compmis4LBL4;
                }

                /**
                 * Define el valor de la propiedad compmis4LBL4.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS4LBL4(String value) {
                    this.compmis4LBL4 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis5LBL5.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS5LBL5() {
                    return compmis5LBL5;
                }

                /**
                 * Define el valor de la propiedad compmis5LBL5.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS5LBL5(String value) {
                    this.compmis5LBL5 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis6LBL6.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS6LBL6() {
                    return compmis6LBL6;
                }

                /**
                 * Define el valor de la propiedad compmis6LBL6.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS6LBL6(String value) {
                    this.compmis6LBL6 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis7LBL7.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS7LBL7() {
                    return compmis7LBL7;
                }

                /**
                 * Define el valor de la propiedad compmis7LBL7.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS7LBL7(String value) {
                    this.compmis7LBL7 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis8LBL8.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS8LBL8() {
                    return compmis8LBL8;
                }

                /**
                 * Define el valor de la propiedad compmis8LBL8.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS8LBL8(String value) {
                    this.compmis8LBL8 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis9LBL9.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS9LBL9() {
                    return compmis9LBL9;
                }

                /**
                 * Define el valor de la propiedad compmis9LBL9.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS9LBL9(String value) {
                    this.compmis9LBL9 = value;
                }

                /**
                 * Obtiene el valor de la propiedad compmis10LBL10.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getCOMPMIS10LBL10() {
                    return compmis10LBL10;
                }

                /**
                 * Define el valor de la propiedad compmis10LBL10.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setCOMPMIS10LBL10(String value) {
                    this.compmis10LBL10 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis1LBL1.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS1LBL1() {
                    return txnmis1LBL1;
                }

                /**
                 * Define el valor de la propiedad txnmis1LBL1.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS1LBL1(String value) {
                    this.txnmis1LBL1 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis2LBL2.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS2LBL2() {
                    return txnmis2LBL2;
                }

                /**
                 * Define el valor de la propiedad txnmis2LBL2.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS2LBL2(String value) {
                    this.txnmis2LBL2 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis3LBL3.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS3LBL3() {
                    return txnmis3LBL3;
                }

                /**
                 * Define el valor de la propiedad txnmis3LBL3.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS3LBL3(String value) {
                    this.txnmis3LBL3 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis4LBL4.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS4LBL4() {
                    return txnmis4LBL4;
                }

                /**
                 * Define el valor de la propiedad txnmis4LBL4.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS4LBL4(String value) {
                    this.txnmis4LBL4 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis5LBL5.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS5LBL5() {
                    return txnmis5LBL5;
                }

                /**
                 * Define el valor de la propiedad txnmis5LBL5.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS5LBL5(String value) {
                    this.txnmis5LBL5 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis6LBL6.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS6LBL6() {
                    return txnmis6LBL6;
                }

                /**
                 * Define el valor de la propiedad txnmis6LBL6.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS6LBL6(String value) {
                    this.txnmis6LBL6 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis7LBL7.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS7LBL7() {
                    return txnmis7LBL7;
                }

                /**
                 * Define el valor de la propiedad txnmis7LBL7.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS7LBL7(String value) {
                    this.txnmis7LBL7 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis8LBL8.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS8LBL8() {
                    return txnmis8LBL8;
                }

                /**
                 * Define el valor de la propiedad txnmis8LBL8.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS8LBL8(String value) {
                    this.txnmis8LBL8 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis9LBL9.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS9LBL9() {
                    return txnmis9LBL9;
                }

                /**
                 * Define el valor de la propiedad txnmis9LBL9.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS9LBL9(String value) {
                    this.txnmis9LBL9 = value;
                }

                /**
                 * Obtiene el valor de la propiedad txnmis10LBL10.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTXNMIS10LBL10() {
                    return txnmis10LBL10;
                }

                /**
                 * Define el valor de la propiedad txnmis10LBL10.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTXNMIS10LBL10(String value) {
                    this.txnmis10LBL10 = value;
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
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "accno",
            "brn",
            "custid",
            "custname",
            "resp",
            "liabpercnt",
            "liabamt",
            "effdt"
        })
        public static class OTHAPPLCNT {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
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
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "accno",
            "brn",
            "prtyp",
            "prid",
            "benefcif",
            "priority"
        })
        public static class PROMOTIONS {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "PRTYP")
            protected String prtyp;
            @XmlElement(name = "PRID")
            protected String prid;
            @XmlElement(name = "BENEFCIF")
            protected String benefcif;
            @XmlElement(name = "PRIORITY")
            protected BigDecimal priority;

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
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "accno",
            "brn",
            "esn",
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
        public static class REMARK {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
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
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "accno",
            "brn",
            "compname"
        })
        public static class ROLLCOMP {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "COMPNAME")
            protected String compname;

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
         *         <element name="VALUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
         *         <element name="OTHER_DETAILS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OTHER_DETAILS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "otherdetails5",
            "otherdetails6",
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
            "rtgsnetwork"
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
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valuedate;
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
            @XmlElement(name = "OTHER_DETAILS5")
            protected String otherdetails5;
            @XmlElement(name = "OTHER_DETAILS6")
            protected String otherdetails6;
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
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getVALUEDATE() {
                return valuedate;
            }

            /**
             * Define el valor de la propiedad valuedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setVALUEDATE(XMLGregorianCalendar value) {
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
         *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "accno",
            "brn",
            "effdt",
            "udevals"
        })
        public static class UDEDET {

            @XmlElement(name = "ACCNO")
            protected String accno;
            @XmlElement(name = "BRN")
            protected String brn;
            @XmlElement(name = "EFFDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar effdt;
            @XmlElement(name = "UDEVALS")
            protected List<AuthRolloverFSResponse.ROLLLOANDET.UDEDET.UDEVALS> udevals;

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
             * {@link AuthRolloverFSResponse.ROLLLOANDET.UDEDET.UDEVALS }
             * 
             * 
             * @return
             *     The value of the udevals property.
             */
            public List<AuthRolloverFSResponse.ROLLLOANDET.UDEDET.UDEVALS> getUDEVALS() {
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
             *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
             *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
             *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="TD_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
                "effdt",
                "udeid",
                "udeval",
                "ratecd",
                "tdbranch",
                "codeuse",
                "ratetyp",
                "resolval"
            })
            public static class UDEVALS {

                @XmlElement(name = "ACCNO")
                protected String accno;
                @XmlElement(name = "BRN")
                protected String brn;
                @XmlElement(name = "EFFDT")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar effdt;
                @XmlElement(name = "UDEID")
                protected String udeid;
                @XmlElement(name = "UDEVAL")
                protected BigDecimal udeval;
                @XmlElement(name = "RATECD")
                protected String ratecd;
                @XmlElement(name = "TD_BRANCH")
                protected String tdbranch;
                @XmlElement(name = "CODEUSE")
                protected String codeuse;
                @XmlElement(name = "RATETYP")
                protected String ratetyp;
                @XmlElement(name = "RESOLVAL")
                protected BigDecimal resolval;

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

            }

        }

    }

}
