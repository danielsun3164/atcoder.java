package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA05Test extends TestBase {

	@Test
	void case1() {
		check("3 6", "7");
	}

	@Test
	void case2() {
		check("3000 4000", "6498498");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A05");
	}
}
