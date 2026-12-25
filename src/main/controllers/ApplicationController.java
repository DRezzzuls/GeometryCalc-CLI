package main.controllers;

import main.utils.InputProvider;
import main.enums.StateEnum;
import main.views.AppMenu;
import main.models.Circle;
import main.models.Rectangle;
import main.models.Triangle;

public class ApplicationController {

	private final InputProvider input;

	private AppMenu appMenu = new AppMenu();
	
	public ApplicationController(InputProvider input) {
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
	
	public StateEnum inputValueRectangle(Rectangle rectangle) {
		System.out.print("Введите длину стороны прямоугольника a: ");
		rectangle.setSideA(input.inputDouble());
		
		System.out.print("Введите ширину стороны прямоугольника b: ");
		rectangle.setSideB(input.inputDouble());
		
		appMenu.rectangleMenu();
		
		return StateEnum.RECTANGLE_CALC;
	}
	
	public StateEnum inputValueTriangle(Triangle triangle) {
		System.out.print("Введите длину стороны треугольника a: ");
		triangle.setSideA(input.inputDouble());
		
		System.out.print("Введите ширину стороны треугольника b: ");
		triangle.setSideB(input.inputDouble());
		
		System.out.print("Введите ширину стороны треугольника с: ");
		triangle.setSideC(input.inputDouble());
		
		appMenu.triangleMenu();
		
		return StateEnum.TRIANGLE_CALC;
	}
	
	public StateEnum inputValueCircle(Circle circle) {
		System.out.print("Введите радиус окружности: ");
		circle.setRadius(input.inputDouble());
	
		appMenu.circleMenu();
		
		return StateEnum.CIRCLE_CALC;
	}
}
