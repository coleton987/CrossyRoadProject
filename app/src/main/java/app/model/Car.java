package app.model;

public class Car {
    private int carDirection;
    private int carSpeed;
    private double y;
    private double x;

    

    public Car(int carDirection, int carSpeed, double y) {
        this.carDirection = carDirection;
        this.carSpeed = carSpeed;
        this.y = y - 35;
        if (carDirection == 0) {
            x = 0;
        } else {
            x = 540;
        }
    }

    public boolean checkBorder(double x,double y){
        if (this.x + 30 < x & x < this.x + 120 & this.y +55 < y & y < this.y + 95){
            return true;
        } else { 
            return false;
        }
    }

    public void updatePosition() {

        x += Math.round(carSpeed * Math.cos(carDirection * Math.PI / 180.0));
        
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

}
