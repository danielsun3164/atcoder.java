package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB13 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(i -> scanner.nextLong()).toArray();
			long sum = 0L, answer = 0L;
			for (int left = 0, right = 0; right < n;) {
				sum += a[right++];
				while ((left < right) && (sum > k)) {
					sum -= a[left++];
				}
				answer += right - left;
			}
			System.out.println(answer);
		}
	}
}
