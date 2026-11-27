package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB55Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "2 30\n" + "1 10\n" + "2 30\n" + "1 40\n" + "2 30", "-1" + LF + "20" + LF + "10");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B55");
	}
}
