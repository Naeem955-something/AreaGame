package Abstract;

public abstract class Rectangle extends Shape{
    public void rectangleArea(double length, double breadth){
        super.setArea(length*breadth);
    }
}
