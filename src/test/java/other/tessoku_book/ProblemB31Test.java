package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB31Test extends TestBase {

	@Test
	void case1() {
		check("10", "6");
	}

	@Test
	void case2() {
		check("210", "114");
	}

	@Test
	void case3() {
		check("100000000000", "54285714286");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B31");
	}
}
