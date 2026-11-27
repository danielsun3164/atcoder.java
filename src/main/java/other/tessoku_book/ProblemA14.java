package other.tessoku_book;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

public class ProblemA14 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray(),
					b = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray(),
					c = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray(),
					d = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			Set<Integer> ab = new HashSet<>(), cd = new HashSet<>();
			IntStream.range(0, n).forEach(i -> IntStream.range(0, n).forEach(j -> {
				ab.add(a[i] + b[j]);
				cd.add(c[i] + d[j]);
			}));
			for (int abi : ab) {
				if (cd.contains(k - abi)) {
					System.out.println("Yes");
					return;
				}
			}
			System.out.println("No");
		}
	}
}
