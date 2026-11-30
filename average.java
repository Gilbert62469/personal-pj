
import java.util.Scanner;
public class average {
   

    public static void main(String[]args){
         Scanner input= new Scanner(System.in);
     double num1;
     double num2;
     double num3;
     double num4;
    double num5;
    double sum;
    double average;
System.out.println("Enter num1");
num1=input.nextDouble();
System.out.println("Enter num2");
num2=input.nextDouble();
System.out.println("Enter num3");
num3=input.nextDouble();
System.out.println("Enter num4");
num4=input.nextDouble();
System.out.println("Enter num5");
num5=input.nextDouble();
sum= num1+num2+num3+num4+num5;
average=sum/5;
System.out.println(average);


    }
}
