package awc.awc0001_0050.awc0002;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long m = scanner.nextLong();
			System.out.println(IntStream.range(0, n).mapToLong(_ -> {
				long a = scanner.nextLong(), b = scanner.nextLong();
				return (m - a + b - 1) / b;
			}).max().getAsLong());
		}
	}
}
