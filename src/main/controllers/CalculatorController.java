package main.controllers;

import main.utils.InputProvider;
import main.enums.StateEnum;
import main.handlers.RetryManager;
import main.models.*;
import main.views.*;


/* Класс CalculatorController контроллер вычислений для геометрических фигур.
 * 1) Принимает объект потока записи, и объект менеджера ошибочного ввода.
 * 2) Каждый метод принимает модель геометрической фигуры и её представление.
 * 		2.1 Конструкция switch-case-default является диспетчером, выводящим в консоль форматированный результат, в зависимости от выбора пользователя.
 * 		2.2 Обрабатывает ошибочный ввод по заданным, в RetryManager, правилам.
 * 		2.3 Сбрасывает счетчик ошибок после некорректного ввода.
 * 		2.4 Прерывает главный цикл до нажатия "Enter".
 * 		2.7 Возвращает определенное состояние в ходе выполнения.
 */

public class CalculatorController {
	
	private final InputProvider input;
	private final RetryManager retryManager;	
	
	public CalculatorController(InputProvider input, RetryManager retryManager) {
		this.input = input;
		this.retryManager = retryManager;
	}
	
	// Метод вывода расчетов прямоугольника
	public StateEnum calculateRectangle(Rectangle rectangle, RectangleInfo rectangleInfo) {
		try {
			rectangleInfo.menu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { rectangleInfo.perimeterInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.perimeter()); break; }
				case 2: { rectangleInfo.areaInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.area()); break; }
				case 3: { rectangleInfo.diagonalInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.diagonal()); break; }
				case 4: { rectangleInfo.circumscribeCircleInfo(rectangle.diagonal(), rectangle.circumscribeCircle()); break; }
				case 5: { rectangleInfo.inscribeCircleInfo(rectangle.getSideA(), rectangle.inscribeCircle()); break; }
				case 6: { return StateEnum.RECTANGLE_PAGE; }
				case 7: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return retryManager.handle("Пункт " + choice + " в меню отсутствует", StateEnum.RECTANGLE_CALC); }
			}
			
			retryManager.reset();
			input.hasInputAccept();
			return StateEnum.RECTANGLE_CALC;
			
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.RECTANGLE_CALC);
		}
	}
	
	// Метод вывода расчетов треугольника
	public StateEnum calculateTriangle(Triangle triangle, TriangleInfo triangleInfo) {
		try {
			triangleInfo.menu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { triangleInfo.perimeterInfo(triangle.getSideA(), triangle.getSideB(), triangle.getSideC(), triangle.perimeter()); break; }
				case 2: { triangleInfo.areaInfo(triangle.getSideA(), triangle.getSideB(), triangle.getSideC(), triangle.seimPerimeter(), triangle.area()); break; }
				case 3: { triangleInfo.circumscribeCircleInfo(triangle.radiusCircumscribeCircle(), triangle.lengthCircumscribeCircle()); break; }
				case 4: { return StateEnum.TRIANGLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return retryManager.handle("Пункт " + choice + " в меню отсутствует", StateEnum.TRIANGLE_CALC); }
			}
			
			retryManager.reset();
			input.hasInputAccept();
			return StateEnum.TRIANGLE_CALC;
			
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.TRIANGLE_CALC);
		}
	}
	
	// Метод вывода расчетов окружности
	public StateEnum calculateCircle(Circle circle, CircleInfo circleInfo) {
		try {
			circleInfo.menu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { circleInfo.perimeterInfo(circle.getRadius(), circle.perimeter()); break; }
				case 2: { circleInfo.areaInfo(circle.getRadius(), circle.area()); break; }
				case 3: { circleInfo.diameterInfo(circle.getRadius(), circle.diamerer()); break; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return retryManager.handle("Пункт " + choice + " в меню отсутствует", StateEnum.CIRCLE_CALC); }
			}
			
			retryManager.reset();
			input.hasInputAccept();
			return StateEnum.CIRCLE_CALC;
			
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.CIRCLE_CALC);
		}
	}
}
