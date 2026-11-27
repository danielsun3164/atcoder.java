package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB23 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] x = new int[n], y = new int[n];
			IntStream.range(0, n).forEach(i -> {
				x[i] = scanner.nextInt();
				y[i] = scanner.nextInt();
			});
			Data[][] dp = new Data[1 << n][n];
			Queue<QueueData> que = new ArrayDeque<>();
			IntStream.range(0, n).forEach(i -> {
				dp[1 << i][i] = new Data(0.0d, i);
				que.add(new QueueData(1 << i, i));
			});
			while (!que.isEmpty()) {
				QueueData now = que.poll();
				IntStream.range(0, n).filter(i -> 0 == (now.bit & (1 << i))).forEach(i -> {
					double nd = Math.hypot(x[now.i] - x[i], y[now.i] - y[i]);
					if ((null == dp[now.bit | (1 << i)][i])
							|| (dp[now.bit | (1 << i)][i].d > dp[now.bit][now.i].d + nd)) {
						dp[now.bit | (1 << i)][i] = new Data(dp[now.bit][now.i].d + nd, dp[now.bit][now.i].s);
						que.add(new QueueData(now.bit | (1 << i), i));
					}
				});
			}
			System.out.println(IntStream.range(0, n)
					.mapToDouble(i -> dp[(1 << n) - 1][i].d + Math.hypot(x[i] - x[dp[(1 << n) - 1][i].s], y[i] - y[dp[(1 << n) - 1][i].s]))
					.min().getAsDouble());
		}
	}

	/**
	 * d,sを格納するクラス
	 */
	private static class Data {
		double d;
		int s;

		Data(double d, int s) {
			this.d = d;
			this.s = s;
		}
	}

	/**
	 * bit,iを格納するクラス
	 */
	private static class QueueData {
		int bit, i;

		QueueData(int bit, int i) {
			this.bit = bit;
			this.i = i;
		}
	}
}
