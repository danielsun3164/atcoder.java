package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB29Test extends TestBase {

	@Test
	void case1() {
		check("6 3", "216");
	}

	@Test
	void case2() {
		check("123456789 123456789012345678", "3599437");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B29");
	}
}
