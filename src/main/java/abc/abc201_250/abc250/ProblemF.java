package abc.abc201_250.abc250;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3928 の実装
 */
public class ProblemF {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[][] pts = new long[n][];
			IntStream.range(0, n)
					.forEach(i -> pts[i] = IntStream.range(0, 2).mapToLong(_ -> scanner.nextLong()).toArray());
			long s = IntStream.range(2, n).mapToLong(i -> Math.abs(crs(minus(pts[i - 1], pts[0]), minus(pts[i], pts[0]))))
					.sum();
			long answer = Long.MAX_VALUE >> 1, e = 0;
			int q = 1;
			for (int p = 0; p < n; p++) {
				while (4 * e < s) {
					e += Math.abs(crs(minus(pts[q], pts[p]), minus(pts[(q + 1) % n], pts[p])));
					q = (q + 1) % n;
					answer = Math.min(answer, Math.abs(4 * e - s));
				}
				e -= Math.abs(crs(minus(pts[p], pts[q]), minus(pts[(p + 1) % n], pts[q])));
				answer = Math.min(answer, Math.abs(4 * e - s));
			}
			System.out.println(answer);
		}
	}

	/**
	 * p1-p2を計算する
	 *
	 * @param p1
	 * @param p2
	 * @return p1-p2
	 */
	private static long[] minus(long[] p1, long[] p2) {
		return new long[] { p1[0] - p2[0], p1[1] - p2[1] };
	}

	/**
	 * p1とp2の外積を求める
	 *
	 * @param p1
	 * @param p2
	 * @return p1とp2の外積
	 */
	private static long crs(long[] p1, long[] p2) {
		return p1[0] * p2[1] - p1[1] * p2[0];
	}
}
