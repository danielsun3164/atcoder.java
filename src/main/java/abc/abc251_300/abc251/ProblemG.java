package abc.abc251_300.abc251;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc251/editorial/3961 の実装
 */
public class ProblemG {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] x = new long[n + 1], y = new long[n + 1];
			IntStream.range(0, n).forEach(i -> {
				x[i] = scanner.nextLong();
				y[i] = scanner.nextLong();
			});
			x[n] = x[0];
			y[n] = y[0];
			int m = scanner.nextInt();
			long[] u = new long[m], v = new long[m];
			IntStream.range(0, m).forEach(i -> {
				u[i] = scanner.nextLong();
				v[i] = scanner.nextLong();
			});
			long[] q1 = new long[n], q2 = new long[n], r = new long[n];
			IntStream.range(0, n).forEach(i -> {
				q1[i] = x[i + 1] - x[i];
				q2[i] = y[i + 1] - y[i];
				r[i] = IntStream.range(0, m).mapToLong(j -> cross(q1[i], q2[i], x[i] + u[j], y[i] + v[j])).max()
						.getAsLong();
			});
			int q = scanner.nextInt();
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				long a = scanner.nextLong(), b = scanner.nextLong();
				boolean answer = true;
				for (int i = 0; i < n; i++) {
					if (cross(q1[i], q2[i], a, b) < r[i]) {
						answer = false;
						break;
					}
				}
				sb.append(answer ? "Yes" : "No").append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * 外積を計算する
	 *
	 * @param x1
	 * @param y1
	 * @param x2
	 * @param y2
	 * @return 外積
	 */
	private static long cross(long x1, long y1, long x2, long y2) {
		return x1 * y2 - x2 * y1;
	}
}
