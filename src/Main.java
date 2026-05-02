import java.util.Scanner;

public class Main {


    public static boolean checkAnagram(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) return false;

        char[] first = firstWord.toCharArray();
        char[] second = secondWord.toCharArray();

        sortChars(first);
        sortChars(second);

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) return false;
        }
        return true;
    }

    public static void sortChars(char[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    public static int findKth(int[] arr, int k) {
        sortNums(arr);
        return arr[k - 1];
    }

    public static void sortNums(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }


    public static int findMedian(int[] arr) {
        sortNums(arr);
        return arr[arr.length / 2];
    }


    public static int findMinCapacity(int[] weights, int days) {
        int left = max(weights);
        int right = sum(weights);

        while (left < right) {
            int mid = (left + right) / 2;

            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static boolean canShip(int[] weights, int days, int cap) {
        int usedDays = 1;
        int load = 0;

        for (int w : weights) {
            if (load + w > cap) {
                usedDays++;
                load = 0;
            }
            load += w;
        }
        return usedDays <= days;
    }

    public static int max(int[] arr) {
        int m = arr[0];
        for (int x : arr) if (x > m) m = x;
        return m;
    }

    public static int sum(int[] arr) {
        int s = 0;
        for (int x : arr) s += x;
        return s;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //1
        String w1 = input.nextLine();
        String w2 = input.nextLine();
        System.out.println(checkAnagram(w1, w2) ? "YES" : "NO");

        //2
        int n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = input.nextInt();
        int k = input.nextInt();
        System.out.println(findKth(arr, k));

        //3
        int m = input.nextInt();
        int[] arr2 = new int[m];
        for (int i = 0; i < m; i++) arr2[i] = input.nextInt();
        System.out.println(findMedian(arr2));

        //4
        int size = input.nextInt();
        int[] weights = new int[size];
        for (int i = 0; i < size; i++) weights[i] = input.nextInt();
        int days = input.nextInt();
        System.out.println(findMinCapacity(weights, days));
    }
}