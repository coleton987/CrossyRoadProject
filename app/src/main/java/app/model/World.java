package app.model;

import java.util.ArrayList;

public class World {

    
    private static World instance;

    private World() {
        // Private constructor to enforce singleton
        boolean start = false;

        // make 9 grass rows with the first one's height set to 0
        for (int i = 0; i < 9; i++) {
            if (i == 5) {
                start = true;
            }
            addNewGameRow(i, start);
        }
        gameRow.get(0).setHeight(0);
        gameRow.get(0).setY(20);
    }



    public static World getInstance() {
        if (instance == null) {
            instance = new World();
        }
        return instance;
    }

    // New method to replace the current instance
    public static void setInstance(World newInstance) {
        instance = newInstance;
    }

    
    ArrayList<Row> gameRow = new ArrayList<>();

    
    private Update view;

    
    Chicken chickenJockey = new Chicken();

    // SCORE FEATURE
    // __________________________
    
    private int score = 0;

    public int getScore() {
        return score;
    }

    public void incrementScore() {
        score++;
    }
    // __________________________

    public void reset() {
        instance = new World();
    }

    public void moveChicken(String move) {
        if (move == null) {
        } else if (move.equals("left")) {
            chickenJockey.setX(chickenJockey.getX() - 14.8);
        } else if (move.equals("right")) {
            chickenJockey.setX(chickenJockey.getX() + 14.8);
        } else if (move.equals("mapUp")) {
            MapUp();
        } else if (move.equals("chickenUp")) {
            chickenJockey.setY(chickenJockey.getY() - 14.8);
        } else if (move.equals("down")) {
            chickenJockey.setY(chickenJockey.getY() + 14.8);
        }
        
        view.update();
    }

    public boolean isbush(int x, int y) {
        System.out.println(y + " " + x + " x:" + chickenJockey.getX());
        System.out.println(gameRow.get(y).getImage()[x]);
        if (gameRow.get(y).getImage()[x] == "/Images/bush.png") {
            return true;
        }
        return false;
    }

    private void MapUp() {
        // for map up it moves each square down so it looks like the chiken is going up
        // but it is not
        // the first square instead of moveing gets bigger slowly
        // the last square matches that in getting smaller till it reaches zero
        gameRow.get(0).setHeight(gameRow.get(0).getHeight() + 15);
        gameRow.get(0).setY(4);
        gameRow.get(8).setHeight(gameRow.get(8).getHeight() - 15);

        for (Row row : gameRow) {
            row.setY(row.getY() + 14.8);
            if (row instanceof RoadRow) {
                RoadRow roadRow = (RoadRow) row;
                for (Car car : roadRow.getCars()) {
                    car.setY(car.getY() + 14.8);
                }
            }
        }
        // when the last square's height is 0 then it removes the row and makes a new
        // one at the top
        if (gameRow.get(8).getHeight() == 0) {
            gameRow.remove(8);
            addNewGameRow(0, false);
            gameRow.get(0).setHeight(0);
        }
    }

    public void moveObjects() {

        for (Row row : gameRow) {
            if (row instanceof RoadRow && row != gameRow.get(0)) {

                RoadRow roadRow = (RoadRow) row;
                double firstCarX = 250;
                boolean newCarBoolean = true;
                if (roadRow.getCars().size() > 0 ){
                    firstCarX = roadRow.getCars().get(0).getX();
                    if ((roadRow.getCarDirection() == 0 & firstCarX < 170) || (roadRow.getCarDirection() == 180 & firstCarX > 400)){
                        newCarBoolean = false;
                    }
                }
                
                if (Math.random() < .05  & newCarBoolean) {
                    
                    
                    roadRow.setCars(new Car(roadRow.getCarDirection(), roadRow.getCarSpeed(), (int) roadRow.getY()));
                    view.update();
                }
                
                for (Car car : roadRow.getCars()) {
                    car.updatePosition();
                        
                            if (car.checkBorder(chickenJockey.getX()+10, chickenJockey.getY()+15) 
                                || car.checkBorder(chickenJockey.getX()+70, chickenJockey.getY()+65) 
                                || car.checkBorder(chickenJockey.getX()+70, chickenJockey.getY()+15) 
                                || car.checkBorder(chickenJockey.getX()+10, chickenJockey.getY()+65)
                                || car.checkBorder(chickenJockey.getX()+40, chickenJockey.getY()+40)){
                                chickenJockey.setImg("/Images/Dead-Chicken.png");
                            }
                            
                        
                    
                }
                int i = 0;
                while (i < roadRow.getCars().size()){
                    if (roadRow.getCars().get(i).getX() < 0  || roadRow.getCars().get(i).getX() > 540){
                        roadRow.getCars().remove(roadRow.getCars().get(i));   
                    } else{
                        i++;
                    }
                }
            }
        }
        view.update();
    }

    public void addNewGameRow(int height, boolean start) {
        Row row;
        double randnum;
        double middleNum = .05;
        if (start) {
            randnum = 1;
            middleNum = 0;
        } else {
            randnum = Math.random();
        }

        if (randnum < .6) {

            row = new RoadRow((height - 1) * 74 + 20);
        } else {
            GrassRow grassRow = new GrassRow((height - 1) * 74 + 20);

            grassRow.setMiddleBushProbability(middleNum);
            row = grassRow;
        }
        if (height == 0) {
            gameRow.addFirst(row);
        } else {
            gameRow.add(row);
        }

    }

    public void setView(Update view) {
        this.view = view;
    }

    public Chicken getChickenJockey() {
        return chickenJockey;
    }

    public void setChickenJockey(Chicken chickenJockey) {
        this.chickenJockey = chickenJockey;
    }

    public ArrayList<Row> getGameRow() {
        return gameRow;
    }
}
