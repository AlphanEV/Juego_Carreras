package fes.aragon.controller;

import fes.aragon.modelo.Enemigos;
import fes.aragon.modelo.Fondo;
import fes.aragon.modelo.Carro;
import fes.aragon.modelo.Enemigo;
import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;

public class InicioController {
	private Scene escena; //la escena para ver la teclas
	private GraphicsContext graficos;//Pra poder pintar la escena
	private Enemigos enemigos;//Crea los enemigos
	private Image imagenFinal; //La imagen final
	private Fondo fondo; //La clase del fondo
	private double tiempoCh=0; //Momento en el que el coche fue chocado para lograr una animacion
	private Carro carro; //El jugador
	boolean chocado=false; //Si el jugador choco
	boolean inicio=true;//Si el juego ya fue iniciado
	private int puntosDelay=0; //Delay para evitar añadir muchos puntos
	private int puntos=0;//Puntos
	private boolean reducir=false; //Si hay que reducir

	@FXML
	private Canvas canvas; //el canvas
	
	//Este metodo inicia los eventos de la ventana
	public void iniciar() {
		componentesIniciar();
		pintar();
		eventosTeclado();
		ciclo();
	}

	//Este metodo inicia los componentes que se mueven
	private void componentesIniciar() {
		graficos = canvas.getGraphicsContext2D();
		enemigos = new Enemigos(20, 20, "fes/aragon/resource/", 1);
		fondo=new Fondo(50, 0,"/fes/aragon/resource/PistaAgua.png" , 7);
		carro=new Carro(250,400,"/fes/aragon/resource/Player.png",4);
	}

	//Este metodo hace que el juego avance
	public void ciclo() {
		long tiempoInicio = System.nanoTime(); //medimos cuando el programa se empieza a ejecutar
		AnimationTimer tiempo = new AnimationTimer() {
			@Override
			public void handle(long tiempoActual) {
				double t = (tiempoActual - tiempoInicio) / 1000000000.0; //Medimos cuanto tiempo tiene desde que
																		//empezo el juego
				//Si el auto fue chocado tomamos el tiempo de cuando para hacer la
				//Animacion de regresarlo
				if (chocado) {
					tiempoCh=System.nanoTime();
					chocado=false;
				}

				if ((int)t*2<40) //Agregamos un limite para no acelerar infinitamente
				fondo.setVelocidad((int)t*2);//Aceleramos el fondo para dar ilusion de que el auto acelera
				
				//Hacemos una animacion para regresar el auto
				if (((System.nanoTime()-tiempoCh)/1000000000.0)>=0.5) {
					carro.imagen=new Image("/fes/aragon/resource/Player.png");//Cambiamos la imagen
					fondo.chocado=false;
					if (reducir) {
					carro.reducirVida();//Reducimos la vida
					reducir=false;//Evitamos reducir la vida infinitamente
					}
				}
				// personajeA.setTiempo(t);
				calculosLogica();//Calculamos la nueva poscicion y los eventos
				pintar();//Pintamos

			}

		};
		tiempo.start();//Comenzamos el hilo
	}

	//Calculamos los eventos en cada escena
	private void calculosLogica() {
		this.enemigos.logicaCalculos();//Avanzamos a los enemigos
		int carX=carro.getX();//Asignamos a una variable para no escribir mucho
		int carY=carro.getY();
		int i =0; //Para llevar un registro de cual auto con puntos eliminar
		int eliminar =-1; //Para saber exactamente cual eliminar
		for (Enemigo enem : enemigos.enemigos) {
			int eX=enem.getX();
			if ((carY>=enem.getY()&&carY<=enem.getY()+32 )&& //Calculamos colisicon segun sus tamaño
					 ( (carX>=eX&&carX<eX+32)||(carX+29>=eX&&carX+29<eX+32))&& !enem.Puntos //Para no añadir puntos
		    ){
				chocado=true;//El coche pue tocado por un enemigo normal mpor lo tanto se choca
				fondo.chocado=true; //Para relentizar el fondo
			reducir=true; //Para reducir una vida
			}else if ((carY>=enem.getY()&&carY<=enem.getY()+32 )&& //Calculamos lo mismo pero esta vez si añadimos puntos
					 ( (carX>=eX&&carX<eX+32)||(carX+29>=eX&&carX+29<eX+32) )
		    ){
				eliminar=i;//Asignamos cual eliminar
				puntos+=100;
			}
			i++;//Aumentamos el contador
		}
		if (eliminar!=-1) {//Si uno se debe eliminar esta condicion se cumple
			this.enemigos.enemigos.get(eliminar).resert();;
		}
			
	if(carro.paredChoque) {//Si el auto toco una pared no reducimos puntos solo lo regresamos
		fondo.chocado=true;
		chocado=true;
	}
		this.fondo.logicaCalculos();//calculamos el siguiente fondo
		this.carro.logicaCalculos();//Calculamos el siguiente movimiento del carro
	}
	//Este metodo pinta a cada objeto segun la poscicion que deria tener
	private void pintar() {
		if (fondo.terminado) {
			imagenFinal=new Image("/fes/aragon/resource/Ganaste.png"); //ponemos la imagen ganadora
			graficos.drawImage(imagenFinal, 0, 0,600,600);
			return;
		}
		if (carro.getVidas()<=0) {//Cuando el auto ya no tenga vidas
			graficos.clearRect(0, 0, 600, 600);
			//Pintamos los efectos
			carro.imagen=new Image("/fes/aragon/resource/Explosion.png"); 
			imagenFinal=new Image("/fes/aragon/resource/Perdiste.png");
			carro.pintar(graficos);
			graficos.drawImage(imagenFinal, 0, 0,600,600);
			return;
		}
		//Si el juego todavia no empieza pintamos la imagen del principio
		if (inicio) {
			imagenFinal=new Image("/fes/aragon/resource/PantallaIn.png"); //Cambiar por imagen del iNICIO
			graficos.drawImage(imagenFinal, 0, 0,600,600);
			return;
		}
		//Pintamos los componentes movibles del juego
		this.fondo.pintar(graficos);
		this.enemigos.pintar(graficos);
		if (fondo.chocado) {
			carro.imagen=new Image("/fes/aragon/resource/Choque.png");
		}
		this.carro.pintar(graficos);
		if (puntosDelay==10) {
			puntos+=1;
			puntosDelay=0;
		}
		//Pintamos la puntuacion y las vidas de jugador
		graficos.fillText("Puntos:"+puntos, 100, 50, 200);
		graficos.fillText("Vidas:"+carro.getVidas(), 100, 75, 200);
		puntosDelay+=1;
	}
	//este emtodo asigna la escena
	public void setEscena(Scene escena) {
		this.escena = escena;
		
	}
	
	//Este metodo asigna las funciones correspondientes a los eventos de la ventana 
	private void eventosTeclado() {
	//Este metodo mueve al carro e inicia el juego
		escena.setOnKeyPressed(new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent arg0) {				
				carro.teclado(arg0,true);
				if (arg0.getCode().toString()=="ENTER") {//Si se aprieta enter el juego
														 //Puede comenzar
					inicio=false;
				}
				
			}			
		});
		//Este metodo asegura que el auto se deje de mover cuando
		//Se sueltan las teclas
		escena.setOnKeyReleased(new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent arg0) {
				carro.teclado(arg0,false);
			
			}
			
		});
		
	}
}
