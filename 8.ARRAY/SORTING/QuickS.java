public class QuickS {

    // Partition method
    public static int partition(int a[], int lb, int ub) {
        int pivot = a[lb];
        int start = lb;
        int end = ub;

        while (start < end) {

            while (a[start] <= pivot && start < ub) {
                start++;
            }

            while (a[end] > pivot) {
                end--;
            }

            if (start < end) {
                int temp = a[start];
                a[start] = a[end];
                a[end] = temp;
            }
        }

        // Swap pivot with end
        int temp = a[lb];
        a[lb] = a[end];
        a[end] = temp;

        return end;
    }

    // QuickSort method
    public static void quickSort(int a[], int lb, int ub) {
        if (lb < ub) {
            int loc = partition(a, lb, ub);
            quickSort(a, lb, loc - 1);
            quickSort(a, loc + 1, ub);
        }
    }

    // Main method
    public static void main(String args[]) {
        int a[] = {9, 4, 7, 3, 10, 5};
        int n = a.length;

        quickSort(a, 0, n - 1);

        System.out.println("Sorted array:");
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
