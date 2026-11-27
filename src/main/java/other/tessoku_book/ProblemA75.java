package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA75 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Data[] datas = IntStream.range(0, n).mapToObj(_ -> new Data(scanner.nextInt(), scanner.nextInt()))
					.sorted((a, b) -> Integer.compare(a.d, b.d)).toArray(Data[]::new);
			int dMax = datas[n - 1].d;
			int[][] dp = new int[2][dMax + 1];
			Arrays.fill(dp[0], -1);
			dp[0][0] = 0;
			IntStream.range(0, n).forEach(i -> {
				dp[(i + 1) & 1] = dp[i & 1].clone();
				IntStream.rangeClosed(0, datas[i].d - datas[i].t).filter(j -> dp[i & 1][j] != -1)
						.forEach(j -> dp[(i + 1) & 1][j + datas[i].t] = Math.max(dp[(i + 1) & 1][j + datas[i].t],
								dp[i & 1][j] + 1));
			});
			System.out.println(IntStream.rangeClosed(0, dMax).map(i -> dp[n & 1][i]).max().getAsInt());
		}
	}

	/**
	 * tとdを格納するクラス
	 */
	private static class Data {
		int t, d;

		Data(int t, int d) {
			this.t = t;
			this.d = d;
		}
	}
}
