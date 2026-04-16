package Kalendarz_package.Logika;
import java.util.ArrayList;

import Kalendarz_package.Dane.Kategoria;
import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
import Kalendarz_package.Interfejs.GUI;
import javafx.application.Application;

public class Glowna { 
	public static void main(String[] args) {
		DataManager DM = new DataManager();
//		TerminalUI TUI= new TerminalUI();

		DM.WczytajDane();

//		ArrayList<Kontakt> kontaktyArr = DM.getListaKontaktow();	
//		ArrayList<Wydarzenie> wydarzeniaArr = DM.getListaWydarzen();
//		ArrayList<Kategoria> kategorieArr = DM.getListaKategorii();
		//TUI.StartUI(kontaktyArr, wydarzeniaArr,kategorieArr, DM);
		
		Application.launch(GUI.class, args);

	}
}
	
