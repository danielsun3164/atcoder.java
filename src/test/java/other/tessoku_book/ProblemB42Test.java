package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB42Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "2 8\n" + "4 -5\n" + "5 -3\n" + "-4 1\n" + "-2 -3", "18");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B42");
	}
}
