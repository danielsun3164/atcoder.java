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

class ProblemA17Test extends TestBase {

	@Test
	void case1() {
		check(5, new int[] { 2, 4, 1, 3 }, new int[] { 5, 3, 7 }, 4, new int[] { 1, 2, 4, 5 });
	}

	@Test
	void case2() {
		check(10, new int[] { 1, 19, 75, 37, 17, 16, 33, 18, 22 }, new int[] { 41, 28, 89, 74, 98, 43, 42, 31 }, 7,
				new int[] { 1, 2, 4, 5, 6, 8, 10 });
	}

	void check(int n, int[] a, int[] b, int k, int[] p) {
		in.input(n);
		in.input(Arrays.stream(a).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		in.input(Arrays.stream(b).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		execute();
		int expected = IntStream.range(1, k).map(i -> (1 == p[i] - p[i - 1]) ? a[p[i] - 2] : b[p[i] - 3]).sum();
		String[] lines = new String(out.toByteArray()).split("\\R");
		assertEquals(2, lines.length);
		try (InputStream is = new ByteArrayInputStream(out.toByteArray()); Scanner scanner = new Scanner(is)) {
			int k2 = scanner.nextInt();
			assertTrue(k2 > 0, "k is " + k2);
			int[] p2 = new int[k];
			int actual = IntStream.range(0, k2).map(i -> {
				p2[i] = scanner.nextInt();
				if (0 == i) {
					assertEquals(1, p2[i]);
					return 0;
				} else {
					int d = p2[i] - p2[i - 1];
					assertTrue((1 <= d) && (d <= 2), "i is " + i + ", d is " + d);
					return (1 == d) ? a[p2[i] - 2] : b[p2[i] - 3];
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
		return checkExternal("tessoku-book/A17", (inputIs, expectedIs) -> {
			try (Scanner inputScanner = new Scanner(inputIs); Scanner expectedScanner = new Scanner(expectedIs)) {
				int n = inputScanner.nextInt();
				int[] a = IntStream.range(0, n - 1).map(i -> inputScanner.nextInt()).toArray(),
						b = IntStream.range(0, n - 2).map(i -> inputScanner.nextInt()).toArray();
				int k = expectedScanner.nextInt();
				int[] p = IntStream.range(0, k).map(i -> expectedScanner.nextInt()).toArray();
				check(n, a, b, k, p);
			}
		});
	}
}
