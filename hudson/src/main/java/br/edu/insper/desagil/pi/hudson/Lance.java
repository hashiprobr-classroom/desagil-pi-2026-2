package br.edu.insper.desagil.pi.hudson;

import java.time.LocalDateTime;

public class Lance {
    private LocalDateTime momento;
    private Comprador comprador;
    private double oferta;

    public Lance(LocalDateTime momento, Comprador comprador, double oferta) {
        this.momento = momento;
        this.comprador = comprador;
        this.oferta = oferta;
    }

    public LocalDateTime getMomento() {
        return momento;
    }

    public Comprador getComprador() {
        return comprador;
    }

    public double getOferta() {
        return oferta;
    }
}
