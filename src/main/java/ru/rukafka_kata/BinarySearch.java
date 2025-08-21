package ru.rukafka_kata;

public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {1, 3, 4, 8, 9, 11, 12, 33, 44, 51, 68, 71, 77, 91, 150};
        int target = 77;
        System.out.println(binarySearch(arr, target));
    }

    public static int binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;


        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            }

            if (arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
