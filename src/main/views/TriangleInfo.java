package main.views;


/* Класс TriangleInfo является CLI-представлением 
 * по расчитанным параметрам треугольника.
 */

public class TriangleInfo implements View {
	
	// Вывод меню доступных расчетов по треугольнику
	@Override
	public void menu() {
		System.out.print(
			"\n" +
			"Выберите действие:\n" +
			"1) Периметр\n" +
			"2) Площадь\n" +
			"3) Длина описанной окружности\n" +
			"4) Ввести новые параметры\n" +
			"5) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
	}
	
	// Приглашение ввода A
	public void inputSideAMessage() {
		System.out.print("Введите длину стороны прямоугольника a: ");
	}
	
	// Приглашение ввода B
	public void inputSideBMessage() {
		System.out.print("Введите длину стороны прямоугольника b: ");
	}
	
	// Приглашение ввода C
	public void inputSideCMessage() {
		System.out.print("Введите длину стороны прямоугольника c: ");
	}
	
	// Форматированный вывод параметров фигуры
	public void info(double aSide, double bSide, double cSide) {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры треугольника: a = %.2f, b = %.2f, с = %.2f\n" +
			"----------------------------------------\n\n", 
			aSide, bSide, cSide
		);
	}
	
	// Форматированный вывод расчетов периметра	
	public void perimeterInfo(double aSide, double bSide, double cSide, double perimeter) {
		System.out.printf(
			"\nПериметр:\n" +
			"P = a + b + c = %.2f + %.2f + %.2f = %.2f\n", 
			aSide, bSide, cSide, perimeter
		);
	}
	
	// Форматированный вывод расчетов площади
	public void areaInfo(double aSide, double bSide, double cSide, double seim, double area) {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = sqrt(p * (p - a) * (p - b) * (p - c)) = sqrt(%.2f * (%.2f - %.2f) * (%.2f - %.2f) * (%.2f - %.2f)) = %.2f\n", 
			seim, seim, aSide, seim, bSide, seim, cSide, area
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	public void circumscribeCircleInfo(double radiusCircumscribe, double lengthCircumscribe) {
		System.out.printf(
			"\nОписаная окружность:\n" + 
			"C = 2 * PI * R = 2 * 3.14 * %.2f = %.2f\n",
			radiusCircumscribe, lengthCircumscribe
		);
	}
}
