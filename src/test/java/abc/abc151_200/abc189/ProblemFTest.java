package abc.abc151_200.abc189;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemFTest extends TestBase {

	ProblemFTest() {
		TOLERANCE = 1E-3d;
	}

	@Test
	void case1() {
		check("2 2 0\n" + "", 1.5d);
	}

	@Test
	void case2() {
		check("2 2 1\n" + "1", 2.0d);
	}

	@Test
	void case3() {
		check("100 6 10\n" + "11 12 13 14 15 16 17 18 19 20", "-1");
	}

	@Test
	void case4() {
		check("100000 2 2\n" + "2997 92458", 201932.2222d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC189/F");
	}
}
