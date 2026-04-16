//1st question
// public class patternbasics {
//     public static void main(String args[]){
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=4;j++){
//                 System.out.print("*");
//             }
//             System.out.print("\n");
//         }
//     }
// }


//2nd question
// public class patternbasics {
//     public static void main(String args[]){
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=5-i;j++){
//                 System.out.print("*");
//             }
//             System.out.print("\n");
//         }
//     }
// }
//ALTERNATE METHOD
// public class patternbasics {
//     public static void main(String args[]){
//         int a =4;
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=a;j++){
//                 System.out.print("*");
//             }
//             a--;
//             System.out.print("\n");
//         }
//     }
// }





//3rd question
// public class patternbasics {
//     public static void main(String args[]){
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j);
//             }
//             System.out.print("\n");
//         }
//     }
// }


//4th question
public class patternbasics {
    public static void main(String args[]){
        int a=1;
        for(int i=1;i<=4;i++){
            
            for(int j=1;j<=i;j++){
                int d = a+64;
                char ch = (char)d;
                System.out.print(ch);
                a++;
            }
            System.out.print("\n");
        }
    }
}

