package abc.abc251_300.abc251;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	@Test
	void case1() {
		check(6);
	}

	void check(int w) {
		in.input(w);
		execute();
		String[] lines = out.toString().split("\\R");
		assertEquals(2, lines.length);
		try {
			int n = Integer.parseInt(lines[0]);
			String[] numbers = lines[1].split("\\s+");
			assertEquals(n, numbers.length);
		} catch (NumberFormatException e) {
			e.printStackTrace();
			fail();
		}
		try (InputStream is = new ByteArrayInputStream(out.toByteArray()); Scanner scanner = new Scanner(is)) {
			int n = scanner.nextInt();
			assertTrue((n >= 1) && (n <= 300), "n is " + n);
			int[] a = IntStream.range(0, n).map(i -> {
				int ai = scanner.nextInt();
				assertTrue((ai >= 1) && (ai <= 1_000_000), "ai is " + ai);
				return ai;
			}).toArray();
			Set<Integer> set = new HashSet<>();
			Arrays.stream(a).filter(ai -> ai <= w).forEach(ai -> set.add(ai));
			IntStream.range(0, n).forEach(
					i -> IntStream.range(i + 1, n).filter(j -> a[i] + a[j] <= w).forEach(j -> set.add(a[i] + a[j])));
			IntStream.range(0, n).forEach(i -> IntStream.range(i + 1, n).forEach(j -> IntStream.range(j + 1, n)
					.filter(k -> a[i] + a[j] + a[k] <= w).forEach(k -> set.add(a[i] + a[j] + a[k]))));
			assertEquals(w, set.size(), "not contains " + IntStream.rangeClosed(1, w).filter(i -> !set.contains(i))
					.mapToObj(String::valueOf).collect(Collectors.joining(",")));
		} catch (IOException e) {
			e.printStackTrace();
			fail(e);
		}
	}

	@Test
	void case2() {
		check(12);
	}

	@Test
	void case3() {
		check(1_000_000);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/D", (inputIs, expectedIs) -> {
			try (Scanner scanner = new Scanner(inputIs)) {
				check(scanner.nextInt());
			}
		});
	}
}
