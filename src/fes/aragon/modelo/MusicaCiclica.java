package fes.aragon.modelo;

import java.io.BufferedInputStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

public class MusicaCiclica implements Runnable {

	private BufferedInputStream buffer = null;
	private Player player = null;
	private FileInputStream archivo;
	private String nombreArchivo;//El nombre del archivo

	//Creamos la calse
	public MusicaCiclica(String archivo) {
		this.nombreArchivo = archivo;
		try {
			this.archivo = new FileInputStream(
					this.getClass().getResource("/fes/aragon/resource/" + nombreArchivo + ".mp3").toURI().getPath());//Damos el path del archivo
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	//Esta clase ejecuta la musica y la resetea cuando se acaba
	@Override
	public void run() {
		try {
			buffer = new BufferedInputStream(archivo);
			player = new Player(buffer);
			player.play();
			while (true) {
				if (player.isComplete()) {
					archivo.close();
					try {
						this.archivo = new FileInputStream(
								this.getClass().getResource("/fes/aragon/resource/" + nombreArchivo + ".mp3").toURI().getPath());
					} catch (URISyntaxException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					buffer = new BufferedInputStream(archivo);

					player = new Player(buffer);
					player.play();

				}

			}

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JavaLayerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
