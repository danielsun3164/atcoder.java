package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB34Test extends TestBase {

	@Test
	void case1() {
		check("2 2 3\n" + "5 8", "First");
	}

	@Test
	void case2() {
		check("2 2 3\n" + "7 8", "Second");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B34");
	}
}
