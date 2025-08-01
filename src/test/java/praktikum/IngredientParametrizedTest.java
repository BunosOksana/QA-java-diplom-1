package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientParametrizedTest {
    private final IngredientType type;
    private final String name;
    private final float price;
    private Ingredient ingredient;

    public IngredientParametrizedTest(IngredientType type, String name, float price) {
        this.type = type;
        this.price = price;
        this.name = name;
    }

    @Parameterized.Parameters
    public static Object[][] data() {
        return new Object[][]{
                {IngredientType.SAUCE, "hot sauce", 100},
                {IngredientType.SAUCE, "sour cream", 200},
                {IngredientType.SAUCE, "chili sauce", 300},
                {IngredientType.FILLING, "cutlet", 100},
                {IngredientType.FILLING, "dinosaur", 200},
                {IngredientType.FILLING, "sausage", 300}
        };
    }

    @Before
    public void setUp() {
        ingredient = new Ingredient(type, name, price);
    }

    @Test
    public void testGetPrice() {
        assertEquals("Цена ингредиента не соответствует ожидаемому", price, ingredient.getPrice(), 0);
    }

    @Test
    public void testGetName() {
        assertEquals("Название ингредиента не соответствует ожидаемому", name, ingredient.getName());
    }

    @Test
    public void testGetType() {
        assertEquals("Тип ингредиента не соответствует ожидаемому", type, ingredient.getType());
    }
}
