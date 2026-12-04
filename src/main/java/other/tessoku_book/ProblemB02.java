package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB02 {

	/** 100 */
	private static final int HUNDRED = 100;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int a = scanner.nextInt(), b = scanner.nextInt();
			System.out.println((IntStream.rangeClosed(a, b).filter(i -> 0 == HUNDRED % i).count() > 0) ? "Yes" : "No");
		}
	}
}
