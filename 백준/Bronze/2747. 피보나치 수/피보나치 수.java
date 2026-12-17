import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        int n = stdIn.nextInt();
        int[] arr = new int[n + 1];
        arr[0] = 0;
        arr[1] = 1;

        int result = 0;
        int a = 0;
        for (int i = 2; i <= n; i++) {
            result = arr[a] + arr[a + 1];
            arr[i] = result;
            a++;
        }

        System.out.println(arr[n]);
    }
}