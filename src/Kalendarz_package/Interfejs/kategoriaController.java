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
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class kategoriaController extends controllerBase implements Initializable {
	
	
	ObservableList<Kategoria> kategoriaList = FXCollections.observableArrayList();

	@FXML
	private TableView<Kategoria> kategorieTable;
	
	//Kolumny
	
	@FXML
    private TableColumn<Kategoria, String> nameColumn;
    @FXML
    private TableColumn<Kategoria, String> editColumn;
    

    
	@FXML
	private Button backButton;
	@FXML
	private Button dodajKategorie;
	
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		dodajKategorie.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				Dialog<String> dialog = new Dialog<>();
				dialog.setTitle("Nowa Kategoria");
				ButtonType type = new ButtonType("Anuluj", ButtonData.CANCEL_CLOSE);
				dialog.setContentText("Sample");
				dialog.getDialogPane().getButtonTypes().add(type);
				dialog.setResizable(true);
				dialog.getDialogPane().setPrefSize(300, 100);
				dialog.setResizable(false);

				TextField textfield = new TextField();
				textfield.setMaxSize(100, 100);
				textfield.setPrefWidth(300);
				Button button = new Button("Stwórz nową Kategorię");

				button.setOnAction(new EventHandler<ActionEvent>() {

					@Override
					public void handle(ActionEvent arg0) {
						
						dm.createKategoria(textfield.getText());
						kategorieTable.getItems().clear();
						ladujTable();
						dialog.close();
						
					}
					
				});
				VBox vbox = new VBox();
				vbox.getChildren().addAll(textfield, button);
				dialog.getDialogPane().setContent(vbox);
				dialog.showAndWait();
				
				//przelacz(arg0,dm.getListaWydarzen().get(dm.getListaWydarzen().size()-1).getDbIndex()+1);

			}
			
		});
		
		//kolumny TableView
				nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
				editColumn.setCellFactory(param -> {
		            // Tworzenie nowego przycisku dla każdego wiersza w kolumnie
		            Button editButton = new Button("Edytuj");

		            TableCell<Kategoria, String> cell = new TableCell<>() {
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
		            	Kategoria kategoria = param.getTableView().getItems().get(cell.getIndex());
		             	//Małpowanie ciong dalszy ehhehe
		             	
		            	Dialog<String> dialog = new Dialog<>();
						dialog.setTitle("Edytuj");
						ButtonType type = new ButtonType("Anuluj", ButtonData.CANCEL_CLOSE);
						dialog.setContentText("Sample");
						dialog.getDialogPane().getButtonTypes().add(type);
						dialog.setResizable(true);
						dialog.getDialogPane().setPrefSize(300, 100);
						dialog.setResizable(false);

						TextField textfield = new TextField();
						textfield.setMaxSize(100, 100);
						textfield.setPrefWidth(300);

		             	int index = cell.getIndex();
		             	int id;
		             	for(int i=0;i<dm.getListaKategorii().size();i++) {
		             		if(kategoria.getDbIndex() == dm.getListaKategorii().get(i).getDbIndex()) {
		             			index = dm.getListaKategorii().get(i).getDbIndex();
		             			textfield.setText(dm.getListaKategorii().get(index).getName());
		             		}
		             	}
		             	id = index;
						Button button = new Button("Edytuj");
						Button usun = new Button("Usun");
						usun.setOnAction(new EventHandler<ActionEvent>() {

							@Override
							public void handle(ActionEvent arg0) {
								dm.usunKategorie(id);
								kategorieTable.getItems().clear();
								ladujTable();
								dialog.close();
							}
							
						});
						button.setOnAction(new EventHandler<ActionEvent>() {

							@Override
							public void handle(ActionEvent arg0) {
								dm.katogeriaZmianaNazwy(textfield.getText(), id);
								kategorieTable.getItems().clear();
								ladujTable();
								dialog.close();
							}
							
						});
						Text text = new Text("Edytuj nazwe");
						VBox vbox = new VBox();
						vbox.getChildren().addAll(text,textfield, button,usun);
						dialog.getDialogPane().setContent(vbox);
						dialog.showAndWait();


		            });

		            return cell;
		        });

		SceneController sControl = new SceneController();
		

		//Wypisz wszystkie Wydarzenia z DataManagera
				ladujTable();
				
				
			}
	
	public void insertKategoria(int id,String nazwa,int dbIndex){
		Kategoria kategoria = new Kategoria(id, nazwa);
		kategoria.setDbIndex(dbIndex);
		kategoriaList.add(kategoria);
		
		
		
	}
	private void ladujTable() {
		Platform.runLater(()->{
			for(int i=0;i<dm.getListaKategorii().size();i++) {
				insertKategoria(dm.getListaKategorii().get(i).getId(),dm.getListaKategorii().get(i).getName(),dm.getListaKategorii().get(i).getDbIndex());
			}
			
			kategorieTable.setItems(kategoriaList);
			
		});
	}
	public void przelacz(ActionEvent event,int index) throws IOException {
    	SceneController sControl = new SceneController();
		sControl.setDm(dm);
		sControl.switchToEditWydarzenie(event, index);
	}
	
//	public void powrot(ActionEvent e) throws IOException {
//		SceneController sControl = new SceneController();
//		sControl.setDm(dm);
//		sControl.switchToMain(e);
//	}
	
	public void setDm(DataManager dm) {
		this.dm = dm;
	}

}
