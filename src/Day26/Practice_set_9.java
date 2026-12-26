package Day26;
class cylinder{
    private int radius;
    private int height;

    public cylinder(int height, int radius) {
        this.height = height;
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    public double surfaceArea(){
        return 2*Math.PI*radius*radius+2*Math.PI*radius*height;
    }
    public double volume(){
        return Math.PI*radius*radius*height;
    }
}
class rectangle{
    private int length;
    private int width;

    public rectangle() {
        this.length = 13;
        this.width = 11;
    }

    public rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

}
public class Practice_set_9 {
    static void main() {

//        Problem 1

//        cylinder myCylinder = new cylinder();
//        myCylinder.setHeight(20);
//        int h = myCylinder.getHeight();
//        System.out.println(h);
//        myCylinder.setRadius(10);
//        int r = myCylinder.getRadius();
//        System.out.println(r);
//
////        Problem 2
//
//        System.out.println(myCylinder.surfaceArea());
//        System.out.println(myCylinder.volume());

//        Problem 3

//        cylinder myCylinder = new cylinder(12,12);
//        System.out.println(myCylinder.getRadius());
//        System.out.println(myCylinder.getHeight());

//        Problem 4

        rectangle myRectangle = new rectangle();
        rectangle myRectangle1 = new rectangle(99,78);
        System.out.println(myRectangle.getLength());
        System.out.println(myRectangle.getWidth());
        System.out.println(myRectangle1.getLength());
        System.out.println(myRectangle1.getWidth());

    }



}
