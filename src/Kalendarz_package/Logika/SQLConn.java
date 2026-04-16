/**Pobiera wszystkie klasy z pakietu Logika */
package Kalendarz_package.Logika;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import Kalendarz_package.Dane.Kategoria;
import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
/** <p>Klasa ta obsługuje wysyłanie danych do Bazy Danych, Tworzy zapytania na podstawie zmienionych, lub na nowo dodanych obiektów i ich wartości do bazy.
 * 	<p>Tworzy bufor z wszystkimi zapytaniami w języku SQL, i co 10 zapytań wysyła jeden bufor do bazy danych i czyści plik z buforem.
 * 	<p>Program też przy okazji sprawdza w tym miejscu czy istnieje połączenie z bazą danych, jeśli nie, nie zwaraca wartości połączeniowej i zmusza program do 
 * wczytania danych z pliku kalendarzBackup.xml.
 * */
public class SQLConn {
	//Bufor
	private BuforBazyDanych bufor = new BuforBazyDanych();

	public void zaladujBufor() throws SQLException {
		//System.out.println("Ladowanie bufora");
			if(bufor.czytajBufor() != "") {
				try {
					Connection con = polaczDB();
					Statement stmt = con.createStatement();
					String str =bufor.czytajBufor();
					
					stmt.execute(str);
					stmt.close();
					con.close();
					
					bufor.wyczyscBufor();

					System.out.println("\u001b[32mAplikacja zsynchronizowana z Bazą Danych\u001B[0m");
				}catch(Exception e) {
					//Jesli wystapi Blad Bufora, resetuje bufor
					
					try {
						Connection con = polaczDB();
						if(!con.isClosed()) {
						bufor.wyczyscBufor();
						System.out.println("\u001B[31mBlad Synchronizacji, Reset Bufora\u001B[0m"); 
						}
					}catch(Exception s) {
						//System.err.println(s.getMessage());
					}

				}
			}else {
				//System.err.println("pusty");
			}
	}
	/**<p>Funkcja ta przypisuje zapytania do bazy do pliku buforu, @param q przyjmuje te wartość które jest ustawiana w każdej metodzie tej klasy */
	private void setQuery(String q) throws SQLException {

		if(bufor.checkBufor()) {
			bufor.zapiszDoPliku(q);
			zaladujBufor();
			
		}else {
			bufor.zapiszDoPliku(q);
		}
		

	}

