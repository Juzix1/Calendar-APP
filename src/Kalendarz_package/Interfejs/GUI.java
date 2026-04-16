package Kalendarz_package.Interfejs;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.awt.Toolkit;
import java.io.IOException;
import Kalendarz_package.Logika.DataManager;
import javafx.application.Application;

public class GUI extends Application {
	DataManager dm = new DataManager();

	private Parent root;
	private FXMLLoader loader;
	
    @Override
    public void start(@SuppressWarnings("exports") Stage ScenaGlowna) throws IOException {
    	
    	loader = new FXMLLoader(getClass().getResource("scenes/Main.fxml"));
    	root = loader.load();
        Scene scena1 = new Scene(root);
        Image icon = new Image(getClass().getResourceAsStream("icon.png"));
        
        ScenaGlowna.getIcons().add(icon);
        
        ScenaGlowna.setResizable(false);
        ScenaGlowna.setOnCloseRequest(event->{
        	event.consume();
        	confirm(ScenaGlowna);
        });
        ScenaGlowna.setTitle("Kalendarz");
        ScenaGlowna.setScene(scena1);
        ScenaGlowna.show();
    }
    private void confirm(Stage stage) {
    	Alert alert = new Alert(AlertType.CONFIRMATION);
    	alert.setTitle("Exit");
    	alert.setHeaderText("Próbujesz wyłączyć program");
    	alert.setContentText("Czy jesteś pewien że chcesz wyjść?");
    	Toolkit.getDefaultToolkit().beep();
    	
    	if(alert.showAndWait().get()== ButtonType.OK) {
    		dm.ZamknijProgram();
    		stage.close();
    	}
    }
    

    
}