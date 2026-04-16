package Kalendarz_package.Dane;

import java.util.ArrayList;


/**
 * Klasa {@code Wydarzenie} reprezentuje wydarzenie w aplikacji kalendarza.
 * 
 * <p>Przechowuje informacje o wydarzeniu, takie jak data, miejsce, czas, nazwa,
 * oraz dodatkowe atrybuty, w tym listę kontaktów przypisanych do wydarzenia,
 * kolor HEX dla personalizacji wyświetlania, powiadomienie i kategorię wydarzenia.
 *
 * <p>Klasa umożliwia zarządzanie wydarzeniem poprzez ustawianie i pobieranie jego atrybutów,
 * dodawanie kontaktów do wydarzenia oraz porównywanie wydarzeń na podstawie ich nazw.
 *
 * @see Kontakt dla szczegółów na temat kontaktów przypisanych do wydarzenia.
 */
public class Wydarzenie implements Comparable<Wydarzenie>{
	private String date;
	private String address;
	private String time;
	private String name;
	private ArrayList<Kontakt> kontakty;
	private String hexString;
	private String powiadomienie;
	private int DbIndex;
	private int kategoria;
	
	
	/**
	 * Konstruktor klasy Wydarzenie, inicjalizujący nowe wydarzenie z podanymi parametrami.
	 *
	 * @param startData Data rozpoczęcia wydarzenia w formacie tekstowym.
	 * @param startMiejsce Miejsce, w którym odbędzie się wydarzenie.
	 * @param startGodzina Godzina rozpoczęcia wydarzenia.
	 * @param startNazwa_Wydarzenia Nazwa wydarzenia.
	 */
	public Wydarzenie(String startData, String startMiejsce, String startGodzina, String startNazwa_Wydarzenia) {
		date = startData;
		address = startMiejsce;
		time = startGodzina;
		name = startNazwa_Wydarzenia;
		
		kontakty = new ArrayList<Kontakt>();
		hexString = "";
		powiadomienie = "";
		kategoria = 0;
	}
	
	/**
	 * Zwraca identyfikator kategorii przypisanej do wydarzenia.
	 *
	 * @return Identyfikator kategorii wydarzenia jako wartość typu {@code int}.
	 */
	public int getKategoriaId() {
		return kategoria;
	}

	/**
	 * Ustawia identyfikator kategorii dla wydarzenia.
	 * 
	 * @param kategoria Identyfikator kategorii, do której należy wydarzenie.
	 */
	public void setKategoriaId(int kategoria) {
		this.kategoria = kategoria;
	}

	/**
	 * Ustawia datę wydarzenia.
	 * 
	 * @param newValue Nowa wartość reprezentująca datę wydarzenia.
	 */
	public void setDate(String newValue) {
		date = newValue;
	}
	
	/**
	 * Ustawia adres miejsca wydarzenia.
	 * 
	 * @param newValue Nowy adres wydarzenia.
	 */
	public void setAddress(String newValue) {
		address = newValue;
	}
	
	/**
	 * Ustawia czas wydarzenia.
	 * 
	 * @param newValue Nowa wartość reprezentująca czas wydarzenia.
	 */
	public void setTime(String newValue) {
		time = newValue;
	}
	
	/**
	 * Ustawia nazwę wydarzenia.
	 * 
	 * @param newValue Nowa nazwa wydarzenia.
	 */
	public void setName(String newValue) {
		name = newValue;
	}
	
	/**
	 * Ustawia indeks bazy danych dla wydarzenia.
	 * 
	 * @param newValue Nowy indeks bazy danych przypisany do wydarzenia.
	 */
	public void setDbIndex(int newValue) {
		DbIndex = newValue;
	}
	
	/**
	 * Ustawia kolor HEX dla wydarzenia.
	 * 
	 * @param newValue Nowy kolor HEX dla wydarzenia.
	 */
	public void setHexColor(String newValue) {
		hexString = newValue;
	}
	
	/**
	 * Ustawia date powiadomienia dla wydarzenia.
	 * 
	 * @param newValue ciąg znaków reprezentujący date powiadomienia dla wydarzenia.
	 */
	public void setPowiadomienie(String newValue) {
		powiadomienie = newValue;
	}

	/**
	 * Sprawdza, czy podany obiekt jest już obecny w liście kontaktów powiązanych z wydarzeniem.
	 *
	 * @param o Obiekt do sprawdzenia w liście kontaktów.
	 * @return {@code true} jeśli obiekt jest już obecny w liście kontaktów, {@code false} jeśli nie.
	 */
	public boolean checkKontakt(Object o) {
		Kontakt kontakt = (Kontakt) o;
		for(int i=0;i<kontakty.size();i++) {
			if(this.kontakty.get(i).equals(kontakt))
				return true;
		}return false;
		
	}
	
