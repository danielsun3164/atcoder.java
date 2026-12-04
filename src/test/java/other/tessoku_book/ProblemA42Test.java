package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA42Test extends TestBase {

	@Test
	void case1() {
		check("4 30\n" + "20 30\n" + "10 40\n" + "50 10\n" + "30 60", "3");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A42");
	}
}
