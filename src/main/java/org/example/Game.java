package org.example;

import java.util.Random;

public class Game {

    public static void main(String[] args) {
        Screen screen = new Screen(20, 40);
        Snake snake = new Snake();

        Random random = new Random();
        Food food = new Food(screen);


    }
}
