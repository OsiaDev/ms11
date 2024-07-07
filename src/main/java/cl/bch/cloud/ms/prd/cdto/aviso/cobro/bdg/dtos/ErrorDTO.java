package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ErrorDTO {
    private List<DescripcionAlertaDTO> error;
}
