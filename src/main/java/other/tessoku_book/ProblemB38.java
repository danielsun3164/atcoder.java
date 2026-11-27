package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB38 {

	/** 草iより草i+1の方が真に高いを表す文字 */
	private static final char A = 'A';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			char[] s = scanner.next().toCharArray();
			int[] aMin = new int[n], bMin = new int[n];
			aMin[0] = 1;
			IntStream.range(0, n - 1).forEach(i -> aMin[i + 1] = (A == s[i]) ? aMin[i] + 1 : 1);
			bMin[n - 1] = 1;
			IntStream.range(1, n).map(i -> n - 1 - i).forEach(i -> bMin[i] = (A == s[i]) ? 1 : bMin[i + 1] + 1);
			System.out.println(IntStream.range(0, n).map(i -> Math.max(aMin[i], bMin[i])).sum());
		}
	}
}
