package praktikum;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTest {

    static Stream<Object[]> data() {
        return Stream.of(
                new Object[]{IngredientType.SAUCE, "hot sauce", 100.0f},
                new Object[]{IngredientType.FILLING, "cutlet", 200.5f}
        );
    }

    @ParameterizedTest
    @MethodSource("data")
    void gettersReturnConstructorValues(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertEquals(type, ingredient.getType());
        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice(), 0.0001f);
    }
}