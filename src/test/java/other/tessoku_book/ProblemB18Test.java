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

class ProblemB18Test extends TestBase {

	@Test
	void case1() {
		check(3, 7, new int[] { 2, 2, 3 });
	}

	@Test
	void case2() {
		check("3 10\n" + "1 2 4", "-1");
	}

	@Test
	void case3() {
		check(10, 100, new int[] { 14, 23, 18, 7, 11, 23, 23, 5, 8, 2 });
	}

	void check(int n, int s, int[] a) {
		in.input(n + " " + s);
		in.input(Arrays.stream(a).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		execute();
		String[] lines = new String(out.toByteArray()).split("\\R");
		assertEquals(2, lines.length);
		try (InputStream is = new ByteArrayInputStream(out.toByteArray()); Scanner scanner = new Scanner(is)) {
			int k = scanner.nextInt();
			assertTrue(k > 0, "k is " + k);
			int actual = IntStream.range(0, k).map(i -> a[scanner.nextInt() - 1]).sum();
			assertEquals(s, actual);
		} catch (IOException e) {
			e.printStackTrace();
			fail(e);
		}
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B18", (inputIs, expectedIs) -> {
			try (Scanner expectedScanner = new Scanner(expectedIs)) {
				int result = expectedScanner.nextInt();
				if (-1 == result) {
					check(inputIs, "-1");
				} else {
					try (Scanner inputScanner = new Scanner(inputIs)) {
						int n = inputScanner.nextInt(), s = inputScanner.nextInt();
						int[] a = IntStream.range(0, n).map(i -> inputScanner.nextInt()).toArray();
						check(n, s, a);
					}
				}
			}
		});
	}
}
