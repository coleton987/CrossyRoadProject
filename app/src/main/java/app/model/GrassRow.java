package app.model;

import java.util.Random;

public class GrassRow extends Row{
    private double[] bushProbability = {.70,.50,.30,.10,.05,.10,.30,.50,.70};
    
    


    Random random = new Random();
    

    public GrassRow(int y){
        this.y = y;
        height = 80;
        int bushes = 9;
        while (bushes > 5){
            
            bushes = 0;
            for (int i = 0; i < 9; i++) {
                if (random.nextDouble() > bushProbability[i]){
                    this.image[i] = "/Images/Grass.png";
                    
                }
                else {
                    this.image[i] = "/Images/bush.png";
                    bushes++;
                }
            }
        }

    }

    


    

    
    
}
