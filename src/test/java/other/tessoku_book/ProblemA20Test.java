package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA20Test extends TestBase {

	@Test
	void case1() {
		check("mynavi\n" + "monday", "3");
	}

	@Test
	void case2() {
		check("tokyo\n" + "kyoto", "3");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A20");
	}
}
