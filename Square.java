public class Square extends Rectangle {
    public Square(Point centerPoint, double sideLength) {
        super(centerPoint, sideLength, sideLength);
    }

    @Override
    public String toString() {
        return "Square [Cnter: " + centerPoint.toString() + ", Side Length: " + getWidth() + "]";
    }
}
