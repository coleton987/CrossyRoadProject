package app.model;

public abstract class Row {
    protected double y;
    protected double height;
    protected String[] image = new String[9];

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String[] getImage() {
        return image;
    }


    public void setImage(String[] image) {
        this.image = image;
    }
    
    
}
