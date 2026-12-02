public class EquilateralTriangle extends Triangle implements Printable{

    public EquilateralTriangle(Point leftCorner, double sidelength){
        this.point1 = leftCorner;
        this.point2 = new Point(leftCorner.getXCoordinate() + sidelength, leftCorner.getYCoordinate());
        this.point3 = new Point(leftCorner.getXCoordinate() + (sidelength / 2), sidelength * Math.sin(Math.PI / 3));
    }

    @Override public String toString(){
        String point1 = this.point1.toString();
        String point2 = this.point2.toString();
        String point3 = this.point3.toString();

        return point1 + point2 + point3;
    }

    @Override public double[] getAngles(){
        return new double[]{60.0, 60.0, 60.0};
    }
}
