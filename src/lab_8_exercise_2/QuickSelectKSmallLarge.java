/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        07/12/2026
 */
package lab_8_exercise_2;
import java.util.Scanner;
public class QuickSelectKSmallLarge {
    // Partition the array around the pivot.
    public static int partition(int[] arr, int low, int high) {
        // Select the last element as pivot.
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            // Move smaller elements to the left.
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // Move the pivot to its correct position.
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
    // Find the element at the target index.
    public static int quickSelect(int[] arr, int low,
                                  int high, int targetIndex) {
        while (low <= high) {
            int pivotIndex = partition(arr, low, high);
            // Check if the target element is found.
            if (pivotIndex == targetIndex) {
                return arr[pivotIndex];
            }
            // Search the left side.
            else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            }
            // Search the right side.
            else {
                low = pivotIndex + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        System.out.print("Enter k: ");
        int k = input.nextInt();
        // Check if k is valid.
        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");
        } else {
            // Calculate target indexes.
            int smallestIndex = k - 1;
            int largestIndex = n - k;
            // Create separate copies of the array.
            int[] smallestArray = arr.clone();
            int[] largestArray = arr.clone();
            int kthSmallest = quickSelect(
                    smallestArray, 0, n - 1, smallestIndex
            );
            int kthLargest = quickSelect(
                    largestArray, 0, n - 1, largestIndex
            );
            System.out.println("\n--- Results ---");
            System.out.println(k + "th smallest element: " + kthSmallest);
            System.out.println(k + "th largest element: " + kthLargest);
        }
        input.close();
    }
}
