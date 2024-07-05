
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
 *                   <element name="Clvws-Roll-Consol-Master-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ConsolRoll-Authorize-IO-Type"/>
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
@XmlRootElement(name = "AUTHORIZECONSOLROLL_IOPK_REQ")
public class AUTHORIZECONSOLROLLIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected AUTHORIZECONSOLROLLIOPKREQ.FCUBSBODY fcubsbody;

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
     *     {@link AUTHORIZECONSOLROLLIOPKREQ.FCUBSBODY }
     *     
     */
    public AUTHORIZECONSOLROLLIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link AUTHORIZECONSOLROLLIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(AUTHORIZECONSOLROLLIOPKREQ.FCUBSBODY value) {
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
     *         <element name="Clvws-Roll-Consol-Master-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ConsolRoll-Authorize-IO-Type"/>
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
        "clvwsRollConsolMasterIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Clvws-Roll-Consol-Master-IO", required = true)
        protected ConsolRollAuthorizeIOType clvwsRollConsolMasterIO;

        /**
         * Obtiene el valor de la propiedad clvwsRollConsolMasterIO.
         * 
         * @return
         *     possible object is
         *     {@link ConsolRollAuthorizeIOType }
         *     
         */
        public ConsolRollAuthorizeIOType getClvwsRollConsolMasterIO() {
            return clvwsRollConsolMasterIO;
        }

        /**
         * Define el valor de la propiedad clvwsRollConsolMasterIO.
         * 
         * @param value
         *     allowed object is
         *     {@link ConsolRollAuthorizeIOType }
         *     
         */
        public void setClvwsRollConsolMasterIO(ConsolRollAuthorizeIOType value) {
            this.clvwsRollConsolMasterIO = value;
        }

    }

}
