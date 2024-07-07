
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
 * <p>Clase Java para ContractSim-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ContractSim-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="OPERCD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USEREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRAKLMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRDLIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LMTTRTENOTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REIMTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGFRMBEN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDAMTCOVERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHRGCCYISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHRGMSTISB" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CHRGFRMISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCFORISB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSBDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXTREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STOPDT1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTCCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CONTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="LIABTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXLIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TOLTXT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="GUARNTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INCOTRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPRULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RULENARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CIFID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CUSTTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CUSTREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVOLVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REINTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CUMMULATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNITS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ALLOWREPAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSBLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONF_INSTR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RELLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTATS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BACKTOBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKNREVCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACKDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="AMDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="URRPREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONFAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PARCONALLOW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGCLAIM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UNDEREXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="UNDRTKNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONPERCENT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="USRLCREFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUSCNTRLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERDEFSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PREADVICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LANGUAGE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ACKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TRANSFERRED_LC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALIDITY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRESENTATIONNARRATIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NOT_ADVISED_BY_US" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHGS_DR_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADVICE_OF_REDUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REQCONFIRMPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LOCAL_CURR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="AMT_TAG_FILTER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Party-Details" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="PARTYCIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Party-Other-Addresses" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Advice-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOC_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="Clause-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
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
 *         <element name="Shipment-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FROMPALCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPMNTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPMNTMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORTDISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORTLOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRANSPORTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSPORTDETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CARRIERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHIPMENTCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Goods-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REFPREADV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Tracer-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TRACERPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXTRACER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SENTTODATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STRTDYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="ADDRSLN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRSLN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OPNPLCYFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICYUTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CVRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSURANCEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TELEXADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAREHOUSEADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Control-Lc" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Transdet" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="NEWLATSHIPMENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TRANSFER_LC_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Contract-Limits" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Event-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Goods-Details-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Contract-Acentry" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Assignee-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSIGNEE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSIGNEE_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="PERCENT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_INS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRLN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASS_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASS_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDLINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDLINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDLINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Schedule" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Terms-Conds" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *         <element name="Message-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SWIFT_MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TESTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Msv-Main" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSGTRAILER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Msv" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Create-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Create-IO-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Create-IO-Type" minOccurs="0"/>
 *         <element name="Misdetails" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnMIS-Create-IO-Type" minOccurs="0"/>
 *         <element name="Lctbs-Lccbclnk-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccbclnk-Create-IO-Type" minOccurs="0"/>
 *         <element name="Split" type="{http://fcubs.ofss.com/service/OBTFLCService}TFSplitDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Bcpref" type="{http://fcubs.ofss.com/service/OBTFLCService}Bcctrprf-Create-IO-Type" minOccurs="0"/>
 *         <element name="Brok-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Bccbrdet-Create-IO-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Create-IO-Type" minOccurs="0"/>
 *         <element name="Lic-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}Lccilutl-Create-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="ComnmsgMaster" type="{http://fcubs.ofss.com/service/OBTFLCService}ComnGrpMsg-Create-IO-Type" minOccurs="0"/>
 *         <element name="Bcfx" type="{http://fcubs.ofss.com/service/OBTFLCService}BCCTRLNK-Create-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Create-IO-Type" minOccurs="0"/>
 *         <element name="Override" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ContractSim-Create-IO-Type", propOrder = {
    "prdcd",
    "opercd",
    "conrefno",
    "userefno",
    "traklmt",
    "prtytyp",
    "crdlin",
    "lmttrtenotyp",
    "reimtyp",
    "chrgfrmben",
    "addamtcoverd",
    "days",
    "chrgccyisb",
    "chrgmstisb",
    "chrgfrmisb",
    "accforisb",
    "issbdt",
    "extrefnum",
    "stopdt1",
    "contccy",
    "contamt",
    "postol",
    "negtol",
    "liabtol",
    "maxliabamt",
    "toltxt",
    "issdt",
    "effdt",
    "tenor",
    "expdt",
    "expplace",
    "closdt",
    "guarntyp",
    "issreq",
    "incotrm",
    "apprule",
    "rulenarrative",
    "cifid",
    "custtyp",
    "custrefdt",
    "custrefno",
    "settltyp",
    "settlmth",
    "creditavlwith",
    "paymntdt",
    "revolve",
    "reintyp",
    "cummulative",
    "units",
    "freq",
    "allowrepay",
    "clostyp",
    "transble",
    "confinstr",
    "remark",
    "rellcref",
    "txnstat",
    "authstats",
    "backtoback",
    "acknrevcd",
    "ackdt",
    "amddt",
    "urrpref",
    "confamt",
    "parconallow",
    "chgclaim",
    "templateid",
    "underexpdt",
    "undrtknamt",
    "conpercent",
    "usrlcreference",
    "statuscntrlcd",
    "userdefstat",
    "preadvicedt",
    "language",
    "ackrefno",
    "claimexpirydate",
    "claimdt",
    "transferredlc",
    "desc",
    "validitytype",
    "presentationnarrative",
    "notadvisedbyus",
    "draccbrn",
    "dracccy",
    "dracc",
    "chgsdrbrn",
    "chgsdrccy",
    "chgsdracc",
    "adviceofreduction",
    "contractrefno",
    "eventcode",
    "eventseqno",
    "versionno",
    "ancmsg",
    "ancmsgfunction",
    "reqconfirmparty",
    "localcurr",
    "amttagfilter",
    "benacc",
    "partyDetails",
    "adviceDetails",
    "documentsDetails",
    "shipmentDetails",
    "goodsDetails",
    "tracerDetails",
    "drafts",
    "controlLc",
    "transdet",
    "contractLimits",
    "eventDetails",
    "goodsDetailsDetail",
    "splcondBen",
    "splcondRecv",
    "contractAcentry",
    "assigneeDet",
    "schedule",
    "termsConds",
    "reverse",
    "messageDetails",
    "msvMain",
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
    "instruction",
    "override"
})
public class ContractSimCreateIOType {

