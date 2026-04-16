package Kalendarz_package.Dane;

public class Kategoria {
	private int id;
	private String name;
	private int dbIndex;
	
	public Kategoria(int startId, String startName) {
		id = startId;
		name = startName;
	}

	public int getId() {
		return id;
	}
	public void setDbIndex(int index) {
		this.dbIndex = index;
	}

	public int getDbIndex() {
		return dbIndex;
	}
	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String toString() {
		return name;
	}
	public String toStringPrint() {
		return id+". "+name;
	}
}
