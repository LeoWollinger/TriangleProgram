public class Line {
    private Point point1;
    private Point point2;

    public Line(Point point1, Point point2){
        this.point1 = point1;
        this.point2 = point2;
    }

    private double getDeltaX(){
        return this.point1.getXCoordinate() - this.point2.getXCoordinate();
    }

    private double getDeltaY(){
        return this.point1.getYCoordinate() - this.point2.getYCoordinate();
    }

    public double getLength(){
        return Math.sqrt(Math.pow(this.getDeltaX(), 2) + Math.pow(this.getDeltaY(), 2));
    }

    public void extendLine(double scale){
        if (Math.abs(this.point1.getXCoordinate()) > Math.abs(this.point2.getXCoordinate())){
            this.point1.setXCoordinate(this.point2.getXCoordinate() + (getDeltaX() * scale));
            this.point1.setYCoordinate(this.point2.getYCoordinate() + (getDeltaY() * scale));
        } else {
            this.point2.setXCoordinate(this.point1.getXCoordinate() + (getDeltaX() * scale));
            this.point2.setYCoordinate(this.point1.getYCoordinate() + (getDeltaY() * scale));
        }
    }

    public double getSlope(){
        return this.getDeltaY() / this.getDeltaX();
    }

    public boolean checkIfParallel(Line line2){
        if (this.point1.getXCoordinate() == line2.point2.getXCoordinate()){
            return false;
        }
        return this.getSlope() == line2.getSlope();
    }

    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }
}
