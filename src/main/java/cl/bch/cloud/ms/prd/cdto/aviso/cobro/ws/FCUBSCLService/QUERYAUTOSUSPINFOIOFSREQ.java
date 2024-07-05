
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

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
 *                   <element name="CL-AutosuspInfo-Qry-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}QueryAutosuspInfo"/>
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
@XmlRootElement(name = "QUERYAUTOSUSPINFO_IOFS_REQ")
public class QUERYAUTOSUSPINFOIOFSREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected QUERYAUTOSUSPINFOIOFSREQ.FCUBSBODY fcubsbody;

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
     *     {@link QUERYAUTOSUSPINFOIOFSREQ.FCUBSBODY }
     *     
     */
    public QUERYAUTOSUSPINFOIOFSREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link QUERYAUTOSUSPINFOIOFSREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(QUERYAUTOSUSPINFOIOFSREQ.FCUBSBODY value) {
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
     *         <element name="CL-AutosuspInfo-Qry-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}QueryAutosuspInfo"/>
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
        "clAutosuspInfoQryReq"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "CL-AutosuspInfo-Qry-Req", required = true)
        protected QueryAutosuspInfo clAutosuspInfoQryReq;

        /**
         * Obtiene el valor de la propiedad clAutosuspInfoQryReq.
         * 
         * @return
         *     possible object is
         *     {@link QueryAutosuspInfo }
         *     
         */
        public QueryAutosuspInfo getCLAutosuspInfoQryReq() {
            return clAutosuspInfoQryReq;
        }

        /**
         * Define el valor de la propiedad clAutosuspInfoQryReq.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryAutosuspInfo }
         *     
         */
        public void setCLAutosuspInfoQryReq(QueryAutosuspInfo value) {
            this.clAutosuspInfoQryReq = value;
        }

    }

}
