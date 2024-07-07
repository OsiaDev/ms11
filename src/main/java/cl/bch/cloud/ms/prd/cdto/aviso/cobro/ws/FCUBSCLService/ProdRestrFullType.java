
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ProdRestr-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ProdRestr-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CATG_RES_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CCY_REST_LIST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Branch-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRNDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cust-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ccy-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BGTDLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAXLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Category-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CUSCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSCATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Brn-Ccy-Class" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CLASSCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLASDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Category-Class" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLASSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ccy-Balances" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ATM_CASH_LIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EMI_ROUND_UPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EMI_ROUND_UP_DOWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IRR_DENOM_DCOUNT_MTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="IRR_NUMER_DCOUNT_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEG_RESIDUE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "ProdRestr-Full-Type", propOrder = {
    "prdcode",
    "brnrestlist",
    "catgreslist",
    "ccyrestlist",
    "prddesc",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "branchList",
    "custList",
    "ccyList",
    "categoryList",
    "brnCcyClass",
    "categoryClass",
    "ccyBalances"
})
public class ProdRestrFullType {

    @XmlElement(name = "PRDCODE", required = true)
    protected String prdcode;
    @XmlElement(name = "BRN_REST_LIST")
    protected String brnrestlist;
    @XmlElement(name = "CATG_RES_LIST")
    protected String catgreslist;
    @XmlElement(name = "CCY_REST_LIST")
    protected String ccyrestlist;
    @XmlElement(name = "PRDDESC")
    protected String prddesc;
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
    @XmlElement(name = "Branch-List")
    protected List<ProdRestrFullType.BranchList> branchList;
    @XmlElement(name = "Cust-List")
    protected List<ProdRestrFullType.CustList> custList;
    @XmlElement(name = "Ccy-List")
    protected List<ProdRestrFullType.CcyList> ccyList;
    @XmlElement(name = "Category-List")
    protected List<ProdRestrFullType.CategoryList> categoryList;
    @XmlElement(name = "Brn-Ccy-Class")
    protected ProdRestrFullType.BrnCcyClass brnCcyClass;
    @XmlElement(name = "Category-Class")
    protected ProdRestrFullType.CategoryClass categoryClass;
    @XmlElement(name = "Ccy-Balances")
    protected List<ProdRestrFullType.CcyBalances> ccyBalances;

    /**
     * Obtiene el valor de la propiedad prdcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCODE() {
        return prdcode;
    }

    /**
     * Define el valor de la propiedad prdcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCODE(String value) {
        this.prdcode = value;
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
     * Gets the value of the branchList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the branchList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBranchList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrFullType.BranchList }
     * 
     * 
     * @return
     *     The value of the branchList property.
     */
    public List<ProdRestrFullType.BranchList> getBranchList() {
        if (branchList == null) {
            branchList = new ArrayList<>();
        }
        return this.branchList;
    }

    /**
     * Gets the value of the custList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the custList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCustList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrFullType.CustList }
     * 
     * 
     * @return
     *     The value of the custList property.
     */
    public List<ProdRestrFullType.CustList> getCustList() {
        if (custList == null) {
            custList = new ArrayList<>();
        }
        return this.custList;
    }

    /**
     * Gets the value of the ccyList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ccyList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrFullType.CcyList }
     * 
     * 
     * @return
     *     The value of the ccyList property.
     */
    public List<ProdRestrFullType.CcyList> getCcyList() {
        if (ccyList == null) {
            ccyList = new ArrayList<>();
        }
        return this.ccyList;
    }

    /**
     * Gets the value of the categoryList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the categoryList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCategoryList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrFullType.CategoryList }
     * 
     * 
     * @return
     *     The value of the categoryList property.
     */
    public List<ProdRestrFullType.CategoryList> getCategoryList() {
        if (categoryList == null) {
            categoryList = new ArrayList<>();
        }
        return this.categoryList;
    }

    /**
     * Obtiene el valor de la propiedad brnCcyClass.
     * 
     * @return
     *     possible object is
     *     {@link ProdRestrFullType.BrnCcyClass }
     *     
     */
    public ProdRestrFullType.BrnCcyClass getBrnCcyClass() {
        return brnCcyClass;
    }

    /**
     * Define el valor de la propiedad brnCcyClass.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdRestrFullType.BrnCcyClass }
     *     
     */
    public void setBrnCcyClass(ProdRestrFullType.BrnCcyClass value) {
        this.brnCcyClass = value;
    }

