package com.github.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.junit.jupiter.api.Assumptions.assumingThat;

public class AssumptionsTeste {

    @Test
    void validarAlgoSomenteNoUsuarioWillyan() {
        assumeTrue("root".equals(System.getProperty("user.name")));
        Assertions.assertEquals(10, 5 + 5);
    }

    @Test
    void validarAlgoEmDiferentesUsuarios() {
        assumingThat("root".equals(System.getProperty("user.name")),
                () -> Assertions.assertEquals(10, 5 + 5));

        assumingThat("willyan".equals(System.getProperty("user.name")),
                () -> Assertions.assertEquals(10, 5 + 5));
    }
}
