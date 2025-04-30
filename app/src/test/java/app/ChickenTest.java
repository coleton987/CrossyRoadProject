package app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import app.model.Chicken;

public class ChickenTest {
    
    @Test
    public void getXCords(){
        Chicken ch = new Chicken();
        assertEquals(ch.getXCords(), 4);
        
    }

    @Test
    public void TestgetImg(){
        Chicken ch = new Chicken();
        ch.setImg("woo");
        assertEquals(ch.getImg(), "woo");
        
    }

    @Test
    public void getYCords(){
        Chicken ch = new Chicken();
        assertEquals(ch.getYCords(), 6);
        
    }

    @Test
    public void getY(){
        Chicken ch = new Chicken();
        ch.setY(65);
        assertEquals(ch.getY(), 65);
        
    }

    @Test
    public void getX(){
        Chicken ch = new Chicken();
        ch.setX(65);
        assertEquals(ch.getX(), 65);
        
    }
}
