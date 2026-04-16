public class Operators {
    //1.
    // public static void main(String args[]){
    //     int num = 8;
    //     if(num%2==0){
    //         System.out.println("even");
    //     }
    //     else{
    //         System.out.println("ODd");
    //     }
    // }

    // public static void main(String args[]){
    //     int principal = 5000;
    //     int rate =  5;
    //     int time = 5;
    //     int SI = (principal*rate*time)/100;
    //     System.out.println(SI);
    // }
    

    public static void main(String args[]){
        int a = 10, b = 25, c = 15;
        int max = (a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
        System.out.println(max);
    }
}
