import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        int n = stdIn.nextInt();
        
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        
        System.out.println(result);
    }
}