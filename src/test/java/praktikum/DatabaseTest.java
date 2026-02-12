package praktikum;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseTest {

    @Test
    void availableBunsAndIngredientsReturnNonEmptyListsWithExpectedData() {
        Database db = new Database();

        List<Bun> buns = db.availableBuns();
        assertEquals(3, buns.size());
        assertEquals("black bun", buns.get(0).getName());
        assertEquals(100.0f, buns.get(0).getPrice(), 0.0001f);

        List<Ingredient> ingredients = db.availableIngredients();
        assertEquals(6, ingredients.size());
        assertEquals(IngredientType.SAUCE, ingredients.get(0).getType());
        assertEquals("hot sauce", ingredients.get(0).getName());
    }
}
