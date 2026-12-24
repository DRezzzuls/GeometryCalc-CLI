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
	
	
	// Проверка равенства сторон (нужно для квадрата)
	protected void validQuadrate(double aSide, double bSide) {
		if (aSide != bSide) {
			throw new IllegalArgumentException("Стороны прямоугольника не равны!\n");
		}
	}
	
	// Валидация отризательных параметров
	protected void validAboveZero(double aSide, double bSide) {
		if (aSide < 0 || bSide < 0) {
			throw new IllegalArgumentException("Стороны прямоугольника не могут быть отрицательными!");
		}
	}
	
	
	// Присвоить стороне a значение  
	public void setSideA(double aSide) {
		this.aSide = aSide;
	}
	
	// Присвоить стороне b значение 
	public void setSideB(double bSide) {
		this.bSide = bSide;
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
		return this.aSide / 2;
	}
	

	// Форматированный вывод параметров фигуры
	@Override
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры прямоугольника: a = %.2f, b = %.2f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), this.getSideB()
		);
	}
	
	// Форматированный вывод расчетов площади
	@Override
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = a * b = %.2f * %.2f = %.2f\n", 
			this.getSideA(), this.getSideB(), this.area()
		);
	}

	// Форматированный вывод расчетов периметра	
	@Override
	public void perimeterInfo() {
		System.out.printf(
			"\nПериметр:\n" +
			"P = 2(a + b) = 2(%.2f + %.2f) = %.2f\n", 
			this.getSideA(), this.getSideB(), this.perimeter()
		);
	}
	
	// Форматированный вывод расчетов диагонали
	@Override
	public void diagonalInfo() {
		System.out.printf(
			"\nДиагональ:\n" +
			"d = sqrt(a^2 + b^2) = sqrt(%.2f^2 + %.2f^2) = %.2f\n", 
			this.getSideA(), this.getSideB(), this.diagonal()
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	@Override
	public void circumscribeCircleInfo() {
		System.out.printf(
			"\nОписанная окружность:\n" + 
			"C = PI * d = PI * %.2f = %.2f\n",
			this.diagonal(), this.circumscribeCircle()
		);
	}
	
	// Форматированный вывод расчетов вписанной окружности
	@Override
	public void inscribeCircleInfo() {
		this.validQuadrate(getSideB(), getSideA());	
		System.out.printf(
			"\nВписанная окружность:\n" +
			"R = a / 2 = a / %.2f = %.2f\n",
			this.getSideA(), this.inscribeCircle()
		);
	}
}
