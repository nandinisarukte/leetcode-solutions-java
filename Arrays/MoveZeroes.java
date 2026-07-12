public class MoveZeroes {

    // Function to swap two elements
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Function to move all zeroes to the end
    public static void moveZeroes(int[] arr) {

        int j = -1;

        // Find the index of the first zero
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                j = i;
                break;
            }
        }

        // If there are no zeroes, return
        if (j == -1) {
            return;
        }

        // Move non-zero elements forward
        for (int i = j + 1; i < arr.length; i++) {
            if (arr[i] != 0) {
                swap(arr, i, j);
                j++;
            }
        }
    }

    // Function to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void main(String[] args) {

        int[] arr = {1, 0, 2, 3, 2, 0, 0, 4, 5, 1};

        System.out.println("Before Moving Zeroes:");
        printArray(arr);

        moveZeroes(arr);

        System.out.println("\nAfter Moving Zeroes:");
        printArray(arr);
    }
}