package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.validation.constraints.NotNull;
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
public class IngresoAvisoCobroBGRequestDTO {
    @XmlElement(name = "boleta")
    @NotNull
    private BoletaDTO boleta;

    @XmlElement(name = "credito")
    @NotNull
    private CreditoDTO credito;
}
