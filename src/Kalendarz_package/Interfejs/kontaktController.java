package Kalendarz_package.Interfejs;

import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
import Kalendarz_package.Logika.DataManager;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class kontaktController extends controllerBase implements Initializable {
	
//	private DataManager dm = new DataManager();
	
	ObservableList<Kontakt> kontaktList = FXCollections.observableArrayList();

	@FXML
	private TableView<Kontakt> kontaktTable;
	
	//Kolumny
	
	@FXML
    private TableColumn<Kontakt, String> imieColumn;
    @FXML
    private TableColumn<Kontakt, String> nazwiskoColumn;
    @FXML
    private TableColumn<Kontakt, String> emailColumn;
    @FXML
    private TableColumn<Kontakt, Integer> phoneColumn;
    @FXML
    private TableColumn<Kontakt, String> editColumn;
    
	@FXML
	private Button backButton;
	
	@FXML
	private Button dodajButton;
	
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		dodajButton.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				try {
					przelacz(arg0,dm.getListaKontaktow().get(dm.getListaKontaktow().size()-1).getDbIndex()+1);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
		});
		
		//kolumny TableView
		imieColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nazwiskoColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("mail"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
		
        editColumn.setCellFactory(param -> {
            // Tworzenie nowego przycisku dla każdego wiersza w kolumnie
            Button editButton = new Button("Edytuj");

            TableCell<Kontakt, String> cell = new TableCell<>() {
                @Override
                public void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);


                    if (empty) {
                        setGraphic(null);
                    } else {
                        setGraphic(editButton);
                    }
                }
            };

            editButton.setOnAction(event -> {
            	Kontakt kontakt = param.getTableView().getItems().get(cell.getIndex());
             	//Małpowanie ciong dalszy ehhehe
             	
             	int index = cell.getIndex();
             	for(int i=0;i<dm.getListaKontaktow().size();i++) {
             		if(kontakt.getDbIndex() == dm.getListaKontaktow().get(i).getDbIndex()) {
             			index = dm.getListaKontaktow().get(i).getDbIndex();
             		}
             	}
            	
            	try {
            		przelacz(event,index);
				} catch (IOException e) {
					e.printStackTrace();
				}
            	


            });

            return cell;
        });
		
		SceneController sControl = new SceneController();
		
		//Wypisz wszystkie Kontakty z DataManagera
		Platform.runLater(()->{
			for(int i=0;i<dm.getListaKontaktow().size();i++) {
				insertKontakt(dm.getListaKontaktow().get(i).getName()
						,dm.getListaKontaktow().get(i).getLastName()
						,dm.getListaKontaktow().get(i).getMail()
						,dm.getListaKontaktow().get(i).getPhone(),
						dm.getListaKontaktow().get(i).getDbIndex());
			}
			kontaktTable.setItems(kontaktList);
		});
	}
	
	public void przelacz(ActionEvent event,int index) throws IOException {
    	SceneController sControl = new SceneController();
		sControl.setDm(dm);
		sControl.switchToEditKontakt(event,index);
	}
	
	public void insertKontakt(String Imie,String Nazwisko,String Email,int phone,int index){
		Kontakt kontakt = new Kontakt(Imie,Nazwisko,phone,Email);
		kontakt.setDbIndex(index);
		kontaktList.add(kontakt);
		
	}
	
//	public void setDm(DataManager dm) {
//		this.dm = dm;
//	}
}
