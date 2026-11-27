package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA16 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = new int[n], b = new int[n];
			IntStream.range(1, n).forEach(i -> a[i] = scanner.nextInt());
			IntStream.range(2, n).forEach(i -> b[i] = scanner.nextInt());
			int[] dp = new int[n];
			dp[0] = 0;
			dp[1] = a[1];
			IntStream.range(2, n).forEach(i -> dp[i] = Math.min(dp[i - 1] + a[i], dp[i - 2] + b[i]));
			System.out.println(dp[n - 1]);
		}
	}
}
