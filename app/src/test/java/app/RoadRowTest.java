package app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import app.model.Car;
import app.model.GrassRow;
import app.model.RoadRow;

public class RoadRowTest {
    @Test
    public void getCars(){
        RoadRow rr = new RoadRow(6);
        rr.setCars(new Car(0, 0, 0));
        assertEquals(rr.getCars().size(), 1);
    }

    @Test
    public void getNewCarChance(){
        RoadRow rr = new RoadRow(6);
        rr.setNewCarChance(5);
        assertEquals(rr.getNewCarChance(), 5);
    }

    @Test
    public void getCarsDirection(){
        RoadRow rr = new RoadRow(6);
        rr.setCarDirection(45);
        assertEquals(rr.getCarDirection(), 45);
        
    }

    @Test
    public void getCarsSpeed(){
        RoadRow rr = new RoadRow(6);
        rr.setCarSpeed(34);
        assertEquals(rr.getCarSpeed(), 34);
    }
}
