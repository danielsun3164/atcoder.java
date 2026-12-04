package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA18 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), s = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[][] dp = new int[2][s + 1];
			IntStream.range(0, 2).forEach(i -> Arrays.fill(dp[i], 0));
			dp[0][0] = 1;
			IntStream.range(0, n).forEach(i -> IntStream.rangeClosed(0, s)
					.forEach(j -> dp[(i + 1) & 1][j] = dp[i & 1][j] + ((j >= a[i]) ? dp[i & 1][j - a[i]] : 0)));
			System.out.println((dp[n & 1][s] > 0) ? "Yes" : "No");
		}
	}
}
