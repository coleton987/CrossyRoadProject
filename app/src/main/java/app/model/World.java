package app.model;

import java.util.ArrayList;

public class World {
    World instance;
    ArrayList<row> gameRow = new ArrayList<>();

    private World(){}

    public World getInstance(){
        if (instance == null){
            instance = new World();
        }
        return instance;
    }

    
    

}
