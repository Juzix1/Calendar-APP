package Kalendarz_package.Interfejs;

import java.awt.Toolkit;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.ResourceBundle;

import Kalendarz_package.Dane.Kategoria;
import Kalendarz_package.Dane.Kontakt;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.paint.Color;
/**
 * Klasa kontrolera do edycji wydarzeń.
 * Ta klasa implementuje interfejs Initializable i jest odpowiedzialna za kontrolę elementów interfejsu użytkownika
 * do edycji wydarzeń.
 */
public class editWydarzenieController extends controllerBase implements Initializable {
	
	private int indexWydarzenia;
	private String[] powiadomienie = {"5 min. przed","10 min. przed","30 min. przed","1 godz. przed","12 godz. przed","1 dzień przed","Brak"};
	
	@FXML
	private TextField poleMiejsce;
	@FXML
	private TextField poleGodzina;
	@FXML
	private TextField poleNazwa;
	@FXML
	private ColorPicker colorPicker;
	@FXML
	private DatePicker datePicker;
	@FXML
	private Button buttonDodajKontakt;
	@FXML
	private Button buttonUsunKontakt;
	@FXML
	private Button buttonUsun;
	@FXML
	private Button buttonZapisz;
	@FXML
	private ChoiceBox<String> choiceBoxPowiadomienie;
	@FXML
    private ComboBox<String> comboBoxKontakt;
	@FXML
	private HBox HBox_6;
	@FXML
	private Label AlertsOff;
	
