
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
 * <p>Clase Java para ContractVersion-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ContractVersion-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Contract-Details" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LATEST_VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CIF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUST_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TF_CUSREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUST_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTOMERREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOLTXT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXLIABAMT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CLOSURE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="OS_LC_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USRREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ISSUE_REQUEST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAYCONFIRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERDPRESENTATION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Parties" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CIFIDNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TF_CUSREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Other-Addresses" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Limits-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKAGE_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKED_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Documents" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Clauses" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CLAUSE_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="DOC_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Tracers" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACERDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LASTTRACDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MAXTRACER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STARTDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRACERPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Terms-Conditions" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TERMS_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNDERTAKING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Event-Advices" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ffts" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FFT_INS_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MESG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Assignee-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PARTY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Shipment" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FROMPALCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORTDISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PORTLOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPMNTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SHPDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ANSPORT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSPORTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANS_SHIPMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Goods" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="GOODSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Splpymt-Conditions" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TRANS_SHIPMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONDITIONS_FOR_RECVBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Transfer-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FROMLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEW_EXP_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="NEWLATSHIPMENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TRANSFER_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUCO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUCOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRAFT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DRAFT_PCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSURANCE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OPEN_POLICY_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICY_UTILIZATION_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TELEX_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAREHOUSE_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Draft-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "ContractVersion-Full-Type", propOrder = {
    "contractrefno",
    "versionno",
    "contractDetails",
    "parties",
    "otherAddresses",
    "limitsDetail",
    "documents",
    "tracers",
    "termsConditions",
    "eventAdvices",
    "ffts",
    "assigneeDetails",
    "shipment",
    "goods",
    "splpymtConditions",
    "transferDetails",
    "drafts",
    "draftDetails"
})
public class ContractVersionFullType {

    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "VERSION_NO")
    protected BigDecimal versionno;
    @XmlElement(name = "Contract-Details")
    protected ContractVersionFullType.ContractDetails contractDetails;
    @XmlElement(name = "Parties")
    protected List<ContractVersionFullType.Parties> parties;
    @XmlElement(name = "Other-Addresses")
    protected List<ContractVersionFullType.OtherAddresses> otherAddresses;
    @XmlElement(name = "Limits-Detail")
    protected List<ContractVersionFullType.LimitsDetail> limitsDetail;
    @XmlElement(name = "Documents")
    protected List<ContractVersionFullType.Documents> documents;
    @XmlElement(name = "Tracers")
    protected List<ContractVersionFullType.Tracers> tracers;
    @XmlElement(name = "Terms-Conditions")
    protected List<ContractVersionFullType.TermsConditions> termsConditions;
    @XmlElement(name = "Event-Advices")
    protected List<ContractVersionFullType.EventAdvices> eventAdvices;
    @XmlElement(name = "Ffts")
    protected List<ContractVersionFullType.Ffts> ffts;
    @XmlElement(name = "Assignee-Details")
    protected List<ContractVersionFullType.AssigneeDetails> assigneeDetails;
    @XmlElement(name = "Shipment")
    protected ContractVersionFullType.Shipment shipment;
    @XmlElement(name = "Goods")
    protected List<ContractVersionFullType.Goods> goods;
    @XmlElement(name = "Splpymt-Conditions")
    protected ContractVersionFullType.SplpymtConditions splpymtConditions;
    @XmlElement(name = "Transfer-Details")
    protected List<ContractVersionFullType.TransferDetails> transferDetails;
    @XmlElement(name = "Drafts")
    protected List<ContractVersionFullType.Drafts> drafts;
    @XmlElement(name = "Draft-Details")
    protected List<ContractVersionFullType.DraftDetails> draftDetails;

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
     * Obtiene el valor de la propiedad contractDetails.
     * 
     * @return
     *     possible object is
     *     {@link ContractVersionFullType.ContractDetails }
     *     
     */
    public ContractVersionFullType.ContractDetails getContractDetails() {
        return contractDetails;
    }

    /**
     * Define el valor de la propiedad contractDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractVersionFullType.ContractDetails }
     *     
     */
    public void setContractDetails(ContractVersionFullType.ContractDetails value) {
        this.contractDetails = value;
    }

    /**
     * Gets the value of the parties property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the parties property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParties().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.Parties }
     * 
     * 
     * @return
     *     The value of the parties property.
     */
    public List<ContractVersionFullType.Parties> getParties() {
        if (parties == null) {
            parties = new ArrayList<>();
        }
        return this.parties;
    }

    /**
     * Gets the value of the otherAddresses property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the otherAddresses property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOtherAddresses().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.OtherAddresses }
     * 
     * 
     * @return
     *     The value of the otherAddresses property.
     */
    public List<ContractVersionFullType.OtherAddresses> getOtherAddresses() {
        if (otherAddresses == null) {
            otherAddresses = new ArrayList<>();
        }
        return this.otherAddresses;
    }

    /**
     * Gets the value of the limitsDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the limitsDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLimitsDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.LimitsDetail }
     * 
     * 
     * @return
     *     The value of the limitsDetail property.
     */
    public List<ContractVersionFullType.LimitsDetail> getLimitsDetail() {
        if (limitsDetail == null) {
            limitsDetail = new ArrayList<>();
        }
        return this.limitsDetail;
    }

    /**
     * Gets the value of the documents property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the documents property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocuments().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.Documents }
     * 
     * 
     * @return
     *     The value of the documents property.
     */
    public List<ContractVersionFullType.Documents> getDocuments() {
        if (documents == null) {
            documents = new ArrayList<>();
        }
        return this.documents;
    }

    /**
     * Gets the value of the tracers property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the tracers property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTracers().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.Tracers }
     * 
     * 
     * @return
     *     The value of the tracers property.
     */
    public List<ContractVersionFullType.Tracers> getTracers() {
        if (tracers == null) {
            tracers = new ArrayList<>();
        }
        return this.tracers;
    }

    /**
     * Gets the value of the termsConditions property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the termsConditions property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTermsConditions().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.TermsConditions }
     * 
     * 
     * @return
     *     The value of the termsConditions property.
     */
    public List<ContractVersionFullType.TermsConditions> getTermsConditions() {
        if (termsConditions == null) {
            termsConditions = new ArrayList<>();
        }
        return this.termsConditions;
    }

    /**
     * Gets the value of the eventAdvices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the eventAdvices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEventAdvices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.EventAdvices }
     * 
     * 
     * @return
     *     The value of the eventAdvices property.
     */
    public List<ContractVersionFullType.EventAdvices> getEventAdvices() {
        if (eventAdvices == null) {
            eventAdvices = new ArrayList<>();
        }
        return this.eventAdvices;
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
     * {@link ContractVersionFullType.Ffts }
     * 
     * 
     * @return
     *     The value of the ffts property.
     */
    public List<ContractVersionFullType.Ffts> getFfts() {
        if (ffts == null) {
            ffts = new ArrayList<>();
        }
        return this.ffts;
    }

    /**
     * Gets the value of the assigneeDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the assigneeDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAssigneeDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.AssigneeDetails }
     * 
     * 
     * @return
     *     The value of the assigneeDetails property.
     */
    public List<ContractVersionFullType.AssigneeDetails> getAssigneeDetails() {
        if (assigneeDetails == null) {
            assigneeDetails = new ArrayList<>();
        }
        return this.assigneeDetails;
    }

    /**
     * Obtiene el valor de la propiedad shipment.
     * 
     * @return
     *     possible object is
     *     {@link ContractVersionFullType.Shipment }
     *     
     */
    public ContractVersionFullType.Shipment getShipment() {
        return shipment;
    }

    /**
     * Define el valor de la propiedad shipment.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractVersionFullType.Shipment }
     *     
     */
    public void setShipment(ContractVersionFullType.Shipment value) {
        this.shipment = value;
    }

    /**
     * Gets the value of the goods property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the goods property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGoods().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.Goods }
     * 
     * 
     * @return
     *     The value of the goods property.
     */
    public List<ContractVersionFullType.Goods> getGoods() {
        if (goods == null) {
            goods = new ArrayList<>();
        }
        return this.goods;
    }

    /**
     * Obtiene el valor de la propiedad splpymtConditions.
     * 
     * @return
     *     possible object is
     *     {@link ContractVersionFullType.SplpymtConditions }
     *     
     */
    public ContractVersionFullType.SplpymtConditions getSplpymtConditions() {
        return splpymtConditions;
    }

    /**
     * Define el valor de la propiedad splpymtConditions.
     * 
     * @param value
     *     allowed object is
     *     {@link ContractVersionFullType.SplpymtConditions }
     *     
     */
    public void setSplpymtConditions(ContractVersionFullType.SplpymtConditions value) {
        this.splpymtConditions = value;
    }

    /**
     * Gets the value of the transferDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the transferDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransferDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ContractVersionFullType.TransferDetails }
     * 
     * 
     * @return
     *     The value of the transferDetails property.
     */
    public List<ContractVersionFullType.TransferDetails> getTransferDetails() {
        if (transferDetails == null) {
            transferDetails = new ArrayList<>();
        }
        return this.transferDetails;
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
     * {@link ContractVersionFullType.Drafts }
     * 
     * 
     * @return
     *     The value of the drafts property.
     */
    public List<ContractVersionFullType.Drafts> getDrafts() {
        if (drafts == null) {
            drafts = new ArrayList<>();
        }
        return this.drafts;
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
     * {@link ContractVersionFullType.DraftDetails }
     * 
     * 
     * @return
     *     The value of the draftDetails property.
     */
    public List<ContractVersionFullType.DraftDetails> getDraftDetails() {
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
     *         <element name="ACCOUNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AC_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMT_BILL_CCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PARTY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "partyid",
        "partyname"
    })
    public static class AssigneeDetails {

        @XmlElement(name = "ACCOUNT")
        protected String account;
        @XmlElement(name = "AC_CCY")
        protected String acccy;
        @XmlElement(name = "AMT_BILL_CCY")
        protected BigDecimal amtbillccy;
        @XmlElement(name = "PARTY_ID")
        protected String partyid;
        @XmlElement(name = "PARTY_NAME")
        protected String partyname;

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
     *         <element name="LATEST_VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CIF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUST_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TF_CUSREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUST_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTOMERREFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NEGTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="POSTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOLTXT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABTOL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXLIABAMT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CLOSURE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EXPPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="STOPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EFFECTIVE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLAIMDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CLAIM_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="OS_LC_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USRREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ISSUE_REQUEST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAYCONFIRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CREDITAVLWITH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMNTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PERDPRESENTATION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SETTLMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "latestversionno",
        "productcode",
        "producttype",
        "cifid",
        "custname",
        "tfcusrefnum",
        "custtype",
        "contractamt",
        "contractccy",
        "customerrefdt",
        "negtol",
        "postol",
        "toltxt",
        "liabtol",
        "maxliabamt1",
        "closuredate",
        "expirydate",
        "expplace",
        "issuedate",
        "stopdt",
        "effectivedate",
        "claimdt",
        "claimexpirydate",
        "oslcamount",
        "tenor",
        "usrrefno",
        "versionno",
        "issuerequest",
        "mayconfirm",
        "contractrefno",
        "creditavlwith",
        "paymntdt",
        "perdpresentation",
        "settlmth"
    })
    public static class ContractDetails {

        @XmlElement(name = "LATEST_VERSION_NO")
        protected BigDecimal latestversionno;
        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;
        @XmlElement(name = "PRODUCT_TYPE")
        protected String producttype;
        @XmlElement(name = "CIF_ID")
        protected String cifid;
        @XmlElement(name = "CUST_NAME")
        protected String custname;
        @XmlElement(name = "TF_CUSREFNUM")
        protected String tfcusrefnum;
        @XmlElement(name = "CUST_TYPE")
        protected String custtype;
        @XmlElement(name = "CONTRACT_AMT")
        protected BigDecimal contractamt;
        @XmlElement(name = "CONTRACT_CCY")
        protected String contractccy;
        @XmlElement(name = "CUSTOMERREFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar customerrefdt;
        @XmlElement(name = "NEGTOL")
        protected BigDecimal negtol;
        @XmlElement(name = "POSTOL")
        protected BigDecimal postol;
        @XmlElement(name = "TOLTXT")
        protected String toltxt;
        @XmlElement(name = "LIABTOL")
        protected BigDecimal liabtol;
        @XmlElement(name = "MAXLIABAMT1")
        protected BigDecimal maxliabamt1;
        @XmlElement(name = "CLOSURE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar closuredate;
        @XmlElement(name = "EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expirydate;
        @XmlElement(name = "EXPPLACE")
        protected String expplace;
        @XmlElement(name = "ISSUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar issuedate;
        @XmlElement(name = "STOPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar stopdt;
        @XmlElement(name = "EFFECTIVE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effectivedate;
        @XmlElement(name = "CLAIMDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar claimdt;
        @XmlElement(name = "CLAIM_EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar claimexpirydate;
        @XmlElement(name = "OS_LC_AMOUNT")
        protected BigDecimal oslcamount;
        @XmlElement(name = "TENOR")
        protected String tenor;
        @XmlElement(name = "USRREFNO")
        protected String usrrefno;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;
        @XmlElement(name = "ISSUE_REQUEST")
        protected String issuerequest;
        @XmlElement(name = "MAYCONFIRM")
        protected String mayconfirm;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "CREDITAVLWITH")
        protected String creditavlwith;
        @XmlElement(name = "PAYMNTDT")
        protected String paymntdt;
        @XmlElement(name = "PERDPRESENTATION")
        protected BigDecimal perdpresentation;
        @XmlElement(name = "SETTLMTH")
        protected String settlmth;

        /**
         * Obtiene el valor de la propiedad latestversionno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLATESTVERSIONNO() {
            return latestversionno;
        }

        /**
         * Define el valor de la propiedad latestversionno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLATESTVERSIONNO(BigDecimal value) {
            this.latestversionno = value;
        }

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
         * Obtiene el valor de la propiedad producttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTTYPE() {
            return producttype;
        }

        /**
         * Define el valor de la propiedad producttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTTYPE(String value) {
            this.producttype = value;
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
         * Obtiene el valor de la propiedad tfcusrefnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTFCUSREFNUM() {
            return tfcusrefnum;
        }

        /**
         * Define el valor de la propiedad tfcusrefnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTFCUSREFNUM(String value) {
            this.tfcusrefnum = value;
        }

        /**
         * Obtiene el valor de la propiedad custtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTTYPE() {
            return custtype;
        }

        /**
         * Define el valor de la propiedad custtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTTYPE(String value) {
            this.custtype = value;
        }

        /**
         * Obtiene el valor de la propiedad contractamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMT() {
            return contractamt;
        }

        /**
         * Define el valor de la propiedad contractamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMT(BigDecimal value) {
            this.contractamt = value;
        }

        /**
         * Obtiene el valor de la propiedad contractccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTCCY() {
            return contractccy;
        }

        /**
         * Define el valor de la propiedad contractccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTCCY(String value) {
            this.contractccy = value;
        }

        /**
         * Obtiene el valor de la propiedad customerrefdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCUSTOMERREFDT() {
            return customerrefdt;
        }

        /**
         * Define el valor de la propiedad customerrefdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCUSTOMERREFDT(XMLGregorianCalendar value) {
            this.customerrefdt = value;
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
         * Obtiene el valor de la propiedad maxliabamt1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXLIABAMT1() {
            return maxliabamt1;
        }

        /**
         * Define el valor de la propiedad maxliabamt1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXLIABAMT1(BigDecimal value) {
            this.maxliabamt1 = value;
        }

        /**
         * Obtiene el valor de la propiedad closuredate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCLOSUREDATE() {
            return closuredate;
        }

        /**
         * Define el valor de la propiedad closuredate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCLOSUREDATE(XMLGregorianCalendar value) {
            this.closuredate = value;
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
         * Obtiene el valor de la propiedad issuedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getISSUEDATE() {
            return issuedate;
        }

        /**
         * Define el valor de la propiedad issuedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setISSUEDATE(XMLGregorianCalendar value) {
            this.issuedate = value;
        }

        /**
         * Obtiene el valor de la propiedad stopdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTOPDT() {
            return stopdt;
        }

        /**
         * Define el valor de la propiedad stopdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTOPDT(XMLGregorianCalendar value) {
            this.stopdt = value;
        }

        /**
         * Obtiene el valor de la propiedad effectivedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFECTIVEDATE() {
            return effectivedate;
        }

        /**
         * Define el valor de la propiedad effectivedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFECTIVEDATE(XMLGregorianCalendar value) {
            this.effectivedate = value;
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
         * Obtiene el valor de la propiedad oslcamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSLCAMOUNT() {
            return oslcamount;
        }

        /**
         * Define el valor de la propiedad oslcamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSLCAMOUNT(BigDecimal value) {
            this.oslcamount = value;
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
         * Obtiene el valor de la propiedad usrrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSRREFNO() {
            return usrrefno;
        }

        /**
         * Define el valor de la propiedad usrrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSRREFNO(String value) {
            this.usrrefno = value;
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
         * Obtiene el valor de la propiedad issuerequest.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSUEREQUEST() {
            return issuerequest;
        }

        /**
         * Define el valor de la propiedad issuerequest.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSUEREQUEST(String value) {
            this.issuerequest = value;
        }

        /**
         * Obtiene el valor de la propiedad mayconfirm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAYCONFIRM() {
            return mayconfirm;
        }

        /**
         * Define el valor de la propiedad mayconfirm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAYCONFIRM(String value) {
            this.mayconfirm = value;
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
     *         <element name="DOCTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCCPY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOOFORIGINALS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Clauses" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="CLAUSECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CLAUSE_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="DOC_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "doctyp",
        "doccpy",
        "docoriginal",
        "reference",
        "nooforiginals",
        "clauses"
    })
    public static class Documents {

        @XmlElement(name = "DOCCD")
        protected String doccd;
        @XmlElement(name = "DOCDESC")
        protected String docdesc;
        @XmlElement(name = "DOCTYP")
        protected String doctyp;
        @XmlElement(name = "DOCCPY")
        protected BigDecimal doccpy;
        @XmlElement(name = "DOCORIGINAL")
        protected String docoriginal;
        @XmlElement(name = "REFERENCE")
        protected String reference;
        @XmlElement(name = "NOOFORIGINALS")
        protected String nooforiginals;
        @XmlElement(name = "Clauses")
        protected List<ContractVersionFullType.Documents.Clauses> clauses;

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
         * Gets the value of the clauses property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clauses property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getClauses().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ContractVersionFullType.Documents.Clauses }
         * 
         * 
         * @return
         *     The value of the clauses property.
         */
        public List<ContractVersionFullType.Documents.Clauses> getClauses() {
            if (clauses == null) {
                clauses = new ArrayList<>();
            }
            return this.clauses;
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
         *         <element name="CLAUSE_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="DOC_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "clausedesc",
            "clauseslno",
            "doccode"
        })
        public static class Clauses {

            @XmlElement(name = "CLAUSECD")
            protected String clausecd;
            @XmlElement(name = "CLAUSEDESC")
            protected String clausedesc;
            @XmlElement(name = "CLAUSE_SL_NO")
            protected BigDecimal clauseslno;
            @XmlElement(name = "DOC_CODE")
            protected String doccode;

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

            /**
             * Obtiene el valor de la propiedad clauseslno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getCLAUSESLNO() {
                return clauseslno;
            }

            /**
             * Define el valor de la propiedad clauseslno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setCLAUSESLNO(BigDecimal value) {
                this.clauseslno = value;
            }

            /**
             * Obtiene el valor de la propiedad doccode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDOCCODE() {
                return doccode;
            }

            /**
             * Define el valor de la propiedad doccode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDOCCODE(String value) {
                this.doccode = value;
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
     *         <element name="AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "amt",
        "amtnam",
        "drftslno"
    })
    public static class DraftDetails {

        @XmlElement(name = "AMT")
        protected BigDecimal amt;
        @XmlElement(name = "AMTNAM")
        protected String amtnam;
        @XmlElement(name = "DRFTSLNO")
        protected BigDecimal drftslno;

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
     *         <element name="DRFTSLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRFTTNR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CRDAYSFRM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAWEE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUCO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUCOMPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUPOLCYNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRAFT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DRAFT_PCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSURANCE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OPEN_POLICY_FLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICY_UTILIZATION_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TELEX_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAREHOUSE_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "crdaysfrm",
        "addrs1",
        "addrs2",
        "addrs3",
        "drawee",
        "insuco",
        "insucompcd",
        "insupolcyno",
        "draftamt",
        "draftpct",
        "insuranceamount",
        "openpolicyflag",
        "policyutilizationamt",
        "telexaddress",
        "warehouseaddress"
    })
    public static class Drafts {

        @XmlElement(name = "DRFTSLNO")
        protected BigDecimal drftslno;
        @XmlElement(name = "DRFTTNR")
        protected BigDecimal drfttnr;
        @XmlElement(name = "CRDAYSFRM")
        protected String crdaysfrm;
        @XmlElement(name = "ADDRS1")
        protected String addrs1;
        @XmlElement(name = "ADDRS2")
        protected String addrs2;
        @XmlElement(name = "ADDRS3")
        protected String addrs3;
        @XmlElement(name = "DRAWEE")
        protected String drawee;
        @XmlElement(name = "INSUCO")
        protected String insuco;
        @XmlElement(name = "INSUCOMPCD")
        protected String insucompcd;
        @XmlElement(name = "INSUPOLCYNO")
        protected String insupolcyno;
        @XmlElement(name = "DRAFT_AMT")
        protected BigDecimal draftamt;
        @XmlElement(name = "DRAFT_PCT")
        protected BigDecimal draftpct;
        @XmlElement(name = "INSURANCE_AMOUNT")
        protected BigDecimal insuranceamount;
        @XmlElement(name = "OPEN_POLICY_FLAG")
        protected String openpolicyflag;
        @XmlElement(name = "POLICY_UTILIZATION_AMT")
        protected BigDecimal policyutilizationamt;
        @XmlElement(name = "TELEX_ADDRESS")
        protected String telexaddress;
        @XmlElement(name = "WAREHOUSE_ADDRESS")
        protected String warehouseaddress;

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
         * Obtiene el valor de la propiedad insuranceamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSURANCEAMOUNT() {
            return insuranceamount;
        }

        /**
         * Define el valor de la propiedad insuranceamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSURANCEAMOUNT(BigDecimal value) {
            this.insuranceamount = value;
        }

        /**
         * Obtiene el valor de la propiedad openpolicyflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOPENPOLICYFLAG() {
            return openpolicyflag;
        }

        /**
         * Define el valor de la propiedad openpolicyflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOPENPOLICYFLAG(String value) {
            this.openpolicyflag = value;
        }

        /**
         * Obtiene el valor de la propiedad policyutilizationamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPOLICYUTILIZATIONAMT() {
            return policyutilizationamt;
        }

        /**
         * Define el valor de la propiedad policyutilizationamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPOLICYUTILIZATIONAMT(BigDecimal value) {
            this.policyutilizationamt = value;
        }

        /**
         * Obtiene el valor de la propiedad telexaddress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEXADDRESS() {
            return telexaddress;
        }

        /**
         * Define el valor de la propiedad telexaddress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEXADDRESS(String value) {
            this.telexaddress = value;
        }

        /**
         * Obtiene el valor de la propiedad warehouseaddress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAREHOUSEADDRESS() {
            return warehouseaddress;
        }

        /**
         * Define el valor de la propiedad warehouseaddress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAREHOUSEADDRESS(String value) {
            this.warehouseaddress = value;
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
     *         <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "chgreqd",
        "medium",
        "msgtype",
        "partyid",
        "partyname",
        "partytype",
        "priority",
        "suppress"
    })
    public static class EventAdvices {

        @XmlElement(name = "CHG_REQD")
        protected String chgreqd;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "MSG_TYPE")
        protected String msgtype;
        @XmlElement(name = "PARTY_ID")
        protected String partyid;
        @XmlElement(name = "PARTY_NAME")
        protected String partyname;
        @XmlElement(name = "PARTY_TYPE")
        protected String partytype;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "SUPPRESS")
        protected String suppress;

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
     *         <element name="FFT_INS_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MESG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fftinsslno",
        "mesgtype"
    })
    public static class Ffts {

        @XmlElement(name = "FFTINSCD")
        protected String fftinscd;
        @XmlElement(name = "FFTINSDESC")
        protected String fftinsdesc;
        @XmlElement(name = "FFT_INS_SL_NO")
        protected BigDecimal fftinsslno;
        @XmlElement(name = "MESG_TYPE")
        protected String mesgtype;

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
         * Obtiene el valor de la propiedad fftinsslno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFFTINSSLNO() {
            return fftinsslno;
        }

        /**
         * Define el valor de la propiedad fftinsslno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFFTINSSLNO(BigDecimal value) {
            this.fftinsslno = value;
        }

        /**
         * Obtiene el valor de la propiedad mesgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMESGTYPE() {
            return mesgtype;
        }

        /**
         * Define el valor de la propiedad mesgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMESGTYPE(String value) {
            this.mesgtype = value;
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
     *         <element name="NO_OF_UNITS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRICE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="GOODSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "noofunits",
        "priceperunit",
        "goodsdesc",
        "ccy"
    })
    public static class Goods {

        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;
        @XmlElement(name = "NO_OF_UNITS")
        protected BigDecimal noofunits;
        @XmlElement(name = "PRICE_PER_UNIT")
        protected BigDecimal priceperunit;
        @XmlElement(name = "GOODSDESC")
        protected String goodsdesc;
        @XmlElement(name = "CCY")
        protected String ccy;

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
     *         <element name="AMOUNT_TAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKAGE_PERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKED_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTY_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "customerno",
        "eventseqno",
        "liabnum",
        "limitamount",
        "linkagepercentage",
        "linkagetype",
        "linkedrefno",
        "partytype"
    })
    public static class LimitsDetail {

        @XmlElement(name = "AMOUNT_TAG")
        protected String amounttag;
        @XmlElement(name = "CUSTOMER_NO")
        protected String customerno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "LIABNUM")
        protected String liabnum;
        @XmlElement(name = "LIMIT_AMOUNT")
        protected BigDecimal limitamount;
        @XmlElement(name = "LINKAGE_PERCENTAGE")
        protected BigDecimal linkagepercentage;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKED_REF_NO")
        protected String linkedrefno;
        @XmlElement(name = "PARTY_TYPE")
        protected String partytype;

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
         * Obtiene el valor de la propiedad customerno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTOMERNO() {
            return customerno;
        }

        /**
         * Define el valor de la propiedad customerno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTOMERNO(String value) {
            this.customerno = value;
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
         * Obtiene el valor de la propiedad liabnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABNUM() {
            return liabnum;
        }

        /**
         * Define el valor de la propiedad liabnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABNUM(String value) {
            this.liabnum = value;
        }

        /**
         * Obtiene el valor de la propiedad limitamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIMITAMOUNT() {
            return limitamount;
        }

        /**
         * Define el valor de la propiedad limitamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIMITAMOUNT(BigDecimal value) {
            this.limitamount = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagepercentage.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAGEPERCENTAGE() {
            return linkagepercentage;
        }

        /**
         * Define el valor de la propiedad linkagepercentage.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAGEPERCENTAGE(BigDecimal value) {
            this.linkagepercentage = value;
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
     *         <element name="MEDADDR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "medaddr",
        "medtyp"
    })
    public static class OtherAddresses {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "MEDADDR")
        protected String medaddr;
        @XmlElement(name = "MEDTYP")
        protected String medtyp;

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
     *         <element name="CIFIDNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TF_CUSREFNUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "cifidnt",
        "countrycode",
        "custname",
        "custaddlin1",
        "custaddlin2",
        "custaddlin3",
        "custaddlin4",
        "custrefdate",
        "tfcusrefnum",
        "langcd",
        "prtytyp"
    })
    public static class Parties {

        @XmlElement(name = "CIFIDNT")
        protected String cifidnt;
        @XmlElement(name = "COUNTRY_CODE")
        protected String countrycode;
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
        @XmlElement(name = "CUSTREFDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdate;
        @XmlElement(name = "TF_CUSREFNUM")
        protected String tfcusrefnum;
        @XmlElement(name = "LANGCD")
        protected String langcd;
        @XmlElement(name = "PRTYTYP")
        protected String prtytyp;

        /**
         * Obtiene el valor de la propiedad cifidnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCIFIDNT() {
            return cifidnt;
        }

        /**
         * Define el valor de la propiedad cifidnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCIFIDNT(String value) {
            this.cifidnt = value;
        }

        /**
         * Obtiene el valor de la propiedad countrycode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRYCODE() {
            return countrycode;
        }

        /**
         * Define el valor de la propiedad countrycode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRYCODE(String value) {
            this.countrycode = value;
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
         * Obtiene el valor de la propiedad tfcusrefnum.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTFCUSREFNUM() {
            return tfcusrefnum;
        }

        /**
         * Define el valor de la propiedad tfcusrefnum.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTFCUSREFNUM(String value) {
            this.tfcusrefnum = value;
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
     *         <element name="LATSHIPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="PARTIALSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORTDISCHARGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PORTLOADING" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPMNTDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPPERD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOPLACE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSSHPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SHPDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ANSPORT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSPORTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANS_SHIPMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "latshipdt",
        "partialshpmnt",
        "portdischarge",
        "portloading",
        "shpmntdet",
        "shpperd",
        "toplace",
        "transshpmnt",
        "shpdays",
        "ansportdetails",
        "transportmode",
        "transshipmentdetails"
    })
    public static class Shipment {

        @XmlElement(name = "FROMPALCE")
        protected String frompalce;
        @XmlElement(name = "LATSHIPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latshipdt;
        @XmlElement(name = "PARTIALSHPMNT")
        protected String partialshpmnt;
        @XmlElement(name = "PORTDISCHARGE")
        protected String portdischarge;
        @XmlElement(name = "PORTLOADING")
        protected String portloading;
        @XmlElement(name = "SHPMNTDET")
        protected String shpmntdet;
        @XmlElement(name = "SHPPERD")
        protected String shpperd;
        @XmlElement(name = "TOPLACE")
        protected String toplace;
        @XmlElement(name = "TRANSSHPMNT")
        protected String transshpmnt;
        @XmlElement(name = "SHPDAYS")
        protected BigDecimal shpdays;
        @XmlElement(name = "ANSPORT_DETAILS")
        protected String ansportdetails;
        @XmlElement(name = "TRANSPORTMODE")
        protected String transportmode;
        @XmlElement(name = "TRANS_SHIPMENT_DETAILS")
        protected String transshipmentdetails;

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
         * Obtiene el valor de la propiedad ansportdetails.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getANSPORTDETAILS() {
            return ansportdetails;
        }

        /**
         * Define el valor de la propiedad ansportdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setANSPORTDETAILS(String value) {
            this.ansportdetails = value;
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
         * Obtiene el valor de la propiedad transshipmentdetails.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSSHIPMENTDETAILS() {
            return transshipmentdetails;
        }

        /**
         * Define el valor de la propiedad transshipmentdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSSHIPMENTDETAILS(String value) {
            this.transshipmentdetails = value;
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
     *         <element name="TRANS_SHIPMENT_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "transshipmentdetails",
        "conditionsforrecvbank"
    })
    public static class SplpymtConditions {

        @XmlElement(name = "TRANS_SHIPMENT_DETAILS")
        protected String transshipmentdetails;
        @XmlElement(name = "CONDITIONS_FOR_RECVBANK")
        protected String conditionsforrecvbank;

        /**
         * Obtiene el valor de la propiedad transshipmentdetails.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSSHIPMENTDETAILS() {
            return transshipmentdetails;
        }

        /**
         * Define el valor de la propiedad transshipmentdetails.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSSHIPMENTDETAILS(String value) {
            this.transshipmentdetails = value;
        }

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
     *         <element name="TERMS_CONDITIONS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TERMS_SL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNDERTAKING_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "termsslno",
        "undertakingtype"
    })
    public static class TermsConditions {

        @XmlElement(name = "TERMS_CONDITIONS")
        protected String termsconditions;
        @XmlElement(name = "TERMS_SL_NO")
        protected BigDecimal termsslno;
        @XmlElement(name = "UNDERTAKING_TYPE")
        protected String undertakingtype;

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
         * Obtiene el valor de la propiedad termsslno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTERMSSLNO() {
            return termsslno;
        }

        /**
         * Define el valor de la propiedad termsslno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTERMSSLNO(BigDecimal value) {
            this.termsslno = value;
        }

        /**
         * Obtiene el valor de la propiedad undertakingtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNDERTAKINGTYPE() {
            return undertakingtype;
        }

        /**
         * Define el valor de la propiedad undertakingtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNDERTAKINGTYPE(String value) {
            this.undertakingtype = value;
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
     *         <element name="REQRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACERDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LASTTRACDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MAXTRACER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STARTDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TEMPLATE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRACERPRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "reqrd",
        "tracercd",
        "tracerdesc",
        "lasttracdt",
        "maxtracer",
        "startdays",
        "freq",
        "medium",
        "templateid",
        "tracerprty"
    })
    public static class Tracers {

        @XmlElement(name = "REQRD")
        protected String reqrd;
        @XmlElement(name = "TRACERCD")
        protected String tracercd;
        @XmlElement(name = "TRACERDESC")
        protected String tracerdesc;
        @XmlElement(name = "LASTTRACDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar lasttracdt;
        @XmlElement(name = "MAXTRACER")
        protected BigDecimal maxtracer;
        @XmlElement(name = "STARTDAYS")
        protected BigDecimal startdays;
        @XmlElement(name = "FREQ")
        protected BigDecimal freq;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "TEMPLATE_ID")
        protected String templateid;
        @XmlElement(name = "TRACERPRTY")
        protected String tracerprty;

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
         * Obtiene el valor de la propiedad tracercd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACERCD() {
            return tracercd;
        }

        /**
         * Define el valor de la propiedad tracercd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACERCD(String value) {
            this.tracercd = value;
        }

        /**
         * Obtiene el valor de la propiedad tracerdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRACERDESC() {
            return tracerdesc;
        }

        /**
         * Define el valor de la propiedad tracerdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRACERDESC(String value) {
            this.tracerdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad lasttracdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLASTTRACDT() {
            return lasttracdt;
        }

        /**
         * Define el valor de la propiedad lasttracdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLASTTRACDT(XMLGregorianCalendar value) {
            this.lasttracdt = value;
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
         * Obtiene el valor de la propiedad startdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTARTDAYS() {
            return startdays;
        }

        /**
         * Define el valor de la propiedad startdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTARTDAYS(BigDecimal value) {
            this.startdays = value;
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
     *         <element name="FROMLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOLCREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEW_EXP_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="NEWLATSHIPMENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TRANSFER_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="AUTH_STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fromlcref",
        "tolcref",
        "newexpdt",
        "newlatshipmentdt",
        "transferamt",
        "transferdate",
        "authstatus"
    })
    public static class TransferDetails {

        @XmlElement(name = "FROMLCREF")
        protected String fromlcref;
        @XmlElement(name = "TOLCREF")
        protected String tolcref;
        @XmlElement(name = "NEW_EXP_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar newexpdt;
        @XmlElement(name = "NEWLATSHIPMENTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar newlatshipmentdt;
        @XmlElement(name = "TRANSFER_AMT")
        protected BigDecimal transferamt;
        @XmlElement(name = "TRANSFER_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar transferdate;
        @XmlElement(name = "AUTH_STATUS")
        protected String authstatus;

        /**
         * Obtiene el valor de la propiedad fromlcref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFROMLCREF() {
            return fromlcref;
        }

        /**
         * Define el valor de la propiedad fromlcref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFROMLCREF(String value) {
            this.fromlcref = value;
        }

        /**
         * Obtiene el valor de la propiedad tolcref.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOLCREF() {
            return tolcref;
        }

        /**
         * Define el valor de la propiedad tolcref.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOLCREF(String value) {
            this.tolcref = value;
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
         * Obtiene el valor de la propiedad transferamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTRANSFERAMT() {
            return transferamt;
        }

        /**
         * Define el valor de la propiedad transferamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTRANSFERAMT(BigDecimal value) {
            this.transferamt = value;
        }

        /**
         * Obtiene el valor de la propiedad transferdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTRANSFERDATE() {
            return transferdate;
        }

        /**
         * Define el valor de la propiedad transferdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTRANSFERDATE(XMLGregorianCalendar value) {
            this.transferdate = value;
        }

        /**
         * Obtiene el valor de la propiedad authstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTHSTATUS() {
            return authstatus;
        }

        /**
         * Define el valor de la propiedad authstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTHSTATUS(String value) {
            this.authstatus = value;
        }

    }

}
