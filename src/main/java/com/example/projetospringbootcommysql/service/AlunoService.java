
package com.example.projetospringbootcommysql.service;

import com.example.projetospringbootcommysql.entity.AlunoEntity;
import com.example.projetospringbootcommysql.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public AlunoEntity cadastrarAluno(AlunoEntity novoAluno) {
        return alunoRepository.save(novoAluno);
    }

    public List<AlunoEntity> listarAlunos() {
        return alunoRepository.findAll();
    }

    public AlunoEntity buscarAlunoPorId(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aluno não encontrado"
                ));
    }

    public AlunoEntity atualizarAluno(Long id, AlunoEntity alunoAtualizado) {
        AlunoEntity alunoAtual = buscarAlunoPorId(id);

        alunoAtual.setNome(alunoAtualizado.getNome());
        alunoAtual.setIdade(alunoAtualizado.getIdade());
        alunoAtual.setRegistroAluno(alunoAtualizado.getRegistroAluno());
        alunoAtual.setEmailInstitucional(alunoAtualizado.getEmailInstitucional());
        alunoAtual.setTurma(alunoAtualizado.getTurma());
        alunoAtual.setPeriodo(alunoAtualizado.getPeriodo());
        alunoAtual.setApresentacao(alunoAtualizado.getApresentacao());

        return alunoRepository.save(alunoAtual);
    }

    public void deletarAluno(Long id) {
        AlunoEntity aluno = buscarAlunoPorId(id);
        alunoRepository.delete(aluno);
    }
}
