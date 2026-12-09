package br.com.techx.aula_sb.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProdutoRequest {

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;
    @NotNull(message = "A categoria é obrigatória.")
    @Positive(message = "O ID da categoria deve ser maior que zero.")
    private Long categoriaId;
}