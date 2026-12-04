package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC11 {

	/** 10^6 */
	private static final long N = 1_000_000L;
	/** 10^15 */
	private static final long M = 1_000_000_000_000_000L;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong() * N).toArray();
			long left = 1, right = M;
			while (right - left > 1) {
				long med = (left + right) >> 1;
				if (calc(a, med) >= k) {
					left = med;
				} else {
					right = med;
				}
			}
			long border = left;
			System.out.println(
					Arrays.stream(a).mapToObj(ai -> String.valueOf(ai / border)).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * ボーダーがvalueの場合の議席数を計算する
	 *
	 * @param a     得票数の配列
	 * @param value
	 * @return ボーダーがvalueの場合の議席数
	 */
	private static long calc(long[] a, long value) {
		return Arrays.stream(a).map(ai -> ai / value).sum();
	}
}
