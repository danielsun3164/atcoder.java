package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA34 {

	/** Aの最大値 */
	private static final int MAX = 100_000;
	/** 3 */
	private static final int N = 3;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), x = scanner.nextInt(), y = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[] grundy = new int[MAX + 1];
			IntStream.rangeClosed(0, MAX).forEach(i -> {
				boolean[] transit = { true, true, true };
				if (i >= x) {
					transit[grundy[i - x]] = false;
				}
				if (i >= y) {
					transit[grundy[i - y]] = false;
				}
				grundy[i] = IntStream.range(0, N).filter(j -> transit[j]).findFirst().getAsInt();
			});
			System.out.println((0 == IntStream.range(0, n).reduce(0, (s, i) -> s ^ grundy[a[i]])) ? "Second" : "First");
		}
	}
}
