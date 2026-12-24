package main.utils;


/* Интерфейс Polygonal.
 * Объявляет контракты на реализацию методов пользовательского CLI-интерфейса для многоугольников.
 */

public interface Polygonal {
	
	// Форматированный вывод параметров фигуры
	public void info(double aSide, double bSide);
	
	// Форматированный вывод расчетов площади
	public void areaInfo(double aSide, double bSide, double area);

	// Форматированный вывод расчетов периметра	
	public void perimeterInfo(double aSide, double bSide, double perimeter);
	
	
	// Форматированный вывод параметров фигуры
	public void info(double aSide, double bSide, double cSide);
	
	// Форматированный вывод расчетов площади
	public void areaInfo(double aSide, double bSide, double cSide, double seim, double area);

	// Форматированный вывод расчетов периметра	
	public void perimeterInfo(double aSide, double bSide, double cSide, double perimeter);
}
