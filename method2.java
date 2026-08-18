class Calculator {
    int a = 50;
    int b = 40;

    int add()
    {
        int c = a+b;
        return c;
    }
}
public class method2 {
    public static void main(String[] args) {
        Calculator ref = new Calculator();
        System.out.println(ref.add());
    }
}
