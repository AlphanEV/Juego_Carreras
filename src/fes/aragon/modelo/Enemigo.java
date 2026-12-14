package fes.aragon.modelo;

import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.shape.Rectangle;

public class Enemigo extends ComponentesJuego{

	public boolean Puntos;
	public Rectangle rectangulo;
	//public Image imageEnem;

	//Creamos al enemigo
	public Enemigo(int x, int y, String imagen, int velocidad) {
		super(x, y, imagen, velocidad);
		rectangulo=new Rectangle(x, y, 32	,32);//Le damos una poscicion al azar
		Random rand = new Random();//creamos un objeto tandom
		Puntos=rand.nextFloat()>0.80?true:false;//La probabilidad e que el objeto de puntos
		//imageEnem= new Image(imagen);
	}
	
	//Estew metodo reinica al enemigo para dar la iluscion de que es otro
	public void resert() {
		Random rand = new Random();//creamos un objeto random
			int xN=rand.nextInt(180,380);// Le damos una poscicion al azar
			int yN = rand.nextInt(-40,0);//Lo hacemos aparecer fuera de la pantalla
			int vel = rand.nextInt(2,7);//Le asignamos una velocidad diferente
			//Las posibles imagen que el auto puede tener
			String[] enemigosImagenes= {"CarroE1","CarroE2","CarroE3","CarroE4","CarroE5","CarroE6","CarroE7","CarroE10","CarroE8","CarroE9","Camion",};
			//escojemos cual imagen va a tener
			String enemigoImagen = "/fes/aragon/resource/"+enemigosImagenes[rand.nextInt(enemigosImagenes.length)]+".png";
			//Asiganmos los nuevo valores
			this.y=yN;
			this.x=xN;
			this.velocidad=vel;
			this.imagen=enemigoImagen;
			this.Puntos=rand.nextFloat()>0.70?true:false;
	}
	
	//IMplementamos los metodos de la clase

	@Override
	public void pintar(GraphicsContext graficos) {
	}

	@Override
	public void teclado(KeyEvent evento, boolean presiona) {
	}

	@Override
	public void raton(KeyEvent evento) {
	}

	@Override
	public void logicaCalculos() {
	}

}
