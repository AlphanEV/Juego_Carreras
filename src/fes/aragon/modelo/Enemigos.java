package fes.aragon.modelo;

import javafx.scene.image.Image;
import java.util.Vector;
import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

//Esta clase contiene a todos los enemigos de la escena
public class Enemigos extends ComponentesJuego{
	public Vector<Enemigo> enemigos=new Vector<Enemigo>();//Todos los enemigos que van a haber
	
	//las posibles imagenes que puede tener
	String[] enemigosImagenes= {"CarroE1","CarroE2","CarroE3","CarroE4","CarroE5","CarroE6","CarroE7","CarroE10","CarroE8","CarroE9","Camion",};
	
	//Creamos la clase
	public Enemigos(int x, int y, String imagen, int velocidad) {
		super(x, y, imagen, velocidad);
		Random rand= new Random();
		//Creamos seis enemigos para todo el juego
		for (int i=0;i<6;i++) {
			String enemigoImagen = imagen+enemigosImagenes[rand.nextInt(10)]+".png";
			int vel=rand.nextInt(2,7);
			int xN=rand.nextInt(180,380);
			int yN = rand.nextInt(-40,0);
			enemigos.add(new Enemigo(xN,yN,enemigoImagen,vel));
		}
		
	}

	//Pintamos a todos los enemigos que contiene
	@Override
	public void pintar(GraphicsContext graficos) {
		for (Enemigo enem : enemigos) {
			Image imageEnem;
			if (enem.Puntos) {
			imageEnem=new Image("/fes/aragon/resource/CarroPuntos.png");
			}
			else {
			imageEnem=new Image(enem.imagen);
			}
			graficos.drawImage(imageEnem, enem.x, enem.y,32,32);
			graficos.strokeRect(enem.x, enem.y,32,32);
		}
	}

	@Override
	public void teclado(KeyEvent evento, boolean presiona) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void raton(KeyEvent evento) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void logicaCalculos() {
		// TODO Auto-generated method stub
		Random rand= new Random();
		for (Enemigo enem : enemigos) {
	//Movemos a los enemigos hacia abajo
		enem.y+=enem.velocidad;
		if(enem.y>=550) { //Si el enemigo salio de la pantalla lo reseteamos
			enem.resert();
		}
		enem.rectangulo.setY(enem.y);//movemos al recyangulo qmue lo mcontiene tambien
		}
	
	}

}
