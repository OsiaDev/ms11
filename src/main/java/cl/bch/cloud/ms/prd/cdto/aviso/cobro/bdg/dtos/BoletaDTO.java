package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class BoletaDTO {
    @XmlElement(name = "fechaAvisoCobro")
    @NotNull
    private String fechaAvisoCobro;

    @XmlElement(name = "montoSolicitudCobro")
    @NotNull
    private String montoSolicitudCobro;

    @XmlElement(name = "descripcionSolicitud")
    @NotNull
    private String descripcionSolicitud;

    @XmlElement(name = "numeroBG")
    @NotNull
    private String numeroBG;
}

