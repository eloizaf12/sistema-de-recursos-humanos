package br.com.empresa.rh.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.empresa.rh.entity.DocumentoPessoal;
import br.com.empresa.rh.repository.DocumentoRepository;

@Service
public class DocumentoService {

    @Autowired
    protected DocumentoRepository documentoRepository;

    public DocumentoPessoal save(DocumentoPessoal d) {
        return documentoRepository.save(d);
    }

    public List<DocumentoPessoal> findAll() {
        return documentoRepository.findAll();
    }

    public DocumentoPessoal findById(Long id) {
        return documentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Documento pessoal não encontrado"));
    }

    public void deleteById(Long id) {
        if (!documentoRepository.existsById(id)) {
            throw new RuntimeException("Documento pessoal não encontrado");
        }
        documentoRepository.deleteById(id);
    }
}