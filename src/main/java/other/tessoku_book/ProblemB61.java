package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB61 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			int[] counts = new int[n + 1];
			Arrays.fill(counts, 0);
			IntStream.range(0, m).forEach(i -> {
				int a = scanner.nextInt(), b = scanner.nextInt();
				counts[a]++;
				counts[b]++;
			});
			int answer = 0, max = 0;
			for (int i = 1; i <= n; i++) {
				if (counts[i] > max) {
					max = counts[i];
					answer = i;
				}
			}
			System.out.println(answer);
		}
	}
}
