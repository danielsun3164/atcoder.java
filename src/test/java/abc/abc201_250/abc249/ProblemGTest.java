package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemGTest extends TestBase {

	@Test
	void case1() {
		check("4 2\n" + "1 1\n" + "3 2\n" + "2 2\n" + "0 1", "3");
	}

	@Test
	void case2() {
		check("1 2\n" + "3 4", "-1");
	}

	@Test
	void case3() {
		check("10 326872757\n" + "487274679 568989827\n" + "267359104 968688210\n" + "669234369 189421955\n"
				+ "1044049637 253386228\n" + "202278801 233212012\n" + "436646715 769734012\n" + "478066962 376960084\n"
				+ "491389944 1033137442\n" + "214977048 1051768288\n" + "803550682 1053605300", "1064164329");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/G");
	}
}
