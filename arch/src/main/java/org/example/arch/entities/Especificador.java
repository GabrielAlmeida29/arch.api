package org.example.arch.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.arch.enums.Categoria;
import org.example.arch.enums.TipoDocumento;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="tb_especificador")
public class Especificador extends Usuario {

    @Enumerated(value = EnumType.STRING)
    private TipoDocumento tipoDocumento;

    @Column
    private String telefone;

    @Column
    private LocalDate dataDeNascimento;

    @OneToOne
    private Endereco endereco;

    @Column
    private String escritorio;

    @Enumerated(value = EnumType.STRING)
    private Categoria categoria;

    @OneToMany(mappedBy = "especificador")
    private List<Contrato> contratos;

    @OneToMany(mappedBy = "especificador")
    private List<Ponto> saldo;

}
