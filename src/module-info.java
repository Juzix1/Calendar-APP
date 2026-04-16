/**
 * 
 */
/**
 * 
 */
module Kalendarz {
	requires java.desktop;
	requires java.xml;
	requires java.sql;
	requires javafx.graphics;
	requires javafx.fxml;
	requires javafx.controls;
	requires javafx.base;
	
	exports Kalendarz_package.Interfejs to javafx.graphics, javafx.fxml;
	
	opens Kalendarz_package.Interfejs to javafx.fxml;
	opens Kalendarz_package.Dane to javafx.base;
}