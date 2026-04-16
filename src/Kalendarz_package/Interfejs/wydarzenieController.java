package Kalendarz_package.Interfejs;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import Kalendarz_package.Dane.Kategoria;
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
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;

public class wydarzenieController extends controllerBase implements Initializable {
	
	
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
    
    private ComboBox<Kontakt> comboBox = new ComboBox<>();
    private int filterInt=-1;
    
	@FXML
	private Button backButton;
	@FXML
	private Button dodajWydarzenie;
	@FXML
	private ChoiceBox<Kategoria> kategoriaFiltr;
	
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		Platform.runLater(()->{
			Kategoria kategoria = new Kategoria(-1,"Wszystkie");
			kategoriaFiltr.getItems().add(kategoria);
			kategoriaFiltr.getItems().addAll(dm.getListaKategorii());
			kategoriaFiltr.setOnAction(this::setFiltr);
		});
		
		dodajWydarzenie.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				try {
					przelacz(arg0,dm.getListaWydarzen().get(dm.getListaWydarzen().size()-1).getDbIndex()+1);
				} catch (IOException e) {
					e.printStackTrace();
				}
				
			}
			
		});
		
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
		                //Kontakt kontakt = param.getTableView().getItems().get(cell.getIndex());
		            	Wydarzenie wydarzenie = param.getTableView().getItems().get(cell.getIndex());
		            	//Małpowanie ciong dalszy ehhehe
		            	int index = cell.getIndex();
		            	for(int i=0;i<dm.getListaWydarzen().size();i++) {
		            		if(wydarzenie.getDbIndex() == dm.getListaWydarzen().get(i).getDbIndex()) {
		            			index = dm.getListaWydarzen().get(i).getDbIndex();
		            		}
		            	}
		            	try {
		            		przelacz(event,wydarzenie.getDbIndex());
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
		        

		        

		
		SceneController sControl = new SceneController();
		

		//Wypisz wszystkie Wydarzenia z DataManagera
				Platform.runLater(()->{
					ladujTable();
				});
				
				
			}
	
	public void insertWydarzenie(String data, String adres, String godzina, String nazwa,int index,ArrayList<Kontakt> kontakty){
		Wydarzenie wydarzenie = new Wydarzenie(data,adres,godzina,nazwa);
		wydarzenie.setDbIndex(index);
		for(Kontakt kontakt : kontakty)
			wydarzenie.setKontakt(kontakt);
		wydarzenieList.add(wydarzenie);
		
		ComboBox<Kontakt> comboBox = new ComboBox<>();
		
	}
	public void przelacz(ActionEvent event,int index) throws IOException {
    	SceneController sControl = new SceneController();
		sControl.setDm(dm);
		sControl.switchToEditWydarzenie(event, index);
	}

	
	public void setDm(DataManager dm) {
		this.dm = dm;
	}
	private void setFiltr(ActionEvent event) {
		Kategoria selectedItem = kategoriaFiltr.getValue();
		filterInt = selectedItem.getId();
		wydarzenieTable.getItems().clear();
		ladujTable();
		
	}
	private void ladujTable() {

			
		for(int i=0;i<dm.getListaWydarzen().size();i++) {
			if(filterInt==-1) {
					insertWydarzenie(dm.getListaWydarzen().get(i).getDate(),
							dm.getListaWydarzen().get(i).getAddress(),
							dm.getListaWydarzen().get(i).getTime(),
							dm.getListaWydarzen().get(i).getName(),
							dm.getListaWydarzen().get(i).getDbIndex(),
							dm.getListaWydarzen().get(i).getKontakty());
			}else {
				if(filterInt==dm.getListaWydarzen().get(i).getKategoriaId()) {
					insertWydarzenie(dm.getListaWydarzen().get(i).getDate(),
							dm.getListaWydarzen().get(i).getAddress(),
							dm.getListaWydarzen().get(i).getTime(),
							dm.getListaWydarzen().get(i).getName(),
							dm.getListaWydarzen().get(i).getDbIndex(),
							dm.getListaWydarzen().get(i).getKontakty());
				}
			}

		}
		
		wydarzenieTable.setItems(wydarzenieList);
		
	}
	
}
