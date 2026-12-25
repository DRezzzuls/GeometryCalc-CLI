package main;


import main.controllers.ApplicationController;
import main.controllers.CalculatorController;
import main.enums.*;
import main.models.Rectangle;
import main.models.Circle;
import main.models.Triangle;
import main.utils.InputProvider;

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
	
	private static ApplicationController applicationController = new ApplicationController(input);
	private static CalculatorController calculatorController = new CalculatorController(input);
	
	static Rectangle rectangle = new Rectangle();
	static Triangle triangle = new Triangle();
	static Circle circle = new Circle();
	
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		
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
				default: { currentState = StateEnum.RETRY_ERROR; }
			}
		}
		
		System.out.println("Выполнение программы завершено.");
		input.terminate();
	}
}
