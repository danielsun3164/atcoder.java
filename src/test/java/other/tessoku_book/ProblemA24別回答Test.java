package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA24別回答Test extends TestBase {

	@Test
	void case1() {
		check("6\n" + "2 3 1 6 4 5", "4");
	}

	@Test
	void case2() {
		check("10\n" + "1 1 1 1 1 1 1 1 1 1", "1");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A24");
	}
}
