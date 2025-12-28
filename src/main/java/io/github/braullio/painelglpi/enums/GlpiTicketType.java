package io.github.braullio.painelglpi.enums;

import io.github.braullio.painelglpi.core.enums.EnumUtils;
import io.github.braullio.painelglpi.core.enums.EnumWithCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GlpiTicketType implements EnumWithCode, GlpiCriteriaValue {

    INCIDENTE(1, "1"),
    REQUISICAO(2, "2");

    private final int code;
    private final String value;

    public static GlpiTicketType of(int code) {
        return EnumUtils.fromCode(GlpiTicketType.class, code);
    }

    @Override
    public String value() {
        return value;
    }
}
