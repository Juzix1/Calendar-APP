package Kalendarz_package.Interfejs;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

import Kalendarz_package.Logika.DataManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Dialog;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

public class SceneController {

	private DataManager dm = new DataManager();
	
	private Stage stage;
	private Scene scene;
	private Parent root;
	private LocalDate date;
	
	
	public void switchToMain(ActionEvent event) throws IOException {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("scenes/Main.fxml"));
		Parent root = loader.load();
		GUIController controller = loader.getController();
		controller.setDM(dm);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
	}
	
	public void switchToAddKontakt(ActionEvent event) throws IOException {
		FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/addKontakt.fxml"));
		Parent root = loader.load();
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        
        kontaktController controller = loader.getController();
	    controller.setDm(dm);
        
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
	}
	
	public void switchToAddWydarzenie(ActionEvent event) throws IOException {
		FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/addWydarzenie.fxml"));
		Parent root = loader.load();
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        
        wydarzenieController controller = loader.getController();
	    controller.setDm(dm);
        
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
	}
	public void switchToEditKontakt(ActionEvent event,int index) throws IOException {
		FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/editKontakt.fxml"));
		Parent root =loader.load();
		
		editKontaktController controller = loader.getController();
		
		controller.setDm(dm);
		controller.setIndexKontakt(index);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
	}
	public void switchToEditWydarzenie(ActionEvent event,int index) throws IOException {
		FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/editWydarzenie.fxml"));
		Parent root =loader.load();
		
		editWydarzenieController controller = loader.getController();
		if(date != null) {
			controller.setDate(date);
		}
		controller.setDm(dm);
		controller.setIndexWydarzenie(index);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
	}
	
	public void switchToDzien(ActionEvent event,int id,LocalDate date) throws IOException {
		FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/Dzien.fxml"));
		Parent root =loader.load();
		
		dzienController controler = loader.getController();
		controler.setDm(dm);
		controler.setDate(date);
		controler.setTitle(date.toString());
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
	}
	
	//zmiana do kontakow z menu
	public void switchMenuKontakt(ActionEvent event) throws IOException {
		MenuItem menuItem = (MenuItem) event.getSource(); // Pobierz źródło zdarzenia jako MenuItem
	    ContextMenu contextMenu = menuItem.getParentPopup(); // Pobierz kontekstowe menu, które zawiera MenuItem
	    Stage stage = (Stage) contextMenu.getOwnerWindow(); // Pobierz okno właściciela kontekstowego menu

	    // Załaduj nowy widok addKontakt.fxml
	    FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/addKontakt.fxml"));
	    Parent root =loader.load();
	    kontaktController controller = loader.getController();
	    controller.setDm(dm);
	    Scene scene = new Scene(root);

	    // Ustaw nową scenę w oknie i pokaż je
	    stage.setScene(scene);
	    stage.show();
	}
	public void switchMenuKategorie(ActionEvent event) throws IOException {
		MenuItem menuItem = (MenuItem) event.getSource(); // Pobierz źródło zdarzenia jako MenuItem
	    ContextMenu contextMenu = menuItem.getParentPopup(); // Pobierz kontekstowe menu, które zawiera MenuItem
	    Stage stage = (Stage) contextMenu.getOwnerWindow(); // Pobierz okno właściciela kontekstowego menu

	    // Załaduj nowy widok addKontakt.fxml
	    FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/addKategoria.fxml"));
	    Parent root =loader.load();
	    kategoriaController controller = loader.getController();
	    controller.setDm(dm);
	    Scene scene = new Scene(root);

	    // Ustaw nową scenę w oknie i pokaż je
	    stage.setScene(scene);
	    stage.show();
	}
	
	public void switchMenuWydarzenie(ActionEvent event) throws IOException {
		MenuItem menuItem = (MenuItem) event.getSource(); // Pobierz źródło zdarzenia jako MenuItem
	    ContextMenu contextMenu = menuItem.getParentPopup(); // Pobierz kontekstowe menu, które zawiera MenuItem
	    Stage stage = (Stage) contextMenu.getOwnerWindow(); // Pobierz okno właściciela kontekstowego menu

	    FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/addWydarzenie.fxml"));
	    Parent root =loader.load();
	    wydarzenieController controller = loader.getController();
	    controller.setDm(dm);
	    Scene scene = new Scene(root);

	    stage.setScene(scene);
	    stage.show();
	}
	
	public void switchMenuAbout(ActionEvent event) throws IOException {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("About");
        Parent root = FXMLLoader.load(getClass().getResource("scenes/about.fxml"));
        dialog.getDialogPane().setContent(root);
        ButtonType okButton = new ButtonType("OK", ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().add(okButton);

        // Wyświetlanie dialogu i oczekiwanie na odpowiedź
        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent() && result.get() == okButton) {
            // Dodaj tutaj kod, który ma być wykonany po zamknięciu dialogu
        }
    }

	public void switchToSettings(ActionEvent event) throws IOException {
		MenuItem menuItem = (MenuItem) event.getSource(); 
	    ContextMenu contextMenu = menuItem.getParentPopup(); 
	    Stage stage = (Stage) contextMenu.getOwnerWindow(); 

	    FXMLLoader loader =new FXMLLoader(getClass().getResource("scenes/settings.fxml"));
	    Parent root =loader.load();
	    settingsController controller = loader.getController();
	    controller.setDm(dm);
	    Scene scene = new Scene(root);

	    stage.setScene(scene);
	    stage.show();
	}
	
	public void setDm(DataManager dm) {
		this.dm = dm;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
}
