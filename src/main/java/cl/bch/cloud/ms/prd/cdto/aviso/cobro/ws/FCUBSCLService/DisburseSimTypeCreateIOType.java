
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DisburseSimType-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="DisburseSimType-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="AMNT_TO_BE_DISBUR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TRN_BRN_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Mdsbr-Component" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Acc-Schedules" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "DisburseSimType-Create-IO-Type", propOrder = {
    "acno",
    "amnttobedisbur",
    "trnbrncode",
    "mdsbrComponent"
})
public class DisburseSimTypeCreateIOType {

    @XmlElement(name = "AC_NO", required = true)
    protected String acno;
    @XmlElement(name = "AMNT_TO_BE_DISBUR")
    protected BigDecimal amnttobedisbur;
    @XmlElement(name = "TRN_BRN_CODE", required = true)
    protected String trnbrncode;
    @XmlElement(name = "Mdsbr-Component")
    protected List<DisburseSimTypeCreateIOType.MdsbrComponent> mdsbrComponent;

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
     * Obtiene el valor de la propiedad amnttobedisbur.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMNTTOBEDISBUR() {
        return amnttobedisbur;
    }

    /**
     * Define el valor de la propiedad amnttobedisbur.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMNTTOBEDISBUR(BigDecimal value) {
        this.amnttobedisbur = value;
    }

    /**
     * Obtiene el valor de la propiedad trnbrncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRNBRNCODE() {
        return trnbrncode;
    }

    /**
     * Define el valor de la propiedad trnbrncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRNBRNCODE(String value) {
        this.trnbrncode = value;
    }

    /**
     * Gets the value of the mdsbrComponent property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the mdsbrComponent property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMdsbrComponent().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DisburseSimTypeCreateIOType.MdsbrComponent }
     * 
     * 
     * @return
     *     The value of the mdsbrComponent property.
     */
    public List<DisburseSimTypeCreateIOType.MdsbrComponent> getMdsbrComponent() {
        if (mdsbrComponent == null) {
            mdsbrComponent = new ArrayList<>();
        }
        return this.mdsbrComponent;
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
     *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Acc-Schedules" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "accountnumber",
        "branchcode",
        "accSchedules"
    })
    public static class MdsbrComponent {

        @XmlElement(name = "ACCOUNT_NUMBER")
        protected String accountnumber;
        @XmlElement(name = "BRANCH_CODE")
        protected String branchcode;
        @XmlElement(name = "Acc-Schedules")
        protected List<DisburseSimTypeCreateIOType.MdsbrComponent.AccSchedules> accSchedules;

        /**
         * Obtiene el valor de la propiedad accountnumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCOUNTNUMBER() {
            return accountnumber;
        }

        /**
         * Define el valor de la propiedad accountnumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCOUNTNUMBER(String value) {
            this.accountnumber = value;
        }

        /**
         * Obtiene el valor de la propiedad branchcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRANCHCODE() {
            return branchcode;
        }

        /**
         * Define el valor de la propiedad branchcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRANCHCODE(String value) {
            this.branchcode = value;
        }

        /**
         * Gets the value of the accSchedules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accSchedules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccSchedules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DisburseSimTypeCreateIOType.MdsbrComponent.AccSchedules }
         * 
         * 
         * @return
         *     The value of the accSchedules property.
         */
        public List<DisburseSimTypeCreateIOType.MdsbrComponent.AccSchedules> getAccSchedules() {
            if (accSchedules == null) {
                accSchedules = new ArrayList<>();
            }
            return this.accSchedules;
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
         *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "eventseqno"
        })
        public static class AccSchedules {

            @XmlElement(name = "EVENT_SEQ_NO")
            protected BigDecimal eventseqno;

            /**
             * Obtiene el valor de la propiedad eventseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEVENTSEQNO() {
                return eventseqno;
            }

            /**
             * Define el valor de la propiedad eventseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEVENTSEQNO(BigDecimal value) {
                this.eventseqno = value;
            }

        }

    }

}
