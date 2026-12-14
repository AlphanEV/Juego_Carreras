package fes.aragon;
	
import fes.aragon.controller.InicioController;
import fes.aragon.modelo.MusicaCiclica;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.fxml.FXMLLoader;


public class Main extends Application {
	//metodo que comienza la pantalla
	@Override
	public void start(Stage primaryStage) {
		try {
			//cargamos el archivo xml
			FXMLLoader root=new FXMLLoader(getClass().getResource("/fes/aragon/fxml/Inicio.fxml"));
			Scene scene = new Scene(root.load());
			scene.getStylesheets().add(getClass().getResource("/fes/aragon/css/application.css").toExternalForm());
			InicioController inicio=root.getController();
			//le damos a el controller la cpacidad de ver la teclas que se presionan
			inicio.setEscena(scene);
			//Comenzamos el controller
			inicio.iniciar();	
			
			primaryStage.setScene(scene);
			//Mostamos la ventana
			primaryStage.show();
			primaryStage.setOnCloseRequest(new EventHandler<WindowEvent>() {

				@Override
				public void handle(WindowEvent arg0) {
					//Matamos al hilo de musica
					hiloFondo.stop();
				}
			});
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	//Hilo para la musica
	public static Thread hiloFondo;
	//metodo principal
	public static void main(String[] args) {
		MusicaCiclica musica = new MusicaCiclica("Can");//cargamos la musica
		hiloFondo = new Thread(musica);//Creamos un hilo para jecutar la musica
		hiloFondo.start();//Comenzamos la musica
		launch(args);//Comenzamos la ventana
	}
}
