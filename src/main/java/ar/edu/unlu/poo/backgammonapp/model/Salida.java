package ar.edu.unlu.poo.backgammonapp.model;

public class Salida extends ContenedorFicha{
    private final ColorFicha color;

    public Salida(ColorFicha color){
        this.color = color;
    }

    public boolean estaCompleta(){
        return getCantidadFichas() == 15;
    }

    @Override
    public boolean puedeRecibirFicha(Ficha ficha) {
        return ficha.getColor() == this.color;
    }
}
