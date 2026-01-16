package h3;

import java.util.Arrays;

public class H3_main {
	
	public static void main(String[] args) {
	
	int[] data = {7, 3, 9, 1, 4, 8, 2, 6, 5};

    System.out.println("Unsortiert: " + Arrays.toString(data));

    int[] sorted = mergeSort(data);

    System.out.println("Sortiert:   " + Arrays.toString(sorted));
 }

 public static int[] mergeSort(int[] array) {

     if (array.length <= 1) {
         return array;
     }

     int middle = array.length / 2;

     int[] left = Arrays.copyOfRange(array, 0, middle);
     int[] right = Arrays.copyOfRange(array, middle, array.length);

     left = mergeSort(left);
     right = mergeSort(right);

     return merge(left, right);
 }

 private static int[] merge(int[] left, int[] right) {

     int[] result = new int[left.length + right.length];
     int i = 0, j = 0, k = 0;

     while (i < left.length && j < right.length) {
         if (left[i] <= right[j]) {
             result[k++] = left[i++];
         } else {
             result[k++] = right[j++];
         }
     }

     while (i < left.length) {
         result[k++] = left[i++];
     }

     while (j < right.length) {
         result[k++] = right[j++];
     }

     return result;
 }
}


	