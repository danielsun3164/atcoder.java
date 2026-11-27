package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA74 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[][] p = new int[n][];
			IntStream.range(0, n).forEach(i -> p[i] = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray());
			int[] p1 = IntStream.range(0, n)
					.map(i -> Arrays.stream(p[i]).filter(pij -> pij != 0).findFirst().getAsInt()).toArray(),
					p2 = IntStream.range(0, n).map(
							j -> IntStream.range(0, n).map(i -> p[i][j]).filter(pij -> pij != 0).findFirst().getAsInt())
							.toArray();
			IntFenwickTree ft1 = new IntFenwickTree(n + 1), ft2 = new IntFenwickTree(n + 1);
			System.out.println(Arrays.stream(p1).map(pi -> {
				int result = ft1.sum(pi, n + 1);
				ft1.add(pi, 1);
				return result;
			}).sum() + Arrays.stream(p2).map(pi -> {
				int result = ft2.sum(pi, n + 1);
				ft2.add(pi, 1);
				return result;
			}).sum());
		}
	}

	/**
	 * https://github.com/atcoder/ac-library/blob/master/atcoder/fenwicktree.hpp のJava実装
	 *
	 * 実行速度を重視するため、Genericsには対応しない
	 */
	static class IntFenwickTree {
		/** 項目数 */
		final int n;
		/** データ */
		final int[] data;

		/**
		 * コンストラクター
		 */
		IntFenwickTree() {
			this(0);
		}

		/**
		 * コンストラクター
		 *
		 * @param n 項目数
		 */
		IntFenwickTree(int n) {
			if (!(0 <= n)) {
				throw new IllegalArgumentException("n is " + n);
			}
			this.n = n;
			data = new int[n];
			Arrays.fill(data, 0);
		}

		/**
		 * インデックスpの値にxを加算する
		 *
		 * @param p 0-index
		 * @param x
		 */
		void add(int p, int x) {
			if (!((0 <= p) && (p < n))) {
				throw new IllegalArgumentException("p is " + p);
			}
			p++;
			while (p <= n) {
				data[p - 1] += x;
				p += p & -p;
			}
		}

		/**
		 * dataの[l,r)の範囲の合計値を計算する
		 *
		 * @param l 0-index
		 * @param r 0-index
		 * @return dataの[l,r)の範囲の合計値
		 */
		int sum(int l, int r) {
			if (!((0 <= l) && (l <= r) && (r <= n))) {
				throw new IllegalArgumentException("l is " + l + ", r is " + r);
			}
			return sum(r) - sum(l);
		}

		/**
		 * インデックスがrより小さいのdataの合計値を計算する
		 *
		 * @param r 0-index
		 * @return インデックスがrより小さいのdataの合計値
		 */
		private int sum(int r) {
			int s = 0;
			while (r > 0) {
				s += data[r - 1];
				r -= r & -r;
			}
			return s;
		}
	}
}
