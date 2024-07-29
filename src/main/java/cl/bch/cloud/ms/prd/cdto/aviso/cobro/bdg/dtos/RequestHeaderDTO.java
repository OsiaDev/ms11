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

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String usuario;
        private String pathService;
        private String idTransaccionNegocio;
        private String internalCode;
        private String fechaHora;
        private String idCanal;
        private String numeroSucursal;
        private String prioridad;

        public Builder usuario(String usuario) {
            this.usuario = usuario;
            return this;
        }

        public Builder pathService(String pathService) {
            this.pathService = pathService;
            return this;
        }

        public Builder idTransaccionNegocio(String idTransaccionNegocio) {
            this.idTransaccionNegocio = idTransaccionNegocio;
            return this;
        }

        public Builder internalCode(String internalCode) {
            this.internalCode = internalCode;
            return this;
        }

        public Builder fechaHora(String fechaHora) {
            this.fechaHora = fechaHora;
            return this;
        }

        public Builder idCanal(String idCanal) {
            this.idCanal = idCanal;
            return this;
        }

        public Builder numeroSucursal(String numeroSucursal) {
            this.numeroSucursal = numeroSucursal;
            return this;
        }

        public Builder prioridad(String prioridad) {
            this.prioridad = prioridad;
            return this;
        }

        public RequestHeaderDTO build() {
            return new RequestHeaderDTO(usuario, pathService, idTransaccionNegocio, internalCode, fechaHora, idCanal, numeroSucursal, prioridad);
        }
    }
}
