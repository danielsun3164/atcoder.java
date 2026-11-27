package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB39Test extends TestBase {

	@Test
	void case1() {
		check("5 4\n" + "1 1\n" + "2 4\n" + "2 3\n" + "3 4\n" + "4 2", "12");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B39");
	}
}
