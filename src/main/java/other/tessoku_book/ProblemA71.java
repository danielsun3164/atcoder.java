package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA71 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(_ -> scanner.nextInt()).sorted().toArray();
			int[] b = IntStream.range(0, n).map(_ -> scanner.nextInt()).sorted().toArray();
			System.out.println(IntStream.range(0, n).map(i -> a[i] * b[n - 1 - i]).sum());
		}
	}
}
