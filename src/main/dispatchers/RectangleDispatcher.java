package main.dispatchers;


import main.enums.StateEnum;
import main.models.Rectangle;
import main.views.RectangleInfo;

public class RectangleDispatcher {
	
	private final Rectangle rectangle;
	private final RectangleInfo rectangleInfo;
	
	public RectangleDispatcher(Rectangle rectangle, RectangleInfo rectangleInfo) {
		this.rectangle = rectangle;
		this.rectangleInfo = rectangleInfo;
	}
	
	public void dispatcher(int choice) {
		switch (choice) {
			case 1: { rectangleInfo.perimeterInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.perimeter()); break; }
			case 2: { rectangleInfo.areaInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.area()); break; }
			case 3: { rectangleInfo.diagonalInfo(rectangle.getSideA(), rectangle.getSideB(), rectangle.diagonal()); break; }
			case 4: { rectangleInfo.circumscribeCircleInfo(rectangle.diagonal(), rectangle.circumscribeCircle()); break; }
			case 5: { rectangleInfo.inscribeCircleInfo(rectangle.getSideA(), rectangle.inscribeCircle()); break; }
			case 6: { return StateEnum.RECTANGLE_PAGE; }
			case 7: { return StateEnum.MAIN_MENU_PAGE; }
			default: { return retryManager.handle("Пункт " + choice + " в меню отсутствует", StateEnum.RECTANGLE_CALC); }
		}
	}
}
