package main;


import main.controllers.ApplicationController;
import main.controllers.CalculatorController;
import main.dispatchers.RectangleDispatcher;
import main.enums.StateEnum;
import main.handlers.RetryManager;
import main.models.Rectangle;
import main.models.Circle;
import main.models.Triangle;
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
	
	private final InputProvider input;
	private final RetryManager retryManager;
	
	private final Rectangle rectangle = new Rectangle();
	private final Triangle triangle = new Triangle();
	private final Circle circle = new Circle();

	private final AppMenu appMenu;
	private final RectangleInfo rectangleInfo = new RectangleInfo();
	private final TriangleInfo triangleInfo = new TriangleInfo();
	private final CircleInfo circleInfo = new CircleInfo();	
	
	private final ApplicationController applicationController;
	private final CalculatorController calculatorController;
	
	private final RectangleDispatcher rectangleDispatcher = new RectangleDispatcher(rectangle, rectangleInfo);
	
	private StateEnum currentState = StateEnum.MAIN_MENU_PAGE;
	
	public App() {
		this.input = new InputProvider();
		this.appMenu = new AppMenu();
		this.retryManager = new RetryManager(5);
		
		this.applicationController = new ApplicationController(input, retryManager);
		this.calculatorController = new CalculatorController(input, rectangleDispatcher, retryManager);	
	}
	
	public void run() {	
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.MAIN_MENU_PAGE: { currentState = applicationController.mainMenu(appMenu); break; }
				case StateEnum.RECTANGLE_PAGE: { currentState = applicationController.inputValueRectangle(rectangle, rectangleInfo); break; }
				case StateEnum.QUADRATE_PAGE: { currentState = applicationController.inputValueQuadrate(rectangle, rectangleInfo); break; }
				case StateEnum.TRIANGLE_PAGE: { currentState = applicationController.inputValueTriangle(triangle, triangleInfo); break; }
				case StateEnum.CIRCLE_PAGE: { currentState = applicationController.inputValueCircle(circle, circleInfo); break; }
				case StateEnum.RECTANGLE_CALC: { currentState = calculatorController.calculateRectangle(rectangle, rectangleInfo); break; }
				case StateEnum.TRIANGLE_CALC: { currentState = calculatorController.calculateTriangle(triangle, triangleInfo); break; }
				case StateEnum.CIRCLE_CALC: { currentState = calculatorController.calculateCircle(circle, circleInfo); break; }
				default: { currentState = retryManager.handle("Неопознанное состояние: " + currentState, StateEnum.MAIN_MENU_PAGE); }
			}
		}
	
		input.terminate();	
	}
	
	public static void main(String[] args) {
		new App().run();
	}
}
