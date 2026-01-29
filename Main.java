class Calculator { 
    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a * a;
    }
}

public class Main {  
    public static void main(String[] args) {
        Calculator cal = new Calculator();

        System.out.println(cal.square(cal.add(cal.multiply(3,4), cal.multiply(5,7))));
        System.out.println(cal.add(cal.square(cal.add(4,7)), cal.square(cal.add(8,3))));
    }
}
