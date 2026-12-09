package br.com.techx.aula_sb.dto;

import br.com.techx.aula_sb.model.Curso;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AlunoRequest {


    @NotBlank(message = "O nome é obrigatório.")
    private String nome;
    @Positive(message = "A idade deve ser maior que zero.")
    private int idade;
    @Positive(message = "O RA deve ser maior que zero.")
    private int ra;
    @NotNull(message = "O curso é obrigatório.")
    @Positive(message = "O ID do curso deve ser maior que zero.")
    private Long idCurso;
}
