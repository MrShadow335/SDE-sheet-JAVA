public class InterS{
    public static int InterpolationSearch(int arr[],int key){
        int low = 0;
        int high = arr.length -1 ;
        while(low<=high && key>=arr[low] && key<= arr[high]){
            int pos = low + ((key - arr[low])*(high - low)) / (arr[high] - arr[low]);
            if(arr[pos] == key){
                return pos;
            }
            else if(arr[pos] < key){
                low = pos + 1;
            }
            else{
                high = pos - 1;
            }
        }
        return - 1;
    }
    public static void main(String[] args){
        int arr[] = {1,3,4,5,9,11,13,15};
        int key = 9;
        int result = InterpolationSearch(arr, key);
        System.out.print(result);
    }
}