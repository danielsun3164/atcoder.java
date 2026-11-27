package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA09Test extends TestBase {

	@Test
	void case1() {
		check("5 5 2\n" + "1 1 3 3\n" + "2 2 4 4",
				"1 1 1 0 0" + LF + "1 2 2 1 0" + LF + "1 2 2 1 0" + LF + "0 1 1 1 0" + LF + "0 0 0 0 0");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A09");
	}
}
