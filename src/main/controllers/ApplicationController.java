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
import main.handlers.RetryHandler;


/* Контроллер CLI-приложения
 * 
 */

public class ApplicationController {

	private final InputProvider input;
	private final RetryHandler retryHandler;
	
	public ApplicationController(InputProvider input, RetryHandler retryHandler) {
		this.input = input;
		this.retryHandler = retryHandler;
	}
	
	public StateEnum mainMenu(AppMenu appMenu) {
		try {
			appMenu.mainMenu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { return StateEnum.RECTANGLE_PAGE; }
				case 2: { return StateEnum.QUADRATE_PAGE; }
				case 3: { return StateEnum.TRIANGLE_PAGE; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.TERMINATED; }
				default: { return retryHandler.handle("Пункт " + choice + " в меню отсутствует.", StateEnum.MAIN_MENU_PAGE); }
			}
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.MAIN_MENU_PAGE);
		}
	}
	
	public StateEnum inputValueRectangle(Rectangle rectangle, RectangleInfo rectangleInfo) {
		try {
			rectangleInfo.inputSideAMessage();
			rectangle.setSideA(input.inputDouble());
			
			rectangleInfo.inputSideBMessage();
			rectangle.setSideB(input.inputDouble());
			
			return StateEnum.RECTANGLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.RECTANGLE_PAGE);
		}
	}
	
	public StateEnum inputValueQuadrate(Rectangle rectangle, RectangleInfo rectangleInfo) {
		try {
			rectangleInfo.inputSideQuadrateMessage();
			rectangle.setSideQuadrate(input.inputDouble());
			
			return StateEnum.RECTANGLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.RECTANGLE_PAGE);
		}
	}
	
	public StateEnum inputValueTriangle(Triangle triangle, TriangleInfo triangleInfo) {
		try {
			triangleInfo.inputSideAMessage();
			triangle.setSideA(input.inputDouble());
			
			triangleInfo.inputSideBMessage();
			triangle.setSideB(input.inputDouble());
			
			triangleInfo.inputSideCMessage();
			triangle.setSideC(input.inputDouble());
			
			triangle.validTriangle();
			
			return StateEnum.TRIANGLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.TRIANGLE_PAGE);
		}
	}
	
	public StateEnum inputValueCircle(Circle circle, CircleInfo circleInfo) {
		try {
			circleInfo.inputRadiusMessage();
			circle.setRadius(input.inputDouble());
			
			return StateEnum.CIRCLE_CALC;
		
		} catch(Exception e) {
			return retryHandler.handle(e.getMessage(), StateEnum.CIRCLE_PAGE);
		}
	}
}
