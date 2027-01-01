package awc.awc0001_0050.awc0003;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemD {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long m = scanner.nextLong();
			long[] a = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong()).toArray();
			Long[] sum = new Long[n + 1];
			sum[0] = 0L;
			IntStream.range(0, n).forEach(i -> sum[i + 1] = sum[i] + a[i]);
			System.out
					.println(
							IntStream
									.rangeClosed(k, n).filter(
											i -> sum[i] >= m)
									.mapToLong(i -> Math.min(i - k + 1, ~Arrays.binarySearch(sum, sum[i] - m,
											(x, y) -> (x.compareTo(y) > 0) ? 1 : -1)))
									.sum());
		}
	}
}
