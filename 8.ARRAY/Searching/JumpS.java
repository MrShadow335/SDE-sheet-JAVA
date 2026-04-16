public class JumpS {
    public static int JumpSearch(int arr[], int target){
        int n = arr.length;
        int step = (int)(Math.sqrt(n));
        int prev = 0;
        while(arr[Math.min(step,n) -1] < target){
            prev = step;
            step += (int) (Math.sqrt(n));
            if(prev >= n){
                return -1;
            }
        }
        for(int i = prev;i<Math.min(step, n);i++){
            if(arr[i]==target){
                return i;
            }
            
        }
        return -1;
    }
    public static void main (String args[]){
        int arr[] = {1,3,4,5,9,11,13,15};
        int target = 9;
        int result = JumpSearch(arr, target);
        System.out.println(result);
    }
}