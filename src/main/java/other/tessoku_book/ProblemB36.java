package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB36 {

	/** ONを表す文字 */
	private static final char ON = '1';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			char[] s = scanner.next().toCharArray();
			System.out.println(
					(0 == (1 & ((int) IntStream.range(0, n).filter(i -> ON == s[i]).count() - k))) ? "Yes" : "No");
		}
	}
}
