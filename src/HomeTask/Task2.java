package HomeTask;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
@FunctionalInterface
 interface MathOperation{
     int operations(int a, int b);

 }
public class Task2 {
    public static void main(String[] args) {
        Map<String, MathOperation> operations=new HashMap<>();
        MathOperation add=(Integer::sum);
        MathOperation sub= ((a, b) -> a-b);
        MathOperation mul=((a, b) -> a*b);
        MathOperation div=((a, b) -> a/b);
        Scanner sc=new Scanner(System.in);
        System.out.println("Hesablama emeliyyati daxil edin  (\"+\", \"-\", \"*\", \"/\") ");
        String op= sc.next();
        System.out.println("Birinci deyeri daxil edin (a): ");
        int a= sc.nextInt();
        System.out.println("Ikinci deyeri daxil edin (b): ");
        int b= sc.nextInt();
        MathOperation selectOperation = operations.get(op);
        if (selectOperation != null){
            int result=selectOperation.operations(a,b);
            System.out.println(operations+"Netice "+result);
        }else {
            System.out.println("Yanlis emeliyyat! ");
        }

    }
}
