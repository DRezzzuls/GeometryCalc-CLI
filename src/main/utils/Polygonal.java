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
	
	// Форматированный вывод расчетов диагонали
	public void diagonalInfo(double aSide, double bSide, double diagonal);
	
	// Форматированный вывод расчетов описанной окружности
	public void circumscribeCircleInfo(double diagonal, double circumscribeCircle);
	
	// Форматированный вывод расчетов вписанной окружности
	public void inscribeCircleInfo(double aSide, double inscribeCircle);
}
