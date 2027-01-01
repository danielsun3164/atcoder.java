package awc.awc0001_0050.awc0003;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] a = new long[n], b = new long[n];
			IntStream.range(0, n).forEach(i -> {
				a[i] = scanner.nextLong();
				b[i] = scanner.nextLong();
			});
			int[] indexes = IntStream.range(0, n).boxed().sorted((x, y) -> Long.compare(a[y] - b[y], a[x] - b[x]))
					.mapToInt(Integer::intValue).toArray();
			System.out.println(IntStream.range(0, n).mapToLong(i -> (i < k) ? b[indexes[i]] : a[indexes[i]]).sum());
		}
	}
}
