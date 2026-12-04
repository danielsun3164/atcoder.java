package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA77 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), l = scanner.nextInt(), k = scanner.nextInt() + 1;
			int[] a = new int[n + 1];
			IntStream.range(0, n).forEach(i -> a[i] = scanner.nextInt());
			a[n] = l;
			int ok = 0, ng = l;
			while (ng > ok + 1) {
				int med = (ok + ng) >> 1;
				if (check(a, k, med)) {
					ok = med;
				} else {
					ng = med;
				}
			}
			System.out.println(ok);
		}
	}

	/**
	 * ようかんを長さvalue以上に切る場合、k個以上できるかをチェックする
	 *
	 * @param a     ようかんの切り目の配列
	 * @param k
	 * @param value
	 * @return ようかんを長さvalue以上に切る場合、k個以上できるか
	 */
	private static boolean check(int[] a, int k, int value) {
		int n = a.length, now = 0, count = 0;
		for (int i = 0; i < n; i++) {
			if (a[i] - now >= value) {
				now = a[i];
				count++;
			}
		}
		return count >= k;
	}
}
