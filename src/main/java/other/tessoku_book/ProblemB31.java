package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB31 {

	/** 3,5,7 */
	private static final int[] DIVISORS = { 3, 5, 7 };

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			long n = scanner.nextLong();
			System.out.println(IntStream.range(1, 1 << DIVISORS.length).mapToLong(bit -> {
				long now = n;
				for (int i = 0; i < DIVISORS.length; i++) {
					if (1 == (1 & (bit >> i))) {
						now /= DIVISORS[i];
					}
				}
				return ((1 == (Integer.bitCount(bit) & 1)) ? 1 : -1) * now;
			}).sum());
		}
	}
}
