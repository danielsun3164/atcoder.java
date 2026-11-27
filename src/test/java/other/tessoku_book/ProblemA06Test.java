package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA06Test extends TestBase {

	@Test
	void case1() {
		check("10 5\n" + "8 6 9 1 2 1 10 100 1000 10000\n" + "2 3\n" + "1 4\n" + "3 9\n" + "6 8\n" + "1 10",
				"15" + LF + "24" + LF + "1123" + LF + "111" + LF + "11137");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A06");
	}
}
