package org.example;

import java.util.Random;

public class Food {
    private int[] foodPosition;

    public Food(Screen screen) {
        Random random = new Random();
        this.foodPosition = new int[]{random.nextInt(screen.getScreenHeight() - 2) + 1, random.nextInt(screen.getScreenWidth() - 2) + 1};
    }

}
