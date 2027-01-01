package awc.awc0001_0050.awc0003;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long k = scanner.nextLong();
			System.out.println(IntStream.range(0, n).mapToLong(_ -> scanner.nextLong() * scanner.nextLong())
					.filter(ab -> ab >= k).count());
		}
	}
}
