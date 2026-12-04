package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA53Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "1 2420\n" + "1 1650\n" + "2", "1650");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A53");
	}
}
