package main.controllers;

import main.utils.InputProvider;
import main.dispatchers.RectangleDispatcher;
import main.enums.DispatcherEnum;
import main.enums.StateEnum;
import main.handlers.RetryManager;
import main.models.*;
import main.views.*;


/* Контроллер вычислений
 * 
 */

public class CalculatorController {
	
	private final InputProvider input;
	private final RectangleDispatcher rectangleDispatcher;
	private final RetryManager retryManager;	
	
	public CalculatorController(InputProvider input, RectangleDispatcher rectangleDispatcher, RetryManager retryManager) {
		this.input = input;
		this.rectangleDispatcher = rectangleDispatcher;
		this.retryManager = retryManager;
	}
	
	public StateEnum calculateRectangle(Rectangle rectangle, RectangleInfo rectangleInfo) {
		try {
			rectangleInfo.rectangleMenu();
			
			int choice = input.inputInt();
			
			DispatcherEnum result = rectangleDispatcher.dispatcher(choice);
			switch (result) {
				case DispatcherEnum.REFORMED: { break; }
				case DispatcherEnum.NEW_PARAMS: { return StateEnum.RECTANGLE_PAGE; }
				case DispatcherEnum.EXIT_DISPATCHER: { return StateEnum.MAIN_MENU_PAGE; }
				case DispatcherEnum.INPUT_INCORRECT: { return retryManager.handle("Пункт " + choice + " в меню отсутствует", StateEnum.RECTANGLE_CALC); }
			}
					
			retryManager.reset();
			input.hasInputAccept();
			return StateEnum.RECTANGLE_CALC;
			
		} catch(Exception e) {
			return retryManager.handle(e.getMessage(), StateEnum.RECTANGLE_CALC);
		}
	}
	
	public StateEnum calculateTriangle(Triangle triangle, TriangleInfo triangleInfo) {
		try {
			triangleInfo.triangleMenu();
			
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
	
	public StateEnum calculateCircle(Circle circle, CircleInfo circleInfo) {
		try {
			circleInfo.circleMenu();
			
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
