package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA73Test extends TestBase {

	@Test
	void case1() {
		check("3 3\n" + "1 2 70 1\n" + "2 3 20 1\n" + "1 3 90 0", "90 2");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A73");
	}
}
