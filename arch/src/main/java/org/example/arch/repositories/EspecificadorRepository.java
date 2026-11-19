package org.example.arch.repositories;

import org.example.arch.entities.Especificador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecificadorRepository extends JpaRepository<Especificador, Long> {

}
