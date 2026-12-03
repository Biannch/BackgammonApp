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

    private void inicializarFichas(int indiceLista, ColorFicha color, int cantidad){
        Punta punta = puntaList.get(indiceLista-1);
        for (int i = 0; i < cantidad; i++) {
            punta.agregarFicha(new Ficha(color));
        }
    }

    public boolean ejecutarMovimiento(int origen, int destino){
        Punta puntaOrigen = getPunta(origen);
        Punta puntaDestino = getPunta(destino);
        Ficha ficha = puntaOrigen.sacarFicha();
        if(puntaDestino.agregarFicha(ficha)){
            return true;
        }
        else{
            puntaOrigen.agregarFicha(ficha);
            return false;
        }
    }

    public Punta getPunta(int i){
        return puntaList.get(i);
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