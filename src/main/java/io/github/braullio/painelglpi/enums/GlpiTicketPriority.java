package io.github.braullio.painelglpi.enums;

import io.github.braullio.painelglpi.core.enums.EnumUtils;
import io.github.braullio.painelglpi.core.enums.EnumWithCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GlpiTicketPriority implements EnumWithCode, GlpiCriteriaValue {

    VERY_LOW(1, "1"),
    LOW(2, "2"),
    MEDIUM(3, "3"),
    HIGH(4, "4"),
    VERY_HIGH(5, "5");

    private final int code;
    private final String value;

    public static GlpiTicketPriority of(int code) {
        return EnumUtils.fromCode(GlpiTicketPriority.class, code);
    }

    @Override
    public String value() {
        return value;
    }
}
