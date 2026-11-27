package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB36Test extends TestBase {

	@Test
	void case1() {
		check("7 3\n" + "1010111", "Yes");
	}

	@Test
	void case2() {
		check("10 6\n" + "0001010001", "No");
	}

	@Test
	void case3() {
		check("2 2\n" + "11", "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B36");
	}
}
