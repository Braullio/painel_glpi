package io.github.braullio.painelglpi.enums;

import io.github.braullio.painelglpi.core.enums.EnumUtils;
import io.github.braullio.painelglpi.core.enums.EnumWithCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GlpiTicketStatus implements EnumWithCode, GlpiCriteriaValue {

    NEW(1, "1"),
    ASSIGNED(2, "2"),
    PLANNED(3, "3"),
    WAITING(4, "4"),
    SOLVED(5, "5"),
    CLOSED(6, "6"),

    // exemplo útil
    OPEN(99, "1,2,3,4");

    private final int code;
    private final String value;

    public static GlpiTicketStatus of(int code) {
        return EnumUtils.fromCode(GlpiTicketStatus.class, code);
    }

    @Override
    public String value() {
        return value;
    }
}
