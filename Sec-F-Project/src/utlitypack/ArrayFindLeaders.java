package classesandobjects;

public class ArrayFindLeaders {
    public static void main(String[] args) {
        int[] arr = { 6, 1, 2, 4, 5, 3 };
        System.out.println(java.util.Arrays.toString(arr));
        System.out.println("Leader:" + arr[arr.length - 1]);
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > arr[i + 1]) {
                System.out.println("Leader:" + arr[i]);
            }
        }
    }
}
