
public class IsoscelesTriangle extends Triangle implements Printable{

    public IsoscelesTriangle(Point leftCorner, double height, double base){
        this.point1 = leftCorner;
        this.point2 = new Point(leftCorner.getXCoordinate() + base, leftCorner.getYCoordinate());
        this.point3 = new Point(leftCorner.getXCoordinate() + (base / 2), leftCorner.getYCoordinate() + height);
    }

    private double getBaseAngle(){
        double[] sideLengths = getSideLengths();
        return Math.toDegrees(Math.acos((sideLengths[0] / 2) / sideLengths[1]));
    }

    @Override public String toString(){
        String point1 = this.point1.toString();
        String point2 = this.point2.toString();
        String point3 = this.point3.toString();

        String angle = String.valueOf(getBaseAngle());

        return point1 + point2 + point3 + "with base angle: " + angle + "degrees";
    }

    @Override public double[] getAngles(){
        double angle1 = this.getBaseAngle();
        double angle2 = this.getBaseAngle();
        double angle3 = 180 - (angle1 + angle2);

        return new double[]{angle1, angle2, angle3};
    }
}
