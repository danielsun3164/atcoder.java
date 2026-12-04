package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC09Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "2 5 3 3 1", "8");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C09");
	}
}
