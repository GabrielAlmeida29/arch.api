package org.example.arch.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_gerente")
public class Gerente extends Usuario {

    @ManyToMany
    @JoinTable(name = "tb_gerente_loja")
    private List<Loja> lojas;

    @OneToMany(mappedBy = "gerente")
    private List<Contrato> contratos;
}
