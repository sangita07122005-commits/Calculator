package code;

import java.util.*;

public class ScientificCalculator {

    static List<Double> history = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== SCIENTIFIC CALCULATOR =====");
            System.out.println("1 Addition");
            System.out.println("2 Subtraction");
            System.out.println("3 Multiplication");
            System.out.println("4 Division");
            System.out.println("5 Modulus");
            System.out.println("6 Power");
            System.out.println("7 Square");
            System.out.println("8 Square Root");
            System.out.println("9 Cube");
            System.out.println("10 Sin");
            System.out.println("11 Cos");
            System.out.println("12 Tan");
            System.out.println("13 Log");
            System.out.println("14 Factorial");
            System.out.println("15 Show History");
            System.out.println("16 Delete History");
            System.out.println("0 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            double a,b,result;

            switch(choice){

                case 1:
                    System.out.print("Enter two numbers: ");
                    a=sc.nextDouble();
                    b=sc.nextDouble();
                    result=a+b;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 2:
                    System.out.print("Enter two numbers: ");
                    a=sc.nextDouble();
                    b=sc.nextDouble();
                    result=a-b;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 3:
                    System.out.print("Enter two numbers: ");
                    a=sc.nextDouble();
                    b=sc.nextDouble();
                    result=a*b;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 4:
                    System.out.print("Enter two numbers: ");
                    a=sc.nextDouble();
                    b=sc.nextDouble();
                    result=a/b;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 5:
                    System.out.print("Enter two numbers: ");
                    a=sc.nextDouble();
                    b=sc.nextDouble();
                    result=a%b;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 6:
                    System.out.print("Enter base and power: ");
                    a=sc.nextDouble();
                    b=sc.nextDouble();
                    result=Math.pow(a,b);
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 7:
                    System.out.print("Enter number: ");
                    a=sc.nextDouble();
                    result=a*a;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 8:
                    System.out.print("Enter number: ");
                    a=sc.nextDouble();
                    result=Math.sqrt(a);
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 9:
                    System.out.print("Enter number: ");
                    a=sc.nextDouble();
                    result=a*a*a;
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 10:
                    System.out.print("Enter angle: ");
                    a=sc.nextDouble();
                    result=Math.sin(Math.toRadians(a));
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 11:
                    System.out.print("Enter angle: ");
                    a=sc.nextDouble();
                    result=Math.cos(Math.toRadians(a));
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 12:
                    System.out.print("Enter angle: ");
                    a=sc.nextDouble();
                    result=Math.tan(Math.toRadians(a));
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 13:
                    System.out.print("Enter number: ");
                    a=sc.nextDouble();
                    result=Math.log(a);
                    System.out.println("Result = "+result);
                    history.add(result);
                    break;

                case 14:
                    System.out.print("Enter number: ");
                    int n=sc.nextInt();
                    int fact=1;
                    for(int i=1;i<=n;i++)
                        fact=fact*i;
                    System.out.println("Factorial = "+fact);
                    break;

                case 15:
                    System.out.println("History = "+history);
                    break;

                case 16:
                    history.clear();
                    System.out.println("History deleted");
                    break;

                case 0:
                    System.out.println("Calculator closed");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice!=0);

        sc.close();
    }
}
