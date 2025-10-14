package polymorphism;


import java.util.Arrays;
public class OverloadingExamples {

	// 1. Area Calculation
    public double area(double radius) {  // Circle
        return Math.PI * radius * radius;
    }
    public double area(double length, double breadth) {  // Rectangle
        return length * breadth;
    }
    public double area(double base, double height, boolean isTriangle) { // Triangle
        return 0.5 * base * height;
    }

    // 2. Volume Calculation
    public double volume(int side) {  // Cube
        return side * side * side;
    }
    public double volume(double length, double breadth, double height) { // Rectangular Prism
        return length * breadth * height;
    }
    public double volume(double radius, boolean isSphere) { // Sphere
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    // 3. Temperature Conversion
    public double convertTempCtoF(double c) {
    	
        return (c * 9/5) + 32;
    }
    public double convertTempFtoC(double f) {
        return (f - 32) * 5/9;
    }
    public double convertTempCtoK(double c, boolean isKelvin) {
        return c + 273.15;
    }

    // 4. String Concatenation
    public String concat(String a, String b) {
        return a + b;
    }
    public String concat(String a, int b) {
        return a + b;
    }

    // 5. Sum Calculation
    public int sum(int a, int b) {
        return a + b;
    }
    public double sum(double a, double b) {
        return a + b;
    }
    public double sum(int a, double b) {
        return a + b;
    }

    // 6. Matrix Addition
    public int[][] addMatrix(int[][] m1, int[][] m2) {
        int rows = m1.length, cols = m1[0].length;
        int[][] result = new int[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                result[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return result;
    }

    // 7. Factorial Calculation
    public int factorial(int n) {
        if(n==0) return 1;
        return n * factorial(n-1);
    }
    public double factorial(double n) { // Using Gamma approximation
        return Math.sqrt(2 * Math.PI * n) * Math.pow(n/Math.E, n);
    }

    // 8. Sorting Arrays
    public void sort(int[] arr) {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public void sort(double[] arr) {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public void sort(String[] arr) {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    // 9. Discount Calculation
    public double discount(double price, double percent) {
        return price - (price * percent / 100);
    }
    public double discount(double price, int fixedAmount) {
        return price - fixedAmount;
    }

    // 10. Print Methods
    public void print(int x) {
        System.out.println("Integer: " + x);
    }
    public void print(double x) {
        System.out.println("Double: " + x);
    }
    public void print(String s) {
        System.out.println("String: " + s);
    }
    public void print(int[] arr) {
        System.out.println("Array: " + Arrays.toString(arr));
    }


    // ----------------- MAIN FUNCTION -----------------
    public static void main(String[] args) {
        OverloadingExamples obj = new OverloadingExamples();

        // 1. Area
        System.out.println("Circle Area: " + obj.area(5));
        System.out.println("Rectangle Area: " + obj.area(4, 6));
        System.out.println("Triangle Area: " + obj.area(3, 4, true));

        // 2. Volume
        System.out.println("Cube Volume: " + obj.volume(3));
        System.out.println("Rect Prism Volume: " + obj.volume(3.0, 4.0, 5.0));
        System.out.println("Sphere Volume: " + obj.volume(2.5, true));

        // 3. Temperature
        System.out.println("C to F: " + obj.convertTempCtoF(25));
        System.out.println("F to C: " + obj.convertTempFtoC(98.6));
        System.out.println("C to K: " + obj.convertTempCtoK(25, true));

        // 4. Concatenation
        System.out.println(obj.concat("Hello", "World"));
        System.out.println(obj.concat("Number: ", 100));

        // 5. Sum
        System.out.println(obj.sum(10, 20));
        System.out.println(obj.sum(10.5, 20.5));
        System.out.println(obj.sum(5, 6.5));

        // 6. Matrix Addition (2x2 example)
        int[][] m1 = {{1,2},{3,4}};
        int[][] m2 = {{5,6},{7,8}};
        int[][] result = obj.addMatrix(m1, m2);
        System.out.println("Matrix Addition: " + Arrays.deepToString(result));

        // 7. Factorial
        System.out.println("Factorial(5): " + obj.factorial(5));
        System.out.println("Factorial(5.5): " + obj.factorial(5.5));

        // 8. Sorting
        obj.sort(new int[]{5,2,8,1});
        obj.sort(new double[]{3.2,1.5,4.8});
        obj.sort(new String[]{"Banana","Apple","Cherry"});

        // 9. Discount
        System.out.println("Discount (percent): " + obj.discount(1000, 10));
        System.out.println("Discount (fixed): " + obj.discount(1000, 200));

        // 10. Print
        obj.print(10);
        obj.print(12.5);
        obj.print("Hello Java");
        obj.print(new int[]{1,2,3,4});
    }
}
