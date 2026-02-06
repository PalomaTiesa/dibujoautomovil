package repaso;

import processing.core.PApplet;
import models.Borde;
import models.Diemension;
import models.Posicion;
import models.Caja;
import models.Circulo;

public class Repaso extends PApplet {  
    
   Caja caja1;
   Caja caja2;
   Circulo circulo1;
   
   
    public static void main(String[] args) {
        
        PApplet.main(Repaso.class);
    }
    
    @Override
    public void settings(){
        size(Config.ANCHO, Config.ALTO);
    }
    
@Override
public void setup(){
    caja1 = new Caja();
    caja2 = new Caja();

    circulo1 = new Circulo(new Posicion(300, 300), 100, new Borde(2, 0), 0);

    
    // Posiciones fijas
    caja1.getPosicion().setX(100);
    caja1.getPosicion().setY(100);

    caja2.getPosicion().setX(300);
    caja2.getPosicion().setY(300);
}

    
@Override
public void draw(){

    circulo1.dibujar(this);

    
    // ===== CIELO =====
    background(135, 206, 235); // azul cielo
    
    // ===== SUELO =====
    fill(34, 139, 34); // verde
    noStroke();
    rect(0, height/2, width, height/2); // mitad inferior
    
    // ===== SOL =====
    fill(255, 204, 0); // amarillo
    stroke(255, 170, 0);
    strokeWeight(3);
    ellipse(500, 100, 100, 100); // posición del sol
    
    // ===== CARRO =====
    
    // Carrocería
    fill(255, 0, 0);  
    stroke(0);
    strokeWeight(2);
    rect(200, 350, 200, 60);  
    
    // Parte superior
    rect(240, 310, 120, 50);
    
    // Ruedas
    fill(0); 
    ellipse(240, 420, 50, 50);  
    ellipse(360, 420, 50, 50);  
}


}