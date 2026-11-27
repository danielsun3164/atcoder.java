package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA12 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(i -> scanner.nextLong()).toArray();
			long ng = 0, ok = Integer.MAX_VALUE;
			while (ok > ng + 1) {
				long med = (ok + ng) >> 1;
				long count = Arrays.stream(a).map(ai -> med / ai).sum();
				if (count >= k) {
					ok = med;
				} else {
					ng = med;
				}
			}
			System.out.println(ok);
		}
	}
}
