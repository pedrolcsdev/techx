package br.com.techx.aula_sb;

import br.com.techx.aula_sb.controller.AlunosController;
import br.com.techx.aula_sb.exception.GlobalExceptionHandler;
import br.com.techx.aula_sb.model.Aluno;
import br.com.techx.aula_sb.repository.AlunoRepository;
import br.com.techx.aula_sb.service.AlunoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:paginacao;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa", "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class AlunosPaginacaoTest {
    @Autowired AlunoRepository repository;
    @Autowired AlunoService service;
    MockMvc mvc;

    @BeforeEach
    void preparar() {
        repository.deleteAll();
        repository.save(new Aluno(null, "Ana", 20, 1, null));
        repository.save(new Aluno(null, "Ana Paula", 25, 2, null));
        repository.save(new Aluno(null, "Anabela", 35, 3, null));
        repository.save(new Aluno(null, "Bruno", 21, 4, null));
        mvc = MockMvcBuilders.standaloneSetup(new AlunosController(service))
                .setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    @Test
    void filtraOrdenaEPaginaNoBanco() throws Exception {
        mvc.perform(get("/api/alunos?nome=ANA&minIdade=18&maxIdade=30&sort=idade&order=desc&limit=1&page=1"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data.length()").value(1))
                .andExpect(jsonPath("$.data[0].nome").value("Ana Paula"))
                .andExpect(jsonPath("$.meta.totalItems").value(2))
                .andExpect(jsonPath("$.meta.totalPages").value(2))
                .andExpect(jsonPath("$.meta.next").value(org.hamcrest.Matchers.containsString("page=2")))
                .andExpect(jsonPath("$.meta.next").value(org.hamcrest.Matchers.containsString("nome=ANA")))
                .andExpect(jsonPath("$.meta.prev").isEmpty());
        mvc.perform(get("/api/alunos?nome=ANA&minIdade=18&maxIdade=30&sort=idade&order=desc&limit=1&page=2"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data[0].nome").value("Ana"))
                .andExpect(jsonPath("$.meta.prev").value(org.hamcrest.Matchers.containsString("page=1")))
                .andExpect(jsonPath("$.meta.next").isEmpty());
    }

    @Test
    void limitaTamanhoETrataPaginaVazia() throws Exception {
        mvc.perform(get("/api/alunos").param("limit", "1000000").param("nome", "inexistente"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data.length()").value(0))
                .andExpect(jsonPath("$.meta.itemsPerPage").value(100))
                .andExpect(jsonPath("$.meta.totalPages").value(0));
    }

    @Test
    void rejeitaParametrosInvalidos() throws Exception {
        for (String query : new String[]{"page=0", "limit=0", "sort=curso", "order=outro",
                "minIdade=30&maxIdade=18", "page=2147483647&limit=100"}) {
            mvc.perform(get("/api/alunos?" + query)).andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.error").value("INVALID_PARAMETER"));
        }
    }
}
