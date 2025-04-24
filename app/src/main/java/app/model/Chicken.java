package app.model;

public class Chicken {
    private double x;
    private double y;
    private String img;
    

    
    public Chicken(){
        this.x = 316;
        this.y = 394;
        this.img = "/Images/Chicken.png";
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

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

}
