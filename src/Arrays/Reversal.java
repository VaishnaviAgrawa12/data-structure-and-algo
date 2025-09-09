package Arrays;

//Array Reversal is a fundamental operation that reverses the order of elements in an array, turning the first element into the last and vice versa. It is often used as a building block in many array transformation algorithms.
//
//To reverse the array, swap elements from both ends moving toward the center until all elements are reversed in place.
//
//Reverse-an-Array-by-Swapping-Elements-1.webp
public class Reversal {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {10, 20, 30, 40};
        int[] arr3 = {7};

        // Print before reversing
        System.out.println("Before reversing:");
        printArray(arr1);
        printArray(arr2);
        printArray(arr3);

        // Call reverse method
        reverseArray(arr1);
        reverseArray(arr2);
        reverseArray(arr3);

        // Print after reversing
        System.out.println("\nAfter reversing:");
        printArray(arr1);
        printArray(arr2);
        printArray(arr3);
    }

    static void reverseArray(int[] arr){

        int left = 0;
        int right = arr.length-1;

        while(left<right){

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left ++;

            right--;
        }
    }
    static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
