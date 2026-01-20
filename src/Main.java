import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter First Number: ");
        int num1 = scanner.nextInt();
        System.out.println("Enter Second Number: ");
        int num2 = scanner.nextInt();
        int sum = num1+num2;
        System.out.println("The sum = "+sum);
        int diff = num1-num2;
        System.out.println("The different = "+diff);
        int pro = num1*num2;
        System.out.println("The product = "+pro);
        double rem = num1%num2;
        System.out.println("The reminder = "+rem);
        if(num1>num2){
            System.out.println("The Greater number is "+num1);
        }else {
            System.out.println("The Greater number is "+num2);
        }
        if(num1==num2){
            System.out.println("The two number are equal");
        }else {
            System.out.println("The two number arn't equal");
        }
        if(num1>0 && num2>0){
            System.out.println("The two number are positive");
        } else if(num1 > 0 || num2 > 0){
            System.out.println("One number is positive");
        } else {
            System.out.println("No Positive");
        }
        int result = num1 > num2 ? num1 : num2;
        System.out.println("The greater number is "+result);
        String IsEven = num1 % 2 == 0 ? "Even" : "Odd";
        System.out.println("Num1 is "+IsEven);
    }
}