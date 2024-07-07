
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/FCUBSCLService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ROLLOVER-AUTH-RES-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}AuthRolloverPKResponse" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-AUTH-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}AuthRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-AUTH-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}AuthRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/>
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
    "fcubsheader",
    "fcubsbody"
})
@XmlRootElement(name = "AUTHROLLOVER_IOPK_RES")
public class AUTHROLLOVERIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected AUTHROLLOVERIOPKRES.FCUBSBODY fcubsbody;

    /**
     * Obtiene el valor de la propiedad fcubsheader.
     * 
     * @return
     *     possible object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public FCUBSHEADERType getFCUBSHEADER() {
        return fcubsheader;
    }

    /**
     * Define el valor de la propiedad fcubsheader.
     * 
     * @param value
     *     allowed object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public void setFCUBSHEADER(FCUBSHEADERType value) {
        this.fcubsheader = value;
    }

    /**
     * Obtiene el valor de la propiedad fcubsbody.
     * 
     * @return
     *     possible object is
     *     {@link AUTHROLLOVERIOPKRES.FCUBSBODY }
     *     
     */
    public AUTHROLLOVERIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link AUTHROLLOVERIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(AUTHROLLOVERIOPKRES.FCUBSBODY value) {
        this.fcubsbody = value;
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
     *         <element name="ROLLOVER-AUTH-RES-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}AuthRolloverPKResponse" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-AUTH-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}AuthRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-AUTH-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}AuthRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/>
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
        "rolloverauthrespk",
        "clrolloverauthreq",
        "clrolloverauthreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "ROLLOVER-AUTH-RES-PK")
        protected List<AuthRolloverPKResponse> rolloverauthrespk;
        @XmlElement(name = "CL-ROLLOVER-AUTH-REQ")
        protected List<AuthRolloverPK> clrolloverauthreq;
        @XmlElement(name = "CL-ROLLOVER-AUTH-REQ-PK")
        protected List<AuthRolloverPK> clrolloverauthreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the rolloverauthrespk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rolloverauthrespk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLOVERAUTHRESPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverPKResponse }
         * 
         * 
         * @return
         *     The value of the rolloverauthrespk property.
         */
        public List<AuthRolloverPKResponse> getROLLOVERAUTHRESPK() {
            if (rolloverauthrespk == null) {
                rolloverauthrespk = new ArrayList<>();
            }
            return this.rolloverauthrespk;
        }

        /**
         * Gets the value of the clrolloverauthreq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloverauthreq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERAUTHREQ().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverPK }
         * 
         * 
         * @return
         *     The value of the clrolloverauthreq property.
         */
        public List<AuthRolloverPK> getCLROLLOVERAUTHREQ() {
            if (clrolloverauthreq == null) {
                clrolloverauthreq = new ArrayList<>();
            }
            return this.clrolloverauthreq;
        }

        /**
         * Gets the value of the clrolloverauthreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloverauthreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERAUTHREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AuthRolloverPK }
         * 
         * 
         * @return
         *     The value of the clrolloverauthreqpk property.
         */
        public List<AuthRolloverPK> getCLROLLOVERAUTHREQPK() {
            if (clrolloverauthreqpk == null) {
                clrolloverauthreqpk = new ArrayList<>();
            }
            return this.clrolloverauthreqpk;
        }

        /**
         * Gets the value of the fcubswarningresp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fcubswarningresp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFCUBSWARNINGRESP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link WARNINGType }
         * 
         * 
         * @return
         *     The value of the fcubswarningresp property.
         */
        public List<WARNINGType> getFCUBSWARNINGRESP() {
            if (fcubswarningresp == null) {
                fcubswarningresp = new ArrayList<>();
            }
            return this.fcubswarningresp;
        }

        /**
         * Gets the value of the fcubserrorresp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fcubserrorresp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFCUBSERRORRESP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ERRORType }
         * 
         * 
         * @return
         *     The value of the fcubserrorresp property.
         */
        public List<ERRORType> getFCUBSERRORRESP() {
            if (fcubserrorresp == null) {
                fcubserrorresp = new ArrayList<>();
            }
            return this.fcubserrorresp;
        }

    }

}
