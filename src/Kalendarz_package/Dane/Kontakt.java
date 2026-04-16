package Kalendarz_package.Dane;


import java.util.ArrayList;
import java.util.Objects;

public class Kontakt implements Comparable<Kontakt>{

	//deklaracja zmiennych
	private String Name;
	private String lastName;
	private int phone;
	private String mail;
	private ArrayList<Wydarzenie> wydarzenia;
	private int Db_index;
	
	//konstruktor
	public Kontakt(String startName, String startLastName, int startPhone, String startMail) {
		Name = startName;
		lastName = startLastName;
		phone = startPhone;
		mail = startMail;
		wydarzenia = new ArrayList<Wydarzenie>();
	}
	
	
	
	@Override
	public int hashCode() {
		return Objects.hash(lastName, mail, Name, phone);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Kontakt other = (Kontakt) obj;
		return Objects.equals(lastName, other.lastName) && Objects.equals(mail, other.mail)
				&& Objects.equals(Name, other.Name) && phone == other.phone;
	}

	//Settery
	public void setDbIndex(int newValue) {
		Db_index = newValue;
	}
	
	public void setName(String newValue) {
		Name = newValue;
	}
	public void setLastName(String newValue) {
		lastName = newValue;
	}
	public void setPhone(int newValue) {
		phone = newValue;
	}
	public void setMail(String newValue) {
		mail = newValue;
	}
	public void setWydarzenie(Wydarzenie newValue) {
		wydarzenia.add(newValue);
	}

	
	//Gettery
	public int getDbIndex() {
		return this.Db_index;
	}
	
	public String getName() {
		return this.Name;
	}
	public String getLastName() {
		return this.lastName;
	}
	public int getPhone() {
		return this.phone;
	}
	public String getMail() {
		return this.mail;
	}
	public ArrayList<Wydarzenie> getWydarzenie() {
		return this.wydarzenia;
	}
	public Wydarzenie getExactWydarzenie(int i){
		return wydarzenia.get(i);
	}
	public void usunWydarzenie(int i) {
		wydarzenia.remove(i);
	}
	
	@Override public String toString() {
		if (wydarzenia.isEmpty()) {
			return Name+" "+lastName+" telefon:"+phone+" mail:"+mail+" Wydarzenia: [brak]\n----------------------------------";
		}else {
			String result = Name+" "+lastName+" telefon:"+phone+" mail:"+mail+" Wydarzenia:\n";
			for(Wydarzenie item : wydarzenia) {
				//result+="----------------------------------\n";
				result+=item.toString()+"]\n";
			}result+="----------------------------------";
			return result;
		}
	}
	
	
	@Override public int compareTo(Kontakt kontakt) {
		return this.getName().compareTo(kontakt.getName());
	}
	}