    /**
     * Obtiene el valor de la propiedad categoryClass.
     * 
     * @return
     *     possible object is
     *     {@link ProdRestrFullType.CategoryClass }
     *     
     */
    public ProdRestrFullType.CategoryClass getCategoryClass() {
        return categoryClass;
    }

    /**
     * Define el valor de la propiedad categoryClass.
     * 
     * @param value
     *     allowed object is
     *     {@link ProdRestrFullType.CategoryClass }
     *     
     */
    public void setCategoryClass(ProdRestrFullType.CategoryClass value) {
        this.categoryClass = value;
    }

    /**
     * Gets the value of the ccyBalances property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ccyBalances property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCcyBalances().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdRestrFullType.CcyBalances }
     * 
     * 
     * @return
     *     The value of the ccyBalances property.
     */
    public List<ProdRestrFullType.CcyBalances> getCcyBalances() {
        if (ccyBalances == null) {
            ccyBalances = new ArrayList<>();
        }
        return this.ccyBalances;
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
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRNDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "brn",
        "brndesc"
    })
    public static class BranchList {

        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "BRNDESC")
        protected String brndesc;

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
         * Obtiene el valor de la propiedad brndesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRNDESC() {
            return brndesc;
        }

        /**
         * Define el valor de la propiedad brndesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRNDESC(String value) {
            this.brndesc = value;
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
     *         <element name="CLASSCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLASDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "classcode",
        "clasdesc"
    })
    public static class BrnCcyClass {

        @XmlElement(name = "CLASSCODE")
        protected String classcode;
        @XmlElement(name = "CLASDESC")
        protected String clasdesc;

        /**
         * Obtiene el valor de la propiedad classcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCLASSCODE() {
            return classcode;
        }

        /**
         * Define el valor de la propiedad classcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCLASSCODE(String value) {
            this.classcode = value;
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
     *         <element name="CLASCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLASSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "clascd",
        "classdesc"
    })
    public static class CategoryClass {

        @XmlElement(name = "CLASCD")
        protected String clascd;
        @XmlElement(name = "CLASSDESC")
        protected String classdesc;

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
     *         <element name="CUSCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSCATDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "cuscat",
        "cuscatdes",
        "prdcd"
    })
    public static class CategoryList {

        @XmlElement(name = "CUSCAT")
        protected String cuscat;
        @XmlElement(name = "CUSCATDES")
        protected String cuscatdes;
        @XmlElement(name = "PRDCD")
        protected String prdcd;

        /**
         * Obtiene el valor de la propiedad cuscat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSCAT() {
            return cuscat;
        }

        /**
         * Define el valor de la propiedad cuscat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSCAT(String value) {
            this.cuscat = value;
        }

        /**
         * Obtiene el valor de la propiedad cuscatdes.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSCATDES() {
            return cuscatdes;
        }

        /**
         * Define el valor de la propiedad cuscatdes.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSCATDES(String value) {
            this.cuscatdes = value;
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
     *         <element name="ATM_CASH_LIMIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CCYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EMI_ROUND_UPTO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EMI_ROUND_UP_DOWN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IRR_DENOM_DCOUNT_MTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="IRR_NUMER_DCOUNT_METH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEG_RESIDUE_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RESIDUAL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "atmcashlimit",
        "ccycd",
        "emiroundupto",
        "emiroundupdown",
        "irrdenomdcountmth",
        "irrnumerdcountmeth",
        "negresidueamt",
        "residualamount"
    })
    public static class CcyBalances {

        @XmlElement(name = "ATM_CASH_LIMIT")
        protected BigDecimal atmcashlimit;
        @XmlElement(name = "CCYCD")
        protected String ccycd;
        @XmlElement(name = "EMI_ROUND_UPTO")
        protected BigDecimal emiroundupto;
        @XmlElement(name = "EMI_ROUND_UP_DOWN")
        protected String emiroundupdown;
        @XmlElement(name = "IRR_DENOM_DCOUNT_MTH")
        protected String irrdenomdcountmth;
        @XmlElement(name = "IRR_NUMER_DCOUNT_METH")
        protected String irrnumerdcountmeth;
        @XmlElement(name = "NEG_RESIDUE_AMT")
        protected BigDecimal negresidueamt;
        @XmlElement(name = "RESIDUAL_AMOUNT")
        protected BigDecimal residualamount;

        /**
         * Obtiene el valor de la propiedad atmcashlimit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getATMCASHLIMIT() {
            return atmcashlimit;
        }

        /**
         * Define el valor de la propiedad atmcashlimit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setATMCASHLIMIT(BigDecimal value) {
            this.atmcashlimit = value;
        }

        /**
         * Obtiene el valor de la propiedad ccycd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYCD() {
            return ccycd;
        }

        /**
         * Define el valor de la propiedad ccycd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYCD(String value) {
            this.ccycd = value;
        }

        /**
         * Obtiene el valor de la propiedad emiroundupto.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEMIROUNDUPTO() {
            return emiroundupto;
        }

        /**
         * Define el valor de la propiedad emiroundupto.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEMIROUNDUPTO(BigDecimal value) {
            this.emiroundupto = value;
        }

        /**
         * Obtiene el valor de la propiedad emiroundupdown.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEMIROUNDUPDOWN() {
            return emiroundupdown;
        }

        /**
         * Define el valor de la propiedad emiroundupdown.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEMIROUNDUPDOWN(String value) {
            this.emiroundupdown = value;
        }

        /**
         * Obtiene el valor de la propiedad irrdenomdcountmth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRDENOMDCOUNTMTH() {
            return irrdenomdcountmth;
        }

        /**
         * Define el valor de la propiedad irrdenomdcountmth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRDENOMDCOUNTMTH(String value) {
            this.irrdenomdcountmth = value;
        }

        /**
         * Obtiene el valor de la propiedad irrnumerdcountmeth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIRRNUMERDCOUNTMETH() {
            return irrnumerdcountmeth;
        }

        /**
         * Define el valor de la propiedad irrnumerdcountmeth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIRRNUMERDCOUNTMETH(String value) {
            this.irrnumerdcountmeth = value;
        }

        /**
         * Obtiene el valor de la propiedad negresidueamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGRESIDUEAMT() {
            return negresidueamt;
        }

        /**
         * Define el valor de la propiedad negresidueamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGRESIDUEAMT(BigDecimal value) {
            this.negresidueamt = value;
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
     *         <element name="BGTDLCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCYDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAXLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "bgtdlccy",
        "ccydesc",
        "maxlnamt",
        "minlnamt",
        "prdcd"
    })
    public static class CcyList {

        @XmlElement(name = "BGTDLCCY")
        protected String bgtdlccy;
        @XmlElement(name = "CCYDESC")
        protected String ccydesc;
        @XmlElement(name = "MAXLNAMT")
        protected BigDecimal maxlnamt;
        @XmlElement(name = "MINLNAMT")
        protected BigDecimal minlnamt;
        @XmlElement(name = "PRDCD")
        protected String prdcd;

        /**
         * Obtiene el valor de la propiedad bgtdlccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBGTDLCCY() {
            return bgtdlccy;
        }

        /**
         * Define el valor de la propiedad bgtdlccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBGTDLCCY(String value) {
            this.bgtdlccy = value;
        }

        /**
         * Obtiene el valor de la propiedad ccydesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCYDESC() {
            return ccydesc;
        }

        /**
         * Define el valor de la propiedad ccydesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCYDESC(String value) {
            this.ccydesc = value;
        }

        /**
         * Obtiene el valor de la propiedad maxlnamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXLNAMT() {
            return maxlnamt;
        }

        /**
         * Define el valor de la propiedad maxlnamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXLNAMT(BigDecimal value) {
            this.maxlnamt = value;
        }

        /**
         * Obtiene el valor de la propiedad minlnamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINLNAMT() {
            return minlnamt;
        }

        /**
         * Define el valor de la propiedad minlnamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINLNAMT(BigDecimal value) {
            this.minlnamt = value;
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
     *         <element name="ALLOWED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSDES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "allowed",
        "cusno",
        "cusdes",
        "prdcd"
    })
    public static class CustList {

        @XmlElement(name = "ALLOWED")
        protected String allowed;
        @XmlElement(name = "CUSNO")
        protected String cusno;
        @XmlElement(name = "CUSDES")
        protected String cusdes;
        @XmlElement(name = "PRDCD")
        protected String prdcd;

        /**
         * Obtiene el valor de la propiedad allowed.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALLOWED() {
            return allowed;
        }

        /**
         * Define el valor de la propiedad allowed.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALLOWED(String value) {
            this.allowed = value;
        }

        /**
         * Obtiene el valor de la propiedad cusno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSNO() {
            return cusno;
        }

        /**
         * Define el valor de la propiedad cusno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSNO(String value) {
            this.cusno = value;
        }

        /**
         * Obtiene el valor de la propiedad cusdes.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSDES() {
            return cusdes;
        }

        /**
         * Define el valor de la propiedad cusdes.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSDES(String value) {
            this.cusdes = value;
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

    }

}
