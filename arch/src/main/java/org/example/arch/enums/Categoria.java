package org.example.arch.enums;

import java.math.BigDecimal;

public enum Categoria {

    CLASSIC(BigDecimal.valueOf(1.0)),
    PREMIUM(BigDecimal.valueOf(1.1)),
    EXCLUSIVE(BigDecimal.valueOf(1.2));

    Categoria(BigDecimal value) {
    }

}
