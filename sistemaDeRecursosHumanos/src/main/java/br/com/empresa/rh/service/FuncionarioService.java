package br.com.empresa.rh.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.empresa.rh.entity.Funcionario;
import br.com.empresa.rh.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

    @Autowired
    protected FuncionarioRepository funcionarioRepository;

    public Funcionario save(Funcionario f) {
        return funcionarioRepository.save(f);
    }

    /** Retorna uma lista com todos os funcionários cadastrados. */
    public List<Funcionario> findAll() {
        return funcionarioRepository.findAll();
    }

    /** Busca um funcionário pelo seu ID. */
    public Funcionario findById(Long id) {
        return funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    /** Remove um funcionário pelo seu ID. */
    public void deleteById(Long id) {
        if (!funcionarioRepository.existsById(id)) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        funcionarioRepository.deleteById(id);
    }

    /** Verifica se já existe um funcionário cadastrado com o e-mail informado. */
    public boolean existsByEmail(String email) {
        return funcionarioRepository.existsByEmail(email);
    }
}