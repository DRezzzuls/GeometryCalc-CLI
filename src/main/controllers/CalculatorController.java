package main.controllers;

import main.utils.InputProvider;
import main.enums.StateEnum;
import main.models.*;
import main.views.*;


/* Контроллер вычислений
 * 
 */

public class CalculatorController {
	
	private final InputProvider input;
	
	private AppMenu appMenu = new AppMenu();
	
	private RectangleInfo rectangleInfo = new RectangleInfo();
	private TriangleInfo triangleInfo = new TriangleInfo();
	private CircleInfo circleInfo = new CircleInfo();
	
	private Rectangle rectangle = new Rectangle();
	private Triangle triangle = new Triangle();
	private Circle circle = new Circle();
	
	
	public CalculatorController(InputProvider input) {
		this.input = input;
	}
	
	
	public StateEnum mainMenu() {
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
	}
	
	
	public StateEnum calculateRectangle() {
		System.out.print("Введите длину стороны прямоугольника a: ");
		rectangle.setSideA(input.inputDouble());
		
		System.out.print("Введите ширину стороны прямоугольника b: ");
		rectangle.setSideB(input.inputDouble());
		
		
		while (true) {
			rectangleInfo.calculateMenu();
			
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
		}
	}
	
	public StateEnum calculateTriangle() {
		System.out.print("Введите длину стороны треугольника a: ");
		triangle.setSideA(input.inputDouble());
		
		System.out.print("Введите ширину стороны треугольника b: ");
		triangle.setSideB(input.inputDouble());
		
		System.out.print("Введите ширину стороны треугольника с: ");
		triangle.setSideC(input.inputDouble());
		
		while (true) {
			triangleInfo.calculateMenu();

			int choice = input.inputInt();
			switch (choice) {
				case 1: { triangleInfo.perimeterInfo(triangle.getSideA(), triangle.getSideB(), triangle.getSideC(), triangle.perimeter()); break; }
				case 2: { triangleInfo.areaInfo(triangle.getSideA(), triangle.getSideB(), triangle.getSideC(), triangle.seimPerimeter(), triangle.area()); break; }
				case 3: { triangleInfo.circumscribeCircleInfo(triangle.radiusCircumscribeCircle(), triangle.lengthCircumscribeCircle()); break; }
				case 4: { return StateEnum.TRIANGLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return StateEnum.RETRY_ERROR; }
			}
		}
	}
	
	public StateEnum calculateCircle() {
		System.out.print("Введите радиус окружности: ");
		circle.setRadius(input.inputDouble());
		
		while (true) {
			circleInfo.calculateMenu();

			int choice = input.inputInt();
			switch (choice) {
				case 1: { circleInfo.lengthCircleInfo(circle.getRadius(), circle.lengthCircle()); break; }
				case 2: { circleInfo.areaInfo(circle.getRadius(), circle.area()); break; }
				case 3: { circleInfo.diameterInfo(circle.getRadius(), circle.diamerer()); break; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return StateEnum.RETRY_ERROR; }
			}
		}
	}
}
