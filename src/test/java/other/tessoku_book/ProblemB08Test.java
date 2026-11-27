package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB08Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "1 3\n" + "2 5\n" + "3 4\n" + "2 6\n" + "3 3\n" + "3\n" + "1 3 3 6\n" + "1 5 2 6\n" + "1 3 3 5",
				"5" + LF + "2" + LF + "4");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B08");
	}
}
