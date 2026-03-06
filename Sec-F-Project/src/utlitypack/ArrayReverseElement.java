
/*
Date : 31-01-26
Reversing array using 2 pointer(SWAP)
*/
import java.util.Arrays;
public class ArrayReverseElement {
   Arrays.toString(array1));
        // reverse using swap
        int start, end;
        for (start = 0, end = array1.length - 1; start < end; start++, end--) {
            // swap using temp
            int temp = array1[start];
            array1[start] = array1[end];
            array1[end] = temp;
        }
        System.out.println("Reverse Array:" + Arrays.toString(array1));
    }
}
