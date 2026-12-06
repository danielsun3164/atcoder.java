package abc.abc201_250.abc249;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc249/editorial/3791 の実装<br/>
 * https://atcoder.jp/contests/abc249/submissions/30994270 にも参考
 */
public class ProblemG {

	/** 数字のビット数 */
	private static final int W = 30;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] c = IntStream.range(0, n).mapToLong(_ -> (scanner.nextLong() << W) | scanner.nextLong()).toArray();
			n = sweep(c);
			if ((n > 0) && (c[n - 1] >> W) > k) {
				System.out.println("-1");
				return;
			}
			int[] a = new int[n], b = new int[n];
			IntStream.range(0, n).forEach(i -> {
				a[i] = (int) (c[i] >> W);
				b[i] = (int) (c[i] & ((1L << W) - 1));
			});
			int m = 0;
			while ((m < n) && (a[m] > 0)) {
				m++;
			}

			int answer = 0, fixedA = 0, fixedB = 0;
			for (int i = 0; i < m; i++) {
				int msb = 1;
				while ((msb << 1) <= a[i]) {
					msb <<= 1;
				}
				if ((fixedA | (msb - 1)) <= k) {
					answer = Math.max(answer, maximize(Arrays.copyOfRange(b, i + 1, b.length), fixedB));
					fixedA ^= a[i];
					fixedB ^= b[i];
				} else if (((fixedA ^ a[i]) | (msb - 1)) <= k) {
					answer = Math.max(answer, maximize(Arrays.copyOfRange(b, i + 1, b.length), fixedB ^ b[i]));
				} else if ((fixedA & msb) != 0) {
					fixedA ^= a[i];
					fixedB ^= b[i];
				}
			}
			if (fixedA <= k) {
				answer = Math.max(answer, maximize(Arrays.copyOfRange(b, m, b.length), fixedB));
			}
			System.out.println(answer);
		}
	}

	/**
	 * 配列の要素の XOR によって生成できる値の中から、{@code x} 以上の最大値を求めます。
	 *
	 * <p>
	 * まず {@link #sweep(int[])} で XOR 基底を求め、 基底の各要素との XOR を試すことで最大値を計算します。
	 * </p>
	 *
	 * @param c XOR の対象となる配列
	 * @param x 最大化の初期値
	 * @return 配列の要素の任意の部分集合の XOR と {@code x} との XOR によって 得られる値の最大値
	 */
	private static int maximize(int[] c, int x) {
		int n = sweep(c);
		for (int i = 0; i < n; ++i) {
			x = Math.max(x, x ^ c[i]);
		}
		return x;
	}

	/**
	 * 配列の各要素の XOR を用いて、基底となるベクトルを求めます。
	 *
	 * <p>
	 * 上位ビットから順にガウスの消去法を適用し、線形独立なベクトルを 配列の先頭に集めます。処理後、配列の先頭 {@code rank} 個の要素が XOR 基底となります。
	 * </p>
	 *
	 * @param c XOR 基底を求める配列（処理によって内容が変更されます）
	 * @return XOR 基底の階数（線形独立なベクトルの個数）
	 */
	private static int sweep(int[] c) {
		int n = c.length, rank = 0;
		for (int d = W; d >= 0; d--) {
			int k = rank;
			while ((k < n) && (0 == ((c[k] >> d) & 1L))) {
				k++;
			}
			if (k < n) {
				swap(c, k, rank);
				for (int i = rank + 1; i < n; i++) {
					if (1 == ((c[i] >> d) & 1L)) {
						c[i] ^= c[rank];
					}
				}
				rank++;
			}
		}
		return rank;
	}

	/**
	 * 配列のi番目とj番目の項目を交換する
	 *
	 * @param c 配列
	 * @param i
	 * @param j
	 */
	private static void swap(int[] c, int i, int j) {
		int temp = c[i];
		c[i] = c[j];
		c[j] = temp;
	}

	/**
	 * 配列の各要素の XOR を用いて、基底となるベクトルを求めます。
	 *
	 * <p>
	 * 上位ビットから順にガウスの消去法を適用し、線形独立なベクトルを 配列の先頭に集めます。処理後、配列の先頭 {@code rank} 個の要素が XOR 基底となります。
	 * </p>
	 *
	 * @param c XOR 基底を求める配列（処理によって内容が変更されます）
	 * @return XOR 基底の階数（線形独立なベクトルの個数）
	 */
	private static int sweep(long[] c) {
		int n = c.length, rank = 0;
		for (int d = 2 * W; d >= 0; d--) {
			int k = rank;
			while ((k < n) && (0 == ((c[k] >> d) & 1L))) {
				k++;
			}
			if (k < n) {
				swap(c, k, rank);
				for (int i = rank + 1; i < n; i++) {
					if (1 == ((c[i] >> d) & 1L)) {
						c[i] ^= c[rank];
					}
				}
				rank++;
			}
		}
		return rank;
	}

	/**
	 * 配列のi番目とj番目の項目を交換する
	 *
	 * @param c 配列
	 * @param i
	 * @param j
	 */
	private static void swap(long[] c, int i, int j) {
		long temp = c[i];
		c[i] = c[j];
		c[j] = temp;
	}
}
