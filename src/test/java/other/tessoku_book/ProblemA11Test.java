package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA11Test extends TestBase {

	@Test
	void case1() {
		check("15 47\n" + "11 13 17 19 23 29 31 37 41 43 47 53 59 61 67", "11");
	}

	@Test
	void case2() {
		check("10 80\n" + "10 20 30 40 50 60 70 80 90 100", "8");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A11");
	}
}
