package other.tessoku_book;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemB17 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] h = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[] dp = new int[n], prev = new int[n];
			dp[0] = 0;
			prev[0] = -1;
			dp[1] = Math.abs(h[1] - h[0]);
			prev[1] = 0;
			IntStream.range(2, n).forEach(i -> {
				if (dp[i - 1] + Math.abs(h[i] - h[i - 1]) < dp[i - 2] + Math.abs(h[i] - h[i - 2])) {
					dp[i] = dp[i - 1] + Math.abs(h[i] - h[i - 1]);
					prev[i] = i - 1;
				} else {
					dp[i] = dp[i - 2] + Math.abs(h[i] - h[i - 2]);
					prev[i] = i - 2;
				}
			});
			List<Integer> answer = new ArrayList<>();
			int now = n - 1;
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
