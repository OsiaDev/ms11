
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para SimulationVami-Delete-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SimulationVami-Delete-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCNOVAMD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRNVAMD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimulationVami-Delete-IO-Type", propOrder = {
    "accnovamd",
    "brnvamd"
})
public class SimulationVamiDeleteIOType {

    @XmlElement(name = "ACCNOVAMD", required = true)
    protected String accnovamd;
    @XmlElement(name = "BRNVAMD")
    protected String brnvamd;

    /**
     * Obtiene el valor de la propiedad accnovamd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNOVAMD() {
        return accnovamd;
    }

    /**
     * Define el valor de la propiedad accnovamd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNOVAMD(String value) {
        this.accnovamd = value;
    }

    /**
     * Obtiene el valor de la propiedad brnvamd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRNVAMD() {
        return brnvamd;
    }

    /**
     * Define el valor de la propiedad brnvamd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRNVAMD(String value) {
        this.brnvamd = value;
    }

}
