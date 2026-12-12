package simple_calculator;

import java.util.Scanner;

public class calculator {
    public static void main(String args[]){

        System.out.println("This is a simple calculator app");
        Scanner sr =new Scanner(System.in);
        int a,b;
        boolean o=true;

        while (o) {
            System.out.println("*************************");
            System.out.println(".....Lets Calculate .....");
            System.out.println("*************************");
            System.out.println("1.addition \n 2.subtraction \n 3.multiplication \n 4.division");
            System.out.println("----Enter your operation----");
            int choice,result;
            choice=sr.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("enter two numbers:");
                    a=sr.nextInt();
                    b=sr.nextInt();
                    result=a+b;
                    System.out.println(" addition :"+result);
                    break;

                case 2:
                    System.out.println("Enter two numbers:");
                    a=sr.nextInt();
                    b=sr.nextInt();
                    result=a-b;
                    System.out.println("subtraction:"+result);
                    break;

                case 3:
                    System.out.println("enter two numbers:");
                    a=sr.nextInt();
                    b=sr.nextInt();
                    result=a*b;
                    System.out.println("Multiplication:"+result);
                    break;


                case 4:
                    System.out.println("enter two numbers:");
                    a=sr.nextInt();
                    b=sr.nextInt();
                    if(b>0){
                        result=a/b;
                        System.out.println("division:"+result);
                    }
                    else if (a==0) {
                        result=0;
                        System.out.println("division:"+result);

                    } else {
                        System.out.println("Undefined result");
                    }
                    break;

                default:
                    System.out.println("Wrong operation");
            }


        }
    }
}