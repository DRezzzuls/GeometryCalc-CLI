package main.models;


/* Абстрактный класс Shape.
 * Объявляет контракт на реализацию методов, являющихся общими для геометрических фигур.
 */

public abstract class Shape {

	// Расчет площади
	public abstract double area(); 
	
	// Расчет периметра
	public abstract double perimeter(); 
}
