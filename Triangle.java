public class Triangle extends Shape {
    private double side1;
    private double side2;
    private double side3;

    public Triangle(double side1, double side2, double side3) {
        this(side1, side2, side3, "white", false);
    }

    public Triangle(double side1, double side2, double side3, String color, boolean filled) {
        super(color, filled);
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new InvalidShapeException("All sides must be positive: " + side1 + ", " + side2 + ", " + side3);
        }
        // Check triangle inequality
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new InvalidShapeException(
                String.format("Invalid triangle: sides %.2f, %.2f, %.2f violate triangle inequality",
                            side1, side2, side3));
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getArea() {
        // Heron's formula
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive: " + factor);
        }
        this.side1 *= factor;
        this.side2 *= factor;
        this.side3 *= factor;
    }

    @Override
    public String toString() {
        return String.format("Triangle[sides=%.2f,%.2f,%.2f, color=%s, filled=%s, area=%.2f]",
                side1, side2, side3, color, filled, getArea());
    }
}
