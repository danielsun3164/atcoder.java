package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA18Test extends TestBase {

	@Test
	void case1() {
		check("3 7\n" + "2 2 3", "Yes");
	}

	@Test
	void case2() {
		check("4 11\n" + "3 1 4 5", "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A18");
	}
}
