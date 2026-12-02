public class RightAngledTriangle extends Triangle implements Printable{

    public RightAngledTriangle(Point rightAngleCorner, double height, double base){
        this.point1 = rightAngleCorner;
        this.point2 = new Point(rightAngleCorner.getXCoordinate() + base, rightAngleCorner.getYCoordinate());
        this.point3 = new Point(rightAngleCorner.getXCoordinate(), rightAngleCorner.getYCoordinate() + height);
    }

    public double[] getAngles(){
        double[] sideLengths = getSideLengths();
        double angle1 = Math.toDegrees(Math.asin(sideLengths[0] / sideLengths[1]));
        double angle2 = 90.0;
        double angle3 = 90 - angle1;

        return new double[]{angle1, angle2, angle3};
    }

    @Override public String toString(){
        String point1 = this.point1.toString();
        String point2 = this.point2.toString();
        String point3 = this.point3.toString();

        return point1 + point2 + point3;
    }
}


/*
l1 = base
l2 = hypotenuse
l3 = height
 */
