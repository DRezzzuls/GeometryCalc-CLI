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