	private LocalDate date;
	@FXML
	private ChoiceBox<Kategoria> kategoriaBox;
    private int filterInt=-1;
	private int index = 0;
	private boolean indexSet=false;
	 /**
     * Inicjalizuje kontroler po załadowaniu pliku FXML. Metoda ta jest dziedziczona z Interfejsu Initializable.
     */
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		buttonUsunKontakt.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				if(indexSet) {
					ArrayList<Kontakt> kontakty = dm.getListaWydarzen().get(indexWydarzenia).getKontakty();
					dm.usunKontaktZWydarzenie(indexWydarzenia, index);
					comboBoxKontakt.getItems().clear();
					loadKontaktList(kontakty);
				}
			}
			
			
		});
			comboBoxKontakt.setOnAction(new EventHandler<ActionEvent>() {

				@Override
				public void handle(ActionEvent arg0) {
					int wybranyKontakt = comboBoxKontakt.getSelectionModel().getSelectedIndex();
					if(wybranyKontakt!=-1) {
						index = wybranyKontakt;	
						indexSet=true;
					
					}
				}
				
				
			});

		buttonDodajKontakt.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				Dialog<String> dialog = new Dialog<>();
				dialog.setTitle("Dodaj Kontakt");
				ButtonType type = new ButtonType("Anuluj", ButtonData.CANCEL_CLOSE);
				dialog.getDialogPane().getButtonTypes().add(type);
				dialog.setResizable(true);
				dialog.getDialogPane().setPrefSize(300, 300);
				dialog.setResizable(false);

				TextField textfield = new TextField();
				textfield.setMaxSize(100, 100);
				textfield.setPrefWidth(300);
				Button button = new Button("Dodaj Kontakt do tego Wydarzenia");
				ComboBox<Kontakt> comboBox = new ComboBox<Kontakt>();
				comboBox.getItems().addAll(dm.getListaKontaktow());
				
				comboBox.setOnAction(new EventHandler<ActionEvent>(){

					@Override
					public void handle(ActionEvent arg0) {
						index=comboBox.getSelectionModel().getSelectedIndex();
					}
					
				});
				
				button.setOnAction(new EventHandler<ActionEvent>() {

					@Override
					public void handle(ActionEvent arg0) {
						
						
						dm.dodajKontaktDoWydarzenie(indexWydarzenia, index);
						comboBoxKontakt.getItems().clear();
						ArrayList<Kontakt> kontakty = dm.getListaWydarzen().get(indexWydarzenia).getKontakty();
						loadKontaktList(kontakty);
						dialog.close();
						
					}
					
				});
				
				VBox vbox = new VBox();
				vbox.getChildren().addAll(comboBox, button);
				dialog.getDialogPane().setContent(vbox);
				dialog.showAndWait();
				

			}
			
		});
		
		if(dm.getConfigNotify()) {
			AlertsOff.setVisible(true);
		}
		Platform.runLater(()->{
			Kategoria kategoria = new Kategoria(-1,"Wszystkie");
			kategoriaBox.getItems().add(kategoria);
			kategoriaBox.getItems().addAll(dm.getListaKategorii());
			kategoriaBox.setOnAction(this::setFiltr);
			if(indexWydarzenia<dm.getListaWydarzen().get(dm.getListaWydarzen().size()-1).getDbIndex()+1) {
				for(int i=0;i<dm.getListaWydarzen().size();i++) {
					if(dm.getListaWydarzen().get(i).getDbIndex()==indexWydarzenia) {
						indexWydarzenia=i;
					}
				}
				poleMiejsce.setText(dm.getListaWydarzen().get(indexWydarzenia).getAddress());
				poleGodzina.setText(dm.getListaWydarzen().get(indexWydarzenia).getTime());
				poleNazwa.setText(dm.getListaWydarzen().get(indexWydarzenia).getName());
				Color color = Color.web(dm.getHexValue(indexWydarzenia));
				colorPicker.setValue(color);
				datePicker.setValue(LocalDate.parse(dm.getListaWydarzen().get(indexWydarzenia).getDate()));
				choiceBoxPowiadomienie.setValue(dm.getPowiadomienieValue(indexWydarzenia));
				                
				ArrayList<Kontakt> kontakty = dm.getListaWydarzen().get(indexWydarzenia).getKontakty();
            		if(!kontakty.isEmpty()) {
            			//comboBoxKontakt.setSelectionModel(null);
            			loadKontaktList(kontakty);
            		}
				
				
			}else{
				kategoriaBox.setDisable(true);
				buttonUsunKontakt.setDisable(true);
				buttonDodajKontakt.setDisable(true);
				comboBoxKontakt.setDisable(true);
				buttonUsun.setDisable(true);
				datePicker.setValue(date);
			}
		});
		choiceBoxPowiadomienie.getItems().addAll(powiadomienie);
	}

	/**
     * Aktualizuje wydarzenie.Sprawdza czy w polach do wypełniania zaszły zmiany.
     * Jeśli nie, to po prostu powróci do listy wydarzeń.
     * <p>Natomiast jeśli zmiany zaszły, do spyta się o potwierdzenie zapisania zmian, bądz spyta się czy chcesz wyjść bez zmian
     * <p>Metoda ta też ustawia wartość koloru w postaci kodu HEX który przypisujesz do wydarzenia w kalendarzu, ustawia przypisane kontakty do wydarzenia, a także umożliwia ustawienie przypomnienia o wydarzeniu.
     * 
     * @param e Zdarzenie akcji.
     */
	public void update(ActionEvent e) {
		if(indexWydarzenia<dm.getListaWydarzen().get(dm.getListaWydarzen().size()-1).getDbIndex()) {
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
						if(!poleNazwa.getText().equals(dm.getListaWydarzen().get(indexWydarzenia).getName())) {
							dm.wydarzenieZmianaNazwy(poleNazwa.getText(), indexWydarzenia);
						}
						
						if(!datePicker.getValue().equals(LocalDate.parse(dm.getListaWydarzen().get(indexWydarzenia).getDate()))) {
							dm.wydarzenieZmianaDaty(datePicker.getValue().toString(), indexWydarzenia);
						}
    				
						if(!poleGodzina.getText().equals(dm.getListaWydarzen().get(indexWydarzenia).getTime())) {
							dm.wydarzenieZmianaGodziny(poleGodzina.getText(), indexWydarzenia);
						}
						if(!poleMiejsce.getText().equals(dm.getListaWydarzen().get(indexWydarzenia).getAddress())) {
							dm.wydarzenieZmianaMiejsce(poleMiejsce.getText(), indexWydarzenia);
						}
						if(choiceBoxPowiadomienie.getSelectionModel().getSelectedIndex() != -1) {
							dm.setPowiadomienieValue(setPowiadomienie(e), indexWydarzenia);
						}
						dm.setHexValue(toHexString(colorPicker), indexWydarzenia);
						powrot(e);
					}catch(Exception ex) {
						ex.getStackTrace();
					}
				}else if(response == buttonNie){
				}
			});
		}else {
			try {
				Alert alert = new Alert(AlertType.CONFIRMATION);
				alert.setTitle("Utworzenie nowego Wydarzenia");
		    	alert.setHeaderText("Czy chcesz utworzyć to wydarzenie?");
		    	alert.setContentText("Utworzyć nowe wydarzenie?");
		    	
		    	alert.getButtonTypes().clear();
		    	
		    	ButtonType buttonTak = new ButtonType("tak");
		    	ButtonType buttonNie = new ButtonType("nie");
		    	
		    	alert.getButtonTypes().addAll(buttonTak,buttonNie);
		    	
		    	Toolkit.getDefaultToolkit().beep();
		    	alert.showAndWait().ifPresent(response -> {
		    		if(response == buttonTak) {
		    			try {
		    				dm.createWydarzenie(poleNazwa.getText(), poleMiejsce.getText(), poleGodzina.getText(), datePicker.getValue().toString());
		    				dm.setHexValue(toHexString(colorPicker), dm.getListaWydarzen().size()-1);
		    				System.out.println("test");
		    				dm.setPowiadomienieValue(setPowiadomienie(e), dm.getListaWydarzen().size()-1);
		    				System.out.println("test2");
		    				powrot(e);
		    			}catch(Exception ex) {
		    				ex.getStackTrace();
		    			}
		    		}else if(response == buttonNie){
		    		}
		    	});
			}catch(Exception ex) {
				ex.getStackTrace();
			}
		}
	}
	/**
     * Funkcja ta Zmienia kolor wydarzenia.
     * 
     * @param event Zdarzenie akcji.
     */
	public void changeColor(ActionEvent event) {
		Color mycolor = colorPicker.getValue();
		colorPicker.setStyle("-fx-background:"+toHexString(colorPicker)+";");
		//return toHexString(colorPicker);
		//dm.setHexValue(toHexString(colorPicker), indexWydarzenia);
	}
	/**
     * Powrót do poprzedniego widoku.Funkcja jest nadpisywana, ponieważ klasy Controllerów są dziedziczone z klasy {@link Kalendarz_package.Interfejs.ControllerBase}.<p>
     * I dziedziczą domyślnie metody {@code powrot()} oraz {@code setDm()}.
     * 
     * @param e Zdarzenie akcji.
     */
	@Override
	public void powrot(ActionEvent e) {
		SceneController sControl = new SceneController();
		sControl.setDm(dm);
		if(indexWydarzenia<dm.getListaWydarzen().size()) {
			if(!poleNazwa.getText().equals(dm.getListaWydarzen().get(indexWydarzenia).getName())) {
				alert(e);
			}
			else if(!datePicker.getValue().equals(LocalDate.parse(dm.getListaWydarzen().get(indexWydarzenia).getDate()))) {	
				alert(e);
			}			
			else if(!poleGodzina.getText().equals(dm.getListaWydarzen().get(indexWydarzenia).getTime())) {
				alert(e);
			}
			else if(!poleMiejsce.getText().equals(dm.getListaWydarzen().get(indexWydarzenia).getAddress())) {
				alert(e);
			}else {
				try {
					sControl.switchToAddWydarzenie(e);
				}catch(Exception ex) {
					ex.getStackTrace();
				}
			}
		}else {
			try {
				sControl.switchToAddWydarzenie(e);
			}catch(Exception ex) {
				ex.getStackTrace();
			}
		}
	}
	/**
     * Wyświetla komunikat ostrzegawczy.
     * 
     * @param e Zdarzenie akcji.
     */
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
				sControl.switchToAddWydarzenie(e);
			}catch(Exception ex) {
				ex.getStackTrace();
				}
			}else if(response == buttonNie){
			}
		});
	}
	 /**
     * Wyświetla Alert potwierdzenia usunięcia wydarzenia
     * 
     * @param e Zdarzenie akcji.
     */
	public void usunWydarzenie(ActionEvent e) {
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Usuwanie wydarzenia");
    	alert.setHeaderText("Czy chcesz usunąć to wydarzenie?");
    	alert.setContentText("Usunąć ten wydarzenia?");
    	
    	alert.getButtonTypes().clear();
    	
    	ButtonType buttonTak = new ButtonType("tak");
    	ButtonType buttonNie = new ButtonType("nie");
    	
    	alert.getButtonTypes().addAll(buttonTak,buttonNie);
    	
    	Toolkit.getDefaultToolkit().beep();
    	alert.showAndWait().ifPresent(response -> {
    		if(response == buttonTak) {
    			try {
    				dm.usunWydarzenie(indexWydarzenia);
    				powrot(e);
    			}catch(Exception ex) {
    				ex.getStackTrace();
    			}
    		}else if(response == buttonNie){
    		}
    	});
		
	}
	/**
     * Ustawia wartość powiadomienia.
     * 
     * @param event Zdarzenie akcji.
     * @return Powiadomienie.
     */
	public String setPowiadomienie(ActionEvent event) {
		int selectedItem = choiceBoxPowiadomienie.getSelectionModel().getSelectedIndex();
		LocalTime czas = LocalTime.parse(poleGodzina.getText());
		LocalDateTime dateTime = LocalDateTime.of(datePicker.getValue(), czas);
		System.out.println(selectedItem);
		switch(selectedItem) {
		case 0:
			System.out.println(dateTime.minusMinutes(5));
			return dateTime.minusMinutes(5).toString();
		case 1:
			System.out.println(dateTime.minusMinutes(10));
			return dateTime.toString();
		case 2:
			System.out.println(dateTime.minusMinutes(30));
			return dateTime.minusMinutes(30).toString();
		case 3:
			System.out.println(dateTime.minusHours(1));
			return dateTime.minusHours(1).toString();
		case 4:
			System.out.println(dateTime.minusHours(12));
			return dateTime.minusHours(12).toString();
		case 5:
			System.out.println(dateTime.minusDays(1));
			return dateTime.minusDays(1).toString();
		default:
			return ""; 
		}
	}
	/**
     * Ustawia indeks wydarzenia.
     * 
     * @param index Indeks wydarzenia.
     */
	public void setIndexWydarzenie(int index) {
		this.indexWydarzenia = index;
	}

	/**
     * Zamienia kolor na kod szesnastkowy (HEX) a bardziej na format który pasuje do wartości użytej w Css.
     * 
     * @param value Wybrany kolor.
     * @return Kod szesnastkowy koloru.
     */
	private String toHexString(ColorPicker value) {
		String result = Integer.toHexString(value.getValue().hashCode());
		return "#"+result.substring(0, result.length()-2);
	}/**
     * Ustawia datę.
     * 
     * @param date Data.
     */
	public void setDate(LocalDate date) {
		this.date = date;
	}/**
     * Ustawia filtr według przypisanej kategorii wydarzenia
     * 
     * @param event Zdarzenie akcji.
     */
	private void setFiltr(ActionEvent event) {
		Kategoria selectedItem = kategoriaBox.getValue();
		filterInt = selectedItem.getId();
		System.err.println(selectedItem);
		dm.wydarzenieZmianaKategorii(String.valueOf(filterInt),indexWydarzenia);
		//dm.getListaWydarzen().get(indexWydarzenia).setKategoriaId(filterInt);
		
		
	}
	private void loadKontaktList(ArrayList<Kontakt> kontakty) {
		for (Kontakt kontakt : kontakty) {
			comboBoxKontakt.getItems().add(kontakt.getName()+" "+kontakt.getLastName());
			comboBoxKontakt.setValue("Kontakty");
		}
	}

}
