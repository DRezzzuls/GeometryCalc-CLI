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
	
	private static ApplicationController applicationController = new ApplicationController(input, appMenu, retryHandler);
	private static CalculatorController calculatorController = new CalculatorController(input, appMenu, retryHandler);
	
	static Rectangle rectangle = new Rectangle();
	static Triangle triangle = new Triangle();
	static Circle circle = new Circle();
	
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		retryAttempts.setAttempts(5);
		
		currentState = StateEnum.RUN;
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.RUN: { currentState = applicationController.mainMenu(); break; }
				case StateEnum.MAIN_MENU_PAGE: { currentState = applicationController.mainMenu(); break; }
				case StateEnum.RECTANGLE_PAGE: { currentState = applicationController.inputValueRectangle(rectangle); break; }
				case StateEnum.TRIANGLE_PAGE: { currentState = applicationController.inputValueTriangle(triangle); break; }
				case StateEnum.CIRCLE_PAGE: { currentState = applicationController.inputValueCircle(circle); break; }
				case StateEnum.RECTANGLE_CALC: { currentState = calculatorController.calculateRectangle(rectangle); break; }
				case StateEnum.TRIANGLE_CALC: { currentState = calculatorController.calculateTriangle(triangle); break; }
				case StateEnum.CIRCLE_CALC: { currentState = calculatorController.calculateCircle(circle); break; }
				default: { retryHandler.handle("неопознанное состояние: " + currentState, currentState); }
			}
		}
	
		currentState = StateEnum.TERMINATED;
		input.terminate();	
	}
}
