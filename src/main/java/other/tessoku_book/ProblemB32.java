package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB32 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] a = IntStream.range(0, k).map(i -> scanner.nextInt()).toArray();
			boolean[] dp = new boolean[n + 1];
			IntStream.rangeClosed(0, n).forEach(
					i -> dp[i] = (0L == IntStream.range(0, k).filter(j -> (i >= a[j]) && (dp[i - a[j]])).count()));
			System.out.println(dp[n] ? "Second" : "First");
		}
	}
}
