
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
 * <p>Clase Java para EvntsDetails-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="EvntsDetails-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Event-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MODULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAKER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DRBRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Override" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AUTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                             <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Message" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Msg-Detailsevent" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SWIFTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TESTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Msv-Mainmsv" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="LATESTESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REJECTREASON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SENDER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SWIFTMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTRAILER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="Msv-Event" maxOccurs="unbounded" minOccurs="0">
 *                               <complexType>
 *                                 <complexContent>
 *                                   <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     <sequence>
 *                                       <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "EvntsDetails-Full-Type", propOrder = {
    "refno",
    "latverno",
    "eventDetails",
    "contractAcentry",
    "message"
})
public class EvntsDetailsFullType {

    @XmlElement(name = "REFNO", required = true)
    protected String refno;
    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "Event-Details")
    protected List<EvntsDetailsFullType.EventDetails> eventDetails;
    @XmlElement(name = "Contract-Acentry")
    protected EvntsDetailsFullType.ContractAcentry contractAcentry;
    @XmlElement(name = "Message")
    protected EvntsDetailsFullType.Message message;

    /**
     * Obtiene el valor de la propiedad refno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFNO() {
        return refno;
    }

    /**
     * Define el valor de la propiedad refno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFNO(String value) {
        this.refno = value;
    }

    /**
     * Obtiene el valor de la propiedad latverno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATVERNO() {
        return latverno;
    }

    /**
     * Define el valor de la propiedad latverno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATVERNO(BigDecimal value) {
        this.latverno = value;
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
     * {@link EvntsDetailsFullType.EventDetails }
     * 
     * 
     * @return
     *     The value of the eventDetails property.
     */
    public List<EvntsDetailsFullType.EventDetails> getEventDetails() {
        if (eventDetails == null) {
            eventDetails = new ArrayList<>();
        }
        return this.eventDetails;
    }

    /**
     * Obtiene el valor de la propiedad contractAcentry.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsFullType.ContractAcentry }
     *     
     */
    public EvntsDetailsFullType.ContractAcentry getContractAcentry() {
        return contractAcentry;
    }

    /**
     * Define el valor de la propiedad contractAcentry.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsFullType.ContractAcentry }
     *     
     */
    public void setContractAcentry(EvntsDetailsFullType.ContractAcentry value) {
        this.contractAcentry = value;
    }

    /**
     * Obtiene el valor de la propiedad message.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsFullType.Message }
     *     
     */
    public EvntsDetailsFullType.Message getMessage() {
        return message;
    }

    /**
     * Define el valor de la propiedad message.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsFullType.Message }
     *     
     */
    public void setMessage(EvntsDetailsFullType.Message value) {
        this.message = value;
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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="Account-Acentry" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DRBRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Override" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AUTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *                   <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conrefno",
        "event",
        "latevnseqno",
        "accountAcentry",
        "override"
    })
    public static class ContractAcentry {

        @XmlElement(name = "CONREFNO", required = true)
        protected String conrefno;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "LATEVNSEQNO", required = true)
        protected BigDecimal latevnseqno;
        @XmlElement(name = "Account-Acentry")
        protected List<EvntsDetailsFullType.ContractAcentry.AccountAcentry> accountAcentry;
        @XmlElement(name = "Override")
        protected List<EvntsDetailsFullType.ContractAcentry.Override> override;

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
         * Obtiene el valor de la propiedad latevnseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLATEVNSEQNO() {
            return latevnseqno;
        }

        /**
         * Define el valor de la propiedad latevnseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLATEVNSEQNO(BigDecimal value) {
            this.latevnseqno = value;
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
         * {@link EvntsDetailsFullType.ContractAcentry.AccountAcentry }
         * 
         * 
         * @return
         *     The value of the accountAcentry property.
         */
        public List<EvntsDetailsFullType.ContractAcentry.AccountAcentry> getAccountAcentry() {
            if (accountAcentry == null) {
                accountAcentry = new ArrayList<>();
            }
            return this.accountAcentry;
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
         * {@link EvntsDetailsFullType.ContractAcentry.Override }
         * 
         * 
         * @return
         *     The value of the override property.
         */
        public List<EvntsDetailsFullType.ContractAcentry.Override> getOverride() {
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
         *         <element name="ACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DRBRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="TRNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="ACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "acccy",
            "acno",
            "amttag",
            "drbrind",
            "event",
            "exrate",
            "fcyamt",
            "lcyamt",
            "trncd",
            "trndt",
            "valdt",
            "acbrn",
            "acdesc"
        })
        public static class AccountAcentry {

            @XmlElement(name = "ACCCY")
            protected String acccy;
            @XmlElement(name = "ACNO")
            protected String acno;
            @XmlElement(name = "AMTTAG")
            protected String amttag;
            @XmlElement(name = "DRBRIND")
            protected String drbrind;
            @XmlElement(name = "EVENT")
            protected String event;
            @XmlElement(name = "EXRATE")
            protected BigDecimal exrate;
            @XmlElement(name = "FCYAMT")
            protected BigDecimal fcyamt;
            @XmlElement(name = "LCYAMT")
            protected BigDecimal lcyamt;
            @XmlElement(name = "TRNCD")
            protected String trncd;
            @XmlElement(name = "TRNDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar trndt;
            @XmlElement(name = "VALDT")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar valdt;
            @XmlElement(name = "ACBRN")
            protected String acbrn;
            @XmlElement(name = "AC_DESC")
            protected String acdesc;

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
             * Obtiene el valor de la propiedad acno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACNO() {
                return acno;
            }

            /**
             * Define el valor de la propiedad acno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACNO(String value) {
                this.acno = value;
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
             * Obtiene el valor de la propiedad drbrind.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getDRBRIND() {
                return drbrind;
            }

            /**
             * Define el valor de la propiedad drbrind.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setDRBRIND(String value) {
                this.drbrind = value;
            }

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
             * Obtiene el valor de la propiedad fcyamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFCYAMT() {
                return fcyamt;
            }

            /**
             * Define el valor de la propiedad fcyamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFCYAMT(BigDecimal value) {
                this.fcyamt = value;
            }

            /**
             * Obtiene el valor de la propiedad lcyamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYAMT() {
                return lcyamt;
            }

            /**
             * Define el valor de la propiedad lcyamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYAMT(BigDecimal value) {
                this.lcyamt = value;
            }

            /**
             * Obtiene el valor de la propiedad trncd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNCD() {
                return trncd;
            }

            /**
             * Define el valor de la propiedad trncd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNCD(String value) {
                this.trncd = value;
            }

            /**
             * Obtiene el valor de la propiedad trndt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getTRNDT() {
                return trndt;
            }

            /**
             * Define el valor de la propiedad trndt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setTRNDT(XMLGregorianCalendar value) {
                this.trndt = value;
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
             * Obtiene el valor de la propiedad acbrn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getACBRN() {
                return acbrn;
            }

            /**
             * Define el valor de la propiedad acbrn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setACBRN(String value) {
                this.acbrn = value;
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
         *         <element name="AUTHBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AUTHDTSTAMP" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
         *         <element name="OVDREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="OVDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "authby",
            "authdtstamp",
            "ovdremarks",
            "ovdstatus"
        })
        public static class Override {

            @XmlElement(name = "AUTHBY")
            protected String authby;
            @XmlElement(name = "AUTHDTSTAMP")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar authdtstamp;
            @XmlElement(name = "OVDREMARKS")
            protected String ovdremarks;
            @XmlElement(name = "OVDSTATUS")
            protected String ovdstatus;

            /**
             * Obtiene el valor de la propiedad authby.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAUTHBY() {
                return authby;
            }

            /**
             * Define el valor de la propiedad authby.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAUTHBY(String value) {
                this.authby = value;
            }

            /**
             * Obtiene el valor de la propiedad authdtstamp.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getAUTHDTSTAMP() {
                return authdtstamp;
            }

            /**
             * Define el valor de la propiedad authdtstamp.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setAUTHDTSTAMP(XMLGregorianCalendar value) {
                this.authdtstamp = value;
            }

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

            /**
             * Obtiene el valor de la propiedad ovdstatus.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOVDSTATUS() {
                return ovdstatus;
            }

            /**
             * Define el valor de la propiedad ovdstatus.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOVDSTATUS(String value) {
                this.ovdstatus = value;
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
     *         <element name="EVENTNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAKER2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHECKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "eventno",
        "eventdt",
        "eventcd",
        "desc",
        "autstat",
        "maker2",
        "checkerid",
        "eventxnid"
    })
    public static class EventDetails {

        @XmlElement(name = "MODULE")
        protected String module;
        @XmlElement(name = "EVENTNO", required = true)
        protected BigDecimal eventno;
        @XmlElement(name = "EVENTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar eventdt;
        @XmlElement(name = "EVENTCD")
        protected String eventcd;
        @XmlElement(name = "DESC")
        protected String desc;
        @XmlElement(name = "AUTSTAT")
        protected String autstat;
        @XmlElement(name = "MAKER2")
        protected String maker2;
        @XmlElement(name = "CHECKERID")
        protected String checkerid;
        @XmlElement(name = "EVENTXNID")
        protected String eventxnid;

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
         * Obtiene el valor de la propiedad eventno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTNO() {
            return eventno;
        }

        /**
         * Define el valor de la propiedad eventno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTNO(BigDecimal value) {
            this.eventno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEVENTDT() {
            return eventdt;
        }

        /**
         * Define el valor de la propiedad eventdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEVENTDT(XMLGregorianCalendar value) {
            this.eventdt = value;
        }

        /**
         * Obtiene el valor de la propiedad eventcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCD() {
            return eventcd;
        }

        /**
         * Define el valor de la propiedad eventcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCD(String value) {
            this.eventcd = value;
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
         * Obtiene el valor de la propiedad autstat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTSTAT() {
            return autstat;
        }

        /**
         * Define el valor de la propiedad autstat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTSTAT(String value) {
            this.autstat = value;
        }

        /**
         * Obtiene el valor de la propiedad maker2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAKER2() {
            return maker2;
        }

        /**
         * Define el valor de la propiedad maker2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAKER2(String value) {
            this.maker2 = value;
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
         * Obtiene el valor de la propiedad eventxnid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTXNID() {
            return eventxnid;
        }

        /**
         * Define el valor de la propiedad eventxnid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTXNID(String value) {
            this.eventxnid = value;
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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="EVENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Msg-Detailsevent" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SWIFTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TESTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MESSAGE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Msv-Mainmsv" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="LATESTESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REJECTREASON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SENDER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SWIFTMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTRAILER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="Msv-Event" maxOccurs="unbounded" minOccurs="0">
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
        "conrefno",
        "event",
        "msgDetailsevent",
        "msvMainmsv"
    })
    public static class Message {

        @XmlElement(name = "CONREFNO", required = true)
        protected String conrefno;
        @XmlElement(name = "EVENT")
        protected String event;
        @XmlElement(name = "Msg-Detailsevent")
        protected List<EvntsDetailsFullType.Message.MsgDetailsevent> msgDetailsevent;
        @XmlElement(name = "Msv-Mainmsv")
        protected EvntsDetailsFullType.Message.MsvMainmsv msvMainmsv;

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
         * Gets the value of the msgDetailsevent property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the msgDetailsevent property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getMsgDetailsevent().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link EvntsDetailsFullType.Message.MsgDetailsevent }
         * 
         * 
         * @return
         *     The value of the msgDetailsevent property.
         */
        public List<EvntsDetailsFullType.Message.MsgDetailsevent> getMsgDetailsevent() {
            if (msgDetailsevent == null) {
                msgDetailsevent = new ArrayList<>();
            }
            return this.msgDetailsevent;
        }

        /**
         * Obtiene el valor de la propiedad msvMainmsv.
         * 
         * @return
         *     possible object is
         *     {@link EvntsDetailsFullType.Message.MsvMainmsv }
         *     
         */
        public EvntsDetailsFullType.Message.MsvMainmsv getMsvMainmsv() {
            return msvMainmsv;
        }

        /**
         * Define el valor de la propiedad msvMainmsv.
         * 
         * @param value
         *     allowed object is
         *     {@link EvntsDetailsFullType.Message.MsvMainmsv }
         *     
         */
        public void setMsvMainmsv(EvntsDetailsFullType.Message.MsvMainmsv value) {
            this.msvMainmsv = value;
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
         *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SWIFTTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TESTSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "dcn",
            "media",
            "msgstat",
            "medium",
            "name",
            "receiver",
            "swifttype",
            "teststat",
            "message"
        })
        public static class MsgDetailsevent {

            @XmlElement(name = "AUTHSTAT")
            protected String authstat;
            @XmlElement(name = "DCN")
            protected String dcn;
            @XmlElement(name = "MEDIA")
            protected String media;
            @XmlElement(name = "MSGSTAT")
            protected String msgstat;
            @XmlElement(name = "MEDIUM")
            protected String medium;
            @XmlElement(name = "NAME")
            protected String name;
            @XmlElement(name = "RECEIVER")
            protected String receiver;
            @XmlElement(name = "SWIFTTYPE")
            protected String swifttype;
            @XmlElement(name = "TESTSTAT")
            protected String teststat;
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
             * Obtiene el valor de la propiedad msgstat.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMSGSTAT() {
                return msgstat;
            }

            /**
             * Define el valor de la propiedad msgstat.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMSGSTAT(String value) {
                this.msgstat = value;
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
             * Obtiene el valor de la propiedad swifttype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSWIFTTYPE() {
                return swifttype;
            }

            /**
             * Define el valor de la propiedad swifttype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSWIFTTYPE(String value) {
                this.swifttype = value;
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
         *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHECKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="LATESTESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="MAKERDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MAKERID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MEDIA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REJECTREASON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SENDER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SWIFTMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="LANG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTRAILER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="Msv-Event" maxOccurs="unbounded" minOccurs="0">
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
            "authstat",
            "checkerdt",
            "checker",
            "dcn",
            "latestesn",
            "makerdt",
            "makerid",
            "media",
            "node",
            "refno",
            "rejectreason",
            "remarks",
            "sender",
            "swiftmsg",
            "lang",
            "msgtrailer",
            "msgtype",
            "msvEvent"
        })
        public static class MsvMainmsv {

            @XmlElement(name = "AUTHSTAT")
            protected String authstat;
            @XmlElement(name = "CHECKERDT")
            protected String checkerdt;
            @XmlElement(name = "CHECKER")
            protected String checker;
            @XmlElement(name = "DCN", required = true)
            protected String dcn;
            @XmlElement(name = "LATESTESN")
            protected BigDecimal latestesn;
            @XmlElement(name = "MAKERDT")
            protected String makerdt;
            @XmlElement(name = "MAKERID")
            protected String makerid;
            @XmlElement(name = "MEDIA")
            protected String media;
            @XmlElement(name = "NODE")
            protected String node;
            @XmlElement(name = "REFNO")
            protected String refno;
            @XmlElement(name = "REJECTREASON")
            protected String rejectreason;
            @XmlElement(name = "REMARKS")
            protected String remarks;
            @XmlElement(name = "SENDER")
            protected String sender;
            @XmlElement(name = "SWIFTMSG")
            protected String swiftmsg;
            @XmlElement(name = "LANG")
            protected String lang;
            @XmlElement(name = "MSGTRAILER")
            protected String msgtrailer;
            @XmlElement(name = "MSGTYPE")
            protected String msgtype;
            @XmlElement(name = "Msv-Event")
            protected List<EvntsDetailsFullType.Message.MsvMainmsv.MsvEvent> msvEvent;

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
             * Obtiene el valor de la propiedad checkerdt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCHECKERDT() {
                return checkerdt;
            }

            /**
             * Define el valor de la propiedad checkerdt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCHECKERDT(String value) {
                this.checkerdt = value;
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
             * Obtiene el valor de la propiedad latestesn.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLATESTESN() {
                return latestesn;
            }

            /**
             * Define el valor de la propiedad latestesn.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLATESTESN(BigDecimal value) {
                this.latestesn = value;
            }

            /**
             * Obtiene el valor de la propiedad makerdt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMAKERDT() {
                return makerdt;
            }

            /**
             * Define el valor de la propiedad makerdt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMAKERDT(String value) {
                this.makerdt = value;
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
             * Obtiene el valor de la propiedad refno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREFNO() {
                return refno;
            }

            /**
             * Define el valor de la propiedad refno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREFNO(String value) {
                this.refno = value;
            }

            /**
             * Obtiene el valor de la propiedad rejectreason.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREJECTREASON() {
                return rejectreason;
            }

            /**
             * Define el valor de la propiedad rejectreason.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREJECTREASON(String value) {
                this.rejectreason = value;
            }

            /**
             * Obtiene el valor de la propiedad remarks.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREMARKS() {
                return remarks;
            }

            /**
             * Define el valor de la propiedad remarks.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREMARKS(String value) {
                this.remarks = value;
            }

            /**
             * Obtiene el valor de la propiedad sender.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSENDER() {
                return sender;
            }

            /**
             * Define el valor de la propiedad sender.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSENDER(String value) {
                this.sender = value;
            }

            /**
             * Obtiene el valor de la propiedad swiftmsg.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSWIFTMSG() {
                return swiftmsg;
            }

            /**
             * Define el valor de la propiedad swiftmsg.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSWIFTMSG(String value) {
                this.swiftmsg = value;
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
             * Gets the value of the msvEvent property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the Jakarta XML Binding object.
             * This is why there is not a {@code set} method for the msvEvent property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getMsvEvent().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link EvntsDetailsFullType.Message.MsvMainmsv.MsvEvent }
             * 
             * 
             * @return
             *     The value of the msvEvent property.
             */
            public List<EvntsDetailsFullType.Message.MsvMainmsv.MsvEvent> getMsvEvent() {
                if (msvEvent == null) {
                    msvEvent = new ArrayList<>();
                }
                return this.msvEvent;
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
            public static class MsvEvent {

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

    }

}
