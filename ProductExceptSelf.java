
import java.util.Scanner;
import java.util.Arrays;

public class ProductExceptSelf {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[n];
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int left = 1;

        for (int i = 0; i < n; i++) {
            result[i] = left;
            left = left * a[i];
        }

        int right = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * right;
            right = right * a[i];
        }

        System.out.println(Arrays.toString(result));
    }
}
