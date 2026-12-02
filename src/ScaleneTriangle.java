public class ScaleneTriangle extends Triangle implements Printable{

    public ScaleneTriangle(Point point1, Point point2, Point point3){
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;

        while (!this.checkIfScalene()){
            this.point1.setXCoordinate(this.point1.getXCoordinate() + 1);
        }
    }

    public boolean checkIfScalene(){
        double[] sideLengths = getSideLengths();
        if (sideLengths[0] == sideLengths[1]){
            return false;
        } else if (sideLengths[0] == sideLengths[2]){
            return false;
        } else return sideLengths[1] != sideLengths[2];
    }

    @Override public String toString(){
        String point1 = this.point1.toString();
        String point2 = this.point2.toString();
        String point3 = this.point3.toString();

        return point1 + point2 + point3;
    }

    @Override public double[] getAngles(){
        double[] sideLengths = getSideLengths();

        double angle1 = Math.toDegrees(Math.acos((Math.pow(sideLengths[1], 2) - Math.pow(sideLengths[0], 2) - Math.pow(sideLengths[2], 2) / (-sideLengths[0] * sideLengths[2]))));
        double angle2 = (Math.sin(Math.toRadians(angle1)) * sideLengths[2]) / sideLengths[1];
        double angle3 = 180 - (angle1 + angle2);

        return new double[]{angle1, angle2, angle3};

    }
}
