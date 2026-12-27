package main.utils;

import java.util.Scanner;

/* Класс InputProvider реализует контракты интерфейса Inputable
 * Является оберткой вокруг объекта потока Scanner
 * 1) Инициализирует объект Scanner
 * 2) Реализует контракты из интрерфейса Inputable, используя методы объекта Scanner
 */

public class InputProvider {
		
	private final Scanner scanner = new Scanner(System.in);
	
	public int inputInt() {
		try {
			return scanner.nextInt();
			
		} catch (Exception e) {
			scanner.nextLine();
			throw new IllegalArgumentException("Ошибочный ввод!\nТребуется положительное, натуральное число!");
		}
	}
	
	public double inputDouble(){
		try {
			return scanner.nextDouble();					
		
		} catch (Exception e) {
			scanner.nextLine();
			throw new IllegalArgumentException("Ошибочный ввод!\nТребуется вещественное число!");
		}
	}
	
	public boolean hasInputAccept() {
		try {
			System.out.print("\nНажмите 'Enter' для продолжения...");
			scanner.nextLine();
			return scanner.nextLine().isEmpty();
			
		} catch (Exception e) {
			scanner.nextLine();
			throw new IllegalArgumentException("Ошибочный ввод!");
		}
	}
	
	public void terminate() {
		scanner.close();
	}
}
