package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA26Test extends TestBase {

	@Test
	void case1() {
		check("4\n" + "17\n" + "31\n" + "35\n" + "49", "Yes" + LF + "Yes" + LF + "No" + LF + "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A26");
	}
}
