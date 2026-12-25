package main.errors;


public class RetryError {
	public Exception retryError() throws Exception {
		throw new Exception("Ошибочный ввод!");
	}
}