	/**
	 * Funkcja ta nawiązuje połączenie z bazą danych MySQL za pomocą sterownika DriverManager, który umożliwia połączenia się aplikacji języka Java z bazą danych MySQL.
	 * 
	 * @return Obiekt typu Connection reprezentujący połączenie z bazą danych.
	 * @throws SQLException Jeśli wystąpi błąd podczas nawiązywania połączenia.
	 */
	private Connection polaczDB() throws SQLException {
		String url="jdbc:mysql://localhost:3306/kalendarzdb?allowMultiQueries=true";
		String user="root";
		String haslo="";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url,user,haslo);
			return con;
		}catch(Exception e) {
			
		}
		return null;
	}
	/**
	 * Sprawdza, czy istnieje aktywne połączenie z bazą danych. Jeśli nie, to wyrzuci błąd Exception, ponieważ kiedy połaczenia między bazą nie ma, to metoda {@code !con.isClosed()} nawet nie zwróci nic, ponieważ potrzebne jest połącznienie z bazą,aby ta wartość została zwrócona,
	 * 
	 * @return true, jeśli istnieje aktywne połączenie, w przeciwnym razie false.
	 */
	public boolean isConnected(){
		
		try {
		Connection con = polaczDB();
		if(!con.isClosed()) {
			//Tutaj polaczono
			zaladujBufor();
			return true;
			
		}else {
			return false;
		}
		
		}catch(Exception e) {
			//Tutaj nie Polaczono
			return false;
			
		}
	}
	

	/**
	 * Usuwa wydarzenie o określonym identyfikatorze z bazy danych.
	 * 
	 * @param id identyfikator wydarzenia do usunięcia
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void usunWydarzenieSQL(int id) throws SQLException {
		String query = "DELETE FROM wydarzenia where id="+id+";DELETE FROM relacja_kontakt_wydarzenie where id_wydarzenie="+id+";";
			setQuery(query);

	}
	/**
	 * Usuwa kategorie o określonym identyfikatorze z bazy danych.
	 * 
	 * @param id identyfikator kategorii do usunięcia
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void usunKategorieSQL(int id) throws SQLException{
		String query = "DELETE FROM kategorie where id="+id+";";
		setQuery(query);
	}
	/**
	 * Usuwa Kontakt o określonym identyfikatorze z bazy danych.
	 * 
	 * @param id identyfikator kontaktu do usunięcia
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void usunKontaktSQL(int id) throws SQLException {
		String query = "DELETE FROM kontakty where id="+id+";DELETE FROM relacja_kontakt_wydarzenie where id_kontakt="+id+";";
		//if(!isConnected())
		setQuery(query);
			/*Connection con = polaczDB();
			Statement stmt = con.createStatement();

			stmt.execute(query);
			stmt.close();
			con.close();
			*/
			
	}
	/**
	 * Usuwa wszystkie dane z tabeli kontakty w bazie danych.
	 * <p>Ta operacja nie może zostać zapisana do Bufora, dlatego wykonuje się od razu kiedy istnieje połaczenie z bazą danych.
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	private void truncKontakty() throws SQLException {
		String query = "TRUNCATE kontakty";
		//if(!isConnected())
			//setQuery(query);
		Connection connection = polaczDB();
		Statement statement = connection.createStatement();
		statement.executeUpdate(query);
	}
	/**
	 * Usuwa wszystkie dane z tabeli wydarzenia w bazie danych.
	 * <p>Ta operacja nie może zostać zapisana do Bufora, dlatego wykonuje się od razu kiedy istnieje połaczenie z bazą danych.
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	private void truncWydarzenia() throws SQLException {
		String query = "TRUNCATE wydarzenia";
		//if(!isConnected())
			//setQuery(query);
		Connection connection = polaczDB();
		Statement statement = connection.createStatement();
		statement.executeUpdate(query);

			
			
	}
	/**
	 * Usuwa wszystkie dane z tabeli kategorie w bazie danych.
	 * <p>Ta operacja nie może zostać zapisana do Bufora, dlatego wykonuje się od razu kiedy istnieje połaczenie z bazą danych.
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	private void truncKategorie() throws SQLException {
		String query = "TRUNCATE kategorie";
		//if(!isConnected())
			//setQuery(query);
		Connection connection = polaczDB();
		Statement statement = connection.createStatement();
		statement.executeUpdate(query);

			
			
	}
	/**
	 * Aktualizuje określone pole dla danego kontaktu w tabeli kontakty.
	 * 
	 * @param name  nowa wartość pola, które ma zostać zaktualizowane
	 * @param index indeks pola do zaktualizowania (1 - imię, 2 - nazwisko, 3 - numer telefonu, 4 - adres e-mail)
	 * @param id    identyfikator kontaktu, którego pole ma zostać zaktualizowane
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void kontaktUpdate(String name,int index,int id) throws SQLException {
		String select="";
		switch (index) {
		case 1:
			select = "imie";
			break;
		case 2:
			select = "nazwisko";
			break;
		case 3:
			select = "phoneNumber";
			break;
		case 4:
			select = "mail";
			break;
		}
		
			String query = "UPDATE kontakty SET "+select+" = \""+name+"\" WHERE id = \""+id+"\";";
			//if(!isConnected())
				setQuery(query);

	}
	/**
	 * Aktualizuje określone pole dla danego wydarzenia w tabeli wydarzenia.
	 * 
	 * @param name  nowa wartość pola, które ma zostać zaktualizowane
	 * @param index indeks pola do zaktualizowania (1 - nazwa, 2 - miejsce, 3 - godzina, 4 - data, 6 - kategoria)
	 * @param id    identyfikator wydarzenia, którego pole ma zostać zaktualizowane
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void wydarzenieUpdate(String name,int index,int id) throws SQLException {
		String select="";
		
		switch (index) {
		case 1:
			select = "nazwa";
			break;
		case 2:
			select = "miejsce";
			break;
		case 3:
			select = "godzina";
			break;
		case 4:
			select = "data";
		case 6:
			select = "kategoria";
			break;
			
		}
		if(index==6) {
			String query = "UPDATE wydarzenia SET "+select+" = "+name+" WHERE id = "+id+";";
			setQuery(query);
		}else {
		String query = "UPDATE wydarzenia SET "+select+" = \""+name+"\" WHERE id = "+id+";";
		setQuery(query);
		}
		//if(!isConnected())
		
	}/**
	 * Aktualizuje nazwę kategorii o określonym identyfikatorze w tabeli kategorie.
	 * 
	 * @param name nowa nazwa kategorii
	 * @param id   identyfikator kategorii, której nazwa ma zostać zaktualizowana
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void KategoriaUpdate(String name, int id) throws SQLException {
		String query = "UPDATE kategorie SET nazwa = \""+name+"\" WHERE id = "+id+";";
			setQuery(query);
	}
	
	
	
	/**Funkcja ta wysyła nowy obiekt klasy Wydarzenie do bazy danych 
	  * @param id       identyfikator nowego wydarzenia
 * @param nazwa    nazwa nowego wydarzenia
 * @param miejsce  miejsce nowego wydarzenia
 * @param data     data nowego wydarzenia
 * @param godzina  godzina nowego wydarzenia
 * @param kategoria identyfikator kategorii nowego wydarzenia*/
	public void wyslijWydarzenie(int id,String nazwa,String miejsce,String data,String godzina,int kategoria) throws SQLException {
			String query = "INSERT INTO wydarzenia (id,nazwa,miejsce,data,godzina,kategoria) VALUES ("+id+",\""+nazwa+"\",\""+miejsce+"\",\""+data+"\",\""+godzina+"\","+kategoria+");";

			//if(!isConnected()) {
				setQuery(query);
			
		}
	/**Funkcja ta wysyła nowy obiekt klasy Kategoria do bazy danych 
	  * @param dbIndex       identyfikator dla bazy danych nowej Kategorii
	  * @param id identyfikator Kategorii
	  * @param nazwa wartość nazwy kategorii
	  * */
	public void wyslijKategorie(int dbIndex,int id,String nazwa) throws SQLException {
		String query = "INSERT INTO kategorie (id,idKategorii,nazwa) VALUES ("+dbIndex+","+id+",\""+nazwa+"\")";
		
				setQuery(query);
	}
			
		
	
	/**Funkcja ta wysyła nowy obiekt klasy Kontakt do bazy danych 
	  * @param id       identyfikator nowego Kontaktu
	* @param id    identyfikator nowego kontaktu
	* @param imie  imie nowego kontaktu
	* @param nazwisko     nazwisko nowego kontatku
	* @param phone  numer telefonu nowego kontatku
	* @param mail  e-mail nowego kontatku*/
	public void wyslijKontakt(int id,String imie,String nazwisko,int phone,String mail) throws SQLException {
			String query = "INSERT INTO kontakty (id,imie,nazwisko,phoneNumber,mail) VALUES ("+id+",\""+imie+"\",\""+nazwisko+"\",\""+phone+"\",\""+mail+"\");";
			//if(!isConnected()) {
				setQuery(query);
	} 
	/**Funckja która pobiera Kontakty z Bazy danych i zapisuje je do {@code ArrayListy<Kontakt>} */
	public void queryKontakty(ArrayList<Kontakt> kontakty) {
		try {
		Connection con = polaczDB();
		Statement stmt = con.createStatement();
		ResultSet result=stmt.executeQuery("select * from kontakty");
		
		while(result.next()) {
			Kontakt kontakt = new Kontakt(result.getString(2),result.getString(3),result.getInt(4),result.getString(5));
			kontakt.setDbIndex(result.getInt(1));
			kontakty.add(kontakt);
		}
		stmt.close();
		con.close();
		}catch(Exception e) {
			System.err.print("błąd zapytania");
		}
	}

	/**Funckja która pobiera Wydarzenia z Bazy danych i zapisuje je do {@code ArrayListy<Wydarzenie>} */
	public void queryWydarzenia(ArrayList<Wydarzenie> wydarzenia) {
		try {
			Connection con = polaczDB();
			Statement stmt = con.createStatement();
			ResultSet result=stmt.executeQuery("select * from wydarzenia");
			while(result.next()) {
				
				Wydarzenie wydarzenie = new Wydarzenie(result.getString(5),result.getString(3),result.getString(4),result.getString(2));
				
				wydarzenie.setDbIndex(result.getInt(1));
				wydarzenie.setKategoriaId(result.getInt(8));
				wydarzenia.add(wydarzenie);
				
			}
			stmt.close();
			con.close();
		}catch(Exception e) {
			System.err.print(e.getMessage());
			
		}
	}
	
	/**Funckja która pobiera Relacje z Bazy danych i zapisuje je w Klasach jako relacje między sobą
	 * <p> Dla przykładu przypisuje Jana Kowalskiego Do Urodzin Bartka */
	public void queryRelacja(ArrayList<Wydarzenie> wydarzenia,ArrayList<Kontakt> kontakty) {
		try {
			Connection con = polaczDB();
			Statement stmt = con.createStatement();
			ResultSet result=stmt.executeQuery("select * from relacja_kontakt_wydarzenie");
			
			while(result.next()) {
				wydarzenia.get(result.getInt(3)).setKontakt(kontakty.get(result.getInt(2)));
				kontakty.get(result.getInt(2)).setWydarzenie(wydarzenia.get(result.getInt(3)));
			}
			stmt.close();
			con.close();
		}catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	/**Funckja która pobiera kategorie z Bazy danych i zapisuje je do {@code ArrayListy<Kategorie>} */
	public void queryKategorie(ArrayList<Kategoria> kategorie) {
		try {
			Connection con = polaczDB();
			Statement stmt = con.createStatement();
			ResultSet result=stmt.executeQuery("select * from kategorie");
			
			while(result.next()) {
				Kategoria kategoria = new Kategoria(result.getInt(2),result.getString(3));
				
				kategoria.setDbIndex(result.getInt(1));
				kategorie.add(kategoria);
			}
			stmt.close();
			con.close();
		}catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	/**
	 * Tworzy nową relację między kontaktem a wydarzeniem w bazie danych.
	 * 
	 * @param wydarzenieInt identyfikator wydarzenia
	 * @param czynnosc      identyfikator kontaktu
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void joinKontaktToWydarzenie(int wydarzenieInt,int czynnosc) throws SQLException {
			String query = "INSERT INTO relacja_kontakt_wydarzenie (id_kontakt,id_wydarzenie) VALUES ("+czynnosc+","+wydarzenieInt+");";
			//if(!isConnected())
				setQuery(query);
				/*
			Connection con = polaczDB();
			Statement stmt = con.createStatement();
			
			stmt.executeUpdate(query);
			stmt.close();
			con.close();
			*/
			
	}
	/**
	 * Usuwa powiązanie między wydarzeniem a kontaktem w bazie danych.
	 * 
	 * @param wydarzenieInt identyfikator wydarzenia
	 * @param czynnosc      identyfikator kontaktu
	 * @throws SQLException jeśli wystąpi błąd podczas wykonywania zapytania SQL
	 */
	public void deleteKontaktFromWydarzenie(int wydarzenieInt, int czynnosc) throws SQLException {
			String query = "DELETE FROM relacja_kontakt_wydarzenie WHERE id_kontakt="+czynnosc+" AND id_wydarzenie="+wydarzenieInt+" ;";
				setQuery(query);
				/*
			Connection con = polaczDB();
			Statement stmt = con.createStatement();

			stmt.executeUpdate(query);
			stmt.close();
			con.close();
			
			*/
			
	}
	/**
	 * Wczytuje kody szesnastkowe kolorów z bazy danych i ustawia je dla odpowiednich wydarzeń.
	 * 
	 * @param wydarzenia lista wydarzeń, do których należy wczytać kody szesnastkowe kolorów
	 */
	public void loadHexSql(ArrayList<Wydarzenie> wydarzenia) {
		try {
			Connection con = polaczDB();
			Statement stmt = con.createStatement();
			ResultSet result=stmt.executeQuery("select id,HEX from wydarzenia");
			
			while(result.next()) {
				for(int i=0;i<wydarzenia.size();i++) {
					if(wydarzenia.get(i).getDbIndex()==result.getInt(1)) {
						wydarzenia.get(i).setHexColor(result.getString(2));
					}
				}
				
				

			}
			stmt.close();
			con.close();
		}catch(Exception e) {

			System.err.print(e.getMessage());
		}
	}
	/**Funckja która ustawia wartość HEX koloru do bazy danych */
	public void setHex(String hex,int i) throws SQLException {
		String query = "UPDATE wydarzenia SET HEX = \'"+hex+"\' WHERE id = "+i+";";
		setQuery(query);
	}
	public void loadPowiadomienieSql(ArrayList<Wydarzenie> wydarzenia) {
		try {
			Connection con = polaczDB();
			Statement stmt = con.createStatement();
			ResultSet result=stmt.executeQuery("select id,Powiadomienie from wydarzenia");
			
			while(result.next()) {
				for(int i=0;i<wydarzenia.size();i++) {
					if(wydarzenia.get(i).getDbIndex()==result.getInt(1)) {
					wydarzenia.get(result.getInt(1)).setPowiadomienie(result.getString(2));
					}
				}
			}
			stmt.close();
			con.close();
		}catch(Exception e) {

			System.err.print(e.getMessage());
		}
	}
	/**
	 * Ustawia powiadomienie dla wydarzenia o określonym identyfikatorze.
	 * 
	 * @param powiadomienie treść powiadomienia
	 * @param i identyfikator wydarzenia
	 * @throws SQLException jeśli wystąpi błąd SQL
	 */
	public void setPowiadomienie(String powiadomienie, int i) throws SQLException {
		String query = "UPDATE wydarzenia SET Powiadomienie = \'"+powiadomienie+"\' WHERE id = "+i+";";
		setQuery(query);
	}
	/**
	 * Czyści bazę danych, usuwając wszystkie wpisy z tabeli wydarzenia, kontakty i kategorie.
	 * 
	 * @throws SQLException jeśli wystąpi błąd SQL
	 */
	public void resetSqlDb() throws SQLException {
		truncWydarzenia();
		truncKontakty();
		truncKategorie();
		
	}
}
