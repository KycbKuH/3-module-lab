package com.example.task12;

public class Task12Main {
    public static void main(String[] args) {

        int[] arr = {9, 11, 7, 8};
        selectionSort(arr);
        System.out.println(java.util.Arrays.toString(arr));

    }

    static void selectionSort(int[] arr)
    {

        if (arr == null || arr.length == 0) return;

        for (int i = 0; i < arr.length - 1; i++)
        {
            int minIndex = i;
            for (int k = i + 1; k < arr.length; k++)
            {
                if (arr[k] < arr[minIndex]) {minIndex = k;}
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
}