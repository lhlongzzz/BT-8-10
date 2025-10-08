import java.util.*;

public class MainProgram {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle(new Point(2, 3), 4, 6));
        shapes.add(new Square(new Point(0, 0), 5));
        shapes.add(new Circle(new Point(1, 1), 3));

        System.out.println("So luong hinh đa khoi tao: " + Shape.getCount());
        System.out.println("\nDanh sách chi tiet cac hinh:");
        for (Shape s : shapes) {
            System.out.println("- " + s.toString());
        }

        System.out.println("\nDanh sach tam diem:");
        for (Shape s : shapes) {
            System.out.println("- " + s.getCenterPoint());
        }
    }
}