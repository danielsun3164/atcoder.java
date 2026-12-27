package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemE別回答3Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "1 2 3 4 5\n" + "1 2 2 4 3\n" + "7\n" + "1 1\n" + "2 2\n" + "2 3\n" + "3 3\n" + "4 4\n" + "4 5\n"
				+ "5 5", "Yes" + LF + "Yes" + LF + "Yes" + LF + "No" + LF + "No" + LF + "Yes" + LF + "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/E");
	}
}
