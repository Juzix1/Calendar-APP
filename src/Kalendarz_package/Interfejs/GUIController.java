package Kalendarz_package.Interfejs;

import javafx.application.Platform;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.awt.Toolkit;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import Kalendarz_package.Logika.DataManager;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;

/**
 * Kontroler GUI zarządza interakcjami użytkownika z aplikacją kalendarza.
 * 
 * Klasa odpowiada za inicjalizację komponentów interfejsu i aktualizację
 * widoku kalendarza na podstawie działań użytkownika. Klasa służy jako centralny punkt, przez który przepływają
 * interakcje użytkownika z aplikacją, delegując zadania do innych klas, takich jak {@code DataManager}
 * dla operacji na danych i {@code SceneController} dla zarządzania zmianami scen.
 *
 * @see DataManager dla zarządzania danymi aplikacji, takimi jak wydarzenia i kontakty.
 * @see SceneController dla zarządzania zmianami scen i widoków w aplikacji.
 */
public class GUIController implements Initializable{
	
	private DataManager dm = new DataManager();

	private String[] miesiace = {"Styczeń", "Luty", "Marzec", "Kwiecień", "Maj", "Czerwiec", "Lipiec", "Sierpień", "Wrzesień", "Październik", "Listopad", "Grudzień"};
	
	private LocalDate now = LocalDate.now();
	
	private int MonthIndex=now.getMonthValue()-1;
	
	private int monthCount = 0;
	
	private SceneController sControl;
	
	private static Boolean isClockRunning = false;
	
	private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
	
	private LocalDateTime dateTimeNow = LocalDateTime.now();
	
	@FXML
	private Label miesiac;
	@FXML
	private ChoiceBox<String> wybierzMiesiac;
	@FXML
	private AnchorPane anchor;
	@FXML
	private GridPane gridPane;
	@FXML
	private MenuItem settingsMenu;
	@FXML
	private MenuItem kategoriaMenu;
	@FXML
	private MenuItem KontaktMenu;
	@FXML
	private MenuItem menuClose;
	@FXML
	private Menu menu;
	@FXML
	private MenuItem WydarzenieMenu;
	@FXML
	private MenuItem aboutButton;
	
	/**
	 * Inicjalizuje kontroler GUI podczas ładowania sceny.
	 * 
	 * <p>Metoda ta konfiguruje niezbędne ustawienia początkowe,
	 * w tym inicjalizację {@code SceneController}, wczytanie konfiguracji przez {@code DataManager},
	 * oraz uruchomienie zegara. Ustawia skróty klawiszowe dla głównych
	 * akcji w menu, inicjalizuje listę miesięcy w {@code ChoicBox} i ustawia obsługę zdarzeń dla akcji menu.
	 *
	 * @param arg0 URL lokacji, który posłużył do załadowania obiektu FXML. Może być użyty do określenia
	 *             bezwzględnej ścieżki do zasobów związanych z FXML.
	 * @param arg1 Zasoby, które zostały użyte podczas ładowania obiektu FXML. Może zawierać dodatkowe elementy
	 *             takie jak lokalizacje tekstów, co umożliwia internacjonalizację aplikacji.
	 */
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		sControl = new SceneController();
		sControl.setDm(dm);
		dm.readConfig();
		
		if(!isClockRunning) {
			clock();
			isClockRunning = true;
		}
		
		//accelerator dla skrotow
		KontaktMenu.setAccelerator(new KeyCodeCombination(KeyCode.K, KeyCombination.CONTROL_DOWN));
		WydarzenieMenu.setAccelerator(new KeyCodeCombination(KeyCode.W, KeyCombination.CONTROL_DOWN));
		menuClose.setAccelerator(new KeyCodeCombination(KeyCode.Q, KeyCombination.CONTROL_DOWN));
		kategoriaMenu.setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.CONTROL_DOWN));
