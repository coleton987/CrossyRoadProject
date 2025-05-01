package app;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import app.model.*;

import java.util.ArrayList;

public class WorldTest {
    private World world;
    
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
        world.reset();
        
        fakeView = new FakeUpdate();
        world.setView(fakeView);
    }

    // World setup
    @Test
    public void worldInitial() {
        world = World.getInstance(); 
        world.setGameRow(world.getGameRow());
        assertEquals(9, world.getGameRow().size());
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
        world.getChickenJockey().setX(50);
        world.moveChicken("left");
        assertEquals(35.2, world.getChickenJockey().getX(), 0.1);
        assertTrue(fakeView.wasUpdated);
    }

    @Test
    public void testChickenMoveRight() {
        world.getChickenJockey().setX(50);
        world.moveChicken("right");
        assertEquals(64.8, world.getChickenJockey().getX(), 0.1);
    }

    @Test
    public void testChickenMoveUp() {
        world.getChickenJockey().setY(100);
        world.moveChicken("chickenUp");
        assertEquals(85.2, world.getChickenJockey().getY(), 0.1);
    }

    @Test
    public void testChickenMoveDown() {
        world.getChickenJockey().setY(100);
        world.moveChicken("down");
        assertEquals(114.8, world.getChickenJockey().getY(), 0.1);
    }

    @Test
    public void chickenNull() {
        world.getChickenJockey().setX(70);
        world.moveChicken(null);
        assertEquals(70, world.getChickenJockey().getX(), 0.1);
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
    @Test
    public void mapShift() {
        
        double y = world.getGameRow().get(3).getY() + 14.8;

        world.moveChicken("mapUp");
        assertEquals(y, world.getGameRow().get(3).getY() );
    
    }

    @Test
    public void mapShiftCar() {
        for (Row row : world.getGameRow()) {
            if (row instanceof RoadRow){
                RoadRow roadRow = (RoadRow)row;
                roadRow.setCars(new Car(0,0,0));
                double y = roadRow.getCars().get(0).getY() + 14.8;
                world.moveChicken("mapUp");
                assertEquals(y, roadRow.getCars().get(0).getY());
                break;
            }
            
        }
        
    
    }

    @Test
    public void leaderboardStore() {
        world.getChickenJockey().setX(50);
        world.getChickenJockey().setY(50);
        RoadRow roadRow = new RoadRow(0);
        Car car = new Car(0, 0, 20);
        car.setX(10);
        roadRow.setCars(car);
        world.setCheatMode(false);
        world.checkChickenDead(roadRow);
        assertEquals(world.getChickenJockey().getImg(), "/Images/Dead-Chicken.png");
    }

    
    @Test
    public void carPosition() {
        world.setCheatMode(false);
        world.getCheatMode();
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

    @Test
    public void TestRemoveOldRow() {
        World w = World.getInstance();
        w.setView(fakeView);
        Row row = w.getGameRow().get(8);
        w.moveChicken("mapUp");
        w.moveChicken("mapUp");
        w.moveChicken("mapUp");
        w.moveChicken("mapUp");
        w.moveChicken("mapUp");
        assertNotEquals(row.getImage(), w.getGameRow().get(8).getImage());
    }

    @Test
    public void TestLoadSave() {
        world.save();
        var img = world.getGameRow().get(4).getImage()[4];
        world.reset();
        world.load();
        assertEquals(world.getGameRow().get(4).getImage()[4], img);
    }
}
