package br.edu.insper.desagil.pi.camelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class OrganizadorTest {
    private Data data;
    private List<Tarefa> tarefas;

    @BeforeEach
    void setUp() {
        data = criaData(20);

        tarefas = new ArrayList<>();
        tarefas.add(criaTarefa(null, null));
        tarefas.add(criaTarefa(criaData(10), null));
        tarefas.add(criaTarefa(null, criaData(10)));
        tarefas.add(criaTarefa(criaData(10), criaData(20)));
        tarefas.add(criaTarefa(criaData(20), criaData(30)));
        tarefas.add(criaTarefa(criaData(30), criaData(40)));
    }

    @Test
    void folgado() {
        OrganizadorFolgado o = new OrganizadorFolgado(data, tarefas);
        assertEquals(30, o.proximaTarefa().getFim().timestamp());
    }

    @Test
    void empolgado() {
        OrganizadorEmpolgado o = new OrganizadorEmpolgado(data, tarefas);
        assertEquals(10, o.proximaTarefa().getFim().timestamp());
    }

    private Data criaData(int timestamp) {
        Data data = mock(Data.class);
        when(data.timestamp()).thenReturn(timestamp);
        return data;
    }

    private Tarefa criaTarefa(Data inicio, Data fim) {
        Tarefa tarefa = mock(Tarefa.class);
        when(tarefa.getInicio()).thenReturn(inicio);
        when(tarefa.getFim()).thenReturn(fim);
        return tarefa;
    }
}
