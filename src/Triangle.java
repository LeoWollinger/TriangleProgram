import java.util.Arrays;

public abstract class Triangle{
     protected Point point1;
     protected Point point2;
     protected Point point3;

    public Triangle(){
        this.point1 = new Point(0, 0);
        this.point2 = new Point(1, 1);
        this.point3 = new Point(2, 0);
    }

    protected double[] getSideLengths(){
        Line line1 = new Line(point1, point2);
        Line line2 = new Line(point2, point3);
        Line line3 = new Line(point3, point1);

        return new double[]{line1.getLength(), line2.getLength(), line3.getLength()};
    }

    public double getCircumference(){
        double[] lengths = this.getSideLengths();

        return lengths[0] + lengths[1] + lengths[2];
    }

    public double[] getCoordinate(int pointNumber){
        if (pointNumber == 1){
            return new double[]{this.point1.getXCoordinate(), this.point2.getYCoordinate()};
        } else if (pointNumber == 2){
            return new double[]{this.point2.getXCoordinate(), this.point2.getYCoordinate()};
        } else if (pointNumber == 3){
            return new double[]{this.point3.getXCoordinate(), this.point3.getYCoordinate()};
        } else {
            System.out.println("Not a valid number!");
            return null;
        }
    }

    public void changeCoordinates(int pointNumber, double xChange, double yChange){
        if (pointNumber == 1){
            this.point1.setXCoordinate(this.point1.getXCoordinate() + xChange);
            this.point1.setYCoordinate(this.point1.getYCoordinate() + yChange);
        }
        if (pointNumber == 2){
            this.point2.setXCoordinate(this.point2.getXCoordinate() + xChange);
            this.point2.setYCoordinate(this.point2.getYCoordinate() + yChange);
        }
        if (pointNumber == 3){
            this.point3.setXCoordinate(this.point3.getXCoordinate() + xChange);
            this.point3.setYCoordinate(this.point3.getYCoordinate() + yChange);
        }
    }

    public double findArea(){
        double semiperimeter = this.getCircumference() / 2;

        Line line1 = new Line(point1, point2);
        Line line2 = new Line(point2, point3);
        Line line3 = new Line(point3, point1);

        return Math.sqrt(semiperimeter * (semiperimeter - line1.getLength()) * (semiperimeter - line2.getLength()) * (semiperimeter - line3.getLength()));
    }

    public void moveHorizontal(double distance){
        this.point1.moveHorizontal(distance);
        this.point2.moveHorizontal(distance);
        this.point3.moveHorizontal(distance);
    }

    public void moveVertical(double distance){
        this.point1.moveVertical(distance);
        this.point2.moveVertical(distance);
        this.point3.moveVertical(distance);
    }

    public boolean checkUniformity(Triangle triangle2){
        double[] lengths1 = this.getSideLengths();
        double[] lengths2 = triangle2.getSideLengths();

        Arrays.sort(lengths1);
        Arrays.sort(lengths2);

        return lengths1[0] / lengths2[0] == lengths1[2] / lengths2[2];
    }

    public boolean checkCongruence(Triangle triangle2){
        double[] lengths1 = this.getSideLengths();
        double[] lengths2 = triangle2.getSideLengths();

        Arrays.sort(lengths1);
        Arrays.sort(lengths2);

        if(this.checkUniformity(triangle2)){
            return lengths1[0] / lengths2[0] == 1;
        }
        else{
            return false;
        }
    }

    protected abstract double[] getAngles();
}
