package main.views;

import main.utils.Curvilinear;


/* Класс CircleInfo является CLI-представлением 
 * по расчитанным параметрам окружностей.
 * 
 */

public class CircleInfo implements Curvilinear {

	@Override
	// Форматированный вывод параметров фигуры
	public void info(double radius) {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры окружности: R = %.2f\n" +
			"----------------------------------------\n\n",
			radius
		);
	}

	// Форматированный вывод расчетов площади
	@Override
	public void areaInfo(double radius, double area) {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = PI * r ^ 2 = 3.14 * %.2f ^ 2 = %.2f\n",
			radius, area
		);
	}
	
	// Форматированный вывод расчетов длинны
	@Override
	public void lengthCircleInfo(double radius, double length) {
		System.out.printf(
			"\nДлинна окружности:\n" +
			"С = 2 * PI * r = 2 * 3.14 * %.2f = %.2f\n",
			radius, length
		);
	}
	
	// Форматированный вывод расчетов диаметра
	@Override
	public void diameterInfo(double radius, double diameter) {
		System.out.printf(
			"\nДиаметр:\n" +
			"d = 2 * r = 2 * %.2f = %.2f\n", 
			radius, diameter
		);
	}
}
