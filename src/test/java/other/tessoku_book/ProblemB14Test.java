package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB14Test extends TestBase {

	@Test
	void case1() {
		check("6 30\n" + "5 1 18 7 2 9", "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B14");
	}
}
