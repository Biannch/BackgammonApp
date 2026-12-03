package ar.edu.unlu.poo.backgammonapp.model;

public class Barra extends ContenedorFicha{
    private final ColorFicha color;

    public Barra(ColorFicha color){
        this.color = color;
    }

    @Override
    public boolean puedeRecibirFicha(Ficha ficha) {
        return ficha.getColor() == this.color;
    }
}
