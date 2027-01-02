package abc.abc251_300.abc251;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

public class ProblemB {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), w = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			Set<Integer> set = new HashSet<>();
			IntStream.range(0, n).filter(i -> a[i] <= w).forEach(i -> set.add(a[i]));
			IntStream.range(0, n).forEach(
					i -> IntStream.range(i + 1, n).filter(j -> a[i] + a[j] <= w).forEach(j -> set.add(a[i] + a[j])));
			IntStream.range(0, n).forEach(i -> IntStream.range(i + 1, n).forEach(j -> IntStream.range(j + 1, n)
					.filter(k -> a[i] + a[j] + a[k] <= w).forEach(k -> set.add(a[i] + a[j] + a[k]))));
			System.out.println(set.size());
		}
	}
}
