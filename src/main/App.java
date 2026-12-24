package main;

import main.controllers.ApplicationController;
import main.controllers.CalculatorController;
import main.enums.StateEnum;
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
	private InputProvider input;
	private ApplicationController applicationController = new ApplicationController(input);
	private CalculatorController calculatorController = new CalculatorController(input);
	
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		
		currentState = StateEnum.RUN;
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.RUN: {}
				case StateEnum.MAIN_MENU_PAGE: {}
				case StateEnum.RECTANGLE_PAGE: {}
				case StateEnum.QUADRATE_PAGE: {}
				case StateEnum.TRIANGLE_PAGE: {}
				case StateEnum.CIRCLE_PAGE: {}
				case StateEnum.RECTANGLE_CALC: {}
				case StateEnum.QUADRATE_CALC: {}
				case StateEnum.TRIANGLE_CALC: {}
				case StateEnum.CIRCLE_CALC: {}
				default: {}
			}
		}
		
		System.out.println("Выполнение программы завершено.");
		input.terminate();
	}
}
