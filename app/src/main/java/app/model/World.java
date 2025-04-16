package app.model;

import java.util.ArrayList;

import javafx.scene.input.KeyEvent;

public class World {
    private static World instance = new World();
    ArrayList<Row> gameRow = new ArrayList<>();
    private Update view;
    Chicken chickenJockey = new Chicken();

   

    

    private World(){

        // make 9 grass rows with the first one's height set to 0
        for (int i = 0; i < 9; i++) {
            gameRow.add(new GrassRow((i-1) * 74 + 20));
        }
        gameRow.get(0).setHeight(0);
        gameRow.get(0).setY(20);
    }

    public static World getInstance(){
        return instance;
    }

    public void moveChicken(KeyEvent e, String move){
        
        if (move == null){

        }else if (move.equals("left") ){

            chickenJockey.setX(chickenJockey.getX() - 14.8);
        }else if (move.equals("right") ){
            chickenJockey.setX(chickenJockey.getX() + 14.8);
        }else if (move.equals("mapUp")){
            MapUp();
        }else if (move.equals("chickenUp") ){
            chickenJockey.setY(chickenJockey.getY() - 14.8);
        }else if (move.equals("down") ){
            chickenJockey.setY(chickenJockey.getY() + 14.8);
        }

        view.update();
    }

    public boolean isbush(int x, int y){
        System.out.println(y+ " "+ x+ " x:" + chickenJockey.getX());
        System.out.println(gameRow.get(y).getImage()[x]);
        if (gameRow.get(y).getImage()[x] == "/Images/bush.png"){
            return true;
        }
        return false;
    }

    private void MapUp() {
        // for map up it moves each square down so it looks like the chiken is going up but it is not
        // the first square instead of moveing gets bigger slowly
        // the last square matches that in getting smaller till it reaches zero
        gameRow.get(0).setHeight(gameRow.get(0).getHeight() + 15);
        gameRow.get(0).setY(4);
        gameRow.get(8).setHeight(gameRow.get(8).getHeight() - 15);

        for (Row row : gameRow) {
            row.setY(row.getY() + 14.8);
        }
        // when the last square's height is 0 then it removes the row and makes a new one at the top
        if (gameRow.get(8).getHeight() == 0){
            gameRow.remove(8);
            gameRow.addFirst(new GrassRow(0));
            gameRow.get(0).setHeight(0);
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
