package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB66Test extends TestBase {

	@Test
	void case1() {
		check("3 2\n" + "1 2\n" + "2 3\n" + "4\n" + "2 2 3\n" + "1 2\n" + "2 1 3\n" + "1 1", "Yes" + LF + "No");
	}

	@Test
	void case2() {
		check("12 7\n" + "8 11\n" + "1 7\n" + "10 12\n" + "1 4\n" + "4 8\n" + "5 9\n" + "3 5\n" + "12\n" + "2 6 8\n"
				+ "1 6\n" + "2 10 12\n" + "1 1\n" + "1 5\n" + "1 3\n" + "2 3 5\n" + "1 7\n" + "2 3 6\n" + "1 4\n"
				+ "1 2\n" + "2 9 11", "No" + LF + "Yes" + LF + "Yes" + LF + "No" + LF + "No");
	}

	@Test
	void case3() {
		check("4 3\n" + "1 2\n" + "2 3\n" + "3 4\n" + "7\n" + "2 1 2\n" + "2 1 3\n" + "2 1 4\n" + "1 2\n" + "2 1 2\n"
				+ "2 1 3\n" + "2 1 4", "Yes" + LF + "Yes" + LF + "Yes" + LF + "Yes" + LF + "No" + LF + "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B66");
	}
}
