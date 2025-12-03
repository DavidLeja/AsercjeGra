import org.example.Gra;
import static org.junit.jupiter.api.Assertions.*;

public class Test {

    @org.junit.jupiter.api.Test
    public void testRuchNaLiczbe() {
        Gra g = new Gra();
        assertEquals(2, g.ruchNaLiczbe("A"));
        assertEquals(1, g.ruchNaLiczbe("Y"));
        assertEquals(3, g.ruchNaLiczbe("Z"));
    }

    @org.junit.jupiter.api.Test
    public void testWynikRundy() {
        Gra g = new Gra();
        assertEquals(3, g.wynikRundy("A", "X"));
        assertEquals(6, g.wynikRundy("B", "Z"));
        assertEquals(0, g.wynikRundy("C", "Y"));
    }

    @org.junit.jupiter.api.Test
    public void testPktZaRunde() {
        Gra g = new Gra();
        assertEquals(3 + 2, g.pktZaRunde("A", "Y"));
        assertEquals(6 + 1, g.pktZaRunde("B", "X"));
    }

    @org.junit.jupiter.api.Test
    public void testSuma() {
        Gra g = new Gra();
        String[] inp = {"A Y", "B X", "C Z"};
        int suma = g.pktZaRunde("A", "Y") + g.pktZaRunde("B", "X") + g.pktZaRunde("C", "Z");
        assertEquals(suma, g.suma(inp));
    }
}
