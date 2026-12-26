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
	
	
	// Проверка равенства сторон (нужно для квадрата)
	public void validQuadrate(double aSide, double bSide) {
		if (aSide != bSide) {
			throw new IllegalArgumentException("Стороны прямоугольника не равны!\n");
		}
	}
	
	// Валидация отризательных параметров
	protected void validAboveZero(double side) {
		if (side <= 0) {
			throw new IllegalArgumentException("Стороны прямоугольника не могут быть отрицательными!");
		}
	}
	
	// Валидация отризательных параметров
	protected void validAboveZero(double aSide, double bSide) {
		if (aSide <= 0 || bSide <= 0) {
			throw new IllegalArgumentException("Стороны прямоугольника не могут быть отрицательными!");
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
	
	// Присвоить сторонам прямоугольника значения
	public void setSides(double aSide, double bSide) {
		validAboveZero(aSide, bSide);
		this.aSide = aSide;
		this.bSide = bSide;
	}
	
	// Присвоить сторонам квадрата значение 
	public void setSideQuadrate(double side) {
		validAboveZero(side);
		this.aSide = side;
		this.bSide = side;
	}
	
	
	// Получить сторону a
	public double getSideA() {
		return this.aSide;
	}
	
	// Получить сторону b
	public double getSideB() {
		return this.bSide;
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
		validQuadrate(aSide, bSide);
		return this.aSide / 2;
	}
}
