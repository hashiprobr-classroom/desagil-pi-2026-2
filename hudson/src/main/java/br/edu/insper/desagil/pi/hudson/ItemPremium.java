package br.edu.insper.desagil.pi.hudson;

public class ItemPremium extends Item {
    private static final int OFERTA_MINIMA = 1000000;

    public ItemPremium(String nome, double minimo) {
        super(nome, minimo);
    }

    @Override
    public void fazLance(Comprador comprador, double oferta) {
        if (oferta >= OFERTA_MINIMA) {
            super.fazLance(comprador, oferta);
        }
    }
}
