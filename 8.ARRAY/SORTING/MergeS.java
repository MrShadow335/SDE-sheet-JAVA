public class MergeS {

    // Merge Sort function
    public static void mergeSort(int arr[], int lb, int ub) {
        if (lb < ub) {
            int mid = (lb + ub) / 2;

            mergeSort(arr, lb, mid);       // Left half
            mergeSort(arr, mid + 1, ub);   // Right half
            merge(arr, lb, mid, ub);       // Merge
        }
    }

    // Merge function
    public static void merge(int arr[], int lb, int mid, int ub) {
        int i = lb;
        int j = mid + 1;
        int k = lb;

        int b[] = new int[arr.length];

        while (i <= mid && j <= ub) {
            if (arr[i] <= arr[j]) {
                b[k] = arr[i];
                i++;
            } else {
                b[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            b[k] = arr[i];
            i++;
            k++;
        }

        while (j <= ub) {
            b[k] = arr[j];
            j++;
            k++;
        }

        for (int h = lb; h <= ub; h++) {
            arr[h] = b[h];
        }
    }

    public static void main(String args[]) {
        int arr[] = {15, 5, 24, 8, 1, 3, 16, 10, 20};

        mergeSort(arr, 0, arr.length - 1);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}

