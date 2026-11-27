package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB34 {

	/** x+y */
	private static final int N = 5;
	/** GRUNDY */
	private static final int[] GRUNDY = { 0, 0, 1, 1, 2 };

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			@SuppressWarnings("unused")
			int n = scanner.nextInt(), x = scanner.nextInt(), y = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(i -> scanner.nextLong()).toArray();
			System.out.println((0 == IntStream.range(0, n).reduce(0, (s, i) -> s ^ GRUNDY[(int) (a[i] % N)])) ? "Second"
					: "First");
		}
	}
}
