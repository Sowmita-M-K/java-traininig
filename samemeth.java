public class samemeth {
    


    // Circle
    static void calculateArea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    // Rectangle
    static void calculateArea(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    // Square
    static void calculateArea(int side) {
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }

    public static void main(String[] args) {

        calculateArea(5.0);       // Circle
        calculateArea(10.0, 5.0); // Rectangle
        calculateArea(4);         // Square
    }
}

    

