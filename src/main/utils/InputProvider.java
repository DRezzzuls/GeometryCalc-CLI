package main.utils;

import java.util.Scanner;

/* Класс InputProvider реализует контракты интерфейса Inputable
 * Является оберткой вокруг объекта потока Scanner
 * 1) Инициализирует объект Scanner
 * 2) Реализует контракты из интрерфейса Inputable, используя методы объекта Scanner
 */

public class InputProvider implements Inputable {
		
	private final Scanner scanner = new Scanner(System.in);
	
	@Override
	public int inputInt() {
		try {
			return scanner.nextInt();
			
		} catch (Exception e) {
			scanner.nextLine();
			throw new IllegalArgumentException("Ошибочный ввод!\nТребуется положительное, натуральное число!");
		}
	}
	
	@Override
	public double inputDouble(){
		try {
			return scanner.nextDouble();					
		
		} catch (Exception e) {
			scanner.nextLine();
			throw new IllegalArgumentException("Ошибочный ввод!\nТребуется вещественное число!");
		}
	}
	
	@Override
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
	
	@Override
	public void terminate() {
		scanner.close();
	}
}
