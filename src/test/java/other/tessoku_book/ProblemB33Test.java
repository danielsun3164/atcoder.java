package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB33Test extends TestBase {

	@Test
	void case1() {
		check("1 3 5\n" + "2 4", "First");
	}

	@Test
	void case2() {
		check("2 8 4\n" + "6 4\n" + "7 1", "Second");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B33");
	}
}
