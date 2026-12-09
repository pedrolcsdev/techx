package br.com.techx.aula_sb;

import br.com.techx.aula_sb.controller.AlunoController;
import br.com.techx.aula_sb.dto.AlunoRequest;
import br.com.techx.aula_sb.exception.GlobalExceptionHandler;
import br.com.techx.aula_sb.exception.RegraNegocioException;
import br.com.techx.aula_sb.service.AlunoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ApiErrosTest {
    private AlunoService service;
    private MockMvc mvc;
    private final String valido = "{\"nome\":\"Ana\",\"idade\":20,\"ra\":123,\"idCurso\":1}";

    @BeforeEach
    void configurar() {
        service = mock(AlunoService.class);
        AlunoController controller = new AlunoController();
        ReflectionTestUtils.setField(controller, "alunoService", service);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler()).setValidator(validator).build();
    }

    @Test
    void rejeitaDadosInvalidosAntesDeChamarService() throws Exception {
        mvc.perform(post("/api/aluno").contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"\",\"idade\":0,\"ra\":0}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.error").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.details[?(@.field == 'idade')]").exists())
                .andExpect(jsonPath("$.timestamp").exists());
        verifyNoInteractions(service);
    }

    @Test
    void rejeitaJsonInvalido() throws Exception {
        mvc.perform(post("/api/aluno").contentType(MediaType.APPLICATION_JSON).content("{"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.error").value("INVALID_JSON"));
        verifyNoInteractions(service);
    }

    @Test
    void trataRegraDeNegocio() throws Exception {
        doThrow(new RegraNegocioException("O curso informado não existe.")).when(service).create(any(AlunoRequest.class));
        mvc.perform(post("/api/aluno").contentType(MediaType.APPLICATION_JSON).content(valido))
                .andExpect(status().isUnprocessableEntity()).andExpect(jsonPath("$.error").value("BUSINESS_ERROR"));
    }

    @Test
    void ocultaDetalhesDeErroInterno() throws Exception {
        doThrow(new RuntimeException("detalhe secreto")).when(service).create(any(AlunoRequest.class));
        mvc.perform(post("/api/aluno").contentType(MediaType.APPLICATION_JSON).content(valido))
                .andExpect(status().isInternalServerError()).andExpect(jsonPath("$.error").value("INTERNAL_ERROR"))
                .andExpect(jsonPath("$.message").value("Erro interno no servidor. Tente novamente mais tarde."));
    }

    @Test
    void rotaInexistenteRetorna404Padronizado() throws Exception {
        mvc.perform(get("/rota-inexistente"))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.error").value("NOT_FOUND"));
    }

    @Test
    void aceitaDadosValidos() throws Exception {
        mvc.perform(post("/api/aluno").contentType(MediaType.APPLICATION_JSON).content(valido))
                .andExpect(status().isOk());
        verify(service).create(any(AlunoRequest.class));
    }
}
