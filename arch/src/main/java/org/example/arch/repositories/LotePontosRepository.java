package org.example.arch.repositories;

import org.example.arch.entities.LotePontos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LotePontosRepository extends JpaRepository<LotePontos, Long> {}
