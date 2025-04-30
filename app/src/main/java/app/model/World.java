package app.model;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;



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

    

    
    ArrayList<Row> gameRow = new ArrayList<>();

    
    private Update view;
    private Boolean cheatMode;

    
    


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
                checkChickenDead(roadRow);
                makeNewCars(roadRow);
                
                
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



    private void checkChickenDead(RoadRow roadRow) {
        for (Car car : roadRow.getCars()) {
            car.updatePosition();
                if (!cheatMode){
                    if (car.checkBorder(chickenJockey.getX()+10, chickenJockey.getY()+15) 
                        || car.checkBorder(chickenJockey.getX()+70, chickenJockey.getY()+65) 
                        || car.checkBorder(chickenJockey.getX()+70, chickenJockey.getY()+15) 
                        || car.checkBorder(chickenJockey.getX()+10, chickenJockey.getY()+65)
                        || car.checkBorder(chickenJockey.getX()+40, chickenJockey.getY()+40)){
                        chickenJockey.setImg("/Images/Dead-Chicken.png");
                        ArrayList<Integer> leaderboardList = new ArrayList<>();
                        try (var reader = new DataInputStream(new FileInputStream("Leaderboard.dat"))) {
                            
                            leaderboardList.add(reader.readInt());
                            leaderboardList.add(reader.readInt());
                            leaderboardList.add(reader.readInt());
                            leaderboardList.add(reader.readInt());
                            leaderboardList.add(reader.readInt());
                            } catch (FileNotFoundException e) {
                                System.out.println("There was no data file found.");
                            } catch (Exception  e){
                                System.out.println(e);
                            }
                        try (DataOutputStream writer = new DataOutputStream(new FileOutputStream("Leaderboard.dat"))) {
                            leaderboardList.add(score);
                            Collections.sort(leaderboardList, Collections.reverseOrder());
                            leaderboardList.remove(5);
                            for (int scores : leaderboardList) {
                                writer.writeInt(scores);
                            }
                        } catch (Exception e) {
                            // TODO: handle exception
                        }
                    }
                }
                    
                
            
        }
    }



    private void makeNewCars(RoadRow roadRow) {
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
    // This method is longer than 30 but there is no easy to read way to break this up
    public void save(){
        try (DataOutputStream writer = new DataOutputStream(new FileOutputStream("output.dat"))) {
            writer.writeDouble(chickenJockey.getX());
            writer.writeDouble(chickenJockey.getY());
            writer.writeUTF(chickenJockey.getImg());
            writer.writeInt(gameRow.size());
            for (Row row: gameRow){
                if (row instanceof GrassRow){
                    writer.writeUTF("grass");
                }else{
                    writer.writeUTF("road");
                }
                writer.writeDouble(row.getY());
                writer.writeDouble(row.getHeight());
                for (String img: row.getImage()){
                writer.writeUTF(img);
                }
                if (row instanceof RoadRow){
                    RoadRow roadRow = (RoadRow)row;
                    writer.writeInt(roadRow.getCarDirection());
                    writer.writeInt(roadRow.getCarSpeed());
                    writer.writeDouble(roadRow.getNewCarChance());
                    writer.writeInt(roadRow.getCars().size());
                    for (Car car: roadRow.getCars()){
                        writer.writeInt(roadRow.getCarDirection());
                        writer.writeInt(roadRow.getCarSpeed());
                        writer.writeDouble(car.getY() +35);
                        writer.writeDouble(car.getX());
                    }
                }
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }

    // Same with this one as Save Method Long but it is needed
    public void load(){
        try (var reader = new DataInputStream(new FileInputStream("output.dat"))) {
            chickenJockey.setX(reader.readDouble());
            chickenJockey.setY(reader.readDouble());
            chickenJockey.setImg(reader.readUTF());
            int numsize = reader.readInt();
            for (int i = 0; i < numsize; i++){
                if (reader.readUTF().equals("grass")){
                    
                    GrassRow grassRow = new GrassRow(i);
                    grassRow.setY(reader.readDouble());
                    grassRow.setHeight(reader.readDouble());
                    String[] images = new String[9];
                    for (int j = 0; j < 9; j++){
                        images[j] = reader.readUTF();
                    }
                    grassRow.setImage(images);
                    gameRow.remove(i);
                    gameRow.add(i, grassRow);
                }else {
                    RoadRow roadRow = new RoadRow(i);
                    roadRow.setY(reader.readDouble());
                    roadRow.setHeight(reader.readDouble());
                    String[] images = new String[9];
                    for (int j = 0; j < 9; j++){
                        images[j] = reader.readUTF();
                    }
                    roadRow.setImage(images);
                    roadRow.setCarDirection(reader.readInt());
                    roadRow.setCarSpeed(reader.readInt());
                    roadRow.setNewCarChance(reader.readDouble());
                    ArrayList<Car> cars = new ArrayList<>();
                    int numCars =  reader.readInt();
                    for (int s = 0; s < numCars; s++){
                        Car car = new Car(reader.readInt(), reader.readInt(), reader.readDouble());
                        car.setX(reader.readDouble());
                        cars.addLast(car);
                    }
                    roadRow.setCarsList(cars);
                    gameRow.remove(i);
                    gameRow.add(i, roadRow);
                }
            }
            } catch (FileNotFoundException e) {
                System.out.println("There was no data file found.");
            } catch (Exception  e){
                System.out.println(e);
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

    public void setGameRow(ArrayList<Row> row) {
        gameRow = row;
    }

    public Boolean getCheatMode() {
        return cheatMode;
    }

    public void setCheatMode(Boolean cheatMode) {
        this.cheatMode = cheatMode;
    }
}
