package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA16Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "2 4 1 3\n" + "5 3 7", "8");
	}

	@Test
	void case2() {
		check("10\n" + "1 19 75 37 17 16 33 18 22\n" + "41 28 89 74 98 43 42 31", "157");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A16");
	}
}
