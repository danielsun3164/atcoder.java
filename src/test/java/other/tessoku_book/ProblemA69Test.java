package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA69Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "#....\n" + "#.#..\n" + "....#\n" + "....#\n" + "...##", "4");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A69");
	}
}
