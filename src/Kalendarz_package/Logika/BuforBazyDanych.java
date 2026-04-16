package Kalendarz_package.Logika;

import java.io.BufferedWriter;
import java.io.FileNotFoundException; 
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class BuforBazyDanych {
	
	private static final String Plik_zapisu = "./data/Bufor.txt";
	private Path Sciezka = Path.of("./data/Bufor.txt");
	
	public void zapiszDoPliku(String query) {
		try(BufferedWriter bufer = new BufferedWriter(new FileWriter(Plik_zapisu, true))){
			bufer.write(query);
			bufer.newLine();
		}catch(IOException e) {
			System.err.println("Błąd zapisu pliku Bufora" + e.getMessage());
		}
		
	}
	public String czytajBufor() {

		String str = "";
		try {
			str = Files.readString(Sciezka);
			return str;
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException io) {
			//System.err.println("Błąd wczytania danych z Bufora");
			
		}
		return "";
	}
	
	public void wyczyscBufor() {
		try{
			new FileWriter(Plik_zapisu, false).close();
			
			
			//file.delete();
		}catch(Exception e) {
			System.err.println("Błąd usunięcia pliku bufora" + e.getMessage());
		}
	}
	
	public boolean checkBufor(){
		long LiczbaLin = -1;

		try (Stream<String> fileStream = Files.lines(Paths.get(Plik_zapisu))) {
			
		  	LiczbaLin = (int) fileStream.count();
		  	if(LiczbaLin >=9) {
		  		return true;
		  	}else {
		  		return false;
		  	}
		}catch(IOException e) {
			 System.err.println(e.getMessage());
			 return false;
		}
	}
}
