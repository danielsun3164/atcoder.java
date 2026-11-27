package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA10別回答 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[] leftMax = new int[n], rightMax = new int[n];
			leftMax[0] = a[0];
			IntStream.range(1, n).forEach(i -> leftMax[i] = Math.max(leftMax[i - 1], a[i]));
			rightMax[n - 1] = a[n - 1];
			IntStream.range(1, n).map(i -> n - 1 - i).forEach(i -> rightMax[i] = Math.max(rightMax[i + 1], a[i]));
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			int d = scanner.nextInt();
			while (d-- > 0) {
				int l = scanner.nextInt() - 2, r = scanner.nextInt();
				sb.append(Math.max(leftMax[l], rightMax[r])).append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
