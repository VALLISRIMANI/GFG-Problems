abstract class Shape {
    // Code Here
    private String color;
    
    public Shape(String color) {
        this.color = color;
    }
    
    public String getColor() {
        return this.color;
    }
    
    public abstract double getArea();
}

class Square extends Shape {
    //Code Here
    private double side;
    
    public Square(String color, double side) {
        super(color);
        this.side = side;
    }
    
    public void setSide(float side) {
        this.side = side;
    }
    
    @Override
    public double getArea() {
        return this.side * this.side;
    }
}