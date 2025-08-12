package SortingAlgorithms;
import java.util.*;
public class selectionSort{
public static void main (String[]args){
    int [] arr = {1,23,234,2,7};

    for (int i = 0 ; i<arr.length;i++){
        int minIdx = i;
        for(int j = i+1;j<arr.length;j++){
            if(arr[j] < arr[minIdx]){
                minIdx = j;
            }

        }
        int temp = arr[i];
        arr[i] = arr[minIdx];
        arr[minIdx] = temp;

    }
    System.out.println(Arrays.toString(arr));

}
}