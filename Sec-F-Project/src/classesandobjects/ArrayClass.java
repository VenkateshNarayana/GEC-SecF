
/*
Author :
Date   : 30-01-26

Arrays Representations and computing statistics
*/
import java.util.Arrays;

public class ArrayClass {
    public static void main(String[] args) {
        int arr1[] = new arr[]{1,2,3,4,5};
        int arr[] = { 2, 5, 6, 3, 9 };
        // find statistics
        int min, max, sum = 0;
        min = max = arr[0];
        System.out.println("Array:" + Arrays.toString(arr));
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
            sum += arr[i];
        }
        System.out.println("Max Element:" + max);
        System.out.println("Min Element:" + min);
        System.out.println("Sum of all:" + sum);
        System.out.println("Average:" + (float) sum / arr.length);
    }
}
