package app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import app.model.Car;
import app.model.GrassRow;

public class GrassRowTest {
    @Test
    public void getY(){
        GrassRow gr = new GrassRow(6);
        gr.setY(50);
        assertEquals(gr.getY(), 50);
    }
     
    @Test
    public void getHeight(){
        GrassRow gr = new GrassRow(6);
        gr.setHeight(50);
        assertEquals(gr.getHeight(), 50);
    }

    @Test
    public void getImage(){
        GrassRow gr = new GrassRow(6);
        gr.setImage(new String[4]);
        assertEquals(gr.getImage().length, 4);
    }
}
