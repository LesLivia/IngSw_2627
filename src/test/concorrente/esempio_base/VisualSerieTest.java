package concorrente.esempio_base;

import concorrente.pattern_concorrenti.data_race.Serie;
import concorrente.pattern_concorrenti.data_race.ThreadDecrementaVisual;
import concorrente.pattern_concorrenti.data_race.ThreadIncrementaVisual;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VisualSerieTest {
    static Serie serieTest;

    @BeforeAll
    public static void setUp() {
        serieTest = new Serie(1000);
    }

    @RepeatedTest(1000)
    public void incrementa_test() {
        ThreadIncrementaVisual t1 = new ThreadIncrementaVisual(serieTest);
        ThreadDecrementaVisual t2 = new ThreadDecrementaVisual(serieTest);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        assertEquals(1000, serieTest.getVisualizzazioni());
    }

}
