package fes.aragon.modelo;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;

//Esta clase crea el fondo
public class Fondo extends ComponentesJuego {
	private Image imagen;
	private int tarde=0;
	public boolean chocado=false;
	public boolean terminado=false;
	private int distanciaRec=0;

	public Fondo(int x, int y, String imagen, int velocidad) {
		super(x, y, imagen, velocidad);
		y=-1500;//Creamos la clase hacia arriba para bajarla despues
		this.imagen=new Image(imagen);
	}

	//Pintamos el fondo
	@Override
	public void pintar(GraphicsContext graficos) {
		graficos.clearRect(0, 0, 1000, 1000);
		graficos.drawImage(imagen, x, y);

	}

	@Override
	public void teclado(KeyEvent evento,boolean presiona) {
		// TODO Auto-generated method stub

	}

	@Override
	public void raton(KeyEvent evento) {

	}

	//Movemos la imagen hacia abajo
	@Override
	public void logicaCalculos() {
		distanciaRec+=velocidad;
		if (distanciaRec>=100000) {terminado=true;}//Si ya recorrio cierta distancia el juego termina
		if (!chocado) {
		y += velocidad;
		}else {
			tarde+=1;
			if (tarde==3) {
				y += velocidad;
				tarde=0;
			}
			
		}
	
		if (y >= 30) {
			y = -800;
		}

	}

}
