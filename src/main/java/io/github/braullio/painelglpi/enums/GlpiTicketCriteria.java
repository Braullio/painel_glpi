package io.github.braullio.painelglpi.enums;

import io.github.braullio.painelglpi.core.enums.EnumUtils;
import io.github.braullio.painelglpi.core.enums.EnumWithCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum GlpiTicketCriteria implements EnumWithCode, GlpiCriteriaValue {

    STATUS(12, "12"),
    PRIORITY(3, "3"),
    URGENCY(10, "10"),
    IMPACT(11, "11"),
    TYPE(14, "14");

    private final int code;
    private final String value;

    public static GlpiTicketCriteria of(int code) {
        return EnumUtils.fromCode(GlpiTicketCriteria.class, code);
    }

    @Override
    public String value() {
        return value;
    }
}
