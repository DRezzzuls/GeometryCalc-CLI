package main.views;


/*
 * Класс AppMenu реализует CLI-интерфейс приложения. 
 */

public class AppMenu {
	
	public void mainMenu() {
		System.out.print(
			"\n" +
			"========================================\n" + 
			"Rectangle CLI Calculator                \n" + 
			"========================================\n" +
			"\n" +
			"----------------------------------------\n" + 
			"Выберите геометрическую фигуру:         \n" + 
			"----------------------------------------\n" +
			"1) Прямоугольник\n" +
			"2) Квадрат\n" + 
			"3) Треугольник\n" +
			"4) Окружность\n" +
			"5) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
	}
	
	public void errorMessage(Exception e) {
		System.out.println("\n" + e.getMessage() + "\n");
	}
	
	public void errorMessage(String message) {
		System.out.println("\n" + message + "\n");
	}
	
	public void retryErrorTerminateMessage() {
		System.out.println(
			"\n" +
			"Превышен лимит ошибочного ввода!\n" +
			"Завершение работы прриложения..." +
			"\n"
		);
	}
}
