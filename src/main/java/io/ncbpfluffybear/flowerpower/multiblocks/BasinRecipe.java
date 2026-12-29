package io.ncbpfluffybear.flowerpower.multiblocks;

import java.util.List;
import java.util.function.BiPredicate;

final class BasinRecipe {
    private BasinRecipe() {}

    // Frame order is arbitrary. Each occupied frame must pay for exactly one input.
    static <T> boolean matches(List<T> frames, T[] recipe, BiPredicate<T, T> accepts) {
        if (frames.isEmpty() || frames.size() > 4) {
            return false;
        }
        int required = 0;
        for (T ingredient : recipe) {
            if (ingredient != null) {
                required++;
            }
        }
        return required == frames.size() && assign(frames, recipe, accepts, 0, 0);
    }

    // At most 4! assignments, including overlapping vanilla and custom ingredient matches.
    private static <T> boolean assign(List<T> frames, T[] recipe, BiPredicate<T, T> accepts, int slot, int used) {
        while (slot < recipe.length && recipe[slot] == null) {
            slot++;
        }
        if (slot == recipe.length) {
            return true;
        }
        for (int i = 0; i < frames.size(); i++) {
            int bit = 1 << i;
            if ((used & bit) == 0 && accepts.test(frames.get(i), recipe[slot])
                    && assign(frames, recipe, accepts, slot + 1, used | bit)) {
                return true;
            }
        }
        return false;
    }
}
