package app.model;

import java.util.Random;

public class RoadRow extends Row{
    int carDirection;
    int carSpeed;
    int newCarChance;
    Random random = new Random();

    public RoadRow(){
        // makes cardirection either left or right
        carDirection = random.nextInt(2) * 180;
        // makes random speed will need to be configured
        carSpeed = random.nextInt(10) + 1;
        // Chance of a new car every couple seconds
        newCarChance = (int)(Math.random() * (.7 - .3 + 1) + .3);
        System.out.println(newCarChance);
        for (int i=0; i< 9; i++) {
            this.image[i] = "/Images/Grass.jpg";
        }
    }
}
