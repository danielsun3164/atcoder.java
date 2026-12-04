package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB65Test extends TestBase {

	@Test
	void case1() {
		check("7 1\n" + "1 2\n" + "1 3\n" + "3 4\n" + "2 5\n" + "4 6\n" + "4 7", "3 1 2 1 0 0 0");
	}

	@Test
	void case2() {
		check("15 1\n" + "1 2\n" + "2 3\n" + "1 4\n" + "1 5\n" + "1 6\n" + "6 7\n" + "2 8\n" + "6 9\n" + "9 10\n"
				+ "10 11\n" + "6 12\n" + "12 13\n" + "13 14\n" + "12 15", "4 1 0 0 0 3 0 0 2 1 0 2 1 0 0");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B65");
	}
}
