package awc.awc0001_0050.awc0003;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemE {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			long[] w = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong()).boxed()
					.sorted(Comparator.reverseOrder()).mapToLong(Long::longValue).toArray(),
					c = IntStream.range(0, m).mapToLong(_ -> scanner.nextLong()).boxed()
							.sorted(Comparator.reverseOrder()).mapToLong(Long::longValue).toArray();
			if ((w[0] > c[0]) || (Arrays.stream(w).sum() > Arrays.stream(c).sum())) {
				System.out.println("No");
				return;
			}
			long[] loads = new long[m];
			Arrays.fill(loads, 0L);
			System.out.println(check(w, c, loads, 0) ? "Yes" : "No");
		}
	}

	/**
	 * すべての荷物をトラックに積むことが可能かをチェックする
	 *
	 * @param w     荷物の重さの配列
	 * @param c     トラックの積載量の配列
	 * @param loads 今のトラックの積載荷物の重さの配列
	 * @param now   今チェック対象の荷物番号
	 * @return すべての荷物をトラックに積むことが可能か
	 */
	private static boolean check(long[] w, long[] c, long[] loads, int now) {
		int n = w.length, m = c.length;
		if (now == n) {
			return true;
		}
		for (int j = 0; j < m; j++) {
			if (loads[j] + w[now] <= c[j]) {
				loads[j] += w[now];
				if (check(w, c, loads, now + 1)) {
					return true;
				}
				loads[j] -= w[now];
			}
		}
		return false;
	}
}
