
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
 * <p>Clase Java para Cicmtast-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Cicmtast-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Vhc-Dtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="REGEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="DELIVERYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AGENTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AGENTBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AGENTSALESNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REQFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VHCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAINTCOST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSUAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PERCENTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSUREDBYBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSURANCECOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="APPRAISERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPRAISERVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="APPRAISERDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="ASSETSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSETSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ASSETCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="YEAROFMANU" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUBMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="YEARMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COLOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOOFCYL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHASSISNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VEHICLECOND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Prop-Dtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPTYPNEW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPAREAIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AREAINEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DISTORAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AREAINANOCOUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TITLEDEEDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TITLEDEEDISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TITLEDEEDISSUEFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="VENDORCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BUILDERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BUILDINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROJECTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VILLAORAPTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BUILDINGCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STREETNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POBOXNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REGDONNAMEOF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REQUESTEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PROPUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MORTAGEDEGREE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LOTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSUCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSUVALU" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSUPAIDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSUNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MANAGEDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPANYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTACTPERSON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTACTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROPSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DATEOFCOMPLETION" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Prop-Evaldtls" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Prop-Vendtls" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="VENDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACCSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACCENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *         <element name="Proj-Dtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INVESTSECCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPECPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXPECEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FEASIBILITYSTDINI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Proj-Venddtls" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="VENDORTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACCSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACCENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
 *         <element name="Gooddtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="QUANTITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DELIVERY_LOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DELIVERY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="VENDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Builddtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROFORMAINVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROFORMAINVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Serijadtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SERVTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="QUNATITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DELLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DELDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="COURSENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EDUBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EDUSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EDUENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="RENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UNITNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PROJNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BUILTUPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOOFSTOREY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RENTSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="RENTENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EVENTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="HOTELTOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CAPACITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MEDICALBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDICALSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="MEDICALENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VENDCOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Equipdtls" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EQUIPLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STREET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AREACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CITYCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SELLDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Equipvals" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
@XmlType(name = "Cicmtast-Full-Type", propOrder = {
    "verno",
    "accno",
    "vhcDtls",
    "propDtls",
    "projDtls",
    "gooddtls",
    "builddtls",
    "serijadtls",
    "equipdtls"
})
public class CicmtastFullType {

