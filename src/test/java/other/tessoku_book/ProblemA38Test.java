package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA38Test extends TestBase {

	@Test
	void case1() {
		check("5 3\n" + "1 2 22\n" + "2 3 16\n" + "3 5 23", "100");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A38");
	}
}
