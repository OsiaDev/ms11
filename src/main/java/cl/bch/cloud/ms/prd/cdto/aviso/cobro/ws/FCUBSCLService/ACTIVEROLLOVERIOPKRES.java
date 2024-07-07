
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
 *                   <element name="ROLLOVER-RES-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRolloverFSResponse" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-ACT-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-ACT-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRollover" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-ACT-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "ACTIVEROLLOVER_IOPK_RES")
public class ACTIVEROLLOVERIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected ACTIVEROLLOVERIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link ACTIVEROLLOVERIOPKRES.FCUBSBODY }
     *     
     */
    public ACTIVEROLLOVERIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link ACTIVEROLLOVERIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(ACTIVEROLLOVERIOPKRES.FCUBSBODY value) {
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
     *         <element name="ROLLOVER-RES-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRolloverFSResponse" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-ACT-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-ACT-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRollover" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-ACT-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ActiveRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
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
        "rolloverrespk",
        "clrolloveractreqio",
        "clrolloveractreq",
        "clrolloveractreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "ROLLOVER-RES-PK")
        protected List<ActiveRolloverFSResponse> rolloverrespk;
        @XmlElement(name = "CL-ROLLOVER-ACT-REQ-IO")
        protected List<ActiveRolloverPK> clrolloveractreqio;
        @XmlElement(name = "CL-ROLLOVER-ACT-REQ")
        protected List<ActiveRollover> clrolloveractreq;
        @XmlElement(name = "CL-ROLLOVER-ACT-REQ-PK")
        protected List<ActiveRolloverPK> clrolloveractreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the rolloverrespk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rolloverrespk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLOVERRESPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ActiveRolloverFSResponse }
         * 
         * 
         * @return
         *     The value of the rolloverrespk property.
         */
        public List<ActiveRolloverFSResponse> getROLLOVERRESPK() {
            if (rolloverrespk == null) {
                rolloverrespk = new ArrayList<>();
            }
            return this.rolloverrespk;
        }

        /**
         * Gets the value of the clrolloveractreqio property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloveractreqio property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERACTREQIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ActiveRolloverPK }
         * 
         * 
         * @return
         *     The value of the clrolloveractreqio property.
         */
        public List<ActiveRolloverPK> getCLROLLOVERACTREQIO() {
            if (clrolloveractreqio == null) {
                clrolloveractreqio = new ArrayList<>();
            }
            return this.clrolloveractreqio;
        }

        /**
         * Gets the value of the clrolloveractreq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloveractreq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERACTREQ().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ActiveRollover }
         * 
         * 
         * @return
         *     The value of the clrolloveractreq property.
         */
        public List<ActiveRollover> getCLROLLOVERACTREQ() {
            if (clrolloveractreq == null) {
                clrolloveractreq = new ArrayList<>();
            }
            return this.clrolloveractreq;
        }

        /**
         * Gets the value of the clrolloveractreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloveractreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERACTREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ActiveRolloverPK }
         * 
         * 
         * @return
         *     The value of the clrolloveractreqpk property.
         */
        public List<ActiveRolloverPK> getCLROLLOVERACTREQPK() {
            if (clrolloveractreqpk == null) {
                clrolloveractreqpk = new ArrayList<>();
            }
            return this.clrolloveractreqpk;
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
