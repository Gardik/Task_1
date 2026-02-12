package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    @Test
    void constructorAndGettersReturnProvidedValues() {
        Bun bun = new Bun("black bun", 100.0f);

        assertEquals("black bun", bun.getName());
        assertEquals(100.0f, bun.getPrice(), 0.0001f);
    }
}