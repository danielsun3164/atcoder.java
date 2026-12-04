package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB20Test extends TestBase {

	@Test
	void case1() {
		check("tokyo\n" + "kyoto", "4");
	}

	@Test
	void case2() {
		check("competitive\n" + "programming", "10");
	}

	@Test
	void case3() {
		check("abcdef\n" + "bdf", "3");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B20");
	}
}
