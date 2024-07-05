
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ProdEvent-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ProdEvent-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLASS_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Prod-Events" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EVTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EVTDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Prod-Event-Acct-Rule" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="RUL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Prd-Event-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DRCR_IND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="NETTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ROLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVALREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVALPRFGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVALLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVALRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="REVALTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="HOLTREAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="GAAPIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="BALCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="DELINQPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *                   <element name="Prod-Event-Adv-Rules" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Prod-Event-Adv-Entry" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                                       <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="Prod-Event-Chg" maxOccurs="unbounded" minOccurs="0">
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
 *                   <element name="Prod-Event-Polc" maxOccurs="unbounded" minOccurs="0">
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
 *                   <element name="Prod-Event-Udf-C" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Prod-Event-Udf-N" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DATATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Prod-Event-Udf-D" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "ProdEvent-Modify-IO-Type", propOrder = {
    "prdcd",
    "clascd",
    "classdesc",
    "prodEvents"
})
public class ProdEventModifyIOType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "CLASCD")
    protected String clascd;
    @XmlElement(name = "CLASS_DESC")
    protected String classdesc;
    @XmlElement(name = "Prod-Events")
    protected List<ProdEventModifyIOType.ProdEvents> prodEvents;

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
     * Gets the value of the prodEvents property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the prodEvents property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProdEvents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdEventModifyIOType.ProdEvents }
     * 
     * 
     * @return
     *     The value of the prodEvents property.
     */
    public List<ProdEventModifyIOType.ProdEvents> getProdEvents() {
        if (prodEvents == null) {
            prodEvents = new ArrayList<>();
        }
        return this.prodEvents;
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
     *         <element name="EVTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EVTDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Prod-Event-Acct-Rule" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="RUL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Prd-Event-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DRCR_IND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="NETTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ROLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVALREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVALPRFGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVALLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVALRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="REVALTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="HOLTREAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="GAAPIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="BALCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="DELINQPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
     *         <element name="Prod-Event-Adv-Rules" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Prod-Event-Adv-Entry" maxOccurs="unbounded" minOccurs="0">
     *                     <complexType>
     *                       <complexContent>
     *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           <sequence>
     *                             <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                             <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
     *         <element name="Prod-Event-Chg" maxOccurs="unbounded" minOccurs="0">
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
     *         <element name="Prod-Event-Polc" maxOccurs="unbounded" minOccurs="0">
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
     *         <element name="Prod-Event-Udf-C" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Prod-Event-Udf-N" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DATATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Prod-Event-Udf-D" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="FLDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FLDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "evtcode",
        "esn",
        "evtdes",
        "prodEventAcctRule",
        "prodEventAdvRules",
        "prodEventChg",
        "prodEventPolc",
        "prodEventUdfC",
        "prodEventUdfN",
        "prodEventUdfD"
    })
    public static class ProdEvents {

        @XmlElement(name = "EVTCODE")
        protected String evtcode;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "EVTDES")
        protected String evtdes;
        @XmlElement(name = "Prod-Event-Acct-Rule")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventAcctRule> prodEventAcctRule;
        @XmlElement(name = "Prod-Event-Adv-Rules")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventAdvRules> prodEventAdvRules;
        @XmlElement(name = "Prod-Event-Chg")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventChg> prodEventChg;
        @XmlElement(name = "Prod-Event-Polc")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventPolc> prodEventPolc;
        @XmlElement(name = "Prod-Event-Udf-C")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventUdfC> prodEventUdfC;
        @XmlElement(name = "Prod-Event-Udf-N")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventUdfN> prodEventUdfN;
        @XmlElement(name = "Prod-Event-Udf-D")
        protected List<ProdEventModifyIOType.ProdEvents.ProdEventUdfD> prodEventUdfD;

        /**
         * Obtiene el valor de la propiedad evtcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVTCODE() {
            return evtcode;
        }

        /**
         * Define el valor de la propiedad evtcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVTCODE(String value) {
            this.evtcode = value;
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
         * Obtiene el valor de la propiedad evtdes.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVTDES() {
            return evtdes;
        }

        /**
         * Define el valor de la propiedad evtdes.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVTDES(String value) {
            this.evtdes = value;
        }

        /**
         * Gets the value of the prodEventAcctRule property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventAcctRule property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventAcctRule().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventAcctRule }
         * 
         * 
         * @return
         *     The value of the prodEventAcctRule property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventAcctRule> getProdEventAcctRule() {
            if (prodEventAcctRule == null) {
                prodEventAcctRule = new ArrayList<>();
            }
            return this.prodEventAcctRule;
        }

        /**
         * Gets the value of the prodEventAdvRules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventAdvRules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventAdvRules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventAdvRules }
         * 
         * 
         * @return
         *     The value of the prodEventAdvRules property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventAdvRules> getProdEventAdvRules() {
            if (prodEventAdvRules == null) {
                prodEventAdvRules = new ArrayList<>();
            }
            return this.prodEventAdvRules;
        }

        /**
         * Gets the value of the prodEventChg property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventChg property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventChg().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventChg }
         * 
         * 
         * @return
         *     The value of the prodEventChg property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventChg> getProdEventChg() {
            if (prodEventChg == null) {
                prodEventChg = new ArrayList<>();
            }
            return this.prodEventChg;
        }

        /**
         * Gets the value of the prodEventPolc property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventPolc property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventPolc().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventPolc }
         * 
         * 
         * @return
         *     The value of the prodEventPolc property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventPolc> getProdEventPolc() {
            if (prodEventPolc == null) {
                prodEventPolc = new ArrayList<>();
            }
            return this.prodEventPolc;
        }

        /**
         * Gets the value of the prodEventUdfC property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventUdfC property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventUdfC().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventUdfC }
         * 
         * 
         * @return
         *     The value of the prodEventUdfC property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventUdfC> getProdEventUdfC() {
            if (prodEventUdfC == null) {
                prodEventUdfC = new ArrayList<>();
            }
            return this.prodEventUdfC;
        }

        /**
         * Gets the value of the prodEventUdfN property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventUdfN property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventUdfN().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventUdfN }
         * 
         * 
         * @return
         *     The value of the prodEventUdfN property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventUdfN> getProdEventUdfN() {
            if (prodEventUdfN == null) {
                prodEventUdfN = new ArrayList<>();
            }
            return this.prodEventUdfN;
        }

        /**
         * Gets the value of the prodEventUdfD property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the prodEventUdfD property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getProdEventUdfD().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ProdEventModifyIOType.ProdEvents.ProdEventUdfD }
         * 
         * 
         * @return
         *     The value of the prodEventUdfD property.
         */
        public List<ProdEventModifyIOType.ProdEvents.ProdEventUdfD> getProdEventUdfD() {
            if (prodEventUdfD == null) {
                prodEventUdfD = new ArrayList<>();
            }
            return this.prodEventUdfD;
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
         *         <element name="RUL_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Prd-Event-Acct-Entry" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DRCR_IND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="NETTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ROLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVALREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVALPRFGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVALLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVALRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="REVALTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="HOLTREAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="GAAPIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="BALCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="DELINQPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="ENTPRNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "rulno",
            "cond",
            "prdEventAcctEntry"
        })
        public static class ProdEventAcctRule {

            @XmlElement(name = "RUL_NO")
            protected BigDecimal rulno;
            @XmlElement(name = "COND")
            protected String cond;
            @XmlElement(name = "Prd-Event-Acct-Entry")
            protected List<ProdEventModifyIOType.ProdEvents.ProdEventAcctRule.PrdEventAcctEntry> prdEventAcctEntry;

            /**
             * Obtiene el valor de la propiedad rulno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRULNO() {
                return rulno;
            }

            /**
             * Define el valor de la propiedad rulno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRULNO(BigDecimal value) {
                this.rulno = value;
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
             * Gets the value of the prdEventAcctEntry property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the prdEventAcctEntry property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getPrdEventAcctEntry().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProdEventModifyIOType.ProdEvents.ProdEventAcctRule.PrdEventAcctEntry }
             * 
             * 
             * @return
             *     The value of the prdEventAcctEntry property.
             */
            public List<ProdEventModifyIOType.ProdEvents.ProdEventAcctRule.PrdEventAcctEntry> getPrdEventAcctEntry() {
                if (prdEventAcctEntry == null) {
                    prdEventAcctEntry = new ArrayList<>();
                }
                return this.prdEventAcctEntry;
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
             *         <element name="DRCR_IND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="NETTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ACCROLECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="ROLTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="AMTTAGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVALREQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVALPRFGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVALLOSSGL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVALRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="REVALTXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="HOLTREAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="GAAPIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="BALCHK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         <element name="DELINQPROD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "drcrind1",
                "nettind",
                "accrolecd",
                "amttag",
                "roltyp",
                "amttagtype",
                "mishead",
                "revalreqd",
                "revalprfgl",
                "revallossgl",
                "revalratecd",
                "revaltxncd",
                "holtreat",
                "gaapind",
                "balchk",
                "delinqprod",
                "entprno"
            })
            public static class PrdEventAcctEntry {

                @XmlElement(name = "TXNCD")
                protected String txncd;
                @XmlElement(name = "DRCR_IND1")
                protected String drcrind1;
                @XmlElement(name = "NETTIND")
                protected String nettind;
                @XmlElement(name = "ACCROLECD")
                protected String accrolecd;
                @XmlElement(name = "AMTTAG")
                protected String amttag;
                @XmlElement(name = "ROLTYP")
                protected String roltyp;
                @XmlElement(name = "AMTTAGTYPE")
                protected String amttagtype;
                @XmlElement(name = "MISHEAD")
                protected String mishead;
                @XmlElement(name = "REVALREQD")
                protected String revalreqd;
                @XmlElement(name = "REVALPRFGL")
                protected String revalprfgl;
                @XmlElement(name = "REVALLOSSGL")
                protected String revallossgl;
                @XmlElement(name = "REVALRATECD")
                protected String revalratecd;
                @XmlElement(name = "REVALTXNCD")
                protected String revaltxncd;
                @XmlElement(name = "HOLTREAT")
                protected String holtreat;
                @XmlElement(name = "GAAPIND")
                protected String gaapind;
                @XmlElement(name = "BALCHK")
                protected String balchk;
                @XmlElement(name = "DELINQPROD")
                protected String delinqprod;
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
                 * Obtiene el valor de la propiedad drcrind1.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDRCRIND1() {
                    return drcrind1;
                }

                /**
                 * Define el valor de la propiedad drcrind1.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDRCRIND1(String value) {
                    this.drcrind1 = value;
                }

                /**
                 * Obtiene el valor de la propiedad nettind.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getNETTIND() {
                    return nettind;
                }

                /**
                 * Define el valor de la propiedad nettind.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setNETTIND(String value) {
                    this.nettind = value;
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
                 * Obtiene el valor de la propiedad roltyp.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getROLTYP() {
                    return roltyp;
                }

                /**
                 * Define el valor de la propiedad roltyp.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setROLTYP(String value) {
                    this.roltyp = value;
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
                 * Obtiene el valor de la propiedad revalreqd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVALREQD() {
                    return revalreqd;
                }

                /**
                 * Define el valor de la propiedad revalreqd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVALREQD(String value) {
                    this.revalreqd = value;
                }

                /**
                 * Obtiene el valor de la propiedad revalprfgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVALPRFGL() {
                    return revalprfgl;
                }

                /**
                 * Define el valor de la propiedad revalprfgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVALPRFGL(String value) {
                    this.revalprfgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad revallossgl.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVALLOSSGL() {
                    return revallossgl;
                }

                /**
                 * Define el valor de la propiedad revallossgl.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVALLOSSGL(String value) {
                    this.revallossgl = value;
                }

                /**
                 * Obtiene el valor de la propiedad revalratecd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVALRATECD() {
                    return revalratecd;
                }

                /**
                 * Define el valor de la propiedad revalratecd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVALRATECD(String value) {
                    this.revalratecd = value;
                }

                /**
                 * Obtiene el valor de la propiedad revaltxncd.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getREVALTXNCD() {
                    return revaltxncd;
                }

                /**
                 * Define el valor de la propiedad revaltxncd.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setREVALTXNCD(String value) {
                    this.revaltxncd = value;
                }

                /**
                 * Obtiene el valor de la propiedad holtreat.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getHOLTREAT() {
                    return holtreat;
                }

                /**
                 * Define el valor de la propiedad holtreat.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setHOLTREAT(String value) {
                    this.holtreat = value;
                }

                /**
                 * Obtiene el valor de la propiedad gaapind.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGAAPIND() {
                    return gaapind;
                }

                /**
                 * Define el valor de la propiedad gaapind.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGAAPIND(String value) {
                    this.gaapind = value;
                }

                /**
                 * Obtiene el valor de la propiedad balchk.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBALCHK() {
                    return balchk;
                }

                /**
                 * Define el valor de la propiedad balchk.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBALCHK(String value) {
                    this.balchk = value;
                }

                /**
                 * Obtiene el valor de la propiedad delinqprod.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDELINQPROD() {
                    return delinqprod;
                }

                /**
                 * Define el valor de la propiedad delinqprod.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDELINQPROD(String value) {
                    this.delinqprod = value;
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
         *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Prod-Event-Adv-Entry" maxOccurs="unbounded" minOccurs="0">
         *           <complexType>
         *             <complexContent>
         *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 <sequence>
         *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="GENTIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *                   <element name="CHGREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "cond",
            "prodEventAdvEntry"
        })
        public static class ProdEventAdvRules {

            @XmlElement(name = "COND")
            protected String cond;
            @XmlElement(name = "Prod-Event-Adv-Entry")
            protected List<ProdEventModifyIOType.ProdEvents.ProdEventAdvRules.ProdEventAdvEntry> prodEventAdvEntry;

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
             * Gets the value of the prodEventAdvEntry property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the prodEventAdvEntry property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getProdEventAdvEntry().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ProdEventModifyIOType.ProdEvents.ProdEventAdvRules.ProdEventAdvEntry }
             * 
             * 
             * @return
             *     The value of the prodEventAdvEntry property.
             */
            public List<ProdEventModifyIOType.ProdEvents.ProdEventAdvRules.ProdEventAdvEntry> getProdEventAdvEntry() {
                if (prodEventAdvEntry == null) {
                    prodEventAdvEntry = new ArrayList<>();
                }
                return this.prodEventAdvEntry;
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
             *         <element name="SUPPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                "suppress",
                "priority",
                "chgreq",
                "frmt"
            })
            public static class ProdEventAdvEntry {

                @XmlElement(name = "MSGTYPE")
                protected String msgtype;
                @XmlElement(name = "GENTIME")
                protected String gentime;
                @XmlElement(name = "SUPPRESS")
                protected String suppress;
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
        public static class ProdEventChg {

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
        public static class ProdEventPolc {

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
         *         <element name="FIELDNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "fieldname",
            "desc",
            "datatype",
            "fldno"
        })
        public static class ProdEventUdfC {

            @XmlElement(name = "FIELDNAME")
            protected String fieldname;
            @XmlElement(name = "DESC")
            protected String desc;
            @XmlElement(name = "DATA_TYPE")
            protected String datatype;
            @XmlElement(name = "FLDNO")
            protected BigDecimal fldno;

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
             * Obtiene el valor de la propiedad datatype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDATATYPE() {
                return datatype;
            }

            /**
             * Define el valor de la propiedad datatype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDATATYPE(String value) {
                this.datatype = value;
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
         *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DATA_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "fldname",
            "desc",
            "datatype",
            "fldno"
        })
        public static class ProdEventUdfD {

            @XmlElement(name = "FLDNAME")
            protected String fldname;
            @XmlElement(name = "DESC")
            protected String desc;
            @XmlElement(name = "DATA_TYPE")
            protected String datatype;
            @XmlElement(name = "FLDNO")
            protected BigDecimal fldno;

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
             * Obtiene el valor de la propiedad datatype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDATATYPE() {
                return datatype;
            }

            /**
             * Define el valor de la propiedad datatype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDATATYPE(String value) {
                this.datatype = value;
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
         *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DATATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "fldname",
            "desc",
            "datatyp",
            "fldno"
        })
        public static class ProdEventUdfN {

            @XmlElement(name = "FLDNAME")
            protected String fldname;
            @XmlElement(name = "DESC")
            protected String desc;
            @XmlElement(name = "DATATYP")
            protected String datatyp;
            @XmlElement(name = "FLDNO")
            protected BigDecimal fldno;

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
             * Obtiene el valor de la propiedad datatyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDATATYP() {
                return datatyp;
            }

            /**
             * Define el valor de la propiedad datatyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDATATYP(String value) {
                this.datatyp = value;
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

    }

}
