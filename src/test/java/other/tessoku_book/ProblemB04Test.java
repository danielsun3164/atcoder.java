package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB04Test extends TestBase {

	@Test
	void case1() {
		check("1101", "13");
	}

	@Test
	void case2() {
		check("1", "1");
	}

	@Test
	void case3() {
		check("100101", "37");
	}

	@Test
	void case4() {
		check("10000000", "128");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B04");
	}
}
