package other.tessoku_book;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB17Test extends TestBase {

	@Test
	void case1() {
		check(4, new int[] { 10, 30, 40, 20 }, 3, new int[] { 1, 2, 4 });
	}

	@Test
	void case2() {
		check(2, new int[] { 10, 10 }, 2, new int[] { 1, 2 });
	}

	@Test
	void case3() {
		check(6, new int[] { 30, 10, 60, 10, 60, 50 }, 4, new int[] { 1, 3, 5, 6 });
	}

	void check(int n, int[] h, int k, int[] p) {
		in.input(n);
		in.input(Arrays.stream(h).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		execute();
		long expected = IntStream.range(1, k).mapToLong(i -> Math.abs(h[p[i] - 1] - h[p[i - 1] - 1])).sum();
		String[] lines = new String(out.toByteArray()).split("\\R");
		assertEquals(2, lines.length);
		try (InputStream is = new ByteArrayInputStream(out.toByteArray()); Scanner scanner = new Scanner(is)) {
			int k2 = scanner.nextInt();
			assertTrue(k2 > 0, "k is " + k2);
			int[] p2 = new int[k];
			long actual = IntStream.range(0, k2).mapToLong(i -> {
				p2[i] = scanner.nextInt();
				if (0 == i) {
					assertEquals(1, p2[i]);
					return 0;
				} else {
					int d = p2[i] - p2[i - 1];
					assertTrue((1 <= d) && (d <= 2), "i is " + i + ", d is " + d);
					return Math.abs(h[p[i] - 1] - h[p[i - 1] - 1]);
				}
			}).sum();
			assertEquals(expected, actual);
		} catch (IOException e) {
			e.printStackTrace();
			fail(e);
		}
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B17", (inputIs, expectedIs) -> {
			try (Scanner inputScanner = new Scanner(inputIs); Scanner expectedScanner = new Scanner(expectedIs)) {
				int n = inputScanner.nextInt();
				int[] h = IntStream.range(0, n).map(i -> inputScanner.nextInt()).toArray();
				int k = expectedScanner.nextInt();
				int[] p = IntStream.range(0, k).map(i -> expectedScanner.nextInt()).toArray();
				check(n, h, k, p);
			}
		});
	}
}
