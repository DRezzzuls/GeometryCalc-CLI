package main;


import main.controllers.CalculatorController;
import main.enums.*;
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
	private static CalculatorController calculatorController = new CalculatorController(input);
	
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		
		currentState = StateEnum.RUN;
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.RUN: { calculatorController.mainMenu(); }
				case StateEnum.MAIN_MENU_PAGE: { calculatorController.mainMenu(); }
				default: { return; }
			}
		}
		
		System.out.println("Выполнение программы завершено.");
		input.terminate();
	}
}
