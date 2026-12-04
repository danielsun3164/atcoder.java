package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB11Test extends TestBase {

	@Test
	void case1() {
		check("15\n" + "83 31 11 17 32 19 23 37 43 47 53 61 67 5 55\n" + "5\n" + "10\n" + "20\n" + "30\n" + "40\n"
				+ "50", "1" + LF + "4" + LF + "5" + LF + "8" + LF + "10");
	}

	@Test
	void case2() {
		check("5\n" + "1 3 3 3 1\n" + "2\n" + "4\n" + "3", "5" + LF + "2");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B11");
	}
}
