package kz.kaznu.nursultan;


public class MainApp {
    public static void main(String[] args) {
        System.out.println(sumOfPositiveElements());
        fillAndPrintChars(4);
        int[][] arr1 = new int[4][4];
        nullifyDiagonal(arr1);
        int[][] arr2 = {{1, 2, 3}, {1, 2, 3}};
        System.out.println(findMax(arr2));
        // Этот метод печатания нужен только чтобы между верхним и нижним методами было место
        System.out.println();
        System.out.println(countAndSum2Row(arr2));
    }


    public static int countAndSum2Row(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (i == 1) {
                    sum += arr[i][j];
                }
                if (arr.length == 1) {
                    return -1;
                }
            }
        }

        return sum;
    }


    public static int findMax(int[][] arr) {
        int max = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        return max;
    }


    public static void nullifyDiagonal(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = 1;
                if (i == j) {
                    arr[i][j] = 0;
                }
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }


    public static void fillAndPrintChars(int size) {
        char[][] arr = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                arr[i][j] = '*';
            }

        }
        System.out.println();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }


    public static int  sumOfPositiveElements() {
        int[][] arr2D = {{-1, -9, 2, 4, 10}, {1, 4, 0, -4}};
        int sum = 0;
        for (int i = 0; i < arr2D.length; i++) {
            for (int j = 0; j < arr2D[i].length; j++) {
                if (arr2D[i][j] > 0) {
                    sum += arr2D[i][j];
                }
            }
        }
        return sum;
    }


}
