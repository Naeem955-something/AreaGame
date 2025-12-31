package Abstract;

public class Area extends Shape{
    public Area(){

    }
    public void squareArea(double length){
        super.setArea(length*length);
    }
    public  void circleArea(double radius){
        super.setArea(3.14*radius*radius);
    }
    public void rectangleArea(double length, double breadth){
        super.setArea(length*breadth);
    }
}
