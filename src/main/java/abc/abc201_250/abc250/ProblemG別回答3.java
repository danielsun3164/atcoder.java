package abc.abc201_250.abc250;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

import ac_library.LazySegTree;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc250/editorial/3951 の実装<br/>
 * https://atcoder.jp/contests/abc250/submissions/48954265 にも参考
 */
public class ProblemG別回答3 {

	/** 最大値 */
	private static final int INF = Integer.MAX_VALUE >> 1;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] p = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong()).toArray();
			int[] index = IntStream.range(0, n).boxed().sorted((a, b) -> Long.compare(p[b], p[a]))
					.mapToInt(Integer::intValue).toArray();
			// init[k] : k - 2|I∩[k]| (1-indexed)
			Integer[] init = IntStream.rangeClosed(1, 2 * n).boxed().toArray(Integer[]::new);
			LazySegTree<Integer, Integer> seg = new LazySegTree<>(init, (a, b) -> Math.min(a, b), INF, (f, x) -> f + x,
					(f, g) -> f + g, 0);
			long answer = 0;
			for (int i : index) {
				if (seg.prod(2 * i + 1, 2 * n) >= 2) {
					answer += p[i];
					seg.apply(2 * i + 1, 2 * n, -2);
				}
				if (seg.prod(2 * i, 2 * n) >= 2) {
					answer += p[i];
					seg.apply(2 * i, 2 * n, -2);
				}
			}
			System.out.println(answer - Arrays.stream(p).sum());
		}
	}
}
