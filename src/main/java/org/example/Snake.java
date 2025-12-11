package org.example;

import java.util.ArrayList;
import java.util.List;

public class Snake {
    private String snakeDirection;
    private int[] snakeHead;
    private List<int[]> snakePosition;

    public Snake() {
        this.snakeDirection = "L";
        snakePosition = new ArrayList<>();
        snakePosition.add(new int[]{10, 10});
        snakePosition.add(new int[]{10, 9});
        snakePosition.add(new int[]{10, 8});
    }

    public int[] movement(int[] height, String direction){
        int[] position = new int[]{height[0], height[1]};
        if (direction.equals("L")) position[1]--;
        else if (direction.equals("R")) position[1]++;
        else if (direction.equals("U")) position[0]--;
        else if (direction.equals("D")) position[0]++;
        return position;
    }


}
