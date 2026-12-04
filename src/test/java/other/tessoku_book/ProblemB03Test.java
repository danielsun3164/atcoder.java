package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB03Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "100 250 350 400 600", "Yes");
	}

	@Test
	void case2() {
		check("10\n" + "50 150 250 350 450 550 650 750 850 950", "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B03");
	}
}
