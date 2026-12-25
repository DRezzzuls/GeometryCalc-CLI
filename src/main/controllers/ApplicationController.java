package main.controllers;

import main.utils.InputProvider;
import main.enums.StateEnum;
import main.views.AppMenu;
import main.models.Circle;
import main.models.Rectangle;
import main.models.Triangle;
import main.policys.RetryAttempts;


/* Контроллер CLI-приложения
 * 
 */

public class ApplicationController {

	private final InputProvider input;
	private final RetryAttempts retryAttempts = new RetryAttempts();
	private AppMenu appMenu = new AppMenu();
	
	public ApplicationController(InputProvider input) {
		this.input = input;
		retryAttempts.setAttempts(5);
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
				default: { return StateEnum.RETRY_ERROR; }
			}
		
		} catch(Exception e) {
			if (retryAttempts.canRetry()) {
				appMenu.retryErrorMessage();
				return StateEnum.RECTANGLE_CALC;
			}
		
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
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
			if (retryAttempts.canRetry()) {
				appMenu.retryErrorMessage();
				return StateEnum.RECTANGLE_CALC;
			}
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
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
			if (retryAttempts.canRetry()) {
				appMenu.retryErrorMessage();
				return StateEnum.RECTANGLE_CALC;
			}
		
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
		}
	}
	
	public StateEnum inputValueCircle(Circle circle) {
		try {
			System.out.print("Введите радиус окружности: ");
			circle.setRadius(input.inputDouble());
			
			return StateEnum.CIRCLE_CALC;
		
		} catch(Exception e) {
			if (retryAttempts.canRetry()) {
				appMenu.retryErrorMessage();
				return StateEnum.RECTANGLE_CALC;
			}
		
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
		}
	}
}
