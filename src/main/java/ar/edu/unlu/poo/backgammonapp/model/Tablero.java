package ar.edu.unlu.poo.backgammonapp.model;

import java.util.ArrayList;
import java.util.List;

public class Tablero {
    private static final int CANT_PUNTAS = 24;
    private final List<Punta> puntaList = new ArrayList<>();
    private final Barra barraBlancas = new Barra(ColorFicha.BLANCA);
    private final Barra barraNegras = new Barra(ColorFicha.NEGRA);
    private final Salida salidaBlancas = new Salida(ColorFicha.BLANCA);
    private final Salida salidaNegras = new Salida(ColorFicha.NEGRA);

    public Tablero(){
        for (int i = 0; i < CANT_PUNTAS; i++) {
            puntaList.add(new Punta(i+1));
        }
    }

    public void inicializar(){
        // Fichas negras
        inicializarFichas(24, ColorFicha.NEGRA, 2);
        inicializarFichas(13, ColorFicha.NEGRA, 5);
        inicializarFichas(8,  ColorFicha.NEGRA, 3);
        inicializarFichas(6,  ColorFicha.NEGRA, 5);
        // fichas blancas
        inicializarFichas(1,  ColorFicha.BLANCA, 2);
        inicializarFichas(12, ColorFicha.BLANCA, 5);
        inicializarFichas(17, ColorFicha.BLANCA, 3);
        inicializarFichas(19, ColorFicha.BLANCA, 5);
    }

    private void inicializarFichas(int numeroPunta, ColorFicha color, int cantidad) {
        Punta punta = getPunta(numeroPunta);
        for (int i = 0; i < cantidad; i++) {
            punta.agregarFicha(new Ficha(color));
        }
    }

    public boolean ejecutarMovimiento(int origen, int destino) {
        Punta puntaOrigen = getPunta(origen);
        Punta puntaDestino = getPunta(destino);

        if (puntaOrigen.estaVacia()) {
            return false;
        }

        Ficha fichaMovida = puntaOrigen.verTope();
        if (!puntaDestino.puedeRecibirFicha(fichaMovida)) {
            return false;
        }

        // Si hay 1 sola ficha rival en el destino, se captura y va a su barra
        if (!puntaDestino.estaVacia() && puntaDestino.getColor() != fichaMovida.getColor()) {
            Ficha fichaCapturada = puntaDestino.sacarFicha();
            enviarABarra(fichaCapturada);
        }

        puntaOrigen.sacarFicha();
        puntaDestino.agregarFicha(fichaMovida);
        return true;
    }

    private void enviarABarra(Ficha ficha) {
        if (ficha.getColor() == ColorFicha.NEGRA) {
            barraNegras.agregarFicha(ficha);
        } else {
            barraBlancas.agregarFicha(ficha);
        }
    }

    public Punta getPunta(int numeroPunta) {
        if (numeroPunta < 1 || numeroPunta > CANT_PUNTAS) {
            throw new IllegalArgumentException("El número de punta debe estar entre 1 y " + CANT_PUNTAS + ": " + numeroPunta);
        }
        return puntaList.get(numeroPunta - 1);
    }

    public int getCantidadEnBarra(ColorFicha colorFicha){
        if((colorFicha == barraNegras.getColor())){
            return barraNegras.getCantidadFichas();
        }
        return barraBlancas.getCantidadFichas();
    }

    public int getCantidadEnSalida(ColorFicha colorFicha){
        if(colorFicha == barraNegras.getColor()){
            return salidaNegras.getCantidadFichas();
        }
        return salidaBlancas.getCantidadFichas();
    }
}