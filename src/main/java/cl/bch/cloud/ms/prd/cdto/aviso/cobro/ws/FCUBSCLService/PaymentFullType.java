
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
 * <p>Clase Java para Payment-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Payment-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACTNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LNBRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXECDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LMTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RSLVVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="INSTPMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COLAGNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMTEXCESS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RECOMPBAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERDTSTMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLOSE_RVLNG_LOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVMAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVMAKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REVCHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVCHECKERDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TOTAL_PRIN_OUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CUSTOMERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROD_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="INTEREST_PAYBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PAYMNTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NETNEGAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ALLOCATE_AT_ONCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXTERNALREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REVREASONCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LIQDWOFFLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFINACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRACBALCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UPLDSRC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="REVTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Settelments" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RVRSD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLMOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LONCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENDPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTRACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXTRACCNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECTORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORGNLRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATEDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATIONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REM_ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SETTLEMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CGNEWTWORKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Compstld" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMOCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="Compsummary" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CPMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTOVRDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTNTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTPAIDLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Penalrates" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UDENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Chklist" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Rmk" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RMK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RMK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udffld" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DESCCHARFLD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCCHARFLD49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Udfval" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNUM1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDNUM20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FLDDT1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDDT9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Reverse" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RVRSD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLMOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REVREASONCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REVREASONDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Total" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAL_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_ADJUSTED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOT_AMT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL_AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTNOTDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTPAIDLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTWAIVEDLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMTCAPLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Col-Link" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKED_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OVERALL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COLLATERAL_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="HAIRCUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKED_AMOUNT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKED_PERCENT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UTIL_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="REINSTATE_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UTIL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AUTO_CLOSE_COLLATERAL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABILITY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Swift-Settlement" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Compbal" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Suppress" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "Payment-Full-Type", propOrder = {
    "actno",
    "lnbrn",
    "esn",
    "valdt",
    "execdt",
    "lmtdt",
    "custid",
    "rslvval",
    "instpmt",
    "colagnt",
    "amtexcess",
    "ccy",
    "recompbas",
    "makerid",
    "makerdtstamp",
    "checkerid",
    "checkerdtstmp",
    "txnstat",
    "authstat",
    "closervlngloan",
    "revmaker",
    "revmakerdtstamp",
    "revcheckerid",
    "revcheckerdtstamp",
    "totalprinout",
    "customername",
    "proddesc",
    "productcode",
    "interestpayback",
    "paymntyp",
    "netnegamt",
    "allocateatonce",
    "externalrefno",
    "revreasoncode",
    "liqdwoffloan",
    "refinacno",
    "curracbalchk",
    "altaccno",
    "duedate",
    "upldsrc",
    "matdt",
    "revtxnid",
    "settelments",
    "compsummary",
    "penalrates",
    "chklist",
    "rmk",
    "udffld",
    "udfval",
    "reverse",
    "total",
    "colLink",
    "clvwsAccountUdfDat",
    "clvwsAccountUdfNum",
    "clvwsAccountUdfChar",
    "advices",
    "swiftSettlement",
    "compbal",
    "suppress"
})
public class PaymentFullType {

