
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/OBTFLCService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SummaryQuery-IO" type="{http://fcubs.ofss.com/service/OBTFLCService}GuaranteeClaimPymt-SummaryQuery-IO-Type"/>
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
@XmlRootElement(name = "SUMMARYQUERYGUARANTEECLAIMPYMT_IOFS_REQ")
public class SUMMARYQUERYGUARANTEECLAIMPYMTIOFSREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SUMMARYQUERYGUARANTEECLAIMPYMTIOFSREQ.FCUBSBODY fcubsbody;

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
     *     {@link SUMMARYQUERYGUARANTEECLAIMPYMTIOFSREQ.FCUBSBODY }
     *     
     */
    public SUMMARYQUERYGUARANTEECLAIMPYMTIOFSREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link SUMMARYQUERYGUARANTEECLAIMPYMTIOFSREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SUMMARYQUERYGUARANTEECLAIMPYMTIOFSREQ.FCUBSBODY value) {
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
     *         <element name="SummaryQuery-IO" type="{http://fcubs.ofss.com/service/OBTFLCService}GuaranteeClaimPymt-SummaryQuery-IO-Type"/>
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
        "summaryQueryIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "SummaryQuery-IO", required = true)
        protected GuaranteeClaimPymtSummaryQueryIOType summaryQueryIO;

        /**
         * Obtiene el valor de la propiedad summaryQueryIO.
         * 
         * @return
         *     possible object is
         *     {@link GuaranteeClaimPymtSummaryQueryIOType }
         *     
         */
        public GuaranteeClaimPymtSummaryQueryIOType getSummaryQueryIO() {
            return summaryQueryIO;
        }

        /**
         * Define el valor de la propiedad summaryQueryIO.
         * 
         * @param value
         *     allowed object is
         *     {@link GuaranteeClaimPymtSummaryQueryIOType }
         *     
         */
        public void setSummaryQueryIO(GuaranteeClaimPymtSummaryQueryIOType value) {
            this.summaryQueryIO = value;
        }

    }

}
