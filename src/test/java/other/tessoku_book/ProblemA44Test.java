package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA44Test extends TestBase {

	@Test
	void case1() {
		check("5 4\n" + "1 4 8\n" + "3 2\n" + "2\n" + "3 2", "2" + LF + "8");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A44");
	}
}
