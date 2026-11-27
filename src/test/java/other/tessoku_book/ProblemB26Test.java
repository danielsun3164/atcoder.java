package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB26Test extends TestBase {

	@Test
	void case1() {
		check("20", "2" + LF + "3" + LF + "5" + LF + "7" + LF + "11" + LF + "13" + LF + "17" + LF + "19");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B26");
	}
}
