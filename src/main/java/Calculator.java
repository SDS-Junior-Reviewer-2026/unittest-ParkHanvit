
public class Calculator {
    private Adder adder;

    public Calculator(Adder adder) {
        this.adder = adder;
    }

    public int add(int a, int b) {
        return adder.add(a, b);
    }

    public int subtract(int a, int b) {
        return adder.add(a, -b);
    }

    public int multiply(int a, int b) {
        int result = 0;
        if (b < 0) {
            b = -b;
            a = -a;
        }
        for (int i = 0; i < b; i = adder.add(i, 1)) {
            result = adder.add(result, a);
        }
        return result;
    }
    public int divide(int a, int b) {
        int result = 0, value = a;
        if (b == 0) {
            throw new ArithmeticException("Divide by zero");
        }
        while (value > 0){
            value=adder.add(value, -b);
            result++;
        }
        return result;
    }
}