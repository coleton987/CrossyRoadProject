package app.model;

import java.util.ArrayList;
import java.util.Random;

public class RoadRow extends Row {
    private int carDirection;
    private int carSpeed;
    private double newCarChance;
    private ArrayList<Car> cars = new ArrayList<>();

    Random random = new Random();

    public RoadRow(int y) {
        // makes cardirection either left or right
        carDirection = random.nextInt(2) * 180;
        // makes random speed will need to be configured
        carSpeed = random.nextInt(7) + 4;
        // Chance of a new car every couple seconds
        newCarChance = (Math.random() * (.7 - .3) + .3);

        this.y = y;
        this.height = 75;

        System.out.println(newCarChance);
        for (int i = 0; i < 9; i++) {
            this.image[i] = "/Images/Road.png";
        }
    }

    public double getNewCarChance() {
        return newCarChance;
    }

    public void setNewCarChance(double newCarChance) {
        this.newCarChance = newCarChance;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public void setCars(Car car) {
        this.cars.addFirst(car);
    }

    public void setCarsList(ArrayList<Car> car) {
        this.cars = car;
    }

    public int getCarDirection() {
        return carDirection;
    }

    public int getCarSpeed() {
        return carSpeed;
    }

    public void setCarDirection(int carDirection) {
        this.carDirection = carDirection;
    }

    public void setCarSpeed(int carSpeed) {
        this.carSpeed = carSpeed;
    }

}
