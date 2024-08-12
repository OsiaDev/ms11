package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class IngresoAvisoCobroBGRequestDTO {
    @NotNull(message = "el parametro ingresarAvisoCobroBGRq no puede ser nulo")
    @Valid
    private IngresarAvisoCobroBGRqRequestDTO ingresarAvisoCobroBGRq;
}
