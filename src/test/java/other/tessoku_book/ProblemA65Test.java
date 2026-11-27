package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA65Test extends TestBase {

	@Test
	void case1() {
		check("7\n" + "1 1 3 2 4 4", "6 1 3 2 0 0 0");
	}

	@Test
	void case2() {
		check("15\n" + "1 2 1 1 1 6 2 6 9 10 6 12 13 12", "14 2 0 0 0 8 0 0 2 1 0 3 1 0 0");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A65");
	}
}
