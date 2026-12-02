import java.util.Arrays;
import java.util.Objects;

public class TriangleTest {

    public static void main(String[] args){
        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 1: Point class");

        Point testPoint1 = new Point(3, 4);
        Point testPoint2 = new Point(-3, -4);

        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 1a: Point's distance from origin");

        boolean test1a1 = testPoint1.getPointDistance() == 5;
        boolean test1a2 = testPoint2.getPointDistance() == 5;

        System.out.println("Point, test case  1a1: " + test1a1);
        System.out.println("Point, test case  1a2: " + test1a2);

        System.out.println("========================================");

        System.out.println("Test 1b: Move point vertical");
        testPoint1.moveVertical(3);
        boolean test1b = testPoint1.getYCoordinate() == 7;

        System.out.println("Point, test case  1b: " + test1b);

        System.out.println("========================================");

        System.out.println("Test 1c: Move point horizontal");
        testPoint2.moveHorizontal(3);
        boolean test1c = testPoint2.getXCoordinate() == 0;

        System.out.println("Point, test case  1c: " + test1c);

        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 2: Line class");

        System.out.println("========================================");
        System.out.println("========================================");

        Point testLinePoint1 = new Point(-1, -1);
        Point testLinePoint2 = new Point(2, 2);

        Line testLine1 = new Line(testLinePoint1, testLinePoint2);

        System.out.println("Test 2a: Get Line's length");

        boolean test2a = testLine1.getLength() == Math.sqrt(18);

        System.out.println("Line, test case 2a: " + test2a);

        System.out.println("========================================");

        System.out.println("Test 2b: Extend line");

        testLine1.extendLine(2);

        boolean test2b = testLine1.getLength() == Math.sqrt(72);

        System.out.println("Line, test case 2b: " + test2b);

        System.out.println("========================================");

        System.out.println("Test 2c: Parallel check");

        Line testLine2 = new Line(new Point(0, 0), new Point(3, 3));
        Line testLine3 = new Line(new Point(0, 0), new Point(5, 0));

        boolean test2c1 = testLine1.checkIfParallel(testLine2);
        boolean test2c2 = !testLine2.checkIfParallel(testLine3);

        System.out.println("Line, test case 2c1: " + test2c1);
        System.out.println("Line, test case 2c2: " + test2c2);

        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 3: RightAngleTriangle");

        Point testTrianglePoint1 = new Point(1, 1);

        RightAngledTriangle testRightAngleTriangle = new RightAngledTriangle(testTrianglePoint1, 4, 3);

        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 3a: Points in a right angled triangle");

        boolean test3a1 = testRightAngleTriangle.point1.getXCoordinate() == 1 && testRightAngleTriangle.point1.getYCoordinate() == 1;
        boolean test3a2 = testRightAngleTriangle.point2.getXCoordinate() == 4 && testRightAngleTriangle.point2.getYCoordinate() == 1;
        boolean test3a3 = testRightAngleTriangle.point3.getXCoordinate() == 1 && testRightAngleTriangle.point3.getYCoordinate() == 5;

        System.out.println("Triangle, test case 3a1: " + test3a1);
        System.out.println("Triangle, test case 3a2: " + test3a2);
        System.out.println("Triangle, test case 3a3: " + test3a3);

        System.out.println("========================================");

        System.out.println("Test 3b: Circumference");

        boolean test3b = testRightAngleTriangle.getCircumference() == 12;

        System.out.println("Triangle, test case 3b: " + test3b);

        System.out.println("========================================");

        System.out.println("Test 3c: Area");

        boolean test3c = testRightAngleTriangle.findArea() == 6;

        System.out.println("Triangle, test case 3c: " + test3c);

        System.out.println("========================================");

        System.out.println("Test 3d: get coordinates to string");

        boolean test3d = Objects.equals(testRightAngleTriangle.toString(), "(1.0, 1.0)(4.0, 1.0)(1.0, 5.0)");

        System.out.println("Triangle, test case 3d: " + test3d);

        System.out.println("========================================");

        System.out.println("Test 3e: get angles");

        boolean test3e = Arrays.equals(testRightAngleTriangle.getAngles(), new double[]{36.86989764584402, 90.0, 53.13010235415598});

        System.out.println("Triangle, test case 3e: " + test3e);

        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 4: EquilateralTriangle");

        EquilateralTriangle testEquilateralTriangle = new EquilateralTriangle(new Point(0, 0), 2);

        System.out.println("========================================");
        System.out.println("========================================");

        System.out.println("Test 4a: Points in a equilateral triangle");

        boolean test4a1 = testEquilateralTriangle.point1.getXCoordinate() == 0 && testEquilateralTriangle.point1.getYCoordinate() == 0;
        boolean test4a2 = testEquilateralTriangle.point2.getXCoordinate() == 2 && testEquilateralTriangle.point2.getYCoordinate() == 0;
        boolean test4a3 = testEquilateralTriangle.point3.getXCoordinate() == 1 && testEquilateralTriangle.point3.getYCoordinate() == 1.7320508075688772;

        System.out.println("Triangle, test case 4a1: " + test4a1);
        System.out.println("Triangle, test case 4a2: " + test4a2);
        System.out.println("Triangle, test case 4a3: " + test4a3);

        System.out.println("========================================");

        System.out.println("Test 4b: Circumference");

        boolean test4b = testEquilateralTriangle.getCircumference() == 6;

        System.out.println("Triangle, test case 4b: " + test4b);

        System.out.println("========================================");

        System.out.println("Test 4c: Area");

        boolean test4c = testEquilateralTriangle.findArea() == 1.7320508075688779;

        System.out.println("Triangle, test case 4c: " + test4c);

        System.out.println("========================================");

        System.out.println("Test 3d: get coordinates to string");

        boolean test4d = Objects.equals(testEquilateralTriangle.toString(), "(0.0, 0.0)(2.0, 0.0)(1.0, 1.7320508075688772)");

        System.out.println("Triangle, test case 4d: " + test4d);

        System.out.println("========================================");

        System.out.println("Test 4e: get angles");

        boolean test4e = Arrays.equals(testEquilateralTriangle.getAngles(), new double[]{60.0, 60.0, 60.0});

        System.out.println("Triangle, test case 4e: " + test4e);

        System.out.println("========================================");
        System.out.println("========================================");

    }
}
