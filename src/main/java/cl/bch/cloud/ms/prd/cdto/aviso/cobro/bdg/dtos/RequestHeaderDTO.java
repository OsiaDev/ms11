package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class RequestHeaderDTO {
    @XmlElement(name = "usuario")
    private String usuario;

    @XmlElement(name = "pathService")
    private String pathService;

    @XmlElement(name = "internalCode")
    private String internalCode;

    @XmlElement(name = "idTransaccionNegocio")
    private String idTransaccionNegocio;

    @XmlElement(name = "fechaHora")
    private String fechaHora;

    @XmlElement(name = "idCanal")
    private String idCanal;

    @XmlElement(name = "numeroSucursal")
    private String numeroSucursal;

    @XmlElement(name = "prioridad")
    private String prioridad;
}
