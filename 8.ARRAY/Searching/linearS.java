public class linearS{
    public static int LinearSearch(int arr[], int key){
        for(int i =0;i<=arr.length-1;i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] = {2,7,8,4,5,9,1,3};
        int key = 4;
        System.out.println(LinearSearch(arr,key));
    }
}