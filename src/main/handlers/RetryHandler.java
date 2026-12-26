package main.handlers;


public class RetryHandler {
	
	public Exception retryError() throws Exception {
		throw new Exception("Ошибочный ввод!");
	}
}
