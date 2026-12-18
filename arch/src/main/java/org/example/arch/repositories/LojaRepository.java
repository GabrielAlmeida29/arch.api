package org.example.arch.repositories;

import org.example.arch.entities.Loja;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LojaRepository extends JpaRepository<Loja, Long>{

    @Query(value = """
        SELECT * FROM tb_loja l
        WHERE (:id IS NULL OR l.id = :id)
          AND (:nome IS NULL OR LOWER(l.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
          AND (:cnpj IS NULL OR l.cnpj = :cnpj)
          AND (:email IS NULL OR LOWER(l.email) LIKE LOWER(CONCAT('%', :email, '%')))
          AND (:status IS NULL OR l.ativo = :status)
          AND (:enderecoId IS NULL OR l.endereco_id = :enderecoId)
        """,
            countQuery = """
        SELECT COUNT(*) FROM tb_loja l
        WHERE (:id IS NULL OR l.id = :id)
          AND (:nome IS NULL OR LOWER(l.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
          AND (:cnpj IS NULL OR l.cnpj = :cnpj)
          AND (:email IS NULL OR LOWER(l.email) LIKE LOWER(CONCAT('%', :email, '%')))
          AND (:status IS NULL OR l.ativo = :status)
          AND (:enderecoId IS NULL OR l.endereco_id = :enderecoId)
        """,
            nativeQuery = true)
    Page<Loja> buscar(@Param("id") Long id,
                      @Param("nome") String nome,
                      @Param("cnpj") String cnpj,
                      @Param("email") String email,
                      @Param("status") Boolean status,
                      @Param("enderecoId") Long enderecoId,
                      Pageable pageable);

}
