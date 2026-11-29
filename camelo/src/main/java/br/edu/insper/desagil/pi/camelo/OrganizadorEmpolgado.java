package br.edu.insper.desagil.pi.camelo;

import java.util.List;

public class OrganizadorEmpolgado extends Organizador {
    public OrganizadorEmpolgado(Data data, List<Tarefa> tarefas) {
        super("Empolgado", data, tarefas);
    }

    @Override
    public boolean aceita(Tarefa tarefa) {
        return true;
    }
}
