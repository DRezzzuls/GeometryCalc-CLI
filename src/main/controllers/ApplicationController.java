package main.controllers;

import main.enums.Actions;

import main.enums.StateEnum;
import main.utils.InputProvider;
import main.views.AppMenu;

/* Контроллер приложения
 * 
 */

public class ApplicationController {
	
	private InputProvider input;
	private AppMenu appMenu;
	
	public ApplicationController(InputProvider input) {
		this.input = input;
	}
	
	public Actions mainMenu() {
		appMenu.mainMenu();
		
		int choice = input.inputInt();
		switch (choice) {
			case 1: { return Actions.RECTANGLE_CALC; }
			case 2: { return Actions.QUADRATE_CALC; }
			case 3: { return Actions.TRIANGLE_CALC; }
			case 4: { return Actions.CIRCLE_CALC; }
			case 5: { return; }
			default: { return; }
	}
}
