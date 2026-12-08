/**
 * Represents a rectangle with a width and a height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param w the width
     * @param h the height
     */
    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }

    /**
     * Returns the area of the rectangle
     *
     * @return the area
     */
    public double area(){
        return width*height;
    }

    /**
     * scales the rectangle by the given factor
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Checks whether this rectangle has a larger area than other
     *
     * @param other the rectangle to compare with
     * @return whether this rectangle is larger
     */
    public boolean isLargerThan(Rectangle other){
        if(area() > other.area())
            return true;
        else
            return false;
    }
}
