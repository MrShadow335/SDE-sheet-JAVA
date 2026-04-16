//1st question
// public class Conditonal {
//     public static void main(String args[]){
//         int age=20;
//         if(age>=18){
//             System.out.println("Adult");
//         }
//         else{
//             System.out.println("not adult");
//         }
//     }
// }

//2nd question 
// public class conditional{
//     public static void main(String args[]){
//         int a =5;
//         int b = 3;
//         if(a>b){
//             System.out.println("A is largest");
//         }
//         else{
//             System.out.println("B is largest");
//         }
//     }
// }


//3rd question
// import java.util.*;
// public class conditional{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter num:");
//         int num = sc.nextInt();
       
//         if(num%2==0){
//             System.out.println("Given number is even");
//         }
//         else{
//             System.out.println("Given number is Odd");
//         }
//     }
// }


//4th question
// import java.util.*;
// public class conditional{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter age:");
//         int age=sc.nextInt();
//         if(age>=18){
//             System.out.println("Adult");
//         }
//         else if(age>=13 && age<18){
//             System.out.println("Teenager");
//         }
//         else{
//             System.out.println("Child");
//         }

//     }
// }

//5th question
// public class conditional{
//     public static void main(String args[]){
//         int income=800000;
//         int tax=0;
//         if(income<500000){
//             tax=0;
//         }
//         else if(income>=500000 && income<1000000){
//             tax=(int)(0.2*income);
//         }
//         else{
//             tax= (int) (income*(0.3));
//         }
//         System.out.print(tax);
//     }
// }

//6TH QUESTION
// public class conditional{
//     public static void main(String args[]){
//         int a=3;
//         int b=4;
//         int c=2;
//         if(a>b && a>c){
//             System.out.println("A is largest");
//         }
//         else if(b>a && b>c){
//             System.out.println("B is largest");
//         }
//         else{
//             System.out.println("C is largest");
//         }
//     }
// }

//7th question
// public class conditional{
//     public static void main(String args[]){
//         int marks = 45;
//         if(marks>=33){
//             System.out.println("PASS");
//         }
//         else{
//             System.out.println("FAIL");        }
//     }
// }

//9th question
// public class conditional{
//     public static void main(String args[]){
//        int num=3;
//        switch(num){
//         case 1:System.out.println("Hello");
//         case 2:System.out.println("Hii");
//         case 3:System.out.println("Love you");
//        } 
//     }
// }

//10th question
import java.util.*; 
public class conditional{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a:");
        int a =sc.nextInt();
        System.out.print("enter b:");
        int b=sc.nextInt();
        char Operator = sc.next().charAt(0);
        switch(Operator){
            case '+':System.out.println(a+b);
                break;
            case '-':System.out.println(a-b);
                break;
            case '*': System.out.println(a*b);
                break;
            case'/':System.out.println(a/b);
                break;
            case'%':System.out.println(a%b);
                break;

        }
    }
}