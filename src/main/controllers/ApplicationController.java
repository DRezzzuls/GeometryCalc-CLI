package main.controllers;

import main.utils.InputProvider;
import main.enums.StateEnum;
import main.views.AppMenu;
import main.models.Circle;
import main.models.Rectangle;
import main.models.Triangle;
import main.handlers.RetryHandler;


/* Контроллер CLI-приложения
 * 
 */

public class ApplicationController {

	private final InputProvider input;
	private final AppMenu appMenu;
	private final RetryHandler retryHandler;
	
	public ApplicationController(InputProvider input, AppMenu appMenu, RetryHandler retryHandler) {
		this.input = input;
		this.appMenu = appMenu;
		this.retryHandler = retryHandler;
	}
	
	public StateEnum mainMenu() {
		try {
			appMenu.mainMenu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { return StateEnum.RECTANGLE_PAGE; }
				case 2: { return StateEnum.RECTANGLE_PAGE; }
				case 3: { return StateEnum.TRIANGLE_PAGE; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.TERMINATED; }
				default: { return retryHandler.handle("Пункт " + choice + " в меню отсутствует.", StateEnum.MAIN_MENU_PAGE); }
			}
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.MAIN_MENU_PAGE);
		}
	}
	
	public StateEnum inputValueRectangle(Rectangle rectangle) {
		try {
			System.out.print("Введите длину стороны прямоугольника a: ");
			rectangle.setSideA(input.inputDouble());
			
			System.out.print("Введите ширину стороны прямоугольника b: ");
			rectangle.setSideB(input.inputDouble());
			
			return StateEnum.RECTANGLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.RECTANGLE_PAGE);
		}
	}
	
	public StateEnum inputValueTriangle(Triangle triangle) {
		try {
			System.out.print("Введите длину стороны треугольника a: ");
			triangle.setSideA(input.inputDouble());
			
			System.out.print("Введите ширину стороны треугольника b: ");
			triangle.setSideB(input.inputDouble());
			
			System.out.print("Введите ширину стороны треугольника с: ");
			triangle.setSideC(input.inputDouble());
			
			triangle.validTriangle();
			
			return StateEnum.TRIANGLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.TRIANGLE_PAGE);
		}
	}
	
	public StateEnum inputValueCircle(Circle circle) {
		try {
			System.out.print("Введите радиус окружности: ");
			circle.setRadius(input.inputDouble());
			
			return StateEnum.CIRCLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.CIRCLE_PAGE);
		}
	}
}
