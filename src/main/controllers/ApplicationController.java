package main.controllers;


import main.utils.InputProvider;
import main.enums.StateEnum;
import main.views.AppMenu;
import main.views.CircleInfo;
import main.views.RectangleInfo;
import main.views.TriangleInfo;
import main.models.Circle;
import main.models.Rectangle;
import main.models.Triangle;
import main.handlers.RetryManager;


/* Класс ApplicationController контроллер, задающий данные для вычисления свойств геометрических фигур.
 * 1) Принимает объект потока записи, и объект менеджера ошибочного ввода.
 * 2) Метод mainMenu реализует переход по отдельным меню геометрических фигур, переключая состояние приложения.
 * 3) Остальные методы принимают свою модель геометрической фигуры и её представление:
 * 		3.1 Организуют ввод и присваивание величин геометрических фигур.
 * 		3.2 Обрабатывают ошибочный ввод по заданным, в RetryManager, правилам.
 * 		3.3 Сбрасывают счетчик ошибок после некорректного ввода.
 * 		3.4 Возвращает определенное состояние в ходе выполнения.
 */

public class ApplicationController {

	private final InputProvider input;
	private final RetryManager retryManager;
	
	public ApplicationController(InputProvider input, RetryManager retryManager) {
		this.input = input;
		this.retryManager = retryManager;
	}
	
	// Главное меню 
	public StateEnum mainMenu(AppMenu appMenu) {
		try {
			appMenu.menu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { return StateEnum.RECTANGLE_PAGE; }
				case 2: { return StateEnum.TRIANGLE_PAGE; }
				case 3: { return StateEnum.CIRCLE_PAGE; }
				case 4: { return StateEnum.TERMINATED; }
				default: { return retryManager.handle("Пункт " + choice + " в меню отсутствует.", StateEnum.MAIN_MENU_PAGE); }
			}
		
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.MAIN_MENU_PAGE);
		}
	}
	
	// Ввод величин прямоугольника
	public StateEnum inputValueRectangle(Rectangle rectangle, RectangleInfo rectangleInfo) {
		try {
			rectangleInfo.inputSideAMessage();
			double aSide = input.inputDouble();
			
			rectangleInfo.inputSideBMessage();
			double bSide = input.inputDouble();
			
			rectangle.setSides(aSide, bSide);
			
			retryManager.reset();
			return StateEnum.RECTANGLE_CALC;
		
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.RECTANGLE_PAGE);
		}
	}
	
	// Ввод величин треугольника
	public StateEnum inputValueTriangle(Triangle triangle, TriangleInfo triangleInfo) {
		try {
			triangleInfo.inputSideAMessage();
			double aSide = input.inputDouble();
			
			triangleInfo.inputSideBMessage();
			double bSide = input.inputDouble();
			
			triangleInfo.inputSideCMessage();
			double cSide = input.inputDouble();
			
			triangle.setSides(aSide, bSide, cSide);
			
			retryManager.reset();
			return StateEnum.TRIANGLE_CALC;
		
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.TRIANGLE_PAGE);
		}
	}
	
	// Ввод радиуса окружности
	public StateEnum inputValueCircle(Circle circle, CircleInfo circleInfo) {
		try {
			circleInfo.inputRadiusMessage();
			double radius = input.inputDouble();
			
			circle.setRadius(radius);
			
			retryManager.reset();
			return StateEnum.CIRCLE_CALC;
		
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.CIRCLE_PAGE);
		}
	}
}
