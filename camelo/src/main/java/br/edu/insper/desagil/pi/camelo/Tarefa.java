package br.edu.insper.desagil.pi.camelo;

import java.util.ArrayList;
import java.util.List;

public class Tarefa {
    private String titulo;
    private Data inicio;
    private Data fim;
    private List<String> tags;

    public Tarefa(String titulo) {
        this.titulo = titulo;
        this.inicio = null;
        this.fim = null;
        this.tags = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Data getInicio() {
        return inicio;
    }

    public Data getFim() {
        return fim;
    }

    public List<String> getTags() {
        return tags;
    }

    public void agenda(Data inicio, Data fim) {
        if (inicio != null && fim != null && inicio.timestamp() >= fim.timestamp()) {
            throw new IllegalArgumentException("início deve ser antes do fim");
        }
        this.inicio = inicio;
        this.fim = fim;
    }

    public void adiciona(String s) {
        tags.add(s);
    }

    public void remove(int i) {
        tags.remove(i);
    }
}
