package kartik.shapes;

public class Square1 extends Shape {

    private int side;

    public Square1 (int side) {
        this.side =side;
    }
    public int getSide() {
        return side;
    }
    @Override
    public double calculateArea() {
        return side * side;
    }
    
}
