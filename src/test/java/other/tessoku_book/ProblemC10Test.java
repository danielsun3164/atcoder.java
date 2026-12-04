package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC10Test extends TestBase {

	@Test
	void case1() {
		check("1", "12");
	}

	@Test
	void case2() {
		check("2", "84");
	}

	@Test
	void case3() {
		check("100", "908287499");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C10");
	}
}
