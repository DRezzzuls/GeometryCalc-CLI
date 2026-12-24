package main.models;


/* Класс Rectangle родительский абстрактный класс Shape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Rectangle extends Shape {
	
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
}
