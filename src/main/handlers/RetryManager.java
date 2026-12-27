package main.handlers;


import main.enums.StateEnum;

/* Класс RetryManager совмещает в себе счетчик ошибочного ввода 
 * и политику обработки ошибочного ввода. 
 * 
 * Объединение двух ответственностей в RetryManager оправданно малым количеством 
 * обработчиков (1 на приложение), политик (1 на приложение) их 
 * направленностью - установить правило и порядок обработки ошибочного ввода.
 */

public class RetryManager {
	
	// Счет ошибок
	private int retry = 0;
	
	// Лимит ошибок (задается в конструкторе)
	private int attempts;
	
	public RetryManager(int attempts) {
		this.attempts = attempts;
	}
	
	// Счетчик ошибок с проверкой лимита 
	public boolean canRetry() {
		return ++this.retry < this.attempts;
	}
	
	// Обработчик ошибочного ввода
	public StateEnum handle(String message, StateEnum stateFrom) {
		if (this.canRetry()) {
			System.out.println(message);
			return stateFrom;
		}
		
		System.out.println(
			"\n" +
			"Превышен лимит ошибочного ввода!\n" +
			"Завершение работы приложения..." +
			"\n"
		);
		
		return StateEnum.TERMINATED;
	}
	
	// Сброс ошибок
	public void reset() {
		this.retry = 0;
	}
}
