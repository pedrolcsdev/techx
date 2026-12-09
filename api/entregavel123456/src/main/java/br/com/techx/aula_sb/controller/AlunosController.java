package br.com.techx.aula_sb.controller;

import br.com.techx.aula_sb.dto.AlunoResponse;
import br.com.techx.aula_sb.exception.ParametroInvalidoException;
import br.com.techx.aula_sb.service.AlunoService;
import java.util.List;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/alunos")
public class AlunosController {
    private final AlunoService service;

    public AlunosController(AlunoService service) {
        this.service = service;
    }

    public record Meta(long totalItems, int itemsPerPage, int currentPage, int totalPages,
                       String first, String prev, String next, String last) {}
    public record Resultado(List<AlunoResponse> data, Meta meta) {}

    @GetMapping
    public Resultado listar(@RequestParam(defaultValue = "1") int page,
                            @RequestParam(defaultValue = "10") int limit,
                            @RequestParam(defaultValue = "id") String sort,
                            @RequestParam(defaultValue = "asc") String order,
                            @RequestParam(required = false) String nome,
                            @RequestParam(required = false) Integer minIdade,
                            @RequestParam(required = false) Integer maxIdade) {
        if (page < 1 || limit < 1 || !Set.of("id", "nome", "idade", "ra").contains(sort)
                || !(order.equalsIgnoreCase("asc") || order.equalsIgnoreCase("desc"))
                || (minIdade != null && minIdade < 0) || (maxIdade != null && maxIdade < 0)
                || (minIdade != null && maxIdade != null && minIdade > maxIdade)) {
            throw new ParametroInvalidoException("Parâmetros de paginação, ordenação ou filtro inválidos.");
        }
        int tamanho = Math.min(limit, 100);
        if ((long) (page - 1) * tamanho > Integer.MAX_VALUE) {
            throw new ParametroInvalidoException("A página solicitada é muito alta.");
        }
        Sort ordenacao = Sort.by(Sort.Direction.fromString(order), sort);
        if (!sort.equals("id")) ordenacao = ordenacao.and(Sort.by("id"));
        Page<AlunoResponse> resultado = service.listar(nome, minIdade, maxIdade,
                PageRequest.of(page - 1, tamanho, ordenacao));
        int ultima = Math.max(1, resultado.getTotalPages());
        return new Resultado(resultado.getContent(), new Meta(resultado.getTotalElements(), tamanho, page,
                resultado.getTotalPages(), link(1, tamanho), page > 1 ? link(page - 1, tamanho) : null,
                page < resultado.getTotalPages() ? link(page + 1, tamanho) : null, link(ultima, tamanho)));
    }

    private String link(int page, int limit) {
        return ServletUriComponentsBuilder.fromCurrentRequest().replaceQueryParam("page", page)
                .replaceQueryParam("limit", limit).build().encode().toUriString();
    }
}
