package main.views;


/* Класс RectangleInfo является CLI-представлением 
 * по расчитанным параметрам прямоугольника.
 */

public class RectangleInfo implements View {
	
	// Вывод меню доступных расчетов по прямоугольнику (квадрату)
	@Override
	public void menu() {
		System.out.print(
			"\n" +
			"Выберите действие:\n" +
			"1) Периметр\n" +
			"2) Площадь\n" +
			"3) Диагональ\n" +
			"4) Длина описанной окружности\n" +
			"5) Радиус вписанной окружности (только квадрат)\n" +
			"6) Ввести новые параметры\n" +
			"7) Выход\n" +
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
	
	// Приглашение ввода стороны квадрата
	public void inputSideQuadrateMessage() {
		System.out.print("Введите длину стороны квадрата: ");
	}
	
	// Форматированный вывод параметров фигуры
	public void info(double aSide, double bSide) {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры прямоугольника: a = %.2f, b = %.2f\n" +
			"----------------------------------------\n\n", 
			aSide, bSide
		);
	}
	
	// Форматированный вывод расчетов площади
	public void areaInfo(double aSide, double bSide, double area) {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = a * b = %.2f * %.2f = %.2f\n", 
			aSide, bSide, area
		);
	}

	// Форматированный вывод расчетов периметра
	public void perimeterInfo(double aSide, double bSide, double perimeter) {
		System.out.printf(
			"\nПериметр:\n" +
			"P = 2(a + b) = 2(%.2f + %.2f) = %.2f\n", 
			aSide, bSide, perimeter
		);
	}
	
	// Форматированный вывод расчетов диагонали
	public void diagonalInfo(double aSide, double bSide, double diagonal) {
		System.out.printf(
			"\nДиагональ:\n" +
			"d = sqrt(a^2 + b^2) = sqrt(%.2f^2 + %.2f^2) = %.2f\n", 
			aSide, bSide, diagonal
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	public void circumscribeCircleInfo(double diagonal, double circumscribeCircle) {
		System.out.printf(
			"\nОписанная окружность:\n" + 
			"C = PI * d = PI * %.2f = %.2f\n",
			diagonal, circumscribeCircle
		);
	}
	
	// Форматированный вывод расчетов вписанной окружности
	public void inscribeCircleInfo(double aSide, double inscribeCircle) {	
		System.out.printf(
			"\nВписанная окружность:\n" +
			"R = a / 2 = a / %.2f = %.2f\n",
			aSide, inscribeCircle
		);
	}
}
