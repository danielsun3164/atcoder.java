package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA42 {

	/** 体力と気力の最大値 */
	private static final int MAX = 100;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] a = new int[n], b = new int[n];
			IntStream.range(0, n).forEach(i -> {
				a[i] = scanner.nextInt();
				b[i] = scanner.nextInt();
			});
			System.out.println(IntStream.rangeClosed(1, MAX - k).map(i -> IntStream.rangeClosed(1, MAX - k)
					.map(j -> (int) IntStream.range(0, n)
							.filter(l -> (a[l] >= i) && (a[l] <= i + k) && (b[l] >= j) && (b[l] <= j + k)).count())
					.max().getAsInt()).max().getAsInt());
		}
	}
}
