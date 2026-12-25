package main.policys;


public class RetryAttempts {
	private int retry = 0;
	private int attempts;
	
	public void setAttempts(int attempts) {
		this.attempts = attempts;
	}
	
	public boolean canRetry() {
		return ++this.retry <= this.attempts;
	}
	
	public void reset() {
		this.retry = 0;
	}
}
