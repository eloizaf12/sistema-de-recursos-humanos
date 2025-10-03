package br.com.empresa.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.empresa.rh.entity.DocumentoPessoal;

@Repository
public interface DocumentoRepository extends JpaRepository<DocumentoPessoal, Long> {

}