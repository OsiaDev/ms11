package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.Application;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.TestConfiguration;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config.WireMockConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.TestPropertySources;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.*;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = Application.class)
@ContextConfiguration(classes = { TestConfiguration.class, WireMockConfig.class})
@TestPropertySources({@TestPropertySource("classpath:ms-prd-cdto-aviso-cobro-bdg.properties")})
@DirtiesContext
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
class UtilsTest {

    @Test
    void testPrivateAlertConstructor() {
        try {
            Constructor<Alerts> constructor = Alerts.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateConvertersConstructor() {
        try {
            Constructor<Converters> constructor = Converters.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateCreateGuaranteeClaimMapperConstructor() {
        try {
            Constructor<CreateGuaranteeClaimMapper> constructor =
                    CreateGuaranteeClaimMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateFCUBDefaultHeadersConstructor() {
        try {
            Constructor<FCUBDefaultHeaders> constructor =
                    FCUBDefaultHeaders.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateOBTLFDefaultHeadersConstructor() {
        try {
            Constructor<OBTLFCDefaultHeaders> constructor =
                    OBTLFCDefaultHeaders.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateOutputResponseMapperConstructor() {
        try {
            Constructor<OutputResponseMapper> constructor =
                    OutputResponseMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateQueryOnlineCallMapperConstructor() {
        try {
            Constructor<QueryOnlineCallMapper> constructor =
                    QueryOnlineCallMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateQueryTransaConstructor() {
        try {
            Constructor<QueryOnlineCallMapper> constructor =
                    QueryOnlineCallMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateQueryTransactionsStatMapperConstructor() {
        try {
            Constructor<QueryTransactionsStatMapper> constructor =
                    QueryTransactionsStatMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateQueryTxnStatusMapperConstructor() {
        try {
            Constructor<QueryTxnStatusMapper> constructor =
                    QueryTxnStatusMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateRequestReverseAccountCoreMapperConstructor() {
        try {
            Constructor<RequestReverseAccountCoreMapper> constructor =
                    RequestReverseAccountCoreMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateReverseBGTransactionMapperConstructor() {
        try {
            Constructor<ReverseBGTransactionMapper> constructor =
                    ReverseBGTransactionMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }

    @Test
    void testPrivateUploadCLRolloverMapperConstructor() {
        try {
            Constructor<UploadCLRolloverMapper> constructor =
                    UploadCLRolloverMapper.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("El constructor privado debería lanzar una excepción");
        } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
            assertTrue(e.getCause() instanceof UnsupportedOperationException, "Excepción incorrecta lanzada");
        }
    }
}
