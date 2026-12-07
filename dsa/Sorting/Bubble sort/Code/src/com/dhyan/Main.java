package com.dhyan;
//bubble sort
import java.util.Arrays;

public class Main {
    public static void main (String[] args){
        int [] arr  = {1,9,8,4,7,3,5};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr){
        boolean Swapped ;
        // run the steps n-1 times
        for (int i = 0 ; i < arr.length ; i++){
            Swapped= false ;
            // for each step max item will come at last respective index
            for (int j = 1 ; j < arr.length - i ; j++ ){
                //swap if the item is smaller than the previous item
                if ( arr[j] < arr[j-1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp ;
                    Swapped = true;
                }
            }

            // if you did not swap for a particular value of i , it means the array is sorted then stop the program
            if(!Swapped){
                break;
            }
        }
    }
}
