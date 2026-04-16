import java.util.*;
public class Arrays {
    //1st question
    //updating the array
    // public static void update(int marks[]){
    //     for(int i=0;i<marks.length;i++){
    //         marks[i]=marks[i] +1;
    //     }      
    // }


    //2nd question
    // public static int linearSearch(int numbers[],int key){
    //     for(int i =0;i<numbers.length;i++){
    //         if(numbers[i]==key){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }


    //3rd question
    // public static int getLargest(int numbers[]){
    //     int Largest=Integer.MIN_VALUE;
    //     for(int i=0;i<numbers.length;i++){
    //         if(Largest<numbers[i]){
    //             Largest=numbers[i];
    //         }
    //     }
    //     return Largest;
    // }
    

    //4th quetion   BINARY SEARCH
    public static int BinarySearch(int numbers[],int key){
        int start=0;
        int end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]<key){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
            
        }
        return -1;
    }
    public static void main(String args[]){
        //int marks[]={97,98,99};
        //update(marks);
        //print
        // for(int i=0;i<marks.length;i++){
        //     System.out.print(marks[i] + " ");
        // }
        // System.out.println();

        // int numbers[] = {2,4,6,8,10,12,14,16};
        // int key = 10;
        // int index=linearSearch(numbers ,key);
        // if(index==-1){
        //     System.out.print("NOT FOUND");
        // }
        // else{
        //     System.out.print("FOUND AT INDEX : " + index);
        // }

        // int numbers[]={1,2,6,3,5};
        // int largest=getLargest(numbers);
        // System.out.print("Largest no is: " + largest);

        int numbers[]={2,4,6,8,10,12,14};
        int key = 10;
        System.out.println("index for key is:" + BinarySearch(numbers,key));
    }
}
