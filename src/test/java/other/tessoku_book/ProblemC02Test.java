package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC02Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "120 150 100 200 100", "350");
	}

	@Test
	void case2() {
		check("10\n" + "1 2 3 4 5 6 7 8 9 10", "19");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C02");
	}
}
