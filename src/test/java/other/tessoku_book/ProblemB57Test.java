package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB57Test extends TestBase {

	@Test
	void case1() {
		check("10 1",
				"0" + LF + "0" + LF + "0" + LF + "0" + LF + "0" + LF + "0" + LF + "0" + LF + "0" + LF + "0" + LF + "9");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B57");
	}
}
