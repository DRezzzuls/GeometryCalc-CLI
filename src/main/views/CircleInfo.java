package main.views;


/* Класс CircleInfo является CLI-представлением 
 * по расчитанным параметрам окружностей.
 */

public class CircleInfo implements View {
	
	// Вывод меню доступных расчетов по окружности
	@Override
	public void menu() {
		System.out.print(
			"\n" +
			"Выберите действие:\n" +
			"1) Длинна окружности\n" +
			"2) Площадь\n" +
			"3) Диаметр\n" +
			"4) Ввести новые параметры\n" +
			"5) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
	}
	
	// Приглашение ввода
	public void inputRadiusMessage() {
		System.out.print("Введите радиус окружности: ");
	}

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
	public void areaInfo(double radius, double area) {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = PI * r ^ 2 = 3.14 * %.2f ^ 2 = %.2f\n",
			radius, area
		);
	}
	
	// Форматированный вывод расчетов длинны
	public void perimeterInfo(double radius, double length) {
		System.out.printf(
			"\nДлинна окружности:\n" +
			"С = 2 * PI * r = 2 * 3.14 * %.2f = %.2f\n",
			radius, length
		);
	}
	
	// Форматированный вывод расчетов диаметра
	public void diameterInfo(double radius, double diameter) {
		System.out.printf(
			"\nДиаметр:\n" +
			"d = 2 * r = 2 * %.2f = %.2f\n", 
			radius, diameter
		);
	}
}
