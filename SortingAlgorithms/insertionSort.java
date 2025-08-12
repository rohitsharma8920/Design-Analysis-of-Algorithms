package SortingAlgorithms;
import java.util.*;
public class insertionSort {
    public static void main(String[] args) {
        int [] arr = {23,4,43,1,8};
        System.out.println(arr);
        for(int i = 1 ; i<arr.length;i++){
            int key = arr[i];
            int j = i-1 ;

            while(j>=0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        System.out.println(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
