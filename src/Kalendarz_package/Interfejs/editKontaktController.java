package Kalendarz_package.Interfejs;

import java.awt.Toolkit;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

import Kalendarz_package.Logika.DataManager;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;

public class editKontaktController extends controllerBase implements Initializable{

	
	private int indexKontaktu;
	
	@FXML
	private TextField poleImie;
	@FXML
	private TextField poleNazwisko;
	@FXML
	private TextField poleEmail;
	@FXML
	private TextField poleNumer;
	@FXML
	private Button buttonUsun;
	@FXML 
	private Button buttonZapisz;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		Platform.runLater(()->{
			for(int i=0;i<dm.getListaKontaktow().size();i++) {
				if(dm.getListaKontaktow().get(i).getDbIndex()==indexKontaktu) {
					indexKontaktu=i;
					}
				}
			if(indexKontaktu<dm.getListaKontaktow().size()) {
			poleImie.setText(dm.getListaKontaktow().get(indexKontaktu).getName());
			poleNazwisko.setText(dm.getListaKontaktow().get(indexKontaktu).getLastName());
			poleEmail.setText(dm.getListaKontaktow().get(indexKontaktu).getMail());
			poleNumer.setText(Integer.toString(dm.getListaKontaktow().get(indexKontaktu).getPhone()));
			}else {
				buttonUsun.setVisible(false);
			}
		});
	}
	
	public void update(ActionEvent e) {
		if(indexKontaktu<dm.getListaKontaktow().size()) {

			Alert alert = new Alert(AlertType.CONFIRMATION);
			alert.setTitle("Zapisanie zmian");
			alert.setHeaderText("Czy chcesz zapisać zmiany?");
			alert.setContentText("Zapisać zmiany?");
    	
			alert.getButtonTypes().clear();
    	
			ButtonType buttonTak = new ButtonType("tak");
			ButtonType buttonNie = new ButtonType("nie");
    	
			alert.getButtonTypes().addAll(buttonTak,buttonNie);
    	
			Toolkit.getDefaultToolkit().beep();
			alert.showAndWait().ifPresent(response -> {
				if(response == buttonTak) {
					try {
						int numer;
						if(!poleImie.getText().equals(dm.getListaKontaktow().get(indexKontaktu).getName().toString())) {
							dm.kontaktZmianaImienia(poleImie.getText(), indexKontaktu);
							
						}
						if(!poleNazwisko.getText().equals(dm.getListaKontaktow().get(indexKontaktu).getLastName().toString())) {
							dm.kontaktZmianaNazwiska(poleNazwisko.getText(), indexKontaktu);
						}
						if(!poleEmail.getText().equals(dm.getListaKontaktow().get(indexKontaktu).getMail().toString())) {
							dm.kontaktZmianaMail(poleEmail.getText(), indexKontaktu);
						}
						try {
							numer = Integer.parseInt(poleNumer.getText());
							if(numer != dm.getListaKontaktow().get(indexKontaktu).getPhone()) {
								dm.kontaktZmianaTelefonu(poleNumer.getText(), indexKontaktu);
							}
						}catch(Exception ex) {
							ex.getStackTrace();
						}
						powrot(e);
					}catch(Exception ex) {
						ex.getStackTrace();
					}
				}else if(response == buttonNie){
					System.out.println("Wybrano nie");
				}
			});
		}else{
			int numer;
			numer = Integer.parseInt(poleNumer.getText());
			
			Alert alert = new Alert(AlertType.CONFIRMATION);
			alert.setTitle("Utworzenie nowego Kontaktu");
	    	alert.setHeaderText("Czy chcesz utworzyć ten kontakt?");
	    	alert.setContentText("Utworzyć nowy kontakt?");
	    	
	    	alert.getButtonTypes().clear();
		    	
	    	ButtonType buttonTak = new ButtonType("tak");
	    	ButtonType buttonNie = new ButtonType("nie");
	    	
	    	alert.getButtonTypes().addAll(buttonTak,buttonNie);
	    	
	    	Toolkit.getDefaultToolkit().beep();
	    	alert.showAndWait().ifPresent(response -> {
	    		if(response == buttonTak) {
	    			try {
	    				dm.createKontakt(poleImie.getText(), poleNazwisko.getText(), numer, poleEmail.getText());
	    				powrot(e);
	    			}catch(Exception ex) {
	    				ex.getStackTrace();
	    			}
	    		}else if(response == buttonNie){
	    		}
	    	});
		}
	}
	
	public void powrot(ActionEvent e) {
		SceneController sControl = new SceneController();
		sControl.setDm(dm);
		
		int numer;
		if(indexKontaktu<dm.getListaKontaktow().size()) {
			numer = Integer.parseInt(poleNumer.getText());
			
			if(!poleImie.getText().equals(dm.getListaKontaktow().get(indexKontaktu).getName().toString())) {
				alert(e);
			}
			else if(!poleNazwisko.getText().equals(dm.getListaKontaktow().get(indexKontaktu).getLastName().toString())) {
				alert(e);
			}
			else if(!poleEmail.getText().equals(dm.getListaKontaktow().get(indexKontaktu).getMail().toString())) {
				alert(e);
			}else if(numer != dm.getListaKontaktow().get(indexKontaktu).getPhone()) {
				alert(e);
			}else {
				try {
					sControl.switchToAddKontakt(e);
				} catch (Exception e2) {
					e2.getStackTrace();
				}
			}
		}else{
			try {
				sControl.switchToAddKontakt(e);
			}catch(Exception ex) {
				ex.getStackTrace();
			}
		}
	}
	
	public void alert(ActionEvent e) {
		SceneController sControl = new SceneController();
		sControl.setDm(dm);
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Opuszczanie edytora");
		alert.setHeaderText("Czy chcesz opuścić edytor bez zapisania zmian?");
		alert.setContentText("Opuścić edytor zapisania zmian?");
	
		alert.getButtonTypes().clear();
	
		ButtonType buttonTak = new ButtonType("tak");
		ButtonType buttonNie = new ButtonType("nie");
	
		alert.getButtonTypes().addAll(buttonTak,buttonNie);
	
		Toolkit.getDefaultToolkit().beep();
		alert.showAndWait().ifPresent(response -> {
		if(response == buttonTak) {
			try {
				sControl.switchToAddKontakt(e);
			}catch(Exception ex) {
				ex.getStackTrace();
				}
			}else if(response == buttonNie){
			}
		});
	}
	
	public void usunKontakt(ActionEvent e) {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Usuwanie Kontaktu");
    	alert.setHeaderText("Czy chcesz usunąć ten kontakt?");
    	alert.setContentText("Usunąć ten kontakt?");
    	
    	alert.getButtonTypes().clear();
    	
    	ButtonType buttonTak = new ButtonType("tak");
    	ButtonType buttonNie = new ButtonType("nie");
    	
    	alert.getButtonTypes().addAll(buttonTak,buttonNie);
    	
    	Toolkit.getDefaultToolkit().beep();
    	alert.showAndWait().ifPresent(response -> {
    		if(response == buttonTak) {
    			try {
    				dm.usunKontakt(indexKontaktu);
    				powrot(e);
    			}catch(Exception ex) {
    				ex.getStackTrace();
    			}
    		}else if(response == buttonNie){}
    	});
		
	}
	
	public void setDm(DataManager dm) {
		this.dm = dm;
	}
	
	public void setIndexKontakt(int index) {
		this.indexKontaktu = index;
	}

}
