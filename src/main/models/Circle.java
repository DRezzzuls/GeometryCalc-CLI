package main.models;

import main.utils.Curvilinear;

/* Класс Circle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Circle extends Shape implements Curvilinear {
	
	// Радиус окружности
	private double radius;
	
	
	// Присвоить радиус окружности  
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	// Получить радиус окружности
	public double getRadius() {
		return this.radius;
	}
	
	
	// Проверка на значения > 0;
	protected void validAboveZero(double radius) {
		if (radius < 0) { 
			throw new IllegalArgumentException("Радиус не может быть отрицательным!"); 
		}
	}
	
	
	// Расчет площади окружности
	@Override
	public double area() {
		return Math.PI * Math.pow(this.radius, 2);
	}
	
	// Расчет периметра окружности
	@Override
	public double perimeter() {
		return 0;
	}
	
	// Расчет длинны окружности
	public double lengthCircle() {
		return 2 * Math.PI * this.radius;
	}
	
	// Расчитать диаметр окружности
	public double diamerer() {
		 return 2 * radius;
	}

	
	@Override
	// Форматированный вывод параметров фигуры
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры окружности: R = %.2f\n" +
			"----------------------------------------\n\n", 
			this.getRadius()
		);
	}

	// Форматированный вывод расчетов площади
	@Override
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = PI * r ^ 2 = 3.14 * %.2f ^ 2 = %.2f\n", 
			this.getRadius(), this.area()
		);
	}
	
	// Форматированный вывод расчетов длинны
	@Override
	public void lengthCircleInfo() {
		System.out.printf(
			"\nДлинна окружности:\n" +
			"С = 2 * PI * r = 2 * 3.14 * %.2f = %.2f\n", 
			this.getRadius(), this.lengthCircle()
		);
	}
	
	// Форматированный вывод расчетов диаметра
	@Override
	public void diameterInfo() {
		System.out.printf(
			"\nДиаметр:\n" +
			"d = 2 * r = 2 * %.2f = %.2f\n", 
			this.getRadius(), this.diamerer()
		);
	}
}
