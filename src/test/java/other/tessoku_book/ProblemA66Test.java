package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA66Test extends TestBase {

	@Test
	void case1() {
		check("3 4\n" + "1 1 2\n" + "2 1 3\n" + "1 2 3\n" + "2 2 3", "No" + LF + "Yes");
	}

	@Test
	void case2() {
		check("12 12\n" + "2 9 11\n" + "1 1 7\n" + "1 1 4\n" + "2 3 6\n" + "1 3 5\n" + "2 3 5\n" + "1 10 12\n"
				+ "1 4 8\n" + "1 8 11\n" + "2 10 12\n" + "1 5 9\n" + "2 6 8",
				"No" + LF + "No" + LF + "Yes" + LF + "Yes" + LF + "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A66");
	}
}
