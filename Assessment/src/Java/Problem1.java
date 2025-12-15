package Java;

class Calculator {
    double a;
    double b;

    Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }

    double calculate(String operation) {
        switch (operation.toLowerCase()) {
            case "add":
                return a + b;
            case "subtract":
                return a - b;
            case "multiply":
                return a * b;
            case "divide":
                if (b == 0) {
                    System.out.println("Division by zero not allowed");
                    return 0;
                }
                return a / b;
            default:
                System.out.println("Invalid operation");
                return 0;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator(10.5, 5.0);
        System.out.println("Addition: " + calc.calculate("add"));
        System.out.println("Subtraction: " + calc.calculate("subtract"));
        System.out.println("Multiplication: " + calc.calculate("multiply"));
        System.out.println("Division: " + calc.calculate("divide"));
    }
}
