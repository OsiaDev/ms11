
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
 *                   <element name="RENOG-RES-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogPKResponse" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-RENOG-REQ-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogFS" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-RENOG-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogIO" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-RENOG-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogPK" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "SAVERENOG_IOPK_RES")
public class SAVERENOGIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVERENOGIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link SAVERENOGIOPKRES.FCUBSBODY }
     *     
     */
    public SAVERENOGIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVERENOGIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVERENOGIOPKRES.FCUBSBODY value) {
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
     *         <element name="RENOG-RES-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogPKResponse" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-RENOG-REQ-FULL" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogFS" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-RENOG-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogIO" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-RENOG-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveRenogPK" maxOccurs="unbounded" minOccurs="0"/>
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
        "renogrespk",
        "clrenogreqfull",
        "clrenogreqio",
        "clrenogreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "RENOG-RES-PK")
        protected List<SaveRenogPKResponse> renogrespk;
        @XmlElement(name = "CL-RENOG-REQ-FULL")
        protected List<SaveRenogFS> clrenogreqfull;
        @XmlElement(name = "CL-RENOG-REQ-IO")
        protected List<SaveRenogIO> clrenogreqio;
        @XmlElement(name = "CL-RENOG-REQ-PK")
        protected List<SaveRenogPK> clrenogreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the renogrespk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the renogrespk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRENOGRESPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogPKResponse }
         * 
         * 
         * @return
         *     The value of the renogrespk property.
         */
        public List<SaveRenogPKResponse> getRENOGRESPK() {
            if (renogrespk == null) {
                renogrespk = new ArrayList<>();
            }
            return this.renogrespk;
        }

        /**
         * Gets the value of the clrenogreqfull property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrenogreqfull property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREQFULL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogFS }
         * 
         * 
         * @return
         *     The value of the clrenogreqfull property.
         */
        public List<SaveRenogFS> getCLRENOGREQFULL() {
            if (clrenogreqfull == null) {
                clrenogreqfull = new ArrayList<>();
            }
            return this.clrenogreqfull;
        }

        /**
         * Gets the value of the clrenogreqio property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrenogreqio property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREQIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogIO }
         * 
         * 
         * @return
         *     The value of the clrenogreqio property.
         */
        public List<SaveRenogIO> getCLRENOGREQIO() {
            if (clrenogreqio == null) {
                clrenogreqio = new ArrayList<>();
            }
            return this.clrenogreqio;
        }

        /**
         * Gets the value of the clrenogreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrenogreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveRenogPK }
         * 
         * 
         * @return
         *     The value of the clrenogreqpk property.
         */
        public List<SaveRenogPK> getCLRENOGREQPK() {
            if (clrenogreqpk == null) {
                clrenogreqpk = new ArrayList<>();
            }
            return this.clrenogreqpk;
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
