package ar.edu.unlu.poo.backgammonapp.model;

public class Punta extends ContenedorFicha {
    private final int indice;

    public Punta(int indice){
        this.indice = indice;
    }

    public int getIndice(){
        return indice;
    }

    public boolean esVulnerable() {
        return getCantidadFichas() == 1;
    }

    @Override
    public boolean puedeRecibirFicha(Ficha ficha){
        return estaVacia() || getColor() == ficha.getColor() || esVulnerable();
    }
}
