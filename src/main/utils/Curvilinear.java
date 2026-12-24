package main.utils;


/* Интерфейс Curvilinear.
 * Объявляет контракты на реализацию методов пользовательского CLI-интерфейса для окружностей.
 */

public interface Curvilinear {

	// Форматированный вывод параметров фигуры
	public void info(double radius);

	// Форматированный вывод расчетов площади
	public void areaInfo(double radius, double area);
	
	// Форматированный вывод расчетов длинны
	public void lengthCircleInfo(double radius, double length);
	
	// Форматированный вывод расчетов диаметра
	public void diameterInfo(double radius, double diameter);
}
