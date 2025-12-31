package Abstract;

public abstract class Shape{
    private double area;
    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }
    public abstract void rectangleArea(double length, double breadth);
    public abstract void squareArea(double length);
    public abstract void circleArea(double radius);
}