package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB56Test extends TestBase {

	@Test
	void case1() {
		check("11 3\n" + "mississippi\n" + "5 8\n" + "6 10\n" + "2 8", "Yes" + LF + "No" + LF + "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B56");
	}
}
