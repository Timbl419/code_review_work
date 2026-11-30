public class Calculator {
    public int add(int a, int b){
        return a + b;
    }
    public int dif(int a, int b){
        return a - b;
    }
    public int div(int a, int b){
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return a / b;
    }
    public int times(int a, int b){
        return a * b;
    }
    // Уравнение: (25 - 7) / 3 + 4 * 6 = 30
    public int solver(){
        return add(div(dif(25, 7), 3), times(4, 6));
    // Уравнение: (12 + 8) * 3 - 40 / 5 = 52
    public int solver(){
        return dif(times(add(12, 8), 3), div(40, 5));
    }
}