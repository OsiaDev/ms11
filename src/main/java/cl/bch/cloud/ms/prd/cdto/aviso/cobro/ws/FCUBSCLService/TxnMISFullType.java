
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
 * <p>Clase Java para TxnMIS-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnMIS-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RELACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RELETED_REFERENCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MISHEAD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RATEFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFINANCE_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REFRATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CALCMETH1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REFSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="REFRATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COSTCD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COSTCD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COSTCD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COSTCD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COSTCD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MISGRPCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MISGRPTXN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNDMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MISGRPFUN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNMIS10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Txnmisdetails" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Compmisdetails" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Fundmisdetails" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Control" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Balance-Trnsfer-Log-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PERIOD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIN_YEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GL_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REFERENCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSFER_IND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MIS_CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TXN_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="OLD_MIS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NEW_MIS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "TxnMIS-Full-Type", propOrder = {
    "conrefno",
    "misgrp",
    "relacc",
    "reletedreference",
    "mishead",
    "rateflg",
    "poolcd",
    "refinancerate",
    "refratetyp",
    "calcmeth1",
    "refspread",
    "refratecd",
    "costcd1",
    "costcd2",
    "costcd3",
    "costcd4",
    "costcd5",
    "txnmis1",
    "txnmis10",
    "txnmis2",
    "txnmis3",
    "txnmis4",
    "txnmis5",
    "txnmis6",
    "txnmis7",
    "txnmis8",
    "txnmis9",
    "misgrpcomp",
    "misgrptxn",
    "compmis1",
    "compmis10",
    "compmis2",
    "compmis3",
    "compmis4",
    "compmis5",
    "compmis6",
    "compmis7",
    "compmis8",
    "compmis9",
    "fundmis1",
    "fundmis10",
    "fundmis2",
    "fundmis3",
    "fundmis4",
    "fundmis5",
    "fundmis6",
    "fundmis7",
    "fundmis8",
    "fundmis9",
    "misgrpfun",
    "tranmis1",
    "tranmis2",
    "tranmis3",
    "tranmis4",
    "tranmis5",
    "tranmis6",
    "tranmis7",
    "tranmis8",
    "tranmis9",
    "tranmis10",
    "commis1",
    "commis2",
    "commis3",
    "commis4",
    "commis5",
    "commis6",
    "commis7",
    "commis8",
    "commis9",
    "commis10",
    "funmis1",
    "funmis2",
    "funmis3",
    "funmis4",
    "funmis5",
    "funmis6",
    "funmis7",
    "funmis8",
    "funmis9",
    "funmis10",
    "txnmisdetails",
    "compmisdetails",
    "fundmisdetails",
    "control",
    "balanceTrnsferLogDetails"
})
public class TxnMISFullType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "MISGRP")
    protected String misgrp;
    @XmlElement(name = "RELACC")
    protected String relacc;
    @XmlElement(name = "RELETED_REFERENCE")
    protected String reletedreference;
    @XmlElement(name = "MISHEAD")
    protected String mishead;
    @XmlElement(name = "RATEFLG")
    protected String rateflg;
    @XmlElement(name = "POOLCD")
    protected String poolcd;
    @XmlElement(name = "REFINANCE_RATE")
    protected BigDecimal refinancerate;
    @XmlElement(name = "REFRATETYP")
    protected String refratetyp;
    @XmlElement(name = "CALCMETH1")
    protected String calcmeth1;
    @XmlElement(name = "REFSPREAD")
    protected BigDecimal refspread;
    @XmlElement(name = "REFRATECD")
    protected String refratecd;
    @XmlElement(name = "COSTCD1")
    protected String costcd1;
    @XmlElement(name = "COSTCD2")
    protected String costcd2;
    @XmlElement(name = "COSTCD3")
    protected String costcd3;
    @XmlElement(name = "COSTCD4")
    protected String costcd4;
    @XmlElement(name = "COSTCD5")
    protected String costcd5;
    @XmlElement(name = "TXNMIS1")
    protected String txnmis1;
    @XmlElement(name = "TXNMIS10")
    protected String txnmis10;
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
    @XmlElement(name = "MISGRPCOMP")
    protected String misgrpcomp;
    @XmlElement(name = "MISGRPTXN")
    protected String misgrptxn;
    @XmlElement(name = "COMPMIS1")
    protected String compmis1;
    @XmlElement(name = "COMPMIS10")
    protected String compmis10;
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
    @XmlElement(name = "FUNDMIS1")
    protected String fundmis1;
    @XmlElement(name = "FUNDMIS10")
    protected String fundmis10;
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
    @XmlElement(name = "MISGRPFUN")
    protected String misgrpfun;
    @XmlElement(name = "TRANMIS1")
    protected String tranmis1;
    @XmlElement(name = "TRANMIS2")
    protected String tranmis2;
    @XmlElement(name = "TRANMIS3")
    protected String tranmis3;
    @XmlElement(name = "TRANMIS4")
    protected String tranmis4;
    @XmlElement(name = "TRANMIS5")
    protected String tranmis5;
    @XmlElement(name = "TRANMIS6")
    protected String tranmis6;
    @XmlElement(name = "TRANMIS7")
    protected String tranmis7;
    @XmlElement(name = "TRANMIS8")
    protected String tranmis8;
    @XmlElement(name = "TRANMIS9")
    protected String tranmis9;
    @XmlElement(name = "TRANMIS10")
    protected String tranmis10;
    @XmlElement(name = "COMMIS1")
    protected String commis1;
    @XmlElement(name = "COMMIS2")
    protected String commis2;
    @XmlElement(name = "COMMIS3")
    protected String commis3;
    @XmlElement(name = "COMMIS4")
    protected String commis4;
    @XmlElement(name = "COMMIS5")
    protected String commis5;
    @XmlElement(name = "COMMIS6")
    protected String commis6;
    @XmlElement(name = "COMMIS7")
    protected String commis7;
    @XmlElement(name = "COMMIS8")
    protected String commis8;
    @XmlElement(name = "COMMIS9")
    protected String commis9;
    @XmlElement(name = "COMMIS10")
    protected String commis10;
    @XmlElement(name = "FUNMIS1")
    protected String funmis1;
    @XmlElement(name = "FUNMIS2")
    protected String funmis2;
    @XmlElement(name = "FUNMIS3")
    protected String funmis3;
    @XmlElement(name = "FUNMIS4")
    protected String funmis4;
    @XmlElement(name = "FUNMIS5")
    protected String funmis5;
    @XmlElement(name = "FUNMIS6")
    protected String funmis6;
    @XmlElement(name = "FUNMIS7")
    protected String funmis7;
    @XmlElement(name = "FUNMIS8")
    protected String funmis8;
    @XmlElement(name = "FUNMIS9")
    protected String funmis9;
    @XmlElement(name = "FUNMIS10")
    protected String funmis10;
    @XmlElement(name = "Txnmisdetails")
    protected List<TxnMISFullType.Txnmisdetails> txnmisdetails;
    @XmlElement(name = "Compmisdetails")
    protected List<TxnMISFullType.Compmisdetails> compmisdetails;
    @XmlElement(name = "Fundmisdetails")
    protected List<TxnMISFullType.Fundmisdetails> fundmisdetails;
    @XmlElement(name = "Control")
    protected TxnMISFullType.Control control;
    @XmlElement(name = "Balance-Trnsfer-Log-Details")
    protected List<TxnMISFullType.BalanceTrnsferLogDetails> balanceTrnsferLogDetails;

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
     * Obtiene el valor de la propiedad reletedreference.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRELETEDREFERENCE() {
        return reletedreference;
    }

    /**
     * Define el valor de la propiedad reletedreference.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRELETEDREFERENCE(String value) {
        this.reletedreference = value;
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
     * Obtiene el valor de la propiedad rateflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATEFLG() {
        return rateflg;
    }

    /**
     * Define el valor de la propiedad rateflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATEFLG(String value) {
        this.rateflg = value;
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
     * Obtiene el valor de la propiedad refinancerate.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getREFINANCERATE() {
        return refinancerate;
    }

    /**
     * Define el valor de la propiedad refinancerate.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setREFINANCERATE(BigDecimal value) {
        this.refinancerate = value;
    }

    /**
     * Obtiene el valor de la propiedad refratetyp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFRATETYP() {
        return refratetyp;
    }

    /**
     * Define el valor de la propiedad refratetyp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFRATETYP(String value) {
        this.refratetyp = value;
    }

    /**
     * Obtiene el valor de la propiedad calcmeth1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCALCMETH1() {
        return calcmeth1;
    }

    /**
     * Define el valor de la propiedad calcmeth1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCALCMETH1(String value) {
        this.calcmeth1 = value;
    }

    /**
     * Obtiene el valor de la propiedad refspread.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getREFSPREAD() {
        return refspread;
    }

    /**
     * Define el valor de la propiedad refspread.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setREFSPREAD(BigDecimal value) {
        this.refspread = value;
    }

    /**
     * Obtiene el valor de la propiedad refratecd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFRATECD() {
        return refratecd;
    }

    /**
     * Define el valor de la propiedad refratecd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFRATECD(String value) {
        this.refratecd = value;
    }

    /**
     * Obtiene el valor de la propiedad costcd1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOSTCD1() {
        return costcd1;
    }

    /**
     * Define el valor de la propiedad costcd1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOSTCD1(String value) {
        this.costcd1 = value;
    }

    /**
     * Obtiene el valor de la propiedad costcd2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOSTCD2() {
        return costcd2;
    }

    /**
     * Define el valor de la propiedad costcd2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOSTCD2(String value) {
        this.costcd2 = value;
    }

    /**
     * Obtiene el valor de la propiedad costcd3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOSTCD3() {
        return costcd3;
    }

    /**
     * Define el valor de la propiedad costcd3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOSTCD3(String value) {
        this.costcd3 = value;
    }

    /**
     * Obtiene el valor de la propiedad costcd4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOSTCD4() {
        return costcd4;
    }

    /**
     * Define el valor de la propiedad costcd4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOSTCD4(String value) {
        this.costcd4 = value;
    }

    /**
     * Obtiene el valor de la propiedad costcd5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOSTCD5() {
        return costcd5;
    }

    /**
     * Define el valor de la propiedad costcd5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOSTCD5(String value) {
        this.costcd5 = value;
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
     * Obtiene el valor de la propiedad misgrpfun.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMISGRPFUN() {
        return misgrpfun;
    }

    /**
     * Define el valor de la propiedad misgrpfun.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMISGRPFUN(String value) {
        this.misgrpfun = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS1() {
        return tranmis1;
    }

    /**
     * Define el valor de la propiedad tranmis1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS1(String value) {
        this.tranmis1 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS2() {
        return tranmis2;
    }

    /**
     * Define el valor de la propiedad tranmis2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS2(String value) {
        this.tranmis2 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS3() {
        return tranmis3;
    }

    /**
     * Define el valor de la propiedad tranmis3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS3(String value) {
        this.tranmis3 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS4() {
        return tranmis4;
    }

    /**
     * Define el valor de la propiedad tranmis4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS4(String value) {
        this.tranmis4 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS5() {
        return tranmis5;
    }

    /**
     * Define el valor de la propiedad tranmis5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS5(String value) {
        this.tranmis5 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis6.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS6() {
        return tranmis6;
    }

    /**
     * Define el valor de la propiedad tranmis6.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS6(String value) {
        this.tranmis6 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis7.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS7() {
        return tranmis7;
    }

    /**
     * Define el valor de la propiedad tranmis7.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS7(String value) {
        this.tranmis7 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis8.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS8() {
        return tranmis8;
    }

    /**
     * Define el valor de la propiedad tranmis8.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS8(String value) {
        this.tranmis8 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis9.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS9() {
        return tranmis9;
    }

    /**
     * Define el valor de la propiedad tranmis9.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS9(String value) {
        this.tranmis9 = value;
    }

    /**
     * Obtiene el valor de la propiedad tranmis10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANMIS10() {
        return tranmis10;
    }

    /**
     * Define el valor de la propiedad tranmis10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANMIS10(String value) {
        this.tranmis10 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS1() {
        return commis1;
    }

    /**
     * Define el valor de la propiedad commis1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS1(String value) {
        this.commis1 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS2() {
        return commis2;
    }

    /**
     * Define el valor de la propiedad commis2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS2(String value) {
        this.commis2 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS3() {
        return commis3;
    }

    /**
     * Define el valor de la propiedad commis3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS3(String value) {
        this.commis3 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS4() {
        return commis4;
    }

    /**
     * Define el valor de la propiedad commis4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS4(String value) {
        this.commis4 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS5() {
        return commis5;
    }

    /**
     * Define el valor de la propiedad commis5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS5(String value) {
        this.commis5 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis6.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS6() {
        return commis6;
    }

    /**
     * Define el valor de la propiedad commis6.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS6(String value) {
        this.commis6 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis7.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS7() {
        return commis7;
    }

    /**
     * Define el valor de la propiedad commis7.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS7(String value) {
        this.commis7 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis8.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS8() {
        return commis8;
    }

    /**
     * Define el valor de la propiedad commis8.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS8(String value) {
        this.commis8 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis9.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS9() {
        return commis9;
    }

    /**
     * Define el valor de la propiedad commis9.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS9(String value) {
        this.commis9 = value;
    }

    /**
     * Obtiene el valor de la propiedad commis10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCOMMIS10() {
        return commis10;
    }

    /**
     * Define el valor de la propiedad commis10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCOMMIS10(String value) {
        this.commis10 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS1() {
        return funmis1;
    }

    /**
     * Define el valor de la propiedad funmis1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS1(String value) {
        this.funmis1 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS2() {
        return funmis2;
    }

    /**
     * Define el valor de la propiedad funmis2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS2(String value) {
        this.funmis2 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis3.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS3() {
        return funmis3;
    }

    /**
     * Define el valor de la propiedad funmis3.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS3(String value) {
        this.funmis3 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS4() {
        return funmis4;
    }

    /**
     * Define el valor de la propiedad funmis4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS4(String value) {
        this.funmis4 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS5() {
        return funmis5;
    }

    /**
     * Define el valor de la propiedad funmis5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS5(String value) {
        this.funmis5 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis6.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS6() {
        return funmis6;
    }

    /**
     * Define el valor de la propiedad funmis6.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS6(String value) {
        this.funmis6 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis7.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS7() {
        return funmis7;
    }

    /**
     * Define el valor de la propiedad funmis7.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS7(String value) {
        this.funmis7 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis8.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS8() {
        return funmis8;
    }

    /**
     * Define el valor de la propiedad funmis8.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS8(String value) {
        this.funmis8 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis9.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS9() {
        return funmis9;
    }

    /**
     * Define el valor de la propiedad funmis9.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS9(String value) {
        this.funmis9 = value;
    }

    /**
     * Obtiene el valor de la propiedad funmis10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNMIS10() {
        return funmis10;
    }

    /**
     * Define el valor de la propiedad funmis10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNMIS10(String value) {
        this.funmis10 = value;
    }

    /**
     * Gets the value of the txnmisdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the txnmisdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTxnmisdetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnMISFullType.Txnmisdetails }
     * 
     * 
     * @return
     *     The value of the txnmisdetails property.
     */
    public List<TxnMISFullType.Txnmisdetails> getTxnmisdetails() {
        if (txnmisdetails == null) {
            txnmisdetails = new ArrayList<>();
        }
        return this.txnmisdetails;
    }

    /**
     * Gets the value of the compmisdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the compmisdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCompmisdetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnMISFullType.Compmisdetails }
     * 
     * 
     * @return
     *     The value of the compmisdetails property.
     */
    public List<TxnMISFullType.Compmisdetails> getCompmisdetails() {
        if (compmisdetails == null) {
            compmisdetails = new ArrayList<>();
        }
        return this.compmisdetails;
    }

    /**
     * Gets the value of the fundmisdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the fundmisdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFundmisdetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnMISFullType.Fundmisdetails }
     * 
     * 
     * @return
     *     The value of the fundmisdetails property.
     */
    public List<TxnMISFullType.Fundmisdetails> getFundmisdetails() {
        if (fundmisdetails == null) {
            fundmisdetails = new ArrayList<>();
        }
        return this.fundmisdetails;
    }

    /**
     * Obtiene el valor de la propiedad control.
     * 
     * @return
     *     possible object is
     *     {@link TxnMISFullType.Control }
     *     
     */
    public TxnMISFullType.Control getControl() {
        return control;
    }

    /**
     * Define el valor de la propiedad control.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnMISFullType.Control }
     *     
     */
    public void setControl(TxnMISFullType.Control value) {
        this.control = value;
    }

    /**
     * Gets the value of the balanceTrnsferLogDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the balanceTrnsferLogDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBalanceTrnsferLogDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnMISFullType.BalanceTrnsferLogDetails }
     * 
     * 
     * @return
     *     The value of the balanceTrnsferLogDetails property.
     */
    public List<TxnMISFullType.BalanceTrnsferLogDetails> getBalanceTrnsferLogDetails() {
        if (balanceTrnsferLogDetails == null) {
            balanceTrnsferLogDetails = new ArrayList<>();
        }
        return this.balanceTrnsferLogDetails;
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
     *         <element name="PERIOD_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIN_YEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFERENCE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GL_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REFERENCE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSFER_IND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MIS_CLASS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TXN_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="OLD_MIS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NEW_MIS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EX_RATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "periodcode",
        "finyear",
        "referenceno",
        "glcode",
        "referencetype",
        "transferind",
        "misclass",
        "txndate",
        "oldmiscode",
        "newmiscode",
        "ccy",
        "amount",
        "exrate"
    })
    public static class BalanceTrnsferLogDetails {

        @XmlElement(name = "BRANCH")
        protected String branch;
        @XmlElement(name = "PERIOD_CODE")
        protected String periodcode;
        @XmlElement(name = "FIN_YEAR")
        protected String finyear;
        @XmlElement(name = "REFERENCE_NO")
        protected String referenceno;
        @XmlElement(name = "GL_CODE")
        protected String glcode;
        @XmlElement(name = "REFERENCE_TYPE")
        protected String referencetype;
        @XmlElement(name = "TRANSFER_IND")
        protected String transferind;
        @XmlElement(name = "MIS_CLASS")
        protected String misclass;
        @XmlElement(name = "TXN_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar txndate;
        @XmlElement(name = "OLD_MIS_CODE")
        protected String oldmiscode;
        @XmlElement(name = "NEW_MIS_CODE")
        protected String newmiscode;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "EX_RATE")
        protected BigDecimal exrate;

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
         * Obtiene el valor de la propiedad periodcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPERIODCODE() {
            return periodcode;
        }

        /**
         * Define el valor de la propiedad periodcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPERIODCODE(String value) {
            this.periodcode = value;
        }

        /**
         * Obtiene el valor de la propiedad finyear.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFINYEAR() {
            return finyear;
        }

        /**
         * Define el valor de la propiedad finyear.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFINYEAR(String value) {
            this.finyear = value;
        }

        /**
         * Obtiene el valor de la propiedad referenceno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFERENCENO() {
            return referenceno;
        }

        /**
         * Define el valor de la propiedad referenceno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFERENCENO(String value) {
            this.referenceno = value;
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
         * Obtiene el valor de la propiedad referencetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREFERENCETYPE() {
            return referencetype;
        }

        /**
         * Define el valor de la propiedad referencetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREFERENCETYPE(String value) {
            this.referencetype = value;
        }

        /**
         * Obtiene el valor de la propiedad transferind.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSFERIND() {
            return transferind;
        }

        /**
         * Define el valor de la propiedad transferind.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSFERIND(String value) {
            this.transferind = value;
        }

        /**
         * Obtiene el valor de la propiedad misclass.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISCLASS() {
            return misclass;
        }

        /**
         * Define el valor de la propiedad misclass.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISCLASS(String value) {
            this.misclass = value;
        }

        /**
         * Obtiene el valor de la propiedad txndate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getTXNDATE() {
            return txndate;
        }

        /**
         * Define el valor de la propiedad txndate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setTXNDATE(XMLGregorianCalendar value) {
            this.txndate = value;
        }

        /**
         * Obtiene el valor de la propiedad oldmiscode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOLDMISCODE() {
            return oldmiscode;
        }

        /**
         * Define el valor de la propiedad oldmiscode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOLDMISCODE(String value) {
            this.oldmiscode = value;
        }

        /**
         * Obtiene el valor de la propiedad newmiscode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNEWMISCODE() {
            return newmiscode;
        }

        /**
         * Define el valor de la propiedad newmiscode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNEWMISCODE(String value) {
            this.newmiscode = value;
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
    public static class Compmisdetails {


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
    public static class Control {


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
    public static class Fundmisdetails {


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
    public static class Txnmisdetails {


    }

}
