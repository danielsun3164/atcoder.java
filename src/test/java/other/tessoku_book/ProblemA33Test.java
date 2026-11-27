package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA33Test extends TestBase {

	@Test
	void case1() {
		check("2\n" + "7 7", "Second");
	}

	@Test
	void case2() {
		check("2\n" + "5 8", "First");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A33");
	}
}
