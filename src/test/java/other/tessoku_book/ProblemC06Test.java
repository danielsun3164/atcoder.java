package other.tessoku_book;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemC06Test extends TestBase {

	@Test
	void case1() {
		check(4);
	}

	void check(int n) {
		in.input(n);
		execute();
		String[] lines = new String(out.toByteArray()).split("\\R");
		assertEquals(n + 1, lines.length);
		try (InputStream is = new ByteArrayInputStream(out.toByteArray()); Scanner scanner = new Scanner(is)) {
			int actualN = scanner.nextInt();
			assertEquals(n, actualN);
			int[] counts = new int[n];
			IntStream.range(0, n).forEach(i -> {
				int u = scanner.nextInt() - 1, v = scanner.nextInt() - 1;
				assertTrue((u >= 0) && (u < n));
				assertTrue((v >= 0) && (v < n));
				counts[u]++;
				counts[v]++;
			});
			IntStream.range(0, n).forEach(i -> assertEquals(2, counts[i]));
		} catch (IOException e) {
			e.printStackTrace();
			fail(e);
		}
	}
}
