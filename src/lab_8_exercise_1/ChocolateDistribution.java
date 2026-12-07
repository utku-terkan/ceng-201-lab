/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        07/12/2026
 */
package lab_8_exercise_1;
import java.util.Scanner;
import java.util.Arrays;
public class ChocolateDistribution {
    // Sort the array using Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            // Sort both halves.
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            // Merge the sorted halves.
            merge(arr, left, mid, right);
        }
    }
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        // Create temporary arrays.
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        // Copy elements into temporary arrays.
        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = left;
        // Compare elements and copy the smaller one.
        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }
        // Copy remaining elements from the left array.
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }
        // Copy remaining elements from the right array.
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;
        // Check the number of students.
        if (m <= 0 || m > n) {
            return null;
        }
        // Sort the chocolate packets.
        mergeSort(arr, 0, n - 1);
        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;
        // Check every group of m packets.
        for (int i = 0; i <= n - m; i++) {
            int difference = arr[i + m - 1] - arr[i];
            // Update the minimum difference.
            if (difference < minDifference) {
                minDifference = difference;
                startIndex = i;
            }
        }
        int[] selectedPackets = new int[m];
        // Copy the selected packets.
        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[startIndex + i];
        }
        return selectedPackets;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter total number of chocolate packets: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        // Read chocolate quantities.
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.print("Enter number of students: ");
        int m = scanner.nextInt();
        int[] selectedPackets = findMinDifference(arr, m);
        if (selectedPackets == null) {
            System.out.println("Invalid number of students.");
        } else {
            // Calculate the difference of selected packets.
            int minDifference = selectedPackets[m - 1]
                    - selectedPackets[0];
            System.out.println("\nSelected packets: "
                    + Arrays.toString(selectedPackets));
            System.out.println("Minimum difference: "
                    + minDifference);
        }
        scanner.close();
    }
}
