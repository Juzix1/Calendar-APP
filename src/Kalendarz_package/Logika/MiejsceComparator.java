package Kalendarz_package.Logika;

import java.util.Comparator;

import Kalendarz_package.Dane.Wydarzenie;

public class MiejsceComparator implements Comparator<Wydarzenie>{
	
	public int compare(Wydarzenie object1,Wydarzenie object2) {
		int result = object1.getAddress().compareTo(object2.getAddress());
		return result;
	}
}
