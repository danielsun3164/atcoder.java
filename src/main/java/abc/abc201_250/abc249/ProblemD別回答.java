package abc.abc201_250.abc249;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc249/editorial/3786 の実装<br/>
 * https://atcoder.jp/contests/abc249/submissions/30965350 にも参考
 */
public class ProblemD別回答 {

	/** A_iの最大値 */
	private static final int N = 200_000;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] count = new long[N + 1];
			Arrays.fill(count, 0L);
			IntStream.range(0, n).forEach(i -> count[scanner.nextInt()]++);
			System.out.println(
					IntStream.rangeClosed(1, N).mapToLong(i -> IntStream.iterate(1, j -> j * i <= N, j -> j + 1)
							.mapToLong(j -> count[i] * count[j] * count[i * j]).sum()).sum());
		}
	}
}
