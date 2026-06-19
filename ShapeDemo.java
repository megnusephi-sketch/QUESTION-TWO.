public class ShapeDemo {
    public static void printAreas(Shape[] shapes) {
        System.out.println("=== Shape Areas ===");
        for (Shape shape : shapes) {
            System.out.printf("%s area: %.2f%n", 
                shape.getClass().getSimpleName(), shape.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }
        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            if (shape.getArea() > largest.getArea()) {
                largest = shape;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        // Demonstrate valid shape creation
        System.out.println("=== Creating Valid Shapes ===\n");
        Shape[] shapes = new Shape[4];
        
        shapes[0] = new Circle(5.0, "Red", true);
        shapes[1] = new Rectangle(4.0, 6.0, "Blue", false);
        shapes[2] = new Triangle(3.0, 4.0, 5.0, "Green", true);
        shapes[3] = new Circle(3.0);
        
        // Print all shapes
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
        
        // Print areas
        System.out.println("\n" + "=".repeat(40));
        printAreas(shapes);
        
        // Find and print largest
        Shape largest = largest(shapes);
        System.out.println("\n=== Largest Shape ===");
        System.out.println(largest);
        
        // Demonstrate resize
        System.out.println("\n=== Resize Demonstration ===");
        System.out.println("Before resize: " + shapes[0]);
        shapes[0].resize(2.0);
        System.out.println("After resize (factor 2): " + shapes[0]);
        
        // Demonstrate invalid shape creation with exception handling
        System.out.println("\n=== Exception Handling Demonstration ===");
        try {
            System.out.println("Attempting to create invalid triangle (1, 1, 3)...");
            Triangle invalidTriangle = new Triangle(1.0, 1.0, 3.0);
            System.out.println("This line should not be reached");
        } catch (InvalidShapeException e) {
            System.out.println("CAUGHT: " + e.getMessage());
        }
        
        // Demonstrate invalid resize with exception handling
        System.out.println("\n=== Invalid Resize Demonstration ===");
        try {
            Circle circle = new Circle(5.0);
            System.out.println("Attempting to resize with factor -1...");
            circle.resize(-1.0);
        } catch (InvalidShapeException e) {
            System.out.println("CAUGHT: " + e.getMessage());
        }
        
        // Show different types working polymorphically
        System.out.println("\n=== Polymorphism Demonstration ===");
        Shape polymorphicShape = new Triangle(6.0, 8.0, 10.0);
        System.out.println("Shape reference to Triangle: " + polymorphicShape);
        System.out.println("Area calculated via Shape reference: " + polymorphicShape.getArea());
    }
}
