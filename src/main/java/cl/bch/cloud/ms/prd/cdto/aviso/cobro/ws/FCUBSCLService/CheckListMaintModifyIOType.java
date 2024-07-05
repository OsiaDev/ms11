
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CheckListMaint-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CheckListMaint-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="EVENT_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Cltms-Check-List-Detail" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CHECK_LIST_ITEM" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "CheckListMaint-Modify-IO-Type", propOrder = {
    "modulecode",
    "productcode",
    "eventcode",
    "maker",
    "makerstamp",
    "cltmsCheckListDetail"
})
public class CheckListMaintModifyIOType {

    @XmlElement(name = "MODULE_CODE")
    protected String modulecode;
    @XmlElement(name = "PRODUCT_CODE", required = true)
    protected String productcode;
    @XmlElement(name = "EVENT_CODE", required = true)
    protected String eventcode;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "Cltms-Check-List-Detail")
    protected List<CheckListMaintModifyIOType.CltmsCheckListDetail> cltmsCheckListDetail;

    /**
     * Obtiene el valor de la propiedad modulecode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULECODE() {
        return modulecode;
    }

    /**
     * Define el valor de la propiedad modulecode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULECODE(String value) {
        this.modulecode = value;
    }

    /**
     * Obtiene el valor de la propiedad productcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTCODE() {
        return productcode;
    }

    /**
     * Define el valor de la propiedad productcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTCODE(String value) {
        this.productcode = value;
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
     * Obtiene el valor de la propiedad maker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Define el valor de la propiedad maker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
    }

    /**
     * Obtiene el valor de la propiedad makerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Define el valor de la propiedad makerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Gets the value of the cltmsCheckListDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cltmsCheckListDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsCheckListDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CheckListMaintModifyIOType.CltmsCheckListDetail }
     * 
     * 
     * @return
     *     The value of the cltmsCheckListDetail property.
     */
    public List<CheckListMaintModifyIOType.CltmsCheckListDetail> getCltmsCheckListDetail() {
        if (cltmsCheckListDetail == null) {
            cltmsCheckListDetail = new ArrayList<>();
        }
        return this.cltmsCheckListDetail;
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
     *         <element name="CHECK_LIST_ITEM" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "checklistitem"
    })
    public static class CltmsCheckListDetail {

        @XmlElement(name = "CHECK_LIST_ITEM", required = true)
        protected String checklistitem;

        /**
         * Obtiene el valor de la propiedad checklistitem.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHECKLISTITEM() {
            return checklistitem;
        }

        /**
         * Define el valor de la propiedad checklistitem.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHECKLISTITEM(String value) {
            this.checklistitem = value;
        }

    }

}
