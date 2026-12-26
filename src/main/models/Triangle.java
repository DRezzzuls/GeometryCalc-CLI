package main.models;

import com.sun.tools.javac.comp.ThisEscapeAnalyzer;

/* Класс Triangle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, участвующих в расчетах, результат расчетов.
 */

public class Triangle extends Shape {
	
	// Сторона a
	private double aSide;
	
	// Сторона b
	private double bSide;	
	
	// Сторона c
	private double cSide;	
	
	
	// Проверка валидности треугольника
	public void validTriangle() {
		if ((this.aSide + this.bSide < this.cSide) || (this.aSide + this.cSide < this.bSide) || (this.bSide + this.cSide < this.aSide)) {
			throw new IllegalArgumentException("Заданный треугольник не может существовать!");
		}
	}
	
	// Проверка на значения > 0;
	protected void validAboveZero(double side) {
		if (side <= 0) {
			throw new IllegalArgumentException("Стороны треугольника не могут быть отрицательными!");
		}
	}
	
	// Проверка на значения > 0;
	protected void validAboveZero(double aSide, double bSide, double cSide) {
		if (aSide <= 0 || bSide <= 0 || cSide <= 0) {
			throw new IllegalArgumentException("Стороны треугольника не могут быть отрицательными!");
		}
	}
		
	// Присвоить стороне a значение  
	public void setSideA(double aSide) {
		validAboveZero(aSide);
		this.aSide = aSide;
	}
	
	// Присвоить стороне b значение 
	public void setSideB(double bSide) {
		validAboveZero(bSide);
		this.bSide = bSide;
	}
	
	// Присвоить стороне c значение 
	public void setSideC(double cSide) {
		validAboveZero(cSide);
		this.cSide = cSide;
	}
	
	public void setSides(double aSide, double bSide, double cSide) {
		validAboveZero(aSide, bSide, cSide);
		validTriangle();
		this.aSide = aSide;
		this.bSide = bSide;
		this.cSide = cSide;
	}
	
	
	// Получить сторону a
	public double getSideA() {
		return this.aSide;
	}
	
	// Получить сторону b
	public double getSideB() {
		return this.bSide;
	}
	
	// Получить сторону b
	public double getSideC() {
		return this.cSide;
	}
	
		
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
	
	// Расчет радиуса описанной окружности
	public double radiusCircumscribeCircle() {
		return (this.aSide * this.bSide * this.cSide) / (4 * this.area());
	}
	
	// Расчет длинны описанной окружности
	public double lengthCircumscribeCircle() {
		return 2 * Math.PI * this.radiusCircumscribeCircle(); 
	}
}
