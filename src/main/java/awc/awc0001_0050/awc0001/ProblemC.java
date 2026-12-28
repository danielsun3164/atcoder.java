package awc.awc0001_0050.awc0001;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] d = IntStream.range(0, n).mapToLong(_ -> scanner.nextInt()).sorted().toArray();
			System.out.println(IntStream.range(0, n - k).mapToLong(i -> d[i]).sum());
		}
	}
}
