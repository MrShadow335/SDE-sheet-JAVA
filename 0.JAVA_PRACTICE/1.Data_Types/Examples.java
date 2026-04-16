//package 0.JAVA_PRACTICE.1.Data_Types;
//1.
// import java.util.*;
// public class Examples {
//     public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
//     String name = sc.nextLine();
//     System.out.println(name);
//     }

// }

//2.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String sen = sc.nextLine();
//         int num = 0;
//         for(int i = 0;i<sen.length();i++){
//             num++;
//         }
//         System.out.println(num);
//     }
// }

//3.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         double b = sc.nextDouble();
//         sc.nextLine();
//         String c = sc.nextLine();
//         System.out.println(a);
//         System.out.println(b);
//         System.out.println(c);
//     }
// }

//4.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         float f = a;
//         System.out.println(a);
//         System.out.println(f);
        
        
//     }
// }

//6.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         float a = sc.nextFloat();
//         int b = (int)(a);
//         System.out.println(b);
//         System.out.println(a-b);
//     }
// }


//7.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char a = sc.next().charAt(0);
//         char b = sc.next().charAt(0);
//         int unicodedifference = a-b;
//         System.out.println(unicodedifference);
//     }
// }

//8.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         float radius = sc.nextFloat();
//         double Circumference = 2 * Math.PI * radius ;
//         double Area = Math.PI * radius * radius;
//         System.out.println(Circumference);
//         System.out.println(Area);
//     }
// }

//9.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         int d = sc.nextInt();
//         int e = sc.nextInt();
//         int Avg = (a+b+c+d+e) / 5;
//         System.out.println(Avg);
//     }
// }

//10.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         int d = sc.nextInt();
//         int e = sc.nextInt();
//         int Avg = (a+b+c+d+e) / 5;
//         System.out.println(Avg);
//     }
// }

//11.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         float miles = (float)(a * 0.621371);
//         System.out.println(miles);
//     }
// }

//12.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int hours = a/60;
//         int minutes = a % 60;
//         //float d =(float )(b - c);
//         System.out.println(hours + "hrs" + minutes + "min");

        
//     }
// }

//13.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int years = a/365 ;
//         int month = (a % 365)/30;
//         int week = ((a % 365) % 30) /7;
//         System.out.println(years+"years" +" "+month+"months"+" "+ week + "week");

        
//     }
// }

//14.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         int totalMarks = (a + b+ c)  ;
//         int percentage = (totalMarks) / 3;
//         System.out.println("TotalMarks" +totalMarks +"Percentage"+ percentage);

        
//     }
// }

//15.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int units = sc.nextInt();
//         int bill = 0;
//         if(units<100){
//             bill=bill*5;
//         }
//         else if(units<=200){
//             bill = (100*5) + ((units-100)*7);
//         }
//         else{
//             bill = (100*5) + (100*7) +((units-200)*10);
//         }

//         System.out.println(bill);

        
//     }
// }

//16.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int rev = 0;
//         while(n>0){
//             int lastdigit = n%10;
//             rev = (rev*10) + lastdigit;
//             n = n/10;
//         }
//         System.out.println(rev);
            
//     }
// }

//17.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         if(a%b==0 || b%a==0){
//             System.out.println("Multiple of each other");
//         }
//         else{
//             System.out.println("Not multiple of each other");
//         }
        
            
//     }
// }

//18.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char ch = sc.next().charAt(0);
//         if(Character.isLetter(ch)){
//             System.out.println("It is a letter");
//         }
//         else if(Character.isDigit(ch)){
//             System.out.println("It is a digit");
//         }
//         else{
//             System.out.println("It is a special character");
//         }
//         sc.close();       
//     }
// }

//19.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String name = sc.nextLine();
//         int number = sc.nextInt();
//         if(number==3){
//             System.out.println("Well done Mate");
//         }
//         sc.close();      
//     }
// }

//20.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int age = sc.nextInt();
//         int months = age * 12;
//         int week = months * 4;
//         int days = week * 7;
//         System.out.println(months + " Months " + week + " Week " + days + " Days ");
//         sc.close();      
//     }
// }

//21.
// import java.util.Scanner;
// public class Examples{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int favNum = sc.nextInt();
//         if(favNum % 2 ==0){
//             System.out.println("Even");
//         }
//         else {
//             System.out.println("Odd");
//         }
//         boolean isPrime = true;
//         if(favNum <= 1){
//             isPrime = false;
//         }
//         else{
//             for(int i = 2;i<=Math.sqrt(favNum);i++){
//                 if(favNum % i ==0){
//                     isPrime = false;
//                 }
//                 else{
//                     isPrime = true;
//                 }
//             }
//             if(isPrime == true){
//                 System.out.println("Prime");
//             }else{
//                 System.out.println("Not Prime");
//             }
//         }
//         sc.close();      
//     }
// }

//22.
import java.util.Scanner;
public class Examples{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double num = sc.nextDouble();
        System.out.printf("%.2f\n",num);
        sc.close();      
    }
}