package main.handlers;


import main.enums.StateEnum;
import main.policys.*;
import main.views.AppMenu;

public class RetryHandler {
	
	private final RetryAttempts retryAttempts;
	private final AppMenu appMenu;
	
	public RetryHandler(RetryAttempts retryAttempts, AppMenu appMenu) {
		this.retryAttempts = retryAttempts;
		this.appMenu = appMenu;
	}
	
	public StateEnum handle(Exception e, StateEnum stateFrom) {
		if (retryAttempts.canRetry()) {
			appMenu.errorMessage(e);
			return stateFrom;
		}
		
		appMenu.retryErrorTerminateMessage();
		return StateEnum.TERMINATED;
	}
	
	public StateEnum handle(String message, StateEnum stateFrom) {
		if (retryAttempts.canRetry()) {
			appMenu.errorMessage(message);
			return stateFrom;
		}
		
		appMenu.retryErrorTerminateMessage();
		return StateEnum.TERMINATED;
	}
}
