package io.github.braullio.painelglpi.enums;

import io.github.braullio.painelglpi.core.enums.EnumUtils;
import io.github.braullio.painelglpi.core.enums.EnumWithCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GlpiTicketImpact implements EnumWithCode, GlpiCriteriaValue {

    MUITO_BAIXO(1, "1"),
    BAIXO(2, "2"),
    MEDIO(3, "3"),
    ALTO(4, "4"),
    MUITO_ALTO(5, "5");

    private final int code;      // domínio
    private final String value;  // GLPI

    public static GlpiTicketImpact of(int code) {
        return EnumUtils.fromCode(GlpiTicketImpact.class, code);
    }

    @Override
    public String value() {
        return value;
    }
}