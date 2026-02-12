package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BurgerTest {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient sauce;

    @Mock
    private Ingredient filling;

    private Burger burger;

    @BeforeEach
    void init() {

        burger = new Burger();
        burger.setBuns(bun);
    }

    @Test
    void setBunsSetsBunField() {

        assertSame(bun, burger.bun);
    }

    @Test
    void addIngredientAddsItemsToIngredientsList() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(2, burger.ingredients.size());
        assertSame(sauce, burger.ingredients.get(0));
        assertSame(filling, burger.ingredients.get(1));
    }

    @Test
    void removeIngredientRemovesItemByIndex() {

        burger.addIngredient(sauce);
        burger.addIngredient(filling);


        burger.removeIngredient(0);


        assertEquals(1, burger.ingredients.size());
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    void moveIngredientMovesItemToNewIndex() {

        burger.addIngredient(sauce);
        burger.addIngredient(filling); // [sauce, filling]


        burger.moveIngredient(0, 1);


        assertSame(filling, burger.ingredients.get(0));
        assertSame(sauce, burger.ingredients.get(1));
    }

    @Test
    void getPriceReturnsDoubleBunPricePlusIngredientsSum() {
        when(bun.getPrice()).thenReturn(100.0f);
        when(sauce.getPrice()).thenReturn(10.0f);
        when(filling.getPrice()).thenReturn(20.0f);

        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(230.0f, burger.getPrice(), 0.0001f);
    }

    @Test
    void getReceiptContainsBunIngredientsAndPrice() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100.0f);

        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(10.0f);

        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(20.0f);

        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== black bun ====)"));
        assertTrue(receipt.contains("= sauce hot sauce ="));
        assertTrue(receipt.contains("= filling cutlet ="));
        assertTrue(receipt.matches("(?s).*Price: 230[\\.,]0{6}.*"));
    }
}