package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB68Test extends TestBase {

	@Test
	void case1() {
		check("5 2\n" + "3 4 -1 -5 5\n" + "1 3\n" + "2 4", "7");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B68");
	}
}
