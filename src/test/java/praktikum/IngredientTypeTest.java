package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTypeTest {

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    void valueOfReturnsSameEnum(IngredientType type) {
        assertEquals(type, IngredientType.valueOf(type.name()));
    }
}
