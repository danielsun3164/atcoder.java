package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA24別回答 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[] dp = new int[n], l = new int[n];
			int length = 0;
			for (int i = 0; i < n; i++) {
				int pos = Arrays.binarySearch(l, 0, length, a[i]);
				pos = (pos < 0) ? ~pos : pos;
				dp[i] = pos;
				l[pos] = a[i];
				if (pos >= length) {
					length++;
				}
			}
			System.out.println(length);
		}
	}
}
