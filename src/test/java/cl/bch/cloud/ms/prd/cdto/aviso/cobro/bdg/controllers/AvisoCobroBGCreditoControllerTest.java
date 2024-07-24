package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.controllers;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.Application;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.TestConfiguration;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.WireMockConfig;
import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.TestInstance;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.TestPropertySources;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = Application.class)
@ContextConfiguration(classes = {TestConfiguration.class, WireMockConfig.class})
@AutoConfigureMockMvc
@TestPropertySources({@TestPropertySource("classpath:ms-prd-cdto-aviso-cobro-bdg.properties")})
@DirtiesContext
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AvisoCobroBGCreditoControllerTest {
    private final String REQUEST_BODY = "{\n" +
            "    \"boleta\": {\n" +
            "        \"fechaAvisoCobro\": \"2023-05-12\",\n" +
            "        \"montoSolicitudCobro\": \"5104.52\",\n" +
            "        \"descripcionSolicitud\": \"Cliente instruye por carta proceder al cobro de la BDG N504415-6 uf.5104,52 con abono a cta.cte.000-18400-04\",\n" +
            "        \"numeroBG\": \"00038201985044156\"\n" +
            "    },\n" +
            "    \"credito\": {\n" +
            "        \"numeroCredito\": \"000001\",\n" +
            "        \"fechaOperacion\": \"2023-05-12\",\n" +
            "        \"sucursalOperacion\": \"001\",\n" +
            "        \"fechaVencimientoOriginal\": \"2023-05-12\",\n" +
            "        \"fechaVencimientoNueva\": \"2023-05-12\",\n" +
            "        \"fechaPrimerVencimientoNueva\": \"2023-05-12\",\n" +
            "        \"componenteCuotas\": {\n" +
            "            \"numeroCuotas\": \"1\",\n" +
            "            \"frecuencia\": \"1\",\n" +
            "            \"periodicidad\": \"M\"\n" +
            "        }\n" +
            "    }\n" +
            "}";


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WireMockServer mockService;

    @AfterAll
    public void fin() {
        this.mockService.stop();
    }

    @Test
    public void testConsultarInformacionCreditoRestOk() throws Exception {
        this.mockService.stubFor(get(urlEqualTo("/productos/creditos/flujo/postventa/000101930483024303"))
                .willReturn(aResponse().withStatus(200).withHeader("Content-Type", "application/json")
                        .withBodyFile("mocks/ms_flujo_response_14.json")
        ));
        final ResultActions result =
                mockMvc.perform(MockMvcRequestBuilders.post("/productos/creditos/aviso/cobro-bdg")
                                .contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON)
                                .header("usuario", "mdw")
                                .header("pathService", "mdw")
                                .header("idTransaccionNegocio", "mdw_1258_m1113154213")
                                .header("internalCode", "MIDDLEWARE")
                                .header("fechaHora", "2020-10-02T21:40:00.516-03:00")
                                .header("idCanal", "PCOMERCIAL")
                                .header("numeroSucursal", "004")
                                .header("prioridad", "0")
                                .content(REQUEST_BODY))
                        .andDo(MockMvcResultHandlers.print());
    }
}
