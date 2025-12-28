package io.github.braullio.painelglpi.core.enums;

import java.util.Arrays;

public final class EnumUtils {

    private EnumUtils() {
    }

    public static <E extends Enum<E> & EnumWithCode> E fromCode(Class<E> enumClass, int code) {
        return Arrays.stream(enumClass.getEnumConstants())
                .filter(e -> e.getCode() == code)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Código inválido para " + enumClass.getSimpleName() + ": " + code));
    }
}
