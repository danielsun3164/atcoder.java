package other.tessoku_book;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB64Test extends TestBase {

	/** intのbit数 */
	private static final int N = Integer.SIZE;

	@Test
	void case1() {
		check(6, 7, new int[] { 1, 1, 2, 2, 3, 4, 5 }, new int[] { 2, 4, 3, 5, 6, 5, 6 },
				new long[] { 15, 20, 65, 4, 50, 30, 8 }, 27L);
	}

	void check(int n, int m, int[] a, int[] b, long[] c, long expectedSum) {
		in.input(n + " " + m);
		@SuppressWarnings("unchecked")
		Set<Integer>[] edges = new Set[n + 1];
		IntStream.rangeClosed(1, n).forEach(i -> edges[i] = new HashSet<>());
		Map<Long, Long> costMap = new HashMap<>();
		IntStream.range(0, m).forEach(i -> {
			in.input(a[i] + " " + b[i] + " " + c[i]);
			edges[a[i]].add(b[i]);
			edges[b[i]].add(a[i]);
			costMap.put((((long) a[i]) << N) | b[i], c[i]);
			costMap.put((((long) b[i]) << N) | a[i], c[i]);
		});
		execute();
		String[] lines = new String(out.toByteArray()).split("\\R");
		assertEquals(1, lines.length);
		String[] v = lines[0].split("\\s+");
		int k = v.length;
		int[] answers = new int[k];
		Set<Integer> history = new HashSet<>();
		IntStream.range(0, k).forEach(i -> answers[i] = Integer.parseInt(v[i]));
		assertEquals(1, answers[0]);
		history.add(answers[0]);
		long sum = IntStream.range(1, k).mapToLong(i -> {
			assertTrue(edges[answers[i - 1]].contains(answers[i]));
			assertFalse(history.contains(answers[i]));
			history.add(answers[i]);
			return costMap.get((((long) answers[i - 1]) << N) | answers[i]);
		}).sum();
		assertEquals(n, answers[k - 1]);
		assertEquals(expectedSum, sum);
	}

	@Test
	void case2() {
		check(15, 30,
				new int[] { 10, 11, 5, 10, 12, 2, 4, 5, 7, 8, 5, 10, 10, 8, 7, 6, 1, 4, 9, 7, 4, 5, 4, 11, 10, 3, 5, 2,
						6, 6 },
				new int[] { 11, 13, 8, 15, 14, 10, 7, 7, 9, 12, 14, 14, 12, 10, 14, 9, 10, 5, 10, 10, 10, 10, 14, 12,
						13, 10, 12, 15, 10, 15 },
				new long[] { 23, 24, 22, 18, 15, 11, 15, 15, 8, 1, 1, 17, 11, 6, 28, 1, 19, 4, 21, 21, 29, 8, 8, 24, 13,
						1, 24, 23, 18, 25 },
				37L);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B64", (inputIs, expectedIs) -> {
			try (Scanner inputScanner = new Scanner(inputIs); Scanner expectedScanner = new Scanner(expectedIs)) {
				int n = inputScanner.nextInt(), m = inputScanner.nextInt();
				int[] a = new int[m], b = new int[m];
				long[] c = new long[m];
				Map<Long, Long> costMap = new HashMap<>();
				IntStream.range(0, m).forEach(i -> {
					a[i] = inputScanner.nextInt();
					b[i] = inputScanner.nextInt();
					c[i] = inputScanner.nextLong();
					costMap.put((((long) a[i]) << N) | b[i], c[i]);
					costMap.put((((long) b[i]) << N) | a[i], c[i]);
				});
				String line = expectedScanner.nextLine();
				String[] v = line.split("\\s+");
				int k = v.length;
				int[] answers = IntStream.range(0, k).map(i -> Integer.parseInt(v[i])).toArray();
				long sum = IntStream.range(1, k)
						.mapToLong(i -> costMap.get((((long) answers[i - 1]) << N) | answers[i])).sum();
				check(n, m, a, b, c, sum);
			}
		});
	}
}
