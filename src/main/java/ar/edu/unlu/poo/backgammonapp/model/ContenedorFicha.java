package ar.edu.unlu.poo.backgammonapp.model;

import java.util.ArrayDeque;
import java.util.ArrayList;

public abstract class ContenedorFicha{
    private final ArrayDeque<Ficha> fichaStack = new ArrayDeque<>(); // Atributo compartido (estado)

    public boolean agregarFicha(Ficha ficha) {
        if (ficha == null || !puedeRecibirFicha(ficha)) {
            return false;
        }
        fichaStack.push(ficha);
        return true;
    }

    public Ficha sacarFicha() {
        return fichaStack.isEmpty() ? null : fichaStack.pop();
    }

    public Ficha verTope() {
        return fichaStack.peek();
    }

    public boolean estaVacia(){
        return fichaStack.isEmpty();
    }

    public ColorFicha getColor() {
        return estaVacia() ? null : fichaStack.peek().getColor();
    }

    public int getCantidadFichas(){ // Metodo ya implementado que funciona igual para todos
        return this.fichaStack.size();
    }

    // Metodo abstracto: cada subclase decide sus propias reglas para aceptar una ficha
    public abstract boolean puedeRecibirFicha(Ficha ficha);
}