    @XmlElement(name = "VERNO")
    protected BigDecimal verno;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "Vhc-Dtls")
    protected List<CicmtastFullType.VhcDtls> vhcDtls;
    @XmlElement(name = "Prop-Dtls")
    protected List<CicmtastFullType.PropDtls> propDtls;
    @XmlElement(name = "Proj-Dtls")
    protected List<CicmtastFullType.ProjDtls> projDtls;
    @XmlElement(name = "Gooddtls")
    protected List<CicmtastFullType.Gooddtls> gooddtls;
    @XmlElement(name = "Builddtls")
    protected List<CicmtastFullType.Builddtls> builddtls;
    @XmlElement(name = "Serijadtls")
    protected List<CicmtastFullType.Serijadtls> serijadtls;
    @XmlElement(name = "Equipdtls")
    protected List<CicmtastFullType.Equipdtls> equipdtls;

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
     * Gets the value of the vhcDtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the vhcDtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getVhcDtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.VhcDtls }
     * 
     * 
     * @return
     *     The value of the vhcDtls property.
     */
    public List<CicmtastFullType.VhcDtls> getVhcDtls() {
        if (vhcDtls == null) {
            vhcDtls = new ArrayList<>();
        }
        return this.vhcDtls;
    }

    /**
     * Gets the value of the propDtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the propDtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPropDtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.PropDtls }
     * 
     * 
     * @return
     *     The value of the propDtls property.
     */
    public List<CicmtastFullType.PropDtls> getPropDtls() {
        if (propDtls == null) {
            propDtls = new ArrayList<>();
        }
        return this.propDtls;
    }

    /**
     * Gets the value of the projDtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the projDtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProjDtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.ProjDtls }
     * 
     * 
     * @return
     *     The value of the projDtls property.
     */
    public List<CicmtastFullType.ProjDtls> getProjDtls() {
        if (projDtls == null) {
            projDtls = new ArrayList<>();
        }
        return this.projDtls;
    }

    /**
     * Gets the value of the gooddtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the gooddtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getGooddtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Gooddtls }
     * 
     * 
     * @return
     *     The value of the gooddtls property.
     */
    public List<CicmtastFullType.Gooddtls> getGooddtls() {
        if (gooddtls == null) {
            gooddtls = new ArrayList<>();
        }
        return this.gooddtls;
    }

    /**
     * Gets the value of the builddtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the builddtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBuilddtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Builddtls }
     * 
     * 
     * @return
     *     The value of the builddtls property.
     */
    public List<CicmtastFullType.Builddtls> getBuilddtls() {
        if (builddtls == null) {
            builddtls = new ArrayList<>();
        }
        return this.builddtls;
    }

    /**
     * Gets the value of the serijadtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the serijadtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSerijadtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Serijadtls }
     * 
     * 
     * @return
     *     The value of the serijadtls property.
     */
    public List<CicmtastFullType.Serijadtls> getSerijadtls() {
        if (serijadtls == null) {
            serijadtls = new ArrayList<>();
        }
        return this.serijadtls;
    }

    /**
     * Gets the value of the equipdtls property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the equipdtls property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEquipdtls().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CicmtastFullType.Equipdtls }
     * 
     * 
     * @return
     *     The value of the equipdtls property.
     */
    public List<CicmtastFullType.Equipdtls> getEquipdtls() {
        if (equipdtls == null) {
            equipdtls = new ArrayList<>();
        }
        return this.equipdtls;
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
     *         <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROFORMAINVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROFORMAINVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "asstseqno",
        "asststat",
        "goodstyp",
        "desc",
        "ccy",
        "downamt",
        "asstfinamt",
        "vendcode",
        "proformainvoiceno",
        "proformainvoicedt",
        "osprinc",
        "osprof",
        "vendname"
    })
    public static class Builddtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "GOODSTYP")
        protected String goodstyp;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "VENDCODE")
        protected String vendcode;
        @XmlElement(name = "PROFORMAINVOICENO")
        protected String proformainvoiceno;
        @XmlElement(name = "PROFORMAINVOICEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar proformainvoicedt;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;

        /**
         * Obtiene el valor de la propiedad asstseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Define el valor de la propiedad asstseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad asststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Define el valor de la propiedad asststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Obtiene el valor de la propiedad goodstyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSTYP() {
            return goodstyp;
        }

        /**
         * Define el valor de la propiedad goodstyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSTYP(String value) {
            this.goodstyp = value;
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
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Obtiene el valor de la propiedad vendcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCODE() {
            return vendcode;
        }

        /**
         * Define el valor de la propiedad vendcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCODE(String value) {
            this.vendcode = value;
        }

        /**
         * Obtiene el valor de la propiedad proformainvoiceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROFORMAINVOICENO() {
            return proformainvoiceno;
        }

        /**
         * Define el valor de la propiedad proformainvoiceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROFORMAINVOICENO(String value) {
            this.proformainvoiceno = value;
        }

        /**
         * Obtiene el valor de la propiedad proformainvoicedt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPROFORMAINVOICEDT() {
            return proformainvoicedt;
        }

        /**
         * Define el valor de la propiedad proformainvoicedt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPROFORMAINVOICEDT(XMLGregorianCalendar value) {
            this.proformainvoicedt = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Obtiene el valor de la propiedad vendname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Define el valor de la propiedad vendname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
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
     *         <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EQUIPLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STREET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AREACODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CITYCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OWNER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SELLDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INVOICENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INVOICEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Equipvals" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "asstseqno",
        "asststat",
        "engineno",
        "equiploc",
        "street",
        "areacode",
        "citycode",
        "country",
        "owner",
        "ccy",
        "downamt",
        "asstfinamt",
        "desc",
        "vendcode",
        "selldate",
        "invoiceno",
        "invoicedt",
        "vendname",
        "osprinc",
        "osprof",
        "equipvals"
    })
    public static class Equipdtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "ENGINENO")
        protected String engineno;
        @XmlElement(name = "EQUIPLOC")
        protected String equiploc;
        @XmlElement(name = "STREET")
        protected String street;
        @XmlElement(name = "AREACODE")
        protected String areacode;
        @XmlElement(name = "CITYCODE")
        protected String citycode;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "OWNER")
        protected String owner;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "VENDCODE")
        protected String vendcode;
        @XmlElement(name = "SELLDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar selldate;
        @XmlElement(name = "INVOICENO")
        protected String invoiceno;
        @XmlElement(name = "INVOICEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar invoicedt;
        @XmlElement(name = "VENDNAME")
        protected String vendname;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "Equipvals")
        protected List<CicmtastFullType.Equipdtls.Equipvals> equipvals;

        /**
         * Obtiene el valor de la propiedad asstseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Define el valor de la propiedad asstseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad asststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Define el valor de la propiedad asststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Obtiene el valor de la propiedad engineno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENGINENO() {
            return engineno;
        }

        /**
         * Define el valor de la propiedad engineno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENGINENO(String value) {
            this.engineno = value;
        }

        /**
         * Obtiene el valor de la propiedad equiploc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEQUIPLOC() {
            return equiploc;
        }

        /**
         * Define el valor de la propiedad equiploc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEQUIPLOC(String value) {
            this.equiploc = value;
        }

        /**
         * Obtiene el valor de la propiedad street.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTREET() {
            return street;
        }

        /**
         * Define el valor de la propiedad street.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTREET(String value) {
            this.street = value;
        }

        /**
         * Obtiene el valor de la propiedad areacode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAREACODE() {
            return areacode;
        }

        /**
         * Define el valor de la propiedad areacode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAREACODE(String value) {
            this.areacode = value;
        }

        /**
         * Obtiene el valor de la propiedad citycode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCITYCODE() {
            return citycode;
        }

        /**
         * Define el valor de la propiedad citycode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCITYCODE(String value) {
            this.citycode = value;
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
         * Obtiene el valor de la propiedad owner.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOWNER() {
            return owner;
        }

        /**
         * Define el valor de la propiedad owner.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOWNER(String value) {
            this.owner = value;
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
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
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
         * Obtiene el valor de la propiedad vendcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCODE() {
            return vendcode;
        }

        /**
         * Define el valor de la propiedad vendcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCODE(String value) {
            this.vendcode = value;
        }

        /**
         * Obtiene el valor de la propiedad selldate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSELLDATE() {
            return selldate;
        }

        /**
         * Define el valor de la propiedad selldate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSELLDATE(XMLGregorianCalendar value) {
            this.selldate = value;
        }

        /**
         * Obtiene el valor de la propiedad invoiceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINVOICENO() {
            return invoiceno;
        }

        /**
         * Define el valor de la propiedad invoiceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINVOICENO(String value) {
            this.invoiceno = value;
        }

        /**
         * Obtiene el valor de la propiedad invoicedt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINVOICEDT() {
            return invoicedt;
        }

        /**
         * Define el valor de la propiedad invoicedt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINVOICEDT(XMLGregorianCalendar value) {
            this.invoicedt = value;
        }

        /**
         * Obtiene el valor de la propiedad vendname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Define el valor de la propiedad vendname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the equipvals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the equipvals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getEquipvals().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.Equipdtls.Equipvals }
         * 
         * 
         * @return
         *     The value of the equipvals property.
         */
        public List<CicmtastFullType.Equipdtls.Equipvals> getEquipvals() {
            if (equipvals == null) {
                equipvals = new ArrayList<>();
            }
            return this.equipvals;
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
         *         <element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "evalname",
            "evalval",
            "evaldt"
        })
        public static class Equipvals {

            @XmlElement(name = "EVALNAME")
            protected String evalname;
            @XmlElement(name = "EVALVAL")
            protected BigDecimal evalval;
            @XmlElement(name = "EVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar evaldt;

            /**
             * Obtiene el valor de la propiedad evalname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVALNAME() {
                return evalname;
            }

            /**
             * Define el valor de la propiedad evalname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVALNAME(String value) {
                this.evalname = value;
            }

            /**
             * Obtiene el valor de la propiedad evalval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVALVAL() {
                return evalval;
            }

            /**
             * Define el valor de la propiedad evalval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVALVAL(BigDecimal value) {
                this.evalval = value;
            }

            /**
             * Obtiene el valor de la propiedad evaldt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEVALDT() {
                return evaldt;
            }

            /**
             * Define el valor de la propiedad evaldt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEVALDT(XMLGregorianCalendar value) {
                this.evaldt = value;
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
     *         <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="QUANTITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DELIVERY_LOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DELIVERY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="VENDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "asstseqno",
        "asststat",
        "brandcode",
        "desc",
        "quantity",
        "ccy",
        "downamt",
        "asstfinamt",
        "deliveryloc",
        "deliverydate",
        "vendcd",
        "osprinc",
        "osprof",
        "vendname"
    })
    public static class Gooddtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "BRANDCODE")
        protected String brandcode;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "QUANTITY")
        protected BigDecimal quantity;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "DELIVERY_LOC")
        protected String deliveryloc;
        @XmlElement(name = "DELIVERY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar deliverydate;
        @XmlElement(name = "VENDCD")
        protected String vendcd;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;

        /**
         * Obtiene el valor de la propiedad asstseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Define el valor de la propiedad asstseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad asststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Define el valor de la propiedad asststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Obtiene el valor de la propiedad brandcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANDCODE() {
            return brandcode;
        }

        /**
         * Define el valor de la propiedad brandcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANDCODE(String value) {
            this.brandcode = value;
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
         * Obtiene el valor de la propiedad quantity.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUANTITY() {
            return quantity;
        }

        /**
         * Define el valor de la propiedad quantity.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUANTITY(BigDecimal value) {
            this.quantity = value;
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
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Obtiene el valor de la propiedad deliveryloc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDELIVERYLOC() {
            return deliveryloc;
        }

        /**
         * Define el valor de la propiedad deliveryloc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDELIVERYLOC(String value) {
            this.deliveryloc = value;
        }

        /**
         * Obtiene el valor de la propiedad deliverydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDELIVERYDATE() {
            return deliverydate;
        }

        /**
         * Define el valor de la propiedad deliverydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDELIVERYDATE(XMLGregorianCalendar value) {
            this.deliverydate = value;
        }

        /**
         * Obtiene el valor de la propiedad vendcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCD() {
            return vendcd;
        }

        /**
         * Define el valor de la propiedad vendcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCD(String value) {
            this.vendcd = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Obtiene el valor de la propiedad vendname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Define el valor de la propiedad vendname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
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
     *         <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INVESTSECCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPECPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXPECEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FEASIBILITYSTDINI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Proj-Venddtls" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="VENDORTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACCSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACCENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "asstseqno",
        "asststat",
        "investseccd",
        "desc",
        "ccy",
        "expecprof",
        "expecexpdt",
        "feasibilitystdini",
        "downamt",
        "asstfinamt",
        "osprinc",
        "osprof",
        "projVenddtls"
    })
    public static class ProjDtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "INVESTSECCD")
        protected String investseccd;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "EXPECPROF")
        protected BigDecimal expecprof;
        @XmlElement(name = "EXPECEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expecexpdt;
        @XmlElement(name = "FEASIBILITYSTDINI")
        protected String feasibilitystdini;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "Proj-Venddtls")
        protected List<CicmtastFullType.ProjDtls.ProjVenddtls> projVenddtls;

        /**
         * Obtiene el valor de la propiedad asstseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Define el valor de la propiedad asstseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad asststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Define el valor de la propiedad asststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Obtiene el valor de la propiedad investseccd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINVESTSECCD() {
            return investseccd;
        }

        /**
         * Define el valor de la propiedad investseccd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINVESTSECCD(String value) {
            this.investseccd = value;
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
         * Obtiene el valor de la propiedad expecprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXPECPROF() {
            return expecprof;
        }

        /**
         * Define el valor de la propiedad expecprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXPECPROF(BigDecimal value) {
            this.expecprof = value;
        }

        /**
         * Obtiene el valor de la propiedad expecexpdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEXPECEXPDT() {
            return expecexpdt;
        }

        /**
         * Define el valor de la propiedad expecexpdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEXPECEXPDT(XMLGregorianCalendar value) {
            this.expecexpdt = value;
        }

        /**
         * Obtiene el valor de la propiedad feasibilitystdini.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFEASIBILITYSTDINI() {
            return feasibilitystdini;
        }

        /**
         * Define el valor de la propiedad feasibilitystdini.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFEASIBILITYSTDINI(String value) {
            this.feasibilitystdini = value;
        }

        /**
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Gets the value of the projVenddtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the projVenddtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProjVenddtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.ProjDtls.ProjVenddtls }
         * 
         * 
         * @return
         *     The value of the projVenddtls property.
         */
        public List<CicmtastFullType.ProjDtls.ProjVenddtls> getProjVenddtls() {
            if (projVenddtls == null) {
                projVenddtls = new ArrayList<>();
            }
            return this.projVenddtls;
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
         *         <element name="VENDORTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACCSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACCENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "vendortyp",
            "vendorcd",
            "chosenby",
            "accval",
            "accdt",
            "accstartdt",
            "accenddt"
        })
        public static class ProjVenddtls {

            @XmlElement(name = "VENDORTYP")
            protected String vendortyp;
            @XmlElement(name = "VENDORCD")
            protected String vendorcd;
            @XmlElement(name = "CHOSENBY")
            protected String chosenby;
            @XmlElement(name = "ACCVAL")
            protected BigDecimal accval;
            @XmlElement(name = "ACCDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accdt;
            @XmlElement(name = "ACCSTARTDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accstartdt;
            @XmlElement(name = "ACCENDDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accenddt;

            /**
             * Obtiene el valor de la propiedad vendortyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDORTYP() {
                return vendortyp;
            }

            /**
             * Define el valor de la propiedad vendortyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDORTYP(String value) {
                this.vendortyp = value;
            }

            /**
             * Obtiene el valor de la propiedad vendorcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDORCD() {
                return vendorcd;
            }

            /**
             * Define el valor de la propiedad vendorcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDORCD(String value) {
                this.vendorcd = value;
            }

            /**
             * Obtiene el valor de la propiedad chosenby.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHOSENBY() {
                return chosenby;
            }

            /**
             * Define el valor de la propiedad chosenby.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHOSENBY(String value) {
                this.chosenby = value;
            }

            /**
             * Obtiene el valor de la propiedad accval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCVAL() {
                return accval;
            }

            /**
             * Define el valor de la propiedad accval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCVAL(BigDecimal value) {
                this.accval = value;
            }

            /**
             * Obtiene el valor de la propiedad accdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCDT() {
                return accdt;
            }

            /**
             * Define el valor de la propiedad accdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCDT(XMLGregorianCalendar value) {
                this.accdt = value;
            }

            /**
             * Obtiene el valor de la propiedad accstartdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCSTARTDT() {
                return accstartdt;
            }

            /**
             * Define el valor de la propiedad accstartdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCSTARTDT(XMLGregorianCalendar value) {
                this.accstartdt = value;
            }

            /**
             * Obtiene el valor de la propiedad accenddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCENDDT() {
                return accenddt;
            }

            /**
             * Define el valor de la propiedad accenddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCENDDT(XMLGregorianCalendar value) {
                this.accenddt = value;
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
     *         <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPTYPNEW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPAREAIN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AREAINEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DISTORAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AREAINANOCOUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TITLEDEEDNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TITLEDEEDISSUEDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TITLEDEEDISSUEFROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="VENDORCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BUILDERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BUILDINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROJECTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VILLAORAPTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BUILDINGCOMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WINGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STREETNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POBOXNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGDONNAMEOF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REQUESTEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PROPVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PROPUSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MORTAGEDEGREE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LOTNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSUCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSUVALU" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSUPAIDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSUEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSUNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MANAGEDBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPANYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTACTPERSON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTACTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROPSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DATEOFCOMPLETION" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Prop-Evaldtls" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Prop-Vendtls" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="VENDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACCSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACCENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "asstseqno",
        "asststat",
        "proptypnew",
        "proptyp",
        "desc",
        "proparea",
        "propareain",
        "emirate",
        "areainemirate",
        "distorarea",
        "areainanocountry",
        "city",
        "country",
        "plotno",
        "titledeedno",
        "titledeedissuedt",
        "titledeedissuefrom",
        "regno",
        "regdt",
        "vendorcode",
        "currency",
        "buildername",
        "buildingname",
        "projectname",
        "villaoraptno",
        "buildingcompname",
        "wingname",
        "streetname",
        "poboxno",
        "regdonnameof",
        "requestedamt",
        "downamt",
        "propval",
        "asstfinamt",
        "propusage",
        "mortagedegree",
        "lotno",
        "insucomp",
        "insuvalu",
        "insupaidby",
        "premiumamt",
        "insuexpdt",
        "insuname",
        "managedby",
        "companyname",
        "contactperson",
        "contactno",
        "propstatus",
        "dateofcompletion",
        "osprinc",
        "osprof",
        "vendname",
        "propEvaldtls",
        "propVendtls"
    })
    public static class PropDtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "PROPTYPNEW")
        protected String proptypnew;
        @XmlElement(name = "PROPTYP")
        protected String proptyp;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "PROPAREA")
        protected String proparea;
        @XmlElement(name = "PROPAREAIN")
        protected String propareain;
        @XmlElement(name = "EMIRATE")
        protected String emirate;
        @XmlElement(name = "AREAINEMIRATE")
        protected String areainemirate;
        @XmlElement(name = "DISTORAREA")
        protected String distorarea;
        @XmlElement(name = "AREAINANOCOUNTRY")
        protected String areainanocountry;
        @XmlElement(name = "CITY")
        protected String city;
        @XmlElement(name = "COUNTRY")
        protected String country;
        @XmlElement(name = "PLOTNO")
        protected String plotno;
        @XmlElement(name = "TITLEDEEDNO")
        protected String titledeedno;
        @XmlElement(name = "TITLEDEEDISSUEDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar titledeedissuedt;
        @XmlElement(name = "TITLEDEEDISSUEFROM")
        protected String titledeedissuefrom;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "REGDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar regdt;
        @XmlElement(name = "VENDORCODE")
        protected String vendorcode;
        @XmlElement(name = "CURRENCY")
        protected String currency;
        @XmlElement(name = "BUILDERNAME")
        protected String buildername;
        @XmlElement(name = "BUILDINGNAME")
        protected String buildingname;
        @XmlElement(name = "PROJECTNAME")
        protected String projectname;
        @XmlElement(name = "VILLAORAPTNO")
        protected String villaoraptno;
        @XmlElement(name = "BUILDINGCOMPNAME")
        protected String buildingcompname;
        @XmlElement(name = "WINGNAME")
        protected String wingname;
        @XmlElement(name = "STREETNAME")
        protected String streetname;
        @XmlElement(name = "POBOXNO")
        protected String poboxno;
        @XmlElement(name = "REGDONNAMEOF")
        protected String regdonnameof;
        @XmlElement(name = "REQUESTEDAMT")
        protected BigDecimal requestedamt;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "PROPVAL")
        protected BigDecimal propval;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "PROPUSAGE")
        protected String propusage;
        @XmlElement(name = "MORTAGEDEGREE")
        protected String mortagedegree;
        @XmlElement(name = "LOTNO")
        protected BigDecimal lotno;
        @XmlElement(name = "INSUCOMP")
        protected String insucomp;
        @XmlElement(name = "INSUVALU")
        protected BigDecimal insuvalu;
        @XmlElement(name = "INSUPAIDBY")
        protected String insupaidby;
        @XmlElement(name = "PREMIUMAMT")
        protected BigDecimal premiumamt;
        @XmlElement(name = "INSUEXPDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar insuexpdt;
        @XmlElement(name = "INSUNAME")
        protected String insuname;
        @XmlElement(name = "MANAGEDBY")
        protected String managedby;
        @XmlElement(name = "COMPANYNAME")
        protected String companyname;
        @XmlElement(name = "CONTACTPERSON")
        protected String contactperson;
        @XmlElement(name = "CONTACTNO")
        protected String contactno;
        @XmlElement(name = "PROPSTATUS")
        protected String propstatus;
        @XmlElement(name = "DATEOFCOMPLETION")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar dateofcompletion;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;
        @XmlElement(name = "Prop-Evaldtls")
        protected List<CicmtastFullType.PropDtls.PropEvaldtls> propEvaldtls;
        @XmlElement(name = "Prop-Vendtls")
        protected List<CicmtastFullType.PropDtls.PropVendtls> propVendtls;

        /**
         * Obtiene el valor de la propiedad asstseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Define el valor de la propiedad asstseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad asststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Define el valor de la propiedad asststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Obtiene el valor de la propiedad proptypnew.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPTYPNEW() {
            return proptypnew;
        }

        /**
         * Define el valor de la propiedad proptypnew.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPTYPNEW(String value) {
            this.proptypnew = value;
        }

        /**
         * Obtiene el valor de la propiedad proptyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPTYP() {
            return proptyp;
        }

        /**
         * Define el valor de la propiedad proptyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPTYP(String value) {
            this.proptyp = value;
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
         * Obtiene el valor de la propiedad proparea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPAREA() {
            return proparea;
        }

        /**
         * Define el valor de la propiedad proparea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPAREA(String value) {
            this.proparea = value;
        }

        /**
         * Obtiene el valor de la propiedad propareain.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPAREAIN() {
            return propareain;
        }

        /**
         * Define el valor de la propiedad propareain.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPAREAIN(String value) {
            this.propareain = value;
        }

        /**
         * Obtiene el valor de la propiedad emirate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEMIRATE() {
            return emirate;
        }

        /**
         * Define el valor de la propiedad emirate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEMIRATE(String value) {
            this.emirate = value;
        }

        /**
         * Obtiene el valor de la propiedad areainemirate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAREAINEMIRATE() {
            return areainemirate;
        }

        /**
         * Define el valor de la propiedad areainemirate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAREAINEMIRATE(String value) {
            this.areainemirate = value;
        }

        /**
         * Obtiene el valor de la propiedad distorarea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDISTORAREA() {
            return distorarea;
        }

        /**
         * Define el valor de la propiedad distorarea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDISTORAREA(String value) {
            this.distorarea = value;
        }

        /**
         * Obtiene el valor de la propiedad areainanocountry.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAREAINANOCOUNTRY() {
            return areainanocountry;
        }

        /**
         * Define el valor de la propiedad areainanocountry.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAREAINANOCOUNTRY(String value) {
            this.areainanocountry = value;
        }

        /**
         * Obtiene el valor de la propiedad city.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCITY() {
            return city;
        }

        /**
         * Define el valor de la propiedad city.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCITY(String value) {
            this.city = value;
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
         * Obtiene el valor de la propiedad plotno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPLOTNO() {
            return plotno;
        }

        /**
         * Define el valor de la propiedad plotno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPLOTNO(String value) {
            this.plotno = value;
        }

        /**
         * Obtiene el valor de la propiedad titledeedno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTITLEDEEDNO() {
            return titledeedno;
        }

        /**
         * Define el valor de la propiedad titledeedno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTITLEDEEDNO(String value) {
            this.titledeedno = value;
        }

        /**
         * Obtiene el valor de la propiedad titledeedissuedt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTITLEDEEDISSUEDT() {
            return titledeedissuedt;
        }

        /**
         * Define el valor de la propiedad titledeedissuedt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTITLEDEEDISSUEDT(XMLGregorianCalendar value) {
            this.titledeedissuedt = value;
        }

        /**
         * Obtiene el valor de la propiedad titledeedissuefrom.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTITLEDEEDISSUEFROM() {
            return titledeedissuefrom;
        }

        /**
         * Define el valor de la propiedad titledeedissuefrom.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTITLEDEEDISSUEFROM(String value) {
            this.titledeedissuefrom = value;
        }

        /**
         * Obtiene el valor de la propiedad regno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNO() {
            return regno;
        }

        /**
         * Define el valor de la propiedad regno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNO(String value) {
            this.regno = value;
        }

        /**
         * Obtiene el valor de la propiedad regdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREGDT() {
            return regdt;
        }

        /**
         * Define el valor de la propiedad regdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREGDT(XMLGregorianCalendar value) {
            this.regdt = value;
        }

        /**
         * Obtiene el valor de la propiedad vendorcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDORCODE() {
            return vendorcode;
        }

        /**
         * Define el valor de la propiedad vendorcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDORCODE(String value) {
            this.vendorcode = value;
        }

        /**
         * Obtiene el valor de la propiedad currency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCURRENCY() {
            return currency;
        }

        /**
         * Define el valor de la propiedad currency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCURRENCY(String value) {
            this.currency = value;
        }

        /**
         * Obtiene el valor de la propiedad buildername.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILDERNAME() {
            return buildername;
        }

        /**
         * Define el valor de la propiedad buildername.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILDERNAME(String value) {
            this.buildername = value;
        }

        /**
         * Obtiene el valor de la propiedad buildingname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILDINGNAME() {
            return buildingname;
        }

        /**
         * Define el valor de la propiedad buildingname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILDINGNAME(String value) {
            this.buildingname = value;
        }

        /**
         * Obtiene el valor de la propiedad projectname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROJECTNAME() {
            return projectname;
        }

        /**
         * Define el valor de la propiedad projectname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROJECTNAME(String value) {
            this.projectname = value;
        }

        /**
         * Obtiene el valor de la propiedad villaoraptno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVILLAORAPTNO() {
            return villaoraptno;
        }

        /**
         * Define el valor de la propiedad villaoraptno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVILLAORAPTNO(String value) {
            this.villaoraptno = value;
        }

        /**
         * Obtiene el valor de la propiedad buildingcompname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILDINGCOMPNAME() {
            return buildingcompname;
        }

        /**
         * Define el valor de la propiedad buildingcompname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILDINGCOMPNAME(String value) {
            this.buildingcompname = value;
        }

        /**
         * Obtiene el valor de la propiedad wingname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWINGNAME() {
            return wingname;
        }

        /**
         * Define el valor de la propiedad wingname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWINGNAME(String value) {
            this.wingname = value;
        }

        /**
         * Obtiene el valor de la propiedad streetname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTREETNAME() {
            return streetname;
        }

        /**
         * Define el valor de la propiedad streetname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTREETNAME(String value) {
            this.streetname = value;
        }

        /**
         * Obtiene el valor de la propiedad poboxno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOBOXNO() {
            return poboxno;
        }

        /**
         * Define el valor de la propiedad poboxno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOBOXNO(String value) {
            this.poboxno = value;
        }

        /**
         * Obtiene el valor de la propiedad regdonnameof.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGDONNAMEOF() {
            return regdonnameof;
        }

        /**
         * Define el valor de la propiedad regdonnameof.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGDONNAMEOF(String value) {
            this.regdonnameof = value;
        }

        /**
         * Obtiene el valor de la propiedad requestedamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREQUESTEDAMT() {
            return requestedamt;
        }

        /**
         * Define el valor de la propiedad requestedamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREQUESTEDAMT(BigDecimal value) {
            this.requestedamt = value;
        }

        /**
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad propval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPROPVAL() {
            return propval;
        }

        /**
         * Define el valor de la propiedad propval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPROPVAL(BigDecimal value) {
            this.propval = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Obtiene el valor de la propiedad propusage.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPUSAGE() {
            return propusage;
        }

        /**
         * Define el valor de la propiedad propusage.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPUSAGE(String value) {
            this.propusage = value;
        }

        /**
         * Obtiene el valor de la propiedad mortagedegree.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMORTAGEDEGREE() {
            return mortagedegree;
        }

        /**
         * Define el valor de la propiedad mortagedegree.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMORTAGEDEGREE(String value) {
            this.mortagedegree = value;
        }

        /**
         * Obtiene el valor de la propiedad lotno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLOTNO() {
            return lotno;
        }

        /**
         * Define el valor de la propiedad lotno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLOTNO(BigDecimal value) {
            this.lotno = value;
        }

        /**
         * Obtiene el valor de la propiedad insucomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUCOMP() {
            return insucomp;
        }

        /**
         * Define el valor de la propiedad insucomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUCOMP(String value) {
            this.insucomp = value;
        }

        /**
         * Obtiene el valor de la propiedad insuvalu.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSUVALU() {
            return insuvalu;
        }

        /**
         * Define el valor de la propiedad insuvalu.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSUVALU(BigDecimal value) {
            this.insuvalu = value;
        }

        /**
         * Obtiene el valor de la propiedad insupaidby.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUPAIDBY() {
            return insupaidby;
        }

        /**
         * Define el valor de la propiedad insupaidby.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUPAIDBY(String value) {
            this.insupaidby = value;
        }

        /**
         * Obtiene el valor de la propiedad premiumamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPREMIUMAMT() {
            return premiumamt;
        }

        /**
         * Define el valor de la propiedad premiumamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPREMIUMAMT(BigDecimal value) {
            this.premiumamt = value;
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
         * Obtiene el valor de la propiedad insuname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUNAME() {
            return insuname;
        }

        /**
         * Define el valor de la propiedad insuname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUNAME(String value) {
            this.insuname = value;
        }

        /**
         * Obtiene el valor de la propiedad managedby.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMANAGEDBY() {
            return managedby;
        }

        /**
         * Define el valor de la propiedad managedby.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMANAGEDBY(String value) {
            this.managedby = value;
        }

        /**
         * Obtiene el valor de la propiedad companyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPANYNAME() {
            return companyname;
        }

        /**
         * Define el valor de la propiedad companyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPANYNAME(String value) {
            this.companyname = value;
        }

        /**
         * Obtiene el valor de la propiedad contactperson.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTACTPERSON() {
            return contactperson;
        }

        /**
         * Define el valor de la propiedad contactperson.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTACTPERSON(String value) {
            this.contactperson = value;
        }

        /**
         * Obtiene el valor de la propiedad contactno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTACTNO() {
            return contactno;
        }

        /**
         * Define el valor de la propiedad contactno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTACTNO(String value) {
            this.contactno = value;
        }

        /**
         * Obtiene el valor de la propiedad propstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROPSTATUS() {
            return propstatus;
        }

        /**
         * Define el valor de la propiedad propstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROPSTATUS(String value) {
            this.propstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad dateofcompletion.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDATEOFCOMPLETION() {
            return dateofcompletion;
        }

        /**
         * Define el valor de la propiedad dateofcompletion.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDATEOFCOMPLETION(XMLGregorianCalendar value) {
            this.dateofcompletion = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Obtiene el valor de la propiedad vendname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Define el valor de la propiedad vendname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
        }

        /**
         * Gets the value of the propEvaldtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the propEvaldtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPropEvaldtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.PropDtls.PropEvaldtls }
         * 
         * 
         * @return
         *     The value of the propEvaldtls property.
         */
        public List<CicmtastFullType.PropDtls.PropEvaldtls> getPropEvaldtls() {
            if (propEvaldtls == null) {
                propEvaldtls = new ArrayList<>();
            }
            return this.propEvaldtls;
        }

        /**
         * Gets the value of the propVendtls property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the propVendtls property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPropVendtls().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link CicmtastFullType.PropDtls.PropVendtls }
         * 
         * 
         * @return
         *     The value of the propVendtls property.
         */
        public List<CicmtastFullType.PropDtls.PropVendtls> getPropVendtls() {
            if (propVendtls == null) {
                propVendtls = new ArrayList<>();
            }
            return this.propVendtls;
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
         *         <element name="EVALNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVALVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EVALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "evalname",
            "evalval",
            "evaldt"
        })
        public static class PropEvaldtls {

            @XmlElement(name = "EVALNAME")
            protected String evalname;
            @XmlElement(name = "EVALVAL")
            protected BigDecimal evalval;
            @XmlElement(name = "EVALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar evaldt;

            /**
             * Obtiene el valor de la propiedad evalname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEVALNAME() {
                return evalname;
            }

            /**
             * Define el valor de la propiedad evalname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEVALNAME(String value) {
                this.evalname = value;
            }

            /**
             * Obtiene el valor de la propiedad evalval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVALVAL() {
                return evalval;
            }

            /**
             * Define el valor de la propiedad evalval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVALVAL(BigDecimal value) {
                this.evalval = value;
            }

            /**
             * Obtiene el valor de la propiedad evaldt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getEVALDT() {
                return evaldt;
            }

            /**
             * Define el valor de la propiedad evaldt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setEVALDT(XMLGregorianCalendar value) {
                this.evaldt = value;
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
         *         <element name="VENDTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="VENDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHOSENBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACCSTDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACCENDDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "vendtyp",
            "vendcode",
            "chosenby",
            "accval",
            "accdt",
            "accstdate",
            "accenddate"
        })
        public static class PropVendtls {

            @XmlElement(name = "VENDTYP")
            protected String vendtyp;
            @XmlElement(name = "VENDCODE")
            protected String vendcode;
            @XmlElement(name = "CHOSENBY")
            protected String chosenby;
            @XmlElement(name = "ACCVAL")
            protected BigDecimal accval;
            @XmlElement(name = "ACCDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accdt;
            @XmlElement(name = "ACCSTDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accstdate;
            @XmlElement(name = "ACCENDDATE")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar accenddate;

            /**
             * Obtiene el valor de la propiedad vendtyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDTYP() {
                return vendtyp;
            }

            /**
             * Define el valor de la propiedad vendtyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDTYP(String value) {
                this.vendtyp = value;
            }

            /**
             * Obtiene el valor de la propiedad vendcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVENDCODE() {
                return vendcode;
            }

            /**
             * Define el valor de la propiedad vendcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVENDCODE(String value) {
                this.vendcode = value;
            }

            /**
             * Obtiene el valor de la propiedad chosenby.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHOSENBY() {
                return chosenby;
            }

            /**
             * Define el valor de la propiedad chosenby.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHOSENBY(String value) {
                this.chosenby = value;
            }

            /**
             * Obtiene el valor de la propiedad accval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCVAL() {
                return accval;
            }

            /**
             * Define el valor de la propiedad accval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCVAL(BigDecimal value) {
                this.accval = value;
            }

            /**
             * Obtiene el valor de la propiedad accdt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCDT() {
                return accdt;
            }

            /**
             * Define el valor de la propiedad accdt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCDT(XMLGregorianCalendar value) {
                this.accdt = value;
            }

            /**
             * Obtiene el valor de la propiedad accstdate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCSTDATE() {
                return accstdate;
            }

            /**
             * Define el valor de la propiedad accstdate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCSTDATE(XMLGregorianCalendar value) {
                this.accstdate = value;
            }

            /**
             * Obtiene el valor de la propiedad accenddate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getACCENDDATE() {
                return accenddate;
            }

            /**
             * Define el valor de la propiedad accenddate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setACCENDDATE(XMLGregorianCalendar value) {
                this.accenddate = value;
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
     *         <element name="ASSTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SERVTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANDCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="QUNATITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DELLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DELDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="COURSENAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EDUBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EDUSTARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EDUENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="RENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UNITNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PROJNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BUILTUPAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOOFSTOREY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RENTSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="RENTENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EVENTTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTLOC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTPLOTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTBUILDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="HOTELTOTAREA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CAPACITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MEDICALBENEF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDICALSTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="MEDICALENDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VENDCOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "asstseqno",
        "asststat",
        "servtyp",
        "goodstypcd",
        "brandcode",
        "qunatity",
        "delloc",
        "deldate",
        "coursename",
        "edubenef",
        "edustartdt",
        "eduenddt",
        "rentloc",
        "unitno",
        "rentplotno",
        "rentbuildname",
        "projname",
        "rentarea",
        "rentemirate",
        "totarea",
        "builtuparea",
        "noofstorey",
        "rentstdt",
        "rentenddt",
        "eventtyp",
        "eventloc",
        "eventplotno",
        "eventbuildname",
        "eventarea",
        "eventemirate",
        "hoteltotarea",
        "capacity",
        "medicalbenef",
        "medicalstdt",
        "medicalenddt",
        "ccy",
        "downamt",
        "asstfinamt",
        "desc",
        "vendcod",
        "osprinc",
        "osprof",
        "vendname"
    })
    public static class Serijadtls {

        @XmlElement(name = "ASSTSEQNO")
        protected BigDecimal asstseqno;
        @XmlElement(name = "ASSTSTAT")
        protected String asststat;
        @XmlElement(name = "SERVTYP")
        protected String servtyp;
        @XmlElement(name = "GOODSTYPCD")
        protected String goodstypcd;
        @XmlElement(name = "BRANDCODE")
        protected String brandcode;
        @XmlElement(name = "QUNATITY")
        protected BigDecimal qunatity;
        @XmlElement(name = "DELLOC")
        protected String delloc;
        @XmlElement(name = "DELDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar deldate;
        @XmlElement(name = "COURSENAME")
        protected String coursename;
        @XmlElement(name = "EDUBENEF")
        protected String edubenef;
        @XmlElement(name = "EDUSTARTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar edustartdt;
        @XmlElement(name = "EDUENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar eduenddt;
        @XmlElement(name = "RENTLOC")
        protected String rentloc;
        @XmlElement(name = "UNITNO")
        protected String unitno;
        @XmlElement(name = "RENTPLOTNO")
        protected String rentplotno;
        @XmlElement(name = "RENTBUILDNAME")
        protected String rentbuildname;
        @XmlElement(name = "PROJNAME")
        protected String projname;
        @XmlElement(name = "RENTAREA")
        protected String rentarea;
        @XmlElement(name = "RENTEMIRATE")
        protected String rentemirate;
        @XmlElement(name = "TOTAREA")
        protected String totarea;
        @XmlElement(name = "BUILTUPAREA")
        protected String builtuparea;
        @XmlElement(name = "NOOFSTOREY")
        protected BigDecimal noofstorey;
        @XmlElement(name = "RENTSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar rentstdt;
        @XmlElement(name = "RENTENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar rentenddt;
        @XmlElement(name = "EVENTTYP")
        protected String eventtyp;
        @XmlElement(name = "EVENTLOC")
        protected String eventloc;
        @XmlElement(name = "EVENTPLOTNO")
        protected String eventplotno;
        @XmlElement(name = "EVENTBUILDNAME")
        protected String eventbuildname;
        @XmlElement(name = "EVENTAREA")
        protected String eventarea;
        @XmlElement(name = "EVENTEMIRATE")
        protected String eventemirate;
        @XmlElement(name = "HOTELTOTAREA")
        protected String hoteltotarea;
        @XmlElement(name = "CAPACITY")
        protected BigDecimal capacity;
        @XmlElement(name = "MEDICALBENEF")
        protected String medicalbenef;
        @XmlElement(name = "MEDICALSTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar medicalstdt;
        @XmlElement(name = "MEDICALENDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar medicalenddt;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "VENDCOD")
        protected String vendcod;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;
        @XmlElement(name = "VENDNAME")
        protected String vendname;

        /**
         * Obtiene el valor de la propiedad asstseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTSEQNO() {
            return asstseqno;
        }

        /**
         * Define el valor de la propiedad asstseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTSEQNO(BigDecimal value) {
            this.asstseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad asststat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSTSTAT() {
            return asststat;
        }

        /**
         * Define el valor de la propiedad asststat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSTSTAT(String value) {
            this.asststat = value;
        }

        /**
         * Obtiene el valor de la propiedad servtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSERVTYP() {
            return servtyp;
        }

        /**
         * Define el valor de la propiedad servtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSERVTYP(String value) {
            this.servtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad goodstypcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSTYPCD() {
            return goodstypcd;
        }

        /**
         * Define el valor de la propiedad goodstypcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSTYPCD(String value) {
            this.goodstypcd = value;
        }

        /**
         * Obtiene el valor de la propiedad brandcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANDCODE() {
            return brandcode;
        }

        /**
         * Define el valor de la propiedad brandcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANDCODE(String value) {
            this.brandcode = value;
        }

        /**
         * Obtiene el valor de la propiedad qunatity.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUNATITY() {
            return qunatity;
        }

        /**
         * Define el valor de la propiedad qunatity.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUNATITY(BigDecimal value) {
            this.qunatity = value;
        }

        /**
         * Obtiene el valor de la propiedad delloc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDELLOC() {
            return delloc;
        }

        /**
         * Define el valor de la propiedad delloc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDELLOC(String value) {
            this.delloc = value;
        }

        /**
         * Obtiene el valor de la propiedad deldate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDELDATE() {
            return deldate;
        }

        /**
         * Define el valor de la propiedad deldate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDELDATE(XMLGregorianCalendar value) {
            this.deldate = value;
        }

        /**
         * Obtiene el valor de la propiedad coursename.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOURSENAME() {
            return coursename;
        }

        /**
         * Define el valor de la propiedad coursename.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOURSENAME(String value) {
            this.coursename = value;
        }

        /**
         * Obtiene el valor de la propiedad edubenef.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEDUBENEF() {
            return edubenef;
        }

        /**
         * Define el valor de la propiedad edubenef.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEDUBENEF(String value) {
            this.edubenef = value;
        }

        /**
         * Obtiene el valor de la propiedad edustartdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEDUSTARTDT() {
            return edustartdt;
        }

        /**
         * Define el valor de la propiedad edustartdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEDUSTARTDT(XMLGregorianCalendar value) {
            this.edustartdt = value;
        }

        /**
         * Obtiene el valor de la propiedad eduenddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEDUENDDT() {
            return eduenddt;
        }

        /**
         * Define el valor de la propiedad eduenddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEDUENDDT(XMLGregorianCalendar value) {
            this.eduenddt = value;
        }

        /**
         * Obtiene el valor de la propiedad rentloc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTLOC() {
            return rentloc;
        }

        /**
         * Define el valor de la propiedad rentloc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTLOC(String value) {
            this.rentloc = value;
        }

        /**
         * Obtiene el valor de la propiedad unitno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNITNO() {
            return unitno;
        }

        /**
         * Define el valor de la propiedad unitno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNITNO(String value) {
            this.unitno = value;
        }

        /**
         * Obtiene el valor de la propiedad rentplotno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTPLOTNO() {
            return rentplotno;
        }

        /**
         * Define el valor de la propiedad rentplotno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTPLOTNO(String value) {
            this.rentplotno = value;
        }

        /**
         * Obtiene el valor de la propiedad rentbuildname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTBUILDNAME() {
            return rentbuildname;
        }

        /**
         * Define el valor de la propiedad rentbuildname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTBUILDNAME(String value) {
            this.rentbuildname = value;
        }

        /**
         * Obtiene el valor de la propiedad projname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROJNAME() {
            return projname;
        }

        /**
         * Define el valor de la propiedad projname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROJNAME(String value) {
            this.projname = value;
        }

        /**
         * Obtiene el valor de la propiedad rentarea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTAREA() {
            return rentarea;
        }

        /**
         * Define el valor de la propiedad rentarea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTAREA(String value) {
            this.rentarea = value;
        }

        /**
         * Obtiene el valor de la propiedad rentemirate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRENTEMIRATE() {
            return rentemirate;
        }

        /**
         * Define el valor de la propiedad rentemirate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRENTEMIRATE(String value) {
            this.rentemirate = value;
        }

        /**
         * Obtiene el valor de la propiedad totarea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTOTAREA() {
            return totarea;
        }

        /**
         * Define el valor de la propiedad totarea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTOTAREA(String value) {
            this.totarea = value;
        }

        /**
         * Obtiene el valor de la propiedad builtuparea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBUILTUPAREA() {
            return builtuparea;
        }

        /**
         * Define el valor de la propiedad builtuparea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBUILTUPAREA(String value) {
            this.builtuparea = value;
        }

        /**
         * Obtiene el valor de la propiedad noofstorey.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFSTOREY() {
            return noofstorey;
        }

        /**
         * Define el valor de la propiedad noofstorey.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFSTOREY(BigDecimal value) {
            this.noofstorey = value;
        }

        /**
         * Obtiene el valor de la propiedad rentstdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getRENTSTDT() {
            return rentstdt;
        }

        /**
         * Define el valor de la propiedad rentstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setRENTSTDT(XMLGregorianCalendar value) {
            this.rentstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad rentenddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getRENTENDDT() {
            return rentenddt;
        }

        /**
         * Define el valor de la propiedad rentenddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setRENTENDDT(XMLGregorianCalendar value) {
            this.rentenddt = value;
        }

        /**
         * Obtiene el valor de la propiedad eventtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTTYP() {
            return eventtyp;
        }

        /**
         * Define el valor de la propiedad eventtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTTYP(String value) {
            this.eventtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad eventloc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTLOC() {
            return eventloc;
        }

        /**
         * Define el valor de la propiedad eventloc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTLOC(String value) {
            this.eventloc = value;
        }

        /**
         * Obtiene el valor de la propiedad eventplotno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTPLOTNO() {
            return eventplotno;
        }

        /**
         * Define el valor de la propiedad eventplotno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTPLOTNO(String value) {
            this.eventplotno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventbuildname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTBUILDNAME() {
            return eventbuildname;
        }

        /**
         * Define el valor de la propiedad eventbuildname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTBUILDNAME(String value) {
            this.eventbuildname = value;
        }

        /**
         * Obtiene el valor de la propiedad eventarea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTAREA() {
            return eventarea;
        }

        /**
         * Define el valor de la propiedad eventarea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTAREA(String value) {
            this.eventarea = value;
        }

        /**
         * Obtiene el valor de la propiedad eventemirate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTEMIRATE() {
            return eventemirate;
        }

        /**
         * Define el valor de la propiedad eventemirate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTEMIRATE(String value) {
            this.eventemirate = value;
        }

        /**
         * Obtiene el valor de la propiedad hoteltotarea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOTELTOTAREA() {
            return hoteltotarea;
        }

        /**
         * Define el valor de la propiedad hoteltotarea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOTELTOTAREA(String value) {
            this.hoteltotarea = value;
        }

        /**
         * Obtiene el valor de la propiedad capacity.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCAPACITY() {
            return capacity;
        }

        /**
         * Define el valor de la propiedad capacity.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCAPACITY(BigDecimal value) {
            this.capacity = value;
        }

        /**
         * Obtiene el valor de la propiedad medicalbenef.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDICALBENEF() {
            return medicalbenef;
        }

        /**
         * Define el valor de la propiedad medicalbenef.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDICALBENEF(String value) {
            this.medicalbenef = value;
        }

        /**
         * Obtiene el valor de la propiedad medicalstdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMEDICALSTDT() {
            return medicalstdt;
        }

        /**
         * Define el valor de la propiedad medicalstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMEDICALSTDT(XMLGregorianCalendar value) {
            this.medicalstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad medicalenddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMEDICALENDDT() {
            return medicalenddt;
        }

        /**
         * Define el valor de la propiedad medicalenddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMEDICALENDDT(XMLGregorianCalendar value) {
            this.medicalenddt = value;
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
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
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
         * Obtiene el valor de la propiedad vendcod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDCOD() {
            return vendcod;
        }

        /**
         * Define el valor de la propiedad vendcod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDCOD(String value) {
            this.vendcod = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

        /**
         * Obtiene el valor de la propiedad vendname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Define el valor de la propiedad vendname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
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
     *         <element name="REGEMIRATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="DELIVERYDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="VENDORCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AGENTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AGENTBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AGENTSALESNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REQFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOWN_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VHCVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAINTCOST" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSUAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSTFINAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PERCENTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSUREDBYBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSURANCECOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PREMIUMAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="APPRAISERNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPRAISERVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="APPRAISERDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="ASSETSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ASSETSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ASSETCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="YEAROFMANU" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="APPLNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SUBMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="YEARMODEL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COLOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOOFCYL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ENGINENO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHASSISNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VEHICLECOND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REGNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VENDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="OSPRINC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OSPROF" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "regemirate",
        "regno",
        "regdt",
        "deliverydt",
        "vendorcd",
        "agentname",
        "agentbrn",
        "agentsalesname",
        "ccy",
        "reqfinamt",
        "downamt",
        "vhcval",
        "maintcost",
        "insuamt",
        "asstfinamt",
        "percentamt",
        "insuredbybank",
        "insurancecomp",
        "premiumamt",
        "appraisername",
        "appraiserval",
        "appraiserdt",
        "assetseqno",
        "assetstat",
        "assettyp",
        "assetcat",
        "desc",
        "yearofmanu",
        "applno",
        "makercd",
        "submodel",
        "yearmodel",
        "_class",
        "color",
        "noofcyl",
        "engineno",
        "chassisno",
        "vehiclecond",
        "regtyp",
        "regname",
        "vendname",
        "osprinc",
        "osprof"
    })
    public static class VhcDtls {

        @XmlElement(name = "REGEMIRATE")
        protected String regemirate;
        @XmlElement(name = "REGNO")
        protected String regno;
        @XmlElement(name = "REGDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar regdt;
        @XmlElement(name = "DELIVERYDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar deliverydt;
        @XmlElement(name = "VENDORCD")
        protected String vendorcd;
        @XmlElement(name = "AGENTNAME")
        protected String agentname;
        @XmlElement(name = "AGENTBRN")
        protected String agentbrn;
        @XmlElement(name = "AGENTSALESNAME")
        protected String agentsalesname;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "REQFINAMT")
        protected BigDecimal reqfinamt;
        @XmlElement(name = "DOWN_AMT")
        protected BigDecimal downamt;
        @XmlElement(name = "VHCVAL")
        protected BigDecimal vhcval;
        @XmlElement(name = "MAINTCOST")
        protected BigDecimal maintcost;
        @XmlElement(name = "INSUAMT")
        protected BigDecimal insuamt;
        @XmlElement(name = "ASSTFINAMT")
        protected BigDecimal asstfinamt;
        @XmlElement(name = "PERCENTAMT")
        protected BigDecimal percentamt;
        @XmlElement(name = "INSUREDBYBANK")
        protected String insuredbybank;
        @XmlElement(name = "INSURANCECOMP")
        protected String insurancecomp;
        @XmlElement(name = "PREMIUMAMT")
        protected BigDecimal premiumamt;
        @XmlElement(name = "APPRAISERNAME")
        protected String appraisername;
        @XmlElement(name = "APPRAISERVAL")
        protected BigDecimal appraiserval;
        @XmlElement(name = "APPRAISERDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar appraiserdt;
        @XmlElement(name = "ASSETSEQNO")
        protected BigDecimal assetseqno;
        @XmlElement(name = "ASSETSTAT")
        protected String assetstat;
        @XmlElement(name = "ASSETTYP")
        protected String assettyp;
        @XmlElement(name = "ASSETCAT")
        protected String assetcat;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "YEAROFMANU")
        protected String yearofmanu;
        @XmlElement(name = "APPLNO")
        protected String applno;
        @XmlElement(name = "MAKERCD")
        protected String makercd;
        @XmlElement(name = "SUBMODEL")
        protected String submodel;
        @XmlElement(name = "YEARMODEL")
        protected String yearmodel;
        @XmlElement(name = "CLASS")
        protected String _class;
        @XmlElement(name = "COLOR")
        protected String color;
        @XmlElement(name = "NOOFCYL")
        protected BigDecimal noofcyl;
        @XmlElement(name = "ENGINENO")
        protected String engineno;
        @XmlElement(name = "CHASSISNO")
        protected String chassisno;
        @XmlElement(name = "VEHICLECOND")
        protected String vehiclecond;
        @XmlElement(name = "REGTYP")
        protected String regtyp;
        @XmlElement(name = "REGNAME")
        protected String regname;
        @XmlElement(name = "VENDNAME")
        protected String vendname;
        @XmlElement(name = "OSPRINC")
        protected BigDecimal osprinc;
        @XmlElement(name = "OSPROF")
        protected BigDecimal osprof;

        /**
         * Obtiene el valor de la propiedad regemirate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGEMIRATE() {
            return regemirate;
        }

        /**
         * Define el valor de la propiedad regemirate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGEMIRATE(String value) {
            this.regemirate = value;
        }

        /**
         * Obtiene el valor de la propiedad regno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNO() {
            return regno;
        }

        /**
         * Define el valor de la propiedad regno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNO(String value) {
            this.regno = value;
        }

        /**
         * Obtiene el valor de la propiedad regdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getREGDT() {
            return regdt;
        }

        /**
         * Define el valor de la propiedad regdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setREGDT(XMLGregorianCalendar value) {
            this.regdt = value;
        }

        /**
         * Obtiene el valor de la propiedad deliverydt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDELIVERYDT() {
            return deliverydt;
        }

        /**
         * Define el valor de la propiedad deliverydt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDELIVERYDT(XMLGregorianCalendar value) {
            this.deliverydt = value;
        }

        /**
         * Obtiene el valor de la propiedad vendorcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDORCD() {
            return vendorcd;
        }

        /**
         * Define el valor de la propiedad vendorcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDORCD(String value) {
            this.vendorcd = value;
        }

        /**
         * Obtiene el valor de la propiedad agentname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENTNAME() {
            return agentname;
        }

        /**
         * Define el valor de la propiedad agentname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENTNAME(String value) {
            this.agentname = value;
        }

        /**
         * Obtiene el valor de la propiedad agentbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENTBRN() {
            return agentbrn;
        }

        /**
         * Define el valor de la propiedad agentbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENTBRN(String value) {
            this.agentbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad agentsalesname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGENTSALESNAME() {
            return agentsalesname;
        }

        /**
         * Define el valor de la propiedad agentsalesname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGENTSALESNAME(String value) {
            this.agentsalesname = value;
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
         * Obtiene el valor de la propiedad reqfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getREQFINAMT() {
            return reqfinamt;
        }

        /**
         * Define el valor de la propiedad reqfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setREQFINAMT(BigDecimal value) {
            this.reqfinamt = value;
        }

        /**
         * Obtiene el valor de la propiedad downamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getDOWNAMT() {
            return downamt;
        }

        /**
         * Define el valor de la propiedad downamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setDOWNAMT(BigDecimal value) {
            this.downamt = value;
        }

        /**
         * Obtiene el valor de la propiedad vhcval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVHCVAL() {
            return vhcval;
        }

        /**
         * Define el valor de la propiedad vhcval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVHCVAL(BigDecimal value) {
            this.vhcval = value;
        }

        /**
         * Obtiene el valor de la propiedad maintcost.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAINTCOST() {
            return maintcost;
        }

        /**
         * Define el valor de la propiedad maintcost.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAINTCOST(BigDecimal value) {
            this.maintcost = value;
        }

        /**
         * Obtiene el valor de la propiedad insuamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSUAMT() {
            return insuamt;
        }

        /**
         * Define el valor de la propiedad insuamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSUAMT(BigDecimal value) {
            this.insuamt = value;
        }

        /**
         * Obtiene el valor de la propiedad asstfinamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSTFINAMT() {
            return asstfinamt;
        }

        /**
         * Define el valor de la propiedad asstfinamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSTFINAMT(BigDecimal value) {
            this.asstfinamt = value;
        }

        /**
         * Obtiene el valor de la propiedad percentamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPERCENTAMT() {
            return percentamt;
        }

        /**
         * Define el valor de la propiedad percentamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPERCENTAMT(BigDecimal value) {
            this.percentamt = value;
        }

        /**
         * Obtiene el valor de la propiedad insuredbybank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSUREDBYBANK() {
            return insuredbybank;
        }

        /**
         * Define el valor de la propiedad insuredbybank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSUREDBYBANK(String value) {
            this.insuredbybank = value;
        }

        /**
         * Obtiene el valor de la propiedad insurancecomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSURANCECOMP() {
            return insurancecomp;
        }

        /**
         * Define el valor de la propiedad insurancecomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSURANCECOMP(String value) {
            this.insurancecomp = value;
        }

        /**
         * Obtiene el valor de la propiedad premiumamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPREMIUMAMT() {
            return premiumamt;
        }

        /**
         * Define el valor de la propiedad premiumamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPREMIUMAMT(BigDecimal value) {
            this.premiumamt = value;
        }

        /**
         * Obtiene el valor de la propiedad appraisername.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPRAISERNAME() {
            return appraisername;
        }

        /**
         * Define el valor de la propiedad appraisername.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPRAISERNAME(String value) {
            this.appraisername = value;
        }

        /**
         * Obtiene el valor de la propiedad appraiserval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAPPRAISERVAL() {
            return appraiserval;
        }

        /**
         * Define el valor de la propiedad appraiserval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAPPRAISERVAL(BigDecimal value) {
            this.appraiserval = value;
        }

        /**
         * Obtiene el valor de la propiedad appraiserdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getAPPRAISERDT() {
            return appraiserdt;
        }

        /**
         * Define el valor de la propiedad appraiserdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setAPPRAISERDT(XMLGregorianCalendar value) {
            this.appraiserdt = value;
        }

        /**
         * Obtiene el valor de la propiedad assetseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getASSETSEQNO() {
            return assetseqno;
        }

        /**
         * Define el valor de la propiedad assetseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setASSETSEQNO(BigDecimal value) {
            this.assetseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad assetstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETSTAT() {
            return assetstat;
        }

        /**
         * Define el valor de la propiedad assetstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETSTAT(String value) {
            this.assetstat = value;
        }

        /**
         * Obtiene el valor de la propiedad assettyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETTYP() {
            return assettyp;
        }

        /**
         * Define el valor de la propiedad assettyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETTYP(String value) {
            this.assettyp = value;
        }

        /**
         * Obtiene el valor de la propiedad assetcat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getASSETCAT() {
            return assetcat;
        }

        /**
         * Define el valor de la propiedad assetcat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setASSETCAT(String value) {
            this.assetcat = value;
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
         * Obtiene el valor de la propiedad yearofmanu.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getYEAROFMANU() {
            return yearofmanu;
        }

        /**
         * Define el valor de la propiedad yearofmanu.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setYEAROFMANU(String value) {
            this.yearofmanu = value;
        }

        /**
         * Obtiene el valor de la propiedad applno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAPPLNO() {
            return applno;
        }

        /**
         * Define el valor de la propiedad applno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAPPLNO(String value) {
            this.applno = value;
        }

        /**
         * Obtiene el valor de la propiedad makercd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAKERCD() {
            return makercd;
        }

        /**
         * Define el valor de la propiedad makercd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAKERCD(String value) {
            this.makercd = value;
        }

        /**
         * Obtiene el valor de la propiedad submodel.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUBMODEL() {
            return submodel;
        }

        /**
         * Define el valor de la propiedad submodel.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUBMODEL(String value) {
            this.submodel = value;
        }

        /**
         * Obtiene el valor de la propiedad yearmodel.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getYEARMODEL() {
            return yearmodel;
        }

        /**
         * Define el valor de la propiedad yearmodel.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setYEARMODEL(String value) {
            this.yearmodel = value;
        }

        /**
         * Obtiene el valor de la propiedad class.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLASS() {
            return _class;
        }

        /**
         * Define el valor de la propiedad class.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLASS(String value) {
            this._class = value;
        }

        /**
         * Obtiene el valor de la propiedad color.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLOR() {
            return color;
        }

        /**
         * Define el valor de la propiedad color.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLOR(String value) {
            this.color = value;
        }

        /**
         * Obtiene el valor de la propiedad noofcyl.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOOFCYL() {
            return noofcyl;
        }

        /**
         * Define el valor de la propiedad noofcyl.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOOFCYL(BigDecimal value) {
            this.noofcyl = value;
        }

        /**
         * Obtiene el valor de la propiedad engineno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getENGINENO() {
            return engineno;
        }

        /**
         * Define el valor de la propiedad engineno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setENGINENO(String value) {
            this.engineno = value;
        }

        /**
         * Obtiene el valor de la propiedad chassisno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHASSISNO() {
            return chassisno;
        }

        /**
         * Define el valor de la propiedad chassisno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHASSISNO(String value) {
            this.chassisno = value;
        }

        /**
         * Obtiene el valor de la propiedad vehiclecond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVEHICLECOND() {
            return vehiclecond;
        }

        /**
         * Define el valor de la propiedad vehiclecond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVEHICLECOND(String value) {
            this.vehiclecond = value;
        }

        /**
         * Obtiene el valor de la propiedad regtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGTYP() {
            return regtyp;
        }

        /**
         * Define el valor de la propiedad regtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGTYP(String value) {
            this.regtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad regname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREGNAME() {
            return regname;
        }

        /**
         * Define el valor de la propiedad regname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREGNAME(String value) {
            this.regname = value;
        }

        /**
         * Obtiene el valor de la propiedad vendname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVENDNAME() {
            return vendname;
        }

        /**
         * Define el valor de la propiedad vendname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVENDNAME(String value) {
            this.vendname = value;
        }

        /**
         * Obtiene el valor de la propiedad osprinc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPRINC() {
            return osprinc;
        }

        /**
         * Define el valor de la propiedad osprinc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPRINC(BigDecimal value) {
            this.osprinc = value;
        }

        /**
         * Obtiene el valor de la propiedad osprof.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOSPROF() {
            return osprof;
        }

        /**
         * Define el valor de la propiedad osprof.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOSPROF(BigDecimal value) {
            this.osprof = value;
        }

    }

}
