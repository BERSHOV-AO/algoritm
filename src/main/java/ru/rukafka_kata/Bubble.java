package ru.rukafka_kata;

import java.util.Arrays;

public class Bubble {
    public static void main(String[] args) {
        int[] arr = {1, 4, 71, 150, 11, 33, 8, 9, 3, 91, 68, 44, 77, 12, 51};
        boolean flag;
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            flag = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                    count++;
                    flag = true;
                }
            }
            if (!flag) {
                break;
            }
        }
        System.out.println("count: " + count);
        System.out.println(Arrays.toString(arr));
    }
}
