package br.com.weg.pessoadocumento.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.weg.pessoadocumento.domain.entity.Documento;

@Repository
public interface DocumentoRepository extends JpaRepository <Documento, Long>{
    
}
