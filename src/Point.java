public class Point implements Printable{
    private double xCoordinate;
    private double yCoordinate;

    public Point(double xCoordinate, double yCoordinate){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    public double getPointDistance(){
        return Math.sqrt(Math.pow(this.xCoordinate, 2) + Math.pow(this.yCoordinate, 2));
    }

    public void moveHorizontal(double distance){
        this.xCoordinate += distance;
    }

    public void moveVertical(double distance){
        this.yCoordinate += distance;
    }

    @Override public String toString(){
        String x = String.valueOf(this.xCoordinate);
        String y = String.valueOf(this.yCoordinate);
        return "(" + x + ", " + y + ")";
    }

    public double getXCoordinate() {
        return xCoordinate;
    }

    public double getYCoordinate() {
        return yCoordinate;
    }

    public void setXCoordinate(double xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public void setYCoordinate(double yCoordinate) {
        this.yCoordinate = yCoordinate;
    }
}
