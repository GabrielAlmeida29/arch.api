package org.example.arch.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;

class LotePontosMappingTest {

    @Test
    void mapsLoteToMigrationTableAndContractForeignKey() throws NoSuchFieldException {
        assertEquals("tb_lote_pontos", LotePontos.class.getAnnotation(Table.class).name());

        OneToOne contratoRelation = LotePontos.class.getDeclaredField("contrato")
                .getAnnotation(OneToOne.class);
        JoinColumn contratoColumn = LotePontos.class.getDeclaredField("contrato")
                .getAnnotation(JoinColumn.class);

        assertFalse(contratoRelation.optional());
        assertEquals("contrato_id", contratoColumn.name());
        assertFalse(contratoColumn.nullable());
        assertTrue(contratoColumn.unique());

        OneToOne inverseRelation = Contrato.class.getDeclaredField("lotePontos")
                .getAnnotation(OneToOne.class);
        assertEquals("contrato", inverseRelation.mappedBy());

        assertEquals("pontos_totais", LotePontos.class.getDeclaredField("pontosTotais")
                .getAnnotation(Column.class).name());
        assertEquals("aprovado_em", LotePontos.class.getDeclaredField("aprovadoEm")
                .getAnnotation(Column.class).name());
        assertEquals("expira_em", LotePontos.class.getDeclaredField("expiraEm")
                .getAnnotation(Column.class).name());
    }
}
