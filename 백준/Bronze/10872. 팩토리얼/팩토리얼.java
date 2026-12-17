import java.util.Scanner;
/**
 * 0보다 크거나 같은 정수 N이 주어진다. 이때, N!을 출력하는 프로그램을 작성하시오.
 *  사용자가 n 의 값을 입력 받아야함.
 *  팩토리얼이란. 해당 수 까지 1 부터 n 까지의 수를 곱하는 것 [반복문]
 *  그렇다면 for을 사용하여 n 까지의 숫자를 범위로 잡고 모두 곱하면 된다.
 */
public class Main {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        int n = stdIn.nextInt();

        int result = 1;
        if (n <= 0) {
            System.out.println(result);
        } else {
            for (int i = 1; i <= n; i++) {
                result *= i;
            }

            System.out.println(result);
        }
    }
}