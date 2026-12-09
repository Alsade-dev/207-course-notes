/**
 * A Rectangle class that stores the rectangle's height and width.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   *  A public rectangle constructor.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
  * A method that calculates and returns the area of the rectangle.
  *
  * @return width * height which is the area of the rectangle
  */
  public double area() {
    return width * height;
  }

  /**
  *scales the rectangle by the given factor.
  *
  * @param factor the factor by which to scale the rectangle
  */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a larger area than the given rectangle.
   *
   * @param other the rectangle to compare with this one
   * @return {@code true} if this rectangle has a larger area; {@code false} otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return (area() > other.area());
  }
}
