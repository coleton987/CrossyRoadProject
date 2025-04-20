package app;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import app.model.*;

import java.util.ArrayList;

public class WorldTest {
    private World world;
    private Chicken chicken;
    private FakeUpdate fakeView;

    private static class FakeUpdate implements Update {
        public boolean wasUpdated = false;

        @Override
        public void update() {
            wasUpdated = true;
        }
    }

    @BeforeEach
    public void setup() {
        world = World.getInstance();
        world.getGameRow().clear(); 
        world.setChickenJockey(new Chicken());
        chicken = world.getChickenJockey();
        fakeView = new FakeUpdate();
        world.setView(fakeView);
    }

    // World setup
    @Test
    public void worldInitial() {
        world = World.getInstance(); 
        assertEquals(0, world.getGameRow().size());
    }

    // Score feature
    @Test
    public void score() {
        assertEquals(0, world.getScore());
    }

    @Test
    public void testIncrementScore() {
        world.incrementScore();
        assertEquals(1, world.getScore());
    }

    // Chicken movement
    @Test
    public void testChickenMoveLeft() {
        chicken.setX(50);
        world.moveChicken("left");
        assertEquals(35.2, chicken.getX(), 0.1);
        assertTrue(fakeView.wasUpdated);
    }

    @Test
    public void testChickenMoveRight() {
        chicken.setX(50);
        world.moveChicken("right");
        assertEquals(64.8, chicken.getX(), 0.1);
    }

    @Test
    public void testChickenMoveUp() {
        chicken.setY(100);
        world.moveChicken("chickenUp");
        assertEquals(85.2, chicken.getY(), 0.1);
    }

    @Test
    public void testChickenMoveDown() {
        chicken.setY(100);
        world.moveChicken("down");
        assertEquals(114.8, chicken.getY(), 0.1);
    }

    @Test
    public void chickenNull() {
        chicken.setX(70);
        world.moveChicken(null);
        assertEquals(70, chicken.getX(), 0.1);
    }

    // Bush detection
    @Test
    public void bushTrue() {
        GrassRow row = new GrassRow(0);
        row.setImage(new String[]{"", "/Images/bush.png", ""});
        world.getGameRow().clear();
        world.getGameRow().add(row);

        assertTrue(world.isbush(1, 0));
    }

    @Test
    public void bushFalse() {
        GrassRow row = new GrassRow(0);
        row.setImage(new String[]{"", "", ""});
        world.getGameRow().clear();
        world.getGameRow().add(row);

        assertFalse(world.isbush(1, 0));
    }

    // MapUp behavior
    // @Test
    // public void mapShift() {
    //     GrassRow row1 = new GrassRow(20);
    //     GrassRow row2 = new GrassRow(94);
    //     GrassRow row3 = new GrassRow(168);
    //     row3.setHeight(15); 
    //     ArrayList<Row> rows = new ArrayList<>();
    //     rows.add(row1);
    //     rows.add(row2);
    //     rows.add(row3);

    //     world.getGameRow().clear();
    //     world.getGameRow().addAll(rows);

    //     world.moveChicken("mapUp");

    //     assertEquals(4, world.getGameRow().get(0).getY());
    //     assertEquals(15, world.getGameRow().get(0).getHeight());
    // }

    // @Test
    // public void mapRemoveBotton() {
    //     GrassRow top = new GrassRow(20);
    //     GrassRow bottom = new GrassRow(168);
    //     bottom.setHeight(0); 
    //     world.getGameRow().clear();
    //     world.getGameRow().add(top);
    //     world.getGameRow().add(bottom);

    //     int sizeBefore = world.getGameRow().size();
    //     world.moveChicken("mapUp");

        
    //     assertEquals(sizeBefore, world.getGameRow().size());
    // }

    
    @Test
    public void carPosition() {
        RoadRow road = new RoadRow(100);
        Car car = new Car(1, 5, 100);
        road.getCars().add(car);
        world.getGameRow().clear();
        world.getGameRow().add(new GrassRow(0)); 
        world.getGameRow().add(road);

        double before = car.getX();
        world.moveObjects();

        assertNotEquals(before, car.getX());
        assertTrue(fakeView.wasUpdated);
    }

    // addNewGameRow
    @Test
    public void gameRows() {
        world.getGameRow().clear();

        world.addNewGameRow(0, true);
        assertEquals(1, world.getGameRow().size());

        world.addNewGameRow(1, true); 
        assertEquals(2, world.getGameRow().size());
    }

    // Getter and Setters
    @Test
    public void getChicken() {
        Chicken newChicken = new Chicken();
        world.setChickenJockey(newChicken);
        assertSame(newChicken, world.getChickenJockey());
    }

    @Test
    public void updatesView() {
        Update anotherFake = new FakeUpdate();
        world.setView(anotherFake);
        world.moveChicken("left"); 
        assertTrue(((FakeUpdate) anotherFake).wasUpdated);
    }

    @Test
    public void rowReturns() {
        assertNotNull(world.getGameRow());
        assertTrue(world.getGameRow() instanceof ArrayList);
    }
}
