package org.example.arch.repositories;

import org.example.arch.entities.Ponto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PontoRepository extends JpaRepository<Ponto, Long>, JpaSpecificationExecutor<Ponto> {}
