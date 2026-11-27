package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB42 {

	/** 表の符号 */
	private static final int[] A_SIGN = { 1, 1, -1, -1 };
	/** 裏の符号 */
	private static final int[] B_SIGN = { 1, -1, 1, -1 };

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] a = new long[n], b = new long[n];
			IntStream.range(0, n).forEach(i -> {
				a[i] = scanner.nextLong();
				b[i] = scanner.nextLong();
			});
			System.out.println(IntStream.range(0, A_SIGN.length)
					.mapToLong(i -> IntStream.range(0, n).filter(j -> a[j] * A_SIGN[i] + b[j] * B_SIGN[i] >= 0)
							.mapToLong(j -> a[j] * A_SIGN[i] + b[j] * B_SIGN[i]).sum())
					.max().getAsLong());
		}
	}
}
