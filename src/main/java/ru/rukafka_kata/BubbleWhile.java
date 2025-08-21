package ru.rukafka_kata;

import java.util.Arrays;

public class BubbleWhile {
    public static void main(String[] args) {
        int[] arr = {1, 4, 71, 150, 11, 33, 8, 9, 3, 91, 68, 44, 77, 12, 51};

        boolean flag = false;

        int count = 0;

        while (!flag) {
            flag = true;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    flag = false;
                    count++;
                }
            }
        }
        System.out.println("count: " + count);
        System.out.println(Arrays.toString(arr));
    }
}
