package arc.arc001_050.arc001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("........\n" + "........\n" + ".......Q\n" + "........\n" + "..Q.....\n" + "........\n" + ".Q......\n"
				+ "........",
				"Q.......\n" + "....Q...\n" + ".......Q\n" + ".....Q..\n" + "..Q.....\n" + "......Q.\n" + ".Q......\n"
						+ "...Q....");
	}

	@Test
	void case2() {
		check(".....Q..\n" + ".Q......\n" + "........\n" + "........\n" + "........\n" + "Q.......\n" + "........\n"
				+ "........", "No Answer");
	}
}
