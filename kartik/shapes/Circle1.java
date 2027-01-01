package kartik.shapes;

public class Circle1 extends Shape {

    private int radius;
    public Circle1(int radius) {
        this.radius = radius;
    }
    public int getRadius() {
        return radius;
    }
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    
}
