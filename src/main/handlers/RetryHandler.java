package main.handlers;


import main.enums.StateEnum;
import main.policys.RetryAttempts;

public class RetryHandler {
	
	private final RetryAttempts retryAttempts;
	
	public RetryHandler(RetryAttempts retryAttempts) {
		this.retryAttempts = retryAttempts;
	}
	
	public StateEnum handle(String message, StateEnum stateFrom) {
		if (retryAttempts.canRetry()) {
			System.out.println(message);
			return stateFrom;
		}
		
		System.out.println(
			"\n" +
			"Превышен лимит ошибочного ввода!\n" +
			"Завершение работы прриложения..." +
			"\n"
		);
		
		return StateEnum.TERMINATED;
	}
}
