package app.model;

public class Chicken {
    private double x;
    private double y;
    

    public Chicken(){
        this.x = 316;
        this.y = 394;
    }

    public int getXCords(){
        return (int)Math.round((x  - 24)/74);
    }

    public int getYCords(){
        
        return (int)Math.round((y  -24 )/74) + 1;
    }

    

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
