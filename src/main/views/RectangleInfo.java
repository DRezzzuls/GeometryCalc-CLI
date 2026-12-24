package main.views;

import main.utils.Polygonal;

public class RectangleInfo implements Polygonal{
	
	// Форматированный вывод параметров фигуры
	@Override
	public void info(double aSide, double bSide) {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры прямоугольника: a = %.2f, b = %.2f\n" +
			"----------------------------------------\n\n", 
			aSide, bSide
		);
	}
	
	// Форматированный вывод расчетов площади
	@Override
	public void areaInfo(double aSide, double bSide, double area) {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = a * b = %.2f * %.2f = %.2f\n", 
			aSide, bSide, area
		);
	}

	// Форматированный вывод расчетов периметра	
	@Override
	public void perimeterInfo(double aSide, double bSide, double perimeter) {
		System.out.printf(
			"\nПериметр:\n" +
			"P = 2(a + b) = 2(%.2f + %.2f) = %.2f\n", 
			aSide, bSide, perimeter
		);
	}
	
	// Форматированный вывод расчетов диагонали
	@Override
	public void diagonalInfo(double aSide, double bSide, double diagonal) {
		System.out.printf(
			"\nДиагональ:\n" +
			"d = sqrt(a^2 + b^2) = sqrt(%.2f^2 + %.2f^2) = %.2f\n", 
			aSide, bSide, diagonal
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	@Override
	public void circumscribeCircleInfo(double diagonal, double circumscribeCircle) {
		System.out.printf(
			"\nОписанная окружность:\n" + 
			"C = PI * d = PI * %.2f = %.2f\n",
			diagonal, circumscribeCircle
		);
	}
	
	// Форматированный вывод расчетов вписанной окружности
	@Override
	public void inscribeCircleInfo(double aSide, double inscribeCircle) {	
		System.out.printf(
			"\nВписанная окружность:\n" +
			"R = a / 2 = a / %.2f = %.2f\n",
			aSide, inscribeCircle
		);
	}
}
