package br.com.empresa.rh.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.empresa.rh.entity.AvaliacaoDesempenho;
import br.com.empresa.rh.repository.AvaliacaoRepository;
import br.com.empresa.rh.repository.AvaliacaoRepository;

@Service
public class AvaliacaoService {

    @Autowired
    protected AvaliacaoRepository avaliacaoRepository;

    public AvaliacaoDesempenho save(AvaliacaoDesempenho a) {
        return avaliacaoRepository.save(a);
    }

    public List<AvaliacaoDesempenho> findAll() {
        return avaliacaoRepository.findAll();
    }

    public AvaliacaoDesempenho findById(Long id) {
        return avaliacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avaliação de desempenho não encontrada"));
    }

    public void deleteById(Long id) {
        if (!avaliacaoRepository.existsById(id)) {
            throw new RuntimeException("Avaliação de desempenho não encontrada");
        }
        avaliacaoRepository.deleteById(id);
    }
}