package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemB18 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), s = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			@SuppressWarnings("unchecked")
			List<Integer>[][] dp = new List[2][s + 1];
			dp[0][0] = new ArrayList<>();
			IntStream.range(0, n).forEach(i -> {
				Arrays.fill(dp[(i + 1) & 1], null);
				IntStream.rangeClosed(0, s).forEach(j -> {
					if (null != dp[i & 1][j]) {
						dp[(i + 1) & 1][j] = dp[i & 1][j];
					} else if ((j >= a[i]) && (null != dp[i & 1][j - a[i]])) {
						dp[(i + 1) & 1][j] = new ArrayList<>(dp[i & 1][j - a[i]]);
						dp[(i + 1) & 1][j].add(i);
					}
				});
			});
			if (null == dp[n & 1][s]) {
				System.out.println(-1);
			} else {
				System.out.println(dp[n & 1][s].size());
				System.out.println(
						dp[n & 1][s].stream().map(dpi -> String.valueOf(dpi + 1)).collect(Collectors.joining(" ")));
			}
		}
	}
}
