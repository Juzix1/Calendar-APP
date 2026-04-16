package Kalendarz_package.Interfejs;

import java.io.IOException;

import Kalendarz_package.Logika.DataManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class controllerBase {
	DataManager dm;
	SceneController sControl;
	
	@SuppressWarnings("exports")
	@FXML
	public Button backButton;
	
	public controllerBase() {
		dm = new DataManager();
	}
	//dziwnie dziala, lepiej tego nie stosować(pisz lokalnie w kontrolerze a nie stąd)
	@SuppressWarnings("exports")
	public void setDm(DataManager dataManager) {
		dm = dataManager;
	}
	
	@SuppressWarnings("exports")
	public void powrot(ActionEvent event) {
		try {
			SceneController sControl = new SceneController();
			sControl.setDm(dm);
			sControl.switchToMain(event);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
