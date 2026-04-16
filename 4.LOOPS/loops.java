//1st question
// public class loops {
//     public static void main(String args[]){
//         int i=1;
//         while(i<=10){
//             System.out.println("Hello World");
//             i++;
//         }
//     }
// }

//2nd question
// public class loops{
//     public static void main(String args[]){
//         int i=1;
//         while(i<=10){
//             System.out.println(i);
//             i++;
//         }
//     }
// }


//3rd question
// import java.util.*;
// public class loops{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter n:");
//         int n=sc.nextInt();
//         int i=1;
//         while(i<=n){
//             System.out.println(i);
//             i++;
//         }

//     }
// }

//4th question
// import java.util.*;
// public class loops{
//     public static void main(String args[]){
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter n:");
//         int n=sc.nextInt();
//         int sum=0;
//         int i=1;
//         while(i<=n){
//             sum=sum+i;
//             i++;
//         }
//         System.out.print(sum);

//     }
// }


//5th question
// public class loops{
//     public static void main(String args[]){
//         for(int i=1;i<=10;i++){
//             System.out.println(i);        }
//     }
// }


//6th question
// public class loops{
//     public static void main(String args[]){
//         for(int i=1;i<=4;i++){ 
//             for(int j=1;j<=4;j++)
//             System.out.print("*");  
//         System.out.println();     
//          }
        
//     }
// }


//7th question
// public class loops{
//     public static void main(String args[]){
//         int n=10899;
//         while(n>0){
//             int lastDigit = n%10;
//             System.out.print(lastDigit);
//             n=n/10;
//         }
//     }
// }


//8th question
// public class loops{
//     public static void main(String args[]){
//         int n=10899;
//         int rev =0;
//         while(n>0){

//             int lastDigit = n%10;
//             rev=(rev*10) + lastDigit;
//             n=n/10;
//         }
//         System.out.print(rev);
//     }
// }


//9th question
// public class loops{
//     public static void main(String args[]){
//         int i =1;
//         do{
//             System.out.println("Hello World:");
//             i++;
//         }while(i<=10);
        
//     }   
            
        
// }


//10th question
// import java.util.*;
// public class loops{
//     public static void main(String args[]){
//         Scanner sc =new Scanner(System.in);
//         System.out.print("Enter the given number:");
//         int n = sc.nextInt();

//         while(true){
//             if(n%10==0){
//                 break;
//             }
//         System.out.println(n);
//         n=sc.nextInt();
//     }
//     }
// }


//11th question
// public class loops{
//     public static void main(String args[]){
//         for(int i=0;i<10;i++){
//             if(i==3){
//                 continue;
//             }
//             else{
//                 System.out.println(i);
//             }
//         }
//     }
// }


//12th question
// import java.util.*;
// public class loops{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the given number:");
//         int n = sc.nextInt();
        
//         while(true){
//             if(n%10==0){
//                 continue;
//             }
//             else{
//                 System.out.println(n);
//                 n=sc.nextInt();
//             }
//         }

        

//     }
// }


//13th question
import java.util.*;
public class loops{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        boolean isPrime = true;
        for(int i =2;i<=n-1;i++){
            if(n%i==0){
                isPrime=false;
                break;
            }
        }
        if (isPrime==true){
            System.out.print("n is prime");

        }
        else{
            System.out.print("n is not prime");
        }
    }
    
}
