package Kalendarz_package.Logika;

import java.util.Comparator;

import Kalendarz_package.Dane.Kontakt;
/**
 * NazwiskoComparator jest klasą implementującą interfejs Comparator.
 * Porównuje obiekty typu Kontakt na podstawie ich nazwisk.
 */
public class NazwiskoComparator implements Comparator<Kontakt> {
	/**
     * Metoda compare porównuje dwa obiekty typu Kontakt na podstawie ich nazwisk.
     *
     * @param object1 obiekt Kontakt do porównania
     * @param object2 obiekt Kontakt do porównania
     * @return wartość int, która określa, czy nazwisko kontaktu 1 jest mniejsze, równe lub większe niż nazwisko drugiego obiektu.
     */
	public int compare(Kontakt object1,Kontakt object2) {
		int result = object1.getLastName().compareTo(object2.getLastName());
		return result;
	}
}

