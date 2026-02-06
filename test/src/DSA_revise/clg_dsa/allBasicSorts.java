package DSA_revise.clg_dsa;

import java.util.Arrays;

public class allBasicSorts {

    public static void swap(int[] arr, int a ,int b){
        int t = arr[a];
        arr[a]=arr[b];
        arr[b]=t;
    }

    public static void main(String[] args) {
        int[]arr = new int[]{10,9,7,3,6,8,4,3,1,2,5};
        System.out.println("Array before sort");
        System.out.println(Arrays.toString(arr));
        selectionSort(arr);
        System.out.println("Sorted array: ");
        System.out.println(Arrays.toString(arr));
    }

    private static void selectionSort(int[]arr){
        for(int i =0;i< arr.length-1;i++){
            int min = i;
            for(int j =i+1;j< arr.length;j++){
                if(arr[min]>arr[j])
                    min = j;
            }
            swap(arr,min,i);
        }
    }
    private static void insertionSort(int[]arr){
        for(int i =1;i<arr.length;i++){
            int j = i-1;
            int t = arr[i];
            while (j>=0 && arr[j]>t){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = t;
        }
    }
    private static void bubbleSort(int[]arr){
        for(int i =0;i<arr.length-1;i++){
            for(int j =0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    swap(arr,j,j+1);
                }
            }
        }
    }
}
