java
public class Maths {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b != 0)
            return (double) a / b;
        else {
            System.out.println("Cannot divide by zero");
            return 0;
        }
    }
}


---

java
public class Main {
    public static void main(String[] args) {
        // Create object of Maths class
        Maths obj = new Maths();

        // Call methods and print results
        System.out.println("Addition: " + obj.add(8, 4));
        System.out.println("Multiplication: " + obj.multiply(8, 4));
        System.out.println("Division: " + obj.divide(8, 4));
    }
}        