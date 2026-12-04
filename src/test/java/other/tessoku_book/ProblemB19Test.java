package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB19Test extends TestBase {

	@Test
	void case1() {
		check("4 7\n" + "3 13\n" + "3 17\n" + "5 29\n" + "1 10", "40");
	}

	@Test
	void case2() {
		check("3 100\n" + "55 2\n" + "75 3\n" + "40 2", "4");
	}

	@Test
	void case3() {
		check("10 1000000000\n" + "80000000 99\n" + "11000000 119\n" + "12000000 150\n" + "15000000 174\n"
				+ "16000000 168\n" + "18000000 190\n" + "19000000 187\n" + "25000000 273\n" + "28000000 307\n"
				+ "30000000 319", "1986");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B19");
	}
}
