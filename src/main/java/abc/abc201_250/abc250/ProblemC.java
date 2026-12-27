package abc.abc201_250.abc250;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemC {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), q = scanner.nextInt();
			int[] a = IntStream.range(0, n).toArray();
			int[] indexes = IntStream.range(0, n).toArray();
			while (q-- > 0) {
				int x = scanner.nextInt() - 1;
				if (n - 1 == indexes[x]) {
					indexes[x]--;
					indexes[a[n - 2]]++;
					swap(a, n - 2, n - 1);
				} else {
					indexes[x]++;
					indexes[a[indexes[x]]]--;
					swap(a, indexes[x] - 1, indexes[x]);
				}
			}
			System.out
					.println(Arrays.stream(a).mapToObj(ai -> String.valueOf(ai + 1)).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * 配列のi番目の要素とj番目の要素を入れ替わる
	 *
	 * @param a 配列
	 * @param i
	 * @param j
	 */
	private static void swap(int[] a, int i, int j) {
		int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
