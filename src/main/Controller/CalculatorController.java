package main.Controller;

import main.utils.InputProvider;
import main.enums.StateEnum;
import main.models.*;
import main.views.*;


/* Контроллер приложения
 */

public class CalculatorController {
	private final InputProvider input;
	
	private RectangleInfo rectangleInfo;
	private TriangleInfo triangleInfo;
	private CircleInfo circleInfo;
	
	private Rectangle rectangle;
	private Triangle triangle;
	private Circle circle;
	
	
	public CalculatorController(InputProvider input) {
		this.input = input;
	}
	
	
	public void calculateRectangle() {
		int choice = input.inputInt();
		switch (choice) {
			case 1: { rectangleInfo.perimeterInfo(); break; }
			case 2: { rectangleInfo.areaInfo(); break; }
			case 3: { rectangleInfo.diagonalInfo(); break; }
			case 4: { rectangleInfo.circumscribeCircleInfo(); break; }
			case 5: { rectangleInfo.inscribeCircleInfo(); break; }
			case 6: { return StateEnum.RECTANGLE_PAGE; }
			case 7: { return StateEnum.MAIN_MENU_PAGE; }
			default: { return; }
		}
	}
	
	public void calculateQuadrate() {
		int choice = input.inputInt();
		switch (choice) {
			case 1: { rectangleInfo.perimeterInfo(); break; }
			case 2: { rectangleInfo.areaInfo(); break; }
			case 3: { rectangleInfo.diagonalInfo(); break; }
			case 4: { rectangleInfo.circumscribeCircleInfo(); break; }
			case 5: { rectangleInfo.inscribeCircleInfo(); break; }
			case 6: { return StateEnum.RECTANGLE_PAGE; }
			case 7: { return StateEnum.MAIN_MENU_PAGE; }
			default: { return; }
		}
	}
	
	public void calculateTriangle() {
		int choice = input.inputInt();
		switch (choice) {
			case 1: { triangleInfo.perimeterInfo(); break; }
			case 2: { triangleInfo.areaInfo(); break; }
			case 3: { triangleInfo.circumScribeInfo(); break; }
			case 4: { return StateEnum.TRIANGLE_PAGE; }
			case 5: { return StateEnum.MAIN_MENU_PAGE; }
			default: { return; }
	}
		}
	}
	
	public void calculateCircle() {
		int choice = input.inputInt();
		switch (choice) {
			case 1: { circleInfo.lengthCircleInfo(); break; }
			case 2: { circleInfo.areaInfo(); break; }
			case 3: { circleInfo.diameterInfo(); break; }
			case 4: { return StateEnum.CIRCLE_PAGE; }
			case 5: { return StateEnum.MAIN_MENU_PAGE; }
			default: { return; }
		}
	}
}
