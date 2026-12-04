package other.tessoku_book;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemC16別回答Test extends TestBase {

	@Test
	void case1() {
		check("4 5 30\n" + "1 100 2 180\n" + "2 200 3 300\n" + "1 80 3 360\n" + "3 400 3 410\n" + "3 450 4 600", "3");
	}
}
