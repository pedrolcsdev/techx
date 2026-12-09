package br.com.techx.aula_sb.service;

import br.com.techx.aula_sb.exception.RegraNegocioException;
import br.com.techx.aula_sb.exception.RecursoNaoEncontradoException;
import br.com.techx.aula_sb.dto.AlunoRequest;
import br.com.techx.aula_sb.dto.AlunoResponse;
import br.com.techx.aula_sb.model.Aluno;
import br.com.techx.aula_sb.model.Curso;
import br.com.techx.aula_sb.repository.AlunoRepository;
import br.com.techx.aula_sb.repository.CursoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public List<Aluno> buscar(){
        return alunoRepository.findAll();
    }

    public Page<AlunoResponse> listar(String nome, Integer minIdade, Integer maxIdade, Pageable pageable) {
        return alunoRepository.filtrar(nome, minIdade, maxIdade, pageable)
                .map(a -> new AlunoResponse(a.getId(), a.getNome(), a.getIdade(), a.getRa()));
    }

    public void create(AlunoRequest alunoRequest) {
        Aluno entity = new Aluno();

        BeanUtils.copyProperties(alunoRequest, entity);

        Curso curso = cursoRepository.findById(alunoRequest.getIdCurso())
                        .orElseThrow(() -> new RegraNegocioException("O curso informado não existe."));

        entity.setCurso(curso);

        alunoRepository.save(entity);
    }

    public AlunoResponse findById(Long id){
        Aluno aluno = alunoRepository
                        .findById(id)
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));
        return new AlunoResponse(aluno.getId(), aluno.getNome(), aluno.getIdade(), aluno.getRa());
    }

    public void update(Long id, AlunoRequest alunoRequest){
        Aluno entity = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));
        entity.setNome(alunoRequest.getNome());
        entity.setIdade(alunoRequest.getIdade());
        entity.setRa(alunoRequest.getRa());

        alunoRepository.save(entity);


    }

    public void deleteById(Long id){
        if (!alunoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Aluno não encontrado.");
        }
        alunoRepository.deleteById(id);
    }


}














//public AlunoResponse findById(Long id){
//    Optional<Aluno> optionalAluno = alunoRepository.findById(id);
//
//    if (optionalAluno.isPresent()){
//        Aluno entity = optionalAluno.get();
//        return new AlunoResponse(entity.getId(), entity.getNome(), entity.getIdade(), entity.getRa());
//    }else {
//        throw new RecursoNaoEncontradoException("Aluno não encontrado.");
//    }
//}