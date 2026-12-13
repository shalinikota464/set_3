
import java.util.Scanner;

public class RotatedSearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int low = 0, high = n - 1;
        int result = -1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (a[mid] == target) {
                result = mid;
                break;
            }

            if (a[low] <= a[mid]) {

                if (target >= a[low] && target < a[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }

            } else {

                if (target > a[mid] && target <= a[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        System.out.println(result);
    }
}
