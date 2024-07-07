
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryAutosuspInfoFullResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="QueryAutosuspInfoFullResponse">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="STDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="SUSPSTAT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="COMPDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryAutosuspInfoFullResponse", propOrder = {
    "accno",
    "brn",
    "altaccno",
    "cpty",
    "custname",
    "stdt",
    "enddt",
    "suspstat",
    "compdet"
})
public class QueryAutosuspInfoFullResponse {

    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "CPTY", required = true)
    protected String cpty;
    @XmlElement(name = "CUSTNAME", required = true)
    protected String custname;
    @XmlElement(name = "STDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar stdt;
    @XmlElement(name = "ENDDT", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar enddt;
    @XmlElement(name = "SUSPSTAT", required = true)
    protected String suspstat;
    @XmlElement(name = "COMPDET")
    protected List<QueryAutosuspInfoFullResponse.COMPDET> compdet;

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
     * Obtiene el valor de la propiedad cpty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTY() {
        return cpty;
    }

    /**
     * Define el valor de la propiedad cpty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTY(String value) {
        this.cpty = value;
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
     * Obtiene el valor de la propiedad stdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getSTDT() {
        return stdt;
    }

    /**
     * Define el valor de la propiedad stdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setSTDT(XMLGregorianCalendar value) {
        this.stdt = value;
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
     * Obtiene el valor de la propiedad suspstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUSPSTAT() {
        return suspstat;
    }

    /**
     * Define el valor de la propiedad suspstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUSPSTAT(String value) {
        this.suspstat = value;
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
     * {@link QueryAutosuspInfoFullResponse.COMPDET }
     * 
     * 
     * @return
     *     The value of the compdet property.
     */
    public List<QueryAutosuspInfoFullResponse.COMPDET> getCOMPDET() {
        if (compdet == null) {
            compdet = new ArrayList<>();
        }
        return this.compdet;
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
     *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "crprdacc"
    })
    public static class COMPDET {

        @XmlElement(name = "COMPNAME")
        protected String compname;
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

    }

}
