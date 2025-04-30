package app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import app.model.Car;
import app.model.Chicken;

public class CarTest {
    @Test
    public void getY(){
        Car car = new Car(0, 0, 0);
        car.setY(65);
        assertEquals(car.getY(), 65);
        
    }

    @Test
    public void getX(){
        Car car = new Car(0, 0, 0);
        car.setX(0);
        assertEquals(car.getX(), 0);
        
    }

    @Test
    public void getXLeftside(){
        Car car = new Car(180, 0, 0);
        
        assertEquals(car.getX(), 540);
        
    }

    @Test
    public void TestUpdatePosition(){
        Car car = new Car(0, 10, 0);
        car.updatePosition();
        assertEquals(car.getX(), 10);
        
    }

    @Test
    public void TestCheckBorder(){
        Car car = new Car(0, 10, 0);
        car.setX(5);
        car.setY(50);
        assertEquals(car.checkBorder(40, 120), true);
        
    }
}
