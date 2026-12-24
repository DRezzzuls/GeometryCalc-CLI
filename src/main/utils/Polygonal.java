package main.utils;


/* Интерфейс Polygonal.
 * Объявляет контракты на реализацию методов пользовательского CLI-интерфейса для многоугольников.
 */

public interface Polygonal {
	
	// Форматированный вывод параметров фигуры
	public void info();
	
	// Форматированный вывод расчетов площади
	public void areaInfo();

	// Форматированный вывод расчетов периметра	
	public void perimeterInfo();
	
	// Форматированный вывод расчетов диагонали
	public void diagonalInfo();
	
	// Форматированный вывод расчетов описанной окружности
	public void circumscribeCircleInfo();
	
	// Форматированный вывод расчетов вписанной окружности
	public void inscribeCircleInfo();
}
