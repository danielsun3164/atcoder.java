package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA37 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), m = scanner.nextInt();
			long b = scanner.nextLong(), aSum = IntStream.range(0, n).mapToLong(i -> scanner.nextLong()).sum(),
					cSum = IntStream.range(0, m).mapToLong(i -> scanner.nextLong()).sum();
			System.out.println(b * n * m + aSum * m + cSum * n);
		}
	}
}
