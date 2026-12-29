package io.ncbpfluffybear.flowerpower.multiblocks;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class BasinRecipeTest {
    @Test
    void eachFrameCanPayForOnlyOneIngredient() {
        String[] recipe = {"crystal", null, "potion", "star", null, "crystal"};
        assertTrue(BasinRecipe.matches(List.of("star", "potion", "crystal", "crystal"), recipe, String::equals));
        assertFalse(BasinRecipe.matches(List.of("star", "potion", "star", "crystal"), recipe, String::equals));
        assertFalse(BasinRecipe.matches(List.of("star", "potion", "crystal"), recipe, String::equals));
        assertFalse(BasinRecipe.matches(List.of("star", "potion", "crystal", "crystal", "star"), recipe, String::equals));
        assertFalse(BasinRecipe.matches(List.of(), new String[9], String::equals));
    }

    @Test
    void handlesDirectionalOverridesWithoutConsumingTheOnlyExactMatch() {
        String[] recipe = {"potion", "special"};
        for (var frames : List.of(List.of("special", "brewed"), List.of("brewed", "special"))) {
            assertTrue(BasinRecipe.matches(frames, recipe,
                    (actual, expected) -> "potion".equals(expected) || actual.equals(expected)));
            assertFalse(BasinRecipe.matches(frames, recipe, String::equals));
        }
    }
}
