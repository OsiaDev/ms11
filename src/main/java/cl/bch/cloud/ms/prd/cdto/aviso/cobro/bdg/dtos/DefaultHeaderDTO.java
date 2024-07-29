package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DefaultHeaderDTO {
    private String idCanal;
    private String idTransaccion;
    private String operacion;
    private String user;
}
