package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA19Test extends TestBase {

	@Test
	void case1() {
		check("4 7\n" + "3 13\n" + "3 17\n" + "5 29\n" + "1 10", "40");
	}

	@Test
	void case2() {
		check("4 100\n" + "25 47\n" + "25 53\n" + "25 62\n" + "25 88", "250");
	}

	@Test
	void case3() {
		check("10 285\n" + "29 8000\n" + "43 11000\n" + "47 10000\n" + "51 13000\n" + "52 16000\n" + "66 14000\n"
				+ "72 25000\n" + "79 18000\n" + "82 23000\n" + "86 27000", "87000");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A19");
	}
}
