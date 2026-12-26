package main.controllers;

import main.utils.InputProvider;
import main.policys.RetryAttempts;
import main.enums.StateEnum;
import main.handlers.RetryHandler;
import main.models.*;
import main.views.*;


/* Контроллер вычислений
 * 
 */

public class CalculatorController {
	
	private final InputProvider input;
	private final RetryHandler retryHandler;
	private final AppMenu appMenu;
	private final RectangleInfo rectangleInfo = new RectangleInfo();
	private final TriangleInfo triangleInfo = new TriangleInfo();
	private final CircleInfo circleInfo = new CircleInfo();	
	
	
	public CalculatorController(InputProvider input, AppMenu appMenu, RetryHandler retryHandler) {
		this.input = input;
		this.appMenu = appMenu;
		this.retryHandler = retryHandler;
	}
	
	public StateEnum calculateRectangle(Rectangle rectangle) {
		try {
			appMenu.rectangleMenu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { rectangleInfo.perimeterInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.perimeter()); break; }
				case 2: { rectangleInfo.areaInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.area()); break; }
				case 3: { rectangleInfo.diagonalInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.diagonal()); break; }
				case 4: { rectangleInfo.circumscribeCircleInfo(rectangle.diagonal(), rectangle.circumscribeCircle()); break; }
				case 5: { rectangleInfo.inscribeCircleInfo(rectangle.getSideA(), rectangle.inscribeCircle()); break; }
				case 6: { return StateEnum.RECTANGLE_PAGE; }
				case 7: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return StateEnum.RETRY_ERROR; }
			}
			
			return StateEnum.RECTANGLE_CALC;
			
		} catch(Exception e) {
			if (retryAttempts.canRetry()) {
				appMenu.errorMessage(e);
				return StateEnum.RECTANGLE_CALC;
			}
			
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
		}
	}
	
	public StateEnum calculateTriangle(Triangle triangle) {
		try {
			appMenu.triangleMenu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { triangleInfo.perimeterInfo(triangle.getSideA(), triangle.getSideB(), triangle.getSideC(), triangle.perimeter()); break; }
				case 2: { triangleInfo.areaInfo(triangle.getSideA(), triangle.getSideB(), triangle.getSideC(), triangle.seimPerimeter(), triangle.area()); break; }
				case 3: { triangleInfo.circumscribeCircleInfo(triangle.radiusCircumscribeCircle(), triangle.lengthCircumscribeCircle()); break; }
				case 4: { return StateEnum.TRIANGLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return StateEnum.RETRY_ERROR; }
			}
			
			return StateEnum.TRIANGLE_CALC;
			
		} catch(Exception e) {
			if (retryAttempts.canRetry()) {
				appMenu.errorMessage(e);
				return StateEnum.RECTANGLE_CALC;
			}
			
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
		}
	}
	
	public StateEnum calculateCircle(Circle circle) {
		try {
			appMenu.circleMenu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { circleInfo.lengthCircleInfo(circle.getRadius(), circle.lengthCircle()); break; }
				case 2: { circleInfo.areaInfo(circle.getRadius(), circle.area()); break; }
				case 3: { circleInfo.diameterInfo(circle.getRadius(), circle.diamerer()); break; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return StateEnum.RETRY_ERROR; }
			}
			
			return StateEnum.CIRCLE_CALC;
			
		} catch(Exception e) {
			if (retryAttempts.canRetry()) {
				appMenu.errorMessage(e);
				return StateEnum.RECTANGLE_CALC;
			}
			
			appMenu.retryErrorTerminateMessage();
			return StateEnum.TERMINATED;
		}
	}
}
