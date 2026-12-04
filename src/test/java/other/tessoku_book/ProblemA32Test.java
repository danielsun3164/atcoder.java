package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA32Test extends TestBase {

	@Test
	void case1() {
		check("8 2 3", "First");
	}

	@Test
	void case2() {
		check("6 2 3", "Second");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A32");
	}
}
