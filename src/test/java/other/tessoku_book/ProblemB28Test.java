package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB28Test extends TestBase {

	@Test
	void case1() {
		check("6", "8");
	}

	@Test
	void case2() {
		check("8691200", "922041576");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B28");
	}
}
