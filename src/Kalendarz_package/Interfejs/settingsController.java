package Kalendarz_package.Interfejs;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ResourceBundle;
import java.util.Scanner;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;

public class settingsController extends controllerBase implements Initializable {

	FileChooser fileChooser = new FileChooser();
	//Scanner scanner = new Scanner();
	
	@FXML
	private CheckBox eventsCheckbox;
	@FXML
	private CheckBox notifyCheckbox;
	@FXML
	private TextArea textArea;
	@FXML
	private Label xmlWarningLabel;
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		//fileChooser.setInitialDirectory(new File("D:\\Users\\kapik\\eclipse-workspace\\Technologie-Komponentowe\\Kalendarz05_06"));
		
		Platform.runLater(()->{
			if(dm.getConfigEventDelete()==true) {
				eventsCheckbox.setSelected(true);	
			}
			if(dm.getConfigNotify()==true) {
				notifyCheckbox.setSelected(true);
			}
			
		});
	}
	
    public void loadNewXML(ActionEvent event) {
    		
    		
    		try {
    			xmlWarningLabel.setVisible(false);
    			FileChooser.ExtensionFilter extFilter = new ExtensionFilter("Plik XML (*.xml)", "*.xml");
        		fileChooser.getExtensionFilters().add(extFilter);
    			File file = fileChooser.showOpenDialog(new Stage());

				dm.loadNewXml(file);
			} catch (FileNotFoundException e) {
				System.err.println("Nie wybrano pliku");
			} catch (IOException e) {
				System.err.println("Nie wybrano pliku");
			}catch(Exception e) {
				System.err.println("nie wybrano pliku");
				xmlWarningLabel.setText("Nie wybrano pliku");
				xmlWarningLabel.setVisible(true);
			}
    		
    		
    			
    			
    		

    }

    
    public void switchDeleteEvents(ActionEvent event) {
    	System.err.println("trest");
    	dm.setConfigEventDelete(eventsCheckbox.isSelected());
    	
    	
    }
    public void switchNotification(ActionEvent event) {
    	dm.setConfigNotify(notifyCheckbox.isSelected());
    }

}
