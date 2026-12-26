package main;


import main.controllers.ApplicationController;
import main.controllers.CalculatorController;
import main.enums.*;
import main.handlers.RetryHandler;
import main.models.Rectangle;
import main.models.Circle;
import main.models.Triangle;
import main.policys.RetryAttempts;
import main.utils.InputProvider;
import main.views.AppMenu;
import main.views.CircleInfo;
import main.views.RectangleInfo;
import main.views.TriangleInfo;

/* Точка входа в приложение.
 * 1) Создает экземпляр класса InputProvider (обертка вокруг объекта потока Scanner).
 * 2) Инициализирует объект с перечислениями состояний.
 * 3) Задает начальное состояние приложения.
 * 4) Создает сущность калькулятора геометрических фигур.
 * 5) Запускает цикл выполнения приложения.
 * Управление состояниями происходит в цикле пока состояние не TERMINATED.
 */

public class App {
	
	private static InputProvider input = new InputProvider();
	private static AppMenu appMenu = new AppMenu();
	private static RetryAttempts retryAttempts = new RetryAttempts();
	private static RetryHandler retryHandler = new RetryHandler(retryAttempts, appMenu);
	
	private static Rectangle rectangle = new Rectangle();
	private static Triangle triangle = new Triangle();
	private static Circle circle = new Circle();

	private static RectangleInfo rectangleInfo = new RectangleInfo();
	private static TriangleInfo triangleInfo = new TriangleInfo();
	private static CircleInfo circleInfo = new CircleInfo();	
	
	private static ApplicationController applicationController = new ApplicationController(input, retryHandler);
	private static CalculatorController calculatorController = new CalculatorController(input, retryHandler);
	
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		retryAttempts.setAttempts(5);
		
		currentState = StateEnum.MAIN_MENU_PAGE;
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.MAIN_MENU_PAGE: { currentState = applicationController.mainMenu(appMenu); break; }
				case StateEnum.RECTANGLE_PAGE: { currentState = applicationController.inputValueRectangle(rectangle, rectangleInfo); break; }
				case StateEnum.TRIANGLE_PAGE: { currentState = applicationController.inputValueTriangle(triangle, triangleInfo); break; }
				case StateEnum.CIRCLE_PAGE: { currentState = applicationController.inputValueCircle(circle, circleInfo); break; }
				case StateEnum.RECTANGLE_CALC: { currentState = calculatorController.calculateRectangle(rectangle, rectangleInfo); break; }
				case StateEnum.TRIANGLE_CALC: { currentState = calculatorController.calculateTriangle(triangle, triangleInfo); break; }
				case StateEnum.CIRCLE_CALC: { currentState = calculatorController.calculateCircle(circle, circleInfo); break; }
				default: { currentState = retryHandler.handle("Неопознанное состояние: " + currentState, StateEnum.MAIN_MENU_PAGE); }
			}
		}
	
		currentState = StateEnum.TERMINATED;
		input.terminate();	
	}
}
