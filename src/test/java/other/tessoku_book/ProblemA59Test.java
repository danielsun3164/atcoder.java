package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA59Test extends TestBase {

	@Test
	void case1() {
		check("8 4\n" + "1 3 16\n" + "1 6 24\n" + "2 4 8\n" + "2 1 7", "24" + LF + "40");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A59");
	}
}