    @XmlElement(name = "ACTNO", required = true)
    protected String actno;
    @XmlElement(name = "LNBRN", required = true)
    protected String lnbrn;
    @XmlElement(name = "ESN", required = true)
    protected BigDecimal esn;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "EXECDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar execdt;
    @XmlElement(name = "LMTDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar lmtdt;
    @XmlElement(name = "CUSTID")
    protected String custid;
    @XmlElement(name = "RSLVVAL")
    protected BigDecimal rslvval;
    @XmlElement(name = "INSTPMT")
    protected String instpmt;
    @XmlElement(name = "COLAGNT")
    protected String colagnt;
    @XmlElement(name = "AMTEXCESS")
    protected BigDecimal amtexcess;
    @XmlElement(name = "CCY")
    protected String ccy;
    @XmlElement(name = "RECOMPBAS")
    protected String recompbas;
    @XmlElement(name = "MAKERID")
    protected String makerid;
    @XmlElement(name = "MAKERDTSTAMP")
    protected String makerdtstamp;
    @XmlElement(name = "CHECKERID")
    protected String checkerid;
    @XmlElement(name = "CHECKERDTSTMP")
    protected String checkerdtstmp;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "CLOSE_RVLNG_LOAN")
    protected String closervlngloan;
    @XmlElement(name = "REVMAKER")
    protected String revmaker;
    @XmlElement(name = "REVMAKERDTSTAMP")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar revmakerdtstamp;
    @XmlElement(name = "REVCHECKERID")
    protected String revcheckerid;
    @XmlElement(name = "REVCHECKERDTSTAMP")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar revcheckerdtstamp;
    @XmlElement(name = "TOTAL_PRIN_OUT")
    protected BigDecimal totalprinout;
    @XmlElement(name = "CUSTOMERNAME")
    protected String customername;
    @XmlElement(name = "PROD_DESC")
    protected String proddesc;
    @XmlElement(name = "PRODUCT_CODE")
    protected String productcode;
    @XmlElement(name = "INTEREST_PAYBACK")
    protected String interestpayback;
    @XmlElement(name = "PAYMNTYP")
    protected String paymntyp;
    @XmlElement(name = "NETNEGAMT")
    protected BigDecimal netnegamt;
    @XmlElement(name = "ALLOCATE_AT_ONCE")
    protected String allocateatonce;
    @XmlElement(name = "EXTERNALREFNO")
    protected String externalrefno;
    @XmlElement(name = "REVREASONCODE")
    protected String revreasoncode;
    @XmlElement(name = "LIQDWOFFLOAN")
    protected String liqdwoffloan;
    @XmlElement(name = "REFINACNO")
    protected String refinacno;
    @XmlElement(name = "CURRACBALCHK")
    protected String curracbalchk;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "DUEDATE")
    protected String duedate;
    @XmlElement(name = "UPLDSRC")
    protected String upldsrc;
    @XmlElement(name = "MATDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar matdt;
    @XmlElement(name = "REVTXNID")
    protected String revtxnid;
    @XmlElement(name = "Settelments")
    protected List<PaymentFullType.Settelments> settelments;
    @XmlElement(name = "Compsummary")
    protected List<PaymentFullType.Compsummary> compsummary;
    @XmlElement(name = "Penalrates")
    protected List<PaymentFullType.Penalrates> penalrates;
    @XmlElement(name = "Chklist")
    protected List<PaymentFullType.Chklist> chklist;
    @XmlElement(name = "Rmk")
    protected PaymentFullType.Rmk rmk;
    @XmlElement(name = "Udffld")
    protected PaymentFullType.Udffld udffld;
    @XmlElement(name = "Udfval")
    protected PaymentFullType.Udfval udfval;
    @XmlElement(name = "Reverse")
    protected List<PaymentFullType.Reverse> reverse;
    @XmlElement(name = "Total")
    protected List<PaymentFullType.Total> total;
    @XmlElement(name = "Col-Link")
    protected List<PaymentFullType.ColLink> colLink;
    @XmlElement(name = "Clvws-Account-Udf-Dat")
    protected List<PaymentFullType.ClvwsAccountUdfDat> clvwsAccountUdfDat;
    @XmlElement(name = "Clvws-Account-Udf-Num")
    protected List<PaymentFullType.ClvwsAccountUdfNum> clvwsAccountUdfNum;
    @XmlElement(name = "Clvws-Account-Udf-Char")
    protected List<PaymentFullType.ClvwsAccountUdfChar> clvwsAccountUdfChar;
    @XmlElement(name = "Advices")
    protected List<PaymentFullType.Advices> advices;
    @XmlElement(name = "Swift-Settlement")
    protected PaymentFullType.SwiftSettlement swiftSettlement;
    @XmlElement(name = "Compbal")
    protected List<PaymentFullType.Compbal> compbal;
    @XmlElement(name = "Suppress")
    protected List<PaymentFullType.Suppress> suppress;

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
     * Obtiene el valor de la propiedad lnbrn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLNBRN() {
        return lnbrn;
    }

    /**
     * Define el valor de la propiedad lnbrn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLNBRN(String value) {
        this.lnbrn = value;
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
     * Obtiene el valor de la propiedad lmtdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLMTDT() {
        return lmtdt;
    }

    /**
     * Define el valor de la propiedad lmtdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLMTDT(XMLGregorianCalendar value) {
        this.lmtdt = value;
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
     * Obtiene el valor de la propiedad rslvval.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRSLVVAL() {
        return rslvval;
    }

    /**
     * Define el valor de la propiedad rslvval.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRSLVVAL(BigDecimal value) {
        this.rslvval = value;
    }

    /**
     * Obtiene el valor de la propiedad instpmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINSTPMT() {
        return instpmt;
    }

    /**
     * Define el valor de la propiedad instpmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINSTPMT(String value) {
        this.instpmt = value;
    }

    /**
     * Obtiene el valor de la propiedad colagnt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOLAGNT() {
        return colagnt;
    }

    /**
     * Define el valor de la propiedad colagnt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOLAGNT(String value) {
        this.colagnt = value;
    }

    /**
     * Obtiene el valor de la propiedad amtexcess.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTEXCESS() {
        return amtexcess;
    }

    /**
     * Define el valor de la propiedad amtexcess.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTEXCESS(BigDecimal value) {
        this.amtexcess = value;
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
     * Obtiene el valor de la propiedad recompbas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRECOMPBAS() {
        return recompbas;
    }

    /**
     * Define el valor de la propiedad recompbas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRECOMPBAS(String value) {
        this.recompbas = value;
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
     * Obtiene el valor de la propiedad checkerdtstmp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERDTSTMP() {
        return checkerdtstmp;
    }

    /**
     * Define el valor de la propiedad checkerdtstmp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERDTSTMP(String value) {
        this.checkerdtstmp = value;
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
     * Obtiene el valor de la propiedad closervlngloan.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCLOSERVLNGLOAN() {
        return closervlngloan;
    }

    /**
     * Define el valor de la propiedad closervlngloan.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCLOSERVLNGLOAN(String value) {
        this.closervlngloan = value;
    }

    /**
     * Obtiene el valor de la propiedad revmaker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVMAKER() {
        return revmaker;
    }

    /**
     * Define el valor de la propiedad revmaker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVMAKER(String value) {
        this.revmaker = value;
    }

    /**
     * Obtiene el valor de la propiedad revmakerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getREVMAKERDTSTAMP() {
        return revmakerdtstamp;
    }

    /**
     * Define el valor de la propiedad revmakerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setREVMAKERDTSTAMP(XMLGregorianCalendar value) {
        this.revmakerdtstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad revcheckerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVCHECKERID() {
        return revcheckerid;
    }

    /**
     * Define el valor de la propiedad revcheckerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVCHECKERID(String value) {
        this.revcheckerid = value;
    }

    /**
     * Obtiene el valor de la propiedad revcheckerdtstamp.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getREVCHECKERDTSTAMP() {
        return revcheckerdtstamp;
    }

    /**
     * Define el valor de la propiedad revcheckerdtstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setREVCHECKERDTSTAMP(XMLGregorianCalendar value) {
        this.revcheckerdtstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad totalprinout.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTOTALPRINOUT() {
        return totalprinout;
    }

    /**
     * Define el valor de la propiedad totalprinout.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTOTALPRINOUT(BigDecimal value) {
        this.totalprinout = value;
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
     * Obtiene el valor de la propiedad interestpayback.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTERESTPAYBACK() {
        return interestpayback;
    }

    /**
     * Define el valor de la propiedad interestpayback.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTERESTPAYBACK(String value) {
        this.interestpayback = value;
    }

    /**
     * Obtiene el valor de la propiedad paymntyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAYMNTYP() {
        return paymntyp;
    }

    /**
     * Define el valor de la propiedad paymntyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAYMNTYP(String value) {
        this.paymntyp = value;
    }

    /**
     * Obtiene el valor de la propiedad netnegamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNETNEGAMT() {
        return netnegamt;
    }

    /**
     * Define el valor de la propiedad netnegamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNETNEGAMT(BigDecimal value) {
        this.netnegamt = value;
    }

    /**
     * Obtiene el valor de la propiedad allocateatonce.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALLOCATEATONCE() {
        return allocateatonce;
    }

    /**
     * Define el valor de la propiedad allocateatonce.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALLOCATEATONCE(String value) {
        this.allocateatonce = value;
    }

    /**
     * Obtiene el valor de la propiedad externalrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTERNALREFNO() {
        return externalrefno;
    }

    /**
     * Define el valor de la propiedad externalrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTERNALREFNO(String value) {
        this.externalrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad revreasoncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVREASONCODE() {
        return revreasoncode;
    }

    /**
     * Define el valor de la propiedad revreasoncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVREASONCODE(String value) {
        this.revreasoncode = value;
    }

    /**
     * Obtiene el valor de la propiedad liqdwoffloan.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLIQDWOFFLOAN() {
        return liqdwoffloan;
    }

    /**
     * Define el valor de la propiedad liqdwoffloan.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLIQDWOFFLOAN(String value) {
        this.liqdwoffloan = value;
    }

    /**
     * Obtiene el valor de la propiedad refinacno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFINACNO() {
        return refinacno;
    }

    /**
     * Define el valor de la propiedad refinacno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFINACNO(String value) {
        this.refinacno = value;
    }

    /**
     * Obtiene el valor de la propiedad curracbalchk.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRACBALCHK() {
        return curracbalchk;
    }

    /**
     * Define el valor de la propiedad curracbalchk.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRACBALCHK(String value) {
        this.curracbalchk = value;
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
     * Obtiene el valor de la propiedad duedate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDUEDATE() {
        return duedate;
    }

    /**
     * Define el valor de la propiedad duedate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDUEDATE(String value) {
        this.duedate = value;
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
     * Obtiene el valor de la propiedad revtxnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREVTXNID() {
        return revtxnid;
    }

    /**
     * Define el valor de la propiedad revtxnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREVTXNID(String value) {
        this.revtxnid = value;
    }

    /**
     * Gets the value of the settelments property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the settelments property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSettelments().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Settelments }
     * 
     * 
     * @return
     *     The value of the settelments property.
     */
    public List<PaymentFullType.Settelments> getSettelments() {
        if (settelments == null) {
            settelments = new ArrayList<>();
        }
        return this.settelments;
    }

    /**
     * Gets the value of the compsummary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the compsummary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCompsummary().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Compsummary }
     * 
     * 
     * @return
     *     The value of the compsummary property.
     */
    public List<PaymentFullType.Compsummary> getCompsummary() {
        if (compsummary == null) {
            compsummary = new ArrayList<>();
        }
        return this.compsummary;
    }

    /**
     * Gets the value of the penalrates property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the penalrates property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPenalrates().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Penalrates }
     * 
     * 
     * @return
     *     The value of the penalrates property.
     */
    public List<PaymentFullType.Penalrates> getPenalrates() {
        if (penalrates == null) {
            penalrates = new ArrayList<>();
        }
        return this.penalrates;
    }

    /**
     * Gets the value of the chklist property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the chklist property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChklist().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Chklist }
     * 
     * 
     * @return
     *     The value of the chklist property.
     */
    public List<PaymentFullType.Chklist> getChklist() {
        if (chklist == null) {
            chklist = new ArrayList<>();
        }
        return this.chklist;
    }

    /**
     * Obtiene el valor de la propiedad rmk.
     * 
     * @return
     *     possible object is
     *     {@link PaymentFullType.Rmk }
     *     
     */
    public PaymentFullType.Rmk getRmk() {
        return rmk;
    }

    /**
     * Define el valor de la propiedad rmk.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentFullType.Rmk }
     *     
     */
    public void setRmk(PaymentFullType.Rmk value) {
        this.rmk = value;
    }

    /**
     * Obtiene el valor de la propiedad udffld.
     * 
     * @return
     *     possible object is
     *     {@link PaymentFullType.Udffld }
     *     
     */
    public PaymentFullType.Udffld getUdffld() {
        return udffld;
    }

    /**
     * Define el valor de la propiedad udffld.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentFullType.Udffld }
     *     
     */
    public void setUdffld(PaymentFullType.Udffld value) {
        this.udffld = value;
    }

    /**
     * Obtiene el valor de la propiedad udfval.
     * 
     * @return
     *     possible object is
     *     {@link PaymentFullType.Udfval }
     *     
     */
    public PaymentFullType.Udfval getUdfval() {
        return udfval;
    }

    /**
     * Define el valor de la propiedad udfval.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentFullType.Udfval }
     *     
     */
    public void setUdfval(PaymentFullType.Udfval value) {
        this.udfval = value;
    }

    /**
     * Gets the value of the reverse property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the reverse property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getReverse().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Reverse }
     * 
     * 
     * @return
     *     The value of the reverse property.
     */
    public List<PaymentFullType.Reverse> getReverse() {
        if (reverse == null) {
            reverse = new ArrayList<>();
        }
        return this.reverse;
    }

    /**
     * Gets the value of the total property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the total property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTotal().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Total }
     * 
     * 
     * @return
     *     The value of the total property.
     */
    public List<PaymentFullType.Total> getTotal() {
        if (total == null) {
            total = new ArrayList<>();
        }
        return this.total;
    }

    /**
     * Gets the value of the colLink property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the colLink property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getColLink().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.ColLink }
     * 
     * 
     * @return
     *     The value of the colLink property.
     */
    public List<PaymentFullType.ColLink> getColLink() {
        if (colLink == null) {
            colLink = new ArrayList<>();
        }
        return this.colLink;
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
     * {@link PaymentFullType.ClvwsAccountUdfDat }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfDat property.
     */
    public List<PaymentFullType.ClvwsAccountUdfDat> getClvwsAccountUdfDat() {
        if (clvwsAccountUdfDat == null) {
            clvwsAccountUdfDat = new ArrayList<>();
        }
        return this.clvwsAccountUdfDat;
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
     * {@link PaymentFullType.ClvwsAccountUdfNum }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfNum property.
     */
    public List<PaymentFullType.ClvwsAccountUdfNum> getClvwsAccountUdfNum() {
        if (clvwsAccountUdfNum == null) {
            clvwsAccountUdfNum = new ArrayList<>();
        }
        return this.clvwsAccountUdfNum;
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
     * {@link PaymentFullType.ClvwsAccountUdfChar }
     * 
     * 
     * @return
     *     The value of the clvwsAccountUdfChar property.
     */
    public List<PaymentFullType.ClvwsAccountUdfChar> getClvwsAccountUdfChar() {
        if (clvwsAccountUdfChar == null) {
            clvwsAccountUdfChar = new ArrayList<>();
        }
        return this.clvwsAccountUdfChar;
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
     * {@link PaymentFullType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<PaymentFullType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Obtiene el valor de la propiedad swiftSettlement.
     * 
     * @return
     *     possible object is
     *     {@link PaymentFullType.SwiftSettlement }
     *     
     */
    public PaymentFullType.SwiftSettlement getSwiftSettlement() {
        return swiftSettlement;
    }

    /**
     * Define el valor de la propiedad swiftSettlement.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentFullType.SwiftSettlement }
     *     
     */
    public void setSwiftSettlement(PaymentFullType.SwiftSettlement value) {
        this.swiftSettlement = value;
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
     *    getCompbal().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Compbal }
     * 
     * 
     * @return
     *     The value of the compbal property.
     */
    public List<PaymentFullType.Compbal> getCompbal() {
        if (compbal == null) {
            compbal = new ArrayList<>();
        }
        return this.compbal;
    }

    /**
     * Gets the value of the suppress property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the suppress property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSuppress().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentFullType.Suppress }
     * 
     * 
     * @return
     *     The value of the suppress property.
     */
    public List<PaymentFullType.Suppress> getSuppress() {
        if (suppress == null) {
            suppress = new ArrayList<>();
        }
        return this.suppress;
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
     *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlElement(name = "MSG_TYPE", required = true)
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
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHKED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "chked"
    })
    public static class Chklist {

        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "CHKED")
        protected String chked;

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
         * Obtiene el valor de la propiedad chked.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHKED() {
            return chked;
        }

        /**
         * Define el valor de la propiedad chked.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHKED(String value) {
            this.chked = value;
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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname",
        "acdescr"
    })
    public static class ClvwsAccountUdfChar {

        @XmlElement(name = "FIELD_VALUE")
        protected String fieldvalue;
        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "ACDESCR")
        protected String acdescr;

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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "fieldvalue",
        "fldname"
    })
    public static class ClvwsAccountUdfDat {

        @XmlElement(name = "FIELD_VALUE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fieldvalue;
        @XmlElement(name = "FLDNAME")
        protected String fldname;

        /**
         * Obtiene el valor de la propiedad fieldvalue.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIELDVALUE() {
            return fieldvalue;
        }

        /**
         * Define el valor de la propiedad fieldvalue.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIELDVALUE(XMLGregorianCalendar value) {
            this.fieldvalue = value;
        }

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
     *         <element name="FIELD_VALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACDESCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldname",
        "acdescr"
    })
    public static class ClvwsAccountUdfNum {

        @XmlElement(name = "FIELD_VALUE")
        protected BigDecimal fieldvalue;
        @XmlElement(name = "FLDNAME")
        protected String fldname;
        @XmlElement(name = "ACDESCR")
        protected String acdescr;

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
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKED_REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCRIPTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OVERALL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COLLATERAL_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="HAIRCUT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIMIT_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKED_AMOUNT1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKED_PERCENT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UTIL_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REINSTATE_ORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UTIL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AUTO_CLOSE_COLLATERAL1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABILITY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "linkagetype",
        "linkedreferenceno",
        "description",
        "linkagebranch",
        "linkagecurrency",
        "overallamount",
        "collateralcategory",
        "haircut",
        "limitamount",
        "linkedamount1",
        "linkedpercentnumber",
        "utilorder",
        "reinstateorder",
        "utilamount",
        "autoclosecollateral1",
        "liabilityno"
    })
    public static class ColLink {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKED_REFERENCE_NO")
        protected String linkedreferenceno;
        @XmlElement(name = "DESCRIPTION")
        protected String description;
        @XmlElement(name = "LINKAGE_BRANCH")
        protected String linkagebranch;
        @XmlElement(name = "LINKAGE_CURRENCY")
        protected String linkagecurrency;
        @XmlElement(name = "OVERALL_AMOUNT")
        protected BigDecimal overallamount;
        @XmlElement(name = "COLLATERAL_CATEGORY")
        protected BigDecimal collateralcategory;
        @XmlElement(name = "HAIRCUT")
        protected BigDecimal haircut;
        @XmlElement(name = "LIMIT_AMOUNT")
        protected BigDecimal limitamount;
        @XmlElement(name = "LINKED_AMOUNT1")
        protected BigDecimal linkedamount1;
        @XmlElement(name = "LINKED_PERCENT_NUMBER")
        protected BigDecimal linkedpercentnumber;
        @XmlElement(name = "UTIL_ORDER")
        protected BigDecimal utilorder;
        @XmlElement(name = "REINSTATE_ORDER")
        protected BigDecimal reinstateorder;
        @XmlElement(name = "UTIL_AMOUNT")
        protected BigDecimal utilamount;
        @XmlElement(name = "AUTO_CLOSE_COLLATERAL1")
        protected String autoclosecollateral1;
        @XmlElement(name = "LIABILITY_NO")
        protected String liabilityno;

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
         * Obtiene el valor de la propiedad linkedreferenceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFERENCENO() {
            return linkedreferenceno;
        }

        /**
         * Define el valor de la propiedad linkedreferenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFERENCENO(String value) {
            this.linkedreferenceno = value;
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
         * Obtiene el valor de la propiedad linkagecurrency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGECURRENCY() {
            return linkagecurrency;
        }

        /**
         * Define el valor de la propiedad linkagecurrency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGECURRENCY(String value) {
            this.linkagecurrency = value;
        }

        /**
         * Obtiene el valor de la propiedad overallamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERALLAMOUNT() {
            return overallamount;
        }

        /**
         * Define el valor de la propiedad overallamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERALLAMOUNT(BigDecimal value) {
            this.overallamount = value;
        }

        /**
         * Obtiene el valor de la propiedad collateralcategory.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOLLATERALCATEGORY() {
            return collateralcategory;
        }

        /**
         * Define el valor de la propiedad collateralcategory.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOLLATERALCATEGORY(BigDecimal value) {
            this.collateralcategory = value;
        }

        /**
         * Obtiene el valor de la propiedad haircut.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getHAIRCUT() {
            return haircut;
        }

        /**
         * Define el valor de la propiedad haircut.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setHAIRCUT(BigDecimal value) {
            this.haircut = value;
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
         * Obtiene el valor de la propiedad linkedamount1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMOUNT1() {
            return linkedamount1;
        }

        /**
         * Define el valor de la propiedad linkedamount1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMOUNT1(BigDecimal value) {
            this.linkedamount1 = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedpercentnumber.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDPERCENTNUMBER() {
            return linkedpercentnumber;
        }

        /**
         * Define el valor de la propiedad linkedpercentnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDPERCENTNUMBER(BigDecimal value) {
            this.linkedpercentnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad utilorder.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUTILORDER() {
            return utilorder;
        }

        /**
         * Define el valor de la propiedad utilorder.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUTILORDER(BigDecimal value) {
            this.utilorder = value;
        }

        /**
         * Obtiene el valor de la propiedad reinstateorder.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREINSTATEORDER() {
            return reinstateorder;
        }

        /**
         * Define el valor de la propiedad reinstateorder.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREINSTATEORDER(BigDecimal value) {
            this.reinstateorder = value;
        }

        /**
         * Obtiene el valor de la propiedad utilamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUTILAMOUNT() {
            return utilamount;
        }

        /**
         * Define el valor de la propiedad utilamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUTILAMOUNT(BigDecimal value) {
            this.utilamount = value;
        }

        /**
         * Obtiene el valor de la propiedad autoclosecollateral1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTOCLOSECOLLATERAL1() {
            return autoclosecollateral1;
        }

        /**
         * Define el valor de la propiedad autoclosecollateral1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTOCLOSECOLLATERAL1(String value) {
            this.autoclosecollateral1 = value;
        }

        /**
         * Obtiene el valor de la propiedad liabilityno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABILITYNO() {
            return liabilityno;
        }

        /**
         * Define el valor de la propiedad liabilityno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABILITYNO(String value) {
            this.liabilityno = value;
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
        "lcybal"
    })
    public static class Compbal {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "BALANCE")
        protected BigDecimal balance;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "LCY_BAL")
        protected BigDecimal lcybal;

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
     *         <element name="CPMPCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ADJAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTOVRDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTNTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTPAIDLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "cpmpccy",
        "amtdue",
        "adjamt",
        "amtovrdue",
        "amtntdue",
        "amtwvd",
        "amtcap",
        "amtpaid",
        "instlno",
        "paiddt",
        "paidstatus",
        "comptype",
        "adjduelcy",
        "amtovduelcy",
        "amtpaidlcy",
        "amtlcy"
    })
    public static class Compsummary {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "CPMPCCY")
        protected String cpmpccy;
        @XmlElement(name = "AMTDUE")
        protected BigDecimal amtdue;
        @XmlElement(name = "ADJAMT")
        protected BigDecimal adjamt;
        @XmlElement(name = "AMTOVRDUE")
        protected BigDecimal amtovrdue;
        @XmlElement(name = "AMTNTDUE")
        protected BigDecimal amtntdue;
        @XmlElement(name = "AMTWVD")
        protected BigDecimal amtwvd;
        @XmlElement(name = "AMTCAP")
        protected BigDecimal amtcap;
        @XmlElement(name = "AMTPAID")
        protected BigDecimal amtpaid;
        @XmlElement(name = "INSTLNO")
        protected String instlno;
        @XmlElement(name = "PAIDDT")
        protected String paiddt;
        @XmlElement(name = "PAIDSTATUS")
        protected String paidstatus;
        @XmlElement(name = "COMPTYPE")
        protected String comptype;
        @XmlElement(name = "ADJDUELCY")
        protected String adjduelcy;
        @XmlElement(name = "AMTOVDUELCY")
        protected String amtovduelcy;
        @XmlElement(name = "AMTPAIDLCY")
        protected String amtpaidlcy;
        @XmlElement(name = "AMTLCY")
        protected String amtlcy;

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
         * Obtiene el valor de la propiedad cpmpccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCPMPCCY() {
            return cpmpccy;
        }

        /**
         * Define el valor de la propiedad cpmpccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCPMPCCY(String value) {
            this.cpmpccy = value;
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
         * Obtiene el valor de la propiedad amtovrdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTOVRDUE() {
            return amtovrdue;
        }

        /**
         * Define el valor de la propiedad amtovrdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTOVRDUE(BigDecimal value) {
            this.amtovrdue = value;
        }

        /**
         * Obtiene el valor de la propiedad amtntdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTNTDUE() {
            return amtntdue;
        }

        /**
         * Define el valor de la propiedad amtntdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTNTDUE(BigDecimal value) {
            this.amtntdue = value;
        }

        /**
         * Obtiene el valor de la propiedad amtwvd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTWVD() {
            return amtwvd;
        }

        /**
         * Define el valor de la propiedad amtwvd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTWVD(BigDecimal value) {
            this.amtwvd = value;
        }

        /**
         * Obtiene el valor de la propiedad amtcap.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTCAP() {
            return amtcap;
        }

        /**
         * Define el valor de la propiedad amtcap.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTCAP(BigDecimal value) {
            this.amtcap = value;
        }

        /**
         * Obtiene el valor de la propiedad amtpaid.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTPAID() {
            return amtpaid;
        }

        /**
         * Define el valor de la propiedad amtpaid.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTPAID(BigDecimal value) {
            this.amtpaid = value;
        }

        /**
         * Obtiene el valor de la propiedad instlno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTLNO() {
            return instlno;
        }

        /**
         * Define el valor de la propiedad instlno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTLNO(String value) {
            this.instlno = value;
        }

        /**
         * Obtiene el valor de la propiedad paiddt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAIDDT() {
            return paiddt;
        }

        /**
         * Define el valor de la propiedad paiddt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAIDDT(String value) {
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
         * Obtiene el valor de la propiedad adjduelcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADJDUELCY() {
            return adjduelcy;
        }

        /**
         * Define el valor de la propiedad adjduelcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADJDUELCY(String value) {
            this.adjduelcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtovduelcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMTOVDUELCY() {
            return amtovduelcy;
        }

        /**
         * Define el valor de la propiedad amtovduelcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMTOVDUELCY(String value) {
            this.amtovduelcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtpaidlcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMTPAIDLCY() {
            return amtpaidlcy;
        }

        /**
         * Define el valor de la propiedad amtpaidlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMTPAIDLCY(String value) {
            this.amtpaidlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtlcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMTLCY() {
            return amtlcy;
        }

        /**
         * Define el valor de la propiedad amtlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMTLCY(String value) {
            this.amtlcy = value;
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
     *         <element name="UDENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "udename",
        "udeval"
    })
    public static class Penalrates {

        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "UDENAME")
        protected String udename;
        @XmlElement(name = "UDEVAL")
        protected BigDecimal udeval;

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
         * Obtiene el valor de la propiedad udename.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDENAME() {
            return udename;
        }

        /**
         * Define el valor de la propiedad udename.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDENAME(String value) {
            this.udename = value;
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
     *         <element name="RVRSD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLMOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REVREASONCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REVREASONDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "rvrsd",
        "stlmod",
        "stlccy",
        "stlamt",
        "revreasoncode",
        "revreasondesc"
    })
    public static class Reverse {

        @XmlElement(name = "RVRSD")
        protected String rvrsd;
        @XmlElement(name = "STLMOD")
        protected String stlmod;
        @XmlElement(name = "STLCCY")
        protected String stlccy;
        @XmlElement(name = "STLAMT")
        protected BigDecimal stlamt;
        @XmlElement(name = "REVREASONCODE")
        protected String revreasoncode;
        @XmlElement(name = "REVREASONDESC")
        protected String revreasondesc;

        /**
         * Obtiene el valor de la propiedad rvrsd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRVRSD() {
            return rvrsd;
        }

        /**
         * Define el valor de la propiedad rvrsd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRVRSD(String value) {
            this.rvrsd = value;
        }

        /**
         * Obtiene el valor de la propiedad stlmod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLMOD() {
            return stlmod;
        }

        /**
         * Define el valor de la propiedad stlmod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLMOD(String value) {
            this.stlmod = value;
        }

        /**
         * Obtiene el valor de la propiedad stlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLCCY() {
            return stlccy;
        }

        /**
         * Define el valor de la propiedad stlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLCCY(String value) {
            this.stlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad stlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTLAMT() {
            return stlamt;
        }

        /**
         * Define el valor de la propiedad stlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTLAMT(BigDecimal value) {
            this.stlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad revreasoncode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVREASONCODE() {
            return revreasoncode;
        }

        /**
         * Define el valor de la propiedad revreasoncode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVREASONCODE(String value) {
            this.revreasoncode = value;
        }

        /**
         * Obtiene el valor de la propiedad revreasondesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREVREASONDESC() {
            return revreasondesc;
        }

        /**
         * Define el valor de la propiedad revreasondesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREVREASONDESC(String value) {
            this.revreasondesc = value;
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
     *         <element name="RMK1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RMK10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "rmk1",
        "rmk2",
        "rmk3",
        "rmk4",
        "rmk5",
        "rmk6",
        "rmk7",
        "rmk8",
        "rmk9",
        "rmk10"
    })
    public static class Rmk {

        @XmlElement(name = "RMK1")
        protected String rmk1;
        @XmlElement(name = "RMK2")
        protected String rmk2;
        @XmlElement(name = "RMK3")
        protected String rmk3;
        @XmlElement(name = "RMK4")
        protected String rmk4;
        @XmlElement(name = "RMK5")
        protected String rmk5;
        @XmlElement(name = "RMK6")
        protected String rmk6;
        @XmlElement(name = "RMK7")
        protected String rmk7;
        @XmlElement(name = "RMK8")
        protected String rmk8;
        @XmlElement(name = "RMK9")
        protected String rmk9;
        @XmlElement(name = "RMK10")
        protected String rmk10;

        /**
         * Obtiene el valor de la propiedad rmk1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK1() {
            return rmk1;
        }

        /**
         * Define el valor de la propiedad rmk1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK1(String value) {
            this.rmk1 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK2() {
            return rmk2;
        }

        /**
         * Define el valor de la propiedad rmk2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK2(String value) {
            this.rmk2 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK3() {
            return rmk3;
        }

        /**
         * Define el valor de la propiedad rmk3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK3(String value) {
            this.rmk3 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK4() {
            return rmk4;
        }

        /**
         * Define el valor de la propiedad rmk4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK4(String value) {
            this.rmk4 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK5() {
            return rmk5;
        }

        /**
         * Define el valor de la propiedad rmk5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK5(String value) {
            this.rmk5 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK6() {
            return rmk6;
        }

        /**
         * Define el valor de la propiedad rmk6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK6(String value) {
            this.rmk6 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK7() {
            return rmk7;
        }

        /**
         * Define el valor de la propiedad rmk7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK7(String value) {
            this.rmk7 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK8() {
            return rmk8;
        }

        /**
         * Define el valor de la propiedad rmk8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK8(String value) {
            this.rmk8 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK9() {
            return rmk9;
        }

        /**
         * Define el valor de la propiedad rmk9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK9(String value) {
            this.rmk9 = value;
        }

        /**
         * Obtiene el valor de la propiedad rmk10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRMK10() {
            return rmk10;
        }

        /**
         * Define el valor de la propiedad rmk10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRMK10(String value) {
            this.rmk10 = value;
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
     *         <element name="RVRSD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLMOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LONCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STLBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLPRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENDPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTRACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXTRACCNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLGBKCR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLRBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECTORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORGNLRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATEDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATIONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_SEQ_NUM" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="REM_ACC_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SETTLEMENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STLACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CGNEWTWORKCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Compstld" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMOCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "rvrsd",
        "stlmod",
        "stlccy",
        "stlamt",
        "lonccyeqv",
        "exrate",
        "stlbrn",
        "stlprd",
        "instno",
        "endpnt",
        "crdno",
        "extraccno",
        "extraccname",
        "clgbkcr",
        "clrbrn",
        "sectorcd",
        "routno",
        "stlrefno",
        "orgnlrate",
        "negotiatedrate",
        "negotiationrefno",
        "acdesc",
        "settlementseqnum",
        "remaccno",
        "settlementtype",
        "stlacc",
        "cgnewtworkcode",
        "compstld"
    })
    public static class Settelments {

        @XmlElement(name = "RVRSD")
        protected String rvrsd;
        @XmlElement(name = "STLMOD")
        protected String stlmod;
        @XmlElement(name = "STLCCY")
        protected String stlccy;
        @XmlElement(name = "STLAMT")
        protected BigDecimal stlamt;
        @XmlElement(name = "LONCCYEQV")
        protected BigDecimal lonccyeqv;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "STLBRN")
        protected String stlbrn;
        @XmlElement(name = "STLPRD")
        protected String stlprd;
        @XmlElement(name = "INSTNO")
        protected String instno;
        @XmlElement(name = "ENDPNT")
        protected String endpnt;
        @XmlElement(name = "CRDNO")
        protected String crdno;
        @XmlElement(name = "EXTRACCNO")
        protected String extraccno;
        @XmlElement(name = "EXTRACCNAME")
        protected String extraccname;
        @XmlElement(name = "CLGBKCR")
        protected String clgbkcr;
        @XmlElement(name = "CLRBRN")
        protected String clrbrn;
        @XmlElement(name = "SECTORCD")
        protected String sectorcd;
        @XmlElement(name = "ROUTNO")
        protected String routno;
        @XmlElement(name = "STLREFNO")
        protected String stlrefno;
        @XmlElement(name = "ORGNLRATE")
        protected BigDecimal orgnlrate;
        @XmlElement(name = "NEGOTIATEDRATE")
        protected BigDecimal negotiatedrate;
        @XmlElement(name = "NEGOTIATIONREFNO")
        protected String negotiationrefno;
        @XmlElement(name = "ACDESC")
        protected String acdesc;
        @XmlElement(name = "SETTLEMENT_SEQ_NUM")
        protected BigDecimal settlementseqnum;
        @XmlElement(name = "REM_ACC_NO")
        protected String remaccno;
        @XmlElement(name = "SETTLEMENT_TYPE")
        protected String settlementtype;
        @XmlElement(name = "STLACC")
        protected String stlacc;
        @XmlElement(name = "CGNEWTWORKCODE")
        protected String cgnewtworkcode;
        @XmlElement(name = "Compstld")
        protected List<PaymentFullType.Settelments.Compstld> compstld;

        /**
         * Obtiene el valor de la propiedad rvrsd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRVRSD() {
            return rvrsd;
        }

        /**
         * Define el valor de la propiedad rvrsd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRVRSD(String value) {
            this.rvrsd = value;
        }

        /**
         * Obtiene el valor de la propiedad stlmod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLMOD() {
            return stlmod;
        }

        /**
         * Define el valor de la propiedad stlmod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLMOD(String value) {
            this.stlmod = value;
        }

        /**
         * Obtiene el valor de la propiedad stlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLCCY() {
            return stlccy;
        }

        /**
         * Define el valor de la propiedad stlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLCCY(String value) {
            this.stlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad stlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSTLAMT() {
            return stlamt;
        }

        /**
         * Define el valor de la propiedad stlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSTLAMT(BigDecimal value) {
            this.stlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad lonccyeqv.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLONCCYEQV() {
            return lonccyeqv;
        }

        /**
         * Define el valor de la propiedad lonccyeqv.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLONCCYEQV(BigDecimal value) {
            this.lonccyeqv = value;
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
         * Obtiene el valor de la propiedad stlbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLBRN() {
            return stlbrn;
        }

        /**
         * Define el valor de la propiedad stlbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLBRN(String value) {
            this.stlbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad stlprd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLPRD() {
            return stlprd;
        }

        /**
         * Define el valor de la propiedad stlprd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLPRD(String value) {
            this.stlprd = value;
        }

        /**
         * Obtiene el valor de la propiedad instno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTNO() {
            return instno;
        }

        /**
         * Define el valor de la propiedad instno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTNO(String value) {
            this.instno = value;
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
         * Obtiene el valor de la propiedad crdno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRDNO() {
            return crdno;
        }

        /**
         * Define el valor de la propiedad crdno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRDNO(String value) {
            this.crdno = value;
        }

        /**
         * Obtiene el valor de la propiedad extraccno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTRACCNO() {
            return extraccno;
        }

        /**
         * Define el valor de la propiedad extraccno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTRACCNO(String value) {
            this.extraccno = value;
        }

        /**
         * Obtiene el valor de la propiedad extraccname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTRACCNAME() {
            return extraccname;
        }

        /**
         * Define el valor de la propiedad extraccname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTRACCNAME(String value) {
            this.extraccname = value;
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
         * Obtiene el valor de la propiedad sectorcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECTORCD() {
            return sectorcd;
        }

        /**
         * Define el valor de la propiedad sectorcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECTORCD(String value) {
            this.sectorcd = value;
        }

        /**
         * Obtiene el valor de la propiedad routno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUTNO() {
            return routno;
        }

        /**
         * Define el valor de la propiedad routno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUTNO(String value) {
            this.routno = value;
        }

        /**
         * Obtiene el valor de la propiedad stlrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLREFNO() {
            return stlrefno;
        }

        /**
         * Define el valor de la propiedad stlrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLREFNO(String value) {
            this.stlrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad orgnlrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGNLRATE() {
            return orgnlrate;
        }

        /**
         * Define el valor de la propiedad orgnlrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGNLRATE(BigDecimal value) {
            this.orgnlrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiatedrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGOTIATEDRATE() {
            return negotiatedrate;
        }

        /**
         * Define el valor de la propiedad negotiatedrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGOTIATEDRATE(BigDecimal value) {
            this.negotiatedrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiationrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEGOTIATIONREFNO() {
            return negotiationrefno;
        }

        /**
         * Define el valor de la propiedad negotiationrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEGOTIATIONREFNO(String value) {
            this.negotiationrefno = value;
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
         * Obtiene el valor de la propiedad remaccno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMACCNO() {
            return remaccno;
        }

        /**
         * Define el valor de la propiedad remaccno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMACCNO(String value) {
            this.remaccno = value;
        }

        /**
         * Obtiene el valor de la propiedad settlementtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSETTLEMENTTYPE() {
            return settlementtype;
        }

        /**
         * Define el valor de la propiedad settlementtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSETTLEMENTTYPE(String value) {
            this.settlementtype = value;
        }

        /**
         * Obtiene el valor de la propiedad stlacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTLACC() {
            return stlacc;
        }

        /**
         * Define el valor de la propiedad stlacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTLACC(String value) {
            this.stlacc = value;
        }

        /**
         * Obtiene el valor de la propiedad cgnewtworkcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCGNEWTWORKCODE() {
            return cgnewtworkcode;
        }

        /**
         * Define el valor de la propiedad cgnewtworkcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCGNEWTWORKCODE(String value) {
            this.cgnewtworkcode = value;
        }

        /**
         * Gets the value of the compstld property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compstld property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCompstld().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link PaymentFullType.Settelments.Compstld }
         * 
         * 
         * @return
         *     The value of the compstld property.
         */
        public List<PaymentFullType.Settelments.Compstld> getCompstld() {
            if (compstld == null) {
                compstld = new ArrayList<>();
            }
            return this.compstld;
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
         *         <element name="COMOCCYEQV" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "comoccyeqv"
        })
        public static class Compstld {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "COMOCCYEQV")
            protected BigDecimal comoccyeqv;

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
     *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    public static class Suppress {

        @XmlElement(name = "MSG_TYPE", required = true)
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
     *         <element name="TRANSFER_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COVER_REQUIRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="ACC_WITH_INSTN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INT_REIM_INST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_CUSTOMER5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDERING_INSTITUTION5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVR_CORRESP5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULT_BENEFICIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENEF_INST5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHARGES_DETAILS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "transfertype",
        "coverrequired",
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
        "accwithinstn5",
        "benefinstitution5",
        "intermediary5",
        "intreiminst5",
        "orderingcustomer5",
        "orderinginstitution5",
        "rcvrcorresp5",
        "ultbeneficiary5",
        "benefinst1FORCOVER",
        "benefinst2FORCOVER",
        "benefinst3FORCOVER",
        "benefinst4FORCOVER",
        "benefinst5FORCOVER",
        "chargesdetails",
        "regrep1",
        "regrep2",
        "regrep3"
    })
    public static class SwiftSettlement {

        @XmlElement(name = "TRANSFER_TYPE")
        protected String transfertype;
        @XmlElement(name = "COVER_REQUIRED")
        protected String coverrequired;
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
        @XmlElement(name = "CHARGES_DETAILS")
        protected String chargesdetails;
        @XmlElement(name = "REGREP1")
        protected String regrep1;
        @XmlElement(name = "REGREP2")
        protected String regrep2;
        @XmlElement(name = "REGREP3")
        protected String regrep3;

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
         * Obtiene el valor de la propiedad regrep2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP2() {
            return regrep2;
        }

        /**
         * Define el valor de la propiedad regrep2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP2(String value) {
            this.regrep2 = value;
        }

        /**
         * Obtiene el valor de la propiedad regrep3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGREP3() {
            return regrep3;
        }

        /**
         * Define el valor de la propiedad regrep3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGREP3(String value) {
            this.regrep3 = value;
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
     *         <element name="TOTAL_AMOUNT_DUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_ADJUSTED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOT_AMT_OVERDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_AMTWVD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_AMTCAP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL_AMTPAID" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTNOTDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTPAIDLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTWAIVEDLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMTCAPLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "totalamountdue",
        "totaladjustedamount",
        "totamtoverdue",
        "totalamtnotdue",
        "totalamtwvd",
        "totalamtcap",
        "totalamtpaid",
        "total",
        "amtlcy",
        "amtovduelcy",
        "adjduelcy",
        "amtnotduelcy",
        "amtpaidlcy",
        "amtwaivedlcy",
        "amtcaplcy",
        "exchrate"
    })
    public static class Total {

        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "TOTAL_AMOUNT_DUE")
        protected BigDecimal totalamountdue;
        @XmlElement(name = "TOTAL_ADJUSTED_AMOUNT")
        protected BigDecimal totaladjustedamount;
        @XmlElement(name = "TOT_AMT_OVERDUE")
        protected BigDecimal totamtoverdue;
        @XmlElement(name = "TOTAL_AMTNOTDUE")
        protected BigDecimal totalamtnotdue;
        @XmlElement(name = "TOTAL_AMTWVD")
        protected BigDecimal totalamtwvd;
        @XmlElement(name = "TOTAL_AMTCAP")
        protected BigDecimal totalamtcap;
        @XmlElement(name = "TOTAL_AMTPAID")
        protected BigDecimal totalamtpaid;
        @XmlElement(name = "TOTAL")
        protected BigDecimal total;
        @XmlElement(name = "AMTLCY")
        protected BigDecimal amtlcy;
        @XmlElement(name = "AMTOVDUELCY")
        protected BigDecimal amtovduelcy;
        @XmlElement(name = "ADJDUELCY")
        protected BigDecimal adjduelcy;
        @XmlElement(name = "AMTNOTDUELCY")
        protected BigDecimal amtnotduelcy;
        @XmlElement(name = "AMTPAIDLCY")
        protected BigDecimal amtpaidlcy;
        @XmlElement(name = "AMTWAIVEDLCY")
        protected BigDecimal amtwaivedlcy;
        @XmlElement(name = "AMTCAPLCY")
        protected BigDecimal amtcaplcy;
        @XmlElement(name = "EXCHRATE")
        protected BigDecimal exchrate;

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
         * Obtiene el valor de la propiedad totalamountdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALAMOUNTDUE() {
            return totalamountdue;
        }

        /**
         * Define el valor de la propiedad totalamountdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALAMOUNTDUE(BigDecimal value) {
            this.totalamountdue = value;
        }

        /**
         * Obtiene el valor de la propiedad totaladjustedamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALADJUSTEDAMOUNT() {
            return totaladjustedamount;
        }

        /**
         * Define el valor de la propiedad totaladjustedamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALADJUSTEDAMOUNT(BigDecimal value) {
            this.totaladjustedamount = value;
        }

        /**
         * Obtiene el valor de la propiedad totamtoverdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTOVERDUE() {
            return totamtoverdue;
        }

        /**
         * Define el valor de la propiedad totamtoverdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTOVERDUE(BigDecimal value) {
            this.totamtoverdue = value;
        }

        /**
         * Obtiene el valor de la propiedad totalamtnotdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALAMTNOTDUE() {
            return totalamtnotdue;
        }

        /**
         * Define el valor de la propiedad totalamtnotdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALAMTNOTDUE(BigDecimal value) {
            this.totalamtnotdue = value;
        }

        /**
         * Obtiene el valor de la propiedad totalamtwvd.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALAMTWVD() {
            return totalamtwvd;
        }

        /**
         * Define el valor de la propiedad totalamtwvd.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALAMTWVD(BigDecimal value) {
            this.totalamtwvd = value;
        }

        /**
         * Obtiene el valor de la propiedad totalamtcap.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALAMTCAP() {
            return totalamtcap;
        }

        /**
         * Define el valor de la propiedad totalamtcap.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALAMTCAP(BigDecimal value) {
            this.totalamtcap = value;
        }

        /**
         * Obtiene el valor de la propiedad totalamtpaid.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTALAMTPAID() {
            return totalamtpaid;
        }

        /**
         * Define el valor de la propiedad totalamtpaid.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTALAMTPAID(BigDecimal value) {
            this.totalamtpaid = value;
        }

        /**
         * Obtiene el valor de la propiedad total.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAL() {
            return total;
        }

        /**
         * Define el valor de la propiedad total.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAL(BigDecimal value) {
            this.total = value;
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
         * Obtiene el valor de la propiedad amtovduelcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTOVDUELCY() {
            return amtovduelcy;
        }

        /**
         * Define el valor de la propiedad amtovduelcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTOVDUELCY(BigDecimal value) {
            this.amtovduelcy = value;
        }

        /**
         * Obtiene el valor de la propiedad adjduelcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADJDUELCY() {
            return adjduelcy;
        }

        /**
         * Define el valor de la propiedad adjduelcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADJDUELCY(BigDecimal value) {
            this.adjduelcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtnotduelcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTNOTDUELCY() {
            return amtnotduelcy;
        }

        /**
         * Define el valor de la propiedad amtnotduelcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTNOTDUELCY(BigDecimal value) {
            this.amtnotduelcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtpaidlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTPAIDLCY() {
            return amtpaidlcy;
        }

        /**
         * Define el valor de la propiedad amtpaidlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTPAIDLCY(BigDecimal value) {
            this.amtpaidlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtwaivedlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTWAIVEDLCY() {
            return amtwaivedlcy;
        }

        /**
         * Define el valor de la propiedad amtwaivedlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTWAIVEDLCY(BigDecimal value) {
            this.amtwaivedlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad amtcaplcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMTCAPLCY() {
            return amtcaplcy;
        }

        /**
         * Define el valor de la propiedad amtcaplcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMTCAPLCY(BigDecimal value) {
            this.amtcaplcy = value;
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
     *         <element name="DESCCHARFLD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD21" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD22" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD23" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD24" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD27" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD28" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD29" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD30" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD31" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD32" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD33" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD34" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD35" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD36" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD38" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD39" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD40" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD41" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD42" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD43" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD45" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD46" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD47" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD48" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESCCHARFLD49" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "desccharfld1",
        "desccharfld2",
        "desccharfld3",
        "desccharfld4",
        "desccharfld5",
        "desccharfld6",
        "desccharfld7",
        "desccharfld8",
        "desccharfld9",
        "desccharfld10",
        "desccharfld11",
        "desccharfld12",
        "desccharfld13",
        "desccharfld14",
        "desccharfld15",
        "desccharfld16",
        "desccharfld17",
        "desccharfld18",
        "desccharfld19",
        "desccharfld20",
        "desccharfld21",
        "desccharfld22",
        "desccharfld23",
        "desccharfld24",
        "desccharfld27",
        "desccharfld28",
        "desccharfld29",
        "desccharfld30",
        "desccharfld31",
        "desccharfld32",
        "desccharfld33",
        "desccharfld34",
        "desccharfld35",
        "desccharfld36",
        "desccharfld38",
        "desccharfld39",
        "desccharfld40",
        "desccharfld41",
        "desccharfld42",
        "desccharfld43",
        "desccharfld45",
        "desccharfld46",
        "desccharfld47",
        "desccharfld48",
        "desccharfld49"
    })
    public static class Udffld {

        @XmlElement(name = "DESCCHARFLD1")
        protected String desccharfld1;
        @XmlElement(name = "DESCCHARFLD2")
        protected String desccharfld2;
        @XmlElement(name = "DESCCHARFLD3")
        protected String desccharfld3;
        @XmlElement(name = "DESCCHARFLD4")
        protected String desccharfld4;
        @XmlElement(name = "DESCCHARFLD5")
        protected String desccharfld5;
        @XmlElement(name = "DESCCHARFLD6")
        protected String desccharfld6;
        @XmlElement(name = "DESCCHARFLD7")
        protected String desccharfld7;
        @XmlElement(name = "DESCCHARFLD8")
        protected String desccharfld8;
        @XmlElement(name = "DESCCHARFLD9")
        protected String desccharfld9;
        @XmlElement(name = "DESCCHARFLD10")
        protected String desccharfld10;
        @XmlElement(name = "DESCCHARFLD11")
        protected String desccharfld11;
        @XmlElement(name = "DESCCHARFLD12")
        protected String desccharfld12;
        @XmlElement(name = "DESCCHARFLD13")
        protected String desccharfld13;
        @XmlElement(name = "DESCCHARFLD14")
        protected String desccharfld14;
        @XmlElement(name = "DESCCHARFLD15")
        protected String desccharfld15;
        @XmlElement(name = "DESCCHARFLD16")
        protected String desccharfld16;
        @XmlElement(name = "DESCCHARFLD17")
        protected String desccharfld17;
        @XmlElement(name = "DESCCHARFLD18")
        protected String desccharfld18;
        @XmlElement(name = "DESCCHARFLD19")
        protected String desccharfld19;
        @XmlElement(name = "DESCCHARFLD20")
        protected String desccharfld20;
        @XmlElement(name = "DESCCHARFLD21")
        protected String desccharfld21;
        @XmlElement(name = "DESCCHARFLD22")
        protected String desccharfld22;
        @XmlElement(name = "DESCCHARFLD23")
        protected String desccharfld23;
        @XmlElement(name = "DESCCHARFLD24")
        protected String desccharfld24;
        @XmlElement(name = "DESCCHARFLD27")
        protected String desccharfld27;
        @XmlElement(name = "DESCCHARFLD28")
        protected String desccharfld28;
        @XmlElement(name = "DESCCHARFLD29")
        protected String desccharfld29;
        @XmlElement(name = "DESCCHARFLD30")
        protected String desccharfld30;
        @XmlElement(name = "DESCCHARFLD31")
        protected String desccharfld31;
        @XmlElement(name = "DESCCHARFLD32")
        protected String desccharfld32;
        @XmlElement(name = "DESCCHARFLD33")
        protected String desccharfld33;
        @XmlElement(name = "DESCCHARFLD34")
        protected String desccharfld34;
        @XmlElement(name = "DESCCHARFLD35")
        protected String desccharfld35;
        @XmlElement(name = "DESCCHARFLD36")
        protected String desccharfld36;
        @XmlElement(name = "DESCCHARFLD38")
        protected String desccharfld38;
        @XmlElement(name = "DESCCHARFLD39")
        protected String desccharfld39;
        @XmlElement(name = "DESCCHARFLD40")
        protected String desccharfld40;
        @XmlElement(name = "DESCCHARFLD41")
        protected String desccharfld41;
        @XmlElement(name = "DESCCHARFLD42")
        protected String desccharfld42;
        @XmlElement(name = "DESCCHARFLD43")
        protected String desccharfld43;
        @XmlElement(name = "DESCCHARFLD45")
        protected String desccharfld45;
        @XmlElement(name = "DESCCHARFLD46")
        protected String desccharfld46;
        @XmlElement(name = "DESCCHARFLD47")
        protected String desccharfld47;
        @XmlElement(name = "DESCCHARFLD48")
        protected String desccharfld48;
        @XmlElement(name = "DESCCHARFLD49")
        protected String desccharfld49;

        /**
         * Obtiene el valor de la propiedad desccharfld1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD1() {
            return desccharfld1;
        }

        /**
         * Define el valor de la propiedad desccharfld1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD1(String value) {
            this.desccharfld1 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD2() {
            return desccharfld2;
        }

        /**
         * Define el valor de la propiedad desccharfld2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD2(String value) {
            this.desccharfld2 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD3() {
            return desccharfld3;
        }

        /**
         * Define el valor de la propiedad desccharfld3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD3(String value) {
            this.desccharfld3 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD4() {
            return desccharfld4;
        }

        /**
         * Define el valor de la propiedad desccharfld4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD4(String value) {
            this.desccharfld4 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD5() {
            return desccharfld5;
        }

        /**
         * Define el valor de la propiedad desccharfld5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD5(String value) {
            this.desccharfld5 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD6() {
            return desccharfld6;
        }

        /**
         * Define el valor de la propiedad desccharfld6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD6(String value) {
            this.desccharfld6 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD7() {
            return desccharfld7;
        }

        /**
         * Define el valor de la propiedad desccharfld7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD7(String value) {
            this.desccharfld7 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD8() {
            return desccharfld8;
        }

        /**
         * Define el valor de la propiedad desccharfld8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD8(String value) {
            this.desccharfld8 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD9() {
            return desccharfld9;
        }

        /**
         * Define el valor de la propiedad desccharfld9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD9(String value) {
            this.desccharfld9 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD10() {
            return desccharfld10;
        }

        /**
         * Define el valor de la propiedad desccharfld10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD10(String value) {
            this.desccharfld10 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD11() {
            return desccharfld11;
        }

        /**
         * Define el valor de la propiedad desccharfld11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD11(String value) {
            this.desccharfld11 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD12() {
            return desccharfld12;
        }

        /**
         * Define el valor de la propiedad desccharfld12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD12(String value) {
            this.desccharfld12 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld13.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD13() {
            return desccharfld13;
        }

        /**
         * Define el valor de la propiedad desccharfld13.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD13(String value) {
            this.desccharfld13 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld14.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD14() {
            return desccharfld14;
        }

        /**
         * Define el valor de la propiedad desccharfld14.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD14(String value) {
            this.desccharfld14 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld15.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD15() {
            return desccharfld15;
        }

        /**
         * Define el valor de la propiedad desccharfld15.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD15(String value) {
            this.desccharfld15 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld16.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD16() {
            return desccharfld16;
        }

        /**
         * Define el valor de la propiedad desccharfld16.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD16(String value) {
            this.desccharfld16 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld17.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD17() {
            return desccharfld17;
        }

        /**
         * Define el valor de la propiedad desccharfld17.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD17(String value) {
            this.desccharfld17 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld18.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD18() {
            return desccharfld18;
        }

        /**
         * Define el valor de la propiedad desccharfld18.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD18(String value) {
            this.desccharfld18 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld19.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD19() {
            return desccharfld19;
        }

        /**
         * Define el valor de la propiedad desccharfld19.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD19(String value) {
            this.desccharfld19 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld20.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD20() {
            return desccharfld20;
        }

        /**
         * Define el valor de la propiedad desccharfld20.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD20(String value) {
            this.desccharfld20 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld21.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD21() {
            return desccharfld21;
        }

        /**
         * Define el valor de la propiedad desccharfld21.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD21(String value) {
            this.desccharfld21 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld22.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD22() {
            return desccharfld22;
        }

        /**
         * Define el valor de la propiedad desccharfld22.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD22(String value) {
            this.desccharfld22 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld23.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD23() {
            return desccharfld23;
        }

        /**
         * Define el valor de la propiedad desccharfld23.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD23(String value) {
            this.desccharfld23 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld24.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD24() {
            return desccharfld24;
        }

        /**
         * Define el valor de la propiedad desccharfld24.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD24(String value) {
            this.desccharfld24 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld27.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD27() {
            return desccharfld27;
        }

        /**
         * Define el valor de la propiedad desccharfld27.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD27(String value) {
            this.desccharfld27 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld28.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD28() {
            return desccharfld28;
        }

        /**
         * Define el valor de la propiedad desccharfld28.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD28(String value) {
            this.desccharfld28 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld29.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD29() {
            return desccharfld29;
        }

        /**
         * Define el valor de la propiedad desccharfld29.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD29(String value) {
            this.desccharfld29 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld30.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD30() {
            return desccharfld30;
        }

        /**
         * Define el valor de la propiedad desccharfld30.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD30(String value) {
            this.desccharfld30 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld31.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD31() {
            return desccharfld31;
        }

        /**
         * Define el valor de la propiedad desccharfld31.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD31(String value) {
            this.desccharfld31 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld32.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD32() {
            return desccharfld32;
        }

        /**
         * Define el valor de la propiedad desccharfld32.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD32(String value) {
            this.desccharfld32 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld33.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD33() {
            return desccharfld33;
        }

        /**
         * Define el valor de la propiedad desccharfld33.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD33(String value) {
            this.desccharfld33 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld34.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD34() {
            return desccharfld34;
        }

        /**
         * Define el valor de la propiedad desccharfld34.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD34(String value) {
            this.desccharfld34 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld35.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD35() {
            return desccharfld35;
        }

        /**
         * Define el valor de la propiedad desccharfld35.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD35(String value) {
            this.desccharfld35 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld36.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD36() {
            return desccharfld36;
        }

        /**
         * Define el valor de la propiedad desccharfld36.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD36(String value) {
            this.desccharfld36 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld38.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD38() {
            return desccharfld38;
        }

        /**
         * Define el valor de la propiedad desccharfld38.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD38(String value) {
            this.desccharfld38 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld39.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD39() {
            return desccharfld39;
        }

        /**
         * Define el valor de la propiedad desccharfld39.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD39(String value) {
            this.desccharfld39 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld40.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD40() {
            return desccharfld40;
        }

        /**
         * Define el valor de la propiedad desccharfld40.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD40(String value) {
            this.desccharfld40 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld41.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD41() {
            return desccharfld41;
        }

        /**
         * Define el valor de la propiedad desccharfld41.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD41(String value) {
            this.desccharfld41 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld42.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD42() {
            return desccharfld42;
        }

        /**
         * Define el valor de la propiedad desccharfld42.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD42(String value) {
            this.desccharfld42 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld43.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD43() {
            return desccharfld43;
        }

        /**
         * Define el valor de la propiedad desccharfld43.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD43(String value) {
            this.desccharfld43 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld45.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD45() {
            return desccharfld45;
        }

        /**
         * Define el valor de la propiedad desccharfld45.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD45(String value) {
            this.desccharfld45 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld46.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD46() {
            return desccharfld46;
        }

        /**
         * Define el valor de la propiedad desccharfld46.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD46(String value) {
            this.desccharfld46 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld47.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD47() {
            return desccharfld47;
        }

        /**
         * Define el valor de la propiedad desccharfld47.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD47(String value) {
            this.desccharfld47 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld48.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD48() {
            return desccharfld48;
        }

        /**
         * Define el valor de la propiedad desccharfld48.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD48(String value) {
            this.desccharfld48 = value;
        }

        /**
         * Obtiene el valor de la propiedad desccharfld49.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDESCCHARFLD49() {
            return desccharfld49;
        }

        /**
         * Define el valor de la propiedad desccharfld49.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDESCCHARFLD49(String value) {
            this.desccharfld49 = value;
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
     *         <element name="FLDCHAR1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR16" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR17" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR18" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR19" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDCHAR20" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDNUM1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM2" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM3" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM4" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM5" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM6" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM7" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM8" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM9" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM10" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM11" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM12" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM13" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM14" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM15" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM16" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM19" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDNUM20" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FLDDT1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT2" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT3" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT4" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT5" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT6" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT7" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT8" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FLDDT9" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "fldchar1",
        "fldchar2",
        "fldchar3",
        "fldchar4",
        "fldchar5",
        "fldchar7",
        "fldchar8",
        "fldchar9",
        "fldchar10",
        "fldchar11",
        "fldchar12",
        "fldchar13",
        "fldchar14",
        "fldchar16",
        "fldchar17",
        "fldchar18",
        "fldchar19",
        "fldchar20",
        "fldnum1",
        "fldnum2",
        "fldnum3",
        "fldnum4",
        "fldnum5",
        "fldnum6",
        "fldnum7",
        "fldnum8",
        "fldnum9",
        "fldnum10",
        "fldnum11",
        "fldnum12",
        "fldnum13",
        "fldnum14",
        "fldnum15",
        "fldnum16",
        "fldnum19",
        "fldnum20",
        "flddt1",
        "flddt2",
        "flddt3",
        "flddt4",
        "flddt5",
        "flddt6",
        "flddt7",
        "flddt8",
        "flddt9"
    })
    public static class Udfval {

        @XmlElement(name = "FLDCHAR1")
        protected String fldchar1;
        @XmlElement(name = "FLDCHAR2")
        protected String fldchar2;
        @XmlElement(name = "FLDCHAR3")
        protected String fldchar3;
        @XmlElement(name = "FLDCHAR4")
        protected String fldchar4;
        @XmlElement(name = "FLDCHAR5")
        protected String fldchar5;
        @XmlElement(name = "FLDCHAR7")
        protected String fldchar7;
        @XmlElement(name = "FLDCHAR8")
        protected String fldchar8;
        @XmlElement(name = "FLDCHAR9")
        protected String fldchar9;
        @XmlElement(name = "FLDCHAR10")
        protected String fldchar10;
        @XmlElement(name = "FLDCHAR11")
        protected String fldchar11;
        @XmlElement(name = "FLDCHAR12")
        protected String fldchar12;
        @XmlElement(name = "FLDCHAR13")
        protected String fldchar13;
        @XmlElement(name = "FLDCHAR14")
        protected String fldchar14;
        @XmlElement(name = "FLDCHAR16")
        protected String fldchar16;
        @XmlElement(name = "FLDCHAR17")
        protected String fldchar17;
        @XmlElement(name = "FLDCHAR18")
        protected String fldchar18;
        @XmlElement(name = "FLDCHAR19")
        protected String fldchar19;
        @XmlElement(name = "FLDCHAR20")
        protected String fldchar20;
        @XmlElement(name = "FLDNUM1")
        protected BigDecimal fldnum1;
        @XmlElement(name = "FLDNUM2")
        protected BigDecimal fldnum2;
        @XmlElement(name = "FLDNUM3")
        protected BigDecimal fldnum3;
        @XmlElement(name = "FLDNUM4")
        protected BigDecimal fldnum4;
        @XmlElement(name = "FLDNUM5")
        protected BigDecimal fldnum5;
        @XmlElement(name = "FLDNUM6")
        protected BigDecimal fldnum6;
        @XmlElement(name = "FLDNUM7")
        protected BigDecimal fldnum7;
        @XmlElement(name = "FLDNUM8")
        protected BigDecimal fldnum8;
        @XmlElement(name = "FLDNUM9")
        protected BigDecimal fldnum9;
        @XmlElement(name = "FLDNUM10")
        protected BigDecimal fldnum10;
        @XmlElement(name = "FLDNUM11")
        protected BigDecimal fldnum11;
        @XmlElement(name = "FLDNUM12")
        protected BigDecimal fldnum12;
        @XmlElement(name = "FLDNUM13")
        protected BigDecimal fldnum13;
        @XmlElement(name = "FLDNUM14")
        protected BigDecimal fldnum14;
        @XmlElement(name = "FLDNUM15")
        protected BigDecimal fldnum15;
        @XmlElement(name = "FLDNUM16")
        protected BigDecimal fldnum16;
        @XmlElement(name = "FLDNUM19")
        protected BigDecimal fldnum19;
        @XmlElement(name = "FLDNUM20")
        protected BigDecimal fldnum20;
        @XmlElement(name = "FLDDT1")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt1;
        @XmlElement(name = "FLDDT2")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt2;
        @XmlElement(name = "FLDDT3")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt3;
        @XmlElement(name = "FLDDT4")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt4;
        @XmlElement(name = "FLDDT5")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt5;
        @XmlElement(name = "FLDDT6")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt6;
        @XmlElement(name = "FLDDT7")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt7;
        @XmlElement(name = "FLDDT8")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt8;
        @XmlElement(name = "FLDDT9")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar flddt9;

        /**
         * Obtiene el valor de la propiedad fldchar1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR1() {
            return fldchar1;
        }

        /**
         * Define el valor de la propiedad fldchar1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR1(String value) {
            this.fldchar1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR2() {
            return fldchar2;
        }

        /**
         * Define el valor de la propiedad fldchar2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR2(String value) {
            this.fldchar2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR3() {
            return fldchar3;
        }

        /**
         * Define el valor de la propiedad fldchar3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR3(String value) {
            this.fldchar3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR4() {
            return fldchar4;
        }

        /**
         * Define el valor de la propiedad fldchar4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR4(String value) {
            this.fldchar4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR5() {
            return fldchar5;
        }

        /**
         * Define el valor de la propiedad fldchar5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR5(String value) {
            this.fldchar5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar7.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR7() {
            return fldchar7;
        }

        /**
         * Define el valor de la propiedad fldchar7.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR7(String value) {
            this.fldchar7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar8.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR8() {
            return fldchar8;
        }

        /**
         * Define el valor de la propiedad fldchar8.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR8(String value) {
            this.fldchar8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar9.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR9() {
            return fldchar9;
        }

        /**
         * Define el valor de la propiedad fldchar9.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR9(String value) {
            this.fldchar9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar10.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR10() {
            return fldchar10;
        }

        /**
         * Define el valor de la propiedad fldchar10.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR10(String value) {
            this.fldchar10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar11.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR11() {
            return fldchar11;
        }

        /**
         * Define el valor de la propiedad fldchar11.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR11(String value) {
            this.fldchar11 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar12.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR12() {
            return fldchar12;
        }

        /**
         * Define el valor de la propiedad fldchar12.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR12(String value) {
            this.fldchar12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar13.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR13() {
            return fldchar13;
        }

        /**
         * Define el valor de la propiedad fldchar13.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR13(String value) {
            this.fldchar13 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar14.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR14() {
            return fldchar14;
        }

        /**
         * Define el valor de la propiedad fldchar14.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR14(String value) {
            this.fldchar14 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar16.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR16() {
            return fldchar16;
        }

        /**
         * Define el valor de la propiedad fldchar16.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR16(String value) {
            this.fldchar16 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar17.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR17() {
            return fldchar17;
        }

        /**
         * Define el valor de la propiedad fldchar17.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR17(String value) {
            this.fldchar17 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar18.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR18() {
            return fldchar18;
        }

        /**
         * Define el valor de la propiedad fldchar18.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR18(String value) {
            this.fldchar18 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar19.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR19() {
            return fldchar19;
        }

        /**
         * Define el valor de la propiedad fldchar19.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR19(String value) {
            this.fldchar19 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldchar20.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDCHAR20() {
            return fldchar20;
        }

        /**
         * Define el valor de la propiedad fldchar20.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDCHAR20(String value) {
            this.fldchar20 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM1() {
            return fldnum1;
        }

        /**
         * Define el valor de la propiedad fldnum1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM1(BigDecimal value) {
            this.fldnum1 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum2.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM2() {
            return fldnum2;
        }

        /**
         * Define el valor de la propiedad fldnum2.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM2(BigDecimal value) {
            this.fldnum2 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum3.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM3() {
            return fldnum3;
        }

        /**
         * Define el valor de la propiedad fldnum3.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM3(BigDecimal value) {
            this.fldnum3 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum4.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM4() {
            return fldnum4;
        }

        /**
         * Define el valor de la propiedad fldnum4.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM4(BigDecimal value) {
            this.fldnum4 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum5.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM5() {
            return fldnum5;
        }

        /**
         * Define el valor de la propiedad fldnum5.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM5(BigDecimal value) {
            this.fldnum5 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum6.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM6() {
            return fldnum6;
        }

        /**
         * Define el valor de la propiedad fldnum6.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM6(BigDecimal value) {
            this.fldnum6 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum7.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM7() {
            return fldnum7;
        }

        /**
         * Define el valor de la propiedad fldnum7.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM7(BigDecimal value) {
            this.fldnum7 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum8.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM8() {
            return fldnum8;
        }

        /**
         * Define el valor de la propiedad fldnum8.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM8(BigDecimal value) {
            this.fldnum8 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum9.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM9() {
            return fldnum9;
        }

        /**
         * Define el valor de la propiedad fldnum9.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM9(BigDecimal value) {
            this.fldnum9 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum10.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM10() {
            return fldnum10;
        }

        /**
         * Define el valor de la propiedad fldnum10.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM10(BigDecimal value) {
            this.fldnum10 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum11.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM11() {
            return fldnum11;
        }

        /**
         * Define el valor de la propiedad fldnum11.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM11(BigDecimal value) {
            this.fldnum11 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum12.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM12() {
            return fldnum12;
        }

        /**
         * Define el valor de la propiedad fldnum12.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM12(BigDecimal value) {
            this.fldnum12 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum13.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM13() {
            return fldnum13;
        }

        /**
         * Define el valor de la propiedad fldnum13.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM13(BigDecimal value) {
            this.fldnum13 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum14.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM14() {
            return fldnum14;
        }

        /**
         * Define el valor de la propiedad fldnum14.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM14(BigDecimal value) {
            this.fldnum14 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum15.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM15() {
            return fldnum15;
        }

        /**
         * Define el valor de la propiedad fldnum15.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM15(BigDecimal value) {
            this.fldnum15 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum16.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM16() {
            return fldnum16;
        }

        /**
         * Define el valor de la propiedad fldnum16.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM16(BigDecimal value) {
            this.fldnum16 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum19.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM19() {
            return fldnum19;
        }

        /**
         * Define el valor de la propiedad fldnum19.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM19(BigDecimal value) {
            this.fldnum19 = value;
        }

        /**
         * Obtiene el valor de la propiedad fldnum20.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFLDNUM20() {
            return fldnum20;
        }

        /**
         * Define el valor de la propiedad fldnum20.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFLDNUM20(BigDecimal value) {
            this.fldnum20 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt1.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT1() {
            return flddt1;
        }

        /**
         * Define el valor de la propiedad flddt1.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT1(XMLGregorianCalendar value) {
            this.flddt1 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt2.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT2() {
            return flddt2;
        }

        /**
         * Define el valor de la propiedad flddt2.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT2(XMLGregorianCalendar value) {
            this.flddt2 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt3.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT3() {
            return flddt3;
        }

        /**
         * Define el valor de la propiedad flddt3.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT3(XMLGregorianCalendar value) {
            this.flddt3 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt4.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT4() {
            return flddt4;
        }

        /**
         * Define el valor de la propiedad flddt4.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT4(XMLGregorianCalendar value) {
            this.flddt4 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt5.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT5() {
            return flddt5;
        }

        /**
         * Define el valor de la propiedad flddt5.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT5(XMLGregorianCalendar value) {
            this.flddt5 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt6.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT6() {
            return flddt6;
        }

        /**
         * Define el valor de la propiedad flddt6.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT6(XMLGregorianCalendar value) {
            this.flddt6 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt7.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT7() {
            return flddt7;
        }

        /**
         * Define el valor de la propiedad flddt7.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT7(XMLGregorianCalendar value) {
            this.flddt7 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt8.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT8() {
            return flddt8;
        }

        /**
         * Define el valor de la propiedad flddt8.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT8(XMLGregorianCalendar value) {
            this.flddt8 = value;
        }

        /**
         * Obtiene el valor de la propiedad flddt9.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFLDDT9() {
            return flddt9;
        }

        /**
         * Define el valor de la propiedad flddt9.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFLDDT9(XMLGregorianCalendar value) {
            this.flddt9 = value;
        }

    }

}
