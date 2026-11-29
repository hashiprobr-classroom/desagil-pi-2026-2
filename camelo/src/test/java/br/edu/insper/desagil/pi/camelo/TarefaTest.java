package br.edu.insper.desagil.pi.camelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TarefaTest {
    private Tarefa t;

    @BeforeEach
    void setUp() {
        t = new Tarefa("estudar");
    }

    @Test
    void constroi() {
        assertEquals("estudar", t.getTitulo());
        assertNull(t.getInicio());
        assertNull(t.getFim());
        assertTrue(t.getTags().isEmpty());
    }

    @Test
    void mudaTitulo() {
        t.setTitulo("descansar");
        assertEquals("descansar", t.getTitulo());
    }

    @Test
    void naoAgenda() {
        Data inicio = criaData(100);
        Data fim = criaData(0);
        assertThrows(IllegalArgumentException.class, () -> {
            t.agenda(inicio, fim);
        });
    }

    @Test
    void agenda() {
        Data inicio = criaData(0);
        Data fim = criaData(100);
        t.agenda(inicio, fim);
        assertSame(inicio, t.getInicio());
        assertSame(fim, t.getFim());
    }

    @Test
    void tags() {
        t.adiciona("a");
        t.adiciona("b");
        t.adiciona("c");
        t.remove(1);
        assertEquals(List.of("a", "c"), t.getTags());
    }

    private Data criaData(int timestamp) {
        Data data = mock(Data.class);
        when(data.timestamp()).thenReturn(timestamp);
        return data;
    }
}
