package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA32 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), a = scanner.nextInt(), b = scanner.nextInt();
			boolean[] dp = new boolean[n + 1];
			IntStream.rangeClosed(0, n).forEach(i -> {
				int count = 0;
				if ((i >= a) && (dp[i - a])) {
					count++;
				}
				if ((i >= b) && (dp[i - b])) {
					count++;
				}
				dp[i] = (0 == count);
			});
			System.out.println(dp[n] ? "Second" : "First");
		}
	}
}
