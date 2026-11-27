package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA38 {

	/** 24 */
	private static final int N = 24;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int d = scanner.nextInt(), n = scanner.nextInt();
			int[] t = new int[d];
			Arrays.fill(t, N);
			while (n-- > 0) {
				int l = scanner.nextInt() - 1, r = scanner.nextInt(), h = scanner.nextInt();
				IntStream.range(l, r).forEach(i -> t[i] = Math.min(t[i], h));
			}
			System.out.println(Arrays.stream(t).sum());
		}
	}
}
