
import java.util.Scanner;

interface Calculator {
    void addition(int a, int b);
    void multiplication(int a, int b);
}
class Calc implements Calculator {

    public void addition(int a, int b) {
        System.out.println("Addition = " +(a + b));
    }

    public void multiplication(int a, int b) {
        System.out.println("mutipulication = " + (a * b));
    }
}
public class example {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number:4 ");
        int  a= sc.nextInt();

        System.out.print("Enter second number:6 ");
        int b= sc.nextInt();

        Calculator cal = new Calc();
    
      cal.addition(a, b);
      cal.multiplication(a, b);

      sc.close();
    }
}

