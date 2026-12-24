package main.models;

import main.utils.Curvilinear;

/* Класс Circle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Circle extends Shape{
	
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
}
