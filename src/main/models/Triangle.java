package main.models;


/* Класс Triangle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, участвующих в расчетах, результат расчетов.
 */

public class Triangle extends Shape{
	
	// Сторона a
	private double aSide;
	
	// Сторона b
	private double bSide;	
	
	// Сторона c
	private double cSide;	
	
	
	// Расчет площади
	@Override 
	public double area() {
		double p = this.seimPerimeter();
		return Math.sqrt(p * (p - this.aSide) * (p - this.bSide) * (p - this.cSide));
	}
	
	// Расчет периметра
	@Override 
	public double perimeter() {
		return this.aSide + this.bSide + this.cSide;
	}
	
	// Расчет полупериметра
	public double seimPerimeter() {
		return this.perimeter() / 2;
	}
}
