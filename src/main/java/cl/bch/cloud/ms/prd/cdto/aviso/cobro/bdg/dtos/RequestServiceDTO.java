package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@XmlRootElement(name = "RequestServiceDTO")
@XmlAccessorType(XmlAccessType.FIELD)
public class RequestServiceDTO {
    @XmlElement(name = "header")
    private RequestHeaderDTO header;

    @XmlElement(name = "request")
    private IngresoAvisoCobroBGRequestDTO request;

    @XmlElement(name = "user14")
    private String user14;
}
