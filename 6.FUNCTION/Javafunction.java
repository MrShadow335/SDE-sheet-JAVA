import java.util.*;
public class javafunction{
   // 1.. // public static void CalculateSum(int num1,int num2){
    // int sum = num1 + num2;
    //     System.out.println(sum);
    // }

    //2. Swap two numbers 
    // public static void SwapNumber(int a , int b){
    //     int temp;
    //     temp = a;
    //     a = b;
    //     b = temp;
    //     System.out.println("a:"+a);
    //     System.out.println("b:"+b);
    // }


    //3.product of a and b
    // public static int product(int a , int b){
    //     int prod = a*b;
    //     return prod;
    // }


    //4.Factoriial
    // public static int fact(int n){
    //     int fact = 1;
    //     for(int i=1;i<=n;i++ ){
    //         fact = fact*i;
    //     }
    //     return fact;
    // }


    //5.sum of 2 number
    // public static int CalcSum(int a, int b){
    //     return a+b;
    // }
        

    //6.Prime number
    // public static boolean isPrime(int a){
    //     if(a==2){
    //         return true;
    //     }
    //     boolean isPrime=true;
    //     for(int i =2;i<=a-1;i++){
    //         if( a%i==0){
    //             isPrime=false;
    //             break;
    //         }
    //     }
    //     return isPrime;
    // }
 
    
    //OPTIMISED WAY
    // public static boolean isPrime(int a){
    //     boolean isPrime=true;
    //     if(a==2){
    //         return true;
    //     }

    //     for(int i =2;i<=Math.sqrt(a);i++){
    //         if(a%i==0){
    //             isPrime=false;
    //             break;
    //         }
    //     }
    //     return isPrime;
    // }


    //7.Prime in range 
    // public static boolean isPrime(int a){
    //     boolean isPrime = true;
    //     if(a==2){
    //         return true;
    //     }
    //     for(int i = 2;i<=Math.sqrt(a);i++){
    //         if(a%i==0){
    //             isPrime= false;
    //             break;
    //         }
    //     }
    //     return isPrime;
    // }
    // public static void primeinrange(int a){
    //     for(int i = 2;i<=a;i++){
    //         if(isPrime(i)){
    //             System.out.println(i+" ");
    //         }
    //     }
    //     System.out.println();--------
    // }
    

    //8.Binary to Decimal Conversion
// public static void bintoDec(int binnum){
//     int Mynum=binnum;
//     int pow= 0;
//     int decNum= 0;
//     while(binnum>0){
//         int lastDigit=binnum/10;
//         decNum=decNum+(lastDigit*(int)Math.pow(2,pow));
//         pow++;
//         binnum=binnum/10;

//     }
//     System.out.println("decimal of "+Mynum +": "+decNum);
// }


//9.Decimal to Binary Conversion
public static void decToBin(int n){
    int myNum=n;
    int pow = 0;
    int binNum = 0;
    while (n>0){
        int rem = n%2;
        binNum=binNum+(rem*(int)Math.pow(10,pow));
        pow++;
        n=n/2;
    }
    System.out.println("binary form of"+myNum+"="+binNum);
}
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a number:");
        // int a=sc.nextInt();
        decToBin(25);
        
        
        
    }
}