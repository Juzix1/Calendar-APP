package Kalendarz_package.Logika;

import java.sql.SQLException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

import Kalendarz_package.Dane.Kategoria;
import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
/** 
 * <p>Klasa {@code DataManager} służy do zarządzania danymi w aplikacji kalendarza, w tym do wczytywania,
 * zapisywania oraz modyfikacji danych kontakówm wydarzeń, a także kategorii potrzebnych w klasie {@code wydarzeniaController}.
 * W skrócie aplikacja ta wykonuje wszelkie operacje na danych które wywołuje program,
 * i dynamicznie wstawia lub zmienia dane w listach {@code ArrayList} a także wysyła bufor zapytań
 * do Bazy Danych postawionej na serwerze MySql.<p>Zapewnia interfejs do komunikacji
 * z bazą danych SQL oraz lokalnymi plikami XML dla operacji CRUD (Create, Read, Update, Delete).
 * */
public class DataManager {

	
	//config File
	private File config = new File("./data/config");
	private String configPath = "./data/config";

	private ArrayList<Kontakt> kontaktyArr = new ArrayList<Kontakt>();
	private ArrayList<Wydarzenie> wydarzeniaArr = new ArrayList<Wydarzenie>();
	private ArrayList<Kategoria> kategorieArr = new ArrayList<Kategoria>();
	
