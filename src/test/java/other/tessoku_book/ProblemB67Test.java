package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB67Test extends TestBase {

	@Test
	void case1() {
		check("7 9\n" + "1 2 12\n" + "1 3 10\n" + "2 6 160\n" + "2 7 15\n" + "3 4 1\n" + "3 5 4\n" + "4 5 3\n"
				+ "4 6 120\n" + "6 7 14", "321");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B67");
	}
}
