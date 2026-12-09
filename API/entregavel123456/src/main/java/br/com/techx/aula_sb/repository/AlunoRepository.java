package br.com.techx.aula_sb.repository;

import br.com.techx.aula_sb.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;


@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    @Query("""
            SELECT a FROM Aluno a
            WHERE (:nome IS NULL OR LOWER(a.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
              AND (:minIdade IS NULL OR a.idade >= :minIdade)
              AND (:maxIdade IS NULL OR a.idade <= :maxIdade)
            """)
    Page<Aluno> filtrar(@Param("nome") String nome, @Param("minIdade") Integer minIdade,
                        @Param("maxIdade") Integer maxIdade, Pageable pageable);
}
