package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB32Test extends TestBase {

	@Test
	void case1() {
		check("8 2\n" + "2 3", "First");
	}

	@Test
	void case2() {
		check("6 2\n" + "2 3", "Second");
	}

	@Test
	void case3() {
		check("20 3\n" + "6 1 3", "Second");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B32");
	}
}
