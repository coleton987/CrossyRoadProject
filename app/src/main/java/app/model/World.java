package app.model;

import java.util.ArrayList;

import javafx.scene.input.KeyEvent;

public class World {
    private static World instance = new World();
    ArrayList<Row> gameRow = new ArrayList<>();
    private Update view;
    Chicken chickenJockey = new Chicken();

   

    

    private World(){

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

        }else if (move.equals("left")){
            chickenJockey.setX(chickenJockey.getX() - 14.8);
        }else if (move.equals("right")){
            chickenJockey.setX(chickenJockey.getX() + 14.8);
        }else if (move.equals("mapUp")){
            gameRow.get(0).setHeight(gameRow.get(0).getHeight() + 16);
            gameRow.get(0).setY(4);
            gameRow.get(8).setHeight(gameRow.get(8).getHeight() - 16);

            for (Row row : gameRow) {
                row.setY(row.getY() + 14.8);
            }
            if (gameRow.get(8).getHeight() == 0){
                gameRow.remove(8);
                gameRow.addFirst(new GrassRow(0));
                gameRow.get(0).setHeight(0);
            }
        }else if (move.equals("chickenUp")){
            chickenJockey.setY(chickenJockey.getY() - 14.8);
        }else if (move.equals("down")){
            
            chickenJockey.setY(chickenJockey.getY() + 14.8);
        }

        view.update();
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
