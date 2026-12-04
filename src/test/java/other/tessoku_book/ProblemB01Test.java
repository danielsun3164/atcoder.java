package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB01Test extends TestBase {

	@Test
	void case1() {
		check("1 2", "3");
	}

	@Test
	void case2() {
		check("77 23", "100");
	}

	@Test
	void case3() {
		check("100 100", "200");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B01");
	}
}
