package main.models;

import main.utils.Polygonal;

/* Класс Rectangle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Rectangle extends Shape implements Polygonal {
	
	// Сторона a
	private double aSide;
	
	// Сторона b
	private double bSide;	
	
	
	// Присвоить стороне a значение  
	public void setSideA(double aSide) {
		this.aSide = aSide;
	}
	
	// Присвоить стороне b значение 
	public void setSideB(double bSide) {
		this.bSide = bSide;
	}
	
	
	// Расчет площади
	@Override 
	public double area() {
		return this.aSide * this.bSide;
	}
	
	// Расчет периметра
	@Override 
	public double perimeter() {
		return 2 * (this.aSide + this.bSide);
	}
	
	// Расчет диагонали
	public double diagonal() {
		return Math.sqrt(Math.pow(aSide, 2) + Math.pow(bSide, 2));
	}
	
	// Расчет описанной окружности
	public double circumscribeCircle() {
		return Math.PI * this.diagonal();
	}

	// Расчет вписанной окружности (только для квадрата)
	public double inscribeCircle() {
		return this.aSide / 2;
	}
}
