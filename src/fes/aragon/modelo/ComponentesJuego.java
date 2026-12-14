package fes.aragon.modelo;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
//Esta clase da los atributos y metodos basicos para la todos los elementos del juego 
public abstract class ComponentesJuego {
	//La poscicion
	protected int x;
	protected int y;
	//La imagen
	protected String imagen;
	//Su movimiento
	protected int velocidad;
	
	
	//CReamos la clase
	public ComponentesJuego(int x, int y, String imagen, int velocidad) {
		super();
		this.x = x;
		this.y = y;
		this.imagen = imagen;
		this.velocidad = velocidad;
	}
	
	//Regresamos la clase
	public int getX() {
		return x;
	}

	//Ponemos la X
	public void setX(int x) {
		this.x = x;
	}

	//Regresamos la Y
	public int getY() {
		return y;
	}

	//Ponemos la Y
	public void setY(int y) {
		this.y = y;
	}

	//Regresamos la imagen
	public String getImagen() {
		return imagen;
	}

	//Ponemos la imagen
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	//Obetemos la velocidad
	public int getVelocidad() {
		return velocidad;
	}

	//Ponemos la velocidad
	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}

	//Otros metods que las subclases deben implementar
	public abstract void pintar(GraphicsContext graficos);
	public abstract void teclado(KeyEvent evento,boolean presiona);
	public abstract void raton(KeyEvent evento);
	public abstract void logicaCalculos();
}
