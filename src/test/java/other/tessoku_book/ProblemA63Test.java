package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA63Test extends TestBase {

	@Test
	void case1() {
		check("3 2\n" + "1 3\n" + "2 3", "0" + LF + "2" + LF + "1");
	}

	@Test
	void case2() {
		check("6 6\n" + "1 4\n" + "2 3\n" + "3 4\n" + "5 6\n" + "1 2\n" + "2 4",
				"0" + LF + "1" + LF + "2" + LF + "1" + LF + "-1" + LF + "-1");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A63");
	}
}
