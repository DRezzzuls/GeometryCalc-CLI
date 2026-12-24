package main.utils;


/* Интерфейс Curvilinear.
 * Объявляет контракты на реализацию методов пользовательского CLI-интерфейса для окружностей.
 */

public interface Curvilinear {

	// Форматированный вывод параметров фигуры
	public void info();

	// Форматированный вывод расчетов площади
	public void areaInfo();
	
	// Форматированный вывод расчетов длинны
	public void lengthCircleInfo();
	
	// Форматированный вывод расчетов диаметра
	public void diameterInfo();
}