	/**
	 * Dodaje kontakt do listy kontaktów powiązanych z wydarzeniem.
	 * 
	 * <p>Metoda pozwala na dynamiczne dodawanie nowych kontaktów do listy osób przypisanych
	 * do wydarzenia.
	 *
	 * @param kontakt Obiekt {@code Kontakt} reprezentujący osobę do dodania do listy kontaktów
	 *                powiązanych z wydarzeniem.
	 */
	public void setKontakt(Kontakt kontakt) {
		this.kontakty.add(kontakt);
	}
	

	/**
	 * Zwraca indeks identyfikujący wydarzenie w bazie danych.
	 * 
	 * @return indeks wydarzenia w bazie danych.
	 */
	public int getDbIndex() {
		return this.DbIndex;
	}
	
	/**
	 * Zwraca datę wydarzenia w formacie tekstowym.
	 * 
	 * @return data wydarzenia jako ciąg znaków.
	 */
	public String getDate() {
		return this.date;
	}
	
	/**
	 * Zwraca adres wydarzenia w formacie tekstowym.
	 * 
	 * @return adres wydarzenia jako ciąg znaków.
	 */
	public String getAddress() {
		return this.address;
	}
	
	/**
	 * Zwraca czas wydarzenia w formacie tekstowym.
	 * 
	 * @return czas wydarzenia jako ciąg znaków.
	 */
	public String getTime() {
		return this.time;
	}
	
	/**
	 * Zwraca nazwe wydarzenia w formacie tekstowym.
	 * 
	 * @return nazwa wydarzenia jako ciąg znaków.
	 */
	public String getName() {
		return this.name;
	}
	/**
	 * Zwraca listę kontaktów powiązanych z wydarzeniem.
	 * 
	 * @return lista kontaktów przypisanych do wydarzenia.
	 */
	public ArrayList<Kontakt> getKontakty(){
		return this.kontakty;
	}
	/**
	 * Zwraca kolor hex dla wydarzenia.
	 * 
	 * @return kolor hex dla wydarzenia jako ciąg znaków.
	 */
	public String getHexColor() {
		return hexString;
	}
	/**
	 * Zwraca date powiadomienia o wydarzeniu.
	 * 
	 * @return ciąg znaków reprezentujący date powiadomienia dla wydarzenia.
	 */
	public String getPowiadomienie() {
		return powiadomienie;
	}
	
	
	/**
	 * Konwertuje listę kontaktów powiązanych z wydarzeniem na ciąg znaków.
	 * 
	 * <p>Jeśli lista kontaktów jest pusta, zwraca informację "brak". W przeciwnym wypadku, tworzy i zwraca
	 * sformatowany ciąg znaków zawierający indeksy i pełne nazwy wszystkich kontaktów (imię i nazwisko)
	 * znajdujących się na liście.
	 *
	 * @return Ciąg znaków reprezentujący listę kontaktów. Jeśli lista jest pusta,
	 *         zwraca ciąg "brak".
	 */
	public String kontaktyToString() {
		if(kontakty.isEmpty()) {
			return "brak";
		}else {
			String wynik ="";
			for(int i=0;i<kontakty.size();i++) {
			wynik +="\n("+(i)+"). "+kontakty.get(i).getName()+" "+kontakty.get(i).getLastName();
			}
			return wynik;
		}
	}
	
	/**
	 * Zwraca liczbę kontaktów powiązanych z wydarzeniem.
	 *
	 * @return Liczba kontaktów przypisanych do wydarzenia.
	 */
	public int getKontaktySize() {
		return kontakty.size();
	}
	
	/**
	 * Usuwa kontakt z listy kontaktów powiązanych z wydarzeniem na podstawie podanego indeksu.
	 *
	 * @param i Indeks kontaktu do usunięcia z listy. Indeksacja zaczyna się od 0.
	 */
	public void usunKontakt(int i) {
		kontakty.remove(i);
	}

	/**
	 * Zwraca informacje o wydarzeniu jako ciąg znaków.
	 * @return Ciąg znaków zawierający nazwę, miejsce, datę, czas i kategorię wydarzenia.
	 */
	@Override public String toString() {
		return "nazwa: "+name+": "+"Miejsce: "+address+" Kiedy-"+date+" "+time+"Kategoria: "+getKategoriaId();
	}
	
	/**
	 * Zwraca informacje o wydarzeniu oraz listę przypisanych osób jako ciąg znaków.
	 * @return Ciąg znaków zawierający nazwę, miejsce, datę, czas wydarzenia i listę osób.
	 */
	public String toStringList() {
		return "nazwa: "+name+": "+"Miejsce: "+address+" Kiedy-"+date+" "+time+" \nOsoby przypisane do wydarzenia:"+kontaktyToString();
	}


	/**
	 * Porównuje bieżące wydarzenie z innym na podstawie nazwy.
	 * @param wydarzenie Inne wydarzenie do porównania.
	 * @return Wynik porównania nazw wydarzeń.
	 */
	@Override public int compareTo(Wydarzenie wydarzenie) {
		return this.getName().compareTo(wydarzenie.getName());
	}
}
