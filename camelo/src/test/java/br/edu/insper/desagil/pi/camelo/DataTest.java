package br.edu.insper.desagil.pi.camelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataTest {
    private Data d;

    @Test
    void tudoAbaixo() {
        d = new Data(1969, 0, 0);
        assertEquals(1, d.getDia());
        assertEquals(1, d.getMes());
        assertEquals(1970, d.getAno());
        assertEquals(0, d.timestamp());
    }

    @Test
    void mesAcima() {
        d = new Data(2026, 13, 1);
        assertEquals(12, d.getMes());
    }

    @Test
    void diaAcima() {
        d = new Data(2026, 1, 32);
        assertEquals(31, d.getDia());

        d = new Data(2024, 2, 32); // bissexto
        assertEquals(29, d.getDia());

        d = new Data(2026, 2, 32); // normal
        assertEquals(28, d.getDia());

        d = new Data(2026, 3, 32);
        assertEquals(31, d.getDia());

        d = new Data(2026, 4, 32);
        assertEquals(30, d.getDia());

        d = new Data(2026, 5, 32);
        assertEquals(31, d.getDia());

        d = new Data(2026, 6, 32);
        assertEquals(30, d.getDia());

        d = new Data(2026, 7, 32);
        assertEquals(31, d.getDia());

        d = new Data(2026, 8, 32);
        assertEquals(31, d.getDia());

        d = new Data(2026, 9, 32);
        assertEquals(30, d.getDia());

        d = new Data(2026, 10, 32);
        assertEquals(31, d.getDia());

        d = new Data(2026, 11, 32);
        assertEquals(30, d.getDia());

        d = new Data(2026, 12, 32);
        assertEquals(31, d.getDia());
    }

    @Test
    void hoje() {
        d = new Data(2026, 9, 29);
        assertEquals(29, d.getDia());
        assertEquals(9, d.getMes());
        assertEquals(2026, d.getAno());
        assertEquals(20725, d.timestamp());
    }
}
