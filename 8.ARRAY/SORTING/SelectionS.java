public class SelectionS{
    public static void SelectionSort(int arr[]){
        int n = arr.length;
        for(int i = 0;i<=n-1;i++){
            int min = i;
            for(int j = i+1;j<=n-1;j++){
                if(arr[j]<arr[min]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        for(int k = 0;k<= n-1;k++){
            System.out.println(arr[k]);
        }
    }
    public static void main(String args[]){
        int arr[] = {1,5,3,7,5,9,6};
        SelectionSort(arr);
    }
}