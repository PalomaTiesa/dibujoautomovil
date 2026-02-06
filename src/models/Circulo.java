package models;

import processing.core.PApplet;

public class Circulo {

    private Posicion posicion;
    private int diametro;
    private int color;
    private Borde borde;

    // Constructor por defecto
    public Circulo() {
        this(new Posicion(300, 300), 100, new Borde(), 255);
    }

    // Constructor completo
    public Circulo(Posicion posicion, int diametro, Borde borde, int color) {
        this.posicion = posicion;
        this.diametro = diametro;
        this.borde = borde;
        this.color = color;
    }

    // Getters
    public Posicion getPosicion() {
        return posicion;
    }

    public int getDiametro() {
        return diametro;
    }

    public int getColor() {
        return color;
    }

    public Borde getBorde() {
        return borde;
    }

    // Setters
    public void setDiametro(int diametro) {
        if (diametro > 0) {
            this.diametro = diametro;
        }
    }

    public void setColor(int color) {
        if (color >= 0) {
            this.color = color;
        }
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public void setBorde(Borde borde) {
        this.borde = borde;
    }

    // Método dibujar
    public void dibujar(PApplet p) {
        p.stroke(borde.getColor());
        p.strokeWeight(borde.getAncho());
        p.fill(color);

        p.ellipse(
            posicion.getX(),
            posicion.getY(),
            diametro,
            diametro
        );
    }
}
