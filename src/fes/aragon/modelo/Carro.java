package fes.aragon.modelo;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.shape.Rectangle;

public class Carro extends ComponentesJuego {
	private Rectangle r;//El cuadrado del carro
	//Las variables para el movimiento
	private boolean derecha = false;
	private boolean izquierda = false;
	private boolean arriba = false;
	private boolean abajo = false;
	//Si choco con una pared
	public boolean paredChoque = false;
	//La cantidad para regresar
	private int regresar=0;
	//Si se debe regresar
	private boolean regresarBool=false;
	//tamaño del coche
	private int ancho=29;
	//Numero de vidas
	private int vidas=5;
	//Imagen de carro
	public Image imagen;


	//Creamos el carro
	public Carro(int x, int y, String imagen, int velocidad) {
		super(x, y, imagen, velocidad);
		
		//Le asignamos su imagen
		this.imagen = new Image(imagen);
		//Creamos el rectangulo
		r = new Rectangle(x, y, ancho, 50);
	}

	//pintamos el carro
	@Override
	public void pintar(GraphicsContext graficos) {
		graficos.drawImage(imagen, x, y,ancho,50);
		graficos.strokeRect(r.getX(), r.getY(), r.getWidth(), 50);
		//|graficos.fillRect(x+40,y,5,100);
	}

	//Movemos el auto
	@Override
	public void teclado(KeyEvent evento, boolean presiona) {
		
		if (presiona && vidas>0) {//si se piuede mover y todavia tiene vidas
			switch (evento.getCode().toString()) {//Movemos segun la tecla presionada
			case "RIGHT":
				derecha = true;
				break;
			case "LEFT":
				izquierda = true;
				break;
			case "UP":
				arriba = true;
				break;
			case "DOWN":
				abajo = true;
				break;

			}
		} else {//Dejamos de mover
			switch (evento.getCode().toString()) {
			case "RIGHT":
				derecha = false;
				break;
			case "LEFT":
				izquierda = false;
				break;
			case "UP":
				arriba = false;
				break;
			case "DOWN":
				abajo = false;
				break;

			}
		}

	}

	@Override
	public void raton(KeyEvent evento) {
		
	}

	@Override
    public void logicaCalculos() {
            int valor=120;
            if(x>=(500-valor)||x<=valor+60)//En caso de ser verdadero entonces choqo con alguna pared
            {
            	paredChoque=true;
            }else{
            	paredChoque=false;//Para evitar que solo sea true
            }
            if (paredChoque) {
            	regresarBool=true;//Le decimos que queremos regresar
            }
            if (regresarBool) {//Regresamos al auto al centro
            	regresar+=1;
            	if (regresar%3==0) {
            		int val = (x>300?-1:1);//Escojemos la direccion para regresar  
            		x+=val;//regresamos
            	}
            	if (regresar>=61)regresarBool=false;//Si ya llego al centro dejamos de regresar
            }else {
            		regresar=0;
            		paredChoque=false;
            	}
            	

            //Movemos segun su velocidad
            if (derecha && x<(510-valor)) {//Evitamos que se salga de la carretera
                    x += velocidad;
            }
            if (izquierda && x>valor+60) {//Evitamos que se salga de la carretera
                    x -= velocidad;
            }
            if (arriba && y>350) {//Evitamos que se salga
                    y -= velocidad;
            }
            if (abajo&& y<550) {//Evitamos que se salga
                    y += velocidad;
            }
            this.r.setX(x);//movemos el rectangulo
            this.r.setY(y);
    }
	
	//Este metodo reduce en uno las vidas
	public void reducirVida() {
		vidas-=1;
	}
	
	//Este metodo cambia la imagen del auto
	public void setImage(String str) {
		this.imagen=new Image(str);
	}
	
	//Este metodo regresa la cantidad de vidas
	public int getVidas() {
		return vidas;
	}

}
