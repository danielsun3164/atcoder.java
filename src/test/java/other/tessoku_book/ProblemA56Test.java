package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA56Test extends TestBase {

	@Test
	void case1() {
		check("7 3\n" + "abcbabc\n" + "1 3 5 7\n" + "1 5 2 6\n" + "1 2 6 7", "Yes" + LF + "No" + LF + "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A56");
	}
}
