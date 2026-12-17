package abc.abc151_200.abc181;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemFTest extends TestBase {

	ProblemFTest() {
		TOLERANCE = 1E-4d;
	}

	@Test
	void case1() {
		check("2\n" + "0 -40\n" + "0 40", 40.0d);
	}

	@Test
	void case2() {
		check("4\n" + "0 -10\n" + "99 10\n" + "0 91\n" + "99 -91", 50.5d);
	}

	@Test
	void case3() {
		check("10\n" + "-90 40\n" + "20 -30\n" + "0 -90\n" + "10 -70\n" + "80 70\n" + "-90 30\n" + "-20 -80\n"
				+ "10 90\n" + "50 30\n" + "60 -70", 33.541019662496845446d);
	}

	@Test
	void case4() {
		check("10\n" + "65 -90\n" + "-34 -2\n" + "62 99\n" + "42 -13\n" + "47 -84\n" + "84 87\n" + "16 -78\n"
				+ "56 35\n" + "90 8\n" + "90 19", 35.003571246374276203d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC181/F");
	}
}
