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
    @NotNull(message = "el parametro fechaAvisoCobro no puede ser nulo")
    private String fechaAvisoCobro;

    @XmlElement(name = "montoSolicitudCobro")
    @NotNull(message = "el parametro montoSolicitudCobro no puede ser nulo")
    private String montoSolicitudCobro;

    @XmlElement(name = "descripcionSolicitud")
    @NotNull(message = "el parametro descripcionSolicitud no puede ser nulo")
    private String descripcionSolicitud;

    @XmlElement(name = "numeroBG")
    @NotNull(message = "el parametro numeroBG no puede ser nulo")
    private String numeroBG;
}

