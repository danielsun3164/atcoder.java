package awc.awc0001_0050.awc0001;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), l = scanner.nextInt(), r = scanner.nextInt();
			int[] p = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			System.out.println(IntStream.range(0, n).boxed().sorted((a, b) -> Integer.compare(p[b], p[a]))
					.mapToInt(Integer::intValue).filter(i -> (l <= p[i]) && (p[i] <= r)).map(i -> i + 1).findFirst()
					.orElse(-1));
		}
	}
}