    @XmlElement(name = "PRDCD", required = true)
    protected String prdcd;
    @XmlElement(name = "OPERCD", required = true)
    protected String opercd;
    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "USEREFNO")
    protected String userefno;
    @XmlElement(name = "TRAKLMT")
    protected String traklmt;
    @XmlElement(name = "PRTYTYP")
    protected String prtytyp;
    @XmlElement(name = "CRDLIN")
    protected String crdlin;
    @XmlElement(name = "LMTTRTENOTYP")
    protected String lmttrtenotyp;
    @XmlElement(name = "REIMTYP")
    protected String reimtyp;
    @XmlElement(name = "CHRGFRMBEN")
    protected String chrgfrmben;
    @XmlElement(name = "ADDAMTCOVERD")
    protected String addamtcoverd;
    @XmlElement(name = "DAYS")
    protected BigDecimal days;
    @XmlElement(name = "CHRGCCYISB")
    protected String chrgccyisb;
    @XmlElement(name = "CHRGMSTISB")
    protected BigDecimal chrgmstisb;
    @XmlElement(name = "CHRGFRMISB")
    protected String chrgfrmisb;
    @XmlElement(name = "ACCFORISB")
    protected String accforisb;
    @XmlElement(name = "ISSBDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issbdt;
    @XmlElement(name = "EXTREFNUM")
    protected String extrefnum;
    @XmlElement(name = "STOPDT1")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stopdt1;
    @XmlElement(name = "CONTCCY", required = true)
    protected String contccy;
    @XmlElement(name = "CONTAMT", required = true)
    protected BigDecimal contamt;
    @XmlElement(name = "POSTOL")
    protected BigDecimal postol;
    @XmlElement(name = "NEGTOL")
    protected BigDecimal negtol;
    @XmlElement(name = "LIABTOL")
    protected BigDecimal liabtol;
    @XmlElement(name = "MAXLIABAMT")
    protected BigDecimal maxliabamt;
    @XmlElement(name = "TOLTXT")
    protected String toltxt;
    @XmlElement(name = "ISSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdt;
    @XmlElement(name = "EFFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdt;
    @XmlElement(name = "TENOR")
    protected String tenor;
    @XmlElement(name = "EXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expdt;
    @XmlElement(name = "EXPPLACE")
    protected String expplace;
    @XmlElement(name = "CLOSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar closdt;
    @XmlElement(name = "GUARNTYP")
    protected String guarntyp;
    @XmlElement(name = "ISSREQ")
    protected String issreq;
    @XmlElement(name = "INCOTRM")
    protected String incotrm;
    @XmlElement(name = "APPRULE")
    protected String apprule;
    @XmlElement(name = "RULENARRATIVE")
    protected String rulenarrative;
    @XmlElement(name = "CIFID", required = true)
    protected String cifid;
    @XmlElement(name = "CUSTTYP", required = true)
    protected String custtyp;
    @XmlElement(name = "CUSTREFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar custrefdt;
    @XmlElement(name = "CUSTREFNO")
    protected String custrefno;
    @XmlElement(name = "SETTLTYP")
    protected String settltyp;
    @XmlElement(name = "SETTLMTH")
    protected String settlmth;
    @XmlElement(name = "CREDITAVLWITH")
    protected String creditavlwith;
    @XmlElement(name = "PAYMNTDT")
    protected String paymntdt;
    @XmlElement(name = "REVOLVE")
    protected String revolve;
    @XmlElement(name = "REINTYP")
    protected String reintyp;
    @XmlElement(name = "CUMMULATIVE")
    protected String cummulative;
    @XmlElement(name = "UNITS")
    protected String units;
    @XmlElement(name = "FREQ")
    protected BigDecimal freq;
    @XmlElement(name = "ALLOWREPAY")
    protected String allowrepay;
    @XmlElement(name = "CLOSTYP")
    protected String clostyp;
    @XmlElement(name = "TRANSBLE")
    protected String transble;
    @XmlElement(name = "CONF_INSTR")
    protected String confinstr;
    @XmlElement(name = "REMARK")
    protected String remark;
    @XmlElement(name = "RELLCREF")
    protected String rellcref;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTATS")
    protected String authstats;
    @XmlElement(name = "BACKTOBACK")
    protected String backtoback;
    @XmlElement(name = "ACKNREVCD")
    protected String acknrevcd;
    @XmlElement(name = "ACKDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar ackdt;
    @XmlElement(name = "AMDDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar amddt;
    @XmlElement(name = "URRPREF")
    protected String urrpref;
    @XmlElement(name = "CONFAMT")
    protected BigDecimal confamt;
    @XmlElement(name = "PARCONALLOW")
    protected String parconallow;
    @XmlElement(name = "CHGCLAIM")
    protected String chgclaim;
    @XmlElement(name = "TEMPLATEID")
    protected String templateid;
    @XmlElement(name = "UNDEREXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar underexpdt;
    @XmlElement(name = "UNDRTKNAMT")
    protected BigDecimal undrtknamt;
    @XmlElement(name = "CONPERCENT")
    protected BigDecimal conpercent;
    @XmlElement(name = "USRLCREFERENCE")
    protected String usrlcreference;
    @XmlElement(name = "STATUSCNTRLCD")
    protected String statuscntrlcd;
    @XmlElement(name = "USERDEFSTAT")
    protected String userdefstat;
    @XmlElement(name = "PREADVICEDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar preadvicedt;
    @XmlElement(name = "LANGUAGE", required = true)
    protected String language;
    @XmlElement(name = "ACKREFNO")
    protected String ackrefno;
    @XmlElement(name = "CLAIM_EXPIRY_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimexpirydate;
    @XmlElement(name = "CLAIMDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar claimdt;
    @XmlElement(name = "TRANSFERRED_LC")
    protected String transferredlc;
    @XmlElement(name = "DESC")
    protected String desc;
    @XmlElement(name = "VALIDITY_TYPE")
    protected String validitytype;
    @XmlElement(name = "PRESENTATIONNARRATIVE")
    protected String presentationnarrative;
    @XmlElement(name = "NOT_ADVISED_BY_US")
    protected String notadvisedbyus;
    @XmlElement(name = "DRACCBRN")
    protected String draccbrn;
    @XmlElement(name = "DRACCCY")
    protected String dracccy;
    @XmlElement(name = "DRACC")
    protected String dracc;
    @XmlElement(name = "CHGS_DR_BRN")
    protected String chgsdrbrn;
    @XmlElement(name = "CHGS_DR_CCY")
    protected String chgsdrccy;
    @XmlElement(name = "CHGS_DR_ACC")
    protected String chgsdracc;
    @XmlElement(name = "ADVICE_OF_REDUCTION")
    protected String adviceofreduction;
    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "EVENT_CODE")
    protected String eventcode;
    @XmlElement(name = "EVENT_SEQ_NO")
    protected BigDecimal eventseqno;
    @XmlElement(name = "VERSION_NO")
    protected BigDecimal versionno;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "REQCONFIRMPARTY")
    protected String reqconfirmparty;
    @XmlElement(name = "LOCAL_CURR")
    protected BigDecimal localcurr;
    @XmlElement(name = "AMT_TAG_FILTER")
    protected String amttagfilter;
    @XmlElement(name = "BENACC")
    protected String benacc;
    @XmlElement(name = "Party-Details", required = true)
    protected List<ContractSimCreateIOType.PartyDetails> partyDetails;
    @XmlElement(name = "Advice-Details")
    protected List<ContractSimCreateIOType.AdviceDetails> adviceDetails;
    @XmlElement(name = "Documents-Details")
    protected List<ContractSimCreateIOType.DocumentsDetails> documentsDetails;
    @XmlElement(name = "Shipment-Details")
    protected ContractSimCreateIOType.ShipmentDetails shipmentDetails;
    @XmlElement(name = "Goods-Details")
    protected ContractSimCreateIOType.GoodsDetails goodsDetails;
    @XmlElement(name = "Tracer-Details")
    protected List<ContractSimCreateIOType.TracerDetails> tracerDetails;
    @XmlElement(name = "Drafts")
    protected List<ContractSimCreateIOType.Drafts> drafts;
    @XmlElement(name = "Control-Lc")
    protected ContractSimCreateIOType.ControlLc controlLc;
    @XmlElement(name = "Transdet")
    protected List<ContractSimCreateIOType.Transdet> transdet;
    @XmlElement(name = "Contract-Limits")
    protected List<ContractSimCreateIOType.ContractLimits> contractLimits;
    @XmlElement(name = "Event-Details")
    protected List<ContractSimCreateIOType.EventDetails> eventDetails;
    @XmlElement(name = "Goods-Details-Detail")
    protected List<ContractSimCreateIOType.GoodsDetailsDetail> goodsDetailsDetail;
    @XmlElement(name = "Splcond-Ben")
    protected ContractSimCreateIOType.SplcondBen splcondBen;
    @XmlElement(name = "Splcond-Recv")
    protected ContractSimCreateIOType.SplcondRecv splcondRecv;
    @XmlElement(name = "Contract-Acentry")
    protected ContractSimCreateIOType.ContractAcentry contractAcentry;
    @XmlElement(name = "Assignee-Det")
    protected List<ContractSimCreateIOType.AssigneeDet> assigneeDet;
    @XmlElement(name = "Schedule")
    protected List<ContractSimCreateIOType.Schedule> schedule;
    @XmlElement(name = "Terms-Conds")
    protected List<ContractSimCreateIOType.TermsConds> termsConds;
    @XmlElement(name = "Reverse")
    protected ContractSimCreateIOType.Reverse reverse;
    @XmlElement(name = "Message-Details")
    protected List<ContractSimCreateIOType.MessageDetails> messageDetails;
    @XmlElement(name = "Msv-Main")
    protected ContractSimCreateIOType.MsvMain msvMain;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsCreateIOType commission;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsCreateIOType charges;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsCreateIOType settlements;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlCreateIOType collateralDetails;
    @XmlElement(name = "Taxes")
    protected TxnTaxCreateIOType taxes;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsCreateIOType linkages;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFCreateIOType txnFldMaster;
    @XmlElement(name = "Misdetails")
    protected TxnMISCreateIOType misdetails;
    @XmlElement(name = "Lctbs-Lccbclnk-Master")
    protected LccbclnkCreateIOType lctbsLccbclnkMaster;
    @XmlElement(name = "Split")
    protected TFSplitDtlsCreateIOType split;
    @XmlElement(name = "Bcpref")
    protected BcctrprfCreateIOType bcpref;
    @XmlElement(name = "Brok-Master")
    protected BccbrdetCreateIOType brokMaster;
    @XmlElement(name = "Master")
    protected CSCTFDOCCreateIOType master;
    @XmlElement(name = "Lic-Master")
    protected LccilutlCreateIOType licMaster;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsCreateIOType remarksMain;
    @XmlElement(name = "ComnmsgMaster")
    protected ComnGrpMsgCreateIOType comnmsgMaster;
    @XmlElement(name = "Bcfx")
    protected BCCTRLNKCreateIOType bcfx;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsCreateIOType instruction;
    @XmlElement(name = "Override")
    protected List<ContractSimCreateIOType.Override> override;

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
     * Obtiene el valor de la propiedad opercd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPERCD() {
        return opercd;
    }

    /**
     * Define el valor de la propiedad opercd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPERCD(String value) {
        this.opercd = value;
    }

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
     * Obtiene el valor de la propiedad prtytyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRTYTYP() {
        return prtytyp;
    }

    /**
     * Define el valor de la propiedad prtytyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRTYTYP(String value) {
        this.prtytyp = value;
    }

    /**
     * Obtiene el valor de la propiedad crdlin.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCRDLIN() {
        return crdlin;
    }

    /**
     * Define el valor de la propiedad crdlin.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCRDLIN(String value) {
        this.crdlin = value;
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
     * Obtiene el valor de la propiedad reimtyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREIMTYP() {
        return reimtyp;
    }

    /**
     * Define el valor de la propiedad reimtyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREIMTYP(String value) {
        this.reimtyp = value;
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
     * Obtiene el valor de la propiedad addamtcoverd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getADDAMTCOVERD() {
        return addamtcoverd;
    }

    /**
     * Define el valor de la propiedad addamtcoverd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setADDAMTCOVERD(String value) {
        this.addamtcoverd = value;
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
     * Obtiene el valor de la propiedad extrefnum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNUM() {
        return extrefnum;
    }

    /**
     * Define el valor de la propiedad extrefnum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNUM(String value) {
        this.extrefnum = value;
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
     * Obtiene el valor de la propiedad contccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTCCY() {
        return contccy;
    }

    /**
     * Define el valor de la propiedad contccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTCCY(String value) {
        this.contccy = value;
    }

    /**
     * Obtiene el valor de la propiedad contamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONTAMT() {
        return contamt;
    }

    /**
     * Define el valor de la propiedad contamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONTAMT(BigDecimal value) {
        this.contamt = value;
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
     * Obtiene el valor de la propiedad liabtol.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLIABTOL() {
        return liabtol;
    }

    /**
     * Define el valor de la propiedad liabtol.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLIABTOL(BigDecimal value) {
        this.liabtol = value;
    }

    /**
     * Obtiene el valor de la propiedad maxliabamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXLIABAMT() {
        return maxliabamt;
    }

    /**
     * Define el valor de la propiedad maxliabamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXLIABAMT(BigDecimal value) {
        this.maxliabamt = value;
    }

    /**
     * Obtiene el valor de la propiedad toltxt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOLTXT() {
        return toltxt;
    }

    /**
     * Define el valor de la propiedad toltxt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOLTXT(String value) {
        this.toltxt = value;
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
     * Obtiene el valor de la propiedad guarntyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARNTYP() {
        return guarntyp;
    }

    /**
     * Define el valor de la propiedad guarntyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARNTYP(String value) {
        this.guarntyp = value;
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
     * Obtiene el valor de la propiedad custtyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTTYP() {
        return custtyp;
    }

    /**
     * Define el valor de la propiedad custtyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTTYP(String value) {
        this.custtyp = value;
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
     * Obtiene el valor de la propiedad settltyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSETTLTYP() {
        return settltyp;
    }

    /**
     * Define el valor de la propiedad settltyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSETTLTYP(String value) {
        this.settltyp = value;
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
     * Obtiene el valor de la propiedad revolve.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVOLVE() {
        return revolve;
    }

    /**
     * Define el valor de la propiedad revolve.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVOLVE(String value) {
        this.revolve = value;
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
     * Obtiene el valor de la propiedad units.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUNITS() {
        return units;
    }

    /**
     * Define el valor de la propiedad units.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUNITS(String value) {
        this.units = value;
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
     * Obtiene el valor de la propiedad allowrepay.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOWREPAY() {
        return allowrepay;
    }

    /**
     * Define el valor de la propiedad allowrepay.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOWREPAY(String value) {
        this.allowrepay = value;
    }

    /**
     * Obtiene el valor de la propiedad clostyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLOSTYP() {
        return clostyp;
    }

    /**
     * Define el valor de la propiedad clostyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLOSTYP(String value) {
        this.clostyp = value;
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
     * Obtiene el valor de la propiedad rellcref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRELLCREF() {
        return rellcref;
    }

    /**
     * Define el valor de la propiedad rellcref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRELLCREF(String value) {
        this.rellcref = value;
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
     * Obtiene el valor de la propiedad ackdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getACKDT() {
        return ackdt;
    }

    /**
     * Define el valor de la propiedad ackdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setACKDT(XMLGregorianCalendar value) {
        this.ackdt = value;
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
     * Obtiene el valor de la propiedad confamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONFAMT() {
        return confamt;
    }

    /**
     * Define el valor de la propiedad confamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONFAMT(BigDecimal value) {
        this.confamt = value;
    }

    /**
     * Obtiene el valor de la propiedad parconallow.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPARCONALLOW() {
        return parconallow;
    }

    /**
     * Define el valor de la propiedad parconallow.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPARCONALLOW(String value) {
        this.parconallow = value;
    }

    /**
     * Obtiene el valor de la propiedad chgclaim.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGCLAIM() {
        return chgclaim;
    }

    /**
     * Define el valor de la propiedad chgclaim.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGCLAIM(String value) {
        this.chgclaim = value;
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
     * Obtiene el valor de la propiedad underexpdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getUNDEREXPDT() {
        return underexpdt;
    }

    /**
     * Define el valor de la propiedad underexpdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setUNDEREXPDT(XMLGregorianCalendar value) {
        this.underexpdt = value;
    }

    /**
     * Obtiene el valor de la propiedad undrtknamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getUNDRTKNAMT() {
        return undrtknamt;
    }

    /**
     * Define el valor de la propiedad undrtknamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setUNDRTKNAMT(BigDecimal value) {
        this.undrtknamt = value;
    }

    /**
     * Obtiene el valor de la propiedad conpercent.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCONPERCENT() {
        return conpercent;
    }

    /**
     * Define el valor de la propiedad conpercent.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCONPERCENT(BigDecimal value) {
        this.conpercent = value;
    }

    /**
     * Obtiene el valor de la propiedad usrlcreference.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSRLCREFERENCE() {
        return usrlcreference;
    }

    /**
     * Define el valor de la propiedad usrlcreference.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSRLCREFERENCE(String value) {
        this.usrlcreference = value;
    }

    /**
     * Obtiene el valor de la propiedad statuscntrlcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUSCNTRLCD() {
        return statuscntrlcd;
    }

    /**
     * Define el valor de la propiedad statuscntrlcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUSCNTRLCD(String value) {
        this.statuscntrlcd = value;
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
     * Obtiene el valor de la propiedad preadvicedt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPREADVICEDT() {
        return preadvicedt;
    }

    /**
     * Define el valor de la propiedad preadvicedt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPREADVICEDT(XMLGregorianCalendar value) {
        this.preadvicedt = value;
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
     * Obtiene el valor de la propiedad claimexpirydate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMEXPIRYDATE() {
        return claimexpirydate;
    }

    /**
     * Define el valor de la propiedad claimexpirydate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMEXPIRYDATE(XMLGregorianCalendar value) {
        this.claimexpirydate = value;
    }

    /**
     * Obtiene el valor de la propiedad claimdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCLAIMDT() {
        return claimdt;
    }

    /**
     * Define el valor de la propiedad claimdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCLAIMDT(XMLGregorianCalendar value) {
        this.claimdt = value;
    }

    /**
     * Obtiene el valor de la propiedad transferredlc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERREDLC() {
        return transferredlc;
    }

    /**
     * Define el valor de la propiedad transferredlc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERREDLC(String value) {
        this.transferredlc = value;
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

    /**
     * Obtiene el valor de la propiedad validitytype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVALIDITYTYPE() {
        return validitytype;
    }

    /**
     * Define el valor de la propiedad validitytype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVALIDITYTYPE(String value) {
        this.validitytype = value;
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
     * Obtiene el valor de la propiedad notadvisedbyus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTADVISEDBYUS() {
        return notadvisedbyus;
    }

    /**
     * Define el valor de la propiedad notadvisedbyus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTADVISEDBYUS(String value) {
        this.notadvisedbyus = value;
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
     * Obtiene el valor de la propiedad dracccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACCCY() {
        return dracccy;
    }

    /**
     * Define el valor de la propiedad dracccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACCCY(String value) {
        this.dracccy = value;
    }

    /**
     * Obtiene el valor de la propiedad dracc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDRACC() {
        return dracc;
    }

    /**
     * Define el valor de la propiedad dracc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDRACC(String value) {
        this.dracc = value;
    }

    /**
     * Obtiene el valor de la propiedad chgsdrbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGSDRBRN() {
        return chgsdrbrn;
    }

    /**
     * Define el valor de la propiedad chgsdrbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGSDRBRN(String value) {
        this.chgsdrbrn = value;
    }

    /**
     * Obtiene el valor de la propiedad chgsdrccy.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGSDRCCY() {
        return chgsdrccy;
    }

    /**
     * Define el valor de la propiedad chgsdrccy.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGSDRCCY(String value) {
        this.chgsdrccy = value;
    }

    /**
     * Obtiene el valor de la propiedad chgsdracc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHGSDRACC() {
        return chgsdracc;
    }

    /**
     * Define el valor de la propiedad chgsdracc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHGSDRACC(String value) {
        this.chgsdracc = value;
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
     * {@link ContractSimCreateIOType.PartyDetails }
     * 
     * 
     * @return
     *     The value of the partyDetails property.
     */
    public List<ContractSimCreateIOType.PartyDetails> getPartyDetails() {
        if (partyDetails == null) {
            partyDetails = new ArrayList<>();
        }
        return this.partyDetails;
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
     * {@link ContractSimCreateIOType.AdviceDetails }
     * 
     * 
     * @return
     *     The value of the adviceDetails property.
     */
    public List<ContractSimCreateIOType.AdviceDetails> getAdviceDetails() {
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
     * {@link ContractSimCreateIOType.DocumentsDetails }
     * 
     * 
     * @return
     *     The value of the documentsDetails property.
     */
    public List<ContractSimCreateIOType.DocumentsDetails> getDocumentsDetails() {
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
     *     {@link ContractSimCreateIOType.ShipmentDetails }
     *     
     */
    public ContractSimCreateIOType.ShipmentDetails getShipmentDetails() {
        return shipmentDetails;
    }

    /**
     * Define el valor de la propiedad shipmentDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.ShipmentDetails }
     *     
     */
    public void setShipmentDetails(ContractSimCreateIOType.ShipmentDetails value) {
        this.shipmentDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad goodsDetails.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.GoodsDetails }
     *     
     */
    public ContractSimCreateIOType.GoodsDetails getGoodsDetails() {
        return goodsDetails;
    }

    /**
     * Define el valor de la propiedad goodsDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.GoodsDetails }
     *     
     */
    public void setGoodsDetails(ContractSimCreateIOType.GoodsDetails value) {
        this.goodsDetails = value;
    }

    /**
     * Gets the value of the tracerDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the tracerDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTracerDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.TracerDetails }
     * 
     * 
     * @return
     *     The value of the tracerDetails property.
     */
    public List<ContractSimCreateIOType.TracerDetails> getTracerDetails() {
        if (tracerDetails == null) {
            tracerDetails = new ArrayList<>();
        }
        return this.tracerDetails;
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
     * {@link ContractSimCreateIOType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<ContractSimCreateIOType.Drafts> getDrafts() {
        if (drafts == null) {
            drafts = new ArrayList<>();
        }
        return this.drafts;
    }

    /**
     * Obtiene el valor de la propiedad controlLc.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.ControlLc }
     *     
     */
    public ContractSimCreateIOType.ControlLc getControlLc() {
        return controlLc;
    }

    /**
     * Define el valor de la propiedad controlLc.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.ControlLc }
     *     
     */
    public void setControlLc(ContractSimCreateIOType.ControlLc value) {
        this.controlLc = value;
    }

    /**
     * Gets the value of the transdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the transdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransdet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.Transdet }
     * 
     * 
     * @return
     *     The value of the transdet property.
     */
    public List<ContractSimCreateIOType.Transdet> getTransdet() {
        if (transdet == null) {
            transdet = new ArrayList<>();
        }
        return this.transdet;
    }

    /**
     * Gets the value of the contractLimits property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the contractLimits property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getContractLimits().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.ContractLimits }
     * 
     * 
     * @return
     *     The value of the contractLimits property.
     */
    public List<ContractSimCreateIOType.ContractLimits> getContractLimits() {
        if (contractLimits == null) {
            contractLimits = new ArrayList<>();
        }
        return this.contractLimits;
    }

    /**
     * Gets the value of the eventDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the eventDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEventDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.EventDetails }
     * 
     * 
     * @return
     *     The value of the eventDetails property.
     */
    public List<ContractSimCreateIOType.EventDetails> getEventDetails() {
        if (eventDetails == null) {
            eventDetails = new ArrayList<>();
        }
        return this.eventDetails;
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
     * {@link ContractSimCreateIOType.GoodsDetailsDetail }
     * 
     * 
     * @return
     *     The value of the goodsDetailsDetail property.
     */
    public List<ContractSimCreateIOType.GoodsDetailsDetail> getGoodsDetailsDetail() {
        if (goodsDetailsDetail == null) {
            goodsDetailsDetail = new ArrayList<>();
        }
        return this.goodsDetailsDetail;
    }

    /**
     * Obtiene el valor de la propiedad splcondBen.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.SplcondBen }
     *     
     */
    public ContractSimCreateIOType.SplcondBen getSplcondBen() {
        return splcondBen;
    }

    /**
     * Define el valor de la propiedad splcondBen.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.SplcondBen }
     *     
     */
    public void setSplcondBen(ContractSimCreateIOType.SplcondBen value) {
        this.splcondBen = value;
    }

    /**
     * Obtiene el valor de la propiedad splcondRecv.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.SplcondRecv }
     *     
     */
    public ContractSimCreateIOType.SplcondRecv getSplcondRecv() {
        return splcondRecv;
    }

    /**
     * Define el valor de la propiedad splcondRecv.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.SplcondRecv }
     *     
     */
    public void setSplcondRecv(ContractSimCreateIOType.SplcondRecv value) {
        this.splcondRecv = value;
    }

    /**
     * Obtiene el valor de la propiedad contractAcentry.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.ContractAcentry }
     *     
     */
    public ContractSimCreateIOType.ContractAcentry getContractAcentry() {
        return contractAcentry;
    }

    /**
     * Define el valor de la propiedad contractAcentry.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.ContractAcentry }
     *     
     */
    public void setContractAcentry(ContractSimCreateIOType.ContractAcentry value) {
        this.contractAcentry = value;
    }

    /**
     * Gets the value of the assigneeDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the assigneeDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAssigneeDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.AssigneeDet }
     * 
     * 
     * @return
     *     The value of the assigneeDet property.
     */
    public List<ContractSimCreateIOType.AssigneeDet> getAssigneeDet() {
        if (assigneeDet == null) {
            assigneeDet = new ArrayList<>();
        }
        return this.assigneeDet;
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
     * {@link ContractSimCreateIOType.Schedule }
     * 
     * 
     * @return
     *     The value of the schedule property.
     */
    public List<ContractSimCreateIOType.Schedule> getSchedule() {
        if (schedule == null) {
            schedule = new ArrayList<>();
        }
        return this.schedule;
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
     * {@link ContractSimCreateIOType.TermsConds }
     * 
     * 
     * @return
     *     The value of the termsConds property.
     */
    public List<ContractSimCreateIOType.TermsConds> getTermsConds() {
        if (termsConds == null) {
            termsConds = new ArrayList<>();
        }
        return this.termsConds;
    }

    /**
     * Obtiene el valor de la propiedad reverse.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.Reverse }
     *     
     */
    public ContractSimCreateIOType.Reverse getReverse() {
        return reverse;
    }

    /**
     * Define el valor de la propiedad reverse.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.Reverse }
     *     
     */
    public void setReverse(ContractSimCreateIOType.Reverse value) {
        this.reverse = value;
    }

    /**
     * Gets the value of the messageDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the messageDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMessageDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.MessageDetails }
     * 
     * 
     * @return
     *     The value of the messageDetails property.
     */
    public List<ContractSimCreateIOType.MessageDetails> getMessageDetails() {
        if (messageDetails == null) {
            messageDetails = new ArrayList<>();
        }
        return this.messageDetails;
    }

    /**
     * Obtiene el valor de la propiedad msvMain.
     * 
     * @return
     *     possible object is
     *     {@link ContractSimCreateIOType.MsvMain }
     *     
     */
    public ContractSimCreateIOType.MsvMain getMsvMain() {
        return msvMain;
    }

    /**
     * Define el valor de la propiedad msvMain.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractSimCreateIOType.MsvMain }
     *     
     */
    public void setMsvMain(ContractSimCreateIOType.MsvMain value) {
        this.msvMain = value;
    }

    /**
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsCreateIOType }
     *     
     */
    public TxnCommDtlsCreateIOType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsCreateIOType }
     *     
     */
    public void setCommission(TxnCommDtlsCreateIOType value) {
        this.commission = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsCreateIOType }
     *     
     */
    public TFTxnChgDtlsCreateIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsCreateIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsCreateIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsCreateIOType }
     *     
     */
    public TFTxnSetlDtlsCreateIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsCreateIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsCreateIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlCreateIOType }
     *     
     */
    public TXnCltrlCreateIOType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlCreateIOType }
     *     
     */
    public void setCollateralDetails(TXnCltrlCreateIOType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxCreateIOType }
     *     
     */
    public TxnTaxCreateIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxCreateIOType }
     *     
     */
    public void setTaxes(TxnTaxCreateIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsCreateIOType }
     *     
     */
    public TxnLnkDtlsCreateIOType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsCreateIOType }
     *     
     */
    public void setLinkages(TxnLnkDtlsCreateIOType value) {
        this.linkages = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFCreateIOType }
     *     
     */
    public CSCTFUDFCreateIOType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFCreateIOType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFCreateIOType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad misdetails.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISCreateIOType }
     *     
     */
    public TxnMISCreateIOType getMisdetails() {
        return misdetails;
    }

    /**
     * Define el valor de la propiedad misdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISCreateIOType }
     *     
     */
    public void setMisdetails(TxnMISCreateIOType value) {
        this.misdetails = value;
    }

    /**
     * Obtiene el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccbclnkCreateIOType }
     *     
     */
    public LccbclnkCreateIOType getLctbsLccbclnkMaster() {
        return lctbsLccbclnkMaster;
    }

    /**
     * Define el valor de la propiedad lctbsLccbclnkMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccbclnkCreateIOType }
     *     
     */
    public void setLctbsLccbclnkMaster(LccbclnkCreateIOType value) {
        this.lctbsLccbclnkMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad split.
     * 
     * @return
     *     possible object is
     *     {@link TFSplitDtlsCreateIOType }
     *     
     */
    public TFSplitDtlsCreateIOType getSplit() {
        return split;
    }

    /**
     * Define el valor de la propiedad split.
     * 
     * @param value
     *     allowed object is
     *     {@link TFSplitDtlsCreateIOType }
     *     
     */
    public void setSplit(TFSplitDtlsCreateIOType value) {
        this.split = value;
    }

    /**
     * Obtiene el valor de la propiedad bcpref.
     * 
     * @return
     *     possible object is
     *     {@link BcctrprfCreateIOType }
     *     
     */
    public BcctrprfCreateIOType getBcpref() {
        return bcpref;
    }

    /**
     * Define el valor de la propiedad bcpref.
     * 
     * @param value
     *     allowed object is
     *     {@link BcctrprfCreateIOType }
     *     
     */
    public void setBcpref(BcctrprfCreateIOType value) {
        this.bcpref = value;
    }

    /**
     * Obtiene el valor de la propiedad brokMaster.
     * 
     * @return
     *     possible object is
     *     {@link BccbrdetCreateIOType }
     *     
     */
    public BccbrdetCreateIOType getBrokMaster() {
        return brokMaster;
    }

    /**
     * Define el valor de la propiedad brokMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link BccbrdetCreateIOType }
     *     
     */
    public void setBrokMaster(BccbrdetCreateIOType value) {
        this.brokMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCCreateIOType }
     *     
     */
    public CSCTFDOCCreateIOType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCCreateIOType }
     *     
     */
    public void setMaster(CSCTFDOCCreateIOType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad licMaster.
     * 
     * @return
     *     possible object is
     *     {@link LccilutlCreateIOType }
     *     
     */
    public LccilutlCreateIOType getLicMaster() {
        return licMaster;
    }

    /**
     * Define el valor de la propiedad licMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link LccilutlCreateIOType }
     *     
     */
    public void setLicMaster(LccilutlCreateIOType value) {
        this.licMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsCreateIOType }
     *     
     */
    public RemarksDtlsCreateIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsCreateIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsCreateIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad comnmsgMaster.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgCreateIOType }
     *     
     */
    public ComnGrpMsgCreateIOType getComnmsgMaster() {
        return comnmsgMaster;
    }

    /**
     * Define el valor de la propiedad comnmsgMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgCreateIOType }
     *     
     */
    public void setComnmsgMaster(ComnGrpMsgCreateIOType value) {
        this.comnmsgMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad bcfx.
     * 
     * @return
     *     possible object is
     *     {@link BCCTRLNKCreateIOType }
     *     
     */
    public BCCTRLNKCreateIOType getBcfx() {
        return bcfx;
    }

    /**
     * Define el valor de la propiedad bcfx.
     * 
     * @param value
     *     allowed object is
     *     {@link BCCTRLNKCreateIOType }
     *     
     */
    public void setBcfx(BCCTRLNKCreateIOType value) {
        this.bcfx = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsCreateIOType }
     *     
     */
    public TFContInsDtlsCreateIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsCreateIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsCreateIOType value) {
        this.instruction = value;
    }

    /**
     * Gets the value of the override property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the override property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOverride().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractSimCreateIOType.Override }
     * 
     * 
     * @return
     *     The value of the override property.
     */
    public List<ContractSimCreateIOType.Override> getOverride() {
        if (override == null) {
            override = new ArrayList<>();
        }
        return this.override;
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
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHGREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "medium",
        "priority",
        "supress",
        "chgreqd",
        "esn",
        "fftDetails"
    })
    public static class AdviceDetails {

        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "CHGREQD")
        protected String chgreqd;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "Fft-Details")
        protected List<ContractSimCreateIOType.AdviceDetails.FftDetails> fftDetails;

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
         * {@link ContractSimCreateIOType.AdviceDetails.FftDetails }
         * 
         * 
         * @return
         *     The value of the fftDetails property.
         */
        public List<ContractSimCreateIOType.AdviceDetails.FftDetails> getFftDetails() {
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
     *       <sequence>
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSIGNEE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSIGNEE_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQUENCE" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="PERCENT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ADDRESS_LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_INS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRLN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASS_ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASS_BANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDLINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDLINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDLINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "account",
        "acccy",
        "amtbillccy",
        "assigneeid",
        "assigneename",
        "sequence",
        "percentbillccy",
        "addressline1",
        "addressline2",
        "addressline3",
        "addressline4",
        "accins",
        "address1",
        "address2",
        "address3",
        "addrln4",
        "assacc",
        "assbank",
        "addline1",
        "addline2",
        "addline3",
        "address4"
    })
    public static class AssigneeDet {

        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "ACCCY", required = true)
        protected String acccy;
        @XmlElement(name = "AMT_BILL_CCY")
        protected BigDecimal amtbillccy;
        @XmlElement(name = "ASSIGNEE_ID")
        protected String assigneeid;
        @XmlElement(name = "ASSIGNEE_NAME")
        protected String assigneename;
        @XmlElement(name = "SEQUENCE", required = true)
        protected BigDecimal sequence;
        @XmlElement(name = "PERCENT_BILL_CCY")
        protected BigDecimal percentbillccy;
        @XmlElement(name = "ADDRESS_LINE1")
        protected String addressline1;
        @XmlElement(name = "ADDRESS_LINE2")
        protected String addressline2;
        @XmlElement(name = "ADDRESS_LINE3")
        protected String addressline3;
        @XmlElement(name = "ADDRESS_LINE4")
        protected String addressline4;
        @XmlElement(name = "ACC_INS")
        protected String accins;
        @XmlElement(name = "ADDRESS_1")
        protected String address1;
        @XmlElement(name = "ADDRESS_2")
        protected String address2;
        @XmlElement(name = "ADDRESS_3")
        protected String address3;
        @XmlElement(name = "ADDRLN4")
        protected String addrln4;
        @XmlElement(name = "ASS_ACC")
        protected String assacc;
        @XmlElement(name = "ASS_BANK")
        protected String assbank;
        @XmlElement(name = "ADDLINE1")
        protected String addline1;
        @XmlElement(name = "ADDLINE2")
        protected String addline2;
        @XmlElement(name = "ADDLINE3")
        protected String addline3;
        @XmlElement(name = "ADDRESS4")
        protected String address4;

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
         * Obtiene el valor de la propiedad acccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCY() {
            return acccy;
        }

        /**
         * Define el valor de la propiedad acccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCY(String value) {
            this.acccy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtbillccy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTBILLCCY() {
            return amtbillccy;
        }

        /**
         * Define el valor de la propiedad amtbillccy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTBILLCCY(BigDecimal value) {
            this.amtbillccy = value;
        }

        /**
         * Obtiene el valor de la propiedad assigneeid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSIGNEEID() {
            return assigneeid;
        }

        /**
         * Define el valor de la propiedad assigneeid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSIGNEEID(String value) {
            this.assigneeid = value;
        }

        /**
         * Obtiene el valor de la propiedad assigneename.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSIGNEENAME() {
            return assigneename;
        }

        /**
         * Define el valor de la propiedad assigneename.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSIGNEENAME(String value) {
            this.assigneename = value;
        }

        /**
         * Obtiene el valor de la propiedad sequence.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCE() {
            return sequence;
        }

        /**
         * Define el valor de la propiedad sequence.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCE(BigDecimal value) {
            this.sequence = value;
        }

        /**
         * Obtiene el valor de la propiedad percentbillccy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENTBILLCCY() {
            return percentbillccy;
        }

        /**
         * Define el valor de la propiedad percentbillccy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENTBILLCCY(BigDecimal value) {
            this.percentbillccy = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE1() {
            return addressline1;
        }

        /**
         * Define el valor de la propiedad addressline1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE1(String value) {
            this.addressline1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE2() {
            return addressline2;
        }

        /**
         * Define el valor de la propiedad addressline2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE2(String value) {
            this.addressline2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE3() {
            return addressline3;
        }

        /**
         * Define el valor de la propiedad addressline3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE3(String value) {
            this.addressline3 = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE4() {
            return addressline4;
        }

        /**
         * Define el valor de la propiedad addressline4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE4(String value) {
            this.addressline4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accins.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCINS() {
            return accins;
        }

        /**
         * Define el valor de la propiedad accins.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCINS(String value) {
            this.accins = value;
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
         * Obtiene el valor de la propiedad addrln4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRLN4() {
            return addrln4;
        }

        /**
         * Define el valor de la propiedad addrln4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRLN4(String value) {
            this.addrln4 = value;
        }

        /**
         * Obtiene el valor de la propiedad assacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSACC() {
            return assacc;
        }

        /**
         * Define el valor de la propiedad assacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSACC(String value) {
            this.assacc = value;
        }

        /**
         * Obtiene el valor de la propiedad assbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSBANK() {
            return assbank;
        }

        /**
         * Define el valor de la propiedad assbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSBANK(String value) {
            this.assbank = value;
        }

        /**
         * Obtiene el valor de la propiedad addline1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDLINE1() {
            return addline1;
        }

        /**
         * Define el valor de la propiedad addline1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDLINE1(String value) {
            this.addline1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addline2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDLINE2() {
            return addline2;
        }

        /**
         * Define el valor de la propiedad addline2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDLINE2(String value) {
            this.addline2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addline3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDLINE3() {
            return addline3;
        }

        /**
         * Define el valor de la propiedad addline3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDLINE3(String value) {
            this.addline3 = value;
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
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "event",
        "accountAcentry"
    })
    public static class ContractAcentry {

        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "Account-Acentry")
        protected List<ContractSimCreateIOType.ContractAcentry.AccountAcentry> accountAcentry;

        /**
         * Obtiene el valor de la propiedad event.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENT() {
            return event;
        }

        /**
         * Define el valor de la propiedad event.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENT(String value) {
            this.event = value;
        }

        /**
         * Gets the value of the accountAcentry property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accountAcentry property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccountAcentry().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractSimCreateIOType.ContractAcentry.AccountAcentry }
         * 
         * 
         * @return
         *     The value of the accountAcentry property.
         */
        public List<ContractSimCreateIOType.ContractAcentry.AccountAcentry> getAccountAcentry() {
            if (accountAcentry == null) {
                accountAcentry = new ArrayList<>();
            }
            return this.accountAcentry;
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
         *         <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "acdesc"
        })
        public static class AccountAcentry {

            @XmlElement(name = "AC_DESC")
            protected String acdesc;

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
     *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "amounttag",
        "custno",
        "linkagetype",
        "linkageperc",
        "partytyp",
        "slno",
        "linkedrefno"
    })
    public static class ContractLimits {

        @XmlElement(name = "AMOUNTTAG")
        protected String amounttag;
        @XmlElement(name = "CUSTNO")
        protected String custno;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKAGEPERC")
        protected BigDecimal linkageperc;
        @XmlElement(name = "PARTYTYP")
        protected String partytyp;
        @XmlElement(name = "SLNO")
        protected BigDecimal slno;
        @XmlElement(name = "LINKEDREFNO")
        protected String linkedrefno;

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
     *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_REF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOC_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="Clause-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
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
        "doccd",
        "docdesc",
        "docref",
        "doccpy",
        "nooforiginals",
        "docoriginal",
        "docdate",
        "clauseDetails"
    })
    public static class DocumentsDetails {

        @XmlElement(name = "DOCCD")
        protected String doccd;
        @XmlElement(name = "DOCDESC")
        protected String docdesc;
        @XmlElement(name = "DOC_REF")
        protected String docref;
        @XmlElement(name = "DOCCPY")
        protected BigDecimal doccpy;
        @XmlElement(name = "NOOFORIGINALS")
        protected String nooforiginals;
        @XmlElement(name = "DOCORIGINAL")
        protected String docoriginal;
        @XmlElement(name = "DOC_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar docdate;
        @XmlElement(name = "Clause-Details")
        protected List<ContractSimCreateIOType.DocumentsDetails.ClauseDetails> clauseDetails;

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
         * Obtiene el valor de la propiedad docref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCREF() {
            return docref;
        }

        /**
         * Define el valor de la propiedad docref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCREF(String value) {
            this.docref = value;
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
         * Obtiene el valor de la propiedad docdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDOCDATE() {
            return docdate;
        }

        /**
         * Define el valor de la propiedad docdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDOCDATE(XMLGregorianCalendar value) {
            this.docdate = value;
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
         * {@link ContractSimCreateIOType.DocumentsDetails.ClauseDetails }
         * 
         * 
         * @return
         *     The value of the clauseDetails property.
         */
        public List<ContractSimCreateIOType.DocumentsDetails.ClauseDetails> getClauseDetails() {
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
            "clausecd",
            "clausedesc"
        })
        public static class ClauseDetails {

            @XmlElement(name = "CLAUSECD")
            protected String clausecd;
            @XmlElement(name = "CLAUSEDESC")
            protected String clausedesc;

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
     *         <element name="ADDRSLN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRSLN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OPNPLCYFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICYUTLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CVRDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSURANCEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TELEXADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAREHOUSEADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAFTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRAFTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "addrsln1",
        "addrsln2",
        "addrsln3",
        "addrsln4",
        "insuexpdt",
        "insupolcyno",
        "opnplcyflg",
        "policyutlamt",
        "cvrdt",
        "insuranceamt",
        "telexaddr",
        "warehouseaddr",
        "draftamt",
        "draftpct",
        "draftDetails"
    })
    public static class Drafts {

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
        @XmlElement(name = "ADDRSLN1")
        protected String addrsln1;
        @XmlElement(name = "ADDRSLN2")
        protected String addrsln2;
        @XmlElement(name = "ADDRSLN3")
        protected String addrsln3;
        @XmlElement(name = "ADDRSLN4")
        protected String addrsln4;
        @XmlElement(name = "INSUEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar insuexpdt;
        @XmlElement(name = "INSUPOLCYNO")
        protected String insupolcyno;
        @XmlElement(name = "OPNPLCYFLG")
        protected String opnplcyflg;
        @XmlElement(name = "POLICYUTLAMT")
        protected BigDecimal policyutlamt;
        @XmlElement(name = "CVRDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar cvrdt;
        @XmlElement(name = "INSURANCEAMT")
        protected BigDecimal insuranceamt;
        @XmlElement(name = "TELEXADDR")
        protected String telexaddr;
        @XmlElement(name = "WAREHOUSEADDR")
        protected String warehouseaddr;
        @XmlElement(name = "DRAFTAMT")
        protected BigDecimal draftamt;
        @XmlElement(name = "DRAFTPCT")
        protected BigDecimal draftpct;
        @XmlElement(name = "Draft-Details")
        protected List<ContractSimCreateIOType.Drafts.DraftDetails> draftDetails;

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
         * Obtiene el valor de la propiedad addrsln1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN1() {
            return addrsln1;
        }

        /**
         * Define el valor de la propiedad addrsln1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN1(String value) {
            this.addrsln1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN2() {
            return addrsln2;
        }

        /**
         * Define el valor de la propiedad addrsln2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN2(String value) {
            this.addrsln2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN3() {
            return addrsln3;
        }

        /**
         * Define el valor de la propiedad addrsln3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN3(String value) {
            this.addrsln3 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrsln4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRSLN4() {
            return addrsln4;
        }

        /**
         * Define el valor de la propiedad addrsln4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRSLN4(String value) {
            this.addrsln4 = value;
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
         * {@link ContractSimCreateIOType.Drafts.DraftDetails }
         * 
         * 
         * @return
         *     The value of the draftDetails property.
         */
        public List<ContractSimCreateIOType.Drafts.DraftDetails> getDraftDetails() {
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
            "amt"
        })
        public static class DraftDetails {

            @XmlElement(name = "AMTNAM", required = true)
            protected String amtnam;
            @XmlElement(name = "AMT")
            protected BigDecimal amt;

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
     *         <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "module",
        "makerid",
        "checkerid"
    })
    public static class EventDetails {

        @XmlElement(name = "MODULE")
        protected String module;
        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;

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
     *         <element name="REFPREADV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "refpreadv"
    })
    public static class GoodsDetails {

        @XmlElement(name = "REFPREADV")
        protected String refpreadv;

        /**
         * Obtiene el valor de la propiedad refpreadv.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFPREADV() {
            return refpreadv;
        }

        /**
         * Define el valor de la propiedad refpreadv.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFPREADV(String value) {
            this.refpreadv = value;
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
     *         <element name="GOODS_DESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "goodsdescr",
        "noofunits",
        "priceperunit"
    })
    public static class GoodsDetailsDetail {

        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;
        @XmlElement(name = "GOODS_DESCR")
        protected String goodsdescr;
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
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SWIFT_MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TESTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "authstat",
        "swiftmsgtype",
        "teststat",
        "medium",
        "dcn",
        "message"
    })
    public static class MessageDetails {

        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "SWIFT_MSG_TYPE")
        protected String swiftmsgtype;
        @XmlElement(name = "TESTSTAT")
        protected String teststat;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "DCN")
        protected String dcn;
        @XmlElement(name = "MESSAGE")
        protected String message;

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
         * Obtiene el valor de la propiedad swiftmsgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSWIFTMSGTYPE() {
            return swiftmsgtype;
        }

        /**
         * Define el valor de la propiedad swiftmsgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSWIFTMSGTYPE(String value) {
            this.swiftmsgtype = value;
        }

        /**
         * Obtiene el valor de la propiedad teststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTESTSTAT() {
            return teststat;
        }

        /**
         * Define el valor de la propiedad teststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTESTSTAT(String value) {
            this.teststat = value;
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
         * Obtiene el valor de la propiedad message.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMESSAGE() {
            return message;
        }

        /**
         * Define el valor de la propiedad message.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMESSAGE(String value) {
            this.message = value;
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
     *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSGTRAILER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Msv" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "makerid",
        "makerdtstamp",
        "authstat",
        "checkerdtstamp",
        "checkerid",
        "media",
        "node",
        "lang",
        "msgtrailer",
        "msgtype",
        "msv"
    })
    public static class MsvMain {

        @XmlElement(name = "MAKERID")
        protected String makerid;
        @XmlElement(name = "MAKERDTSTAMP")
        protected String makerdtstamp;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "CHECKERDTSTAMP")
        protected String checkerdtstamp;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "MEDIA")
        protected String media;
        @XmlElement(name = "NODE")
        protected String node;
        @XmlElement(name = "LANG")
        protected String lang;
        @XmlElement(name = "MSGTRAILER")
        protected String msgtrailer;
        @XmlElement(name = "MSGTYPE")
        protected String msgtype;
        @XmlElement(name = "Msv")
        protected List<ContractSimCreateIOType.MsvMain.Msv> msv;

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
         * Obtiene el valor de la propiedad checkerdtstamp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKERDTSTAMP() {
            return checkerdtstamp;
        }

        /**
         * Define el valor de la propiedad checkerdtstamp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKERDTSTAMP(String value) {
            this.checkerdtstamp = value;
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
         * Obtiene el valor de la propiedad media.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDIA() {
            return media;
        }

        /**
         * Define el valor de la propiedad media.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDIA(String value) {
            this.media = value;
        }

        /**
         * Obtiene el valor de la propiedad node.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNODE() {
            return node;
        }

        /**
         * Define el valor de la propiedad node.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNODE(String value) {
            this.node = value;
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
         * Obtiene el valor de la propiedad msgtrailer.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTRAILER() {
            return msgtrailer;
        }

        /**
         * Define el valor de la propiedad msgtrailer.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTRAILER(String value) {
            this.msgtrailer = value;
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
         * Gets the value of the msv property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the msv property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMsv().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractSimCreateIOType.MsvMain.Msv }
         * 
         * 
         * @return
         *     The value of the msv property.
         */
        public List<ContractSimCreateIOType.MsvMain.Msv> getMsv() {
            if (msv == null) {
                msv = new ArrayList<>();
            }
            return this.msv;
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
         *         <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "message"
        })
        public static class Msv {

            @XmlElement(name = "MESSAGE")
            protected String message;

            /**
             * Obtiene el valor de la propiedad message.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMESSAGE() {
                return message;
            }

            /**
             * Define el valor de la propiedad message.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMESSAGE(String value) {
                this.message = value;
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
     *         <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "ovdremarks"
    })
    public static class Override {

        @XmlElement(name = "OVDREMARKS")
        protected String ovdremarks;

        /**
         * Obtiene el valor de la propiedad ovdremarks.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOVDREMARKS() {
            return ovdremarks;
        }

        /**
         * Define el valor de la propiedad ovdremarks.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOVDREMARKS(String value) {
            this.ovdremarks = value;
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
     *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="PARTYCIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Party-Other-Addresses" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "prtytyp",
        "partycifid",
        "custname",
        "custaddlin1",
        "custaddlin2",
        "custaddlin3",
        "custaddlin4",
        "countrycd",
        "custrefno",
        "custrefdate",
        "langcd",
        "issbank",
        "templateid",
        "accno",
        "partyOtherAddresses"
    })
    public static class PartyDetails {

        @XmlElement(name = "PRTYTYP", required = true)
        protected String prtytyp;
        @XmlElement(name = "PARTYCIFID")
        protected String partycifid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "CUSTADDLIN1")
        protected String custaddlin1;
        @XmlElement(name = "CUSTADDLIN2")
        protected String custaddlin2;
        @XmlElement(name = "CUSTADDLIN3")
        protected String custaddlin3;
        @XmlElement(name = "CUSTADDLIN4")
        protected String custaddlin4;
        @XmlElement(name = "COUNTRYCD")
        protected String countrycd;
        @XmlElement(name = "CUSTREFNO")
        protected String custrefno;
        @XmlElement(name = "CUSTREFDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdate;
        @XmlElement(name = "LANGCD")
        protected String langcd;
        @XmlElement(name = "ISSBANK")
        protected String issbank;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;
        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "Party-Other-Addresses")
        protected List<ContractSimCreateIOType.PartyDetails.PartyOtherAddresses> partyOtherAddresses;

        /**
         * Obtiene el valor de la propiedad prtytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYTYP() {
            return prtytyp;
        }

        /**
         * Define el valor de la propiedad prtytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYTYP(String value) {
            this.prtytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad partycifid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYCIFID() {
            return partycifid;
        }

        /**
         * Define el valor de la propiedad partycifid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYCIFID(String value) {
            this.partycifid = value;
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
         * Obtiene el valor de la propiedad custaddlin1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN1() {
            return custaddlin1;
        }

        /**
         * Define el valor de la propiedad custaddlin1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN1(String value) {
            this.custaddlin1 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN2() {
            return custaddlin2;
        }

        /**
         * Define el valor de la propiedad custaddlin2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN2(String value) {
            this.custaddlin2 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN3() {
            return custaddlin3;
        }

        /**
         * Define el valor de la propiedad custaddlin3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN3(String value) {
            this.custaddlin3 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN4() {
            return custaddlin4;
        }

        /**
         * Define el valor de la propiedad custaddlin4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN4(String value) {
            this.custaddlin4 = value;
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
         * Obtiene el valor de la propiedad custrefdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCUSTREFDATE() {
            return custrefdate;
        }

        /**
         * Define el valor de la propiedad custrefdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCUSTREFDATE(XMLGregorianCalendar value) {
            this.custrefdate = value;
        }

        /**
         * Obtiene el valor de la propiedad langcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLANGCD() {
            return langcd;
        }

        /**
         * Define el valor de la propiedad langcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLANGCD(String value) {
            this.langcd = value;
        }

        /**
         * Obtiene el valor de la propiedad issbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSBANK() {
            return issbank;
        }

        /**
         * Define el valor de la propiedad issbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSBANK(String value) {
            this.issbank = value;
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
         * Gets the value of the partyOtherAddresses property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the partyOtherAddresses property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPartyOtherAddresses().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractSimCreateIOType.PartyDetails.PartyOtherAddresses }
         * 
         * 
         * @return
         *     The value of the partyOtherAddresses property.
         */
        public List<ContractSimCreateIOType.PartyDetails.PartyOtherAddresses> getPartyOtherAddresses() {
            if (partyOtherAddresses == null) {
                partyOtherAddresses = new ArrayList<>();
            }
            return this.partyOtherAddresses;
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
         *         <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "medtyp",
            "medaddr",
            "accno"
        })
        public static class PartyOtherAddresses {

            @XmlElement(name = "MEDTYP", required = true)
            protected String medtyp;
            @XmlElement(name = "MEDADDR")
            protected String medaddr;
            @XmlElement(name = "ACCNO")
            protected String accno;

            /**
             * Obtiene el valor de la propiedad medtyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDTYP() {
                return medtyp;
            }

            /**
             * Define el valor de la propiedad medtyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDTYP(String value) {
                this.medtyp = value;
            }

            /**
             * Obtiene el valor de la propiedad medaddr.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMEDADDR() {
                return medaddr;
            }

            /**
             * Define el valor de la propiedad medaddr.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMEDADDR(String value) {
                this.medaddr = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class Schedule {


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
     *         <element name="FROMPALCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPMNTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPMNTMARK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORTDISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORTLOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRANSPORTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSPORTDETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "frompalce",
        "toplace",
        "partialshpmnt",
        "transshpmnt",
        "latshipdt",
        "shpperd",
        "shpmntdet",
        "shpmntmark",
        "portdischarge",
        "portloading",
        "shpdays",
        "transportmode",
        "transportdetails",
        "carriername",
        "shipmentcompname"
    })
    public static class ShipmentDetails {

        @XmlElement(name = "FROMPALCE")
        protected String frompalce;
        @XmlElement(name = "TOPLACE")
        protected String toplace;
        @XmlElement(name = "PARTIALSHPMNT")
        protected String partialshpmnt;
        @XmlElement(name = "TRANSSHPMNT")
        protected String transshpmnt;
        @XmlElement(name = "LATSHIPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latshipdt;
        @XmlElement(name = "SHPPERD")
        protected String shpperd;
        @XmlElement(name = "SHPMNTDET")
        protected String shpmntdet;
        @XmlElement(name = "SHPMNTMARK")
        protected String shpmntmark;
        @XmlElement(name = "PORTDISCHARGE")
        protected String portdischarge;
        @XmlElement(name = "PORTLOADING")
        protected String portloading;
        @XmlElement(name = "SHPDAYS")
        protected BigDecimal shpdays;
        @XmlElement(name = "TRANSPORTMODE")
        protected String transportmode;
        @XmlElement(name = "TRANSPORTDETAILS")
        protected String transportdetails;
        @XmlElement(name = "CARRIERNAME")
        protected String carriername;
        @XmlElement(name = "SHIPMENTCOMPNAME")
        protected String shipmentcompname;

        /**
         * Obtiene el valor de la propiedad frompalce.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFROMPALCE() {
            return frompalce;
        }

        /**
         * Define el valor de la propiedad frompalce.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFROMPALCE(String value) {
            this.frompalce = value;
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
         * Obtiene el valor de la propiedad shpmntdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHPMNTDET() {
            return shpmntdet;
        }

        /**
         * Define el valor de la propiedad shpmntdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHPMNTDET(String value) {
            this.shpmntdet = value;
        }

        /**
         * Obtiene el valor de la propiedad shpmntmark.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSHPMNTMARK() {
            return shpmntmark;
        }

        /**
         * Define el valor de la propiedad shpmntmark.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSHPMNTMARK(String value) {
            this.shpmntmark = value;
        }

        /**
         * Obtiene el valor de la propiedad portdischarge.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPORTDISCHARGE() {
            return portdischarge;
        }

        /**
         * Define el valor de la propiedad portdischarge.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPORTDISCHARGE(String value) {
            this.portdischarge = value;
        }

        /**
         * Obtiene el valor de la propiedad portloading.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPORTLOADING() {
            return portloading;
        }

        /**
         * Define el valor de la propiedad portloading.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPORTLOADING(String value) {
            this.portloading = value;
        }

        /**
         * Obtiene el valor de la propiedad shpdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSHPDAYS() {
            return shpdays;
        }

        /**
         * Define el valor de la propiedad shpdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSHPDAYS(BigDecimal value) {
            this.shpdays = value;
        }

        /**
         * Obtiene el valor de la propiedad transportmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSPORTMODE() {
            return transportmode;
        }

        /**
         * Define el valor de la propiedad transportmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSPORTMODE(String value) {
            this.transportmode = value;
        }

        /**
         * Obtiene el valor de la propiedad transportdetails.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSPORTDETAILS() {
            return transportdetails;
        }

        /**
         * Define el valor de la propiedad transportdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSPORTDETAILS(String value) {
            this.transportdetails = value;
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
     *         <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "termsconditions",
        "type"
    })
    public static class TermsConds {

        @XmlElement(name = "TERMS_CONDITIONS", required = true)
        protected String termsconditions;
        @XmlElement(name = "TYPE", required = true)
        protected String type;

        /**
         * Obtiene el valor de la propiedad termsconditions.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTERMSCONDITIONS() {
            return termsconditions;
        }

        /**
         * Define el valor de la propiedad termsconditions.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTERMSCONDITIONS(String value) {
            this.termsconditions = value;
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
     *         <element name="TRACERPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXTRACER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SENTTODATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STRTDYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "tracerprty",
        "reqrd",
        "maxtracer",
        "senttodate",
        "strtdys",
        "medium",
        "freq",
        "templateid"
    })
    public static class TracerDetails {

        @XmlElement(name = "TRACERPRTY")
        protected String tracerprty;
        @XmlElement(name = "REQRD")
        protected String reqrd;
        @XmlElement(name = "MAXTRACER")
        protected BigDecimal maxtracer;
        @XmlElement(name = "SENTTODATE")
        protected BigDecimal senttodate;
        @XmlElement(name = "STRTDYS")
        protected BigDecimal strtdys;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "FREQ")
        protected BigDecimal freq;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;

        /**
         * Obtiene el valor de la propiedad tracerprty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACERPRTY() {
            return tracerprty;
        }

        /**
         * Define el valor de la propiedad tracerprty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACERPRTY(String value) {
            this.tracerprty = value;
        }

        /**
         * Obtiene el valor de la propiedad reqrd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREQRD() {
            return reqrd;
        }

        /**
         * Define el valor de la propiedad reqrd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREQRD(String value) {
            this.reqrd = value;
        }

        /**
         * Obtiene el valor de la propiedad maxtracer.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXTRACER() {
            return maxtracer;
        }

        /**
         * Define el valor de la propiedad maxtracer.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXTRACER(BigDecimal value) {
            this.maxtracer = value;
        }

        /**
         * Obtiene el valor de la propiedad senttodate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSENTTODATE() {
            return senttodate;
        }

        /**
         * Define el valor de la propiedad senttodate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSENTTODATE(BigDecimal value) {
            this.senttodate = value;
        }

        /**
         * Obtiene el valor de la propiedad strtdys.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTRTDYS() {
            return strtdys;
        }

        /**
         * Define el valor de la propiedad strtdys.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTRTDYS(BigDecimal value) {
            this.strtdys = value;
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
     *         <element name="NEWLATSHIPMENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TRANSFER_LC_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "newlatshipmentdt",
        "transferlcstatus"
    })
    public static class Transdet {

        @XmlElement(name = "NEWLATSHIPMENTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar newlatshipmentdt;
        @XmlElement(name = "TRANSFER_LC_STATUS")
        protected String transferlcstatus;

        /**
         * Obtiene el valor de la propiedad newlatshipmentdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getNEWLATSHIPMENTDT() {
            return newlatshipmentdt;
        }

        /**
         * Define el valor de la propiedad newlatshipmentdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setNEWLATSHIPMENTDT(XMLGregorianCalendar value) {
            this.newlatshipmentdt = value;
        }

        /**
         * Obtiene el valor de la propiedad transferlcstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERLCSTATUS() {
            return transferlcstatus;
        }

        /**
         * Define el valor de la propiedad transferlcstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERLCSTATUS(String value) {
            this.transferlcstatus = value;
        }

    }

}
