package other.tessoku_book;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

public class ProblemB14 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			long[] a = IntStream.range(0, n).mapToLong(i -> scanner.nextLong()).toArray();
			int m1 = n >> 1, m2 = n - m1;
			Set<Long> first = new HashSet<>(), second = new HashSet<>();
			IntStream.range(0, (1 << m1)).forEach(bit -> first
					.add(IntStream.range(0, m1).filter(i -> 1 == (1 & (bit >> i))).mapToLong(i -> a[i]).sum()));
			IntStream.range(0, (1 << m2)).forEach(bit -> second
					.add(IntStream.range(0, m2).filter(i -> 1 == (1 & (bit >> i))).mapToLong(i -> a[m1 + i]).sum()));
			for (long fi : first) {
				if (second.contains(k - fi)) {
					System.out.println("Yes");
					return;
				}
			}
			System.out.println("No");
		}
	}
}
