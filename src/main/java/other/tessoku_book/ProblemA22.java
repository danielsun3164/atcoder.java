package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA22 {

	/** Aで進むスコア */
	private static final int A_SCORE = 100;
	/** Bで進むスコア */
	private static final int B_SCORE = 150;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n - 1).map(i -> scanner.nextInt() - 1).toArray(),
					b = IntStream.range(0, n - 1).map(i -> scanner.nextInt() - 1).toArray();
			int[] dp = new int[n];
			Arrays.fill(dp, 0);
			IntStream.range(0, n - 1).filter(i -> (0 == i) || (dp[i] > 0)).forEach(i -> {
				dp[a[i]] = Math.max(dp[a[i]], dp[i] + A_SCORE);
				dp[b[i]] = Math.max(dp[b[i]], dp[i] + B_SCORE);
			});
			System.out.println(dp[n - 1]);
		}
	}
}
