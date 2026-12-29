package awc.awc0001_0050.awc0002;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(_ -> scanner.nextLong()).toArray();
			long[] result = IntStream.range(0, m).mapToLong(_ -> a[scanner.nextInt() - 1]).filter(ai -> ai < k)
					.toArray();
			System.out.println(result.length + " " + Arrays.stream(result).sum());
		}
	}
}
