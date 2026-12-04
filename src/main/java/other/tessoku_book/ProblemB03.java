package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB03 {

	/** 1000 */
	private static final int THOUSAND = 1000;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			for (int i = 0; i < n; i++) {
				for (int j = i + 1; j < n; j++) {
					for (int k = j + 1; k < n; k++) {
						if (THOUSAND == a[i] + a[j] + a[k]) {
							System.out.println("Yes");
							return;
						}
					}
				}
			}
			System.out.println("No");
		}
	}
}
