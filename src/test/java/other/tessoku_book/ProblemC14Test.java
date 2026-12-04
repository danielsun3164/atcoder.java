package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC14Test extends TestBase {

	@Test
	void case1() {
		check("6 7\n" + "1 2 15\n" + "1 4 20\n" + "2 3 65\n" + "2 5 4\n" + "3 6 50\n" + "4 5 30\n" + "5 6 8", "4");
	}

	@Test
	void case2() {
		check("5 6\n" + "1 2 10\n" + "1 3 10\n" + "1 4 10\n" + "2 5 20\n" + "3 5 20\n" + "4 5 20", "5");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C14");
	}
}
