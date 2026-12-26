package main.handlers;


import main.enums.StateEnum;
import main.policys.RetryAttempts;

public class RetryManager {
	private int retry = 0;
	private int attempts;
	
	public RetryManager(int attempts) {
		this.attempts = attempts;
	}
	
	public boolean canRetry() {
		return ++this.retry <= this.attempts;
	}
	
	public void reset() {
		this.retry = 0;
	}
	
	public StateEnum handle(String message, StateEnum stateFrom) {
		if (this.canRetry()) {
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
