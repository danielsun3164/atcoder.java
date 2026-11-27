package other.tessoku_book;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemA17 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = new int[n], b = new int[n];
			IntStream.range(1, n).forEach(i -> a[i] = scanner.nextInt());
			IntStream.range(2, n).forEach(i -> b[i] = scanner.nextInt());
			int[] dp = new int[n], prev = new int[n];
			dp[0] = 0;
			prev[0] = -1;
			dp[1] = a[1];
			prev[1] = 0;
			IntStream.range(2, n).forEach(i -> {
				if (dp[i - 1] + a[i] < dp[i - 2] + b[i]) {
					dp[i] = dp[i - 1] + a[i];
					prev[i] = i - 1;
				} else {
					dp[i] = dp[i - 2] + b[i];
					prev[i] = i - 2;
				}
			});
			List<Integer> answer = new ArrayList<>();
			answer.add(n);
			int now = prev[n - 1];
			while (-1 != now) {
				answer.add(now + 1);
				now = prev[now];
			}
			Collections.reverse(answer);
			System.out.println(answer.size());
			System.out.println(answer.stream().map(String::valueOf).collect(Collectors.joining(" ")));
		}
	}
}
