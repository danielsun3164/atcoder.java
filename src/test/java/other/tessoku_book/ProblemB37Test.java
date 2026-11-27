package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB37Test extends TestBase {

	@Test
	void case1() {
		check("4", "10");
	}

	@Test
	void case2() {
		check("288", "2826");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B37");
	}
}