//		
		//Checker
		Platform.runLater(() ->{
			
			if(dm.isEmpty()) {
				System.err.println("pobieranie DataManagera");
				dm.WczytajDane();
				
			}else {
				System.err.println("DataManager ten sam");
			}
		});
		
		sControl = new SceneController();
		sControl.setDm(dm);
		wybierzMiesiac.getItems().addAll(miesiace);

		wybierzMiesiac.setOnAction(this::setDniMiesiacaSelect);
		wybierzMiesiac.setValue(setCurrentDate());

		
		setDniMiesiaca();
		KontaktMenu.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent e) {
				try {
					sControl.switchMenuKontakt(e);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				
			}
			
		});
		kategoriaMenu.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent e) {
				try {
					sControl.switchMenuKategorie(e);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				
			}
			
		});
		aboutButton.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				try {
					sControl.switchMenuAbout(arg0);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
		});
		Platform.runLater(()->{
			
		});
		WydarzenieMenu.setOnAction(new EventHandler<ActionEvent>() {
			

			@Override
			public void handle(ActionEvent e) {
				try {
					sControl.switchMenuWydarzenie(e);
				} catch (IOException e1) {
					e1.printStackTrace();
				}
				
			}
			
		});
		menuClose.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent e) {
				dm.ZamknijProgram();
				Platform.exit();
			}
			
		});
		settingsMenu.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				try {
					sControl.switchToSettings(arg0);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
		});
	}

	/**
	 * Tworzy i zwraca tytuł dla kalendarza na podstawie wybranego miesiąca i obliczonego roku.
	 * 
	 * <p>Metoda łączy nazwę miesiąca przekazaną jako argument z rokiem obliczonym na podstawie aktualnej daty
	 * i przesunięcia miesięcznego {@code monthCount}, tworząc ciąg znaków, który jest używany
	 * do wyświetlenia aktualnego miesiąca i roku w interfejsie użytkownika.
	 *
	 * @param miesiac Nazwa miesiąca, który ma zostać wyświetlony w tytule kalendarza.
	 * 
	 * @return String reprezentujący tytuł kalendarza, zawierający nazwę miesiąca i rok.
	 */
	public String setTitle(String miesiac) {
		return miesiac+" "+now.plusMonths(monthCount).getYear();
	}
	
	/**
	 * Obsługuje wybór miesiąca przez użytkownika w rozwijanym menu {@code ChoiceBox} i aktualizuje kalendarz,
	 * aby wyświetlić dni wybranego miesiąca.
	 * 
	 * <p>Metoda interpretuje wybór użytkownika, dostosowuje indeksy
	 * miesiąca {@code MonthIndex} oraz przesunięcie miesięczne {@code monthCount} i na tej podstawie odświeża widok dni
	 * w kalendarzu poprzez wywołanie {@code setDniMiesiaca()}.
	 *
	 * @param event Zdarzenie akcji wygenerowane przez wybór miesiąca w rozwijanym menu {@code ChoiceBox}.
	 * 
	 */
	@SuppressWarnings("exports")
	public void setDniMiesiacaSelect(ActionEvent event) {
		String selectedItem = wybierzMiesiac.getSelectionModel().getSelectedItem();

		if(selectedItem !=null) {
		for(int i=0;i<miesiace.length;i++) {
			if(miesiace[i] == selectedItem) {
				MonthIndex=i;
				int currentMonth = now.plusMonths(monthCount).getMonthValue()-1;
				
				if(i<currentMonth) {
					monthCount -=currentMonth-i;
				}else if(i>currentMonth) {
					monthCount +=i-currentMonth;
				}
				

				
			}
		}
		}

		
			
		
		setDniMiesiaca();
	}
	
	/**
	 * Aktualizuje widok kalendarza w interfejsie użytkownika, wyświetlając dni miesiąca zgodnie z bieżącym wyborem miesiąca.
	 * 
	 * <p>Metoda dynamicznie tworzy przyciski dla każdego dnia w gridPane, uwzględniając przesunięcie miesięczne {@code monthCount}
	 * oraz bieżący indeks miesiąca {@code MonthIndex}.
	 * 
	 * <p>Dla dni, na które przypada wydarzenie, przyciski mogą mieć zmieniony kolor tła. Jeśli dzień jest dniem bieżącym,
	 * przycisk jest dodatkowo wyróżniany obramowaniem. Wszystkie przyciski są wyposażone w akcję, która po kliknięciu
	 * przenosi użytkownika do widoku szczegółowego danego dnia, wykorzystując metodę {@code SceneController.switchToDzien}.
	 * 
	 */
	public void setDniMiesiaca() {
		
		miesiac.setText(setTitle(miesiace[MonthIndex]));
		Node node = gridPane.getChildren().get(0);
		gridPane.getChildren().clear();
		gridPane.getChildren().add(0,node);
		Platform.runLater(()->{


		int licznik = 0;
		int firstDzienMies = now.plusMonths(monthCount).withDayOfMonth(1).getDayOfWeek().getValue()-1;
		LocalDate date;
		for(int i=0;i<6;i++) {
			if(i==1)
				firstDzienMies=0;
			for(int j=firstDzienMies;j<7;j++) {
				licznik++;
				if(licznik<=now.plusMonths(monthCount).lengthOfMonth()) {
					
				Button button = new Button();
				if(isToday(licznik)) {
					button.setStyle("-fx-border-color: red;-fx-border-radius:5");
				}
				//sprawdzanie gdzie sa wydarzenia
				for(int k=0;k<dm.getListaWydarzen().size();k++) {
					
					date = LocalDate.parse(dm.getListaWydarzen().get(k).getDate());
					if (licznik == date.getDayOfMonth() && now.plusMonths(monthCount).getMonthValue() == date.getMonthValue() && now.plusMonths(monthCount).getYear() == date.getYear()) {
						if(isToday(licznik)) {
							button.setStyle("-fx-background-color: "+dm.getHexValue(k)+";"+";-fx-border-color: red;-fx-border-radius:5");
						}else {
							if(date.isBefore(LocalDate.now()) && dm.getConfigEventDelete()) {
								dm.usunWydarzenie(k);
							}else{
								button.setStyle("-fx-background-color: "+dm.getHexValue(k)+";");
							}
							
						}
					}
				}
				
				button.setId(Integer.toString(licznik));
				button.setText(Integer.toString(licznik));
				
				button.setPrefSize(100,100);
				button.setOnAction(new EventHandler<ActionEvent>() {
					@Override
					public void handle(ActionEvent arg0) {
						
						SceneController sControl = new SceneController();
						int IdBut = Integer.parseInt(button.getId());
						
						Platform.runLater(()->{
							try {
								LocalDate date=formatDate(IdBut);
								sControl.setDm(dm);
								sControl.switchToDzien(arg0,IdBut,date);
							} catch (IOException e) {
								
							}
						});
						
						
					}
				});
				gridPane.add(button, j,i);
				}
			}
		}
		
		});
	}
	
	/**
	 * Konwertuje identyfikator dnia przekazany jako argument na obiekt {@code LocalDate}.
	 * 
	 * <p>Metoda oblicza datę bazując na bieżącej dacie oraz przesunięciu miesięcznym {@code monthCount},
	 * a następnie formatuje rok, miesiąc i dzień do postaci odpowiedniej dla {@code LocalDate}.
	 * 
	 * @param IdBut Identyfikator dnia miesiąca, który ma zostać przekonwertowany na datę.
	 * @return Obiekt {@code LocalDate} reprezentujący datę wyliczoną na podstawie bieżącej daty,
	 *         przesunięcia miesięcznego i identyfikatora dnia. Format daty to "YYYY-MM-DD".
	 */
	private LocalDate formatDate(int IdBut) {
		String rok = Integer.toString(now.plusMonths(monthCount).getYear());
		String miesiac = Integer.toString(now.plusMonths(IdBut).getMonthValue());
		String dzien = Integer.toString(IdBut);
		if(now.plusMonths(monthCount).getMonthValue()<10) {
			miesiac = "0"+now.plusMonths(monthCount).getMonthValue();
		}else {
			miesiac = ""+now.plusMonths(monthCount).getMonthValue();
		}
		if(IdBut<10){
			dzien = "0"+IdBut;
		}
		
		LocalDate date=LocalDate.parse(rok+"-"+miesiac+"-"+dzien);
		return date;

	}
	
	/**
	 * Przesuwa widok kalendarza do następnego miesiąca.
	 * 
	 * <p>Metoda inkrementuje wartość {@code MonthIndex} oraz {@code monthCount} w celu wyświetlenia dni
	 * z następnego miesiąca. Jeśli po inkrementacji {@code MonthIndex} przekroczy wartość 11 (grudzień),
	 * oznacza to, że kalendarz powinien wyświetlić styczeń następnego roku, dlatego {@code MonthIndex} jest resetowany do 0.
	 * Po zmianie miesiąca, metoda wywołuje {@code setDniMiesiaca()} w celu odświeżenia widoku kalendarza
	 * zgodnie z nowo wybranym miesiącem.
	 */
	public void nextMonth() {
		MonthIndex++;
		monthCount++;
		if(MonthIndex>11) {
			MonthIndex=0;
		}
		setDniMiesiaca();
	}
	
	/**
	 * Przesuwa widok kalendarza do poprzedniego miesiąca.
	 * 
	 * <p>Metoda dekrementuje wartość {@code MonthIndex} oraz {@code monthCount} w celu wyświetlenia dni
	 * z poprzedniego miesiąca. Jeśli po dekrementacji {@code MonthIndex} osiągnie wartość mniejszą niż 0,
	 * oznacza to, że należy przejść do grudnia poprzedniego roku, dlatego {@code MonthIndex} jest ustawiany na 11.
	 * Po zmianie miesiąca, metoda wywołuje {@code setDniMiesiaca()} w celu aktualizacji widoku kalendarza
	 * do nowo wybranego miesiąca.
	 */
	public void previousMonth() {
		MonthIndex--;
		monthCount--;
		if(MonthIndex<0) {
			MonthIndex=11;
		}
		setDniMiesiaca();
	}
	
	/**
	 * Pobiera aktualny miesiąc i zwraca jego nazwę jako ciąg znaków.
	 * 
	 * <p>Metoda wykorzystuje tablicę {@code miesiace}, która zawiera nazwy miesięcy,
	 * do przypisania i zwrócenia nazwy bieżącego miesiąca na podstawie aktualnej daty systemowej.
	 * Indeks w tablicy {@code miesiace} jest dostosowany do wartości zwracanej przez {@code LocalDate.now().getMonthValue()},
	 * która zwraca wartość miesiąca jako liczbę, dlatego od wyniku odejmowana jest jedynka, 
	 * aby dopasować do indeksów tablicy rozpoczynających się od zera.
	 *
	 * @return Nazwa bieżącego miesiąca.
	 */
	public String setCurrentDate() {
		LocalDate data = LocalDate.now();
		String miesiac = miesiace[data.getMonthValue()-1];
		return miesiac;
	}
	
	/**
	 * Ustawia instancję {@code DataManager} używaną przez kontroler interfejsu użytkownika.
	 * 
	 * <p>Metoda ta aktualizuje lokalne odniesienie do obiektu {@code DataManager}, zapewniając,
	 * że kontroler GUI oraz wszystkie związane z nim elementy sceny będą operować na aktualnych
	 * danych. Dodatkowo aktualizuje obiekt {@code SceneController}, przekazując mu tę samą instancję
	 * {@code DataManager}, co umożliwia jednolitą zarządzalność danymi w różnych częściach interfejsu
	 * użytkownika.
	 *
	 * @param dm Nowa instancja {@code DataManager}, która ma być używana przez kontroler GUI
	 *           oraz {@code SceneController}.
	 */
	@SuppressWarnings("exports")
	public void setDM(DataManager dm) {
		this.dm = dm;
		sControl.setDm(dm);
	}
	
	/**
	 * Sprawdza, czy podany dzień jest dniem bieżącym.
	 * 
	 * <p>Metoda porównuje podaną wartość licznika z bieżącym dniem miesiąca, miesiącem i rokiem,
	 * uwzględniając aktualne przesunięcie miesięcy (monthCount) w aplikacji kalendarza.
	 * 
	 * @param licznik Dzień miesiąca do sprawdzenia, czy jest dniem bieżącym. Wartość licznika
	 *                powinna odpowiadać numerowi dnia miesiąca, który chcemy zweryfikować.
	 *                
	 * @return {@code true} jeśli podany dzień jest dniem bieżącym zgodnie z aktualnie wybranym
	 *         miesiącem i rokiem w kalendarzu. W przeciwnym razie zwraca {@code false}.
	 */
	private boolean isToday(int licznik) {
		if(licznik == now.getDayOfMonth() && now.plusMonths(monthCount).getMonthValue() == now.getMonthValue() && now.plusMonths(monthCount).getYear() == now.getYear()) {
			return true;
		}else {
			return false;
		}
	}

	/**
	 * Uruchamia wątek zegara, który co minute sprawdza aktualny czas i porównuje go
	 * z czasami powiadomień dla wydarzeń.
	 * 
	 * <p>Jeśli czas powiadomienia jest równy bieżącemu czasowi
	 * i powiadomienia są włączone w ustawieniach, wyświetla alert informujący o zbliżającym się wydarzeniu.
	 * 
	 * <p>Wątek działa w nieskończonej pętli i co każde 10 sekund aktualizuje bieżący czas, następnie
	 * iteruje przez listę wydarzeń z {@code DataManager} sprawdzając, czy dla każdego wydarzenia
	 * zdefiniowano czas powiadomienia. Jeśli tak, i czas powiadomienia mieści się w określonym przedziale
	 * czasowym względem bieżącego czasu, oraz powiadomienia są aktywne, wyświetlany jest alert
	 * z informacją o wydarzeniu.
	 * 
	 * <p>Wątek zegara jest wątkiem demonem, co oznacza, że nie zapobiegnie zakończeniu działania programu,
	 *  gdy wszystkie inne wątki nie-demony zostaną zakończone.
	 * 
	 */
	public void clock() {
		Thread thread = new Thread(() -> {
	        while (true) {
	            try {
	                Thread.sleep(60000);
	                dateTimeNow = LocalDateTime.now();
	                Platform.runLater(() -> {
	                	for(int i = 0; i<dm.getListaWydarzen().size(); i++) {
	                			if(!dm.getPowiadomienieValue(i).isEmpty()) {
	                				if(!LocalDateTime.parse(dm.getPowiadomienieValue(i)).isBefore(dateTimeNow.minusMinutes(1)) && !LocalDateTime.parse(dm.getPowiadomienieValue(i)).isAfter(dateTimeNow.plusDays(2))) {
	                					LocalDateTime dataCzasPowiadomienia = LocalDateTime.parse(dm.getPowiadomienieValue(i));
		                				String formattedDateTimeNow = dateTimeNow.format(formatter);
		                				LocalDateTime formattedDateTime = LocalDateTime.parse(formattedDateTimeNow);
		                				if(dataCzasPowiadomienia.equals(formattedDateTime) && !dm.getConfigNotify()) {
		                					Alert alert = new Alert(AlertType.CONFIRMATION);
		                					alert.setTitle("Powiadomienie");
		                					alert.setHeaderText("Wydarzenie "+dm.getListaWydarzen().get(i).getName()+", odbędzie się "+dm.getListaWydarzen().get(i).getDate()+", o godzninie "+dm.getListaWydarzen().get(i).getTime()+".");
		                					alert.setContentText("");
		                					
		                					Toolkit.getDefaultToolkit().beep();
		                					alert.showAndWait();
		                				}
	                				}
	                			}
	                	}	
	                });
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	                break;
	            }
	        }
	    });
	    thread.setDaemon(true);
	    thread.start();
	}
}
