package app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import app.model.Chicken;

public class ChickenTest {
    
    @Test
    public void getXCords(){
        Chicken ch = new Chicken();
        assertEquals(ch.getXCords(), 5);
        
    }
}
