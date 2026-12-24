package main.models;

import main.utils.Polygonal;

/* Класс Triangle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, участвующих в расчетах, результат расчетов.
 */

public class Triangle extends Shape implements Polygonal {
	
	// Сторона a
	private double aSide;
	
	// Сторона b
	private double bSide;	
	
	// Сторона c
	private double cSide;	
	
	
	// Присвоить стороне a значение  
	public void setSideA(double aSide) {
		this.aSide = aSide;
	}
	
	// Присвоить стороне b значение 
	public void setSideB(double bSide) {
		this.bSide = bSide;
	}
	
	// Присвоить стороне c значение 
	public void setSideC(double cSide) {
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
	
	
	// Проверка валидности треугольника
	protected void validTriangle(double aSide, double bSide, double cSide) {
		if ((aSide + bSide < cSide) || (aSide + cSide < bSide) || (bSide + cSide < aSide)) {
			throw new IllegalArgumentException("Заданный треугольник не может существовать!");
		}
	}
	
	// Проверка на значения > 0;
	protected void validAboveZero(double aSide, double bSide, double cSide) {
		if (aSide < 0 || bSide < 0 || cSide < 0) {
			throw new IllegalArgumentException("Стороны треугольника не могут быть отрицательными!");
		}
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

	// Форматированный вывод параметров фигуры
	@Override
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры треугольника: a = %.2f, b = %.2f, с = %.2f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), 
			this.getSideB(), 
			this.getSideC()
		);
	}
	
	// Форматированный вывод расчетов периметра	
	@Override
	public void perimeterInfo() {
		System.out.printf(
			"\nПериметр:\n" +
			"P = a + b + c = %.2f + %.2f + %.2f = %.2f\n", 
			this.getSideA(), 
			this.getSideB(), 
			this.getSideC(), 
			this.perimeter()
		);
	}
	
	// Форматированный вывод расчетов площади
	@Override
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = sqrt(p * (p - a) * (p - b) * (p - c)) = sqrt(%.2f * (%.2f - %.2f) * (%.2f - %.2f) * (%.2f - %.2f)) = %.2f\n", 
			this.seimPerimeter(),
			this.seimPerimeter(),
			this.getSideA(), 
			this.seimPerimeter(),
			this.getSideB(),
			this.seimPerimeter(),
			this.getSideC(), 
			this.area()
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	@Override
	public void circumscribeCircleInfo() {
		System.out.printf(
			"\nОписаная окружность:\n" + 
			"C = 2 * PI * R = 2 * 3.14 * %.2f = %.2f\n",
			this.radiusCircumscribeCircle(),
			this.lengthCircumscribeCircle()
		);
	}

	@Override
	public void diagonalInfo() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void inscribeCircleInfo() {
		// TODO Auto-generated method stub
		
	}
}