	/** Getter dla listy kontaktów, metoda ta zwraca całą Listę {@code ArraList<Kontakt>}*/
	public ArrayList<Kontakt> getListaKontaktow(){
		return kontaktyArr;
	}
	/** Getter dla listy wydarzeń, metoda ta zwraca całą Listę {@code ArraList<Wydarzenia>}*/
	public ArrayList<Wydarzenie> getListaWydarzen(){
		return wydarzeniaArr;
	}
	/** Getter dla listy kategorii, metoda ta zwraca całą Listę {@code ArraList<Kategoria>}*/
	public ArrayList<Kategoria> getListaKategorii(){
		return kategorieArr;
	}
	private boolean check =true;
	/** Funkcja która upewnia się, żeby {@code DataManager} nie wczytał danych więcej niż jeden raz w klasie {@link Kalendarz_package.Interfejs.GUIController}*/
	public boolean isEmpty() {
		if(check == true) {
			check= false;
			return true;
		}return check;
	}
	/** Funkcja ta wczytuje wszystkie Dane do List potrzebnych do poprawnego działania aplikacji.
	 * 	<p>Sprawdza czy połączenie z Bazą danych jest nawiązane, jesli tak, to najpierw wysyła bufor do bazy danych,
	 * a potem wczytuje dane z bazy danych do ArrayList.
	 * */
	public void WczytajDane() {
		SQLConn con = new SQLConn();
		try {
			if(con.isConnected()) {
				con.queryWydarzenia(wydarzeniaArr);
				con.queryKontakty(kontaktyArr);
				con.queryKategorie(kategorieArr);
				con.queryRelacja(wydarzeniaArr, kontaktyArr);
				con.loadHexSql(wydarzeniaArr);
				

			}else {
				
				XML.CzytajXML(kontaktyArr, wydarzeniaArr,kategorieArr);
			}
				
		}catch(Exception e) {
			System.err.println("Błąd połączenia z bazą danych. Pobieranie danych z pliku XML");
			XML.CzytajXML(kontaktyArr, wydarzeniaArr,kategorieArr);
		}
	}
	
	
	/** <p>Funkcja ta tworzy nowy Kontakt, tworzy nowy obiekt klasy {@link Kalendarz_package.Dane.Kontakt} i {@link Kalendarz_package.Logika.SQLConn} 
	 * 	<p>Następnie sprawdza wielkość ArrayListy Kontakt i ustawa odpowienik identyfikatora który jest zapisany w bazie danych.
	 * 	<p>Potem Wysyła zapytanie do klasy {@link Kalendarz_package.Logika.SQLConn} i potem dodaje obiekt do Arralisty.
	 * 	<p>Finalnie Zapisuje wszelkie zmiany do pliku XML. Należy jej przekazać String imie,String nazwisko,int phoneInt,String mail.
	 * */
	public void createKontakt(String imie,String nazwisko,int phoneInt,String mail){

		Kontakt kontakt = new Kontakt(imie,nazwisko,phoneInt,mail);
		SQLConn con = new SQLConn();
		//System.err.println(kontaktyArr.get(kontaktyArr.size()-1).getDbIndex()+1);
		
		
		if(kontaktyArr.size() == 0) {
			kontakt.setDbIndex(0);
		}else if(kontaktyArr.size() > 0){
			kontakt.setDbIndex(kontaktyArr.get(kontaktyArr.size()-1).getDbIndex()+1);
		}
		try {
			con.wyslijKontakt(kontakt.getDbIndex(),imie,nazwisko,phoneInt,mail);
		
		}catch(Exception e) {
			System.err.println("Błąd połączenia z bazą danych");
		}
		
		
		kontaktyArr.add(kontakt);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja ta tworzy nowe wydarzenie, tworzy nowy obiekt klasy {@link Kalendarz_package.Dane.Wydarzenie} i {@link Kalendarz_package.Logika.SQLConn} 
	 * 	<p>Następnie sprawdza wielkość ArrayListy Wydarzenie i ustawa odpowienik identyfikatora który jest zapisany w bazie danych.
	 * 	<p>Potem Wysyła zapytanie do klasy {@link Kalendarz_package.Logika.SQLConn} i potem dodaje obiekt do Arralisty.
	 * 	<p>Finalnie Zapisuje wszelkie zmiany do pliku XML. Należy jej przekazać String nazwa,String miejsce,String godzina,String data
	 * */
	public void createWydarzenie(String nazwa,String miejsce,String godzina,String data) {
		Wydarzenie wydarzenie = new Wydarzenie(data,miejsce,godzina,nazwa);
		SQLConn con = new SQLConn();
		if(wydarzeniaArr.size() == 0) {
			wydarzenie.setDbIndex(0);
		}else if(kontaktyArr.size() > 0){
			wydarzenie.setDbIndex(wydarzeniaArr.get(wydarzeniaArr.size()-1).getDbIndex()+1);
			if(wydarzenie.getHexColor() == "") {
				wydarzenie.setHexColor("#666666");
			}
		}
		try {

				
				con.wyslijWydarzenie(wydarzenie.getDbIndex(),nazwa,miejsce,data,godzina,-1);
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		
		wydarzeniaArr.add(wydarzenie);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
		
	}
	/** <p>Funkcja ta tworzy Kontakt, tworzy nowy obiekt klasy {@link Kalendarz_package.Dane.Kategoria} i {@link Kalendarz_package.Logika.SQLConn} 
	 * 	<p>Następnie sprawdza wielkość ArrayListy Kategoria i ustawa odpowienik identyfikatora który jest zapisany w bazie danych.
	 * 	<p>Potem Wysyła zapytanie do klasy {@link Kalendarz_package.Logika.SQLConn} i potem dodaje obiekt do Arralisty.
	 * 	<p>Finalnie Zapisuje wszelkie zmiany do pliku XML. Należy jej przekazać nazwe typu String
	 * */
	public void createKategoria(String nazwa) {
		int id = kategorieArr.size();
		SQLConn con = new SQLConn();
		Kategoria kategoria = new Kategoria(id,nazwa);
		if(kategorieArr.size()==0) {
			kategoria.setDbIndex(0);
		}else
		{
			kategoria.setDbIndex(kategorieArr.get(kategorieArr.size()-1).getDbIndex()+1);
		}
		try {
			con.wyslijKategorie(kategoria.getDbIndex(),id,nazwa);
		}catch(Exception e) {
			System.err.println("Błąd połączenia z bazą danych");
		}
		kategorieArr.add(kategoria);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja ta zmienia wartość parametru name{@link Kalendarz_package.Dane.Wydarzenie}.
	 * 	<p>Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * metody setNazwa. Należy przekazać jej wartość typu string newValue i int id
	 * @param newValue przyjmuje wartość typu string i jest odpowiednikiem nowej wartości do zmiany
	 * */
	public void wydarzenieZmianaNazwy(String newValue,int id) {
		SQLConn con = new SQLConn();
		try { 
				con.wydarzenieUpdate(newValue,1,wydarzeniaArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		wydarzeniaArr.get(id).setName(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja ta zmienia wartość parametru address {@link Kalendarz_package.Dane.Wydarzenie}.
	 * 	<p>Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * metody setAddress. Należy przekazać jej wartość typu string newValue i int id
	 * 	 * @param newValue przyjmuje wartość typu string i jest odpowiednikiem nowej wartości do zmiany

	 * */
	public void wydarzenieZmianaMiejsce(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.wydarzenieUpdate(newValue,2,wydarzeniaArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		wydarzeniaArr.get(id).setAddress(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja ta zmienia wartość parametru date {@link Kalendarz_package.Dane.Wydarzenie}.
	 * 	<p>Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * 	 * @param newValue przyjmuje wartość typu string i jest odpowiednikiem nowej wartości do zmian
	 * metody setDate. Należy przekazać jej wartość typu string newValue i int id
	 * */
	public void wydarzenieZmianaDaty(String newValue,int id) {
		SQLConn con = new SQLConn();
		try { 
				con.wydarzenieUpdate(newValue,4,wydarzeniaArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		wydarzeniaArr.get(id).setDate(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja ta zmienia wartość parametru time {@link Kalendarz_package.Dane.Wydarzenie}.
	 * 	<p>Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * 	 * @param newValue przyjmuje wartość typu string i jest odpowiednikiem nowej wartości do zmiany

	 * metody setTime. Należy przekazać jej wartość typu string newValue i int id
	 * */
	public void wydarzenieZmianaGodziny(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.wydarzenieUpdate(newValue,3,wydarzeniaArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		wydarzeniaArr.get(id).setTime(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja ta zmienia wartość zmiennej kategoria {@link Kalendarz_package.Dane.Wydarzenie}.
	 * 	<p>Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * 	 * @param newValue przyjmuje wartość typu string i jest odpowiednikiem nowej wartości do zmiany
	 * metody setKategoriaId. Należy przekazać jej wartość typu string newValue i int id
	 * */
	public void wydarzenieZmianaKategorii(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.wydarzenieUpdate(newValue,6,wydarzeniaArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		wydarzeniaArr.get(id).setKategoriaId(Integer.parseInt(newValue));
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	
	public void katogeriaZmianaNazwy(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				
				con.KategoriaUpdate(newValue,kategorieArr.get(id).getDbIndex());
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		kategorieArr.get(id).setName(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** <p>Funkcja która usuwa wydarzenie z ArrayListy Wydarzenia, oraz z BazyDanych, wysyła zapytanie do bazy danych
	 * ,a dodatkowo sprawdza i usuwa przypisanie w uchwytach innych klas,
	 * */
	public void usunWydarzenie(int id) {
		SQLConn con = new SQLConn();
		try {
				
				con.usunWydarzenieSQL(wydarzeniaArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		for(int i=0;i<kontaktyArr.size();i++) {
			for(int j=0;j<kontaktyArr.get(i).getWydarzenie().size();j++) {
				if(kontaktyArr.get(i).getWydarzenie().get(j).equals(wydarzeniaArr.get(i))) {
					kontaktyArr.get(i).getWydarzenie().remove(j);
				}
			}

		}
		wydarzeniaArr.remove(id);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
		
	}
	/** <p>Funkcja która usuwa kategorię z ArrayListy kategorieArr, oraz z BazyDanych, wysyła zapytanie do bazy danych.
	 * 
	 * */
	public void usunKategorie(int id) {
		SQLConn con = new SQLConn();
		try {
				
				con.usunKategorieSQL(kategorieArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		kategorieArr.remove(id);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	
	/** Funkcja która przypisuje powiązanie między Kontaktami a Wydarzeniami. Należy przekazać Identyfikator wydarzenia z ArrayListy, i identyfikator Kontaktu*/
	public void dodajKontaktDoWydarzenie(int wydarzenieInt,int czynnosc) {
		SQLConn con = new SQLConn();
		try {
				if(!wydarzeniaArr.get(wydarzenieInt).checkKontakt(kontaktyArr.get(czynnosc)))
					con.joinKontaktToWydarzenie(wydarzenieInt,czynnosc);
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		

		if(!wydarzeniaArr.get(wydarzenieInt).checkKontakt(kontaktyArr.get(czynnosc))) {
		kontaktyArr.get(czynnosc).setDbIndex(czynnosc);
		wydarzeniaArr.get(wydarzenieInt).setKontakt(kontaktyArr.get(czynnosc));
		kontaktyArr.get(czynnosc).setWydarzenie(wydarzeniaArr.get(wydarzenieInt));
		System.err.println("Przypisano Kontkat");
		}else {
			System.err.println("Nie można przypisać tego samego kontaktu");
		}
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** Funkcja która usuwa powiązanie między Kontaktami a Wydarzeniami. 
	 * <p>Należy przekazać Identyfikator wydarzenia z ArrayListy, i identyfikator Kontaktu
	 * */
	public void usunKontaktZWydarzenie(int wydarzenieInt,int czynnosc) {
		SQLConn con = new SQLConn();
		try {
				con.deleteKontaktFromWydarzenie(wydarzenieInt,wydarzeniaArr.get(wydarzenieInt).getKontakty().get(czynnosc).getDbIndex());
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		

		kontaktyArr.get(czynnosc).setDbIndex(0);
		for(int i=0;i<kontaktyArr.size();i++){
			if(wydarzeniaArr.get(wydarzenieInt).getKontakty().get(czynnosc).equals(kontaktyArr.get(i))) {
				for(int j=0;j<kontaktyArr.get(i).getWydarzenie().size();j++) {
					if(kontaktyArr.get(i).getWydarzenie().get(j).equals(wydarzeniaArr.get(wydarzenieInt)))
						System.err.println(kontaktyArr.get(i).getWydarzenie().get(j).toString());;
						kontaktyArr.get(i).getWydarzenie().remove(j);
				}
			}
		}
		wydarzeniaArr.get(wydarzenieInt).usunKontakt(czynnosc);

		
		
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	
	}
	/** Funkcja usuwa Kontakt z ArrayListy oraz z Bazy Danych, należy przekazać identyfikator ArrayListy
	 * 	. <p>Dodatkowo Funkcja ta sprawdza że identyfikator Kontaktu nie istniał w powiązaniu z Wydarzeniem, wtedy usuwa to powiązanie. 
	 * */
	public void usunKontakt(int id) {
		SQLConn con = new SQLConn();
		try {
				con.usunKontaktSQL(kontaktyArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		

		for(int i=0;i<wydarzeniaArr.size();i++) {
			for(int j=0;j<wydarzeniaArr.get(i).getKontaktySize();j++) {
				if(wydarzeniaArr.get(i).getKontakty().get(j).equals(kontaktyArr.get(id))) {
					wydarzeniaArr.get(i).getKontakty().remove(j);
				}
			}

		}
		kontaktyArr.remove(id);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
		
	}
	/** Funkcja ta zmienia wartość zmiennej name {@link Kalendarz_package.Dane.Kontakt}.
	 * 	Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * metody setName. Należy przekazać jej wartość typu string newValue i int id
	 * */
	public void kontaktZmianaImienia(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.kontaktUpdate(newValue,1,kontaktyArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		kontaktyArr.get(id).setName(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** Funkcja ta zmienia wartość zmiennej nazwisko {@link Kalendarz_package.Dane.Kontakt}.
	 * 	Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * metody setLastName. Należy przekazać jej wartość typu string newValue i int id
	 * */
	public void kontaktZmianaNazwiska(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.kontaktUpdate(newValue,2,kontaktyArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		kontaktyArr.get(id).setLastName(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** Funkcja ta zmienia wartość zmiennej phone {@link Kalendarz_package.Dane.Kontakt}.
	 * 	Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * metody setPhone. Należy przekazać jej wartość typu string newValue i int id. Funkcja zamienia wartość Stringową na wartość Intową i przekazuje ją do ArrayListy.
	 * */
	public void kontaktZmianaTelefonu(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.kontaktUpdate(newValue,3,kontaktyArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		int number = Integer.parseInt(newValue);
		kontaktyArr.get(id).setPhone(number);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** Funkcja ta zmienia wartość zmiennej mail {@link Kalendarz_package.Dane.Kontakt}.
	 * 	Wysyła zapytanie do klasy  {@link Kalendarz_package.Logika.SQLConn},a następnie zmienia wartość za pomocą
	 * metody setMail. Należy przekazać jej wartość typu string newValue i int id
	 * */
	public void kontaktZmianaMail(String newValue,int id) {
		SQLConn con = new SQLConn();
		try {
				con.kontaktUpdate(newValue,4,kontaktyArr.get(id).getDbIndex());
			
			}catch(Exception e) {
				System.err.println("Błąd połączenia z bazą danych");
			}
		kontaktyArr.get(id).setMail(newValue);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** Funkcja ta wczytuje nowy plik XML, zapisuje wartości wyciągnięte z pliku
	 * do ArrayList kontaktów, wydarzeń i kategorii, a nastepnie czyści Baze danych i za pomocą pętli wczytuje nowe wartości wczytane z pliku XML*/
	public void loadNewXml(File file) throws Exception {
		FileReader fileReader = new FileReader(file);
		BufferedReader reader = new BufferedReader(fileReader);
		BufferedWriter writer = new BufferedWriter(new FileWriter(XML.getSciezka(), false));
		String line;
		 while((line = reader.readLine()) != null){
			 writer.append(line);
		 }
		 fileReader.close();
		 reader.close();
		 writer.close();
		 resetArrays();
		 XML.CzytajXML(kontaktyArr, wydarzeniaArr,kategorieArr);
		 try {
			 SQLConn con = new SQLConn();
			 con.resetSqlDb();
			 for(int i=0;i<kontaktyArr.size();i++) {
						con.wyslijKontakt(kontaktyArr.get(i).getDbIndex(),kontaktyArr.get(i).getName(),kontaktyArr.get(i).getLastName(),kontaktyArr.get(i).getPhone(),kontaktyArr.get(i).getMail());
			 }
			 for(int i=0;i<wydarzeniaArr.size();i++) {
				 		con.wyslijWydarzenie(wydarzeniaArr.get(i).getDbIndex(),wydarzeniaArr.get(i).getName(),wydarzeniaArr.get(i).getAddress(),wydarzeniaArr.get(i).getDate(),wydarzeniaArr.get(i).getTime(),wydarzeniaArr.get(i).getKategoriaId());
				 		con.setHex(wydarzeniaArr.get(i).getHexColor(), wydarzeniaArr.get(i).getDbIndex());
						con.setPowiadomienie(wydarzeniaArr.get(i).getPowiadomienie(), wydarzeniaArr.get(i).getDbIndex());
						
			 }
//			 for(int i=0;i<kategorieArr.size();i++) {
//				 con.wyslijKategorie(kategorieArr.get(i).getDbIndex(),kategorieArr.get(i).getId(),kategorieArr.get(i).getName());		 
//				 }
		 }catch(Exception e) {
			 System.err.println("Błąd połączenia z bazą danych");
		 }
		 
		 
	}
	private void resetArrays() {
		wydarzeniaArr.clear();
		kontaktyArr.clear();
		kategorieArr.clear();
	}
	/** funkcja używana w klasie {@link Kalendarz_package.Interfejs.GUIController} i {@link Kalendarz_package.Interfejs.GUI},
	 * 	służy do poprawnego zamknięcia programu, po wywołaniu wysyła Bufor do bazy danych, i wtedy dopiero zamyka aplikacje.
	 * */
	public void ZamknijProgram() {
		SQLConn con = new SQLConn();
		try {
			con.zaladujBufor();
		} catch (SQLException e) {
			
			System.err.println("Błąd Połączenia z Bazą Danych");
		}
	}
	/** Funckja do wyciągnięcia wartości HEX potrzebnej do ustawienia koloru wydarzenia na interfejsie
	 * 	z konkretnego obiektu klasy {@link Kalendarz_package.Dane.Wydarzenie}.*/
	public String getHexValue(int i) {
		return wydarzeniaArr.get(i).getHexColor();
	}
	/**Funckja przypisująca nową wartość HEX do konkretnego obiektu klasy {@link Kalendarz_package.Dane.Wydarzenie} */
	public void setHexValue(String hex,int i) {
		SQLConn con = new SQLConn();
		try {
			con.setHex(hex, i);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		wydarzeniaArr.get(i).setHexColor(hex);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	/** Funckja do wyciągnięcia wartości powiadomienia potrzebnej do ustawienia powiadomienia wydarzenia na interfejsie
	 * 	z konkretnego obiektu klasy {@link Kalendarz_package.Dane.Wydarzenie}.*/
	public String getPowiadomienieValue(int i) {
		return wydarzeniaArr.get(i).getPowiadomienie();
	}
	/**Funckja przypisująca nową wartość typu String powiadomienia do konkretnego obiektu klasy {@link Kalendarz_package.Dane.Wydarzenie} */
	public void setPowiadomienieValue(String powiadomienie,int i) {
		SQLConn con = new SQLConn();
		try {
			con.setPowiadomienie(powiadomienie, i);
		} catch (Exception e) {
			e.printStackTrace();
		}
		wydarzeniaArr.get(i).setPowiadomienie(powiadomienie);
		XML.ZapiszDoXML(kontaktyArr,wydarzeniaArr,kategorieArr);
	}
	
	
	/**Funckja zapisująca  wszystkie zmienne konfiguracyjne używane w klasie {@link Kalendarz_package.Interfejs.settingController} do pliku config */
	public void saveConfig(String content) {
		try {
			Properties properties = new Properties();
			FileOutputStream writer =  new FileOutputStream(config);
			properties.store(writer, null);
			if(!config.exists()) {
				config.createNewFile();
			}
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	/**Funckja wczytująca zmienną konfiguracyjną EventDelete używane w klasie {@link Kalendarz_package.Interfejs.settingController} z pliku config */
	public boolean getConfigEventDelete() {
		try {
			FileInputStream reader = new FileInputStream(config);
			Properties properties = new Properties();
			
			properties.load(reader);
			reader.close();
			return Boolean.parseBoolean(properties.getProperty("automaticDelete"));
			
		} catch (FileNotFoundException e) {
		} catch (IOException e) {

		}
		return false;
	}
	/**Funckja zapisująca konkretną zmienną konfiguracyjne automaticDelete używaną w klasie {@link Kalendarz_package.Interfejs.settingController} do pliku config */
	public void setConfigEventDelete(boolean bool) {
		try {

			Properties properties = new Properties();
			FileInputStream reader = new FileInputStream(config);
			properties.load(reader);
			reader.close();
			FileOutputStream writer = new FileOutputStream(config);
			properties.setProperty("automaticDelete", ""+bool+"");
			properties.store(writer, null);
			writer.close();
		}catch(IOException se) {
		
		}

	}
	
	public boolean getConfigNotify() {
		try {
			FileInputStream reader = new FileInputStream(config);
			Properties properties = new Properties();
			
			properties.load(reader);
			reader.close();
			return Boolean.parseBoolean(properties.getProperty("notifications"));
			
		} catch (FileNotFoundException e) {
		} catch (IOException e) {

		}
		return false;
	}
	/**Funckja zapisująca konkretną zmienną konfiguracyjne notifications używaną w klasie {@link Kalendarz_package.Interfejs.settingController} do pliku config */
	public void setConfigNotify(boolean bool) {
		try {

			Properties properties = new Properties();
			FileInputStream reader = new FileInputStream(config);
			properties.load(reader);
			reader.close();
			FileOutputStream writer = new FileOutputStream(config);
			properties.setProperty("notifications", ""+bool+"");
			properties.store(writer, null);
			writer.close();
		}catch(IOException se) {
		
		}

	}
	/**Funcja wczytująca cały plik config */
	public void readConfig() {
		try {
			FileInputStream reader = new FileInputStream(configPath);
			Properties properties = new Properties();


			properties.load(reader);
			reader.close();



		}catch(IOException se) {
			Properties properties = new Properties();
			properties.setProperty("notifications", "true");
			properties.setProperty("automaticDelete", "false");
			properties.setProperty("muted", "false");
			properties.setProperty("DBConnectivity", "true");
			try {
				config.createNewFile();
				FileOutputStream writer = new FileOutputStream(config);
			
				properties.store(writer, null);
				writer.close();
				
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		}
	}

	
	
}
