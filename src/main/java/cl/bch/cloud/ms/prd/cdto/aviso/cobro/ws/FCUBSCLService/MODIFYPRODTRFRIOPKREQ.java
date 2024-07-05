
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
 *                   <element name="Cltb-Prod-Brn-Transfer-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProdTrfr-Modify-IO-Type"/>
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
@XmlRootElement(name = "MODIFYPRODTRFR_IOPK_REQ")
public class MODIFYPRODTRFRIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected MODIFYPRODTRFRIOPKREQ.FCUBSBODY fcubsbody;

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
     *     {@link MODIFYPRODTRFRIOPKREQ.FCUBSBODY }
     *     
     */
    public MODIFYPRODTRFRIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link MODIFYPRODTRFRIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(MODIFYPRODTRFRIOPKREQ.FCUBSBODY value) {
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
     *         <element name="Cltb-Prod-Brn-Transfer-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ProdTrfr-Modify-IO-Type"/>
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
        "cltbProdBrnTransferIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Cltb-Prod-Brn-Transfer-IO", required = true)
        protected ProdTrfrModifyIOType cltbProdBrnTransferIO;

        /**
         * Obtiene el valor de la propiedad cltbProdBrnTransferIO.
         * 
         * @return
         *     possible object is
         *     {@link ProdTrfrModifyIOType }
         *     
         */
        public ProdTrfrModifyIOType getCltbProdBrnTransferIO() {
            return cltbProdBrnTransferIO;
        }

        /**
         * Define el valor de la propiedad cltbProdBrnTransferIO.
         * 
         * @param value
         *     allowed object is
         *     {@link ProdTrfrModifyIOType }
         *     
         */
        public void setCltbProdBrnTransferIO(ProdTrfrModifyIOType value) {
            this.cltbProdBrnTransferIO = value;
        }

    }

}
