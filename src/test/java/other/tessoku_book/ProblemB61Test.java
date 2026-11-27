package other.tessoku_book;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collection;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB61Test extends TestBase {

	@Test
	void case1() {
		check("5 4\n" + "1 2\n" + "2 3\n" + "3 4\n" + "3 5", "3");
	}

	@Test
	void case2() {
		check("15 30\n" + "6 9\n" + "9 10\n" + "2 9\n" + "9 12\n" + "2 14\n" + "1 4\n" + "4 6\n" + "1 3\n" + "4 14\n"
				+ "1 6\n" + "9 11\n" + "2 6\n" + "3 9\n" + "5 9\n" + "4 9\n" + "11 15\n" + "1 13\n" + "4 13\n" + "8 9\n"
				+ "9 13\n" + "5 15\n" + "3 5\n" + "8 10\n" + "2 4\n" + "9 14\n" + "1 9\n" + "2 8\n" + "6 13\n" + "7 9\n"
				+ "9 15", "9");
	}

	void check(int n, int m, int[] a, int[] b, Set<Integer> expected) {
		in.input(n + " " + m);
		IntStream.range(0, m).forEach(i -> in.input(a[i] + " " + b[i]));
		execute();
		String[] lines = out.toString().split("\\R");
		assertEquals(1, lines.length);
		assertTrue(expected.contains(Integer.valueOf(lines[0])), expected + " does not contains " + lines[0]);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B61", (inputIs, expectedIs) -> {
			try (Scanner inputScanner = new Scanner(inputIs); Scanner expectedScanner = new Scanner(expectedIs)) {
				int n = inputScanner.nextInt(), m = inputScanner.nextInt();
				int[] a = new int[m], b = new int[m];
				IntStream.range(0, m).forEach(i -> {
					a[i] = inputScanner.nextInt();
					b[i] = inputScanner.nextInt();
				});
				Set<Integer> set = new HashSet<>();
				while (expectedScanner.hasNextInt()) {
					set.add(expectedScanner.nextInt());
				}
				check(n, m, a, b, set);
			}
		});
	}
}
