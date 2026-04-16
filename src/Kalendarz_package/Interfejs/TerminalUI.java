package Kalendarz_package.Interfejs;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;

import javax.swing.JOptionPane;

import Kalendarz_package.Dane.Kategoria;
import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
import Kalendarz_package.Logika.DataManager;
import Kalendarz_package.Logika.XML;
import Kalendarz_package.Logika.*;
/**
 * Klasa TerminalUI odpowiada za interfejs użytkownika w konsoli, umożliwiając interakcję z kalendarzem.
 */
public class TerminalUI {
	/**
     * Metoda StartUI rozpoczyna interfejs użytkownika, umożliwiając mu wybór różnych opcji z menu, używany w Głównej klasie main.
     *
     * @param kontaktyArr   Lista kontaktów dostępnych w kalendarzu.
     * @param wydarzeniaArr Lista wydarzeń dostępnych w kalendarzu.
     * @param kategorieArr  Lista kategorii dostępnych w kalendarzu.
     * @param DM            Obiekt klasy DataManager, który zarządza danymi w kalendarzu.
     */
	public void StartUI(ArrayList<Kontakt> kontaktyArr,ArrayList<Wydarzenie> wydarzeniaArr,ArrayList<Kategoria> kategorieArr,DataManager DM) {

		int start = 0;
		String Liczbawybor;
		while(start == 0) {
			System.out.println("Wybierz Opcje:\n0.Utworz Kategorie\n1.Utworz Kontaktu\n2.Utworz Wydarzenia\n3.Edytuj wydarzenie\n4.Edytuj Kontakt\n5.Posortuj Kontakty\n6.Posortuj Wydarzenia\n7.Wyswietl Kontakty\n8.Wyswietl Wydarzenia\n9.Zakoncz program");
			try {
				Liczbawybor = JOptionPane.showInputDialog("Wprowadz liczbe wyboru");
				int wyborInt = Integer.parseInt(Liczbawybor);
				switch(wyborInt){
				case 0:
					//Kreator Kategorii
					String nazwa1;
					nazwa1 = JOptionPane.showInputDialog("Podaj Nazwe Kategorii");
					
					
					DM.createKategoria(nazwa1);
					break;
				case 1:
					//Kreator Kontaktu
					
					String imie,nazwisko,mail,numer;
					int phoneInt = 0;
					imie = JOptionPane.showInputDialog("Podaj Imie");
					nazwisko = JOptionPane.showInputDialog("Podaj Nazwisko");
					numer = JOptionPane.showInputDialog("Podaj numer");
					mail = JOptionPane.showInputDialog("Podaj mail");
					try {
						phoneInt = Integer.parseInt(numer);
					}catch(Exception e) {
						System.err.print("numer został zle podany");
					}
					
					
					DM.createKontakt(imie, nazwisko, phoneInt, mail);
					break;
					
				case 2:
					//Kreator Wydarzenia
					
					String data,miejsce,godzina,nazwa;
					nazwa = JOptionPane.showInputDialog("Podaj Nazwe Wydarzenia");
					miejsce = JOptionPane.showInputDialog("Podaj Miejsce Wydarzenia");
					
					try {
					data = JOptionPane.showInputDialog("Podaj Date Wydarzenia| Format:YYYY-MM-DD");
					godzina = JOptionPane.showInputDialog("Podaj godzine Wydarzenia| Format:HH:MM");
					LocalDate dataForm = LocalDate.parse(data);
					LocalTime godzForm = LocalTime.parse(godzina);
					DM.createWydarzenie(nazwa, miejsce, godzForm.toString(), dataForm.toString());
					}catch(Exception e) {
						System.err.println("Błąd Stworzenia Wydarzenia, zły format Daty lub Godziny");
					}
					break;
				case 3:
					//Edycja Wydarzenia
					
					String czynnosc;
					String wyborEdycji;
					for(int i=0;i<wydarzeniaArr.size();i++) {
						System.out.println(i+". "+wydarzeniaArr.get(i).toString());
					}
					String wyborWydarzenia = JOptionPane.showInputDialog("Ktore wydarzenie chcesz zmienic?");
					int wydarzenieInt = Integer.parseInt(wyborWydarzenia);
					System.out.println("Co chcesz zmienic?\n1.Nazwe wydarzenia\n2.Miejsce wydarzenia\n3.Date wydarzenia\n4.Czas wydarzenia\n5.Usun Wydarzenie\n6.Edytuj Kategorie\n7.Dodaj/Usun Osobe z wydarzenia");
					wyborEdycji = JOptionPane.showInputDialog("Podaj czynnosc");
					wyborInt = Integer.parseInt(wyborEdycji);
					switch (wyborInt) {
					case 1:
						//Nazwa wydarzenia
						czynnosc = JOptionPane.showInputDialog("Podaj nowa nazwe wydarzenia");
						DM.wydarzenieZmianaNazwy(czynnosc, wydarzenieInt);
						break;
					case 2:
						//Miejsce wydarzenia
						czynnosc = JOptionPane.showInputDialog("Podaj nowe miejsce wydarzenia");
						DM.wydarzenieZmianaMiejsce(czynnosc, wydarzenieInt);
						break;
					case 3:
						//Data wydarzenia
						czynnosc = JOptionPane.showInputDialog("Podaj nowa date wydarzenia");
						DM.wydarzenieZmianaDaty(czynnosc, wydarzenieInt);
						break;
					case 4:
						//Czas wydarzenia
						czynnosc = JOptionPane.showInputDialog("Podaj nowa godzine wydarzenia");
						DM.wydarzenieZmianaGodziny(czynnosc, wydarzenieInt);
						
						break;
					case 5:
						DM.usunWydarzenie(wydarzenieInt);
						System.err.println("usunieto Wydarzenie");
						
						break;
					case 6:
						System.out.println("Lista Kategori\n-------------------------");
						for(int i=0;i<kategorieArr.size();i++) {
							
							System.out.println(kategorieArr.get(i).toString());
						}System.out.println("--------------------------");
						try {
							czynnosc = JOptionPane.showInputDialog("Zmien Kategorie");
							
							DM.wydarzenieZmianaKategorii(String.valueOf(Integer.parseInt(czynnosc)),wydarzenieInt);
						}catch(Exception e) {
							System.err.println("Zły wybór kategorii");
						}
						break;
					case 7:
						System.out.println("Osoby zapisane w kontakcie:\n");
						System.out.println(wydarzeniaArr.get(wydarzenieInt).kontaktyToString());
						String czynnoscD = JOptionPane.showInputDialog("Wybierz czynnosc:\n1.dodaj osobe do wydarzenia\n2.Usun osobe z wydarzenia");
						int czynnoscInt =Integer.parseInt(czynnoscD);
						switch(czynnoscInt){
						case 1:
							System.out.println("Wybierz kontakt do dodania:\n");
							for(int i=0;i<kontaktyArr.size();i++) {
								System.out.print(i+". "+kontaktyArr.get(i).toString()+"\n");
							}
							
							czynnoscD = JOptionPane.showInputDialog("Wybierz numer kontaktu do dodania");
							czynnoscInt =Integer.parseInt(czynnoscD);
							
							DM.dodajKontaktDoWydarzenie(wydarzenieInt, czynnoscInt);
							break;
						case 2:
							czynnoscD = JOptionPane.showInputDialog("Wybierz numer kontaktu do usuniecia");
							czynnoscInt =Integer.parseInt(czynnoscD);
							DM.usunKontaktZWydarzenie(wydarzenieInt, czynnoscInt);
							break;
						}
						break;
					default:
						System.err.println("Zly wybor");
						break;
					}
					break;
				case 4:
					//Edycja Kontaktu
					
					for(int i=0;i<kontaktyArr.size();i++) 
						System.out.println("("+i+")."+kontaktyArr.get(i).toString());
					
					String wyborKontaktu = JOptionPane.showInputDialog("Ktory Kontakt chcesz zmienic?");
					int kontaktInt = Integer.parseInt(wyborKontaktu);
					if(!(kontaktInt>=kontaktyArr.size())){
						System.out.println("Co chcesz zmienic w kontakcie?\n1.Imie\n2.Nazwisko\n3.nr. Telefonu\n4.Mail\n5.Usun Kontakt\n");
						wyborEdycji = JOptionPane.showInputDialog("Podaj czynnosc");
						wyborInt = Integer.parseInt(wyborEdycji);
						switch (wyborInt) {
						case 1:
							//Imie
							czynnosc = JOptionPane.showInputDialog("Podaj Imie");
							DM.kontaktZmianaImienia(czynnosc, kontaktInt);
							break;
						case 2:
							//Nazwisko
							czynnosc = JOptionPane.showInputDialog("Podaj Nazwisko");
							DM.kontaktZmianaNazwiska(czynnosc, kontaktInt);
							break;
						case 3:
							//Telefon
							czynnosc = JOptionPane.showInputDialog("Podaj nr telefonu");
							try {
								//int czynnoscint = Integer.parseInt(czynnosc);
								DM.kontaktZmianaTelefonu(czynnosc, kontaktInt);
							}catch(Exception e) {
								System.err.println("podany numer jest błędny");
							}
							break;
						case 4:
							//Mail
							czynnosc = JOptionPane.showInputDialog("Podaj mail");
							//kontaktyArr.get(kontaktInt).setMail(czynnosc);
							DM.kontaktZmianaMail(czynnosc, kontaktInt);
							
							break;
						case 5:
							//Usun wydarzenie
							DM.usunKontakt(kontaktInt);
							System.err.println("usunieto Kontakt");
							break;
						default:
							System.out.println("Zly wybor");
							break;
						}
					}else {
						System.out.println("nie ma takiego Kontaktu");
					}

					break;
				case 5:
					//Sortowanie Kontakow
					
					System.out.println("Jak chcesz posortowac kontakty?\n1.po Imieniu\n2.po Nazwisku");
					Liczbawybor = JOptionPane.showInputDialog("Wybierz liczbe");
					wyborInt = Integer.parseInt(Liczbawybor);
					switch(wyborInt){
					case 1:
						Collections.sort(kontaktyArr);
						break;
					case 2:
						Collections.sort(kontaktyArr,new NazwiskoComparator());
						break;
					default:
						System.out.println("Zly wybor");
					}
					XML.ZapiszDoXML(kontaktyArr, wydarzeniaArr,kategorieArr);
					break;
				case 6:
					//Sortowanie Wydarzen
					
					System.out.println("Jak chcesz posortowac Wydarzenia?\n1.Po miejscu\n2.Po Nazwie");
					Liczbawybor = JOptionPane.showInputDialog("Wybierz liczbe");
					wyborInt = Integer.parseInt(Liczbawybor);
					switch(wyborInt){
					case 1:
						Collections.sort(wydarzeniaArr);
						break;
					case 2:
						Collections.sort(wydarzeniaArr,new MiejsceComparator());
						break;
					default:
						System.out.println("Zly wybor");
					}
					XML.ZapiszDoXML(kontaktyArr, wydarzeniaArr,kategorieArr);
					break;
				case 7:
					//Wyswietl Liste Kontaktow
					System.out.print("\n========================================\n\u001B[36m");
					for(int i=0;i<kontaktyArr.size();i++) {
						System.out.println(kontaktyArr.get(i).toString());
					}
					System.out.print("\u001B[0m========================================\n");
					break;
				case 8:
					//Wyswietl Liste Wydarzen
					System.out.print("\n========================================\n\u001B[92m");
					for(int i=0;i<wydarzeniaArr.size();i++) {
						System.out.println(wydarzeniaArr.get(i).toStringList()+"\n");
					}
					System.out.print("\u001B[0m========================================\n");
					break;
				case 9:
					//Wyjdz z programu
					DM.ZamknijProgram();
					start =1;
					break;
				default:
					System.out.println("Zly wybor");
					
					break;
				}
				
			}catch(Exception s) {
				System.out.println("Zly Wybor");
			}
		}
	}
}
