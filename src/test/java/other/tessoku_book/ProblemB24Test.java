package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB24Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "30 50\n" + "10 30\n" + "40 10\n" + "50 20\n" + "40 60", "3");
	}

	@Test
	void case2() {
		check("9\n" + "10 90\n" + "20 80\n" + "30 70\n" + "40 60\n" + "50 50\n" + "60 40\n" + "70 30\n" + "80 20\n"
				+ "90 10", "1");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B24");
	}
}
