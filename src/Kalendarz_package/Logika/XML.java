package Kalendarz_package.Logika;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;

import Kalendarz_package.Dane.Kategoria;
import Kalendarz_package.Dane.Kontakt;
import Kalendarz_package.Dane.Wydarzenie;
/**
 * Klasa XML zawiera metody do zapisu i odczytu danych z pliku XML dla kalendarza.
 */
public class XML {
    private static final String sciezka = "./data/kalendarzBackup.xml";
    /**
     * Metoda zwraca ścieżkę do pliku XML.
     *
     * @return Ścieżka do pliku XML.
     */
    public static String getSciezka() {
    	return sciezka;
    }
    /**
     * Metoda ZapiszDoXML zapisuje listę kontaktów, wydarzeń i kategorii do pliku XML, przechodzi przez pętle foreach która przechodzi przez każdy element ArrayListy który został przekazany.
     *
     * @param kontakty    Lista kontaktów do zapisania.
     * @param wydarzenia  Lista wydarzeń do zapisania.
     * @param kategorie   Lista kategorii do zapisania.
     */
    public static void ZapiszDoXML(ArrayList<Kontakt> kontakty, ArrayList<Wydarzenie> wydarzenia,ArrayList<Kategoria> kategorie) {
        try {
            XMLOutputFactory outputFactory = XMLOutputFactory.newInstance();
            XMLStreamWriter zapisz = outputFactory.createXMLStreamWriter(new FileOutputStream(sciezka));

            zapisz.writeStartDocument();
            zapisz.writeStartElement("kalendarz");

            // Kontakty
            for (Kontakt kontakt : kontakty) {
                zapisz.writeStartElement("kontakt");
                zapisz.writeAttribute("imie", kontakt.getName());
                zapisz.writeAttribute("nazwisko", kontakt.getLastName());
                zapisz.writeAttribute("numer", String.valueOf(kontakt.getPhone()));
                zapisz.writeAttribute("mail", kontakt.getMail());
                zapisz.writeAttribute("DbIndex", String.valueOf(kontakt.getDbIndex()));

                for(Wydarzenie wydarzenieKontaktu : kontakt.getWydarzenie()) {
                if (wydarzenieKontaktu != null) {
                    zapisz.writeStartElement("wydarzenieInOsoby");
                    zapisz.writeAttribute("nazwa", wydarzenieKontaktu.getName());
                    zapisz.writeAttribute("miejsce", wydarzenieKontaktu.getAddress());
                    zapisz.writeAttribute("data", wydarzenieKontaktu.getDate());
                    zapisz.writeAttribute("godzina", wydarzenieKontaktu.getTime());
                    zapisz.writeAttribute("DbIndex",String.valueOf(wydarzenieKontaktu.getDbIndex()));
                    zapisz.writeAttribute("kategoria", String.valueOf(wydarzenieKontaktu.getKategoriaId()));
                    zapisz.writeEndElement();
                }
            }

                zapisz.writeEndElement();
            }

            // Wydarzenia
            for (Wydarzenie wydarzenie : wydarzenia) {
                zapisz.writeStartElement("wydarzenie");
                zapisz.writeAttribute("nazwa", wydarzenie.getName());
                zapisz.writeAttribute("miejsce", wydarzenie.getAddress());
                zapisz.writeAttribute("data", wydarzenie.getDate());
                zapisz.writeAttribute("godzina", wydarzenie.getTime());
                zapisz.writeAttribute("DbIndex", String.valueOf(wydarzenie.getDbIndex()));
                zapisz.writeAttribute("Hex", wydarzenie.getHexColor());
                zapisz.writeAttribute("powiadomienie", wydarzenie.getPowiadomienie());
                zapisz.writeAttribute("kategoria", String.valueOf(wydarzenie.getKategoriaId()));


                for (Kontakt kontakt : wydarzenie.getKontakty()) {
                    zapisz.writeStartElement("kontakt");
                    zapisz.writeAttribute("imie", kontakt.getName());
                    zapisz.writeAttribute("nazwisko", kontakt.getLastName());
                    zapisz.writeAttribute("numer", String.valueOf(kontakt.getPhone()));
                    zapisz.writeAttribute("mail", kontakt.getMail());
                    zapisz.writeAttribute("DbIndex",String.valueOf(kontakt.getDbIndex()));
                    zapisz.writeEndElement();
                }

                zapisz.writeEndElement();
            }

            
            //Kategorie
            for (Kategoria kategoria : kategorie) {
                zapisz.writeStartElement("kategoria");
                zapisz.writeAttribute("id", String.valueOf(kategoria.getId()));
                zapisz.writeAttribute("name", kategoria.getName());
                zapisz.writeEndElement();
            }
            
            	
            zapisz.writeEndDocument();
            zapisz.close();
            System.err.println("Dane zostały zapisane poprawnie do pliku XML.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Metoda CzytajXML odczytuje dane z pliku XML i wczytuje je do listy kontaktów, wydarzeń i kategorii aplikacji kalendarza.
     * Wykorzystuje strumienie XML do parsowania pliku i tworzy obiekty Kontakt, Wydarzenie i Kategoria na podstawie
     * wczytanych informacji. Następnie dodaje te obiekty do przekazanych list: kontakty, wydarzenia i kategorie.
     *
     * @param kontakty    Lista kontaktów, do której zostaną dodane wczytane dane.
     * @param wydarzenia  Lista wydarzeń, do której zostaną dodane wczytane dane.
     * @param kategorie   Lista kategorii, do której zostaną dodane wczytane dane.
     */
    public static void CzytajXML(ArrayList<Kontakt> kontakty, ArrayList<Wydarzenie> wydarzenia,ArrayList<Kategoria> kategorie) {
        try {
            XMLInputFactory inputFactory = XMLInputFactory.newInstance();
            XMLStreamReader reader = inputFactory.createXMLStreamReader(new FileInputStream(sciezka));

            String elementName = null;
            Kontakt aktualnyKontakt = null;
            Kategoria aktualnaKategoria = null;
            Wydarzenie aktualneWydarzenie = null;
            Wydarzenie aktualneWydarzenieinOsoba = null;
            

            while (reader.hasNext()) {
                int eventType = reader.next();

                switch (eventType) {
                    case XMLStreamConstants.START_ELEMENT:
                        elementName = reader.getLocalName();

                        if ("kontakt".equals(elementName)) {
                            aktualnyKontakt = new Kontakt(
                                    reader.getAttributeValue(null, "imie"),
                                    reader.getAttributeValue(null, "nazwisko"),
                                    Integer.parseInt(reader.getAttributeValue(null, "numer")),
                                    reader.getAttributeValue(null, "mail")
                            );
                            aktualnyKontakt.setDbIndex(Integer.parseInt(reader.getAttributeValue(null, "DbIndex")));
                        }else if("wydarzenieInOsoby".equals(elementName)) {
                        	aktualneWydarzenieinOsoba = new Wydarzenie(
                        			reader.getAttributeValue(null, "data"),
                                    reader.getAttributeValue(null, "miejsce"),
                                    reader.getAttributeValue(null, "godzina"),
                                    reader.getAttributeValue(null, "nazwa")
                        			);
                            aktualneWydarzenieinOsoba.setDbIndex(Integer.parseInt(reader.getAttributeValue(null, "DbIndex")));
                            aktualneWydarzenieinOsoba.setKategoriaId(Integer.parseInt(reader.getAttributeValue(null, "kategoria")));

                        }else if ("wydarzenie".equals(elementName)) {
                            aktualneWydarzenie = new Wydarzenie(
                                    reader.getAttributeValue(null, "data"),
                                    reader.getAttributeValue(null, "miejsce"),
                                    reader.getAttributeValue(null, "godzina"),
                                    reader.getAttributeValue(null, "nazwa")
                            );
                            aktualneWydarzenie.setDbIndex(Integer.parseInt(reader.getAttributeValue(null, "DbIndex")));
                            aktualneWydarzenie.setHexColor(reader.getAttributeValue(null, "Hex"));
                            aktualneWydarzenie.setPowiadomienie(reader.getAttributeValue(null, "powiadomienie"));
                            aktualneWydarzenie.setKategoriaId(Integer.parseInt(reader.getAttributeValue(null, "kategoria")));

                        }else if("kategoria".equals(elementName)) {
                        	aktualnaKategoria = new Kategoria(
                        			Integer.parseInt(reader.getAttributeValue(null, "name")),
                        			reader.getAttributeValue(null,"id")
                        			
                        			);
                        	System.err.println("test");
                        	
                        }
                        break;

                    case XMLStreamConstants.END_ELEMENT:
                        elementName = reader.getLocalName();

                        if ("kontakt".equals(elementName) && aktualnyKontakt != null) {
                            if (aktualneWydarzenie != null) {
                                aktualneWydarzenie.setKontakt(aktualnyKontakt);
                            } else {
                                kontakty.add(aktualnyKontakt);
                            }
                            aktualnyKontakt = null;
                        } else if("wydarzenieInOsoby".equals(elementName)) {
                        	if (aktualneWydarzenieinOsoba != null) {
                        		aktualnyKontakt.setWydarzenie(aktualneWydarzenieinOsoba);
                        	}
                        	aktualneWydarzenieinOsoba =null;
                        }
                        else if ("wydarzenie".equals(elementName) && aktualneWydarzenie != null) {
                            wydarzenia.add(aktualneWydarzenie);
                            aktualneWydarzenie = null;
                        }else if("kategoria".equals(elementName)) {
                        	kategorie.add(aktualnaKategoria);
                        	aktualnaKategoria = null;
                        }
                        break;
                        
                        
                        

                     
                }
            }

            reader.close();
            System.out.println("Dane zostały wczytane poprawnie z pliku XML.");

        } catch (Exception e) {
        	System.err.println("Błąd XML, Tworzenie nowego pliku .xml");
        }
    }
}
