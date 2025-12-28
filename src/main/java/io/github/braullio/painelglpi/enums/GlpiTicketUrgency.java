package io.github.braullio.painelglpi.enums;

import io.github.braullio.painelglpi.core.enums.EnumUtils;
import io.github.braullio.painelglpi.core.enums.EnumWithCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GlpiTicketUrgency implements EnumWithCode, GlpiCriteriaValue {

    MUITO_BAIXA(1, "1"),
    BAIXA(2, "2"),
    MEDIA(3, "3"),
    ALTA(4, "4"),
    MUITO_ALTA(5, "5");

    private final int code;
    private final String value;

    public static GlpiTicketUrgency of(int code) {
        return EnumUtils.fromCode(GlpiTicketUrgency.class, code);
    }

    @Override
    public String value() {
        return value;
    }
}
