import java.util.Arrays;

public class Main {

    public static void main(String[] args){
        Point p1 = new Point(3.0 ,4.0);
        Point p2 = new Point(2.0 ,4.0);
        Point p3 = new Point(2.0,3.0);

        Point p4 = new Point(0, 0);

        EquilateralTriangle t2 = new EquilateralTriangle(p4, 2);
        RightAngledTriangle t3 = new RightAngledTriangle(p4, 4, 3);
        IsoscelesTriangle t4 = new IsoscelesTriangle(p4, 8, 6);

        System.out.println(Arrays.toString(t4.getCoordinate(1)));
        System.out.println(Arrays.toString(t4.getCoordinate(2)));
        System.out.println(Arrays.toString(t4.getCoordinate(3)));

        System.out.println(t2.findArea());
    }
}
