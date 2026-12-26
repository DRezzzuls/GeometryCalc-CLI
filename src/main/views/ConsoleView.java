package main.views;

public interface ConsoleView {

	// Форматированный вывод параметров фигуры
	public void info(double aSide, double bSide);
	
	// Форматированный вывод расчетов площади
	public void areaInfo(double aSide, double bSide, double area);
	
	// Форматированный вывод расчетов периметра
	public void perimeterInfo(double aSide, double bSide, double perimeter);
}
