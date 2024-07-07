
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para FCUBS_HEADERType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="FCUBS_HEADERType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="UBSCOMP" type="{http://fcubs.ofss.com/service/FCUBSCLService}UBSCOMPType"/>
 *         <element name="MSGID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CORRELID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ENTITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MODULEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SERVICE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="OPERATION" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="SOURCE_OPERATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE_USERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DESTINATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MULTITRIPID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNCTIONID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MSGSTAT" type="{http://fcubs.ofss.com/service/FCUBSCLService}MsgStatType" minOccurs="0"/>
 *         <element name="SNAPSHOTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PASSWORD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ADDL" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARAM" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="VALUE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "FCUBS_HEADERType", propOrder = {
    "source",
    "ubscomp",
    "msgid",
    "correlid",
    "userid",
    "entity",
    "branch",
    "moduleid",
    "service",
    "operation",
    "sourceoperation",
    "sourceuserid",
    "destination",
    "multitripid",
    "functionid",
    "action",
    "msgstat",
    "snapshotid",
    "password",
    "addl"
})
public class FCUBSHEADERType {

    @XmlElement(name = "SOURCE", required = true)
    protected String source;
    @XmlElement(name = "UBSCOMP", required = true)
    @XmlSchemaType(name = "string")
    protected UBSCOMPType ubscomp;
    @XmlElement(name = "MSGID")
    protected String msgid;
    @XmlElement(name = "CORRELID")
    protected String correlid;
    @XmlElement(name = "USERID", required = true)
    protected String userid;
    @XmlElement(name = "ENTITY")
    protected String entity;
    @XmlElement(name = "BRANCH", required = true)
    protected String branch;
    @XmlElement(name = "MODULEID")
    protected String moduleid;
    @XmlElement(name = "SERVICE", required = true)
    protected String service;
    @XmlElement(name = "OPERATION", required = true)
    protected String operation;
    @XmlElement(name = "SOURCE_OPERATION")
    protected String sourceoperation;
    @XmlElement(name = "SOURCE_USERID")
    protected String sourceuserid;
    @XmlElement(name = "DESTINATION")
    protected String destination;
    @XmlElement(name = "MULTITRIPID")
    protected String multitripid;
    @XmlElement(name = "FUNCTIONID")
    protected String functionid;
    @XmlElement(name = "ACTION")
    protected String action;
    @XmlElement(name = "MSGSTAT")
    @XmlSchemaType(name = "string")
    protected MsgStatType msgstat;
    @XmlElement(name = "SNAPSHOTID")
    protected String snapshotid;
    @XmlElement(name = "PASSWORD")
    protected String password;
    @XmlElement(name = "ADDL")
    protected FCUBSHEADERType.ADDL addl;

    /**
     * Obtiene el valor de la propiedad source.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCE() {
        return source;
    }

    /**
     * Define el valor de la propiedad source.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCE(String value) {
        this.source = value;
    }

    /**
     * Obtiene el valor de la propiedad ubscomp.
     * 
     * @return
     *     possible object is
     *     {@link UBSCOMPType }
     *     
     */
    public UBSCOMPType getUBSCOMP() {
        return ubscomp;
    }

    /**
     * Define el valor de la propiedad ubscomp.
     * 
     * @param value
     *     allowed object is
     *     {@link UBSCOMPType }
     *     
     */
    public void setUBSCOMP(UBSCOMPType value) {
        this.ubscomp = value;
    }

    /**
     * Obtiene el valor de la propiedad msgid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMSGID() {
        return msgid;
    }

    /**
     * Define el valor de la propiedad msgid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMSGID(String value) {
        this.msgid = value;
    }

    /**
     * Obtiene el valor de la propiedad correlid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCORRELID() {
        return correlid;
    }

    /**
     * Define el valor de la propiedad correlid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCORRELID(String value) {
        this.correlid = value;
    }

    /**
     * Obtiene el valor de la propiedad userid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERID() {
        return userid;
    }

    /**
     * Define el valor de la propiedad userid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERID(String value) {
        this.userid = value;
    }

    /**
     * Obtiene el valor de la propiedad entity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getENTITY() {
        return entity;
    }

    /**
     * Define el valor de la propiedad entity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setENTITY(String value) {
        this.entity = value;
    }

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
     * Obtiene el valor de la propiedad moduleid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULEID() {
        return moduleid;
    }

    /**
     * Define el valor de la propiedad moduleid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULEID(String value) {
        this.moduleid = value;
    }

    /**
     * Obtiene el valor de la propiedad service.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSERVICE() {
        return service;
    }

    /**
     * Define el valor de la propiedad service.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSERVICE(String value) {
        this.service = value;
    }

    /**
     * Obtiene el valor de la propiedad operation.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOPERATION() {
        return operation;
    }

    /**
     * Define el valor de la propiedad operation.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOPERATION(String value) {
        this.operation = value;
    }

    /**
     * Obtiene el valor de la propiedad sourceoperation.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCEOPERATION() {
        return sourceoperation;
    }

    /**
     * Define el valor de la propiedad sourceoperation.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCEOPERATION(String value) {
        this.sourceoperation = value;
    }

    /**
     * Obtiene el valor de la propiedad sourceuserid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCEUSERID() {
        return sourceuserid;
    }

    /**
     * Define el valor de la propiedad sourceuserid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCEUSERID(String value) {
        this.sourceuserid = value;
    }

    /**
     * Obtiene el valor de la propiedad destination.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDESTINATION() {
        return destination;
    }

    /**
     * Define el valor de la propiedad destination.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDESTINATION(String value) {
        this.destination = value;
    }

    /**
     * Obtiene el valor de la propiedad multitripid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMULTITRIPID() {
        return multitripid;
    }

    /**
     * Define el valor de la propiedad multitripid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMULTITRIPID(String value) {
        this.multitripid = value;
    }

    /**
     * Obtiene el valor de la propiedad functionid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNCTIONID() {
        return functionid;
    }

    /**
     * Define el valor de la propiedad functionid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNCTIONID(String value) {
        this.functionid = value;
    }

    /**
     * Obtiene el valor de la propiedad action.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACTION() {
        return action;
    }

    /**
     * Define el valor de la propiedad action.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACTION(String value) {
        this.action = value;
    }

    /**
     * Obtiene el valor de la propiedad msgstat.
     * 
     * @return
     *     possible object is
     *     {@link MsgStatType }
     *     
     */
    public MsgStatType getMSGSTAT() {
        return msgstat;
    }

    /**
     * Define el valor de la propiedad msgstat.
     * 
     * @param value
     *     allowed object is
     *     {@link MsgStatType }
     *     
     */
    public void setMSGSTAT(MsgStatType value) {
        this.msgstat = value;
    }

    /**
     * Obtiene el valor de la propiedad snapshotid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSNAPSHOTID() {
        return snapshotid;
    }

    /**
     * Define el valor de la propiedad snapshotid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSNAPSHOTID(String value) {
        this.snapshotid = value;
    }

    /**
     * Obtiene el valor de la propiedad password.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPASSWORD() {
        return password;
    }

    /**
     * Define el valor de la propiedad password.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPASSWORD(String value) {
        this.password = value;
    }

    /**
     * Obtiene el valor de la propiedad addl.
     * 
     * @return
     *     possible object is
     *     {@link FCUBSHEADERType.ADDL }
     *     
     */
    public FCUBSHEADERType.ADDL getADDL() {
        return addl;
    }

    /**
     * Define el valor de la propiedad addl.
     * 
     * @param value
     *     allowed object is
     *     {@link FCUBSHEADERType.ADDL }
     *     
     */
    public void setADDL(FCUBSHEADERType.ADDL value) {
        this.addl = value;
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
     *         <element name="PARAM" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="VALUE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "param"
    })
    public static class ADDL {

        @XmlElement(name = "PARAM")
        protected List<FCUBSHEADERType.ADDL.PARAM> param;

        /**
         * Gets the value of the param property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the param property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getPARAM().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link FCUBSHEADERType.ADDL.PARAM }
         * 
         * 
         * @return
         *     The value of the param property.
         */
        public List<FCUBSHEADERType.ADDL.PARAM> getPARAM() {
            if (param == null) {
                param = new ArrayList<>();
            }
            return this.param;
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
         *         <element name="NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="VALUE" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "name",
            "value"
        })
        public static class PARAM {

            @XmlElement(name = "NAME", required = true)
            protected String name;
            @XmlElement(name = "VALUE", required = true)
            protected String value;

            /**
             * Obtiene el valor de la propiedad name.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNAME() {
                return name;
            }

            /**
             * Define el valor de la propiedad name.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNAME(String value) {
                this.name = value;
            }

            /**
             * Obtiene el valor de la propiedad value.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVALUE() {
                return value;
            }

            /**
             * Define el valor de la propiedad value.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVALUE(String value) {
                this.value = value;
            }

        }

    }

}
