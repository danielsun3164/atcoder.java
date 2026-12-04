package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC09 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong()).toArray();
			long[][] dp = new long[2][n + 1];
			dp[0][0] = dp[1][0] = 0;
			IntStream.range(0, n).forEach(i -> {
				dp[1][i + 1] = dp[0][i] + a[i];
				dp[0][i + 1] = Math.max(dp[0][i], dp[1][i]);
			});
			System.out.println(Math.max(dp[0][n], dp[1][n]));
		}
	}
}
