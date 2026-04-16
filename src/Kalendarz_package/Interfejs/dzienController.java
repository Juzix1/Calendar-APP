package Kalendarz_package.Interfejs;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

public class dzienController extends controllerBase implements Initializable{
	
	
	ObservableList<Wydarzenie> wydarzenieList = FXCollections.observableArrayList();

	@FXML
	private TableView<Wydarzenie> wydarzenieTable;
	
	//Kolumny
	
	@FXML
    private TableColumn<Wydarzenie, String> nameColumn;
    @FXML
    private TableColumn<Wydarzenie, String> addressColumn;
    @FXML
    private TableColumn<Wydarzenie, String> timeColumn;
    @FXML
    private TableColumn<Wydarzenie, String> dateColumn;
    @FXML
    private TableColumn<Wydarzenie, String> kontaktColumn;
    @FXML
    private TableColumn<Wydarzenie, String> editColumn;
    
    @SuppressWarnings("unused")
	private ComboBox<Kontakt> comboBox = new ComboBox<>();
	@FXML
	private Label idDnia;
	@FXML
	private Button backButton;
	@FXML
	private Label wydarzenie;
	
	@FXML
	private VBox listaWydarzen;
	
	private LocalDate data;
	private LocalDate day;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		//kolumny TableView
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        //kontaktColumn.setCellValueFactory(new PropertyValueFactory<>("kontakty"));
        editColumn.setCellFactory(param -> {
            // Tworzenie nowego przycisku dla każdego wiersza w kolumnie
            Button editButton = new Button("Edytuj");

            TableCell<Wydarzenie, String> cell = new TableCell<>() {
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
            	//to można użyć żeby wyciągnąć dbIndex
                Wydarzenie wydarzenie = param.getTableView().getItems().get(cell.getIndex());
            	//Małpowanie ciong dalszy ehhehe
            	
            	int index = cell.getIndex();
            	for(int i=0;i<dm.getListaWydarzen().size();i++) {
            		if(wydarzenie.getDbIndex() == dm.getListaWydarzen().get(i).getDbIndex()) {
            			index = dm.getListaWydarzen().get(i).getDbIndex();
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
        kontaktColumn.setCellFactory(column -> {
            return new ComboBoxTableCell<Wydarzenie, String>() {
                @Override
                public void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty) {
                        setGraphic(null);
                    } else {
	                    Wydarzenie wydarzenie = getTableView().getItems().get(getIndex());
	                      
	                    ArrayList<Kontakt> kontakty = wydarzenie.getKontakty();
	                    	if(!kontakty.isEmpty()) {
	                    		ComboBox<String> comboBox = new ComboBox<>();
	                    		comboBox.setSelectionModel(null);
	                        	for (Kontakt kontakt : kontakty) {
		                        	comboBox.getItems().add(kontakt.getName()+" "+kontakt.getLastName());
		                        	System.err.println(kontakt.getDbIndex());
		                        	comboBox.setValue("Kontakty");
	                        	}
		                        comboBox.setOnAction(event -> {
		                        	System.err.println(comboBox.getValue());
		                        });
		                        setGraphic(comboBox);
		                   }
                    }
                }
            };
        });
	
        
		
		        
		
		
		//SceneController sControl = new SceneController();
		
		
		//Wypisz wszystkie Wydarzenia z DataManagera
				Platform.runLater(()->{
					for(int i=0;i<dm.getListaWydarzen().size();i++) {
						if(day.equals(LocalDate.parse(dm.getListaWydarzen().get(i).getDate())))
						insertWydarzenie(dm.getListaWydarzen().get(i).getDate(),
								dm.getListaWydarzen().get(i).getAddress(),
								dm.getListaWydarzen().get(i).getTime(),
								dm.getListaWydarzen().get(i).getName(),
								dm.getListaWydarzen().get(i).getDbIndex(),
								dm.getListaWydarzen().get(i).getKontakty());

						
					}
					
					wydarzenieTable.setItems(wydarzenieList);
					
				});
				
				
				}
				

	@SuppressWarnings("exports")
	public void insertWydarzenie(String data, String adres, String godzina, String nazwa,int index,ArrayList<Kontakt> kontakty){
	Wydarzenie wydarzenie = new Wydarzenie(data,adres,godzina,nazwa);
	wydarzenie.setDbIndex(index);

	for(Kontakt kontakt : kontakty) {
		wydarzenie.setKontakt(kontakt);
	}
		
	wydarzenieList.add(wydarzenie);
	
	@SuppressWarnings("unused")
	ComboBox<Kontakt> comboBox = new ComboBox<>();
	
	}
	@SuppressWarnings("exports")
	public void przelacz(ActionEvent event,int index) throws IOException {
	SceneController sControl = new SceneController();
	sControl.setDm(dm);
	sControl.switchToEditWydarzenie(event, index);
	}
	@SuppressWarnings("exports")
	public void dodajWydarzenie(ActionEvent e) {
		SceneController sControl = new SceneController();
		sControl.setDm(dm);
		try {
			sControl.setDate(data);
			sControl.switchToEditWydarzenie(e,dm.getListaWydarzen().get(dm.getListaWydarzen().size()-1).getDbIndex()+1);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}

	
	public void setTitle(String day) {
		this.day = LocalDate.parse(day);
		idDnia.setText("dzien "+day);
	}
	
	

	public void setDate(LocalDate date) {
		this.data = date;
	}
}
