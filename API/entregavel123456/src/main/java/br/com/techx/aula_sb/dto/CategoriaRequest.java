package br.com.techx.aula_sb.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CategoriaRequest {

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;
}
