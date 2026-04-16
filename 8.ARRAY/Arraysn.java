public class Arraysn {
    // public static int reverse(int numbers[]){
    //     int first=0;
    //     int last=numbers.length-1;
    //     while(first<last){
    //         int temp=numbers[last];
    //         numbers[last] = numbers[first];
    //         numbers[first] = temp;
    //         first++;
    //         last--;
    //     }
    //     return -1;
    // }


    //PAIRS IN AN ARRAY
    public static int printPairs(int numbers[]){
        int totalPairs =0;
        for(int i =0;i<numbers.length;i++){
        int curr =numbers[i];
            for(int j=i+1;j<numbers.length;j++){
                System.out.print("(" + curr + ","+ numbers[j] +")");
                totalPairs++;
        }
        System.out.println();
    }
    return totalPairs;

}

    public static void main(String args[]){
        int numbers[]={2,4,6,8,10};
        // reverse(numbers);
        // for(int i=0;i<numbers.length;i++){
        //     System.out.print(numbers[i] + " ");
        // }
        // System.out.println();

        int totalPairs =printPairs(numbers);
        System.out.print("Total Pairs = "+totalPairs);

    }
}

