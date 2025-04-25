package app.model;

import java.util.Random;

public class GrassRow extends Row{
    private double[] bushProbability = {.50,.30,.10,.07,.05,.07,.10,.30,.50};
    
    


    


    Random random = new Random();
    
    
    public GrassRow(int y){
        this.y = y;
        height = 75;
        int bushes = 9;
        while (bushes > 5){
            
            bushes = 0;
            for (int i = 0; i < 9; i++) {
                if (random.nextDouble() > bushProbability[i]){
                    this.image[i] = "/Images/Grass.png";
                    
                }
                else {
                    // if you change this image name make sure you change it in the 
                    // World isbush() function on line 51
                    this.image[i] = "/Images/bush.png";
                    bushes++;
                }
            }
        }

    }

    


    

    
    public void setMiddleBushProbability(double bushProbability) {
        this.bushProbability[4] = bushProbability;
    }
}
