package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB02Test extends TestBase {

	@Test
	void case1() {
		check("5 20", "Yes");
	}

	@Test
	void case2() {
		check("6 9", "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B02");
	}
}
