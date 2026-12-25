package main.policys;


public class RetryAttempts {
	static int retry = 0;
	static int attempts;
	
	public boolean canRetry(int attempts) {
		return ++retry >= attempts;
	}
	
	public void reset() {
		retry = 0;
	}
}
