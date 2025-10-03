package br.com.empresa.rh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.empresa.rh.entity.AvaliacaoDesempenho;

@Repository
public interface AvaliacaoRepository extends JpaRepository<AvaliacaoDesempenho, Long> {

}