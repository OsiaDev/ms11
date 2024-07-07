
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFContInsDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFContInsDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Standard-Ins" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INSTRUCTION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTRUCTION_START_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSTRUCTION_EXP_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Trans-Ins" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INSTRUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Uicolumns" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
@XmlType(name = "TFContInsDtls-Full-Type", propOrder = {
    "contractrefno",
    "eventcode",
    "standardIns",
    "transIns",
    "uicolumns"
})
public class TFContInsDtlsFullType {

    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "EVENTCODE")
    protected String eventcode;
    @XmlElement(name = "Standard-Ins")
    protected List<TFContInsDtlsFullType.StandardIns> standardIns;
    @XmlElement(name = "Trans-Ins")
    protected TFContInsDtlsFullType.TransIns transIns;
    @XmlElement(name = "Uicolumns")
    protected TFContInsDtlsFullType.Uicolumns uicolumns;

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
     * Gets the value of the standardIns property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the standardIns property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStandardIns().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFContInsDtlsFullType.StandardIns }
     * 
     * 
     * @return
     *     The value of the standardIns property.
     */
    public List<TFContInsDtlsFullType.StandardIns> getStandardIns() {
        if (standardIns == null) {
            standardIns = new ArrayList<>();
        }
        return this.standardIns;
    }

    /**
     * Obtiene el valor de la propiedad transIns.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsFullType.TransIns }
     *     
     */
    public TFContInsDtlsFullType.TransIns getTransIns() {
        return transIns;
    }

    /**
     * Define el valor de la propiedad transIns.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsFullType.TransIns }
     *     
     */
    public void setTransIns(TFContInsDtlsFullType.TransIns value) {
        this.transIns = value;
    }

    /**
     * Obtiene el valor de la propiedad uicolumns.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsFullType.Uicolumns }
     *     
     */
    public TFContInsDtlsFullType.Uicolumns getUicolumns() {
        return uicolumns;
    }

    /**
     * Define el valor de la propiedad uicolumns.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsFullType.Uicolumns }
     *     
     */
    public void setUicolumns(TFContInsDtlsFullType.Uicolumns value) {
        this.uicolumns = value;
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
     *         <element name="INSTRUCTION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTRUCTION_START_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSTRUCTION_EXP_DT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "instructionid",
        "instruction",
        "instructionstartdt",
        "instructionexpdt"
    })
    public static class StandardIns {

        @XmlElement(name = "INSTRUCTION_ID")
        protected String instructionid;
        @XmlElement(name = "INSTRUCTION")
        protected String instruction;
        @XmlElement(name = "INSTRUCTION_START_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar instructionstartdt;
        @XmlElement(name = "INSTRUCTION_EXP_DT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar instructionexpdt;

        /**
         * Obtiene el valor de la propiedad instructionid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUCTIONID() {
            return instructionid;
        }

        /**
         * Define el valor de la propiedad instructionid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUCTIONID(String value) {
            this.instructionid = value;
        }

        /**
         * Obtiene el valor de la propiedad instruction.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUCTION() {
            return instruction;
        }

        /**
         * Define el valor de la propiedad instruction.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUCTION(String value) {
            this.instruction = value;
        }

        /**
         * Obtiene el valor de la propiedad instructionstartdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSTRUCTIONSTARTDT() {
            return instructionstartdt;
        }

        /**
         * Define el valor de la propiedad instructionstartdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSTRUCTIONSTARTDT(XMLGregorianCalendar value) {
            this.instructionstartdt = value;
        }

        /**
         * Obtiene el valor de la propiedad instructionexpdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getINSTRUCTIONEXPDT() {
            return instructionexpdt;
        }

        /**
         * Define el valor de la propiedad instructionexpdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setINSTRUCTIONEXPDT(XMLGregorianCalendar value) {
            this.instructionexpdt = value;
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
     *         <element name="INSTRUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "instruction"
    })
    public static class TransIns {

        @XmlElement(name = "INSTRUCTION")
        protected String instruction;

        /**
         * Obtiene el valor de la propiedad instruction.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUCTION() {
            return instruction;
        }

        /**
         * Define el valor de la propiedad instruction.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUCTION(String value) {
            this.instruction = value;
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
    public static class Uicolumns {


    }

}
