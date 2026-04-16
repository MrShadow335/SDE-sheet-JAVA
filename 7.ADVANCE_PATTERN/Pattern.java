public class Pattern {
    //1.Problem
    // public static void hollow_rectangle(int tot_rows,int tot_cols){
    //     for(int i=1;i<=tot_rows;i++){
    //         for(int j=1;j<=tot_cols;j++){
    //             if(i==1 || i==tot_rows ||j==1 ||j==tot_cols){
    //                 System.out.print("*");
    //             }
    //             else{
    //                 System.out.print(" ");
    //             }
    //         }
    //         System.out.println(" ");
    //     }
    // }


    //2.problem
    // public static void Inverted_pyramids(int n){
    //     for(int i =1;i<=n;i++){
    //         for(int j =1;j<=n-i;j++){
    //             System.out.print(" ");
    //         }
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }


    //3.INVERTED HALF PYRAMID WITH NUMBERS
    // public static void Pyramid(int n){
    //     //for 1st line 
    //     for(int k=1;k<=5;k++){
    //         System.out.print(k);
    //     }    
    //     System.out.println();
    //     for(int i =1;i<=n-1;i++){
    //         for(int j =1;j<=5-i;j++){
    //             System.out.print(j);    
    //         }
    //         System.out.println();    
    //     }
    // }



    //4th programme
    // public static void Floyds_Triangle(int n){
    //     int a=1;
    //     for(int i =1;i<=n;i++){
    //         for(int j=1;j<=i;j++){
    //             System.out.print(a +" ");
    //             a++;
    //         }
    //         System.out.println();
    //     }
    // }



    //5th programme
    // public static void Triangle_01(int n){
    //     for(int i=1;i<=n;i++){
    //         for(int j=1;j<=i;j++){
    //             if((i+j)%2==0){
    //                 System.out.print("1");
    //             }
    //             else{
    //                 System.out.print("0");
    //             }
    //         }
    //         System.out.println();
    //     }
    //  }


    //6th programme
    // public static void Butterfly(int n){
    //     //1st half
    //     for(int i =1;i<=n;i++){
    //         //Stars
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         //Spaces
    //         for(int j =1;j<=2*(n-i);j++){
    //             System.out.print(" ");
    //         }
    //         //Stars
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();    
    //     }
    //     //2nd half
    //     for(int i=n;i>=1;i--){
    //         //Stars
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         //Spaces
    //         for(int j =1;j<=2*(n-i);j++){
    //             System.out.print(" ");
    //         }
    //         //Stars
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }



    //7th programme
    // public static void Solid_rhombus(int n){
    //     for(int i=1;i<=n;i++){
    //         for(int j=1;j<=n-i;j++){
    //             System.out.print(" ");

    //         }
    //         for(int j=1;j<=n;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }



    //8th programme
    // public static void hollow_rhombus(int n){
    //     for(int i =1;i<=n;i++){
    //         //spaces
    //         for(int j=1;j<=n-i;j++){
    //             System.out.print(" ");
    //         }
    //         //hollow rectangle
    //         for(int j=1;j<=n;j++){
    //             if(i==1 || i==n || j==1||j==n){
    //                 System.out.print("*");
    //             }
    //             else{
    //                 System.out.print(" "); 
    //             }
    //         }
    //         System.out.println();
    //     }
    // }



    //9th programme
    public static void diamond(int n){
        for(int i=1;i<=n;i++){
            //Spaces
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }
            //Stars
            for(int j=1;j<=(2*i)-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
        //Spaces
        for(int j=1;j<=(n-i);j++){
            System.out.print(" ");
        }
        //Stars
        for(int j=1;j<=(2*i)-1;j++){
            System.out.print("*");
        }
        System.out.println();
    }
    }

    public static void main(String args[]){
    //hollow_rectangle(4,5);
    //Inverted_pyramids(4);
    //Pyramid(5); 
    //Floyds_Triangle(5);
    //Triangle_01(5);
    //Butterfly(4);
    //Solid_rhombus(5);
    //hollow_rhombus(5);
    diamond(4);
    
}
    
}
