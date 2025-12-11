package org.example;

import java.io.IOException;

import static org.example.Direction.*;

public class Navigation {
    private char character;

    public Navigation() throws IOException {
        this.character = (char) System.in.read();
    }

    private Direction navigate() throws IOException {
        Direction direction = RIGHT;
        if (this.character == 'a' && !direction.equals(RIGHT)) direction = LEFT;
        else if (this.character == 'd' && !direction.equals(LEFT)) direction = RIGHT;
        else if (this.character == 'w' && !direction.equals(DOWN)) direction = UP;
        else if (this.character == 's' && !direction.equals(UP)) direction = DOWN;
        return direction;

    }
}
