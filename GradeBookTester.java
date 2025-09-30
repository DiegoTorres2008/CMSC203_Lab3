package pack;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.Test;

class GradeBookTester {
	private GradeBook g1;
	private GradeBook g2;
	
	@BeforeEach
	public void setUp() throws Exception {
		g1 = new GradeBook(5);
		g2 = new GradeBook(5);
		
		g1.addScore(85.0);
		g1.addScore(92.5);
		g1.addScore(78.0);
		
		g2.addScore(100.0);
		g2.addScore(95.0);
	}

	@Test
	void testAddScore() {
		assertEquals("85.0 92.5 78.0", g1.toString());
		assertEquals(3, g1.getScoreSize());
		
		assertEquals("100.0 95.0", g2.toString());
        assertEquals(2, g2.getScoreSize());
	}

	@Test
	void testSum() {
		assertEquals(85.0 + 92.5 + 78.0, g1.sum(), 0.001);
        assertEquals(100.0 + 95.0, g2.sum(), 0.001);
	}

	@Test
	void testMinimum() {
		assertEquals(78.0, g1.minimum(), 0.001);
        assertEquals(95.0, g2.minimum(), 0.001);
	}

	@Test
	void testFinalScore() {
		assertEquals((85.0 + 92.5 + 78.0) - 78.0, g1.finalScore(), 0.001);
        assertEquals((100.0 + 95.0) - 95.0, g2.finalScore(), 0.001);
	}

	@AfterEach
	public void tearDown() throws Exception {
		g1 = null;
		g2 = null;
	}
}
