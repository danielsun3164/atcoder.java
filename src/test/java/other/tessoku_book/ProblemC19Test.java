package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC19Test extends TestBase {

	@Test
	void case1() {
		check("3 11 4\n" + "4 70\n" + "6 50\n" + "9 100", "440");
	}

	@Test
	void case2() {
		check("1 100 60\n" + "39 1", "-1");
	}

	@Test
	void case3() {
		check("6 100 30\n" + "19 1700000000\n" + "44 1400000000\n" + "44 1900000000\n" + "57 1600000000\n"
				+ "78 1300000000\n" + "91 1500000000", "100800000000");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C19");
	}
}
