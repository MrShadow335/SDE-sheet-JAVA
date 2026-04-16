public class BinaryS{
    public static int BinarySearch(int arr[], int key){
        int low = 0;
        int high = arr.length - 1;
        int mid = (low + high) / 2;
        for(int i =0;i<=arr.length-1;i++){
            if(arr[mid] == key){
                return mid;

            }
            else if(arr[mid] > key){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        } 
        return - 1;
    }
    public static void main(String args[]){
        int arr[] = {1,3,4,5,9,11,13,15};
        int key = 4;
        int result = BinarySearch(arr, key);
        System.out.println(result);
    }
}